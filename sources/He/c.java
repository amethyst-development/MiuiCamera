package He;

import M0.f;
import android.graphics.Rect;
import android.hardware.camera2.params.Face;
import com.android.camera.litegallery.GalleryContainerManager;
import java.util.List;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3506a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.H1.run():void, He.e.h(java.util.ArrayList, android.util.Size):void] */
    public /* synthetic */ c(int i10) {
        this.f3506a = i10;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f3506a) {
            case 0:
                return ((a) obj).d.equals("background");
            case 1:
                return ((f.a) obj).f5074c == 1000;
            case 2:
                Rect bounds = ((Face) obj).getBounds();
                return (bounds.top == bounds.bottom || bounds.left == bounds.right) ? false : true;
            case 3:
                return ((List) obj).size() > 1;
            default:
                String str = GalleryContainerManager.f15485s;
                return !((com.android.camera.litegallery.a) obj).c();
        }
    }
}
