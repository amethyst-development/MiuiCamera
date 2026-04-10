package O1;

import V3.InterfaceC1064d;
import V3.J;
import com.android.camera.features.mode.street.ui.BaseFragmentStreetZoomRing;
import com.android.camera.module.video.C1560b;
import com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5950a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5951c;

    public /* synthetic */ p(Object obj, boolean z4, int i10) {
        this.f5950a = i10;
        this.f5951c = obj;
        this.b = z4;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.features.mode.street.ui.BaseFragmentStreetZoomRing.wc(com.android.camera.features.mode.street.ui.BaseFragmentStreetZoomRing, boolean, V3.J):void */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f5950a) {
            case 0:
                BaseFragmentStreetZoomRing.wc((BaseFragmentStreetZoomRing) this.f5951c, this.b, (J) obj);
                break;
            case 1:
                ((V3.B) obj).be(((C1560b) this.f5951c).f15736g, this.b);
                break;
            default:
                ((DualVideoModuleBase) this.f5951c).lambda$switchThumbnailFunction$13(this.b, (InterfaceC1064d) obj);
                break;
        }
    }
}
