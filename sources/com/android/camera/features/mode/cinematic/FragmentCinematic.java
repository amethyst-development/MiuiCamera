package com.android.camera.features.mode.cinematic;

import A.C0593m1;
import A.C0644w3;
import A.M2;
import A.r;
import A3.U;
import K2.j;
import S3.g;
import V1.x;
import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.InterfaceC1088p;
import V3.InterfaceC1098u0;
import V3.InterfaceC1099v;
import V3.InterfaceC1101w;
import V3.Y;
import V3.c1;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.util.Range;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;
import androidx.core.math.MathUtils;
import com.android.camera.R;
import com.android.camera.features.mode.capture.p;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentCinematic extends BaseFragment implements Y, InterfaceC1101w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ValueAnimator f13071a;

    public class a implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f13072a;

        public a(boolean z4) {
            this.f13072a = z4;
        }

        @Override // android.animation.Animator.AnimatorListener
        @JacocoForceIgnore
        public final void onAnimationCancel(@NonNull Animator animator) {
            g.a.f8386a.d(InterfaceC1099v.class).ifPresent(new com.android.camera.features.mode.capture.f(2));
            c1.impl().ifPresent(new a2.d(4));
            Z.a.i().m("pref_cinematic_dolly_zoom_is_recording", false);
            InterfaceC1064d.impl().ifPresent(new r(29));
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(@NonNull Animator animator) {
            g.a.f8386a.d(InterfaceC1099v.class).ifPresent(new P.a(10));
            Z.a.i().m("pref_cinematic_dolly_zoom_is_recording", false);
            if (!this.f13072a) {
                InterfaceC1064d.impl().ifPresent(new Vc.a(8));
            } else if (((Boolean) InterfaceC1088p.impl().map(new C0593m1(12)).orElse(Boolean.FALSE)).booleanValue()) {
                InterfaceC1064d.impl().ifPresent(new p(1));
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        @JacocoForceIgnore
        public final void onAnimationRepeat(@NonNull Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(@NonNull Animator animator) {
            Z.a.i().m("pref_cinematic_dolly_zoom_is_recording", true);
        }
    }

    @Override // V3.InterfaceC1101w
    public final void Ed(float f10, float f11, float f12, final boolean z4) {
        ValueAnimator valueAnimator = this.f13071a;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            final Range range = (Range) a4.c.impl().map(new U(8)).orElse(L5.b.d);
            this.f13071a = ValueAnimator.ofFloat(f10, f11);
            String str = this.TAG;
            StringBuilder sbJ = j.j("startAutoZoom(): zoomSpeed = ", f12, " dollyZoomRange = ", f10, ":");
            sbJ.append(f11);
            Log.d(str, sbJ.toString(), new Object[0]);
            this.f13071a.setDuration((long) (f12 * 1000.0f));
            this.f13071a.setInterpolator(new LinearInterpolator());
            this.f13071a.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.camera.features.mode.cinematic.e
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    float fFloatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    Range range2 = range;
                    float fClamp = MathUtils.clamp(fFloatValue, ((Float) range2.getLower()).floatValue(), ((Float) range2.getUpper()).floatValue());
                    InterfaceC1098u0 interfaceC1098u0A = InterfaceC1098u0.a();
                    if (interfaceC1098u0A != null) {
                        interfaceC1098u0A.I1(fClamp, z4 ? 13 : 12);
                    }
                }
            });
            this.f13071a.addListener(new a(z4));
            M2.i(this.f13071a);
            this.f13071a.start();
        }
    }

    @Override // V3.InterfaceC1101w
    @JacocoForceIgnore
    public final void Ka() {
        Log.d(this.TAG, "hideCinematicDollyPanel", new Object[0]);
        InterfaceC1065d0.impl().ifPresent(new x(7));
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 204;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.e_h;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentCinematic";
    }

    @Override // V3.Y
    @JacocoForceIgnore
    public final boolean onBackEvent(int i10) {
        return false;
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        Log.d(this.TAG, C0644w3.i("provideRotateItem", i10), new Object[0]);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        ((S3.g) fVar).a(InterfaceC1101w.class, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        ((S3.g) fVar).b(InterfaceC1101w.class, this);
    }
}
