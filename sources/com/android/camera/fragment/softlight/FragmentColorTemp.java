package com.android.camera.fragment.softlight;

import A.C0554e2;
import A.C0624s3;
import S3.g;
import V3.B;
import V3.G0;
import X3.f;
import Z.a;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import c5.C1426a;
import cc.C1439d;
import com.android.camera.R;
import com.android.camera.data.data.v;
import com.android.camera.fragment.BaseViewPagerFragment;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.ui.AbstractC1571c;
import com.android.camera.ui.ZoomViewMM;
import f0.f0;
import i2.InterfaceC2753i;
import java.util.Arrays;
import java.util.List;
import s0.C3290b;
import s5.d;
import vb.C3503b;
import z2.C3735b;
import z2.C3736c;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentColorTemp extends BaseViewPagerFragment implements InterfaceC2753i, AbstractC1571c.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ZoomViewMM f14628a;
    public LinearLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C3735b f14629c;
    public f0 d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f14630f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f14631g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f14632h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f14633i;

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.eda;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentColorTemp";
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.d = (f0) a.i().v(f0.class);
        this.b = (LinearLayout) view.findViewById(R.id.softlight_color_temp_horizontal_layout);
        int i10 = 0;
        ZoomViewMM zoomViewMM = new ZoomViewMM(getContext(), null, 0);
        this.f14628a = zoomViewMM;
        zoomViewMM.setContentDescription(getString(R.string.gmf));
        this.b.addView(this.f14628a, C3290b.l(), -1);
        String strI0 = v.i0();
        this.e = getResources().getColor(R.color.common_color_f97440, null);
        this.f14630f = getResources().getColor(R.color.common_color_f5a92d, null);
        this.f14631g = getResources().getColor(R.color.common_color_ffde9d, null);
        this.f14632h = getResources().getColor(R.color.common_color_d4e0ff, null);
        this.f14633i = getResources().getColor(R.color.common_color_82a5ff, null);
        C3735b c3735b = new C3735b(getContext(), String.valueOf(-2), this);
        this.f14629c = c3735b;
        int i11 = this.d.f21836c[1];
        int i12 = i11 < 8 ? 1 : 0;
        AbstractC1571c.a.b bVar = new AbstractC1571c.a.b(this.e, this.f14630f, this.f14632h, this.f14633i, this.f14631g);
        d dVar = new d();
        dVar.f28267a = null;
        dVar.b = 0;
        dVar.f28268c = null;
        dVar.d = i12;
        dVar.f28269f = bVar;
        dVar.e = 6;
        String[] strArr = new String[i11];
        int i13 = 0;
        while (i10 < i11) {
            strArr[i13] = String.valueOf(i10);
            i10++;
            i13++;
        }
        c3735b.initDataList(dVar, Arrays.asList(strArr), null);
        this.f14628a.setListener(this);
        this.f14628a.i(this.f14629c, getDegree());
        this.f14628a.j((int) this.f14629c.mapValueToPosition(strI0));
        this.f14628a.j(this.d.f21839h);
    }

    @Override // i2.InterfaceC2753i
    public final void onManuallyDataChanged(String str, int i10) {
        int iMapValueToPosition = (int) this.f14629c.mapValueToPosition(str);
        Log.d(this.TAG, "onManuallyDataChanged: new = " + str + ", value = " + iMapValueToPosition, new Object[0]);
        this.f14628a.j((float) iMapValueToPosition);
        f0 f0Var = this.d;
        f0Var.f21839h = iMapValueToPosition;
        int[] iArr = f0Var.f21840i;
        if (iMapValueToPosition >= iArr.length) {
            iMapValueToPosition = iArr.length - 1;
        } else if (iMapValueToPosition < 0) {
            iMapValueToPosition = 0;
        }
        g.a.f8386a.d(f.class).ifPresent(new C0554e2(this, iArr[iMapValueToPosition], 4));
        B.impl().ifPresent(new C3736c(0));
    }

    @Override // com.android.camera.ui.AbstractC1571c.e
    public final void onTouchUpState(int i10) {
        int i11 = this.d.f21839h;
        String str = C1426a.f11683a;
        double dMax = (int) Math.max(0.0d, i11);
        String str2 = C1426a.d[(int) Math.min(dMax, r5.length - 1)];
        LogU.i(this.TAG, "onTouchUpState: " + str2);
        G4.a.f("click_temp", str2, null, "none");
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment
    public final void onViewCreatedAndJumpOut() {
        super.onViewCreatedAndJumpOut();
        G0.impl().ifPresent(new C3503b(2));
    }

    @Override // i2.InterfaceC2753i
    public final void onZoomItemSlideOn(int i10, boolean z4, int i11) {
        if (isAdded()) {
            C0624s3.a().i(0.5f, 8);
            C1439d.f().b();
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        ZoomViewMM zoomViewMM = this.f14628a;
        if (zoomViewMM != null) {
            zoomViewMM.setRotate(i10);
        }
    }
}
