package com.android.camera.fragment.halo;

import A.B2;
import A.C0542c0;
import O1.m;
import Ui.u;
import V1.x;
import V3.InterfaceC1087o0;
import Y.a;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.android.camera.R;
import com.android.camera.fragment.top.C1527n;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.ui.C1591w;
import com.android.camera.ui.FlashHaloView;
import f0.u0;
import io.reactivex.Completable;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import k3.g;
import k3.o;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentHaloOld extends FragmentHaloBase {
    @Override // V3.X
    public final void P8() {
        FlashHaloView flashHaloView = this.f14278a;
        if (flashHaloView == null) {
            return;
        }
        if (!a.f10219f.f10223a) {
            Log.d("FlashHaloView", "hide: false visibility:" + flashHaloView.getVisibility() + " Alpha:" + flashHaloView.getAlpha() + " scaleX:" + flashHaloView.getScaleX() + " scaleY:" + flashHaloView.getScaleY(), new Object[0]);
            Arrays.asList(flashHaloView.f16216n0, flashHaloView.f16215m0, flashHaloView.f16218p0, flashHaloView.f16217o0).forEach(new x(25));
            if (flashHaloView.getVisibility() == 0 || Float.compare(flashHaloView.getAlpha(), 0.0f) != 0) {
                Log.e("FlashHaloView", "Action hide", new Object[0]);
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(flashHaloView, "alpha", 1.0f, 0.0f);
                flashHaloView.f16216n0 = objectAnimatorOfFloat;
                objectAnimatorOfFloat.setDuration(300L);
                flashHaloView.f16216n0.setInterpolator(new u());
                flashHaloView.f16216n0.addListener(new m(flashHaloView, 1));
                flashHaloView.f16216n0.start();
                return;
            }
            return;
        }
        Log.d("FlashHaloView", "show: false visibility:" + flashHaloView.getVisibility() + " Alpha:" + flashHaloView.getAlpha() + " scaleX:" + flashHaloView.getScaleX() + " scaleY:" + flashHaloView.getScaleY(), new Object[0]);
        Arrays.asList(flashHaloView.f16216n0, flashHaloView.f16215m0, flashHaloView.f16218p0, flashHaloView.f16217o0).forEach(new x(25));
        if (flashHaloView.getVisibility() == 0 && Float.compare(flashHaloView.getAlpha(), 1.0f) == 0 && Float.compare(flashHaloView.getScaleX(), 1.0f) == 0) {
            return;
        }
        Log.d("FlashHaloView", "Action show", new Object[0]);
        flashHaloView.setAlpha(0.0f);
        flashHaloView.setVisibility(0);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(flashHaloView, "alpha", 0.0f, 1.0f);
        flashHaloView.f16215m0 = objectAnimatorOfFloat2;
        objectAnimatorOfFloat2.setDuration(500L);
        flashHaloView.f16215m0.setInterpolator(new u());
        flashHaloView.f16215m0.addListener(new C1591w(flashHaloView));
        flashHaloView.f16215m0.start();
        flashHaloView.setScaleX(1.0f);
        flashHaloView.setScaleY(1.0f);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // V3.X
    public final void U2() {
        boolean zO8;
        if (this.f14278a == null) {
            return;
        }
        if (!Z.a.f().O() && C3290b.U()) {
            FlashHaloView flashHaloView = this.f14278a;
            if (flashHaloView == null) {
                return;
            }
            int i10 = C3294f.f28101g;
            int i11 = C3294f.f28100f;
            boolean z4 = C3294f.f28108n;
            Log.d("FlashHaloView", B2.e(i10, i11, "updateHaloView4Abnormal: width = ", " height = "), new Object[0]);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) flashHaloView.getLayoutParams();
            layoutParams.width = i10;
            layoutParams.height = i11;
            layoutParams.setMargins(0, 0, 0, 0);
            flashHaloView.setLayoutParams(layoutParams);
            flashHaloView.f16213k0.reset();
            Path.Direction direction = Path.Direction.CW;
            flashHaloView.f16213k0.addRect(0.0f, 0.0f, i10, i11, direction);
            flashHaloView.f16213k0.close();
            int dimensionPixelSize = flashHaloView.getResources().getDimensionPixelSize(R.dimen.d50);
            int dimensionPixelSize2 = flashHaloView.getResources().getDimensionPixelSize(R.dimen.d51);
            if (z4) {
                dimensionPixelSize = flashHaloView.getResources().getDimensionPixelSize(R.dimen.d51);
                dimensionPixelSize2 = flashHaloView.getResources().getDimensionPixelSize(R.dimen.d50);
            }
            float dimensionPixelSize3 = flashHaloView.getResources().getDimensionPixelSize(R.dimen.bvi);
            flashHaloView.f16213k0.addRoundRect(dimensionPixelSize, dimensionPixelSize2, i10 - dimensionPixelSize, i11 - dimensionPixelSize2, dimensionPixelSize3, dimensionPixelSize3, direction);
            flashHaloView.f16213k0.close();
            flashHaloView.invalidate();
            return;
        }
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        int iB = ((u0) Z.a.i().v(u0.class)).b();
        a.f10219f.getClass();
        if (a.g()) {
            Optional<InterfaceC1087o0> optionalImpl = InterfaceC1087o0.impl();
            if (!optionalImpl.isPresent()) {
                return;
            }
            InterfaceC1087o0 interfaceC1087o0 = optionalImpl.get();
            int i12 = C3294f.f28101g;
            int i13 = C3294f.f28100f;
            Point point = new Point();
            Point point2 = new Point();
            interfaceC1087o0.O8(false, point);
            zO8 = interfaceC1087o0.O8(true, point2);
            rect.top = point.x;
            rect.right = i12;
            rect.bottom = i13 - point.y;
            rect2.top = point2.x;
            rect2.right = i12;
            rect2.bottom = i13 - point2.y;
        } else {
            rect = this.d;
            rect2 = C3290b.p(iB);
            Rect rect3 = new Rect();
            this.d = rect3;
            zO8 = !rect.equals(rect3);
        }
        final Rect rect4 = rect;
        final Rect rect5 = rect2;
        final float[] fArrV = C3290b.n().b.v(getContext(), iB);
        final FlashHaloView flashHaloView2 = this.f14278a;
        int dimensionPixelSize4 = getResources().getDimensionPixelSize(R.dimen.bvi);
        if (C3290b.P() && Z.a.g().f20611n) {
            dimensionPixelSize4 = getResources().getDimensionPixelSize(R.dimen.c2b);
        }
        if (C3294f.t()) {
            dimensionPixelSize4 = getResources().getDimensionPixelSize(R.dimen.bwk);
        }
        int dimensionPixelSize5 = C3294f.w() ? getResources().getDimensionPixelSize(R.dimen.df0) : dimensionPixelSize4;
        flashHaloView2.getClass();
        Log.d("FlashHaloView", "updateHaloView srcRect = " + rect4 + " dstRect = " + rect5 + " anim = " + zO8 + " dstMargins = " + Arrays.toString(fArrV), new Object[0]);
        flashHaloView2.a();
        final FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) flashHaloView2.getLayoutParams();
        if (!zO8 || rect4.equals(rect5)) {
            layoutParams2.width = rect5.width();
            layoutParams2.height = rect5.height();
            layoutParams2.setMargins(rect5.left, rect5.top, 0, 0);
            flashHaloView2.setLayoutParams(layoutParams2);
            flashHaloView2.j(rect5.width(), rect5.height(), 1.0f, fArrV, dimensionPixelSize5);
            flashHaloView2.invalidate();
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        flashHaloView2.f16580p = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(300L);
        C0542c0.p(flashHaloView2.f16580p);
        final int i14 = dimensionPixelSize5;
        flashHaloView2.f16580p.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.camera.ui.v
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i15 = FlashHaloView.f16208q0;
                FlashHaloView flashHaloView3 = flashHaloView2;
                flashHaloView3.getClass();
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Rect rect6 = rect4;
                int i16 = rect6.left;
                Rect rect7 = rect5;
                int i17 = (int) (rect6.top - ((r2 - rect7.top) * fFloatValue));
                int iCeil = (int) Math.ceil(rect6.width() - ((rect6.width() - rect7.width()) * fFloatValue));
                FrameLayout.LayoutParams layoutParams3 = layoutParams2;
                layoutParams3.width = iCeil;
                layoutParams3.height = (int) Math.ceil(rect6.height() - ((rect6.height() - rect7.height()) * fFloatValue));
                layoutParams3.setMargins((int) (i16 - ((i16 - rect7.left) * fFloatValue)), i17, 0, 0);
                flashHaloView3.j(layoutParams3.width, layoutParams3.height, fFloatValue, fArrV, i14);
                flashHaloView3.setLayoutParams(layoutParams3);
            }
        });
        flashHaloView2.f16580p.start();
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentHaloOld";
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    @JacocoIgnore(ignore = false, key = "!isSupportDynamicSurfaceView", type = 0)
    public final void notifyAfterFrameAvailable(int i10) {
        super.notifyAfterFrameAvailable(i10);
        if (this.mCurrentMode != 204) {
            a.f10219f.getClass();
            if (a.g()) {
                ValueAnimator valueAnimator = this.f14278a.f16580p;
                if (!(valueAnimator == null ? false : valueAnimator.isRunning())) {
                    U2();
                }
                InterfaceC1087o0.impl().ifPresent(new C1527n(21));
            }
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "isFlipPhone", type = 0)
    public final void notifyLayoutChange() {
        super.notifyLayoutChange();
        if (C3294f.t()) {
            U2();
        }
    }

    @Override // com.android.camera.fragment.halo.FragmentHaloBase, com.android.camera.fragment.AbstractFragment, k3.j
    @JacocoIgnore(ignore = false, key = "isSupportSplitInner", type = 0)
    public final void notifyPreviewRectChange(g gVar, Rect rect, float f10, o oVar) {
        super.notifyPreviewRectChange(gVar, rect, f10, oVar);
        if (oVar == o.f23227a) {
            this.d = rect;
            U2();
        }
    }

    @Override // com.android.camera.fragment.halo.FragmentHaloBase, com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        boolean z4 = (i11 & 256) == 256;
        if (C3290b.S() || !z4) {
            return;
        }
        U2();
    }
}
