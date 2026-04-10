package L0;

import android.util.LongSparseArray;
import com.android.camera.litegallery.GalleryContainerManager;
import com.android.camera.log.Log;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Q implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4523a;
    public final /* synthetic */ Object b;

    public /* synthetic */ Q(Object obj, int i10) {
        this.f4523a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        Object obj2 = this.b;
        switch (this.f4523a) {
            case 0:
                InterfaceC0915g interfaceC0915g = (InterfaceC0915g) obj;
                return interfaceC0915g.isVisible() && interfaceC0915g.c() == ((EnumC0933z) obj2);
            default:
                LongSparseArray longSparseArray = (LongSparseArray) obj2;
                com.android.camera.litegallery.a aVar = (com.android.camera.litegallery.a) obj;
                String str = GalleryContainerManager.f15485s;
                try {
                    return ((Boolean) longSparseArray.get(Long.parseLong(aVar.f15538c.getLastPathSegment()), Boolean.TRUE)).booleanValue();
                } catch (NumberFormatException e) {
                    Log.w(GalleryContainerManager.f15485s, "the exception is : " + e, new Object[0]);
                    return false;
                }
        }
    }
}
