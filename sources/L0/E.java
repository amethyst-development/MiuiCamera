package L0;

import android.opengl.Matrix;
import java.util.Collection;
import miuix.animation.listener.TransitionListener;
import miuix.animation.listener.UpdateInfo;

/* JADX INFO: loaded from: classes.dex */
public final class E extends TransitionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4500a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ F f4501c;

    public E(F f10, int i10, int i11) {
        this.f4501c = f10;
        this.f4500a = i10;
        this.b = i11;
    }

    @Override // miuix.animation.listener.TransitionListener
    public final void onUpdate(Object obj, Collection<UpdateInfo> collection) {
        int floatValue = this.f4500a + ((int) ((UpdateInfo.findByName(collection, "rotate_tag").getFloatValue() / 1000.0f) * this.b));
        F f10 = this.f4501c;
        Matrix.setIdentityM(f10.b, 0);
        f10.d(f10.b, floatValue);
    }
}
