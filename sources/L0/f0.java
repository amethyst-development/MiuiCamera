package L0;

import M0.f;
import bb.InterfaceC1367a;
import com.android.camera.features.mode.doc.DocModule;
import com.android.camera.litegallery.GalleryContainerManager;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f0 implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4600a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f0(Object obj, int i10) {
        this.f4600a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f4600a) {
            case 0:
                return ((f.a) obj).f5073a == ((InterfaceC0915g) this.b).o();
            case 1:
                return ((f.a) obj).f5073a == ((M0.i) this.b).f5079a;
            case 2:
                return ((DocModule) this.b).lambda$showDocumentPreview$6((InterfaceC1367a) obj);
            default:
                com.android.camera.litegallery.a aVar = (com.android.camera.litegallery.a) obj;
                boolean zBooleanValue = ((GalleryContainerManager) this.b).e.getOrDefault(aVar, Boolean.FALSE).booleanValue();
                if (zBooleanValue) {
                    aVar.getClass();
                }
                return zBooleanValue;
        }
    }
}
