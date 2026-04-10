package com.android.camera.fragment.manually;

import A.B2;
import A.C0558f1;
import A.C0563g1;
import A.C0587l0;
import A.C0628t2;
import A.N;
import A.RunnableC0556f;
import S3.f;
import S3.g;
import S3.j;
import T.a;
import T.b;
import V1.C1056g;
import V3.B;
import V3.C;
import V3.H;
import V3.InterfaceC1094s0;
import V3.InterfaceC1096t0;
import V3.InterfaceC1098u0;
import V3.N0;
import V3.e1;
import V3.j1;
import V9.a;
import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b0.A0;
import b0.B0;
import b0.C1299g0;
import b0.C1301h0;
import b0.C1311m0;
import b0.C1336z0;
import b0.D0;
import b0.E0;
import b0.F0;
import b0.U0;
import com.android.camera.R;
import com.android.camera.data.data.c;
import com.android.camera.data.data.o;
import com.android.camera.data.data.r;
import com.android.camera.features.mode.capture.A;
import com.android.camera.fragment.BasePanelFragment;
import com.android.camera.fragment.beauty.P;
import com.android.camera.fragment.top.C1528o;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.L;
import com.android.camera.ui.AbstractC1571c;
import com.android.camera.ui.CombineSlideView;
import com.android.camera.ui.J;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.custom.mm.cinemaster.e;
import com.android.camera2.compat.theme.custom.mm.top.C1638v;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.microfilm.dualcam.mode.m;
import d3.i;
import e0.q;
import f0.C2308j;
import f0.u0;
import g1.C2621b;
import hd.C2701c;
import i2.InterfaceC2752h;
import io.reactivex.Completable;
import java.util.Arrays;
import java.util.List;
import s0.C3290b;
import s0.C3294f;
import s5.C3316a;
import s5.d;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentManuallyExtra extends BasePanelFragment implements N0, InterfaceC2752h, View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CombineSlideView f14324a;
    public c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14325c = 160;

    @JacocoForceIgnore
    public final boolean Cf() {
        int i10;
        if (L.m(this.mCurrentMode) || (i10 = this.mCurrentMode) == 228 || i10 == 163 || i10 == 162 || i10 == 171 || i10 == 173 || i10 == 175 || i10 == 227) {
            return true;
        }
        o.O(i10);
        o.R(this.mCurrentMode);
        return false;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    public final void configFragmentData(b bVar) {
        super.configFragmentData(bVar);
        if (this.f14325c == 160) {
            this.f14325c = this.mCurrentMode;
        }
        int i10 = this.f14325c;
        if (i10 != 167 && i10 != 180) {
            bVar.a(2, new int[0]);
            bVar.a(4, new int[0]);
            bVar.a(6, new int[0]);
        } else if (C3290b.S() || C3290b.N() || C3290b.L()) {
            bVar.a(2, new int[0]);
        }
        if (this.f14325c == 225) {
            bVar.a(21, new int[0]);
        }
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final a constructConfigItem() {
        a.C0102a c0102a = new a.C0102a();
        c0102a.f8491a = true;
        c0102a.b = true;
        c0102a.f8492c = true;
        c0102a.d = 2;
        return c0102a.a();
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 254;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return C3290b.U() ? R.layout.ebv : R.layout.ebu;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentManuallyExtra";
    }

    @Override // com.android.camera.fragment.BasePanelFragment
    public final View getSeekbarView() {
        return this.f14324a;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r12v0, resolved type: com.android.camera.data.data.c */
    /* JADX WARN: Multi-variable type inference failed */
    @JacocoForceIgnore
    public final void initAdapter(c cVar) {
        J apertureSeekbarAdapter1;
        if (!isAdded() || isDetached()) {
            return;
        }
        switch (cVar.getDisplayTitleString()) {
            case R.string.g5x /* 2132020073 */:
                apertureSeekbarAdapter1 = MiThemeCompat.getImpl().getOperationSeekbar().getApertureSeekbarAdapter1(requireContext(), cVar, this.mCurrentMode, this);
                if (!((C2308j) Z.a.i().v(C2308j.class)).C()) {
                    apertureSeekbarAdapter1 = MiThemeCompat.getImpl().getOperationSeekbar().getApertureSeekbarAdapter(requireContext(), cVar, this.mCurrentMode, this);
                    d dVar = new d();
                    dVar.f28267a = null;
                    dVar.b = R.string.glu;
                    dVar.f28268c = null;
                    dVar.d = 3;
                    dVar.f28269f = null;
                    dVar.e = 0;
                    apertureSeekbarAdapter1.initDataList(dVar, null, null);
                } else {
                    d dVar2 = new d();
                    dVar2.f28267a = null;
                    dVar2.b = R.string.glu;
                    dVar2.f28268c = null;
                    dVar2.d = -1;
                    dVar2.f28269f = null;
                    dVar2.e = 0;
                    apertureSeekbarAdapter1.initDataList(dVar2, null, null);
                }
                break;
            case R.string.g_d /* 2132020335 */:
            case R.string.g_w /* 2132020370 */:
            case R.string.geb /* 2132020734 */:
                apertureSeekbarAdapter1 = MiThemeCompat.getImpl().getOperationSeekbar().getExtraHorizontalSeekbarAdapter(requireContext(), cVar, this.mCurrentMode, this);
                break;
            case R.string.gd6 /* 2132020638 */:
                apertureSeekbarAdapter1 = MiThemeCompat.getImpl().getOperationSeekbar().getWBSeekbarAdapter(requireContext(), cVar, this.mCurrentMode, this);
                break;
            case R.string.gf7 /* 2132020789 */:
                apertureSeekbarAdapter1 = MiThemeCompat.getImpl().getOperationSeekbar().getFocusSeekbarAdapter(requireContext(), cVar, this.mCurrentMode, this);
                d dVar3 = new d();
                dVar3.f28267a = null;
                dVar3.b = 0;
                dVar3.f28268c = null;
                dVar3.d = 2;
                dVar3.f28269f = null;
                dVar3.e = 3;
                apertureSeekbarAdapter1.initDataList(dVar3, null, null);
                break;
            default:
                throw new IllegalStateException("Unexpected value: " + cVar.getDisplayTitleString());
        }
        if (cVar.getDisplayTitleString() != R.string.g_w) {
            boolean zA = ((r) cVar).a();
            CombineSlideView combineSlideView = this.f14324a;
            float fMapValueToPosition = zA ? -2.0f : apertureSeekbarAdapter1.mapValueToPosition(cVar.getComponentValue(this.mCurrentMode));
            C3316a.C0399a c0399a = new C3316a.C0399a(1);
            c0399a.f28250f = zA;
            c0399a.e = true;
            c0399a.f28251g = true;
            c0399a.f28249c = R.string.g9l;
            c0399a.f28256l = A.a();
            c0399a.f28253i = MiThemeCompat.getImpl().getOperationSeekbar().getSeekbarAutoButtonGravity();
            c0399a.f28259o = getResources().getDimensionPixelSize(R.dimen.dk1);
            c0399a.f28255k = MiThemeCompat.getImpl().getOperationSeekbar().getSeekbarAutoSelectButtonId();
            c0399a.f28254j = MiThemeCompat.getImpl().getOperationSeekbar().getSeekbarButtonId(1);
            c0399a.f28252h = this.mCurrentMode != 229 ? getDegree() : 0;
            c0399a.f28248a = this;
            c0399a.f28258n = new androidx.concurrent.futures.a(12);
            combineSlideView.b(apertureSeekbarAdapter1, fMapValueToPosition, new C3316a(c0399a));
        } else {
            if (B0.k(this.mCurrentMode)) {
                CombineSlideView combineSlideView2 = this.f14324a;
                float fMapValueToPosition2 = apertureSeekbarAdapter1.needFuzzy() ? apertureSeekbarAdapter1.mapValueToPosition(cVar.getComponentValue(this.mCurrentMode)) : Math.round(apertureSeekbarAdapter1.mapValueToPosition(cVar.getComponentValue(this.mCurrentMode)));
                C3316a.C0399a c0399a2 = new C3316a.C0399a(7);
                c0399a2.f28250f = !cVar.getComponentValue(this.mCurrentMode).equals(SessionDescription.SUPPORTED_SDP_VERSION);
                c0399a2.e = true;
                c0399a2.f28251g = true;
                c0399a2.f28249c = R.string.gl9;
                c0399a2.f28256l = A.a();
                c0399a2.f28253i = 1;
                c0399a2.f28259o = getResources().getDimensionPixelSize(R.dimen.dk1);
                c0399a2.f28254j = MiThemeCompat.getImpl().getOperationSeekbar().getSeekbarButtonId(7);
                c0399a2.f28252h = this.mCurrentMode != 229 ? getDegree() : 0;
                c0399a2.f28248a = this;
                c0399a2.f28258n = new B2(14);
                combineSlideView2.b(apertureSeekbarAdapter1, fMapValueToPosition2, new C3316a(c0399a2));
            } else {
                this.f14324a.b(apertureSeekbarAdapter1, apertureSeekbarAdapter1.needFuzzy() ? apertureSeekbarAdapter1.mapValueToPosition(cVar.getComponentValue(this.mCurrentMode)) : Math.round(apertureSeekbarAdapter1.mapValueToPosition(cVar.getComponentValue(this.mCurrentMode))), new C3316a[0]);
            }
        }
        this.f14324a.setContentDescription(getString(cVar.getContentDescriptionString()));
        if (C0628t2.f402f.d) {
            this.f14324a.postDelayed(new RunnableC0556f(this, 29), 400L);
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f14324a = (CombineSlideView) view.findViewById(R.id.manually_extra_combineslideview);
        showSlideMaskView(true);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.android.camera.fragment.AbstractFragment
    public final void notifyLayoutChange() {
        super.notifyLayoutChange();
        showSlideMaskView(true);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @JacocoForceIgnore
    public final boolean notifyLayoutResetType() {
        return true;
    }

    @Override // android.view.View.OnClickListener
    @SuppressLint({"NonConstantResourceId"})
    public final void onClick(View view) {
        String str;
        C3316a c3316a = (C3316a) view.getTag();
        int displayTitleString = this.b.getDisplayTitleString();
        String strValueOf = SessionDescription.SUPPORTED_SDP_VERSION;
        switch (displayTitleString) {
            case R.string.g5x /* 2132020073 */:
                strValueOf = X.a.b;
                break;
            case R.string.g_d /* 2132020335 */:
            case R.string.geb /* 2132020734 */:
                break;
            case R.string.g_w /* 2132020370 */:
                String componentValue = this.b.getComponentValue(this.mCurrentMode);
                this.b.setComponentValue(this.mCurrentMode, SessionDescription.SUPPORTED_SDP_VERSION);
                onManuallyDataChanged(this.b, componentValue, SessionDescription.SUPPORTED_SDP_VERSION, false, this.mCurrentMode, 1);
                this.f14324a.k(this.f14324a.getDrawAdapter().mapValueToPosition(SessionDescription.SUPPORTED_SDP_VERSION), true);
                return;
            case R.string.gd6 /* 2132020638 */:
                strValueOf = String.valueOf(1);
                break;
            case R.string.gf7 /* 2132020789 */:
                strValueOf = String.valueOf(1000);
                break;
            default:
                strValueOf = null;
                break;
        }
        J drawAdapter = this.f14324a.getDrawAdapter();
        if (c3316a.f28238f) {
            String strE = ((r) this.b).e(this.mCurrentMode);
            if (!strE.equals(strValueOf)) {
                this.f14324a.k(Math.round(drawAdapter.mapValueToPosition(strE)), true);
                str = strE;
                String componentValue2 = this.b.getComponentValue(this.mCurrentMode);
                this.b.setComponentValue(this.mCurrentMode, str);
                onManuallyDataChanged(this.b, componentValue2, str, false, this.mCurrentMode, 1);
            }
            strValueOf = (String) drawAdapter.mapPositionToValue(drawAdapter.getRealCount() / 2);
            this.f14324a.k(drawAdapter.getRealCount() / 2, true);
        } else {
            this.f14324a.k(-2.0f, true);
        }
        str = strValueOf;
        String componentValue22 = this.b.getComponentValue(this.mCurrentMode);
        this.b.setComponentValue(this.mCurrentMode, str);
        onManuallyDataChanged(this.b, componentValue22, str, false, this.mCurrentMode, 1);
    }

    @Override // V3.N0
    @JacocoIgnore(ignore = false, key = "isSupportMiHandle", type = 0)
    public final void onCustomWheelScroll(c cVar, boolean z4) {
        J drawAdapter;
        CombineSlideView combineSlideView = this.f14324a;
        if (combineSlideView == null || (drawAdapter = combineSlideView.getDrawAdapter()) == null) {
            return;
        }
        drawAdapter.onCustomWheelScroll(z4);
        resetData(cVar);
    }

    @Override // com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        if (this.mCurrentMode == 162) {
            j.impl().ifPresent(new m(7));
        }
        showSlideMaskView(false);
        super.onDestroyView();
    }

    @Override // com.android.camera.fragment.BaseFragment
    /* JADX INFO: renamed from: onExclusionCallback */
    public final void lambda$exclusiveRequest$1(boolean z4) {
        if (z4) {
            boolean z7 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.G0() && o.S()) {
                a.c.f9019p.a();
            }
            C.impl().ifPresent(new C0563g1(23));
        } else {
            boolean z10 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.G0() && o.S()) {
                a.c.f9019p.b(false);
            }
            InterfaceC1096t0.impl().ifPresent(new C1528o(16));
        }
        H.impl().ifPresent(new C0558f1(25));
    }

    @Override // androidx.fragment.app.Fragment
    @JacocoForceIgnore
    public final void onHiddenChanged(boolean z4) {
    }

    /* JADX DEBUG: Multi-variable search result rejected for r9v0, resolved type: com.android.camera.data.data.c */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // i2.InterfaceC2752h
    @JacocoForceIgnore
    public final void onManuallyDataChanged(c cVar, String str, String str2, boolean z4, int i10, int i11) {
        boolean z7;
        boolean z10 = false;
        if (!isEnableClick() || i10 != this.mCurrentMode) {
            Log.d(this.TAG, "onManuallyDataChanged ignored", new Object[0]);
            return;
        }
        InterfaceC1098u0 interfaceC1098u0A = InterfaceC1098u0.a();
        if (interfaceC1098u0A == null) {
            return;
        }
        if (interfaceC1098u0A.getModuleIndex() != this.mCurrentMode) {
            Log.w(this.TAG, "onManuallyDataChanged canceled receiver %d sender %d", Integer.valueOf(interfaceC1098u0A.getModuleIndex()), Integer.valueOf(this.mCurrentMode));
            return;
        }
        e1 e1VarA = e1.a();
        if (e1VarA == null) {
            return;
        }
        Log.d(this.TAG, N.g("onManuallyDataChanged oldValue is ", str, ", newValue is ", str2), new Object[0]);
        switch (cVar.getDisplayTitleString()) {
            case R.string.g5x /* 2132020073 */:
                float fRound = Math.round(Float.parseFloat(str2) * 100.0f) / 100.0f;
                String str3 = fRound + "";
                C1311m0 c1311m0 = (C1311m0) cVar;
                c1311m0.setComponentValue(this.mCurrentMode, str3);
                c1311m0.I(i10, str3);
                W3.a.impl().ifPresent(new P(fRound, 1));
                interfaceC1098u0A.Tb(c1311m0, str, str2, i11);
                z7 = false;
                z10 = true;
                break;
            case R.string.g70 /* 2132020174 */:
                D0 d02 = (D0) cVar;
                d02.m(this.mCurrentMode);
                interfaceC1098u0A.fe(d02, str, str2);
                z7 = false;
                z10 = true;
                break;
            case R.string.g_d /* 2132020335 */:
                ((F0) cVar).h(this.mCurrentMode, str2);
                interfaceC1098u0A.k5(i11, str, str2);
                z7 = true;
                z10 = true;
                break;
            case R.string.g_w /* 2132020370 */:
                interfaceC1098u0A.ge(i11, str2);
                H.impl().ifPresent(new C2621b(3));
                this.f14324a.h(7, !cVar.getComponentValue(this.mCurrentMode).equals(SessionDescription.SUPPORTED_SDP_VERSION));
                z7 = false;
                z10 = true;
                break;
            case R.string.gbw /* 2132020553 */:
                interfaceC1098u0A.T5((C1299g0) cVar, str, str2);
                z7 = false;
                z10 = true;
                break;
            case R.string.gbx /* 2132020555 */:
                interfaceC1098u0A.c6((C1301h0) cVar, str, str2);
                z7 = false;
                z10 = true;
                break;
            case R.string.gd6 /* 2132020638 */:
                ((U0) cVar).k(this.mCurrentMode, str2);
                interfaceC1098u0A.e7(i11, str2, z4);
                z7 = false;
                z10 = true;
                break;
            case R.string.gd_ /* 2132020654 */:
                interfaceC1098u0A.q6((C1336z0) cVar, this.mCurrentMode, true);
                z7 = false;
                break;
            case R.string.geb /* 2132020734 */:
                A0 a02 = (A0) cVar;
                a02.o(this.mCurrentMode, str2);
                interfaceC1098u0A.Oa(a02, str, str2, i11);
                z7 = true;
                z10 = true;
                break;
            case R.string.gf7 /* 2132020789 */:
                E0 e02 = (E0) cVar;
                e02.g(this.mCurrentMode, str2);
                interfaceC1098u0A.Jd(e02, str, str2, i11);
                z7 = false;
                z10 = true;
                break;
            default:
                z7 = false;
                z10 = true;
                break;
        }
        if (cVar instanceof r) {
            this.f14324a.h(1, ((r) cVar).a());
        }
        InterfaceC1096t0 interfaceC1096t0 = (InterfaceC1096t0) g.a.f8386a.c(InterfaceC1096t0.class);
        if (interfaceC1096t0 != null) {
            interfaceC1096t0.updateEVState(i10);
        }
        if (z10) {
            B.impl().ifPresent(new i1.b(1));
        }
        if (!z10 || C3290b.U()) {
            e1VarA.refreshExtraMenu();
            j1.impl().ifPresent(new C0587l0(25));
        } else {
            B.impl().ifPresent(new C1638v(6));
        }
        if (interfaceC1096t0 != null) {
            if (z10) {
                InterfaceC1094s0.impl().ifPresent(new C2701c(3));
            }
            InterfaceC1094s0.impl().ifPresent(new A.E0(cVar, 20));
            if (z7) {
                InterfaceC1094s0.impl().ifPresent(new com.xiaomi.microfilm.dualcam.mode.d(8));
            }
        }
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.BaseFragment, com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (this.mCurrentMode == 162) {
            j.impl().ifPresent(new i(5));
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    @JacocoForceIgnore
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        if ((i11 & 256) == 256 || i11 == 512 || i11 == 8 || i11 == 16) {
            unloadFragment();
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        CombineSlideView combineSlideView;
        super.provideRotateItem(list, i10);
        if (this.mCurrentMode == 229 || (combineSlideView = this.f14324a) == null || combineSlideView.a(i10).size() <= 0) {
            return;
        }
        list.addAll(this.f14324a.a(i10));
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment
    public final void register(f fVar) {
        super.register(fVar);
        ((g) fVar).a(N0.class, this);
        registerBackStack(this);
    }

    @Override // V3.N0
    public final void resetData(c cVar) {
        this.b = cVar;
        if (cVar == null) {
            return;
        }
        initAdapter(cVar);
        this.b.getDisplayTitleString();
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    public final void setClickEnable(boolean z4) {
        super.setClickEnable(z4);
        CombineSlideView combineSlideView = this.f14324a;
        if (combineSlideView != null) {
            combineSlideView.setEnabled(z4);
        }
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment
    public final void unRegister(f fVar) {
        super.unRegister(fVar);
        ((g) fVar).b(N0.class, this);
        unRegisterBackStack(this);
    }

    @Override // V3.N0
    @JacocoForceIgnore
    public final void updateData() {
        q qVarF = Z.a.f();
        this.mCurrentMode = qVarF.B(qVarF.f21573r);
        c cVar = this.b;
        if (cVar == null) {
            return;
        }
        initAdapter(cVar);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateLayout4LaptopMode(View view, @Nullable Bundle bundle) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.height = -2;
        layoutParams.bottomMargin = C3290b.i() - getResources().getDimensionPixelSize(R.dimen.dhw);
        layoutParams.width = C1056g.a(getContext(), 8, C3294f.f28108n).width;
        view.setLayoutParams(layoutParams);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @SuppressLint({"RtlHardcoded"})
    public final void updateView(View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        if (C3290b.U()) {
            layoutParams.leftMargin = this.mCurrentMode == 227 ? 0 : Cf() ? getResources().getDimensionPixelSize(R.dimen.d3m) : getResources().getDimensionPixelSize(R.dimen.d5y);
            CombineSlideView combineSlideView = this.f14324a;
            if (combineSlideView != null) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) combineSlideView.getLayoutParams();
                layoutParams2.width = getResources().getDimensionPixelSize(R.dimen.d6d);
                layoutParams2.height = C3290b.k() / 2;
                layoutParams2.gravity = 19;
                this.f14324a.setLayoutType(AbstractC1571c.b.b);
            }
            boolean z4 = C3294f.f28108n;
            int i10 = R.dimen.d6_;
            if (z4) {
                int i11 = C3290b.p(1).top;
                Resources resources = getResources();
                if (C3290b.e()) {
                    i10 = R.dimen.d4o;
                }
                layoutParams.bottomMargin = resources.getDimensionPixelSize(i10) + i11;
            } else {
                int i12 = C3290b.p(0).top;
                Resources resources2 = getResources();
                if (C3290b.e()) {
                    i10 = R.dimen.d4o;
                }
                layoutParams.bottomMargin = resources2.getDimensionPixelSize(i10) + i12;
            }
            layoutParams.gravity = 8388691;
            layoutParams.width = -2;
            layoutParams.height = getResources().getDimensionPixelSize(R.dimen.d62);
            view.setLayoutDirection(0);
            if (view.getParent() != null) {
                ((View) view.getParent()).setLayoutDirection(0);
            }
        } else {
            if (this.mCurrentMode == 229) {
                view.setLayoutDirection(0);
                layoutParams.height = getResources().getDimensionPixelSize(R.dimen.dhr);
                Rect rectD = ((u0) Z.a.i().v(u0.class)).b.d();
                int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.bs1) + (layoutParams.height / 2) + rectD.left;
                int iHeight = rectD.height();
                layoutParams.width = iHeight;
                layoutParams.leftMargin = dimensionPixelSize - (iHeight / 2);
                layoutParams.bottomMargin = (C3294f.f28100f - rectD.centerY()) - (layoutParams.height / 2);
                layoutParams.gravity = 83;
                view.setLayoutParams(layoutParams);
                view.setRotation(90.0f);
            } else {
                layoutParams.height = -2;
                layoutParams.bottomMargin = (C3290b.z() - C3290b.w()) - getResources().getDimensionPixelSize(R.dimen.dhw);
                layoutParams.width = C3290b.l();
                view.setLayoutParams(layoutParams);
            }
            this.f14324a.setLayoutType(AbstractC1571c.b.f16843a);
        }
        if (Cf()) {
            B0 b02 = (B0) Z.a.a().v(B0.class);
            this.b = b02;
            CombineSlideView combineSlideView2 = this.f14324a;
            b02.getClass();
            combineSlideView2.setContentDescription(getString(O9.f.pref_camera_manually_exposure_value_abbr));
        } else {
            InterfaceC1096t0.impl().ifPresent(new com.xiaomi.microfilm.vlog.mode.a(this, 6));
        }
        c cVar = this.b;
        if (cVar == null || cVar.getItems() == null || cVar.getItems().size() <= 0 || !Arrays.stream(new int[]{R.string.g70, R.string.gd6, R.string.gf7, R.string.geb, R.string.g5x, R.string.g_d, R.string.g_w}).anyMatch(new e(cVar, 1))) {
            return;
        }
        initAdapter(this.b);
        this.b.getDisplayTitleString();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4Flip(View view, @Nullable Bundle bundle, boolean z4) {
        super.updateView4Flip(view, bundle, z4);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        if (this.mCurrentMode != 229) {
            layoutParams.bottomMargin = (C3290b.z() - (z4 ? 0 : C3290b.w())) - getResources().getDimensionPixelSize(R.dimen.dhw);
        }
    }

    @Override // V3.N0
    public final void updateWithNewValue(int i10, String str) {
        if (this.f14324a == null || i10 != this.b.getDisplayTitleString()) {
            return;
        }
        this.f14324a.k(this.b.findIndexOfValue(str), true);
    }
}
