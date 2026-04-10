package com.android.camera.fragment.softlight;

import A.C0624s3;
import A3.N;
import S3.g;
import V3.B;
import V3.G0;
import V3.R0;
import X3.f;
import Z.a;
import android.view.View;
import androidx.annotation.NonNull;
import cc.C1439d;
import com.android.camera.R;
import com.android.camera.features.mode.capture.A;
import com.android.camera.fragment.BaseViewPagerFragment;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.ui.AbstractC1571c;
import com.android.camera.ui.CombineSlideView;
import com.android.camera.ui.J;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.custom.mm.top.M;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import f0.f0;
import g5.c;
import i1.b;
import i2.InterfaceC2753i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import s5.C3316a;
import s5.d;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentSoftlightBrightness extends BaseViewPagerFragment implements InterfaceC2753i, AbstractC1571c.e, View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public J f14644a;
    public CombineSlideView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f0 f14645c;

    public final void Cf() {
        int iMapValueToPosition = (int) this.f14644a.mapValueToPosition(String.valueOf(this.f14645c.f21838g));
        if (this.f14645c.i()) {
            this.b.h(2, true);
            this.b.k(-2.0f, false);
        } else {
            this.b.h(2, false);
            this.b.k(iMapValueToPosition, false);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.ed_;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentSoftlightBrightness";
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f14645c = (f0) a.i().v(f0.class);
        this.b = (CombineSlideView) view.findViewById(R.id.softlight_brightness_combineslideview);
        this.f14644a = MiThemeCompat.getImpl().getOperationSeekbar().getBeautyLevelSeekbarAdapter(requireContext(), "", this);
        int i10 = this.f14645c.f21836c[0];
        int i11 = i10 + 1;
        ArrayList arrayList = new ArrayList(i11);
        if ((i10 & 1) == 0) {
            arrayList.add(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
        }
        this.f14645c.getClass();
        String[] strArr = new String[i10];
        int i12 = 0;
        int i13 = 1;
        while (i13 < i11) {
            strArr[i12] = String.valueOf(i13);
            i13++;
            i12++;
        }
        arrayList.addAll(Arrays.asList(strArr));
        J j10 = this.f14644a;
        d dVar = new d();
        dVar.f28267a = null;
        dVar.b = 0;
        dVar.f28268c = null;
        dVar.d = 2;
        dVar.f28269f = null;
        dVar.e = 2;
        j10.initDataList(dVar, arrayList, String.valueOf(this.f14645c.f21836c[0] / 2));
        CombineSlideView combineSlideView = this.b;
        J j11 = this.f14644a;
        C3316a.C0399a c0399a = new C3316a.C0399a(2);
        c0399a.f28250f = false;
        c0399a.f28251g = true;
        c0399a.e = true;
        c0399a.f28256l = A.a();
        c0399a.f28259o = getResources().getDimensionPixelSize(R.dimen.dk1);
        c0399a.f28253i = 1;
        c0399a.f28255k = MiThemeCompat.getImpl().getOperationSeekbar().getSeekbarAutoSelectButtonId();
        c0399a.f28254j = MiThemeCompat.getImpl().getOperationSeekbar().getSeekbarButtonId(2);
        c0399a.f28249c = R.string.g9l;
        c0399a.f28252h = getDegree();
        c0399a.f28248a = this;
        c0399a.f28258n = new androidx.constraintlayout.core.a(17);
        combineSlideView.b(j11, -2.0f, new C3316a(c0399a));
        this.b.setListener(this);
        Cf();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Optional<R0> optionalImpl = R0.impl();
        if (!optionalImpl.isPresent() || optionalImpl.get().isDoingAction()) {
            return;
        }
        boolean zI = this.f14645c.i();
        boolean z4 = !zI;
        LogU.i(this.TAG, "click SoftlightAutoButton: " + z4);
        G4.a.f("click_bright_auto", Boolean.valueOf(z4), null, "none");
        this.f14645c.d = z4;
        this.b.h(2, z4);
        this.b.k(!zI ? -2.0f : (int) this.f14644a.mapValueToPosition(String.valueOf(this.f14645c.f21838g)), true);
        B.impl().ifPresent(new b(9));
    }

    @Override // i2.InterfaceC2753i
    public final void onManuallyDataChanged(String str, int i10) {
        int iMapValueToPosition = (int) this.f14644a.mapValueToPosition(str);
        Log.d(this.TAG, "onManuallyDataChanged: new = " + str + ", position = " + iMapValueToPosition, new Object[0]);
        f0 f0Var = this.f14645c;
        f0Var.d = false;
        f0Var.f21838g = Integer.parseInt(str);
        this.b.h(2, false);
        g.a.f8386a.d(f.class).ifPresent(new N(str, 5));
        B.impl().ifPresent(new c(11));
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment, com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.b.i(2, this.f14645c.e);
        Cf();
    }

    @Override // com.android.camera.ui.AbstractC1571c.e
    public final void onTouchUpState(int i10) {
        int i11 = this.f14645c.f21838g;
        LogU.i(this.TAG, "onTouchUpState: " + i11);
        G4.a.f("click_bright_manual", Integer.valueOf(i11), null, "none");
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment
    public final void onViewCreatedAndJumpOut() {
        super.onViewCreatedAndJumpOut();
        G0.impl().ifPresent(new M(17));
        this.b.setEnabled(false);
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment
    public final void onViewCreatedAndVisibleToUser(boolean z4) {
        super.onViewCreatedAndVisibleToUser(z4);
        this.b.setEnabled(true);
    }

    @Override // i2.InterfaceC2753i
    public final void onZoomItemSlideOn(int i10, boolean z4, int i11) {
        if (isAdded()) {
            if (i11 == 0 || 1 == i11) {
                C0624s3.a().i(0.5f, 8);
            }
            if (i11 == 0 || 2 == i11) {
                C1439d.f().b();
            }
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        list.addAll(this.b.a(i10));
    }
}
