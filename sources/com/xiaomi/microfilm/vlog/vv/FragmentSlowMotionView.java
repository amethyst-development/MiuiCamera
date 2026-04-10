package com.xiaomi.microfilm.vlog.vv;

import A.Z;
import I2.G;
import S3.g;
import V3.S0;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.ScaleAnimation;
import androidx.annotation.NonNull;
import com.android.camera.R;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.ui.MotionDetectionView;
import com.android.camera.ui.T;
import com.android.camera.ui.U;
import io.reactivex.Completable;
import java.util.LinkedHashMap;
import java.util.List;
import s0.C3290b;

/* JADX INFO: loaded from: classes6.dex */
public class FragmentSlowMotionView extends BaseFragment implements MotionDetectionView.a, S0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Rect f18858c = C3290b.p(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MotionDetectionView f18859a;
    public Rect b;

    @Override // V3.S0
    @JacocoIgnore(ignore = false, key = "isSupportMotionDetectionEnable", type = 2)
    public final void Nf(int i10) {
        if (this.f18859a == null || !com.android.camera.data.data.j.C(i10)) {
            return;
        }
        MotionDetectionView motionDetectionView = this.f18859a;
        motionDetectionView.getClass();
        motionDetectionView.post(new Z(motionDetectionView, 18));
        motionDetectionView.f16450h0 = false;
        motionDetectionView.f16451i.setAlpha(255);
        motionDetectionView.f16449h.setAlpha(127);
        motionDetectionView.h();
    }

    @Override // V3.S0
    @JacocoIgnore(ignore = false, key = "isSupportMotionDetectionEnable", type = 2)
    public final Rect Q4() {
        Rect rect = f18858c;
        float f10 = rect.right / 720.0f;
        Rect rect2 = this.b;
        if (rect2 != null) {
            return rect2;
        }
        int i10 = rect.right;
        float f11 = f10 * 8.0f;
        int i11 = rect.bottom;
        int i12 = rect.top;
        Rect rect3 = new Rect((int) ((i10 / 3.0f) - f11), (int) (((i11 / 3.0f) - (i12 / 3.0f)) - f11), (int) (((i10 / 3) * 2) + f11), (int) ((((i10 / 3.0f) + (i11 / 3.0f)) - (i12 / 3.0f)) + f11));
        this.b = rect3;
        return rect3;
    }

    @Override // com.android.camera.ui.MotionDetectionView.a
    @JacocoIgnore(ignore = false, key = "isSupportMotionDetectionEnable", type = 2)
    public final void W3(float f10, float f11, float f12, float f13) {
        String str = this.TAG;
        StringBuilder sbJ = K2.j.j("setMotionDetection RectPoint   left:   ", f10, "  , top:  ", f11, "  , right: ");
        sbJ.append(f12);
        sbJ.append(" ,  bottom: ");
        sbJ.append(f13);
        Log.d(str, sbJ.toString(), new Object[0]);
        float f14 = f18858c.top;
        this.b = new Rect((int) f10, (int) (f11 - f14), (int) f12, (int) (f13 - f14));
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_common";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.c("on", "attr_motion_detection_rect");
        iVar.b(new A4.a(1));
        iVar.d();
    }

    @Override // V3.S0
    @JacocoIgnore(ignore = false, key = "isSupportMotionDetectionEnable", type = 2)
    public final void a8(boolean z4) {
        MotionDetectionView motionDetectionView = this.f18859a;
        if (motionDetectionView != null) {
            motionDetectionView.post(new Z(motionDetectionView, 18));
            motionDetectionView.f16450h0 = false;
            motionDetectionView.f16451i.setAlpha(255);
            motionDetectionView.f16449h.setAlpha(127);
            motionDetectionView.h();
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.99f);
            alphaAnimation.setInterpolator(new Ui.j());
            alphaAnimation.setDuration(200L);
            ScaleAnimation scaleAnimation = new ScaleAnimation(1.1f, 1.0f, 1.1f, 1.0f, 1, 0.5f, 1, 0.5f);
            scaleAnimation.setDuration(500L);
            scaleAnimation.setInterpolator(new Ui.j());
            this.f18859a.startAnimation(alphaAnimation);
            this.f18859a.startAnimation(scaleAnimation);
            this.f18859a.setVisibility(z4 ? 0 : 8);
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 268435443;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.ed8;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentSlowMotionView";
    }

    @Override // V3.S0
    @JacocoIgnore(ignore = false, key = "isSupportMotionDetectionEnable", type = 2)
    public final void i2(int i10) {
        if (this.f18859a == null || !com.android.camera.data.data.j.C(i10)) {
            return;
        }
        MotionDetectionView motionDetectionView = this.f18859a;
        motionDetectionView.f16451i.setAlpha(0);
        motionDetectionView.f16450h0 = true;
        MotionDetectionView.a(motionDetectionView.f16444e0);
        if (motionDetectionView.f16444e0 == null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f, 0.0f);
            motionDetectionView.f16444e0 = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(1000L);
            motionDetectionView.f16444e0.setRepeatCount(-1);
            motionDetectionView.f16444e0.setInterpolator(new Ui.f());
            motionDetectionView.f16444e0.addUpdateListener(new T(motionDetectionView));
        }
        motionDetectionView.f16444e0.start();
        motionDetectionView.h();
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        MotionDetectionView motionDetectionView = (MotionDetectionView) view.findViewById(R.id.motion_detection_view);
        this.f18859a = motionDetectionView;
        motionDetectionView.setMotionDetectionRectListener(this);
        if (com.android.camera.data.data.j.C(this.mCurrentMode)) {
            this.f18859a.setVisibility(0);
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        MotionDetectionView motionDetectionView = this.f18859a;
        if (motionDetectionView != null) {
            motionDetectionView.setVisibility(com.android.camera.data.data.j.C(this.mCurrentMode) ? 0 : 8);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        g.a.f8386a.a(S0.class, this);
    }

    @Override // V3.S0
    @JacocoIgnore(ignore = false, key = "isSupportMotionDetectionEnable", type = 2)
    public final void s8() {
        if (this.f18859a == null || !com.android.camera.data.data.j.C(172)) {
            return;
        }
        MotionDetectionView motionDetectionView = this.f18859a;
        motionDetectionView.getClass();
        motionDetectionView.post(new G(motionDetectionView, 1));
        motionDetectionView.h();
    }

    @Override // V3.S0
    @JacocoIgnore(ignore = false, key = "isSupportMotionDetectionEnable", type = 2)
    public final void t3(int i10, int i11, boolean z4) {
        if (this.f18859a == null || !com.android.camera.data.data.j.C(i10)) {
            return;
        }
        MotionDetectionView motionDetectionView = this.f18859a;
        motionDetectionView.getClass();
        motionDetectionView.post(new U(motionDetectionView, 0));
        motionDetectionView.f16449h.setAlpha(i11);
        motionDetectionView.f16450h0 = z4;
        motionDetectionView.h();
    }

    @Override // V3.S0
    public final void ug(int i10) {
        MotionDetectionView motionDetectionView = this.f18859a;
        if (motionDetectionView != null) {
            motionDetectionView.setVisibility(i10);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        g.a.f8386a.b(S0.class, this);
    }
}
