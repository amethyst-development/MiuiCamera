package com.android.camera.fragment.bottom;

import A.C0534a2;
import A.C0564g2;
import A.C0581k;
import A.C0589l2;
import A.C0598n1;
import A.C0607p0;
import A.C0611q;
import A.C0628t2;
import A.C0635v;
import A.C0644w3;
import A.G;
import A.J;
import A.J0;
import A.M0;
import A.N0;
import A.O;
import A.RunnableC0568h1;
import A.S;
import A3.C0;
import A3.C0671c2;
import A3.C0742y;
import A3.U;
import A3.V;
import Eg.E0;
import F3.f;
import L2.l;
import M.i;
import O1.w;
import P5.C0998h;
import S3.g;
import V3.D0;
import V3.InterfaceC1065d0;
import V3.InterfaceC1075i0;
import V3.InterfaceC1086o;
import V3.InterfaceC1092r0;
import V3.Y;
import V3.j1;
import V3.x1;
import V9.a;
import X.h;
import Xb.C1116f;
import Xb.C1120j;
import android.content.Context;
import android.os.Bundle;
import android.os.Trace;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import b0.D;
import b0.W;
import com.android.camera.ActivityBase;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.data.data.o;
import com.android.camera.features.mode.capture.A;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.bottom.FragmentBottomPopupTips;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.module.Camera2Module;
import com.android.camera.ui.ColorImageView;
import com.android.camera.ui.DragLayout;
import com.android.camera.ui.I;
import com.android.camera.ui.InterfaceC1594z;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import d3.k;
import d3.m;
import e0.q;
import g5.InterfaceC2632a;
import io.reactivex.Completable;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import j6.C2802g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import p2.C3132a;
import p2.c;
import p2.d;
import p2.e;
import p2.g;
import p2.j;
import s0.C3290b;
import s0.C3294f;
import s4.e;
import ui.C3435c;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentBottomPopupTips extends BaseFragment implements InterfaceC1086o, Y, DragLayout.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public FrameLayout f13756a;
    public ImageView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ImageView f13757c;
    public ImageView d;
    public ImageView e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ImageView f13758f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ImageView f13760h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public FrameLayout f13761i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public FrameLayout f13762j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Disposable f13763k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Disposable f13764l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public View f13765m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public TextView f13766n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f13767o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public C3435c f13768p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Optional<U1.c> f13770r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public h f13771s;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f13759g = new HashMap(6);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C1120j f13769q = new C1120j();

    public class a implements Observer<p2.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final HashMap f13772a = new HashMap();

        public a() {
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            HashMap map = this.f13772a;
            boolean zIsEmpty = map.isEmpty();
            FragmentBottomPopupTips fragmentBottomPopupTips = FragmentBottomPopupTips.this;
            if (zIsEmpty) {
                fragmentBottomPopupTips.f13761i.removeAllViews();
                fragmentBottomPopupTips.f13761i.setVisibility(8);
                return;
            }
            ArrayList arrayList = new ArrayList(fragmentBottomPopupTips.f13761i.getChildCount());
            for (int i10 = 0; i10 < fragmentBottomPopupTips.f13761i.getChildCount(); i10++) {
                View childAt = fragmentBottomPopupTips.f13761i.getChildAt(i10);
                int i11 = childAt.getTag() instanceof p2.c ? ((p2.c) childAt.getTag()).e : -1;
                p2.c cVar = (p2.c) map.get(Integer.valueOf(i11));
                if (cVar == null) {
                    arrayList.add(childAt);
                } else if (!(childAt.getTag() instanceof p2.c) || ((p2.c) childAt.getTag()).a() == cVar.a()) {
                    c.b bVar = cVar.f27410u;
                    if (bVar != null) {
                        bVar.a(childAt);
                    }
                    map.remove(Integer.valueOf(i11));
                } else {
                    arrayList.add(childAt);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                fragmentBottomPopupTips.f13761i.removeView((View) it.next());
            }
            Iterator it2 = map.keySet().iterator();
            while (it2.hasNext()) {
                View viewZc = fragmentBottomPopupTips.Zc((p2.c) map.get((Integer) it2.next()), fragmentBottomPopupTips.f13761i);
                if (viewZc != null) {
                    fragmentBottomPopupTips.f13761i.addView(viewZc);
                }
            }
            FragmentBottomPopupTips.ie(null, fragmentBottomPopupTips.f13761i, fragmentBottomPopupTips.getDegree());
            if (C0671c2.p()) {
                g.a.f8386a.d(kb.b.class).ifPresent(new C0534a2(27));
            }
        }

        @Override // io.reactivex.Observer
        @JacocoForceIgnore
        public final void onError(@NonNull Throwable th2) {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // io.reactivex.Observer
        public final void onNext(@NonNull p2.c cVar) {
            p2.c cVar2 = cVar;
            FragmentBottomPopupTips fragmentBottomPopupTips = FragmentBottomPopupTips.this;
            FrameLayout frameLayout = fragmentBottomPopupTips.f13756a;
            if (frameLayout != null && frameLayout.getVisibility() != 0) {
                O.a.d(fragmentBottomPopupTips.f13756a);
            }
            this.f13772a.put(Integer.valueOf(cVar2.e), cVar2);
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(@NonNull Disposable disposable) {
            FragmentBottomPopupTips fragmentBottomPopupTips = FragmentBottomPopupTips.this;
            fragmentBottomPopupTips.f13761i.setVisibility(0);
            fragmentBottomPopupTips.f13763k = disposable;
        }
    }

    public class b implements Observer<p2.g> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ HashMap f13773a;

        public b(HashMap map) {
            this.f13773a = map;
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            for (View view : this.f13773a.values()) {
                view.setTag(null);
                O.b.e(view);
            }
            FragmentBottomPopupTips fragmentBottomPopupTips = FragmentBottomPopupTips.this;
            if (!fragmentBottomPopupTips.isAdded() || fragmentBottomPopupTips.getView() == null) {
                return;
            }
            fragmentBottomPopupTips.baseUpdateView(fragmentBottomPopupTips.getView(), fragmentBottomPopupTips.getArguments());
        }

        @Override // io.reactivex.Observer
        @JacocoForceIgnore
        public final void onError(@androidx.annotation.NonNull Throwable th2) {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // io.reactivex.Observer
        public final void onNext(@androidx.annotation.NonNull p2.g gVar) {
            p2.g gVar2 = gVar;
            FragmentBottomPopupTips fragmentBottomPopupTips = FragmentBottomPopupTips.this;
            FrameLayout frameLayout = fragmentBottomPopupTips.f13756a;
            if (frameLayout != null && frameLayout.getVisibility() != 0) {
                O.a.d(fragmentBottomPopupTips.f13756a);
            }
            this.f13773a.remove(Integer.valueOf(gVar2.a()));
            fragmentBottomPopupTips.ud(gVar2);
            g.b bVar = gVar2.f27415t;
            if (bVar != null) {
                fragmentBottomPopupTips.mf(gVar2);
                bVar.onUpdate();
            }
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(@androidx.annotation.NonNull Disposable disposable) {
            FragmentBottomPopupTips.this.f13764l = disposable;
        }
    }

    public class c implements InterfaceC1594z {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C3132a f13774a;
        public final /* synthetic */ C3132a.b b;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public c(C3132a c3132a, C3132a.b bVar) {
            this.f13774a = c3132a;
            this.b = bVar;
        }
    }

    public static void Ac(FragmentBottomPopupTips fragmentBottomPopupTips, C3132a c3132a, View view) {
        if (!fragmentBottomPopupTips.Td(c3132a) || fragmentBottomPopupTips.f13769q.a()) {
            return;
        }
        m.impl().ifPresent(new P.a(3));
        LogU.i(fragmentBottomPopupTips.TAG, "click item: " + c3132a.e);
        if (!c3132a.f27387o) {
            fragmentBottomPopupTips.Lg();
            fragmentBottomPopupTips.q9();
        }
        c3132a.f27377c.onClick(view);
    }

    public static View We(int i10, FrameLayout frameLayout) {
        if (frameLayout == null || frameLayout.getVisibility() != 0 || frameLayout.getChildCount() == 0) {
            return null;
        }
        for (int i11 = 0; i11 < frameLayout.getChildCount(); i11++) {
            View childAt = frameLayout.getChildAt(i11);
            if (childAt.getTag() != null && (childAt.getTag() instanceof C3132a) && ((C3132a) childAt.getTag()).e == i10) {
                return childAt;
            }
        }
        return null;
    }

    @JacocoIgnore(ignore = false, key = "!isSupportThemeCV", type = 0)
    public static void ah(View... viewArr) {
        for (View view : viewArr) {
            if (view != null && view.getVisibility() == 0 && (view.getTag() instanceof C3132a)) {
                A.f((ImageView) view, (C3132a) view.getTag());
            }
        }
    }

    public static void ie(List list, FrameLayout frameLayout, int i10) {
        for (int i11 = 0; i11 < frameLayout.getChildCount(); i11++) {
            View childAt = frameLayout.getChildAt(i11);
            p2.c cVar = (p2.c) childAt.getTag();
            if (cVar != null && cVar.f27386n) {
                ImageView imageView = (ImageView) childAt.findViewById(R.id.tip_image);
                TextView textView = (TextView) childAt.findViewById(R.id.tip_text);
                if (imageView == null && textView == null) {
                    return;
                }
                if (list != null) {
                    list.add(childAt);
                } else {
                    childAt.setRotation(i10);
                }
            }
        }
    }

    public static void ke(View... viewArr) {
        for (View view : viewArr) {
            if (view != null && view.getTag() == null && view.getVisibility() == 0) {
                view.setVisibility(4);
                view.setOnClickListener(null);
                view.setClickable(false);
            }
        }
    }

    public static void wc(FragmentBottomPopupTips fragmentBottomPopupTips, p2.c cVar, View view) {
        if (!fragmentBottomPopupTips.Td(cVar) || fragmentBottomPopupTips.f13769q.a()) {
            return;
        }
        m.impl().ifPresent(new G(29));
        LogU.i(fragmentBottomPopupTips.TAG, "click customItem: " + cVar.e);
        if (!cVar.f27387o) {
            fragmentBottomPopupTips.Lg();
            fragmentBottomPopupTips.q9();
        }
        cVar.f27377c.onClick(view);
    }

    public final void Af() {
        if (N1(34)) {
            sf(34, new Object[0]);
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.G0() && o.S()) {
                a.c.f9012i.b(false);
            }
        }
    }

    @Override // V3.InterfaceC1086o
    public final boolean Bc() {
        D d;
        int i10 = 6;
        int i11 = 3;
        int i12 = 2;
        String str = this.TAG;
        StringBuilder sb2 = new StringBuilder("updateTipImage mCustomRoot is null : ");
        sb2.append(this.f13761i == null);
        Log.d(str, sb2.toString(), new Object[0]);
        if (this.f13761i == null) {
            return false;
        }
        List list = (List) getCameraMainViewModel().b().map(new C0598n1(i10)).orElse(null);
        if (list != null) {
            HashMap map = new HashMap(this.f13759g);
            Gd();
            Observable.fromIterable(list).ofType(p2.c.class).filter(new C0564g2(this, i12)).observeOn(Xb.G.c() ? Schedulers.trampoline() : CameraSchedulers.sMainThreadScheduler).subscribe(new a());
            Observable.fromIterable(list).ofType(p2.g.class).filter(new Fc.a(this, i11)).observeOn(Xb.G.c() ? Schedulers.trampoline() : CameraSchedulers.sMainThreadScheduler).subscribe(new b(map));
        } else {
            Log.d(this.TAG, "hideNoDynamicTips", new Object[0]);
            Gd();
            if (isAdded()) {
                View[] viewArr = {this.f13758f, this.b, this.f13757c, this.d, this.e};
                for (int i13 = 0; i13 < 5; i13++) {
                    View view = viewArr[i13];
                    if (view != null) {
                        view.setTag(null);
                    }
                }
                this.f13761i.removeAllViews();
                this.f13761i.setVisibility(8);
                ke(this.f13761i, this.f13758f, this.b, this.f13757c, this.d, this.e);
                TextView textView = this.f13766n;
                if (textView != null) {
                    textView.setVisibility(8);
                }
            }
        }
        if (this.mCurrentMode != 224 && (d = (D) Z.a.a().v(D.class)) != null) {
            "107".equals(d.getComponentValue(this.mCurrentMode));
        }
        return true;
    }

    public final boolean Cf(C3132a c3132a) {
        C3132a.d dVar;
        e eVar = (e) Z.a.g().v(e.class);
        if ((eVar == null || !eVar.b() || eVar.b) && c3132a.e != -1) {
            return this.f13771s != h.f9972a || ((dVar = c3132a.f27391s) != null && dVar.a());
        }
        return false;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: android.view.View */
    /* JADX WARN: Multi-variable type inference failed */
    public final void Eg(C3132a c3132a, View view) {
        c cVar;
        if (view instanceof I) {
            GestureDetector gestureDetector = null;
            H1.b bVar = c3132a != null ? c3132a.f27389q : null;
            if (bVar != null) {
                gestureDetector = new GestureDetector(getContext(), bVar);
                cVar = new c(c3132a, bVar);
            } else {
                cVar = null;
            }
            ((I) view).setGestureDetector(gestureDetector, cVar);
        }
    }

    public final void Gd() {
        Log.d(this.TAG, "cancelUpdateTipImage ", new Object[0]);
        Disposable disposable = this.f13764l;
        if (disposable != null && !disposable.isDisposed()) {
            this.f13764l.dispose();
        }
        Disposable disposable2 = this.f13763k;
        if (disposable2 == null || disposable2.isDisposed()) {
            return;
        }
        this.f13763k.dispose();
    }

    @Override // com.android.camera.ui.DragLayout.c
    public final void L6(boolean z4) {
        boolean z7 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.G0() && o.S() && z4) {
            a.c.f9020q.a();
        }
    }

    @Override // V3.InterfaceC1086o
    public final void Lg() {
        Af();
        TextView textView = this.f13766n;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    @Override // V3.InterfaceC1086o
    public final boolean N1(int i10) {
        View viewWe = We(i10, this.f13762j);
        return viewWe != null && viewWe.getVisibility() == 0;
    }

    public final boolean Td(C3132a c3132a) {
        if (isEnableClick() && !Z3.a.b()) {
            Optional<U> map = j1.impl().map(new C0598n1(0));
            Boolean bool = Boolean.FALSE;
            if (!((Boolean) map.orElse(bool)).booleanValue() && !((Boolean) x1.impl().map(new C0581k(7)).orElse(bool)).booleanValue() && (this.f13771s != h.f9972a || c3132a.f27391s != null)) {
                return true;
            }
        }
        return false;
    }

    @Override // V3.InterfaceC1086o
    public final void Uf() {
        this.f13770r.ifPresent(new C0742y(21));
    }

    @Override // V3.InterfaceC1086o
    public final void W5() {
        if (isAdded()) {
            provideAnimateElement(this.mCurrentMode, null, 2);
        }
    }

    public final boolean Yf(int i10, int i11) {
        if (i10 != 180 || (!Z3.a.h() && !Z3.a.f())) {
            return true;
        }
        if (i11 == 37 || i11 == 35) {
            return com.android.camera.data.data.h.P0(this.mCurrentMode, Z3.a.h());
        }
        return false;
    }

    @Override // com.android.camera.ui.DragLayout.c
    public final void Z(int i10, boolean z4) {
    }

    public final View Zc(p2.c cVar, FrameLayout frameLayout) {
        if (!isAdded() || cVar == null) {
            return null;
        }
        View viewInflate = LayoutInflater.from(getContext()).inflate(cVar.f27409t, (ViewGroup) frameLayout, false);
        viewInflate.setTag(cVar);
        c.b bVar = cVar.f27410u;
        if (bVar != null) {
            bVar.a(viewInflate);
        }
        int i10 = cVar.f27381i;
        if (i10 != 0) {
            viewInflate.setContentDescription(getString(i10));
        } else {
            String str = cVar.f27382j;
            if (str != null) {
                viewInflate.setContentDescription(str);
            }
        }
        Eg(cVar, viewInflate);
        if (cVar.f27377c != null) {
            viewInflate.setOnClickListener(new l(1, this, cVar));
        }
        if (!cVar.f27411w && Yf(this.mCurrentMode, cVar.e)) {
            Completable.create(new O.a(viewInflate)).subscribe();
        }
        i.f(viewInflate, null);
        return viewInflate;
    }

    @Override // V3.InterfaceC1086o
    public final void af(boolean z4) {
        View viewWe = We(5, this.f13761i);
        if (viewWe == null || viewWe.getVisibility() != 0) {
            return;
        }
        if (z4) {
            viewWe.setEnabled(true);
            viewWe.setAlpha(1.0f);
        } else {
            viewWe.setEnabled(false);
            viewWe.setAlpha(0.4f);
        }
    }

    @Override // V3.InterfaceC1086o
    public final void cd(int i10) {
        c.b bVar;
        View viewWe = We(i10, this.f13761i);
        if (viewWe == null || viewWe.getVisibility() != 0 || !(viewWe.getTag() instanceof p2.c) || (bVar = ((p2.c) viewWe.getTag()).f27410u) == null) {
            return;
        }
        bVar.a(viewWe);
    }

    @Override // V3.InterfaceC1062c
    public final void changeViewAccessibility(boolean z4) {
        FrameLayout frameLayout;
        if (isAdded() && (frameLayout = this.f13756a) != null) {
            frameLayout.setImportantForAccessibility(z4 ? 1 : 4);
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 65529;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.e_8;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @androidx.annotation.NonNull
    public final String getLogTag() {
        return "FragmentBottomPopupTips";
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getPADLayoutResourceId() {
        return R.layout.e_9;
    }

    @Override // com.android.camera.ui.DragLayout.c
    public final void h7(boolean z4) {
        boolean z7 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.G0() && o.S() && !z4) {
            a.c.f9020q.b(false);
        }
    }

    @Override // V3.InterfaceC1086o
    public final void hidePopUpTip() {
        C3435c c3435c = this.f13768p;
        if (c3435c == null || !c3435c.isShowing()) {
            return;
        }
        this.f13768p.dismiss();
    }

    @Override // V3.InterfaceC1086o
    @JacocoIgnore(ignore = false, key = "isSupportSmartCompositon", type = 2)
    public final void i4() {
        boolean zE;
        if (this.mCurrentMode == 163 && C0998h.M2(f.T().P())) {
            ImageView imageView = this.d;
            if (imageView.getTag() instanceof C3132a) {
                if ((getActivity() instanceof Camera) && ((Camera) getActivity()).f11993n) {
                    return;
                }
                C3132a c3132a = (C3132a) imageView.getTag();
                if (c3132a.f27388p == null || !Z.a.f().g("live_effect_template", true)) {
                    return;
                }
                boolean z4 = C3593b.f29847h;
                if (!C3593b.C0436b.f29857a.O0() || getCameraMainViewModel().f18264g == null) {
                    zE = false;
                } else {
                    zE = (C3290b.n().K() != E0.m(getActivity(), getCameraMainViewModel().f18265h, getCameraMainViewModel().f18264g.f12900i)) | getCameraMainViewModel().f18264g.e();
                }
                boolean z7 = zE | (!((Boolean) D0.impl().map(new V(5)).orElse(Boolean.TRUE)).booleanValue());
                Log.d(this.TAG, O.b("showPopupWindow ", z7), new Object[0]);
                if (z7) {
                    return;
                }
                C3132a.c cVar = c3132a.f27388p;
                Context context = getContext();
                cVar.getClass();
                C3435c c3435c = new C3435c(context);
                c3435c.b(18);
                TextView textView = new TextView(context);
                textView.setText(cVar.f27407a);
                textView.setMaxWidth(cVar.d);
                textView.setSingleLine(false);
                int i10 = cVar.b;
                textView.setPadding(i10, i10, i10, i10);
                c3435c.setContentView(textView);
                c3435c.setFocusable(false);
                c3435c.setTouchable(false);
                imageView.setRotation(0.0f);
                c3435c.f(imageView, cVar.f27408c, 0, true);
                Z.a.f().m("live_effect_template", false);
                this.f13768p = c3435c;
            }
        }
    }

    @Override // V3.InterfaceC1086o
    public final void ib(int i10, boolean z4, boolean z7, Object... objArr) {
        c.b bVar;
        View viewWe;
        if (!isAdded() || isDetached()) {
            return;
        }
        C3132a c3132aCreateSdsrItem = null;
        c3132aCreateSdsrItem = null;
        Object obj = objArr.length == 0 ? null : objArr[0];
        if (N1(i10) == z4 && (viewWe = We(i10, this.f13762j)) != null && viewWe.isActivated() == z7 && (!(viewWe.getTag() instanceof C3132a) || Objects.equals(((C3132a) viewWe.getTag()).f27384l, obj))) {
            return;
        }
        if (z4) {
            O.a.d(this.f13756a);
            if (isAdded()) {
                if (this.f13762j.getVisibility() != 0) {
                    this.f13762j.setVisibility(0);
                }
                int i11 = 0;
                while (true) {
                    if (i11 < this.f13762j.getChildCount()) {
                        View childAt = this.f13762j.getChildAt(i11);
                        C3132a c3132a = (C3132a) childAt.getTag();
                        if (i10 == c3132a.e) {
                            c3132a.b(z7);
                            c3132a.f27384l = obj;
                            if ((c3132a instanceof p2.c) && (bVar = ((p2.c) c3132a).f27410u) != null) {
                                bVar.a(childAt);
                            }
                            childAt.setActivated(c3132a.f27385m);
                            if (childAt instanceof ImageView) {
                                A.f((ImageView) childAt, c3132a);
                            }
                            int i12 = c3132a.f27381i;
                            if (i12 != 0) {
                                childAt.setContentDescription(getString(i12));
                            } else {
                                String str = c3132a.f27382j;
                                if (str != null) {
                                    childAt.setContentDescription(str);
                                }
                            }
                            childAt.setEnabled(true);
                            if (childAt.getVisibility() != 0 || childAt.getAlpha() == 0.0f) {
                                Completable.create(new O.a(childAt)).subscribe();
                            }
                        } else {
                            i11++;
                        }
                    } else {
                        ArrayList arrayList = (ArrayList) getCameraMainViewModel().b().map(new C0607p0(14)).orElse(null);
                        if (arrayList != null && arrayList.contains(Integer.valueOf(i10))) {
                            Context context = getContext();
                            int i13 = this.mCurrentMode;
                            Global.getApplication().getResources();
                            if (i10 == 4) {
                                j.a aVar = new j.a(4);
                                aVar.f27412s = R.layout.e7z;
                                aVar.f27402n = 2;
                                aVar.f27413t = new S(7);
                                aVar.f27404p = 0;
                                j jVar = new j(aVar);
                                jVar.f27419V = false;
                                L2.a aVar2 = new L2.a(jVar, 5);
                                Global.getApplication();
                                jVar.f27377c = aVar2;
                                jVar.f27421x = 4;
                                c3132aCreateSdsrItem = jVar;
                            } else if (i10 != 7) {
                                if (i10 == 20) {
                                    String string = context.getString(R.string.gb3, context.getString(R.string.gb6));
                                    d.a aVar3 = new d.a(20);
                                    aVar3.f27412s = R.layout.e80;
                                    aVar3.d = R.drawable.smart_scene_firework;
                                    aVar3.f27395g = R.string.eyx;
                                    aVar3.f27396h = string;
                                    aVar3.f27399k = false;
                                    aVar3.f27413t = new androidx.appcompat.widget.a(2);
                                    aVar3.f27402n = 0;
                                    aVar3.f27404p = 15;
                                    aVar3.f27392a = new H1.e(3);
                                    c3132aCreateSdsrItem = new d(aVar3);
                                } else if (i10 != 21) {
                                    switch (i10) {
                                        case 32:
                                            e.a aVar4 = new e.a(32);
                                            aVar4.d = R.drawable.ic_ai_tip_doc;
                                            aVar4.f27395g = R.string.eyp;
                                            aVar4.f27402n = 2;
                                            aVar4.f27404p = 15;
                                            aVar4.f27392a = new c1.g(0);
                                            c3132aCreateSdsrItem = new p2.e(aVar4);
                                            break;
                                        case 33:
                                            e.a aVar5 = new e.a(33);
                                            aVar5.d = R.drawable.id_card_mode;
                                            aVar5.f27395g = R.string.eyx;
                                            aVar5.f27402n = 2;
                                            aVar5.f27404p = 15;
                                            aVar5.f27392a = new P1.c(1);
                                            c3132aCreateSdsrItem = new p2.e(aVar5);
                                            break;
                                        case 34:
                                            e.a aVar6 = new e.a(34);
                                            aVar6.d = R.drawable.ic_vector_qr;
                                            aVar6.f27395g = R.string.glh;
                                            aVar6.f27404p = 15;
                                            aVar6.f27402n = 2;
                                            aVar6.f27392a = new V1.j(1);
                                            c3132aCreateSdsrItem = new p2.e(aVar6);
                                            break;
                                        case 35:
                                            e.a aVar7 = new e.a(35);
                                            aVar7.d = MiThemeCompat.getImpl().getOperationTab().getResId(R.drawable.ic_ocr_recognize_btn);
                                            aVar7.f27395g = R.string.era;
                                            aVar7.f27404p = 15;
                                            aVar7.f27402n = 2;
                                            aVar7.f27392a = new w(1);
                                            c3132aCreateSdsrItem = new p2.e(aVar7);
                                            break;
                                        case 36:
                                            c3132aCreateSdsrItem = MiThemeCompat.getImpl().getOperationNewTopMenu().createNearRangeItem(context, i10, i13);
                                            break;
                                        default:
                                            switch (i10) {
                                                case 39:
                                                    c3132aCreateSdsrItem = MiThemeCompat.getImpl().getOperationNewTopMenu().createDepthExpandItem(context, i10, i13);
                                                    break;
                                                case 40:
                                                    boolean zG = Z.a.f().g("pref_camera_tripod_key", true);
                                                    e.a aVar8 = new e.a(40);
                                                    aVar8.d = MiThemeCompat.getImpl().getOperationTab().getResId(R.drawable.ic_vector_tripod_tip);
                                                    aVar8.e = MiThemeCompat.getImpl().getOperationTab().getResId(R.drawable.ic_vector_tripod_tip);
                                                    aVar8.f27395g = R.string.f12;
                                                    aVar8.f27398j = zG;
                                                    aVar8.f27404p = 0;
                                                    aVar8.f27402n = 1;
                                                    aVar8.f27392a = new C1.b(3);
                                                    c3132aCreateSdsrItem = new p2.e(aVar8);
                                                    break;
                                                case 41:
                                                    c3132aCreateSdsrItem = MiThemeCompat.getImpl().getOperationNewTopMenu().createSuperMoonItem(context, i10, i13);
                                                    break;
                                            }
                                            break;
                                    }
                                } else {
                                    String string2 = context.getString(R.string.gb3, context.getString(R.string.gb4));
                                    d.a aVar9 = new d.a(21);
                                    aVar9.f27412s = R.layout.e80;
                                    aVar9.d = R.drawable.smart_scene_conert;
                                    aVar9.f27395g = R.string.eyx;
                                    aVar9.f27396h = string2;
                                    aVar9.f27399k = false;
                                    aVar9.f27413t = new androidx.appcompat.widget.a(2);
                                    aVar9.f27402n = 0;
                                    aVar9.f27404p = 15;
                                    aVar9.f27392a = new c1.h(0);
                                    c3132aCreateSdsrItem = new d(aVar9);
                                }
                            } else if (((W) Z.a.a().v(W.class)).f11240a) {
                                c3132aCreateSdsrItem = MiThemeCompat.getImpl().getOperationNewTopMenu().createSdsrItem(context, i10, i13);
                            }
                            if (c3132aCreateSdsrItem != null) {
                                c3132aCreateSdsrItem.b(z7);
                                c3132aCreateSdsrItem.f27384l = obj;
                                View viewZc = c3132aCreateSdsrItem instanceof p2.c ? Zc((p2.c) c3132aCreateSdsrItem, this.f13762j) : ud(c3132aCreateSdsrItem);
                                if (viewZc != null) {
                                    if (c3132aCreateSdsrItem.f27386n) {
                                        viewZc.setRotation(getDegree());
                                    } else {
                                        viewZc.setRotation(0.0f);
                                    }
                                    viewZc.setActivated(z7);
                                    int childCount = this.f13762j.getChildCount();
                                    for (int i14 = 0; i14 < this.f13762j.getChildCount(); i14++) {
                                        int i15 = ((C3132a) this.f13762j.getChildAt(i14).getTag()).f27390r;
                                        int i16 = c3132aCreateSdsrItem.f27390r;
                                        if (i16 == i15) {
                                            this.f13762j.removeViewAt(i14);
                                        } else if (i16 >= i15) {
                                        }
                                        childCount = i14;
                                        this.f13762j.addView(viewZc, childCount);
                                    }
                                    this.f13762j.addView(viewZc, childCount);
                                }
                            }
                        }
                    }
                }
            }
        } else {
            sf(i10, obj);
        }
        Uf();
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@androidx.annotation.NonNull View view) {
        FrameLayout frameLayout;
        super.initView(view);
        this.f13765m = view;
        this.f13770r.ifPresent(new N0(this, 11));
        this.f13756a = (FrameLayout) view.findViewById(R.id.panel_entrance_root);
        this.f13758f = (ImageView) view.findViewById(R.id.popup_center_tip_image);
        this.b = (ImageView) view.findViewById(R.id.popup_left_tip_image);
        this.f13757c = (ImageView) view.findViewById(R.id.popup_left_tip_extra_image);
        this.d = (ImageView) view.findViewById(R.id.popup_right_tip_image);
        this.e = (ImageView) view.findViewById(R.id.popup_right_tip_extra_image);
        this.f13760h = (ImageView) view.findViewById(R.id.popup_right_tip_high_image);
        HashMap map = this.f13759g;
        map.put(0, this.f13758f);
        map.put(1, this.b);
        map.put(2, this.f13757c);
        map.put(3, this.d);
        map.put(4, this.e);
        map.put(5, this.f13760h);
        FrameLayout frameLayout2 = (FrameLayout) view.findViewById(R.id.custom_panel_entrance_root);
        this.f13761i = frameLayout2;
        frameLayout2.removeAllViews();
        FrameLayout frameLayout3 = (FrameLayout) view.findViewById(R.id.dynamic_panel_entrance_root);
        this.f13762j = frameLayout3;
        frameLayout3.removeAllViews();
        provideAnimateElement(this.mCurrentMode, null, 2);
        if (!k.c() || (frameLayout = this.f13756a) == null) {
            return;
        }
        frameLayout.setImportantForAccessibility(4);
    }

    @Override // V3.InterfaceC1086o
    public final boolean j1() {
        View viewWe = We(5, this.f13761i);
        return viewWe != null && viewWe.getVisibility() == 0 && viewWe.getAlpha() == 1.0f && viewWe.isEnabled();
    }

    public final ImageView mf(C3132a c3132a) {
        int iA = c3132a.a();
        if ((c3132a instanceof p2.e) || (c3132a instanceof d)) {
            int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.d8e);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize, 17);
            switch (iA) {
                case 0:
                case 6:
                case 8:
                    layoutParams.gravity = 81;
                    break;
                case 1:
                case 2:
                case 7:
                    layoutParams.gravity = 8388691;
                    break;
                case 3:
                case 4:
                case 5:
                    layoutParams.gravity = 8388693;
                    break;
            }
            ColorImageView colorImageView = new ColorImageView(getContext());
            colorImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            colorImageView.setLayoutParams(layoutParams);
            colorImageView.setFocusable(false);
            int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.d88);
            colorImageView.setPadding(dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2);
            return colorImageView;
        }
        if (!(c3132a instanceof p2.g)) {
            throw new IllegalArgumentException("invalid item : " + c3132a.getClass());
        }
        if (iA == 0) {
            return this.f13758f;
        }
        if (iA == 1) {
            return this.b;
        }
        if (iA == 2) {
            return this.f13757c;
        }
        if (iA == 3) {
            return this.d;
        }
        if (iA == 4) {
            return this.e;
        }
        if (iA == 5) {
            return this.f13760h;
        }
        throw new IllegalArgumentException(C0644w3.i("invalid gravity : ", iA));
    }

    @Override // V3.InterfaceC1086o
    @JacocoForceIgnore
    public final boolean n2() {
        FrameLayout frameLayout = this.f13761i;
        if (frameLayout == null || frameLayout.getVisibility() != 0 || this.f13761i.getChildCount() == 0) {
            return false;
        }
        for (int i10 = 0; i10 < this.f13761i.getChildCount(); i10++) {
            View childAt = this.f13761i.getChildAt(i10);
            if (childAt.getTag() != null && (childAt.getTag() instanceof p2.c) && ((p2.c) childAt.getTag()).e == 1) {
                return true;
            }
        }
        return false;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    @JacocoForceIgnore
    public final boolean needViewClear() {
        q qVarF = Z.a.f();
        if (qVarF.B(qVarF.f21573r) == 162) {
            return true;
        }
        return super.needViewClear();
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyAfterFrameAvailable(int i10) {
        C3132a c3132a;
        if (i10 == 4 || i10 == 8) {
            return;
        }
        super.notifyAfterFrameAvailable(i10);
        int i11 = this.mCurrentMode;
        if (i11 != 167 && i11 != 180) {
            if (getCameraMainViewModel().d().b == M9.c.f5194c) {
                Bc();
                return;
            }
            return;
        }
        Bc();
        ah(this.f13760h, this.f13758f, this.b, this.f13757c, this.d, this.e);
        Uf();
        if (TextUtils.isEmpty(Z.a.i().f21942i) || (c3132a = (C3132a) this.b.getTag()) == null || c3132a.e != 32) {
            return;
        }
        this.b.performClick();
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyDataChanged(int i10, int i11) {
        int i12;
        if (Z.a.i().f21952s) {
            i11 = 209;
        }
        super.notifyDataChanged(i10, i11);
        if (i10 != 5 && i10 != 4 && (i12 = this.mCurrentMode) != 167 && i12 != 180) {
            Bc();
            ah(this.f13760h, this.f13758f, this.b, this.f13757c, this.d, this.e);
            Uf();
        }
        if (i10 == 4 && Y.a.f10219f.b) {
            Bc();
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.android.camera.fragment.AbstractFragment
    public final void notifyLayoutChange() {
        super.notifyLayoutChange();
        if (com.android.camera.data.data.m.q() && Y.a.f10219f.b) {
            ah(this.f13760h, this.f13758f, this.b, this.f13757c, this.d, this.e);
            yh();
            zh();
        }
        hidePopUpTip();
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    @JacocoIgnore(ignore = false, key = "isSupportFlashScreenHalo", type = 0)
    public final void notifyThemeChanged(int i10, int i11) {
        ah(this.f13760h, this.f13758f, this.b, this.f13757c, this.d, this.e);
        yh();
        zh();
    }

    @Override // V3.Y
    public final boolean onBackEvent(int i10) {
        Log.d(this.TAG, C0644w3.i("onBackEvent: ", i10), new Object[0]);
        hidePopUpTip();
        if (i10 != 1 && i10 != 2 && i10 != 3) {
            if (i10 == 4) {
                Lg();
                q9();
            } else if (i10 != 8) {
                rf();
            }
        }
        return false;
    }

    @Override // V3.InterfaceC1061b0
    public final void onContainerVisibilityChange(int i10, int i11, boolean z4) {
        if (z4 && isAdded()) {
            Bc();
            return;
        }
        String str = this.TAG;
        StringBuilder sbB = C0589l2.b(i10, i11, "containerType = ", " opt = ", " visibility = ");
        sbB.append(z4);
        sbB.append(" isAdded = ");
        sbB.append(isAdded());
        Log.w(str, sbB.toString(), new Object[0]);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f13770r = Optional.of(new U1.c());
        Log.d(this.TAG, "onCreate: ", new Object[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007e  */
    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onShot(h hVar) {
        int i10;
        int i11;
        super.onShot(hVar);
        this.f13771s = hVar;
        int iOrdinal = hVar.ordinal();
        if (iOrdinal != 0) {
            i11 = 20;
            if (iOrdinal != 7) {
                if (iOrdinal == 2) {
                    int i12 = this.mCurrentMode;
                    if (i12 != 183 && i12 != 190) {
                    }
                } else if (iOrdinal == 3) {
                    Optional map = getCameraMainViewModel().b().map(new C0598n1(6)).map(new M0(this, 2));
                    Boolean bool = Boolean.FALSE;
                    boolean zBooleanValue = ((Boolean) map.orElse(bool)).booleanValue();
                    boolean zBooleanValue2 = ((Boolean) InterfaceC1065d0.impl().map(new U(4)).orElse(bool)).booleanValue();
                    boolean z4 = Z.a.i().f21957x;
                    if ((!zBooleanValue && !zBooleanValue2) || z4 || (i10 = this.mCurrentMode) == 183 || i10 == 190) {
                        i11 = 21;
                    } else {
                        Bc();
                        i11 = -1;
                    }
                } else if (iOrdinal != 4 && iOrdinal != 5) {
                    i11 = -1;
                }
            }
        }
        InterfaceC1065d0.impl().ifPresent(new J0(this, i11, 1));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        Lg();
        Gd();
        rf();
    }

    @Override // V3.InterfaceC1086o
    public final void pi(boolean z4) {
        View viewWe = We(6, this.f13761i);
        if (viewWe != null) {
            if (viewWe.getVisibility() == 0 && z4) {
                return;
            }
            if (viewWe.getVisibility() == 0 || z4) {
                if (!z4) {
                    O.b.e(viewWe);
                } else if ((C1116f.n(((C1116f) getCameraMainViewModel().f18262c.getValue()).f10117a) && C2802g.d()) || !C0671c2.p()) {
                    return;
                } else {
                    Completable.create(new O.a(viewWe)).subscribe();
                }
                updateLyingDirectHint(this.f13767o, true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0075 A[PHI: r9
      0x0075: PHI (r9v8 boolean) = (r9v6 boolean), (r9v17 boolean) binds: [B:37:0x007c, B:31:0x0072] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        boolean z4;
        if ((i11 & 256) == 256) {
            return;
        }
        Trace.beginSection(this.TAG + "::provideAnimateElement");
        if (Z.a.i().f21952s) {
            i10 = 209;
        }
        int i12 = this.mCurrentMode;
        super.provideAnimateElement(i10, list, i11);
        if (getIsInModeChanging() || i11 == 4) {
            this.f13767o = false;
            TextView textView = this.f13766n;
            if (textView != null) {
                textView.setVisibility(8);
            }
        }
        if (com.android.camera.data.data.h.A0(this.mCurrentMode)) {
            Af();
        }
        boolean z7 = this.f13756a.getVisibility() != 0;
        onBackEvent(i12 == i10 ? 5 : 4);
        int i13 = this.mCurrentMode;
        if (i13 == 167) {
            z4 = list != null;
            if (i12 != 180) {
            }
        } else if (i13 != 180) {
            z7 = false;
        } else {
            z4 = list != null;
            if (i12 != 167) {
                z7 = z4;
            }
        }
        if (!z7 && Bc()) {
            ah(this.f13760h, this.f13758f, this.b, this.f13757c, this.d, this.e);
            Uf();
        }
        if (!yb()) {
            sf(33, new Object[0]);
            sf(32, new Object[0]);
            Uf();
            if (C3593b.C0436b.f29857a.G0() && o.S()) {
                a.c.f9011h.b(false);
            }
        }
        Trace.endSection();
    }

    @Override // com.android.camera.fragment.BaseFragment
    @JacocoForceIgnore
    public final Animation provideEnterAnimation(int i10) {
        if (i10 == 240 || i10 == 65529) {
            return null;
        }
        return M.j.a(161);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        if (isAdded()) {
            View[] viewArr = {this.f13758f, this.b, this.f13757c, this.d, this.e, this.f13760h};
            for (int i11 = 0; i11 < 6; i11++) {
                View view = viewArr[i11];
                if (view != null && view.getTag() != null && (view.getTag() instanceof C3132a) && ((C3132a) view.getTag()).f27386n) {
                    list.add(view);
                }
            }
            ie(list, this.f13761i, i10);
            FrameLayout frameLayout = this.f13762j;
            for (int i12 = 0; i12 < frameLayout.getChildCount(); i12++) {
                View childAt = frameLayout.getChildAt(i12);
                C3132a c3132a = (C3132a) childAt.getTag();
                if (c3132a != null && c3132a.f27386n) {
                    if (c3132a instanceof p2.c) {
                    }
                    if (list != null) {
                        list.add(childAt);
                    } else {
                        childAt.setRotation(i10);
                    }
                }
            }
        }
    }

    @Override // V3.InterfaceC1086o
    public final void q9() {
        Log.d(this.TAG, "hideAllTipImage", new Object[0]);
        Gd();
        if (isAdded()) {
            hidePopUpTip();
            View[] viewArr = {this.f13760h, this.f13758f, this.b, this.f13757c, this.d, this.e};
            for (int i10 = 0; i10 < 6; i10++) {
                View view = viewArr[i10];
                if (view != null) {
                    view.setTag(null);
                }
            }
            O.b.e(this.f13756a);
            this.f13761i.removeAllViews();
            this.f13761i.setVisibility(8);
            this.f13762j.removeAllViews();
            this.f13762j.setVisibility(8);
            ke(this.f13762j, this.f13761i, this.f13760h, this.f13758f, this.b, this.f13757c, this.d, this.e);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        ((S3.g) fVar).a(InterfaceC1086o.class, this);
        InterfaceC2632a.P3(this.TAG, this);
        registerBackStack(this);
    }

    public final void rf() {
        Log.d(this.TAG, "hideAllDynamicTips", new Object[0]);
        if (isAdded()) {
            this.f13762j.removeAllViews();
            this.f13762j.setVisibility(8);
            ke(this.f13762j);
        }
    }

    public final void sf(int i10, Object... objArr) {
        c.b bVar;
        View viewWe = We(i10, this.f13762j);
        if (viewWe == null || viewWe.getVisibility() != 0) {
            return;
        }
        C3132a c3132a = (C3132a) viewWe.getTag();
        if (objArr.length > 0) {
            c3132a.f27384l = objArr[0];
        }
        if ((c3132a instanceof p2.c) && (bVar = ((p2.c) c3132a).f27410u) != null) {
            bVar.a(viewWe);
        }
        O.b.d(viewWe);
    }

    @Override // V3.InterfaceC1086o
    public final void sh() {
        int i10;
        int i11;
        C3435c c3435c = new C3435c(getContext());
        c3435c.b(18);
        c3435c.e(R.string.fnw);
        c3435c.setFocusable(false);
        c3435c.setTouchable(false);
        int iV = (C3290b.v() / 2) + (getContext().getResources().getDimensionPixelSize(R.dimen.bf6) / 2) + getContext().getResources().getDimensionPixelSize(R.dimen.d89);
        if (isLeftLandScape()) {
            i10 = -iV;
            i11 = 0;
        } else if (isRightLandScape()) {
            i11 = (-iV) * 2;
            i10 = 0;
        } else {
            i10 = 0;
            i11 = 0;
        }
        c3435c.f(We(41, this.f13762j), i10, i11, false);
        this.f13768p = c3435c;
    }

    @JacocoIgnore(ignore = false, key = "!isSupportThemeCV", type = 0)
    public final ImageView ud(final C3132a c3132a) {
        if (!isAdded()) {
            Log.w(this.TAG, "current fragment is not isAdded", new Object[0]);
            return null;
        }
        ImageView imageViewMf = mf(c3132a);
        if (imageViewMf == null || c3132a.equals(imageViewMf.getTag())) {
            return null;
        }
        if ((c3132a instanceof p2.e) && C0628t2.f402f.d) {
            imageViewMf.postDelayed(new RunnableC0568h1(4, this, imageViewMf), 100L);
        }
        int i10 = c3132a.f27381i;
        if (i10 != 0) {
            imageViewMf.setContentDescription(getString(i10));
        } else {
            String str = c3132a.f27382j;
            if (str != null) {
                imageViewMf.setContentDescription(str);
            }
        }
        imageViewMf.setTag(c3132a);
        A.f(imageViewMf, c3132a);
        if (c3132a.f27386n) {
            imageViewMf.setRotation(getDegree());
        } else {
            imageViewMf.setRotation(0.0f);
        }
        imageViewMf.setAlpha(1.0f);
        Eg(c3132a, imageViewMf);
        if (c3132a.f27377c != null) {
            imageViewMf.setOnClickListener(new View.OnClickListener() { // from class: U1.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FragmentBottomPopupTips.Ac(this.f8747a, c3132a, view);
                }
            });
        }
        i.f(imageViewMf, null);
        if (imageViewMf.getVisibility() != 0 && Yf(this.mCurrentMode, c3132a.e)) {
            O.a aVar = new O.a(imageViewMf);
            aVar.f5912h = 1.0f;
            Completable.create(aVar).subscribe();
        }
        return imageViewMf;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        InterfaceC2632a.cg(this.TAG, this);
        ((S3.g) fVar).b(InterfaceC1086o.class, this);
        unRegisterBackStack(this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0111, code lost:
    
        if (w7.C3593b.u() != false) goto L34;
     */
    @Override // V3.InterfaceC1085n0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateLyingDirectHint(boolean z4, boolean z7) {
        int dimensionPixelSize;
        int i10;
        int dimensionPixelSize2;
        int dimensionPixelSize3;
        int dimensionPixelSize4;
        int height;
        if (!isAdded() || getView() == null) {
            return;
        }
        if (!z7) {
            this.f13767o = z4;
        }
        if (!this.f13767o) {
            TextView textView = this.f13766n;
            if (textView == null || textView.getVisibility() != 0) {
                return;
            }
            this.f13766n.setVisibility(8);
            return;
        }
        TextView textView2 = this.f13766n;
        if (textView2 == null) {
            TextView textView3 = (TextView) ((ViewStub) getView().findViewById(R.id.lying_stub)).inflate();
            this.f13766n = textView3;
            textView3.setVisibility(8);
        } else if (z7) {
            textView2.setVisibility(8);
        }
        Optional<U> map = a4.b.impl().map(new C0611q(14));
        Boolean bool = Boolean.FALSE;
        boolean zBooleanValue = ((Boolean) map.orElse(bool)).booleanValue();
        boolean zBooleanValue2 = ((Boolean) InterfaceC1092r0.impl().map(new J(9)).orElse(bool)).booleanValue();
        boolean zBooleanValue3 = ((Boolean) j1.impl().map(new C0598n1(0)).orElse(bool)).booleanValue();
        if (zBooleanValue || zBooleanValue2 || ((Boolean) InterfaceC1065d0.impl().map(new C0635v(8)).orElse(bool)).booleanValue() || zBooleanValue3 || this.f13766n.getVisibility() == 0) {
            return;
        }
        this.f13766n.setRotation(180.0f);
        TextView textView4 = this.f13766n;
        int dimensionPixelSize5 = getResources().getDimensionPixelSize(R.dimen.d_8);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView4.getLayoutParams();
        boolean zBooleanValue4 = ((Boolean) InterfaceC1065d0.impl().map(new C0635v(8)).orElse(bool)).booleanValue();
        int dimensionPixelSize6 = getResources().getDimensionPixelSize(R.dimen.bbl);
        if (com.android.camera.data.data.j.T()) {
            if (com.android.camera.data.data.h.c1(this.mCurrentMode)) {
                ImageView imageView = this.f13758f;
                if (imageView == null || imageView.getVisibility() == 0) {
                    C3593b.C0436b.f29857a.getClass();
                }
                dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.cd0) / 2;
                i10 = dimensionPixelSize5 / 2;
                height = dimensionPixelSize - i10;
            }
            dimensionPixelSize3 = C3290b.n().b.D();
            dimensionPixelSize4 = getResources().getDimensionPixelSize(R.dimen.dm6);
            height = dimensionPixelSize3 + dimensionPixelSize4;
        } else if (this.f13758f.getVisibility() == 0) {
            if (zBooleanValue4) {
                dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.bbm);
                height = dimensionPixelSize2 + dimensionPixelSize6;
            } else {
                height = this.f13758f.getHeight();
            }
        } else if (((Boolean) a4.d.impl().map(new C0(6)).orElse(bool)).booleanValue()) {
            height = ((a4.d) g.a.f8386a.c(a4.d.class)).Be().getHeight();
        } else {
            InterfaceC1092r0 interfaceC1092r0A = InterfaceC1092r0.a();
            InterfaceC1075i0 interfaceC1075i0 = (InterfaceC1075i0) g.a.f8386a.c(InterfaceC1075i0.class);
            if (interfaceC1092r0A == null || !interfaceC1092r0A.H5()) {
                if (zBooleanValue4) {
                    dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.bbm);
                } else if (interfaceC1075i0 == null || !interfaceC1075i0.o4()) {
                    dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.cd0) / 2;
                    i10 = dimensionPixelSize5 / 2;
                    height = dimensionPixelSize - i10;
                } else {
                    dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.bbm);
                }
                height = dimensionPixelSize2 + dimensionPixelSize6;
            } else {
                dimensionPixelSize3 = getResources().getDimensionPixelSize(R.dimen.bbm);
                dimensionPixelSize4 = getResources().getDimensionPixelSize(R.dimen.bcu);
                height = dimensionPixelSize3 + dimensionPixelSize4;
            }
        }
        View viewWe = We(6, this.f13761i);
        if (viewWe != null && viewWe.getVisibility() == 0) {
            height += getResources().getDimensionPixelSize(R.dimen.ce1);
        }
        if (marginLayoutParams.bottomMargin != height) {
            marginLayoutParams.bottomMargin = height;
            textView4.setLayoutParams(marginLayoutParams);
        }
        this.f13766n.setVisibility(0);
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_common_tips";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.a(new Lb.a("attr_lying_direct", String.valueOf(180)));
        iVar.d();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
        yh();
        zh();
        ah(this.f13760h, this.f13758f, this.b, this.f13757c, this.d, this.e);
        Uf();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4Normal(View view, @Nullable Bundle bundle) {
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4SecondScreen(View view, @Nullable Bundle bundle) {
        super.updateView4SecondScreen(view, bundle);
        ViewGroup.LayoutParams layoutParams = this.d.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-2, -2);
        }
        layoutParams.width = getResources().getDimensionPixelSize(R.dimen.dfg);
        layoutParams.height = getResources().getDimensionPixelSize(R.dimen.dfg);
        this.d.setLayoutParams(layoutParams);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.dfd);
        this.d.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "isSupportSplitInner", type = 0)
    public final void updateView4SplitInner(View view, @Nullable Bundle bundle) {
    }

    @Override // V3.InterfaceC1086o
    public final boolean yb() {
        if (getActivity() == null) {
            return false;
        }
        com.android.camera.module.J j10 = ((ActivityBase) getActivity()).Si().f18266i;
        if (j10 instanceof Camera2Module) {
            return ((Camera2Module) j10).getAiSceneManager().h();
        }
        return false;
    }

    public final void yh() {
        for (int i10 = 0; i10 < this.f13761i.getChildCount(); i10++) {
            View childAt = this.f13761i.getChildAt(i10);
            c.b bVar = ((p2.c) childAt.getTag()).f27410u;
            if (bVar != null) {
                bVar.a(childAt);
            }
        }
    }

    @Override // V3.InterfaceC1086o
    public final void z9() {
        int i10;
        int i11;
        C3435c c3435c = new C3435c(getContext());
        c3435c.b(18);
        c3435c.e(R.string.fnu);
        c3435c.setFocusable(false);
        c3435c.setTouchable(false);
        if (C3290b.U()) {
            c3435c.f(We(39, this.f13762j), C3290b.U() ? C3290b.e() ? C3294f.f28108n ? androidx.constraintlayout.core.a.d(5, C3290b.p(1).height(), 2) : K2.j.b(5, C3290b.p(1).width(), 2) : this.f13765m.getContext().getResources().getDimensionPixelSize(R.dimen.cco) : 0, 0, true);
        } else {
            int iV = (C3290b.v() / 2) + (getContext().getResources().getDimensionPixelSize(R.dimen.bf6) / 2) + getContext().getResources().getDimensionPixelSize(R.dimen.d89);
            if (isLeftLandScape()) {
                i10 = -iV;
                i11 = 0;
            } else if (isRightLandScape()) {
                i11 = (-iV) * 2;
                i10 = 0;
            } else {
                i10 = 0;
                i11 = 0;
            }
            c3435c.f(We(39, this.f13762j), i10, i11, false);
        }
        this.f13768p = c3435c;
    }

    public final void zh() {
        for (int i10 = 0; i10 < this.f13762j.getChildCount(); i10++) {
            View childAt = this.f13762j.getChildAt(i10);
            if (childAt.getTag() instanceof p2.c) {
                c.b bVar = ((p2.c) childAt.getTag()).f27410u;
                if (bVar != null) {
                    bVar.a(childAt);
                }
            } else {
                ah(childAt);
            }
        }
    }
}
