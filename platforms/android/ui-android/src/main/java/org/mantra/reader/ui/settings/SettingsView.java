package org.mantra.reader.ui.settings;

import android.text.*;
import android.view.View;
import android.widget.*;
import org.mantra.domain.data.PreferenceKey;
import org.mantra.reader.ui.R;
import org.mantra.reader.ui.design.NativeControls;
import static org.mantra.reader.ui.settings.SettingsIndex.*;

public final class SettingsView {
    public interface Actions {
        void refresh();
        void change(PreferenceKey key,String value);
        String label(String value);
    }
    private String term="";
    private int leaf=-1, offset;
    private boolean returning;
    private EditText previousSearch;

    public boolean back() {
        if (leaf<0) return false;
        leaf=-1;
        returning=true;
        return true;
    }
    public View build(NativeControls c,Actions actions,java.util.Map<PreferenceKey,String> values,
                      boolean split,RenderPolicy.Tier tier) {
        android.content.res.Resources res=c.context.getResources();
        String[] labels=res.getStringArray(R.array.leaf_names);
        String[] sections=res.getStringArray(R.array.sections);
        LinearLayout body=c.column();
        if (split) body.setOrientation(LinearLayout.HORIZONTAL);
        if (leaf<0 || split) {
            LinearLayout list=c.column();
            EditText search=c.query(res.getString(R.string.settings_search));
            search.setText(term);
            boolean resumeSearch=previousSearch!=null && previousSearch.hasFocus() && leaf<0;
            search.setSelection(term.length());
            if (resumeSearch) search.post(()->{ if (search.isAttachedToWindow()) search.requestFocus(); });
            previousSearch=search;
            list.addView(search);
            LinearLayout rows=c.column();
            list.addView(rows);
            ScrollView scroll=new ScrollView(c.context);
            scroll.addView(list);
            Runnable filter=()->{
                rows.removeAllViews();
                int group=-1;
                for (int i=0;i<KEYS.length;i++) {
                    int index=i;
                    StringBuilder keywords=new StringBuilder(labels[i]);
                    for (String value:KEYS[i].choices()) keywords.append(' ').append(actions.label(value));
                    if (!matches(i,keywords.toString(),sections[section(i)],term)) continue;
                    if (group!=section(i)) {
                        group=section(i);
                        rows.addView(c.label(sections[group]));
                    }
                    Button button=c.action(labels[i]+" · "+actions.label(values.get(KEYS[i])),0,()->{
                        offset=scroll.getScrollY();
                        leaf=index;
                        actions.refresh();
                    });
                    rows.addView(button);
                    if (returning && i==lastLeaf) button.post(()->{
                        if (button.isAttachedToWindow()) {
                            button.requestFocusFromTouch();
                            scroll.scrollTo(0,offset);
                        }
                    });
                }
                if (group<0) rows.addView(c.label(res.getString(R.string.no_matches)));
                returning=false;
            };
            filter.run();
            search.addTextChangedListener(new TextWatcher() {
                public void beforeTextChanged(CharSequence s,int a,int b,int d) {}
                public void onTextChanged(CharSequence s,int a,int b,int d) {}
                public void afterTextChanged(Editable s) { term=s.toString(); filter.run(); }
            });
            body.addView(scroll,split ? c.t.dp(280) : -1,-1);
        }
        if (leaf>=0 || split) {
            LinearLayout detail=c.column();
            if (leaf>=0) {
                lastLeaf=leaf;
                PreferenceKey k=KEYS[leaf];
                TextView title=c.heading(labels[leaf]);
                detail.addView(title);
                detail.addView(c.label(res.getStringArray(R.array.effects)[leaf]));
                for (String value:k.choices()) detail.addView(c.choice(actions.label(value),
                        value.equals(values.get(k)),()->actions.change(k,value)));
                title.post(()->{ if (title.isAttachedToWindow()) title.requestFocus(); });
            }
            detail.addView(c.label(res.getString(R.string.tier,tier.name())));
            ScrollView scroll=new ScrollView(c.context);
            scroll.addView(detail);
            LinearLayout.LayoutParams params=new LinearLayout.LayoutParams(-1,-1);
            if (split) { params.width=0; params.weight=1; params.setMarginStart(c.t.dp(24)); }
            body.addView(scroll,params);
        }
        return body;
    }
    private int lastLeaf=-1;
}
