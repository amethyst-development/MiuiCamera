package L0;

import M0.f;
import com.android.camera.litegallery.GalleryContainerManager;
import com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class T implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4525a;
    public final /* synthetic */ Object b;

    public /* synthetic */ T(Object obj, int i10) {
        this.f4525a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        Object obj2 = this.b;
        switch (this.f4525a) {
            case 0:
                return ((Y) obj).a() == ((M0.g) obj2);
            case 1:
                return ((Boolean) ((J2.b) obj2).invoke(obj)).booleanValue();
            case 2:
                return DualVideoModuleBase.lambda$applyZoomForDevices$46((M0.i) obj2, (f.a) obj);
            default:
                com.android.camera.litegallery.a aVar = (com.android.camera.litegallery.a) obj;
                String str = GalleryContainerManager.f15485s;
                return aVar != ((com.android.camera.litegallery.a) obj2);
        }
    }
}
