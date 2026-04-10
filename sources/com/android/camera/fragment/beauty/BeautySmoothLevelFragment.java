package com.android.camera.fragment.beauty;

import A.C0594m2;
import S3.g;
import V3.InterfaceC1080l;
import V3.R0;
import V3.c1;
import V9.a;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.GravityCompat;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.ui.AbstractC1571c;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.custom.mm.beauty.ComponentRunningBeautyLevelMM;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import f0.d0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Optional;
import miuix.animation.ITouchStyle;
import miuix.animation.listener.TransitionListener;
import r5.C3226a;
import s0.C3290b;
import s5.C3316a;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class BeautySmoothLevelFragment extends BaseSlideViewPagerFragment implements View.OnClickListener, InterfaceC1080l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13623a = Integer.valueOf(SessionDescription.SUPPORTED_SDP_VERSION).intValue();
    public String b = SessionDescription.SUPPORTED_SDP_VERSION;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f13624c = SessionDescription.SUPPORTED_SDP_VERSION;
    public boolean d;
    public d0 e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f13625f;

    public class a extends GestureDetector.SimpleOnGestureListener {
        public a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onSingleTapUp(@NonNull MotionEvent motionEvent) {
            BeautySmoothLevelFragment beautySmoothLevelFragment = BeautySmoothLevelFragment.this;
            if (beautySmoothLevelFragment.Eg() || beautySmoothLevelFragment.f13623a == Integer.valueOf(SessionDescription.SUPPORTED_SDP_VERSION).intValue()) {
                return false;
            }
            beautySmoothLevelFragment.Yf();
            return true;
        }
    }

    public class b implements View.OnTouchListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ GestureDetector f13627a;

        public b(GestureDetector gestureDetector) {
            this.f13627a = gestureDetector;
        }

        @Override // android.view.View.OnTouchListener
        @SuppressLint({"ClickableViewAccessibility"})
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            return this.f13627a.onTouchEvent(motionEvent);
        }
    }

    public class c implements C3316a.b {
        @Override // s5.C3316a.b
        public final void a(View view) {
            M.i.f(view, null);
        }
    }

    public class d implements C3316a.b {
        public d() {
        }

        @Override // s5.C3316a.b
        public final void a(View view) {
            d0 d0Var = BeautySmoothLevelFragment.this.e;
            e eVar = new e();
            eVar.f13629a = new WeakReference<>(d0Var);
            M.i.f(view, eVar);
        }
    }

    public static class e extends TransitionListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference<d0> f13629a;

        @Override // miuix.animation.listener.TransitionListener
        public final void onBegin(Object obj) {
            d0 d0Var = this.f13629a.get();
            if (d0Var == null) {
                return;
            }
            if (obj == ITouchStyle.TouchType.DOWN) {
                d0Var.f21812l0 = true;
                Ib.i iVar = new Ib.i();
                iVar.f3746a = "key_beauty_click";
                Ib.g gVar = new Ib.g();
                gVar.f3742a = new LinkedHashMap();
                gVar.b = new LinkedHashMap();
                gVar.e = new LinkedHashMap();
                iVar.b = gVar;
                iVar.a(new x4.b("attr_compare_button", null, "click"));
                iVar.d();
            } else {
                d0Var.f21812l0 = false;
            }
            Log.d("BeautySmoothLevelTransitionListener", C0594m2.e(obj, "handleTouchTint onBegin:"), new Object[0]);
            F.b(false);
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onCancel(Object obj) {
            d0 d0Var = this.f13629a.get();
            if (d0Var == null) {
                return;
            }
            Log.d("BeautySmoothLevelTransitionListener", C0594m2.e(obj, "handleTouchTint onCancel:"), new Object[0]);
            d0Var.f21812l0 = false;
            F.b(false);
        }
    }

    public final void Cf(int i10) {
        int i11;
        c1 c1VarA = c1.a();
        if (c1VarA != null) {
            c1VarA.alertUpdateValue(2, 0, i10 + "");
        }
        showSlideTip();
        com.android.camera.data.data.h.n1(i10, "pref_beautify_skin_smooth_ratio_key");
        if (this.e.f21818q && (((i11 = Ch.j.i(0, this.b)) == 0 && i10 > 0) || (i11 > 0 && i10 == 0))) {
            com.android.camera.data.data.j.C0(i10 > 0);
        }
        F.b(false);
    }

    public final boolean Eg() {
        return com.android.camera.data.data.j.F(this.mCurrentMode, !this.e.f21806i0);
    }

    @Override // V3.InterfaceC1080l
    public final void Gg(int i10) {
        this.mCombineSlideView.k(i10, true);
        onManuallyDataChanged(String.valueOf(i10), 18);
    }

    public final void Yf() {
        V3.B bA = V3.B.a();
        this.d = true;
        boolean zEg = Eg();
        boolean z4 = !zEg;
        com.android.camera.data.data.j.A0(this.mCurrentMode, z4);
        V1.A.i("changeVideoBeautyStatus ", this.TAG, z4);
        if (zEg) {
            this.f13623a = com.android.camera.data.data.h.v("pref_beautify_skin_smooth_ratio_key", this.e.f21803h);
            com.android.camera.data.data.j.n0(true);
            this.mCombineSlideView.h(3, true);
            this.mCombineSlideView.k(this.mSlidingAdapter.mapValueToPosition(SessionDescription.SUPPORTED_SDP_VERSION), false);
            d0 d0Var = this.e;
            if (!d0Var.f21806i0) {
                if (d0Var.f21818q && Ch.j.i(0, this.b) > 0) {
                    com.android.camera.data.data.j.C0(false);
                }
                F.b(false);
            }
            this.b = SessionDescription.SUPPORTED_SDP_VERSION;
        } else {
            com.android.camera.data.data.j.n0(false);
            int iV = com.android.camera.data.data.h.v("pref_beautify_skin_smooth_ratio_key", this.e.f21803h);
            Cf(iV);
            this.mCombineSlideView.h(3, false);
            this.mCombineSlideView.k(this.mSlidingAdapter.mapValueToPosition(String.valueOf(iV)), true);
            showSlideTip();
        }
        if (bA != null && this.e.f21806i0) {
            bA.ua();
        }
        this.d = false;
    }

    @Override // V3.InterfaceC1080l
    public final void d0() {
        Optional<R0> optionalImpl = R0.impl();
        if (!optionalImpl.isPresent() || optionalImpl.get().isDoingAction()) {
            return;
        }
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_beauty_click";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.a(new x4.b("attr_beauty_none", null, "click"));
        iVar.d();
        Yf();
        this.f13624c = SessionDescription.SUPPORTED_SDP_VERSION;
    }

    @Override // com.android.camera.fragment.beauty.BaseSlideViewPagerFragment
    @Nullable
    public final C3316a[] getButtons() {
        ArrayList arrayList = new ArrayList();
        int buttonsBg = MiThemeCompat.getImpl().getOperationPopUpNewStyle().getButtonsBg();
        C3316a.C0399a c0399a = new C3316a.C0399a(3);
        c0399a.e = true;
        c0399a.f28250f = !Eg();
        c0399a.f28259o = getResources().getDimensionPixelSize(R.dimen.dk1);
        c0399a.f28256l = buttonsBg;
        c0399a.f28253i = 1;
        c0399a.f28254j = MiThemeCompat.getImpl().getOperationSeekbar().getSeekbarButtonId(3);
        c0399a.f28257m = isNeedChangeColor();
        c0399a.f28249c = R.string.f3c;
        c0399a.f28252h = getDegree();
        c0399a.f28258n = new c();
        c0399a.f28248a = this;
        arrayList.add(new C3316a(c0399a));
        C3316a.C0399a c0399a2 = new C3316a.C0399a(5);
        c0399a2.e = false;
        c0399a2.f28250f = false;
        c0399a2.f28259o = getResources().getDimensionPixelSize(R.dimen.dk1);
        c0399a2.f28256l = buttonsBg;
        c0399a2.f28253i = 2;
        c0399a2.f28254j = MiThemeCompat.getImpl().getOperationSeekbar().getSeekbarButtonId(5);
        c0399a2.f28257m = isNeedChangeColor();
        c0399a2.f28249c = R.string.eq7;
        c0399a2.f28252h = getDegree();
        c0399a2.f28251g = this.e.f21793a0;
        c0399a2.f28258n = new d();
        c0399a2.f28248a = this;
        arrayList.add(new C3316a(c0399a2));
        return (C3316a[]) arrayList.toArray(new C3316a[2]);
    }

    @Override // com.android.camera.fragment.beauty.s
    public final String getCurrentType() {
        return getString(R.string.f43);
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "BeautySmoothLevelFragment";
    }

    public final void initSlideView() {
        d0 d0Var = (d0) Z.a.i().v(d0.class);
        this.e = d0Var;
        if (d0Var == null) {
            return;
        }
        this.mSlidingAdapter = MiThemeCompat.getImpl().getOperationSeekbar().getBeautyLevelSeekbarAdapter(requireContext(), "", this);
        int iV = com.android.camera.data.data.h.v("pref_beautify_skin_smooth_ratio_key", this.e.f21803h);
        com.android.camera.ui.J j10 = this.mSlidingAdapter;
        s5.d dVar = new s5.d();
        dVar.f28267a = "pref_beautify_skin_smooth_ratio_key";
        dVar.b = 0;
        dVar.f28268c = null;
        dVar.d = 2;
        dVar.f28269f = null;
        dVar.e = 5;
        j10.initDataList(dVar, ComponentRunningBeautyLevelMM.createBeautyData("pref_beautify_skin_smooth_ratio_key"), String.valueOf(com.android.camera.data.data.h.q("pref_beautify_skin_smooth_ratio_key", this.e.f21803h)));
        e0.q qVarF = Z.a.f();
        this.mCurrentMode = qVarF.B(qVarF.f21573r);
        boolean zEg = Eg();
        this.mCombineSlideView.b(this.mSlidingAdapter, Math.round(r3.mapValueToPosition(zEg ? String.valueOf(iV) : SessionDescription.SUPPORTED_SDP_VERSION)), getButtons());
        if (zEg && iV == Integer.valueOf(SessionDescription.SUPPORTED_SDP_VERSION).intValue()) {
            d0();
        }
        this.f13623a = iV;
        View slideView = this.mCombineSlideView.getSlideView();
        if (slideView != null) {
            slideView.setOnTouchListener(new b(new GestureDetector(getContext(), new a())));
        }
    }

    @Override // com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.G0() && com.android.camera.data.data.o.S()) {
            a.c.f9016m.a();
        }
        initSlideView();
    }

    @Override // com.android.camera.fragment.BasePanelFragment
    public final boolean isOnlySlideBar() {
        return true;
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyDataChanged(int i10, int i11) {
        super.notifyDataChanged(i10, i11);
        String str = this.f13625f;
        if (str == null || !this.d) {
            return;
        }
        this.f13625f = null;
        this.d = false;
        Log.e(this.TAG, "notifyDataChanged setBeautyLevel: ".concat(str), new Object[0]);
        onManuallyDataChanged(str, 3);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (((C3316a) view.getTag()).f28236a != 5) {
            d0();
        }
    }

    @Override // i2.InterfaceC2753i
    public final void onManuallyDataChanged(String str, int i10) {
        if (str == null || str.isEmpty()) {
            return;
        }
        this.f13625f = str;
        if (V3.B.a() == null) {
            this.d = true;
            Log.e(this.TAG, A.Q.e("setBeautyLevel: ", str, " configChanges = null"), new Object[0]);
            return;
        }
        LogU.i(this.TAG, "setBeautyLevel: zoomValue=" + str + ", action=" + i10);
        Cf(Integer.parseInt(str));
        if (this.f13624c.equals(SessionDescription.SUPPORTED_SDP_VERSION) && !str.equals(SessionDescription.SUPPORTED_SDP_VERSION) && !Eg()) {
            Yf();
        }
        if (str.equals(SessionDescription.SUPPORTED_SDP_VERSION)) {
            d0();
        }
        this.b = str;
        this.f13623a = Integer.valueOf(SessionDescription.SUPPORTED_SDP_VERSION).intValue();
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        g.a.f8386a.a(InterfaceC1080l.class, this);
    }

    @Override // com.android.camera.fragment.beauty.BaseSlideViewPagerFragment
    public final void setSlideContentDescription() {
        this.mCombineSlideView.announceForAccessibility(getString(R.string.f43));
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        g.a.f8386a.b(InterfaceC1080l.class, this);
    }

    @Override // com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.android.camera.fragment.AbstractFragment
    public final void updateLayout4GalleryMode(View view, @Nullable Bundle bundle) {
        super.updateLayout4GalleryMode(view, bundle);
        this.mCombineSlideView.setLayoutType(AbstractC1571c.b.f16843a);
    }

    @Override // com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.android.camera.fragment.AbstractFragment
    public final void updateLayout4LaptopMode(View view, @Nullable Bundle bundle) {
        super.updateLayout4LaptopMode(view, bundle);
        this.mCombineSlideView.setLayoutType(AbstractC1571c.b.f16843a);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4Normal(View view, @Nullable Bundle bundle) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mCombineSlideView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = C3290b.l();
        }
    }

    @Override // com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.android.camera.fragment.AbstractFragment
    public final void updateView4Pad(View view, @Nullable Bundle bundle) {
        super.updateView4Pad(view, bundle);
        this.mCombineSlideView.setLayoutType(AbstractC1571c.b.b);
        this.mSlidingAdapter.updateColor(Y.a.f10219f.h());
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mCombineSlideView.getLayoutParams();
        Context context = view.getContext();
        kotlin.jvm.internal.l.f(context, "context");
        marginLayoutParams.leftMargin = Math.max(0, C3226a.d(C3226a.f(context, true)) - getResources().getDimensionPixelSize(R.dimen.d6c));
        marginLayoutParams.height = getResources().getDimensionPixelSize(R.dimen.d69);
    }

    @Override // com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.android.camera.fragment.AbstractFragment
    public final void updateView4SecondScreen(View view, @Nullable Bundle bundle) {
        super.updateView4SecondScreen(view, bundle);
        initSlideView();
        this.mCombineSlideView.setLayoutType(AbstractC1571c.b.f16844c);
        this.mSlidingAdapter.updateColor(isNeedChangeColor());
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mCombineSlideView.getLayoutParams();
        layoutParams.rightMargin = -getResources().getDimensionPixelSize(R.dimen.dg0);
        layoutParams.gravity = GravityCompat.END;
        layoutParams.height = -1;
    }
}
