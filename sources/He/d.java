package He;

import com.android.camera.litegallery.GalleryContainerManager;
import com.android.camera.litegallery.a;
import com.google.android.exoplayer2.offline.DownloadService;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3507a;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f3507a) {
            case 0:
                return ((a) obj).d.equals(DownloadService.KEY_FOREGROUND);
            default:
                a.InterfaceC0215a interfaceC0215a = (a.InterfaceC0215a) obj;
                String str = GalleryContainerManager.f15485s;
                return interfaceC0215a != null;
        }
    }
}
