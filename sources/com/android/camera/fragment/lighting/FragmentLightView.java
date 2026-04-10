package com.android.camera.fragment.lighting;

import A.C0535a3;
import A.C0576j;
import A.J2;
import Ag.c;
import P5.J;
import S3.f;
import S3.g;
import T.b;
import Tc.t;
import V3.InterfaceC1065d0;
import V3.InterfaceC1075i0;
import Xb.H;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.ActivityBase;
import com.android.camera.R;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.android.camera.ui.LightingView;
import com.android.camera2.compat.theme.custom.mm.top.M;
import com.xiaomi.microfilm.dualcam.mode.h;
import d3.i;
import f0.u0;
import io.reactivex.Completable;
import java.util.List;
import s0.C3290b;
import s0.C3294f;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentLightView extends BaseFragment implements InterfaceC1075i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f14286a;
    public LightingView b;
    public long d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f14288f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f14289g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f14290h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f14291i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f14294l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Rect f14297o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f14298p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public J2 f14299q;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f14287c = new RectF();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f14292j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f14293k = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Matrix f14295m = new Matrix();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Matrix f14296n = new Matrix();

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f14300a;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public a(int i10) {
            this.f14300a = i10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            FragmentLightView fragmentLightView = FragmentLightView.this;
            int i10 = this.f14300a;
            fragmentLightView.f14291i = i10;
            fragmentLightView.Ac(160, i10);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportMimoji", type = 0)
    public final synchronized void Ac(int i10, int i11) {
        int i12;
        if (160 == i10) {
            int i13 = this.f14291i;
            String str = t.f8588a;
            switch (i13) {
                case 1:
                    i12 = R.string.fuw;
                    break;
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                    i12 = R.string.fu5;
                    break;
                case 7:
                case 8:
                default:
                    i12 = -1;
                    break;
                case 9:
                    i12 = R.string.fu4;
                    break;
                case 10:
                    i12 = R.string.fu9;
                    break;
            }
            this.f14292j = i12;
            if (i12 == -1 && i13 != 0) {
                LogC.v(this.TAG, "mimojiFaceDetectSync 0, mCurrentMimojiFaceResult = " + this.f14291i + ", mimoji tips resId = " + this.f14292j, new Object[0]);
                return;
            }
        }
        if (161 == i10) {
            int iD = t.d(i11);
            this.f14293k = iD;
            if (iD == -1 && i11 != 6) {
                LogC.v(this.TAG, "mimojiFaceDetectSync 1, faceResult = " + i11 + ", miface tips resId = " + this.f14293k, new Object[0]);
                return;
            }
        }
        if (i11 == this.f14288f && i10 == this.f14289g) {
            this.f14290h = true;
            LogC.v(this.TAG, "mimojiFaceDetectSync 2, faceResult = " + i11 + "type:" + i10, new Object[0]);
            return;
        }
        this.f14289g = i10;
        this.f14288f = i11;
        this.f14290h = true;
        if (this.f14293k == 0 && this.f14292j == -1) {
            this.e = true;
        } else {
            this.e = false;
        }
        Log.d("mimojiFaceDetectSync", "face_detect_type:" + i10 + ",result:" + i11 + ",is_face_location_ok:" + this.e, new Object[0]);
    }

    @Override // V3.InterfaceC1075i0
    public final void Id(J[] jArr, Rect rect, Rect rect2) {
        if (this.b == null) {
            return;
        }
        this.f14297o = rect;
        this.f14298p = H.e(rect, rect2);
        LightingView lightingView = this.b;
        Matrix matrix = this.f14296n;
        matrix.reset();
        Matrix matrix2 = this.f14295m;
        matrix2.reset();
        H.c(matrix, this.f14297o, this.f14298p);
        int iS = c.s(C3294f.f(getActivity()), Z.a.f().z());
        boolean zK = Z.a.f().K();
        J2 j22 = this.f14299q;
        C0535a3.z(matrix2, zK, iS, j22.f77s, j22.f78t, lightingView.getWidth() / 2, lightingView.getHeight() / 2, this.f14297o.width(), this.f14297o.height());
        int i10 = 5;
        if (jArr == null || jArr.length == 0) {
            wc(5);
            return;
        }
        boolean z4 = true;
        if (jArr.length > 1) {
            wc(8);
            return;
        }
        if (this.d == -1) {
            return;
        }
        Rect rect3 = jArr[0].f6777a;
        RectF faceViewRectF = this.b.getFaceViewRectF();
        faceViewRectF.set(rect3);
        matrix.mapRect(faceViewRectF);
        matrix2.mapRect(faceViewRectF);
        RectF faceViewRectF2 = this.b.getFaceViewRectF();
        RectF focusRectF = this.b.getFocusRectF();
        float f10 = focusRectF.right;
        float f11 = faceViewRectF2.left;
        if (f10 >= f11) {
            float f12 = focusRectF.left;
            if (f12 <= faceViewRectF2.right && focusRectF.bottom >= faceViewRectF2.top && focusRectF.top <= faceViewRectF2.bottom) {
                float fMax = Math.max(f11, f12);
                float fMin = Math.min(faceViewRectF2.right, focusRectF.right);
                float fMax2 = Math.max(faceViewRectF2.top, focusRectF.top);
                float fMin2 = Math.min(faceViewRectF2.bottom, focusRectF.bottom);
                RectF rectF = this.f14287c;
                rectF.set(fMax, fMax2, fMin, fMin2);
                float fHeight = faceViewRectF2.height() * faceViewRectF2.width();
                float fHeight2 = rectF.height() * rectF.width();
                float fHeight3 = focusRectF.height() * focusRectF.width();
                int i11 = this.mCurrentMode;
                if (i11 != 184 && i11 != 203) {
                    z4 = false;
                }
                float f13 = z4 ? 0.5f : 1.0f;
                float f14 = z4 ? 1.5f : 1.0f;
                float f15 = 0.2f * fHeight3 * f13;
                float f16 = fHeight3 * 0.5f * f14;
                if (fHeight2 >= 0.5f * fHeight) {
                    i10 = fHeight2 < f15 ? 4 : (fHeight2 >= f16 || fHeight >= f16) ? 3 : 6;
                }
            }
        }
        wc(i10);
    }

    @Override // V3.InterfaceC1075i0
    @JacocoIgnore(ignore = false, key = "isSupportMimoji", type = 0)
    public final void N9(int i10) {
        this.b.post(new a(i10));
    }

    @Override // V3.InterfaceC1075i0
    @JacocoIgnore(ignore = false, key = "isSupportMimoji", type = 0)
    public final void Rb() {
        if (162 != this.f14289g) {
            this.f14289g = 162;
        }
    }

    @Override // V3.InterfaceC1075i0
    @JacocoIgnore(ignore = false, key = "isSupportMimoji", type = 0)
    public final void V3(boolean z4) {
        this.b.post(new h(this, z4, 1));
    }

    public final void Zc() {
        if (this.f14286a != null) {
            Rect rectP = C3290b.p(((u0) Z.a.i().v(u0.class)).b());
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14286a.getLayoutParams();
            if (layoutParams.height != rectP.height()) {
                layoutParams.topMargin = rectP.top;
                int i10 = rectP.left;
                layoutParams.leftMargin = i10;
                layoutParams.rightMargin = i10;
                layoutParams.height = rectP.height();
                this.f14286a.setLayoutParams(layoutParams);
            }
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    public final void configFragmentData(b bVar) {
        super.configFragmentData(bVar);
        bVar.a(6, new int[0]);
        bVar.a(7, new int[0]);
        bVar.a(1, IjkMediaMeta.FF_PROFILE_H264_HIGH_444_PREDICTIVE);
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 4088;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.eb6;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentLightView";
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f14286a = view;
        LightingView lightingView = (LightingView) view.findViewById(R.id.mimoji_lighting_view);
        this.b = lightingView;
        lightingView.setCircleRatio(1.18f);
        this.b.setCircleHeightRatio(1.12f);
        this.f14299q = ((ActivityBase) getContext()).B();
        this.f14294l = !this.f14294l;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyAfterFrameAvailable(int i10) {
        super.notifyAfterFrameAvailable(i10);
        this.d = System.currentTimeMillis();
        this.b.a();
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyDataChanged(int i10, int i11) {
        super.notifyDataChanged(i10, i11);
        if (i10 == 3) {
            Zc();
        }
    }

    @Override // V3.InterfaceC1075i0
    @JacocoIgnore(ignore = false, key = "isSupportPortraitLighting", type = 2)
    public final boolean o4() {
        return this.f14294l;
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public final void onAttach(@NonNull Context context) {
        super.onAttach(context);
        InterfaceC1065d0.impl().ifPresent(new i(3));
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
        InterfaceC1065d0.impl().ifPresent(new a2.i(29));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        this.e = false;
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        boolean z4;
        super.provideAnimateElement(i10, list, i11);
        if (i11 != 2 && (z4 = this.f14294l)) {
            this.f14294l = !z4;
        }
        LightingView lightingView = this.b;
        if (lightingView != null) {
            k5.h hVar = lightingView.f16413c;
            hVar.f23273p = -1;
            hVar.f23262c = false;
            hVar.a();
            hVar.invalidateSelf();
        }
        Ac(161, 5);
        if (i11 == 4) {
            InterfaceC1065d0.impl().ifPresent(new M(8));
        }
    }

    @Override // V3.InterfaceC1075i0
    @JacocoIgnore(ignore = false, key = "isSupportMimoji", type = 0)
    public final boolean r7() {
        return this.e;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(f fVar) {
        super.register(fVar);
        g.a.f8386a.a(InterfaceC1075i0.class, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(f fVar) {
        super.unRegister(fVar);
        g.a.f8386a.b(InterfaceC1075i0.class, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
        Zc();
        if (((Boolean) getBaseModule().map(new C0576j(21)).orElse(Boolean.FALSE)).booleanValue()) {
            this.d = System.currentTimeMillis();
            this.b.a();
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportMimoji", type = 0)
    public final void wc(int i10) {
        if (System.currentTimeMillis() - this.d < 700) {
            return;
        }
        this.d = System.currentTimeMillis();
        Log.d("faceResult:", androidx.concurrent.futures.a.e(i10, ""), new Object[0]);
        Ac(161, i10);
    }

    @Override // V3.InterfaceC1075i0
    @JacocoIgnore(ignore = false, key = "isLightingVersion1", type = 2)
    public final void y2() {
        this.e = false;
        this.d = System.currentTimeMillis();
    }
}
