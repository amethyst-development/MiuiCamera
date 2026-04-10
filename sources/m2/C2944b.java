package m2;

import V3.InterfaceC1065d0;
import a4.d;
import com.android.camera.litegallery.GalleryContainerManager;
import java.util.function.Function;

/* JADX INFO: renamed from: m2.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2944b implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24017a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.litegallery.GalleryContainerManager.i(com.android.camera.litegallery.a):void] */
    public /* synthetic */ C2944b(int i10) {
        this.f24017a = i10;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f24017a) {
            case 0:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                return Boolean.valueOf(interfaceC1065d0.Wb(7, 251) || interfaceC1065d0.Wb(7, 16777201));
            case 1:
                String str = GalleryContainerManager.f15485s;
                return ((com.android.camera.litegallery.a) obj).f15542i;
            default:
                return Boolean.valueOf(((d) obj).isInteractive());
        }
    }
}
