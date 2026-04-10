package Eh;

import android.graphics.Insets;
import android.view.View;
import android.view.WindowInsetsAnimationControlListener;
import android.view.WindowInsetsAnimationController;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collection;
import miuix.animation.Folme;
import miuix.animation.IFolme;
import miuix.animation.base.AnimConfig;
import miuix.animation.listener.TransitionListener;
import miuix.animation.listener.UpdateInfo;
import miuix.animation.property.ViewProperty;

/* JADX INFO: loaded from: classes6.dex */
public final class h implements WindowInsetsAnimationControlListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f2514a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AnimConfig f2515c;
    public final /* synthetic */ e d;

    public class a extends TransitionListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ float f2516a;
        public final /* synthetic */ Insets b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Insets f2517c;

        public a(float f10, Insets insets, Insets insets2) {
            this.f2516a = f10;
            this.b = insets;
            this.f2517c = insets2;
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onCancel(Object obj) {
            h.this.f2515c.removeListeners(this);
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onComplete(Object obj) {
            h.this.f2515c.removeListeners(this);
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onUpdate(Object obj, Collection<UpdateInfo> collection) {
            UpdateInfo updateInfoFindBy;
            h hVar = h.this;
            if (hVar.d.f2501f == null || (updateInfoFindBy = UpdateInfo.findBy(collection, ViewProperty.TRANSLATION_Y)) == null) {
                return;
            }
            float floatValue = updateInfoFindBy.getFloatValue();
            float f10 = floatValue - this.f2516a;
            Insets insets = this.b;
            int i10 = insets.bottom;
            float f11 = i10;
            if (f10 > f11 || i10 == 0 || floatValue >= 0.0f) {
                if (hVar.d.f2501f.isFinished()) {
                    return;
                }
                hVar.d.f2501f.finish(false);
            } else {
                float fMax = Math.max(1.0f - (f10 / f11), 0.0f);
                int i11 = insets.left;
                Insets insets2 = this.f2517c;
                hVar.d.f2501f.setInsetsAndAlpha(Insets.of((int) (((i11 - insets2.left) * fMax) + 0.5f), (int) (((insets.top - insets2.top) * fMax) + 0.5f), (int) (((insets.right - insets2.right) * fMax) + 0.5f), (int) (((insets.bottom - insets2.bottom) * fMax) + 0.5f)), 1.0f, fMax);
            }
        }
    }

    /* JADX DEBUG: Incorrect args count in method signature: ()V */
    public h(e eVar, View view, int i10, AnimConfig animConfig) {
        this.d = eVar;
        this.f2514a = view;
        this.b = i10;
        this.f2515c = animConfig;
    }

    public final void onCancelled(@Nullable WindowInsetsAnimationController windowInsetsAnimationController) {
        if (this.d.f2501f == null) {
            Folme.use(this.f2514a).to(ViewProperty.TRANSLATION_Y, Integer.valueOf(this.b), this.f2515c);
        }
        this.d.f2501f = null;
    }

    public final void onFinished(@NonNull WindowInsetsAnimationController windowInsetsAnimationController) {
        this.d.f2501f = null;
    }

    public final void onReady(@NonNull WindowInsetsAnimationController windowInsetsAnimationController, int i10) {
        AnimConfig animConfig = this.f2515c;
        View view = this.f2514a;
        e eVar = this.d;
        IFolme iFolme = eVar.b;
        if (iFolme != null) {
            iFolme.cancel();
        }
        eVar.f2501f = windowInsetsAnimationController;
        Insets shownStateInsets = windowInsetsAnimationController.getShownStateInsets();
        Insets hiddenStateInsets = eVar.f2501f.getHiddenStateInsets();
        float translationY = view.getTranslationY();
        float f10 = this.b;
        animConfig.addListeners(new a(translationY, shownStateInsets, hiddenStateInsets));
        IFolme iFolmeUse = Folme.use(view);
        ViewProperty viewProperty = ViewProperty.TRANSLATION_Y;
        iFolmeUse.setTo(viewProperty, Float.valueOf(translationY)).to(viewProperty, Float.valueOf(f10), animConfig);
    }
}
