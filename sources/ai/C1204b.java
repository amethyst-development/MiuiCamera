package ai;

import miuix.androidbasewidget.widget.SeekBar;
import miuix.animation.physics.DynamicAnimation;
import miuix.animation.property.IntValueProperty;

/* JADX INFO: renamed from: ai.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class C1204b implements DynamicAnimation.OnAnimationUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10901a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C1204b(Object obj, int i10) {
        this.f10901a = i10;
        this.b = obj;
    }

    @Override // miuix.animation.physics.DynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(DynamicAnimation dynamicAnimation, float f10, float f11) {
        Object obj = this.b;
        switch (this.f10901a) {
            case 0:
                ((C1205c) obj).f10905g.invalidateSelf();
                break;
            default:
                IntValueProperty intValueProperty = SeekBar.f24308A0;
                ((SeekBar) obj).invalidate();
                break;
        }
    }
}
