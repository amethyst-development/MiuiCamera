package Yb;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.android.camera.log.Log;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;
import com.xiaomi.camera.features.ocr.ui.fragments.FragmentOCRContent;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes5.dex */
public final class f extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f10302a;
    public final boolean b;

    public f(a aVar, boolean z4) {
        this.f10302a = aVar;
        this.b = z4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        l.f(animation, "animation");
        b bVar = this.f10302a.f10299c;
        if (bVar != null) {
            Log.d(((BaseFragmentV2) FragmentOCRContent.this).TAG, "hideOCRContentWithAnim: cancel anim", new Object[0]);
        }
        onAnimationEnd(animation);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        l.f(animation, "animation");
        a aVar = this.f10302a;
        b bVar = aVar.f10299c;
        if (bVar != null) {
            FragmentOCRContent.this.Zb();
            return;
        }
        View[] viewArr = aVar.d;
        l.f(viewArr, "<this>");
        for (View view : viewArr) {
            if (view != null) {
                if (!this.b) {
                    view.setVisibility(8);
                }
                view.setAlpha(1.0f);
            }
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        l.f(animation, "animation");
        a aVar = this.f10302a;
        b bVar = aVar.f10299c;
        if (this.b) {
            View[] viewArr = aVar.d;
            l.f(viewArr, "<this>");
            for (View view : viewArr) {
                if (view != null) {
                    view.setAlpha(0.0f);
                    view.setVisibility(0);
                }
            }
        }
    }
}
