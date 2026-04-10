package ui;

import A.RunnableC0578j1;
import Ih.n;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.DataSetObserver;
import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.view.DisplayCutout;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.fragment.beauty.E;
import com.android.camera.ui.U;
import com.android.camera2.compat.theme.custom.mm.top.N;
import java.lang.ref.WeakReference;
import java.lang.reflect.Array;
import miuix.animation.Folme;
import miuix.animation.FolmeEase;
import miuix.animation.base.AnimConfig;
import miuix.animation.controller.AnimState;
import miuix.animation.property.ViewProperty;
import miuix.animation.utils.EaseManager;
import miuix.smooth.SmoothFrameLayout2;
import miuix.springback.view.SpringBackLayout;
import miuix.view.HapticCompat;
import qi.C3197a;
import qi.C3198b;
import ri.C3283b;
import ri.InterfaceC3282a;
import si.C3357a;
import ui.C3436d;

/* JADX INFO: renamed from: ui.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public class C3440h extends PopupWindow {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f28882V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f28883W;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public float f28884Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public int f28885Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f28886a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f28887a0;
    public View b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f28888b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f28889c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public C3436d f28890c0;
    public final C3283b d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f28891d0;
    public InterfaceC3282a e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f28892e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ListView f28893f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final a f28894f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SpringBackLayout f28895g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f28896g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public WeakReference<View> f28897h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final b f28898h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public WeakReference<View> f28899i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f28900j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f28901k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f28902l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f28903m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final g f28904n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Context f28905o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f28906p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f28907q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f28908r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f28909s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f28910t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public PopupWindow.OnDismissListener f28911u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f28912w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public AdapterView.OnItemClickListener f28913x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final boolean f28914y;

    /* JADX INFO: renamed from: ui.h$a */
    public class a extends DataSetObserver {
        public a() {
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
            View viewI;
            C3440h c3440h = C3440h.this;
            c3440h.f28904n.getClass();
            if (!c3440h.isShowing() || (viewI = c3440h.i()) == null) {
                return;
            }
            viewI.post(new RunnableC0578j1(12, this, viewI));
        }
    }

    /* JADX INFO: renamed from: ui.h$b */
    public class b implements ViewTreeObserver.OnGlobalLayoutListener {
        public b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            C3440h c3440h = C3440h.this;
            View viewI = c3440h.i();
            if (viewI != null) {
                c3440h.y(c3440h.d);
                c3440h.x(viewI);
            }
        }
    }

    /* JADX INFO: renamed from: ui.h$c */
    public class c implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f28917a;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public c(View view) {
            this.f28917a = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(@NonNull View view) {
            C3440h c3440h = C3440h.this;
            c3440h.y(c3440h.d);
            this.f28917a.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(@NonNull View view) {
        }
    }

    /* JADX INFO: renamed from: ui.h$d */
    public class d implements View.OnLayoutChangeListener {
        public d() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            C3440h c3440h = C3440h.this;
            boolean zB = c3440h.f28893f.getAdapter() != null ? c3440h.e.b(i13 - i11, c3440h.d) : true;
            c3440h.f28895g.setEnabled(zB);
            c3440h.f28893f.setVerticalScrollBarEnabled(zB);
        }
    }

    /* JADX INFO: renamed from: ui.h$e */
    public class e implements View.OnTouchListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f28919a = -1;

        public e() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            int firstVisiblePosition;
            int i10;
            View childAt;
            int x2 = (int) motionEvent.getX();
            int y10 = (int) motionEvent.getY();
            C3440h c3440h = C3440h.this;
            int iPointToPosition = c3440h.f28893f.pointToPosition(x2, y10);
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action == 1 || action == 3 || action == 6) {
                    this.f28919a = -1;
                    c3440h.f28893f.postDelayed(new N(view, 2), ViewConfiguration.getPressedStateDuration());
                }
            } else if (iPointToPosition != -1 && (firstVisiblePosition = iPointToPosition - c3440h.f28893f.getFirstVisiblePosition()) != (i10 = this.f28919a)) {
                if (i10 != -1 && (childAt = c3440h.f28893f.getChildAt(i10)) != null) {
                    childAt.setPressed(false);
                }
                c3440h.f28893f.getChildAt(firstVisiblePosition).setPressed(true);
                this.f28919a = firstVisiblePosition;
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: ui.h$f */
    public class f extends FrameLayout {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C3440h f28920a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Context context, C3440h c3440h) {
            super(context);
            this.f28920a = c3440h;
        }

        @Override // android.view.View
        public final void onConfigurationChanged(Configuration configuration) {
            int i10;
            Activity activity;
            super.onConfigurationChanged(configuration);
            C3440h c3440h = this.f28920a;
            if (c3440h.f28887a0) {
                c3440h.dismiss();
                return;
            }
            View viewI = c3440h.i();
            if (c3440h.isShowing() && c3440h.f28883W && (i10 = configuration.densityDpi) != c3440h.f28882V) {
                c3440h.f28882V = i10;
                c3440h.w(null);
                Context baseContext = c3440h.f28905o;
                while (true) {
                    if (!(baseContext instanceof ContextWrapper)) {
                        activity = null;
                        break;
                    } else {
                        if (baseContext instanceof Activity) {
                            activity = (Activity) baseContext;
                            break;
                        }
                        baseContext = ((ContextWrapper) baseContext).getBaseContext();
                    }
                }
                if (activity != null && !activity.isDestroyed() && !activity.isFinishing()) {
                    PopupWindow.OnDismissListener onDismissListener = c3440h.f28911u;
                    c3440h.f28911u = null;
                    c3440h.dismiss();
                    c3440h.f28911u = onDismissListener;
                    c3440h.f28886a.removeAllViews();
                    c3440h.b = null;
                    if (c3440h.m(viewI)) {
                        c3440h.showAsDropDown(viewI);
                    }
                }
            }
            if (viewI != null && !c3440h.f28896g0) {
                c3440h.f28896g0 = true;
                viewI.getViewTreeObserver().addOnGlobalLayoutListener(c3440h.f28898h0);
            }
            c3440h.f28904n.getClass();
        }

        @Override // android.view.ViewGroup, android.view.View
        public final void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            this.f28920a.h();
        }
    }

    /* JADX INFO: renamed from: ui.h$g */
    public static class g {
        @NonNull
        public final String toString() {
            return "ContentSize{ w= 0 h= 0 }";
        }
    }

    public C3440h(Context context, View view) {
        super(context);
        this.f28908r = -1;
        this.f28909s = -1;
        this.f28910t = true;
        this.f28912w = 0;
        this.f28914y = true;
        this.f28883W = false;
        this.f28884Y = Float.MAX_VALUE;
        this.f28885Z = 2;
        this.f28887a0 = false;
        this.f28888b0 = false;
        this.f28891d0 = true;
        this.f28894f0 = new a();
        this.f28896g0 = false;
        this.f28898h0 = new b();
        this.f28905o = context;
        this.f28882V = context.getResources().getConfiguration().densityDpi;
        setBackgroundDrawable(null);
        w(view);
        this.d = new C3283b();
        this.e = new Ag.c();
        if (view != null) {
            q(view);
        }
        this.f28904n = new g();
        setFocusable(true);
        setOutsideTouchable(true);
        f fVar = new f(context, this);
        this.f28886a = fVar;
        fVar.setClipChildren(false);
        fVar.setClipToPadding(false);
        fVar.setOnClickListener(new X1.f(this, 5));
        l();
        setClippingEnabled(false);
        super.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: ui.g
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                PopupWindow.OnDismissListener onDismissListener = this.f28881a.f28911u;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss();
                }
            }
        });
        float f10 = context.getResources().getDisplayMetrics().density;
        this.f28912w = context.getResources().getColor(C3198b.miuix_appcompat_drop_down_menu_spot_shadow_color);
        if (Ih.h.f3821a) {
            this.f28906p = (int) (f10 * 32.0f);
        } else {
            this.f28906p = Zh.d.f(context, C3197a.popupWindowElevation);
            this.f28907q = context.getResources().getDimensionPixelSize(qi.c.miuix_appcompat_menu_popup_extra_elevation);
        }
        this.f28884Y = Zh.d.h(context, C3197a.popupWindowDimAmount, Float.MAX_VALUE);
    }

    public static int f(int i10, @NonNull Rect rect, @NonNull Rect rect2, int i11) {
        int absoluteGravity = Gravity.getAbsoluteGravity(i10, i11) & 112;
        int i12 = 48;
        if (Math.abs(rect2.centerY() - rect.centerY()) <= 10 ? absoluteGravity == 80 : rect2.centerY() <= rect.centerY()) {
            i12 = 80;
        }
        return Math.abs(rect2.centerX() - rect.centerX()) > 10 ? rect2.centerX() > rect.centerX() ? i12 | 3 : i12 | 5 : i12;
    }

    public void c(int i10) {
        if (i10 != -1) {
            this.d.f28069i = i10;
        }
    }

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        int i10 = 1;
        h();
        C3436d c3436d = this.f28890c0;
        if (c3436d == null) {
            super.dismiss();
        } else {
            this.f28892e0 = true;
            U u10 = new U(this, i10);
            View view = c3436d.e;
            if (view == null || !view.isAttachedToWindow() || view.getParent() == null) {
                u10.run();
            } else {
                c3436d.f28861l = true;
                if (view instanceof ViewGroup) {
                    Folme.use(view).to(ViewProperty.ALPHA, Float.valueOf(0.0f), new AnimConfig().setEase(EaseManager.getStyle(1, 150.0f)).addListeners(new C3438f(c3436d)));
                    AnimState animStateAdd = new AnimState().add(C3436d.f28851o, 0.0d);
                    C3436d.c cVar = C3436d.f28852p;
                    AnimState animStateAdd2 = animStateAdd.add(cVar, 0.0d);
                    AnimConfig animConfig = c3436d.b;
                    animConfig.setSpecial(cVar, FolmeEase.sinOut(150L), new float[0]);
                    animConfig.addListeners(new O5.a(i10, c3436d, u10));
                    Folme.useValue(c3436d).to(animStateAdd2, animConfig);
                }
            }
        }
        C3357a.f28377a.remove(C3357a.a(this.f28905o));
    }

    public final void e(View view) {
        WindowManager.LayoutParams layoutParams;
        if (view == null || (layoutParams = (WindowManager.LayoutParams) view.getLayoutParams()) == null) {
            return;
        }
        layoutParams.flags |= this.f28885Z;
        float f10 = this.f28884Y;
        if (f10 == Float.MAX_VALUE) {
            f10 = Zh.h.d(view.getContext()) ? 0.6f : 0.3f;
        }
        layoutParams.dimAmount = f10;
        ((WindowManager) view.getContext().getSystemService("window")).updateViewLayout(view, layoutParams);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: ui.h */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.widget.ListAdapter, java.lang.Object] */
    public final void g() {
        Log.d("PopupWindow", "computePopupContentSize");
        ?? r02 = this.f28889c;
        C3283b c3283b = this.d;
        if (r02 != 0) {
            c3283b.f28074n = k(r02, this.f28905o);
        } else if (this.b != null) {
            c3283b.f28075o.set(0, 0, 0, 0);
            this.b.measure(0, 0);
            c3283b.f28075o.set(0, 0, this.b.getMeasuredWidth(), this.b.getMeasuredHeight());
        }
        this.e.a(c3283b);
    }

    public final int getHorizontalOffset() {
        return this.d.f28070j;
    }

    public final int getVerticalOffset() {
        return this.d.f28071k;
    }

    public final void h() {
        WeakReference<View> weakReference;
        if (this.f28896g0 && (weakReference = this.f28899i) != null) {
            this.f28896g0 = false;
            weakReference.get().getViewTreeObserver().removeOnGlobalLayoutListener(this.f28898h0);
        }
        this.f28899i = null;
    }

    @Nullable
    public final View i() {
        WeakReference<View> weakReference = this.f28899i;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final View j() {
        WeakReference<View> weakReference = this.f28897h;
        if (weakReference != null && weakReference.get() != null) {
            return this.f28897h.get();
        }
        WeakReference<View> weakReference2 = this.f28899i;
        if (weakReference2 != null) {
            return weakReference2.get().getRootView();
        }
        return null;
    }

    public int[][] k(ListAdapter listAdapter, Context context) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.d.f28064a, Integer.MIN_VALUE);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int count = listAdapter.getCount();
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, count, 2);
        int i10 = 0;
        FrameLayout frameLayout = null;
        View view = null;
        for (int i11 = 0; i11 < count; i11++) {
            int itemViewType = listAdapter.getItemViewType(i11);
            if (itemViewType != i10) {
                view = null;
                i10 = itemViewType;
            }
            if (frameLayout == null) {
                frameLayout = new FrameLayout(context);
            }
            view = listAdapter.getView(i11, view, frameLayout);
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iArr[i11][0] = view.getMeasuredWidth();
            iArr[i11][1] = view.getMeasuredHeight();
        }
        return iArr;
    }

    public void l() {
        super.setContentView(this.f28886a);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v15, resolved type: android.widget.ListView */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v9, types: [android.widget.ListAdapter, java.lang.Object] */
    public boolean m(View view) {
        if (view == null) {
            Log.e("PopupWindow", "show: anchor is null");
            return false;
        }
        boolean localVisibleRect = view.getLocalVisibleRect(new Rect());
        if (!this.f28888b0 && !localVisibleRect) {
            return false;
        }
        this.f28899i = new WeakReference<>(view);
        C3283b c3283b = this.d;
        y(c3283b);
        if (c3283b.b <= 0 || c3283b.f28064a <= 0 || c3283b.f28065c <= 0) {
            return false;
        }
        if (s()) {
            setElevation(this.f28906p + this.f28907q);
        }
        View view2 = this.b;
        Context context = this.f28905o;
        if (view2 == null) {
            this.b = LayoutInflater.from(context).inflate(qi.f.miuix_appcompat_drop_down_popup_list, (ViewGroup) null);
            Drawable drawableG = Zh.d.g(context, C3197a.immersionWindowBackground);
            if (drawableG != null) {
                this.b.setBackground(drawableG);
            }
            this.f28895g = (SpringBackLayout) this.b.findViewById(qi.e.spring_back);
            this.b.addOnLayoutChangeListener(new d());
            this.f28891d0 = false;
        }
        f fVar = this.f28886a;
        if (fVar.getChildCount() != 1 || fVar.getChildAt(0) != this.b) {
            fVar.removeAllViews();
            fVar.addView(this.b);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            layoutParams.gravity = 16;
            layoutParams.setMargins(35, 35, 35, 35);
        }
        ListView listView = (ListView) this.b.findViewById(R.id.list);
        this.f28893f = listView;
        if (listView != null) {
            listView.setOnTouchListener(new e());
            this.f28893f.setOnItemClickListener(new E(this, 2));
            this.f28893f.setAdapter((ListAdapter) this.f28889c);
        }
        g();
        setWidth(c3283b.f28067g);
        if (this.f28914y) {
            ((InputMethodManager) context.getApplicationContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
        if (!this.f28891d0 && this.f28890c0 == null) {
            this.f28890c0 = new C3436d(this.b);
            C3436d.f28851o.setMinVisibleChange(-1.0f);
            float f10 = this.f28884Y;
            if (f10 == Float.MAX_VALUE) {
                f10 = Zh.h.d(context) ? 0.6f : 0.3f;
            }
            C3436d c3436d = this.f28890c0;
            c3436d.f28859j = f10;
            c3436d.f28862m = this.f28885Z;
        }
        return true;
    }

    public final void n(int i10, View view) {
        if (s()) {
            if (Ih.h.f3821a) {
                float f10 = view.getContext().getResources().getDisplayMetrics().density;
                Ih.h.a(view, this.f28912w, f10 * 0.0f, f10 * 26.0f, this.f28906p, 1.0f);
                return;
            }
            view.setElevation(i10);
            Context context = this.f28905o;
            if (Ih.a.f(context)) {
                view.setOutlineProvider(null);
            } else {
                view.setOutlineProvider(new C3441i());
                view.setOutlineSpotShadowColor(context.getColor(C3198b.miuix_appcompat_drop_down_menu_spot_shadow_color));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.widget.Adapter, java.lang.Object] */
    public void o(ListAdapter listAdapter) {
        ?? r02 = this.f28889c;
        a aVar = this.f28894f0;
        if (r02 != 0) {
            r02.unregisterDataSetObserver(aVar);
        }
        this.f28889c = listAdapter;
        listAdapter.registerDataSetObserver(aVar);
    }

    public final void p(@NonNull View view) {
        if (i() != view) {
            h();
        }
        Zh.h.b(view, this.d.f28077q);
        this.f28899i = new WeakReference<>(view);
    }

    public final void q(View view) {
        if (view == null) {
            return;
        }
        this.f28897h = new WeakReference<>(view);
        if (view.isAttachedToWindow()) {
            y(this.d);
        } else {
            view.addOnAttachStateChangeListener(new c(view));
        }
    }

    public void r(InterfaceC3282a interfaceC3282a) {
        this.e = interfaceC3282a;
    }

    public final boolean s() {
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.f28905o.getSystemService("accessibility");
        boolean z4 = accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled();
        if (this.f28910t) {
            return Build.VERSION.SDK_INT > 29 || z4;
        }
        return false;
    }

    @Override // android.widget.PopupWindow
    public final void setAnimationStyle(int i10) {
        this.f28909s = i10;
        super.setAnimationStyle(i10);
    }

    @Override // android.widget.PopupWindow
    public final void setContentView(View view) {
        if (view instanceof SmoothFrameLayout2) {
            this.b = view;
        } else {
            SmoothFrameLayout2 smoothFrameLayout2 = new SmoothFrameLayout2(this.f28905o, null);
            smoothFrameLayout2.setCornerRadius(r1.getResources().getDimensionPixelSize(qi.c.miuix_appcompat_drop_down_menu_radius));
            smoothFrameLayout2.addView(view);
            this.b = smoothFrameLayout2;
        }
        f fVar = this.f28886a;
        fVar.removeAllViews();
        fVar.addView(this.b);
        r(new Ag.d());
        setClippingEnabled(true);
        super.setContentView(fVar);
    }

    public final void setHorizontalOffset(int i10) {
        C3283b c3283b = this.d;
        c3283b.f28072l = true;
        c3283b.f28070j = i10;
    }

    @Override // android.widget.PopupWindow
    public final void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.f28911u = onDismissListener;
    }

    public final void setVerticalOffset(int i10) {
        C3283b c3283b = this.d;
        c3283b.f28073m = true;
        c3283b.f28071k = i10;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.PopupWindow
    public void showAsDropDown(@NonNull View view) {
        int iF;
        this.f28883W = true;
        StringBuilder sb2 = new StringBuilder("showAsDropDown popupwindowspec:");
        C3283b c3283b = this.d;
        sb2.append(c3283b);
        Log.d("PopupWindow", sb2.toString());
        Rect rect = c3283b.f28077q;
        int iC = this.e.c(c3283b);
        int iG = this.e.g(c3283b);
        int i10 = c3283b.f28067g;
        int i11 = c3283b.f28068h;
        Rect rect2 = new Rect();
        rect2.set(0, 0, i10, i11);
        setWidth(i10);
        setHeight(i11);
        Log.d("PopupWindow", "showWithAnchor getWidth " + i10 + " getHeight " + i11);
        rect2.offsetTo(iC, iG);
        if (this.f28909s == -1) {
            iF = this.f28908r;
            if (iF == -1) {
                iF = f(c3283b.f28069i, c3283b.f28077q, rect2, view.getLayoutDirection());
            }
        } else {
            iF = 0;
        }
        if (!isShowing()) {
            HapticCompat.d(miuix.view.g.f26597A, view, miuix.view.g.f26613n);
        }
        t(iF);
        View viewJ = j();
        if (viewJ != null) {
            super.showAtLocation(viewJ, 0, iC, iG);
        }
        n(this.f28906p + this.f28907q, this.b);
        f fVar = this.f28886a;
        fVar.setElevation(0.0f);
        if (this.f28891d0 || this.f28890c0 == null) {
            e(fVar.getRootView());
        }
        C3357a.b(this.f28905o, this);
    }

    @Override // android.widget.PopupWindow
    public void showAtLocation(View view, int i10, int i11, int i12) {
        int width;
        int height;
        if (view == null) {
            Log.e("PopupWindow", "showAtLocation: parent is null");
            return;
        }
        this.f28883W = false;
        Rect rect = new Rect();
        Zh.h.b(view, rect);
        int width2 = getWidth();
        g gVar = this.f28904n;
        if (width2 > 0) {
            width = getWidth();
        } else {
            gVar.getClass();
            width = 0;
        }
        if (getHeight() > 0) {
            height = getHeight();
        } else {
            gVar.getClass();
            height = 0;
        }
        Rect rect2 = new Rect();
        rect2.set(i11, i12, width + i11, height + i12);
        int iF = this.f28909s == -1 ? f(0, rect, rect2, view.getLayoutDirection()) : 0;
        boolean zIsShowing = isShowing();
        f fVar = this.f28886a;
        if (!zIsShowing) {
            HapticCompat.d(miuix.view.g.f26597A, fVar, miuix.view.g.f26613n);
        }
        super.showAtLocation(view, i10, i11, i12);
        n(this.f28906p + this.f28907q, this.b);
        fVar.setElevation(0.0f);
        if (this.f28891d0 || this.f28890c0 == null) {
            e(fVar.getRootView());
        }
        t(iF);
        C3357a.b(this.f28905o, this);
    }

    public void t(int i10) {
        if (this.f28890c0 != null && !this.f28891d0) {
            float f10 = this.f28884Y;
            if (f10 == Float.MAX_VALUE) {
                f10 = Zh.h.d(this.f28905o) ? 0.6f : 0.3f;
            }
            C3436d c3436d = this.f28890c0;
            c3436d.f28859j = f10;
            View view = c3436d.e;
            if (view == null || view.getParent() == null) {
                return;
            }
            c3436d.f28861l = true;
            view.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserverOnPreDrawListenerC3437e(c3436d, i10, view.getLayoutDirection()));
            return;
        }
        int i11 = qi.g.Animation_PopupWindow_ImmersionMenu;
        if (i10 == 51) {
            i11 = qi.g.Animation_PopupWindow_ImmersionMenu_LeftTop;
        } else if (i10 == 83) {
            i11 = qi.g.Animation_PopupWindow_ImmersionMenu_LeftBottom;
        } else if (i10 == 53) {
            i11 = qi.g.Animation_PopupWindow_ImmersionMenu_RightTop;
        } else if (i10 == 85) {
            i11 = qi.g.Animation_PopupWindow_ImmersionMenu_RightBottom;
        } else if (i10 == 48) {
            i11 = qi.g.Animation_PopupWindow_ImmersionMenu_Top;
        } else if (i10 == 80) {
            i11 = qi.g.Animation_PopupWindow_ImmersionMenu_Bottom;
        } else if (i10 == 17) {
            i11 = qi.g.Animation_PopupWindow_ImmersionMenu_Center;
        }
        super.setAnimationStyle(i11);
    }

    public final void u(FrameLayout frameLayout) {
        f fVar = this.f28886a;
        fVar.removeAllViews();
        fVar.addView(frameLayout);
        this.b = frameLayout;
        super.setContentView(fVar);
    }

    public final void v(int i10, View view, int i11) {
        super.showAtLocation(view, 0, i10, i11);
    }

    public final void w(View view) {
        if (view == null) {
            view = j();
        }
        Context context = this.f28905o;
        Resources resources = context.getResources();
        n nVarA = Ih.a.a(context);
        Ih.a.k(context, nVarA, null, false);
        Point point = nVarA.f3835c;
        int width = view != null ? view.getWidth() : point.x;
        int height = view != null ? view.getHeight() : point.y;
        this.f28900j = Math.min(width, resources.getDimensionPixelSize(qi.c.miuix_popup_window_max_width));
        this.f28901k = Math.min(width, resources.getDimensionPixelSize(qi.c.miuix_popup_window_min_width));
        this.f28902l = Math.min(height, resources.getDimensionPixelSize(qi.c.miuix_popup_window_max_height));
        this.f28903m = resources.getDimensionPixelSize(qi.c.miuix_popup_window_safe_margin);
    }

    public void x(@NonNull View view) {
        if (isShowing()) {
            g();
            C3283b c3283b = this.d;
            Zh.h.b(view, c3283b.f28077q);
            int iC = this.e.c(c3283b);
            int iG = this.e.g(c3283b);
            setWidth(c3283b.f28067g);
            setHeight(c3283b.f28068h);
            update(iC, iG, c3283b.f28067g, c3283b.f28068h);
            if (this.f28890c0 != null) {
                int iF = f(0, c3283b.f28077q, new Rect(iC, iG, c3283b.f28067g + iC, c3283b.f28068h + iG), view.getLayoutDirection());
                C3436d c3436d = this.f28890c0;
                if (c3436d.f28861l) {
                    return;
                }
                View view2 = c3436d.e;
                Rect rect = new Rect(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
                C3436d.e eVar = c3436d.f28858i;
                if (eVar != null) {
                    Rect rectA = eVar.a(iF, view2.getLayoutDirection(), rect);
                    eVar.e = rect.left;
                    eVar.f28867f = rect.top;
                    eVar.f28868g = rect.right;
                    eVar.f28869h = rect.bottom;
                    eVar.f28865a = rectA.left;
                    eVar.b = rectA.top;
                    eVar.f28866c = rectA.right;
                    eVar.d = rectA.bottom;
                }
            }
        }
    }

    public final void y(C3283b c3283b) {
        View viewI = i();
        View viewJ = j();
        if (viewI == null || viewJ == null) {
            return;
        }
        int i10 = this.f28903m;
        Rect rect = new Rect();
        rect.set(i10, 0, i10, i10);
        Rect rect2 = new Rect();
        Zh.h.b(viewJ, rect2);
        int i11 = Build.VERSION.SDK_INT;
        WindowInsets rootWindowInsets = viewJ.getRootWindowInsets();
        if (rootWindowInsets != null) {
            if (i11 >= 30) {
                Insets insets = rootWindowInsets.getInsets(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout());
                rect.set(insets.left, insets.top, insets.right, insets.bottom);
            } else {
                Rect rect3 = new Rect();
                DisplayCutout displayCutout = rootWindowInsets.getDisplayCutout();
                if (displayCutout != null) {
                    rect3.set(displayCutout.getSafeInsetLeft(), displayCutout.getSafeInsetTop(), displayCutout.getSafeInsetRight(), displayCutout.getSafeInsetBottom());
                }
                rect.set(Math.max(rect3.left, rootWindowInsets.getSystemWindowInsetLeft()), Math.max(rect3.top, rootWindowInsets.getSystemWindowInsetTop()), Math.max(rect3.right, rootWindowInsets.getSystemWindowInsetRight()), Math.max(rect3.bottom, rootWindowInsets.getSystemWindowInsetBottom()));
            }
        }
        Context context = this.f28905o;
        n nVarD = Ih.a.d(context, null);
        rect.left = Math.max(i10, rect.left - rect2.left);
        int i12 = rect.right;
        Point point = nVarD.f3835c;
        rect.right = Math.max(i10, i12 - Math.max(0, point.x - rect2.right));
        rect.top = Math.max(i10, rect.top - rect2.top);
        rect.bottom = Math.max(i10, rect.bottom - Math.max(0, point.y - rect2.bottom));
        Zh.h.b(viewJ, c3283b.f28076p);
        Zh.h.b(viewI, c3283b.f28077q);
        Rect rect4 = c3283b.f28076p;
        Point pointE = Ih.a.e(context);
        rect4.set(Math.max(0, rect4.left), Math.max(0, rect4.top), Math.min(pointE.x, rect4.right), Math.min(pointE.y, rect4.bottom));
        int iMin = Math.min(this.f28900j, (rect4.width() - rect.left) - rect.right);
        int iMin2 = Math.min(this.f28901k, (rect4.width() - rect.left) - rect.right);
        int iMin3 = Math.min(this.f28902l, (rect4.height() - rect.top) - rect.bottom);
        c3283b.f28078r = rect;
        c3283b.f28064a = iMin;
        c3283b.b = iMin2;
        c3283b.f28065c = iMin3;
        c3283b.f28079s = viewJ.getLayoutDirection();
    }

    @Override // android.widget.PopupWindow
    public final void showAsDropDown(View view, int i10, int i11) {
        setHorizontalOffset(i10);
        setVerticalOffset(i11);
        showAsDropDown(view);
    }

    @Override // android.widget.PopupWindow
    public final void showAsDropDown(View view, int i10, int i11, int i12) {
        setHorizontalOffset(i10);
        setVerticalOffset(i11);
        c(i12);
        showAsDropDown(view);
    }
}
