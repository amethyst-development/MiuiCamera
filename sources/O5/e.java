package O5;

import Me.r;
import V3.B;
import android.graphics.Rect;
import android.os.Message;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.android.camera.litegallery.GalleryContainerManager;
import com.android.camera.log.Log;
import com.android.camera.module.Camera2Module;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5991a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5992c;

    public /* synthetic */ e(int i10, Object obj, Object obj2) {
        this.f5991a = i10;
        this.b = obj;
        this.f5992c = obj2;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        boolean z4 = false;
        Object obj2 = this.f5992c;
        Object obj3 = this.b;
        switch (this.f5991a) {
            case 0:
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) obj;
                k kVar = (k) obj3;
                kVar.getClass();
                Rect rect = (Rect) obj2;
                layoutParams.setMargins(rect.left, rect.top, 0, 0);
                kVar.f6013q.setLayoutParams(layoutParams);
                break;
            case 1:
                ((Camera2Module) obj3).lambda$handleMessage$56((Message) obj2, (B) obj);
                break;
            case 2:
                String str = GalleryContainerManager.f15485s;
                GalleryContainerManager galleryContainerManager = (GalleryContainerManager) obj3;
                galleryContainerManager.getClass();
                com.android.camera.litegallery.a aVar = (com.android.camera.litegallery.a) obj2;
                aVar.e(null);
                if (obj != null) {
                    galleryContainerManager.m(new r(galleryContainerManager, 1, aVar, z4));
                } else if (!aVar.c()) {
                    Log.w(GalleryContainerManager.f15485s, "retry reloadItemWithConsumer position: " + galleryContainerManager.c(aVar), new Object[0]);
                    galleryContainerManager.l(aVar);
                }
                break;
            default:
                com.android.camera.litegallery.a aVar2 = (com.android.camera.litegallery.a) obj3;
                aVar2.e(null);
                ImageView imageView = (ImageView) obj2;
                imageView.post(new C3.r(6, aVar2, imageView));
                break;
        }
    }
}
