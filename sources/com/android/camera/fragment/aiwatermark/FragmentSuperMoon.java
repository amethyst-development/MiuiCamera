package com.android.camera.fragment.aiwatermark;

import A.C;
import Fc.k;
import J.b;
import J.c;
import J.d;
import J.e;
import J.l;
import J.m;
import V3.c1;
import Xb.C1115e;
import Z.a;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.Size;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.android.camera.R;
import com.android.camera.fragment.aiwatermark.FragmentSuperMoon;
import com.android.camera.fragment.watermark.wmSettingV1.fragment.FragmentWatermarkBase;
import com.android.camera.log.Log;
import f0.C2300b;
import java.util.List;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentSuperMoon extends FragmentWatermarkBase {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ImageView f13509k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f13510l;

    @Override // com.android.camera.fragment.watermark.wmSettingV1.fragment.FragmentWatermarkBase
    public final e Ac(int i10, String str) {
        if (this.b == null) {
            this.b = new e[5];
        }
        if (i10 == 11) {
            e[] eVarArr = this.b;
            if (eVarArr[0] == null) {
                eVarArr[0] = new l(this.f15080a, null);
            }
            return this.b[0];
        }
        if (this.f15081c >= 0) {
            if (str.equals(this.d)) {
                return this.b[this.f15081c];
            }
            this.d = str;
            ud(8, this.b[this.f15081c].getLayout());
        }
        str.getClass();
        switch (str) {
            case "super_moon_text_1":
                e[] eVarArr2 = this.b;
                if (eVarArr2[2] == null) {
                    eVarArr2[2] = new b(this.f15080a, null);
                }
                this.f15081c = 2;
                return this.b[2];
            case "super_moon_text_4":
                e[] eVarArr3 = this.b;
                if (eVarArr3[3] == null) {
                    eVarArr3[3] = new c(this.f15080a, null);
                }
                this.f15081c = 3;
                return this.b[3];
            case "super_moon_text_6":
                e[] eVarArr4 = this.b;
                if (eVarArr4[4] == null) {
                    eVarArr4[4] = new d(this.f15080a, null);
                }
                this.f15081c = 4;
                return this.b[4];
            default:
                e[] eVarArr5 = this.b;
                if (eVarArr5[1] == null) {
                    eVarArr5[1] = new m(this.f15080a, null);
                }
                this.f15081c = 1;
                return this.b[1];
        }
    }

    @Override // V3.InterfaceC1058a
    public final void F2() {
    }

    @Override // com.android.camera.fragment.watermark.wmSettingV1.fragment.FragmentWatermarkBase
    public final void Gd(View view) {
    }

    @Override // V3.InterfaceC1058a
    public final void Hd(boolean z4, int i10, long j10, long j11, String str) {
    }

    @Override // com.android.camera.fragment.watermark.wmSettingV1.fragment.FragmentWatermarkBase
    public final void Td(C2300b c2300b, H.m mVar) {
        H.m mVarJ = c2300b.j();
        if (mVar != null && mVar.b == 11 && !TextUtils.equals(mVar.f3225a, "super_moon_reset") && (mVarJ == null || TextUtils.equals(mVarJ.f3225a, "super_moon_reset"))) {
            c1.impl().ifPresent(new C(24));
        }
        super.Td(c2300b, mVar);
    }

    @Override // com.android.camera.fragment.watermark.wmSettingV1.fragment.FragmentWatermarkBase
    public final void We() {
        boolean z4;
        final int dimensionPixelOffset;
        final int dimensionPixelOffset2;
        C2300b c2300b = (C2300b) a.i().v(C2300b.class);
        if (c2300b == null) {
            return;
        }
        H.m mVarJ = c2300b.j();
        H.m mVar = (c2300b.g() && c2300b.f21783h == 188) ? c2300b.f21782g : null;
        Rect rectWc = FragmentWatermarkBase.wc();
        boolean z7 = true;
        if (mVarJ == null || TextUtils.equals("super_moon_reset", mVarJ.f3225a)) {
            ud(4, this.f15080a.getChildAt(1));
            z4 = false;
        } else {
            ke(rectWc, c2300b, mVarJ, "major_level");
            z4 = true;
        }
        if (mVar == null || TextUtils.equals("super_moon_reset", mVar.f3225a)) {
            int i10 = this.f15081c;
            if (i10 >= 0) {
                ud(4, this.b[i10].getLayout());
            }
            z7 = z4;
        } else {
            ke(rectWc, c2300b, mVar, "minor_level");
        }
        if (!z7) {
            ud(4, this.f13509k);
            k6(4);
            return;
        }
        Log.d(this.TAG, "updateWatermarkItemBackground E", new Object[0]);
        if (this.f13509k != null && isAdded()) {
            final FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f13509k.getLayoutParams();
            if (mVarJ == null || !TextUtils.equals(mVarJ.f3225a, "super_moon_window")) {
                dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.btu);
                dimensionPixelOffset2 = 0;
            } else {
                dimensionPixelOffset2 = getResources().getDimensionPixelOffset(R.dimen.btw);
                dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.btv);
            }
            final Size sizeD = C1115e.d(getContext(), R.drawable.bg_super_moon_effect);
            Log.d(this.TAG, "updateWatermarkItemBackground: size = " + sizeD + ", mWatermarkScaleSize = " + this.f15082f, new Object[0]);
            this.f15083g.post(new Runnable() { // from class: R1.h
                @Override // java.lang.Runnable
                public final void run() {
                    FragmentSuperMoon fragmentSuperMoon = this.f8139a;
                    fragmentSuperMoon.getClass();
                    Size size = sizeD;
                    int width = (int) (size.getWidth() * fragmentSuperMoon.f15082f);
                    FrameLayout.LayoutParams layoutParams2 = layoutParams;
                    layoutParams2.width = width;
                    layoutParams2.height = (int) (size.getHeight() * fragmentSuperMoon.f15082f);
                    layoutParams2.leftMargin = dimensionPixelOffset2;
                    layoutParams2.topMargin = dimensionPixelOffset;
                    fragmentSuperMoon.f13509k.setLayoutParams(layoutParams2);
                    fragmentSuperMoon.ud(0, fragmentSuperMoon.f13509k);
                }
            });
            Log.d(this.TAG, "updateWatermarkItemBackground X", new Object[0]);
        }
        k6(0);
    }

    @Override // V3.InterfaceC1058a
    public final void X0() {
    }

    @Override // V3.InterfaceC1058a
    public final void X4(H.m mVar) {
        Log.d(this.TAG, "updateWatermarkSample", new Object[0]);
        if (mVar == null) {
            Log.w(this.TAG, "updateWatermarkSample item is null", new Object[0]);
        } else {
            requireActivity().runOnUiThread(new k(1, this, mVar));
        }
    }

    @Override // com.android.camera.fragment.watermark.wmSettingV1.fragment.FragmentWatermarkBase
    public final void Zc(H.m mVar, e eVar, FrameLayout.LayoutParams layoutParams) {
    }

    @Override // V3.InterfaceC1058a
    public final void eg(String str) {
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 268435451;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.emk;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentSuperMoon";
    }

    @Override // V3.InterfaceC1058a
    public final void i9(boolean z4) {
    }

    @Override // com.android.camera.fragment.watermark.wmSettingV1.fragment.FragmentWatermarkBase
    public final void ie(int[] iArr, Rect rect, C2300b c2300b, H.m mVar) {
        int i10 = mVar.b;
        H.m mVar2 = c2300b.f21781f;
        if (mVar2 == null || !(mVar2.b == i10 || i10 == -1)) {
            H.m mVar3 = c2300b.f21782g;
            if (mVar3 != null) {
                mVar3.f3230i = iArr;
                mVar3.f3232k = rect;
            }
        } else {
            mVar2.f3230i = iArr;
            mVar2.f3232k = rect;
        }
        mVar.f3231j = iArr;
    }

    @Override // com.android.camera.fragment.BaseFragment
    public final int initDegree() {
        return 0;
    }

    @Override // com.android.camera.fragment.watermark.wmSettingV1.fragment.FragmentWatermarkBase, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f13509k = (ImageView) view.findViewById(R.id.watermark_sample_background_image_f);
        if (!C3290b.P() && !C3290b.M()) {
            ud(0, this.f15080a);
        } else {
            ud(8, this.f15080a);
            this.f13510l = true;
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.android.camera.fragment.AbstractFragment
    public final void notifyLayoutChange() {
        super.notifyLayoutChange();
        if (C3290b.P() || C3290b.M()) {
            return;
        }
        this.f13510l = false;
        ud(0, this.f15080a);
    }

    @Override // V3.InterfaceC1058a
    public final void o2(int i10) {
        int i11;
        View layout;
        if (C3290b.U() || (i11 = this.f15081c) < 0 || (layout = this.b[i11].getLayout()) == null || layout.getVisibility() == i10) {
            return;
        }
        layout.setVisibility(i10);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, 0);
    }

    @Override // com.android.camera.fragment.watermark.wmSettingV1.fragment.FragmentWatermarkBase
    public final void ud(int i10, View view) {
        if ((this.f13510l && view == this.f15080a) || view == null || view.getVisibility() == i10) {
            return;
        }
        view.setVisibility(i10);
    }
}
