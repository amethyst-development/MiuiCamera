package com.android.camera.fragment.aiwatermark;

import A.B2;
import A.C0598n1;
import A.C0630u;
import A.C0635v;
import A.b4;
import A3.Y;
import E.a;
import H.d;
import H.m;
import J.e;
import J.h;
import J.i;
import J.j;
import J.k;
import J.o;
import J0.b;
import Ui.g;
import V3.InterfaceC1065d0;
import V3.InterfaceC1076j;
import V3.c1;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.core.content.res.ResourcesCompat;
import com.android.camera.R;
import com.android.camera.data.data.v;
import com.android.camera.fragment.watermark.wmSettingV1.fragment.FragmentWatermarkBase;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import f0.C2300b;
import f0.d0;
import j6.C2802g;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.function.Consumer;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentAIWatermark extends FragmentWatermarkBase {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f13498l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f13499m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f13500n;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public a f13497k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final R1.a f13501o = new R1.a(this, 0);

    public static /* synthetic */ void mf(FragmentAIWatermark fragmentAIWatermark, m mVar) {
        if (!fragmentAIWatermark.isAdded()) {
            Log.w(fragmentAIWatermark.TAG, "updateWatermarkSample fragment is not attached on ui thread", new Object[0]);
        } else {
            fragmentAIWatermark.f13498l = true;
            fragmentAIWatermark.Xc(mVar);
        }
    }

    @Override // com.android.camera.fragment.watermark.wmSettingV1.fragment.FragmentWatermarkBase
    public final e Ac(int i10, String str) {
        String str2;
        if (this.b == null) {
            this.b = new e[7];
        }
        if (this.f15081c >= 0 && (str2 = this.d) != null) {
            if (str.equals(str2)) {
                if (this.f13499m != getDegree()) {
                    ud(4, this.b[this.f15081c].getLayout());
                    this.f13499m = getDegree();
                }
                return this.b[this.f15081c];
            }
            ud(8, this.b[this.f15081c].getLayout());
        }
        this.f13499m = getDegree();
        this.d = str;
        str.getClass();
        switch (str) {
            case "time":
                e[] eVarArr = this.b;
                if (eVarArr[1] == null) {
                    eVarArr[1] = new o(this.f15080a, this.f13497k);
                }
                this.f15081c = 1;
                return this.b[1];
            case "location_time_1":
                e[] eVarArr2 = this.b;
                if (eVarArr2[3] == null) {
                    eVarArr2[3] = new i(this.f15080a, this.f13497k);
                }
                this.f15081c = 3;
                return this.b[3];
            case "location_time_2":
                e[] eVarArr3 = this.b;
                if (eVarArr3[4] == null) {
                    eVarArr3[4] = new j(this.f15080a, this.f13497k);
                }
                this.f15081c = 4;
                return this.b[4];
            case "longitude_latitude":
                return sf();
            case "location":
                e[] eVarArr4 = this.b;
                if (eVarArr4[2] == null) {
                    eVarArr4[2] = new h(this.f15080a, this.f13497k);
                }
                this.f15081c = 2;
                return this.b[2];
            default:
                e[] eVarArr5 = this.b;
                if (eVarArr5[0] == null) {
                    eVarArr5[0] = new J.a(this.f15080a, this.f13497k);
                }
                this.f15081c = 0;
                return this.b[0];
        }
    }

    @Override // V3.InterfaceC1058a
    public final void F2() {
        FrameLayout frameLayout = this.f15080a;
        if (frameLayout == null || frameLayout.getVisibility() == 8 || this.f15081c < 0) {
            return;
        }
        m mVarJ = ((C2300b) Z.a.i().v(C2300b.class)).j();
        e eVar = this.b[this.f15081c];
        Zc(mVarJ, eVar, (FrameLayout.LayoutParams) eVar.getLayout().getLayoutParams());
    }

    @Override // com.android.camera.fragment.watermark.wmSettingV1.fragment.FragmentWatermarkBase
    public final void Gd(View view) {
        if (this.f13498l) {
            this.f13498l = false;
            if (view == null || !isAdded()) {
                return;
            }
            Drawable drawable = ResourcesCompat.getDrawable(getResources(), R.drawable.aiwatermark_text_board, null);
            drawable.setAlpha(0);
            view.setBackground(drawable);
            ValueAnimator duration = ValueAnimator.ofInt(0, 255, 0).setDuration(1200L);
            duration.setInterpolator(new g());
            duration.setStartDelay(500L);
            duration.addUpdateListener(new N0.a(drawable, 1));
            duration.start();
        }
    }

    @Override // V3.InterfaceC1058a
    public final void Hd(final boolean z4, final int i10, final long j10, long j11, String str) {
        String str2 = this.TAG;
        Locale locale = Locale.ENGLISH;
        LogK.i(str2, "showing " + getResources().getString(i10) + " is " + z4 + " delayed " + j11 + " ms");
        this.f15083g.postDelayed(new Runnable() { // from class: R1.c
            @Override // java.lang.Runnable
            public final void run() {
                Optional<c1> optionalImpl = c1.impl();
                final int i11 = i10;
                final long j12 = j10;
                final boolean z7 = z4;
                optionalImpl.ifPresent(new Consumer() { // from class: R1.d
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        ((c1) obj).alertTopHint(z7 ? 0 : 4, i11, j12);
                    }
                });
            }
        }, str, j11);
    }

    @Override // V3.InterfaceC1058a
    public final void X0() {
        if (this.f15080a != null) {
            Ac(13, "punch_in_location").getLayout().setVisibility(4);
        }
    }

    @Override // V3.InterfaceC1058a
    public final void X4(m mVar) {
        Log.d(this.TAG, "updateWatermarkSample: ", new Object[0]);
        if (mVar == null) {
            Log.w(this.TAG, "updateWatermarkSample item is null", new Object[0]);
        } else if (isAdded()) {
            requireActivity().runOnUiThread(new b(2, this, mVar));
        } else {
            Log.w(this.TAG, "updateWatermarkSample fragment is not attached", new Object[0]);
        }
    }

    @Override // com.android.camera.fragment.watermark.wmSettingV1.fragment.FragmentWatermarkBase
    public final void Zc(m mVar, e eVar, FrameLayout.LayoutParams layoutParams) {
        int dimensionPixelSize;
        if (mVar == null || mVar.f3233l) {
            return;
        }
        Optional<U> map = InterfaceC1065d0.impl().map(new C0630u(11));
        Boolean bool = Boolean.FALSE;
        boolean zBooleanValue = ((Boolean) map.orElse(bool)).booleanValue();
        int i10 = mVar.e;
        if (((getDegree() == 0 && (i10 & 8) != 0) || (getDegree() == 270 && (i10 & 1) != 0)) && (C3290b.S() || C3290b.N())) {
            if (((Boolean) InterfaceC1065d0.impl().map(new C0635v(6)).orElse(bool)).booleanValue()) {
                layoutParams.bottomMargin = (int) (getResources().getDimensionPixelSize(R.dimen.dxt) / this.f15080a.getScaleX());
            } else {
                int i11 = 0;
                if (zBooleanValue) {
                    String strA = ((d0) Z.a.i().v(d0.class)).A();
                    if (strA != null) {
                        if (strA.equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE) || strA.equals("10")) {
                            dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.be6);
                        } else {
                            dimensionPixelSize = (int) ((getResources().getDimensionPixelSize(R.dimen.be6) + (((Integer) InterfaceC1076j.impl().map(new C0598n1(5)).orElse(Integer.valueOf(getResources().getDimensionPixelSize(R.dimen.bp_)))).intValue() - getResources().getDimensionPixelSize(R.dimen.bp_))) / this.f15080a.getScaleX());
                        }
                        i11 = dimensionPixelSize;
                    }
                    layoutParams.bottomMargin = i11;
                } else {
                    layoutParams.bottomMargin = 0;
                }
            }
        }
        eVar.getLayout().setLayoutParams(layoutParams);
    }

    @Override // V3.InterfaceC1058a
    public final void eg(String str) {
        this.f15083g.removeCallbacksAndMessages(str);
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 4082;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.e74;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentAIWatermark";
    }

    @Override // V3.InterfaceC1058a
    public final void i9(final boolean z4) {
        String str = this.TAG;
        Locale locale = Locale.ENGLISH;
        LogK.i(str, "updateTopAlert for AI watermark show = " + z4);
        this.f15083g.post(new Runnable() { // from class: R1.b
            @Override // java.lang.Runnable
            public final void run() {
                c1.impl().ifPresent(new Y(z4, 4));
            }
        });
    }

    @Override // com.android.camera.fragment.watermark.wmSettingV1.fragment.FragmentWatermarkBase
    public final void ie(int[] iArr, Rect rect, C2300b c2300b, m mVar) {
        if (this.e == null) {
            return;
        }
        Rect rect2 = new Rect(this.e);
        Rect rect3 = this.e;
        rect2.offset(-rect3.left, -rect3.top);
        rect.offset(-rect.left, -rect.top);
        a aVar = this.f13497k;
        if (aVar != null) {
            aVar.f2101k = this.f15080a.getScaleX();
            aVar.f2094a = rect2;
            aVar.f2099i = false;
            aVar.f2097g = iArr;
            C2300b c2300b2 = aVar.f2098h;
            m mVar2 = c2300b2.f21781f;
            if (mVar2 != null) {
                mVar2.f3230i = iArr;
                mVar2.f3232k = rect;
                return;
            }
            m mVar3 = c2300b2.f21782g;
            if (mVar3 != null) {
                mVar3.f3230i = iArr;
                mVar3.f3232k = rect;
            }
        }
    }

    @Override // com.android.camera.fragment.watermark.wmSettingV1.fragment.FragmentWatermarkBase, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        Rect rectF = v.f();
        R1.a aVar = this.f13501o;
        a aVar2 = new a();
        aVar2.f2096f = null;
        aVar2.f2097g = new int[4];
        aVar2.f2098h = null;
        aVar2.f2099i = false;
        aVar2.f2100j = null;
        aVar2.f2101k = 1.0f;
        aVar2.f2094a = rectF;
        aVar2.f2098h = (C2300b) Z.a.i().v(C2300b.class);
        aVar2.f2100j = aVar;
        this.f13497k = aVar2;
    }

    @Override // V3.InterfaceC1058a
    public final void o2(int i10) {
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        ArrayList<String> arrayList = d.d;
        d dVar = d.c.f3221a;
        dVar.getClass();
        q3.b.j().g(dVar.b);
        if (sf() != null) {
            sf().release();
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        ((C2300b) Z.a.i().v(C2300b.class)).l(true);
        if (this.mCurrentMode == 205 && Z.a.f().g("aiwatermark_first_use", true) && !C2802g.e()) {
            Z.a.f().m("aiwatermark_first_use", false);
            if (N3.d.c()) {
                return;
            }
            b4.e(getContext(), getString(R.string.f02), false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        int i10 = this.f15081c;
        if (i10 < 0 || this.d == null) {
            return;
        }
        ud(8, this.b[i10].getLayout());
        this.d = null;
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        int degree = getDegree();
        super.provideRotateItem(list, i10);
        if (degree == i10) {
            Log.d(this.TAG, "provideRotateItem: mWatermarkDegree == newDegree", new Object[0]);
            return;
        }
        String str = this.TAG;
        Locale locale = Locale.ENGLISH;
        Log.d(str, B2.e(i10, degree, "provideRotateItem newDegree: ", " mWatermarkDegree: "), new Object[0]);
        We();
    }

    public final e sf() {
        e[] eVarArr = this.b;
        if (eVarArr == null) {
            return null;
        }
        if (eVarArr[5] == null) {
            eVarArr[5] = new k(this.f15080a, this.f13497k);
        }
        this.f15081c = 5;
        return this.b[5];
    }
}
