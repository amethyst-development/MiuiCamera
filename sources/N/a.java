package N;

import N.b;
import com.android.camera.ui.AbstractC1567a;
import io.reactivex.CompletableEmitter;
import miuix.animation.Folme;
import miuix.animation.base.AnimConfig;
import miuix.animation.controller.AnimState;
import miuix.animation.property.ViewProperty;

/* JADX INFO: loaded from: classes.dex */
public final class a extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f5577c;

    public a(AbstractC1567a abstractC1567a, float f10) {
        this.b = abstractC1567a;
        this.f5577c = f10;
    }

    @Override // N.b
    public final void a(AbstractC1567a abstractC1567a) {
        Folme.useAt(abstractC1567a).state().clean();
    }

    @Override // N.b, io.reactivex.CompletableOnSubscribe
    public final void subscribe(CompletableEmitter completableEmitter) throws Exception {
        this.f5578a = completableEmitter;
        AbstractC1567a abstractC1567a = this.b;
        a(abstractC1567a);
        abstractC1567a.setVisibility(0);
        AnimState animState = new AnimState("start alpha");
        ViewProperty viewProperty = ViewProperty.ALPHA;
        Folme.useAt(abstractC1567a).state().setTo(animState.add(viewProperty, 0.0f)).to(new AnimState("end alpha").add(viewProperty, this.f5577c), new AnimConfig(new AnimConfig().setDelay(0).addListeners(new b.a(this))).setEase(16, 300.0f));
    }
}
