package org.mantra.reader.ui.navigation;

import android.app.*;
import android.os.*;
import android.view.*;
import android.widget.*;
import java.util.Map;
import org.mantra.domain.data.PreferenceKey;
import org.mantra.domain.data.ScopeCapability;
import org.mantra.reader.ui.R;
import org.mantra.reader.ui.design.*;
import org.mantra.reader.ui.settings.*;
import static org.mantra.domain.data.PreferenceKey.*;
import static org.mantra.reader.ui.navigation.RouteKey.*;

public final class ShellView implements SettingsView.Actions {
    public interface Completion { void accept(boolean ok); }
    public interface Writer { void write(PreferenceKey key,String value,Completion done); }
    public final SafeWindowLayout window;
    private final Activity activity;
    private final Writer writer;
    private final ShellState s;
    private final ShellRouter router;
    private final BackBinding binding;
    private final String name, tagline;
    private final String[] titles, categories;
    private final RenderPolicy policy=new RenderPolicy();
    private final boolean limited;
    private SettingsView settings=new SettingsView();
    private NativeControls c;
    private MantraTokens t;
    private boolean left, compact, destroyed, active=true;
    private TextView heading, status;
    private View opener;
    private int generation;
    private Runnable retry;
    private String query="";
    private EditText searchInput;
    private String persistedHistory;
    private boolean hot;
    private boolean activeQuery;
    private int cursor;
    private long previous;
    private int remaining;
    private final Choreographer.FrameCallback frames=this::sample;
    private Object thermal;

    public ShellView(Activity activity,Map<PreferenceKey,String> values,String saved,
                     String name,String tagline,Writer writer) {
        this.activity=activity;
        this.writer=writer;
        this.name=name;
        this.tagline=tagline;
        titles=activity.getResources().getStringArray(R.array.routes);
        categories=activity.getResources().getStringArray(R.array.categories);
        s=new ShellState(values);
        ShellStateCodec.restore(s,saved);
        router=new ShellRouter(s);
        persistedHistory=ShellStateCodec.history(s);
        window=new SafeWindowLayout(activity,this::render);
        binding=new BackBinding(activity,this::back,window,()->policy.tier()==RenderPolicy.Tier.BALANCED);
        ActivityManager manager=activity.getSystemService(ActivityManager.class);
        ActivityManager.MemoryInfo info=new ActivityManager.MemoryInfo();
        manager.getMemoryInfo(info);
        limited=!android.os.Process.is64Bit() || manager.isLowRamDevice() ||
                manager.getMemoryClass()<=96 || info.totalMem<=1536L*1024*1024;
        resume();
    }

    public String save() { return ShellStateCodec.save(s); }
    public void fontReady() {
        if (!destroyed && heading!=null) DisplayTypography.heading(heading);
    }
    public void pressure() { policy.pressure(SystemClock.uptimeMillis()); }
    private void sample(long now) {
        if (!active) return;
        if (hot) pressure();
        else if (previous!=0) policy.frame((now-previous+999999)/1000000,SystemClock.uptimeMillis());
        previous=now;
        if (--remaining>0) Choreographer.getInstance().postFrameCallback(frames);
    }
    private void measureAction() {
        if (active && remaining==0) {
            previous=0;
            remaining=13;
            Choreographer.getInstance().postFrameCallback(frames);
        }
    }
    public void resume() {
        active=true;
        policy.reset(SystemClock.uptimeMillis());
        if (Build.VERSION.SDK_INT>=29 && thermal==null) {
            PowerManager.OnThermalStatusChangedListener listener=level->{
                hot=level>=PowerManager.THERMAL_STATUS_MODERATE;
                if (hot) pressure();
            };
            thermal=listener;
            activity.getSystemService(PowerManager.class).addThermalStatusListener(listener);
        }
        render();
    }
    // Persist only changed ordinary scroll anchors. The same serialized writer
    // orders these behind previous acknowledgements and before a new launch.
    private void saveAnchors() {
        if (router.pending!=null) return;
        String next=ShellStateCodec.history(s);
        if (next.equals(persistedHistory)) return;
        String prior=persistedHistory;
        persistedHistory=next;
        writer.write(HISTORY,next,ok->{
            if (!destroyed && !ok && next.equals(persistedHistory)) {
                persistedHistory=prior;
                retry=()->{ retry=null; saveAnchors(); render(); };
                if (active) render();
            }
        });
    }
    public void pause() {
        saveAnchors();
        generation++;
        active=false;
        remaining=0;
        Choreographer.getInstance().removeFrameCallback(frames);
        binding.demand(false);
        if (Build.VERSION.SDK_INT>=29 && thermal!=null) {
            activity.getSystemService(PowerManager.class).removeThermalStatusListener(
                    (PowerManager.OnThermalStatusChangedListener)thermal);
            thermal=null;
        }
    }
    public void destroy() { pause(); destroyed=true; }

    private String text(int id) { return activity.getString(id); }
    private String title(RouteKey key) { return titles[key.ordinal()]; }
    public String label(String value) {
        String[] ids=COMICS.choices();
        for (int i=0;i<ids.length;i++) if (ids[i].equals(value)) return categories[i];
        return Character.toUpperCase(value.charAt(0))+value.substring(1);
    }
    private boolean on(PreferenceKey key) { return "on".equals(s.values.get(key)); }
    private void configure() {
        t=new MantraTokens(activity,s.values.get(THEME),on(INK));
        c=new NativeControls(activity,t);
        left="left".equals(s.values.get(HANDEDNESS));
        compact=window.widthDp<360 || window.heightDp<480 ||
                activity.getResources().getConfiguration().fontScale>1.3f;
        boolean disabled=android.provider.Settings.Global.getFloat(activity.getContentResolver(),
                android.provider.Settings.Global.ANIMATOR_DURATION_SCALE,1)==0;
        policy.configure(limited || on(EFFECTS) || on(SAVER),
                disabled || on(INK) || "reduced".equals(s.values.get(MOTION)));
    }

    private void focus(View target) {
        int ticket=generation;
        target.post(()->{
            if (active && generation==ticket && target.isAttachedToWindow()) target.requestFocusFromTouch();
        });
    }
    private void hideKeyboard() {
        activity.getSystemService(android.view.inputmethod.InputMethodManager.class)
                .hideSoftInputFromWindow(window.getWindowToken(),0);
    }
    public boolean back() {
        if (window.ime) { hideKeyboard(); return true; }
        if (s.top()==SETTINGS && settings.back()) { render(); return true; }
        RouteKey from=s.top();
        if (!router.back()) return false;
        query="";
        activeQuery=false;
        settings=new SettingsView();
        retry=null;
        render();
        focus(from==SEARCH ? searchButton : from==DISCOVERY ? heading : opener);
        return true;
    }
    public void refresh() { hideKeyboard(); render(); }
    private void open(RouteKey key) {
        if (router.pending!=null || !router.open(key)) return;
        saveAnchors();
        measureAction();
        retry=null;
        render();
        focus(heading);
        if (key.root()) announce();
    }

    public void change(PreferenceKey key,String value) {
        if (key==MEDIA && !value.equals(s.medium())) saveAnchors();
        if (router.begin(key,value)) submit();
        else if (router.pending==null && key==MEDIA && s.top()==MENU) back();
    }
    private void select(boolean favorites,String category) {
        if (router.select(favorites,category)) submit();
    }
    private void submit() {
        measureAction();
        PreferenceKey key=router.pending;
        String value=router.proposed;
        retry=null;
        status.setOnClickListener(null);
        status.setClickable(false);
        status.setVisibility(View.VISIBLE);
        status.setText(R.string.saving);
        writer.write(key,value,ok->{
            if (destroyed) return;
            router.finish(ok);
            if (ok && key==HISTORY) persistedHistory=value;
            if (!ok) retry=()->change(key,value);
            if (!active) return;
            render();
            if (ok && s.child==null && (key==MEDIA || key==HISTORY)) announce();
            if (ok && key==MEDIA) focus(selectedMedia);
            if (ok && key==HISTORY && s.top()==LIBRARY) focus(selectedCategory);
            if (!ok) focus(status);
        });
    }
    private void announce() {
        int ticket=generation;
        String message=title(s.root)+", "+label(s.medium());
        if (s.root==LIBRARY) message+=", "+(s.current().favorites ?
                text(R.string.favorites) : label(s.category()));
        String committed=message;
        window.post(()->{ if (ticket==generation && active) window.announceForAccessibility(committed); });
    }

    private void render() {
        if (!active || window.widthDp==0) return;
        generation++;
        if (searchInput!=null && s.top()==SEARCH) {
            query=searchInput.getText().toString();
            activeQuery=searchInput.hasFocus();
            cursor=searchInput.getSelectionStart();
        }
        searchInput=null;
        configure();
        binding.demand(router.ownsBack());
        window.removeAllViews();
        window.setBackgroundColor(t.page);
        LinearLayout page=c.column();
        int width=window.widthDp;
        int margin=SafeWindowLayout.margin(width);
        boolean split=SafeWindowLayout.split(width);
        int cap=s.top()==SETTINGS && !split ? 720+2*margin : 1200;
        int gravity=Gravity.CENTER_HORIZONTAL;
        if (s.top()==MENU) {
            cap=compact ? width : 360;
            gravity=left ? Gravity.LEFT : Gravity.RIGHT;
            page.setBackgroundColor(t.panel);
        }
        page.setPadding(t.dp(margin),0,t.dp(margin),t.gap);
        window.addView(page,new FrameLayout.LayoutParams(t.dp(Math.min(cap,width)),-1,gravity));
        status=retry==null ? c.label(text(R.string.saving)) : c.action(text(R.string.retry),R.drawable.ic_status,retry);
        status.setAccessibilityLiveRegion(View.ACCESSIBILITY_LIVE_REGION_POLITE);
        if (retry==null && router.pending==null) status.setVisibility(View.GONE);
        page.addView(status);
        heading=c.heading(s.top()==ABOUT ? name : title(s.top()));
        if (s.child==null) roots(page);
        else {
            page.addView(c.action(text(s.top()==MENU ? R.string.close : R.string.back),R.drawable.ic_back,this::back));
            if (s.top()==SETTINGS) {
                page.addView(heading);
                page.addView(settings.build(c,this,s.values,split,policy.tier()),-1,-1);
            } else {
                LinearLayout body=scroll(page);
                body.addView(heading);
                if (s.top()==MENU) menu(body);
                else if (s.top()==SEARCH) search(body);
                else {
                    body.addView(c.label(tagline));
                    body.addView(c.label(text(R.string.font_notice)));
                }
            }
        }
    }

    private LinearLayout scroll(LinearLayout page) {
        ScrollView scroll=new ScrollView(activity);
        LinearLayout body=c.column();
        scroll.addView(body);
        page.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));
        return body;
    }
    private LinearLayout pair(LinearLayout parent) {
        LinearLayout row=c.column();
        if (!compact) row.setOrientation(LinearLayout.HORIZONTAL);
        parent.addView(row);
        return row;
    }
    private void add(LinearLayout row,View item) {
        if (row.getOrientation()==LinearLayout.VERTICAL) row.addView(item);
        else row.addView(item,new LinearLayout.LayoutParams(0,-2,1));
    }
    private View selectedMedia, searchButton, selectedCategory;
    private void media(LinearLayout body) {
        LinearLayout row=pair(body);
        for (String id:MEDIA.choices()) {
            boolean selected=id.equals(s.medium());
            View item=c.choice(label(id),selected,()->change(MEDIA,id));
            if (selected) selectedMedia=item;
            add(row,item);
        }
    }
    private View icon(int description,int icon,RouteKey key) {
        Button b=c.action("",0,()->open(key));
        b.setContentDescription(text(description));
        b.setCompoundDrawablesWithIntrinsicBounds(icon,0,0,0);
        b.setPadding(t.dp(12),0,0,0);
        return b;
    }
    private void roots(LinearLayout page) {
        LinearLayout body=scroll(page);
        LinearLayout header=new LinearLayout(activity);
        header.setLayoutDirection(View.LAYOUT_DIRECTION_LTR);
        header.setGravity(Gravity.CENTER_VERTICAL);
        heading.setTextDirection(View.TEXT_DIRECTION_LOCALE);
        opener=icon(R.string.open_menu,R.drawable.ic_menu,MENU);
        searchButton=icon(R.string.search,R.drawable.ic_search,SEARCH);
        header.addView(left ? opener : searchButton,t.target,t.row);
        header.addView(heading,new LinearLayout.LayoutParams(0,-2,1));
        header.addView(left ? searchButton : opener,t.target,t.row);
        body.addView(header);
        media(body);
        if (s.root==LIBRARY) {
            boolean fav=s.current().favorites;
            LinearLayout tabs=pair(body);
            add(tabs,c.choice(text(R.string.categories_tab),!fav,()->select(false,s.category())));
            selectedCategory=c.choice(text(R.string.favorites),fav,()->select(true,s.category()));
            add(tabs,selectedCategory);
            if (!fav) {
                LinearLayout chips=c.column();
                if (!compact) {
                    HorizontalScrollView strip=new HorizontalScrollView(activity);
                    chips.setOrientation(LinearLayout.HORIZONTAL);
                    strip.addView(chips);
                    body.addView(strip);
                } else body.addView(chips);
                for (String category:COMICS.choices()) {
                    RadioButton chip=c.choice(label(category),category.equals(s.category()),()->select(false,category));
                    if (chip.isChecked()) selectedCategory=chip;
                    chips.addView(chip,compact ? -1 : -2,-2);
                    if (!compact && chip.isChecked()) chip.post(()->chip.requestRectangleOnScreen(
                            new android.graphics.Rect(0,0,chip.getWidth(),chip.getHeight()),true));
                }
            }
            body.addView(c.label(fav ? text(R.string.empty_favorites) :
                    activity.getString(R.string.empty_library,s.medium())));

        } else {
            body.addView(c.label(text(R.string.empty_discovery)));
            unavailable(body,OFFICIAL_SOURCES);
        }
        restoreScroll(body,header);
        LinearLayout dock=new LinearLayout(activity);
        dock.setBackground(c.plate(t.panel,t.outline,t.dp(28)));
        for (RouteKey key:new RouteKey[]{LIBRARY,DISCOVERY}) {
            RadioButton choice=c.choice(title(key),key==s.root,()->open(key));
            choice.setCompoundDrawablesRelativeWithIntrinsicBounds(0,
                    key==LIBRARY ? R.drawable.ic_book_open : R.drawable.ic_source,0,0);
            choice.setSelected(key==s.root);
            add(dock,choice);
        }
        int available=window.widthDp-2*SafeWindowLayout.margin(window.widthDp);
        LinearLayout.LayoutParams params=new LinearLayout.LayoutParams(t.dp(Math.min(available,328)),-2);
        params.gravity=Gravity.CENTER_HORIZONTAL;
        if (window.heightDp<360) body.addView(dock,params);
        else page.addView(dock,params);
    }
    private void restoreScroll(LinearLayout body,View header) {
        ScrollView scroll=(ScrollView)body.getParent();
        ShellState.Memory memory=s.current();
        boolean library=s.root==LIBRARY;
        ShellState.Anchor anchor=library ? memory.library : memory.discovery;
        java.util.SortedMap<String,String> order=new java.util.TreeMap<>();
        String[] keys=library ? new String[]{"heading","media","tabs","category","empty"}
                : new String[]{"heading","media","empty","sources"};
        for (int i=0;i<body.getChildCount();i++) {
            int position=library && memory.favorites && i>=3 ? i+1 : i;
            body.getChildAt(i).setTag(keys[position]);
            order.put(Integer.toString(position),keys[position]);
        }
        int ticket=generation;
        scroll.post(()->{
            if (ticket!=generation || !active) return;
            View target=body.findViewWithTag(anchor.resolve(order));
            scroll.scrollTo(0,target.getTop()+anchor.offset);
            scroll.setOnScrollChangeListener((view,x,y,oldX,oldY)->{
                if (ticket!=generation || !active || router.pending!=null) return;
                View first=header;
                for (int i=1;i<body.getChildCount() && body.getChildAt(i).getTag()!=null;i++) {
                    View child=body.getChildAt(i);
                    if (child.getTop()>y) break;
                    first=child;
                }
                String key=(String)first.getTag();
                int index=java.util.Arrays.asList(keys).indexOf(key);
                ShellState.Anchor next=new ShellState.Anchor(key,Integer.toString(index),
                        Math.min(99999,y-first.getTop()));
                if (library) memory.library=next;
                else memory.discovery=next;
            });
        });
    }
    private void menu(LinearLayout body) {
        body.addView(c.label(text(R.string.media)));
        media(body);
        for (RouteKey key:RouteKey.values()) {
            if (key==MENU) continue;
            if (RouteRegistry.capability(key,ScopeCapability.Kind.ORDINARY)==RouteRegistry.Capability.READY)
                body.addView(c.action(title(key),0,()->open(key)));
            else unavailable(body,key);
        }
    }
    private void unavailable(LinearLayout body,RouteKey key) {
        RouteRegistry.Capability why=RouteRegistry.capability(key,ScopeCapability.Kind.ORDINARY);
        String reason=why.name().toLowerCase(java.util.Locale.ROOT).replace('_',' ');
        Button b=c.action(activity.getString(R.string.unavailable,title(key),reason),R.drawable.ic_status,()->{});
        b.setEnabled(false);
        b.setClickable(false);
        b.setFocusable(false);
        body.addView(b);
    }
    private void search(LinearLayout body) {
        EditText input=c.query(text(R.string.search));
        searchInput=input;
        input.setText(query);
        input.setSelection(Math.max(0,Math.min(cursor,query.length())));
        if (activeQuery) focus(input);
        body.addView(input);
        for (String scope:new String[]{"comics","novels","both"}) {
            body.addView(c.choice(label(scope),scope.equals(s.searchScope),()->{
                query=input.getText().toString();
                s.searchScope=scope;
                render();
            }));
        }
        body.addView(c.label(text(R.string.empty_search)));
    }
}
