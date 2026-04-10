package com.android.camera.fragment.fastmotion;

import A.X;
import A3.C0741x1;
import O9.f;
import S3.g;
import T.a;
import T.b;
import V1.v;
import V1.x;
import V3.B;
import V3.InterfaceC1098u0;
import V3.N0;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import b0.A0;
import b0.B0;
import b0.C1311m0;
import b0.E0;
import b0.F0;
import b0.U0;
import com.android.camera.R;
import com.android.camera.data.data.c;
import com.android.camera.data.data.r;
import com.android.camera.features.mode.capture.A;
import com.android.camera.fragment.BaseViewPagerFragment;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.ui.AbstractC1571c;
import com.android.camera.ui.CombineSlideView;
import com.android.camera.ui.J;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import e0.q;
import f0.C2308j;
import i2.InterfaceC2752h;
import io.reactivex.Completable;
import java.util.List;
import s0.C3290b;
import s0.C3294f;
import s5.C3316a;
import s5.d;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentFastMotionProExtra extends BaseViewPagerFragment implements N0, InterfaceC2752h, View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f14167a;
    public View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CombineSlideView f14168c;

    public static class ItemPadding extends RecyclerView.ItemDecoration {
        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            if (recyclerView.getAdapter() == null || childAdapterPosition == recyclerView.getAdapter().getItemCount() - 1) {
                return;
            }
            rect.set(0, 0, 0, 0);
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    public final void configFragmentData(b bVar) {
        super.configFragmentData(bVar);
        bVar.a(4, new int[0]);
        bVar.a(6, new int[0]);
        bVar.a(2, new int[0]);
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment, com.android.camera.fragment.BasePanelFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final a constructConfigItem() {
        a.C0102a c0102a = new a.C0102a();
        c0102a.f8491a = true;
        c0102a.b = true;
        c0102a.f8492c = false;
        c0102a.d = 10;
        return c0102a.a();
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 16777202;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return C3290b.U() ? R.layout.ebv : R.layout.ebu;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentFastMotionProExtra";
    }

    @Override // com.android.camera.fragment.BasePanelFragment
    public final View getSeekbarView() {
        return this.f14168c;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r8v0, resolved type: com.android.camera.data.data.c */
    /* JADX WARN: Multi-variable type inference failed */
    public final void initAdapter(c cVar) {
        J apertureSeekbarAdapter;
        if (!isAdded() || isDetached()) {
            return;
        }
        switch (cVar.getDisplayTitleString()) {
            case R.string.g5x /* 2132020073 */:
                if (!((C2308j) Z.a.i().v(C2308j.class)).C()) {
                    apertureSeekbarAdapter = MiThemeCompat.getImpl().getOperationSeekbar().getApertureSeekbarAdapter(requireContext(), cVar, this.mCurrentMode, this);
                    d dVar = new d();
                    dVar.f28267a = null;
                    dVar.b = R.string.glu;
                    dVar.f28268c = null;
                    dVar.d = 3;
                    dVar.f28269f = null;
                    dVar.e = 0;
                    apertureSeekbarAdapter.initDataList(dVar, null, null);
                } else {
                    apertureSeekbarAdapter = MiThemeCompat.getImpl().getOperationSeekbar().getApertureSeekbarAdapter1(requireContext(), cVar, this.mCurrentMode, this);
                    d dVar2 = new d();
                    dVar2.f28267a = null;
                    dVar2.b = R.string.glu;
                    dVar2.f28268c = null;
                    dVar2.d = -1;
                    dVar2.f28269f = null;
                    dVar2.e = 0;
                    apertureSeekbarAdapter.initDataList(dVar2, null, null);
                }
                break;
            case R.string.g_d /* 2132020335 */:
            case R.string.g_w /* 2132020370 */:
            case R.string.geb /* 2132020734 */:
                apertureSeekbarAdapter = MiThemeCompat.getImpl().getOperationSeekbar().getExtraHorizontalSeekbarAdapter(requireContext(), cVar, this.mCurrentMode, this);
                break;
            case R.string.gd6 /* 2132020638 */:
                apertureSeekbarAdapter = MiThemeCompat.getImpl().getOperationSeekbar().getWBSeekbarAdapter(requireContext(), cVar, this.mCurrentMode, this);
                break;
            case R.string.gf7 /* 2132020789 */:
                apertureSeekbarAdapter = MiThemeCompat.getImpl().getOperationSeekbar().getFocusSeekbarAdapter(requireContext(), cVar, this.mCurrentMode, this);
                d dVar3 = new d();
                dVar3.f28267a = null;
                dVar3.b = 0;
                dVar3.f28268c = null;
                dVar3.d = 2;
                dVar3.f28269f = null;
                dVar3.e = 3;
                apertureSeekbarAdapter.initDataList(dVar3, null, null);
                break;
            default:
                throw new IllegalStateException("Unexpected value: " + cVar.getDisplayTitleString());
        }
        this.f14168c.setContentDescription(getString(cVar.getContentDescriptionString()));
        if (cVar.getDisplayTitleString() == R.string.g_w) {
            this.f14168c.b(apertureSeekbarAdapter, apertureSeekbarAdapter.mapValueToPosition(cVar.getComponentValue(this.mCurrentMode)), new C3316a[0]);
            return;
        }
        boolean zA = ((r) cVar).a();
        CombineSlideView combineSlideView = this.f14168c;
        float fMapValueToPosition = zA ? -2.0f : apertureSeekbarAdapter.mapValueToPosition(cVar.getComponentValue(this.mCurrentMode));
        C3316a.C0399a c0399a = new C3316a.C0399a(1);
        c0399a.f28250f = zA;
        c0399a.e = true;
        c0399a.f28249c = R.string.g9l;
        c0399a.f28256l = A.a();
        c0399a.f28251g = true;
        c0399a.f28259o = getResources().getDimensionPixelSize(R.dimen.dk1);
        c0399a.f28253i = MiThemeCompat.getImpl().getOperationSeekbar().getSeekbarAutoButtonGravity();
        c0399a.f28255k = MiThemeCompat.getImpl().getOperationSeekbar().getSeekbarAutoSelectButtonId();
        c0399a.f28254j = MiThemeCompat.getImpl().getOperationSeekbar().getSeekbarButtonId(1);
        c0399a.f28252h = getDegree();
        c0399a.f28248a = this;
        c0399a.f28258n = new X(8);
        combineSlideView.b(apertureSeekbarAdapter, fMapValueToPosition, new C3316a(c0399a));
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.b = view;
        this.f14168c = (CombineSlideView) view.findViewById(R.id.manually_extra_combineslideview);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final boolean notifyLayoutResetType() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0042  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        String strValueOf;
        String str;
        C3316a c3316a = (C3316a) view.getTag();
        String string = getString(this.f14167a.getDisplayTitleString());
        if (getString(R.string.gd6).equals(string)) {
            strValueOf = String.valueOf(1);
        } else if (getString(R.string.g5x).equals(string)) {
            strValueOf = X.a.b;
        } else if (!getString(R.string.geb).equals(string)) {
            strValueOf = getString(R.string.gf7).equals(string) ? String.valueOf(1000) : getString(R.string.g_d).equals(string) ? SessionDescription.SUPPORTED_SDP_VERSION : null;
        }
        J drawAdapter = this.f14168c.getDrawAdapter();
        if (c3316a.f28238f) {
            String strE = ((r) this.f14167a).e(this.mCurrentMode);
            if (!strE.equals(strValueOf)) {
                this.f14168c.k(Math.round(drawAdapter.mapValueToPosition(strE)), true);
                str = strE;
                String componentValue = this.f14167a.getComponentValue(this.mCurrentMode);
                this.f14167a.setComponentValue(this.mCurrentMode, str);
                onManuallyDataChanged(this.f14167a, componentValue, str, false, this.mCurrentMode, 1);
            }
            strValueOf = (String) drawAdapter.mapPositionToValue(drawAdapter.getRealCount() / 2);
            this.f14168c.k(drawAdapter.getRealCount() / 2, true);
        } else {
            this.f14168c.k(-2.0f, true);
        }
        str = strValueOf;
        String componentValue2 = this.f14167a.getComponentValue(this.mCurrentMode);
        this.f14167a.setComponentValue(this.mCurrentMode, str);
        onManuallyDataChanged(this.f14167a, componentValue2, str, false, this.mCurrentMode, 1);
    }

    @Override // V3.N0
    @JacocoIgnore(ignore = false, key = "isSupportMiHandle", type = 0)
    public final void onCustomWheelScroll(c cVar, boolean z4) {
        J drawAdapter;
        CombineSlideView combineSlideView = this.f14168c;
        if (combineSlideView == null || (drawAdapter = combineSlideView.getDrawAdapter()) == null) {
            return;
        }
        drawAdapter.onCustomWheelScroll(z4);
        resetData(cVar);
    }

    @Override // com.android.camera.fragment.BaseFragment
    /* JADX INFO: renamed from: onExclusionCallback */
    public final void lambda$exclusiveRequest$1(boolean z4) {
        super.lambda$exclusiveRequest$1(z4);
        if (z4) {
            return;
        }
        X3.c.impl().ifPresent(new Wc.a(3));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: com.android.camera.data.data.c */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a9  */
    @Override // i2.InterfaceC2752h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onManuallyDataChanged(c cVar, String str, String str2, boolean z4, int i10, int i11) {
        InterfaceC1098u0 interfaceC1098u0A;
        boolean z7;
        X3.c cVar2;
        if (isEnableClick() && i10 == this.mCurrentMode && (interfaceC1098u0A = InterfaceC1098u0.a()) != null) {
            switch (cVar.getDisplayTitleString()) {
                case R.string.g5x /* 2132020073 */:
                    C1311m0 c1311m0 = (C1311m0) cVar;
                    c1311m0.I(i10, str2);
                    interfaceC1098u0A.Tb(c1311m0, str, str2, i11);
                    z7 = false;
                    if (cVar instanceof r) {
                        this.f14168c.h(1, ((r) cVar).a());
                    }
                    cVar2 = (X3.c) g.a.f8386a.c(X3.c.class);
                    if (cVar2 != null) {
                        cVar2.updateEVState(i10);
                        cVar2.J3();
                        cVar2.notifySpecifyDataSetChange(R.string.gl9);
                        cVar2.notifySpecifyDataSetChange(cVar.getDisplayTitleString());
                        if (z7) {
                            ((B0) Z.a.a().v(B0.class)).getClass();
                            cVar2.notifySpecifyDataSetChange(f.pref_camera_manually_exposure_value_abbr);
                        }
                    }
                    if (C3290b.U()) {
                        B.impl().ifPresent(new x(4));
                    }
                    break;
                case R.string.g_d /* 2132020335 */:
                    ((F0) cVar).h(this.mCurrentMode, str2);
                    interfaceC1098u0A.k5(i11, str, str2);
                    z7 = true;
                    if (cVar instanceof r) {
                    }
                    cVar2 = (X3.c) g.a.f8386a.c(X3.c.class);
                    if (cVar2 != null) {
                    }
                    if (C3290b.U()) {
                    }
                    break;
                case R.string.g_w /* 2132020370 */:
                    interfaceC1098u0A.ge(i11, str2);
                    z7 = false;
                    if (cVar instanceof r) {
                    }
                    cVar2 = (X3.c) g.a.f8386a.c(X3.c.class);
                    if (cVar2 != null) {
                    }
                    if (C3290b.U()) {
                    }
                    break;
                case R.string.gd6 /* 2132020638 */:
                    ((U0) cVar).k(this.mCurrentMode, str2);
                    interfaceC1098u0A.e7(i11, str2, z4);
                    z7 = false;
                    if (cVar instanceof r) {
                    }
                    cVar2 = (X3.c) g.a.f8386a.c(X3.c.class);
                    if (cVar2 != null) {
                    }
                    if (C3290b.U()) {
                    }
                    break;
                case R.string.geb /* 2132020734 */:
                    A0 a02 = (A0) cVar;
                    a02.o(this.mCurrentMode, str2);
                    interfaceC1098u0A.Oa(a02, str, str2, i11);
                    z7 = true;
                    if (cVar instanceof r) {
                    }
                    cVar2 = (X3.c) g.a.f8386a.c(X3.c.class);
                    if (cVar2 != null) {
                    }
                    if (C3290b.U()) {
                    }
                    break;
                case R.string.gf7 /* 2132020789 */:
                    E0 e02 = (E0) cVar;
                    e02.g(this.mCurrentMode, str2);
                    interfaceC1098u0A.Jd(e02, str, str2, i11);
                    z7 = false;
                    if (cVar instanceof r) {
                    }
                    cVar2 = (X3.c) g.a.f8386a.c(X3.c.class);
                    if (cVar2 != null) {
                    }
                    if (C3290b.U()) {
                    }
                    break;
            }
        }
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment, com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.BaseFragment, com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        provideAnimateElement(this.mCurrentMode, null, 2);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        if ((i11 & 256) == 256 || i11 == 512) {
            X3.c.impl().ifPresent(new v(6));
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        list.addAll(this.f14168c.a(i10));
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        ((g) fVar).a(N0.class, this);
    }

    @Override // com.android.camera.fragment.BasePanelFragment, V3.N0
    public final void removeExtra() {
        showSlideMaskView(false);
        unloadFragment();
    }

    @Override // V3.N0
    public final void resetData(c cVar) {
        this.f14167a = cVar;
        if (cVar != null) {
            initAdapter(cVar);
            cVar.getDisplayTitleString();
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    public final void setClickEnable(boolean z4) {
        super.setClickEnable(z4);
        CombineSlideView combineSlideView = this.f14168c;
        if (combineSlideView != null) {
            combineSlideView.setEnabled(z4);
        }
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        ((g) fVar).b(N0.class, this);
    }

    @Override // V3.N0
    public final void updateData() {
        q qVarF = Z.a.f();
        this.mCurrentMode = qVarF.B(qVarF.f21573r);
        c cVar = this.f14167a;
        if (cVar != null) {
            initAdapter(cVar);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateLayout4GalleryMode(View view, @Nullable Bundle bundle) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.gravity = 80;
        layoutParams.bottomMargin = C3290b.i() - getResources().getDimensionPixelSize(R.dimen.bxs);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateLayout4LaptopMode(View view, @Nullable Bundle bundle) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.gravity = 80;
        layoutParams.bottomMargin = C3290b.i();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        if (C3290b.U()) {
            layoutParams.leftMargin = getResources().getDimensionPixelSize(R.dimen.cco) + r5.c.i();
            if (C3290b.e()) {
                layoutParams.leftMargin += C3294f.f28108n ? C3290b.p(0).left : C3290b.p(1).left;
            } else {
                layoutParams.leftMargin = getResources().getDimensionPixelSize(R.dimen.d5y);
            }
            layoutParams.bottomMargin = 0;
            layoutParams.gravity = 19;
            layoutParams.width = -2;
            layoutParams.height = getResources().getDimensionPixelSize(R.dimen.d63);
            CombineSlideView combineSlideView = this.f14168c;
            if (combineSlideView != null) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) combineSlideView.getLayoutParams();
                layoutParams2.width = getResources().getDimensionPixelSize(R.dimen.d6d);
                layoutParams2.height = C3290b.k() / 2;
                layoutParams2.gravity = 8388627;
                this.f14168c.setLayoutType(AbstractC1571c.b.b);
            }
        } else {
            layoutParams.bottomMargin = C3290b.i() - getResources().getDimensionPixelSize(R.dimen.dhr);
            layoutParams.width = C3290b.l();
            this.f14168c.setLayoutType(AbstractC1571c.b.f16843a);
            view.setLayoutParams(layoutParams);
        }
        X3.c.impl().ifPresent(new C0741x1(this, 14));
    }

    @Override // V3.N0
    public final void updateWithNewValue(int i10, String str) {
        if (this.f14168c == null || i10 != this.f14167a.getDisplayTitleString()) {
            return;
        }
        this.f14168c.k(this.f14167a.findIndexOfValue(str), true);
    }
}
