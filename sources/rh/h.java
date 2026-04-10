package rh;

import android.R;
import android.annotation.SuppressLint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import bi.o;
import com.android.camera.fragment.A;
import com.google.android.material.search.k;
import java.lang.ref.WeakReference;
import java.util.Collection;
import m3.RunnableC2948D;
import miuix.animation.Folme;
import miuix.animation.base.AnimConfig;
import miuix.animation.controller.AnimState;
import miuix.animation.listener.TransitionListener;
import miuix.animation.listener.UpdateInfo;
import miuix.animation.property.ViewProperty;
import miuix.appcompat.app.AppCompatActivity;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
public abstract class h extends AbstractC3279a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AppCompatActivity f28040a;
    public View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f28041c;
    public View d;
    public View e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f28042f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public o f28043g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public GestureDetector f28044h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public FrameLayout.LayoutParams f28045i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public qh.e f28046j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f28048l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f28049m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f28050n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f28051o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f28053q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Drawable f28057u;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f28047k = 1.0f;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f28052p = true;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Handler f28054r = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f28055s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f28056t = true;

    public class a extends GestureDetector.SimpleOnGestureListener {
        public a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onSingleTapUp(MotionEvent motionEvent) {
            h hVar = h.this;
            if (hVar.f28052p && !hVar.f28055s && !hVar.f28040a.isFinishing()) {
                hVar.s();
                hVar.u();
                qh.e eVar = hVar.f28046j;
                if (eVar != null) {
                    eVar.h();
                }
                qh.e eVar2 = hVar.f28046j;
                if (eVar2 != null) {
                    eVar2.a(2);
                }
                hVar.r(2, true);
            }
            return true;
        }
    }

    public static class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference<h> f28059a;
        public WeakReference<AppCompatActivity> b;

        @Override // java.lang.Runnable
        public final void run() {
            h hVar = this.f28059a.get();
            AppCompatActivity appCompatActivity = this.b.get();
            if (hVar != null) {
                if (!hVar.t()) {
                    if (appCompatActivity != null) {
                        appCompatActivity.Ii();
                    }
                } else {
                    if (hVar.f28055s) {
                        return;
                    }
                    hVar.u();
                    qh.e eVar = hVar.f28046j;
                    if (eVar != null) {
                        eVar.h();
                    }
                    hVar.r(3, true);
                }
            }
        }
    }

    public static class c extends TransitionListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference<h> f28060a;
        public boolean b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f28061c;
        public boolean d;

        @Override // miuix.animation.listener.TransitionListener
        public final void onCancel(Object obj) {
            super.onCancel(obj);
            WeakReference<h> weakReference = this.f28060a;
            h hVar = weakReference == null ? null : weakReference.get();
            if (hVar != null) {
                h.p(hVar, obj);
            }
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onComplete(Object obj) {
            super.onComplete(obj);
            WeakReference<h> weakReference = this.f28060a;
            h hVar = weakReference == null ? null : weakReference.get();
            if (hVar != null) {
                h.p(hVar, obj);
            }
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onUpdate(Object obj, Collection<UpdateInfo> collection) {
            UpdateInfo updateInfoFindBy = UpdateInfo.findBy(collection, ViewProperty.TRANSLATION_Y);
            if (!this.b || updateInfoFindBy == null) {
                return;
            }
            h hVar = this.f28060a.get();
            if (this.d || updateInfoFindBy.getFloatValue() <= this.f28061c * 0.6f || hVar == null) {
                return;
            }
            this.d = true;
            i iVar = new i(hVar, 0);
            View view = hVar.f28041c;
            if (view != null) {
                view.post(iVar);
            } else {
                iVar.run();
            }
        }
    }

    public h(AppCompatActivity appCompatActivity) {
        this.f28040a = appCompatActivity;
        this.f28057u = Zh.d.g(appCompatActivity, R.attr.windowBackground);
    }

    public static void p(h hVar, Object obj) {
        if (TextUtils.equals("dismiss", obj.toString())) {
            View view = hVar.f28041c;
            if (view != null) {
                view.post(new j(hVar));
            } else {
                hVar.f28040a.Ii();
            }
        } else if (TextUtils.equals("init", obj.toString())) {
            RunnableC2948D runnableC2948D = new RunnableC2948D(hVar, 1);
            View view2 = hVar.f28041c;
            if (view2 != null) {
                view2.post(runnableC2948D);
            } else {
                runnableC2948D.run();
            }
        }
        hVar.f28055s = false;
    }

    @Override // qh.d
    public final void L4() {
        if (this.f28056t) {
            View view = this.d;
            Folme.useAt(view).state().to(new AnimState().add(ViewProperty.TRANSLATION_X, -200.0d), qh.c.c(0));
        }
    }

    @Override // qh.d
    public final void We() {
        if (this.f28056t) {
            View view = this.d;
            AnimState animState = new AnimState();
            ViewProperty viewProperty = ViewProperty.TRANSLATION_X;
            Folme.useAt(view).state().setTo(viewProperty, -200).to(animState.add(viewProperty, 0), qh.c.c(0));
        }
    }

    @Override // rh.AbstractC3279a
    public final boolean a() {
        boolean z4 = qh.b.f27775a;
        AppCompatActivity appCompatActivity = this.f28040a;
        if (!z4) {
            if (this.f28056t) {
                s();
                Handler handler = this.f28054r;
                b bVar = new b();
                bVar.f28059a = new WeakReference<>(this);
                bVar.b = new WeakReference<>(appCompatActivity);
                handler.postDelayed(bVar, 110L);
            } else {
                appCompatActivity.Ii();
                q();
            }
            return true;
        }
        WeakReference weakReference = new WeakReference(this);
        WeakReference weakReference2 = new WeakReference(appCompatActivity);
        h hVar = (h) weakReference.get();
        AppCompatActivity appCompatActivity2 = (AppCompatActivity) weakReference2.get();
        if (hVar != null) {
            if (hVar.t()) {
                if (!hVar.f28055s) {
                    hVar.u();
                    qh.e eVar = hVar.f28046j;
                    if (eVar != null) {
                        eVar.h();
                    }
                    hVar.r(3, true);
                }
            } else if (appCompatActivity2 != null) {
                appCompatActivity2.Ii();
                qh.b.c(appCompatActivity2, hVar.f28056t);
            }
        }
        return true;
    }

    @Override // rh.AbstractC3279a
    public final View b() {
        return this.d;
    }

    @Override // rh.AbstractC3279a
    public final ViewGroup.LayoutParams c() {
        return this.f28045i;
    }

    @Override // rh.AbstractC3279a
    public final void d() {
        this.d.setVisibility(8);
    }

    @Override // rh.AbstractC3279a
    public final void e() {
        this.f28041c.setVisibility(8);
    }

    @Override // rh.AbstractC3279a
    @SuppressLint({"ClickableViewAccessibility"})
    public final void f(View view, boolean z4) {
        this.b = view.findViewById(C3113a.h.sliding_drawer_handle);
        View viewFindViewById = view.findViewById(C3113a.h.action_bar_overlay_bg);
        this.f28041c = viewFindViewById;
        viewFindViewById.setVisibility(z4 ? 0 : 8);
        boolean zD = Zh.d.d(view.getContext(), R.attr.isLightTheme, true);
        this.d = view.findViewById(C3113a.h.action_bar_overlay_layout);
        this.f28042f = view.findViewById(C3113a.h.action_bar_overlay_floating_root);
        this.f28056t = z4;
        this.f28044h = new GestureDetector(view.getContext(), new a());
        this.f28042f.postDelayed(new k(this, 17), 500L);
        this.b.setOnTouchListener(new A(this, 1));
        this.d.post(new Qc.k(this, zD, 2));
        AppCompatActivity appCompatActivity = this.f28040a;
        appCompatActivity.getWindow().setBackgroundDrawableResource(C3113a.e.miuix_appcompat_transparent);
        if (this.f28056t || !Zh.h.d(appCompatActivity)) {
            this.d.setBackground(this.f28057u);
        } else {
            this.d.setBackground(new ColorDrawable(ViewCompat.MEASURED_STATE_MASK));
        }
        if (this.f28052p && this.f28056t) {
            this.b.setVisibility(0);
        } else {
            this.b.setVisibility(8);
        }
    }

    @Override // rh.AbstractC3279a
    public final void i() {
        if (this.f28056t && !qh.b.f27775a) {
            s();
        }
        if (!t()) {
            AppCompatActivity appCompatActivity = this.f28040a;
            appCompatActivity.Ii();
            if (qh.b.f27775a) {
                if (!appCompatActivity.b.q()) {
                    appCompatActivity.overridePendingTransition(C3113a.C0372a.miuix_appcompat_floating_window_anim_in_full_screen, C3113a.C0372a.miuix_appcompat_floating_window_anim_out_full_screen);
                } else if (qh.b.a(appCompatActivity)) {
                    if (Ih.o.e(appCompatActivity)) {
                        appCompatActivity.overridePendingTransition(C3113a.C0372a.miuix_appcompat_floating_window_enter_anim_auto_dpi, C3113a.C0372a.miuix_appcompat_floating_window_exit_anim_auto_dpi);
                    } else {
                        appCompatActivity.overridePendingTransition(C3113a.C0372a.miuix_appcompat_floating_window_enter_anim_auto_dpi_land, C3113a.C0372a.miuix_appcompat_floating_window_exit_anim_auto_dpi_land);
                    }
                } else if (Ih.o.e(appCompatActivity)) {
                    appCompatActivity.overridePendingTransition(C3113a.C0372a.miuix_appcompat_floating_window_enter_anim, C3113a.C0372a.miuix_appcompat_floating_window_exit_anim);
                } else {
                    appCompatActivity.overridePendingTransition(C3113a.C0372a.miuix_appcompat_floating_window_enter_anim_land, C3113a.C0372a.miuix_appcompat_floating_window_exit_anim_land);
                }
            }
        } else if (!this.f28055s) {
            u();
            qh.e eVar = this.f28046j;
            if (eVar != null) {
                eVar.h();
            }
            r(4, true);
        }
        q();
    }

    @Override // rh.AbstractC3279a
    public final ViewGroup j(View view, boolean z4) {
        int i10 = C3113a.j.miuix_appcompat_screen_floating_window;
        AppCompatActivity appCompatActivity = this.f28040a;
        ViewGroup viewGroup = (ViewGroup) View.inflate(appCompatActivity, i10, null);
        View viewFindViewById = viewGroup.findViewById(C3113a.h.action_bar_overlay_layout);
        View viewFindViewById2 = viewGroup.findViewById(C3113a.h.sliding_drawer_handle);
        if (viewFindViewById2 != null && (viewFindViewById2.getParent() instanceof ViewGroup)) {
            ((ViewGroup) viewFindViewById2.getParent()).removeView(viewFindViewById2);
        }
        if (view instanceof ViewGroup) {
            ((ViewGroup) view).addView(viewFindViewById2);
        }
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams.width, layoutParams.height, 17);
        this.f28045i = layoutParams2;
        if (z4) {
            ((ViewGroup.LayoutParams) layoutParams2).height = -2;
            ((ViewGroup.LayoutParams) layoutParams2).width = -2;
        } else {
            ((ViewGroup.LayoutParams) layoutParams2).width = -1;
            ((ViewGroup.LayoutParams) layoutParams2).height = -1;
        }
        viewGroup.removeView(viewFindViewById);
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(view);
        }
        this.f28051o = appCompatActivity.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_floating_window_background_radius);
        o oVar = new o(appCompatActivity);
        this.f28043g = oVar;
        oVar.setLayoutParams(this.f28045i);
        this.f28043g.addView(view);
        this.f28043g.setRadius(z4 ? this.f28051o : 0.0f);
        this.f28043g.invalidate();
        if (this.f28056t) {
            final float alpha = this.f28043g.getAlpha();
            this.f28043g.setAlpha(0.0f);
            this.f28043g.postDelayed(new Runnable() { // from class: rh.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f28039a.f28043g.setAlpha(alpha);
                }
            }, 90L);
        }
        viewGroup.addView(this.f28043g);
        this.e = this.f28043g;
        return viewGroup;
    }

    @Override // rh.AbstractC3279a
    public final void k(boolean z4) {
        this.f28052p = z4;
        if (z4 && this.f28056t) {
            this.b.setVisibility(0);
        } else {
            this.b.setVisibility(8);
        }
    }

    @Override // rh.AbstractC3279a
    public final void l(boolean z4) {
        this.f28056t = z4;
        AppCompatActivity appCompatActivity = this.f28040a;
        if (!bc.f.o(appCompatActivity.getIntent()) && Build.VERSION.SDK_INT >= 30) {
            appCompatActivity.setTranslucent(true);
        }
        if (this.f28041c != null && this.f28046j.d()) {
            this.f28041c.setVisibility(z4 ? 0 : 8);
        }
        if (this.f28043g != null) {
            float dimensionPixelSize = appCompatActivity.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_floating_window_background_radius);
            this.f28051o = dimensionPixelSize;
            o oVar = this.f28043g;
            if (!z4) {
                dimensionPixelSize = 0.0f;
            }
            oVar.setRadius(dimensionPixelSize);
            this.f28043g.invalidate();
        }
        if (this.d != null) {
            if (z4 || !Zh.h.d(appCompatActivity)) {
                this.d.setBackground(this.f28057u);
            } else {
                this.d.setBackground(new ColorDrawable(ViewCompat.MEASURED_STATE_MASK));
            }
        }
        View view = this.b;
        if (view != null) {
            if (this.f28052p && this.f28056t) {
                view.setVisibility(0);
            } else {
                view.setVisibility(8);
            }
        }
    }

    @Override // rh.AbstractC3279a
    public final void m(qh.e eVar) {
        this.f28046j = eVar;
    }

    @Override // rh.AbstractC3279a
    public final boolean n() {
        return true;
    }

    @Override // rh.AbstractC3279a
    public final void o() {
        this.d.setVisibility(0);
    }

    public void q() {
    }

    public final void r(int i10, boolean z4) {
        float f10;
        String str;
        int i11;
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            this.f28040a.runOnUiThread(new f(this, z4, i10, 0));
            return;
        }
        if (this.f28055s && z4) {
            return;
        }
        this.f28055s = true;
        if (z4) {
            i11 = (int) this.f28053q;
            str = "dismiss";
            f10 = 0.0f;
        } else {
            f10 = this.f28047k;
            str = "init";
            i11 = 0;
        }
        AnimConfig animConfigC = qh.c.c(z4 ? 2 : 1);
        c cVar = new c();
        cVar.d = false;
        cVar.f28060a = new WeakReference<>(this);
        cVar.b = z4;
        cVar.f28061c = i11;
        animConfigC.addListeners(cVar);
        AnimState animStateAdd = new AnimState(str).add(ViewProperty.TRANSLATION_Y, i11);
        AnimState animStateAdd2 = new AnimState(str).add(ViewProperty.ALPHA, f10);
        View view = this.e;
        if (view == null) {
            view = this.d;
        }
        Folme.useAt(view).state().to(animStateAdd, animConfigC);
        Folme.useAt(this.f28041c).state().to(animStateAdd2, new AnimConfig[0]);
    }

    @Override // qh.d
    public final void r9() {
        if (this.f28056t) {
            View view = this.d;
            if (view.isAttachedToWindow()) {
                qh.c.b(view);
            } else {
                view.post(new f7.b(view));
            }
        }
    }

    public final void s() {
        qh.e eVar;
        if (qh.b.f27775a || (eVar = this.f28046j) == null || !this.f28052p) {
            return;
        }
        eVar.g(this.f28040a);
    }

    public final boolean t() {
        qh.e eVar;
        return this.f28056t && ((eVar = this.f28046j) == null || eVar.f());
    }

    public final void u() {
        View view = this.e;
        if (view == null) {
            view = this.d;
        }
        this.f28053q = ((this.f28042f.getHeight() - view.getHeight()) / 2) + view.getHeight();
    }
}
