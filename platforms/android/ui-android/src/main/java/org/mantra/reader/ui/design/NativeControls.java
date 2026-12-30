package org.mantra.reader.ui.design;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.*;
import android.view.*;
import android.widget.*;
import org.mantra.reader.ui.R;

public final class NativeControls {
    public final Context context;
    public final MantraTokens t;
    public NativeControls(Context context, MantraTokens tokens) {
        this.context = context;
        t = tokens;
    }
    public LinearLayout column() {
        LinearLayout result = new LinearLayout(context);
        result.setOrientation(LinearLayout.VERTICAL);
        return result;
    }
    public TextView label(String label) {
        TextView v = new TextView(context);
        v.setTextAppearance(R.style.ShellBody);
        v.setTextColor(t.text);
        v.setText(label);
        v.setPadding(t.gap,t.gap,t.gap,t.gap);
        return v;
    }
    public TextView heading(String text) {
        TextView v = label(text);
        DisplayTypography.heading(v);
        v.setFocusableInTouchMode(true);
        v.setMinHeight(Math.max(t.row,v.getMinHeight()));
        v.setGravity(Gravity.CENTER_VERTICAL);
        return v;
    }
    public GradientDrawable plate(int fill,int edge,int radius) {
        GradientDrawable shape = new GradientDrawable();
        shape.setColor(fill);
        shape.setCornerRadius(radius);
        shape.setStroke(t.dp(1),edge);
        return shape;
    }
    private Drawable background(boolean selected,boolean pressed,boolean focus) {
        GradientDrawable outer = plate(t.page,t.page,t.radius+t.ring*2);
        if (focus) outer.setStroke(t.ring,t.focus);
        Drawable inner = plate(pressed ? t.raised : selected ? t.selection : t.panel,
                selected ? t.accent : t.outline,t.radius);
        return new LayerDrawable(new Drawable[]{outer,new InsetDrawable(inner,t.ring*2)});
    }
    public void style(TextView v, boolean selected) {
        StateListDrawable states = new StateListDrawable();
        states.addState(new int[]{android.R.attr.state_focused},background(selected,false,true));
        states.addState(new int[]{android.R.attr.state_pressed},background(selected,true,false));
        states.addState(new int[0],background(selected,false,false));
        v.setBackground(states);
        v.setStateListAnimator(null);
        v.setTextColor(t.text);
        v.setTextSize(16);
        v.setAllCaps(false);
        v.setMinHeight(t.row);
        v.setMinWidth(t.target);
        v.setMinimumWidth(t.target);
        v.setSingleLine(false);
        v.setEllipsize(null);
        v.setPadding(t.gap,t.gap,t.gap,t.gap);
        v.setCompoundDrawablePadding(t.gap);
        v.setCompoundDrawableTintList(ColorStateList.valueOf(selected ? t.accent : t.text));
    }
    public Button action(String name,int icon,Runnable click) {
        Button v = new Button(context);
        style(v,false);
        v.setText(name);
        if (icon != 0) v.setCompoundDrawablesRelativeWithIntrinsicBounds(icon,0,0,0);
        v.setOnClickListener(view -> click.run());
        return v;
    }
    public RadioButton choice(String name,boolean selected,Runnable click) {
        RadioButton v = new RadioButton(context);
        style(v,selected);
        v.setButtonDrawable((Drawable)null);
        v.setGravity(Gravity.CENTER);
        v.setChecked(selected);
        v.setText(name);
        if (selected) v.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_check,0,0,0);
        v.setOnClickListener(view -> {
            v.setChecked(selected); // Rebind only after command acknowledgement.
            click.run();
        });
        return v;
    }
    public EditText query(String hint) {
        EditText v = new EditText(context);
        style(v,false);
        v.setSingleLine(true);
        v.setHint(hint);
        v.setHintTextColor(t.quiet);
        v.setBackgroundTintList(null);
        v.setSaveEnabled(false);
        v.setImeOptions(android.view.inputmethod.EditorInfo.IME_ACTION_SEARCH |
                android.view.inputmethod.EditorInfo.IME_FLAG_NO_PERSONALIZED_LEARNING);
        if (android.os.Build.VERSION.SDK_INT >= 26)
            v.setImportantForAutofill(View.IMPORTANT_FOR_AUTOFILL_NO_EXCLUDE_DESCENDANTS);
        return v;
    }
}
