package Eh;

import Dh.b;
import Ih.j;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.util.Log;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import java.lang.ref.WeakReference;
import miuix.animation.Folme;
import miuix.animation.base.AnimConfig;
import miuix.animation.controller.AnimState;
import miuix.animation.listener.TransitionListener;
import miuix.animation.property.ViewProperty;
import miuix.animation.utils.EaseManager;
import miuix.appcompat.app.AlertDialog;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements Eh.b {

    public class a implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference<b.a> f2494a;
        public WeakReference<View> b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2495c;

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            View view = this.b.get();
            if (view != null) {
                view.setTag(null);
            }
            b.a aVar = this.f2494a.get();
            if (aVar != null) {
                aVar.end();
            } else {
                Log.d("PhoneDialogAnim", "weak dismiss onCancel mOnDismiss get null");
            }
            j.b(this.f2495c);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            View view = this.b.get();
            if (view != null) {
                view.setTag(null);
            }
            b.a aVar = this.f2494a.get();
            if (aVar != null) {
                aVar.end();
            } else {
                Log.d("PhoneDialogAnim", "weak dismiss onComplete mOnDismiss get null");
            }
            j.b(this.f2495c);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            j.a(this.f2495c);
            View view = this.b.get();
            if (view != null) {
                view.setTag("hide");
            }
        }
    }

    public class b extends TransitionListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference<AlertDialog.d> f2496a;
        public WeakReference<View> b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2497c;

        @Override // miuix.animation.listener.TransitionListener
        public final void onBegin(Object obj) {
            super.onBegin(obj);
            j.a(this.f2497c);
            View view = this.b.get();
            if (view != null) {
                view.setTag("show");
            }
            AlertDialog.d dVar = this.f2496a.get();
            if (dVar != null) {
                dVar.onShowAnimStart();
            } else {
                Log.d("PhoneDialogAnim", "weak show onCancel mOnDismiss get null");
            }
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onCancel(Object obj) {
            super.onCancel(obj);
            j.b(this.f2497c);
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onComplete(Object obj) {
            super.onComplete(obj);
            AlertDialog.d dVar = this.f2496a.get();
            if (dVar != null) {
                dVar.onShowAnimComplete();
            } else {
                Log.d("PhoneDialogAnim", "weak show onComplete mOnDismiss get null");
            }
            j.b(this.f2497c);
        }
    }

    public static float d(View view) {
        return Math.max(0.8f, 1.0f - (60.0f / Math.max(view.getWidth(), view.getHeight())));
    }

    public static AnimState e(View view, boolean z4) {
        AnimState animState = new AnimState();
        float fD = z4 ? d(view) : 1.0f;
        int i10 = !z4 ? 1 : 0;
        double d = fD;
        animState.add(ViewProperty.SCALE_X, d);
        animState.add(ViewProperty.SCALE_Y, d);
        animState.add(ViewProperty.ALPHA, i10);
        return animState;
    }

    @Override // Eh.b
    public final void a(View view, View view2, miuix.appcompat.app.h hVar) {
        if ("hide".equals(view.getTag())) {
            return;
        }
        a aVar = new a();
        aVar.f2494a = new WeakReference<>(hVar);
        aVar.b = new WeakReference<>(view);
        aVar.f2495c = j.b.getAndIncrement();
        PropertyValuesHolder propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(ViewProperty.ALPHA, 1.0f, 0.0f);
        float fD = d(view);
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, propertyValuesHolderOfFloat, PropertyValuesHolder.ofFloat(ViewProperty.SCALE_X, 1.0f, fD), PropertyValuesHolder.ofFloat(ViewProperty.SCALE_Y, 1.0f, fD));
        objectAnimatorOfPropertyValuesHolder.setInterpolator(new DecelerateInterpolator(1.5f));
        objectAnimatorOfPropertyValuesHolder.addListener(aVar);
        objectAnimatorOfPropertyValuesHolder.setDuration(200L);
        objectAnimatorOfPropertyValuesHolder.start();
        Eh.a.c(view2);
    }

    @Override // Eh.b
    public final void b() {
    }

    @Override // Eh.b
    public final void c(View view, View view2, boolean z4, AlertDialog.d dVar) {
        if ("show".equals(view.getTag())) {
            return;
        }
        if (view.getScaleX() != 1.0f) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
        AnimConfig animConfig = new AnimConfig();
        animConfig.setEase(EaseManager.getStyle(-2, 0.8f, 0.3f));
        b bVar = new b();
        bVar.f2496a = new WeakReference<>(dVar);
        bVar.b = new WeakReference<>(view);
        bVar.f2497c = j.b.getAndIncrement();
        animConfig.addListeners(bVar);
        Folme.useAt(view).state().setFlags(1L).fromTo(e(view, true), e(view, false), animConfig);
        Eh.a.i(view2);
    }
}
