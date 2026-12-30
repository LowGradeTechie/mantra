package org.mantra.reader.ui.navigation;

import android.os.Build;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.content.Context;

public final class SafeWindowLayout extends FrameLayout {
    private final Runnable resize;
    public int widthDp, heightDp;
    public boolean ime;
    private final android.graphics.Rect bars=new android.graphics.Rect();
    private final android.graphics.Rect separator=new android.graphics.Rect();

    /** Window-local coordinates from a qualified host or injected layout fixture. */
    public void separatingFeature(android.graphics.Rect bounds) {
        if (bounds==null) separator.setEmpty();
        else separator.set(bounds);
        requestLayout();
    }
    public SafeWindowLayout(Context context,Runnable resize) {
        super(context);
        this.resize = resize;
    }
    public static int margin(int width) {
        return width < 360 ? 12 : width < 600 ? 16 : width < 840 ? 24 : 32;
    }
    public static boolean split(int width) { return width-2*margin(width) >= 784; }
    public static int[] rail(boolean left,int width,int height) {
        return new int[]{left ? 0 : width,height/2};
    }
    public static int[] pane(int size,int start,int end) {
        if (start < 0 || end <= start || end > size) return new int[]{0,size};
        return start >= size-end ? new int[]{0,start} : new int[]{end,size};
    }
    @Override public WindowInsets onApplyWindowInsets(WindowInsets w) {
        int left=w.getSystemWindowInsetLeft(), right=w.getSystemWindowInsetRight();
        int top=w.getSystemWindowInsetTop(), bottom=w.getSystemWindowInsetBottom();
        if (Build.VERSION.SDK_INT >= 28 && w.getDisplayCutout()!=null) {
            android.view.DisplayCutout c=w.getDisplayCutout();
            left=Math.max(left,c.getSafeInsetLeft());
            right=Math.max(right,c.getSafeInsetRight());
            top=Math.max(top,c.getSafeInsetTop());
            bottom=Math.max(bottom,c.getSafeInsetBottom());
        }
        if (Build.VERSION.SDK_INT >= 29) {
            android.graphics.Insets g=w.getSystemGestureInsets();
            int gap=Math.round(8*getResources().getDisplayMetrics().density);
            if (g.left>0) left=Math.max(left,g.left+gap);
            if (g.right>0) right=Math.max(right,g.right+gap);
            if (g.bottom>0) bottom=Math.max(bottom,g.bottom+gap);
            if (g.top>0) top=Math.max(top,g.top+gap);
        }
        ime = Build.VERSION.SDK_INT >= 30 ? w.isVisible(WindowInsets.Type.ime()) :
                bottom > w.getStableInsetBottom()+100;
        bars.set(left,top,right,bottom);
        requestLayout();
        return w;
    }
    @Override protected void onMeasure(int w,int h) {
        int width=MeasureSpec.getSize(w), height=MeasureSpec.getSize(h);
        int left=bars.left,right=bars.right,top=bars.top,bottom=bars.bottom;
        if (!separator.isEmpty()) {
            if (separator.height()>=height-top-bottom) {
                int[] safe=pane(width-left-right,separator.left-left,separator.right-left);
                right=width-left-safe[1];
                left+=safe[0];
            } else if (separator.width()>=width-left-right) {
                int[] safe=pane(height-top-bottom,separator.top-top,separator.bottom-top);
                bottom=height-top-safe[1];
                top+=safe[0];
            }
        }
        setPadding(left,top,right,bottom);
        float density=getResources().getDisplayMetrics().density;
        int x=Math.round((MeasureSpec.getSize(w)-getPaddingLeft()-getPaddingRight())/density);
        int y=Math.round((MeasureSpec.getSize(h)-getPaddingTop()-getPaddingBottom())/density);
        if (x>0 && y>0 && (widthDp!=x || heightDp!=y)) {
            boolean update = widthDp!=x || (heightDp<480)!=(y<480);
            widthDp=x;
            heightDp=y;
            if (update) resize.run();
        }
        super.onMeasure(w,h);
    }
}
