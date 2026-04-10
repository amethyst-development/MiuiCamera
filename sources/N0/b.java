package N0;

import android.animation.ValueAnimator;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f5581a = new ArrayList();
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5582c;
    public ValueAnimator d;

    public b(int i10) {
        this.f5582c = (i10 + CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
    }
}
