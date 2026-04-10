package m3;

import V3.M;
import android.animation.ValueAnimator;
import com.android.camera.base.activity.BaseActivity;
import com.android.camera.litegallery.GalleryContainerManager;
import com.xiaomi.gl.MIGL;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24035a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j(Object obj, int i10) {
        this.f24035a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Object obj2 = this.b;
        switch (this.f24035a) {
            case 0:
                String str = GalleryContainerManager.f15485s;
                ((BaseActivity) obj).getContentResolver().unregisterContentObserver((y) obj2);
                break;
            case 1:
                MIGL.lambda$getCurrentList$5((StringBuilder) obj2, (MIGL.b) obj);
                break;
            default:
                ((M) obj).j6(((ValueAnimator) obj2).getAnimatedFraction());
                break;
        }
    }
}
