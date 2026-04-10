package O1;

import V3.InterfaceC1098u0;
import com.android.camera.features.mode.street.ui.BaseFragmentStreetZoomRing;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseFragmentStreetZoomRing f5948a;
    public final /* synthetic */ float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f5949c;

    public /* synthetic */ o(BaseFragmentStreetZoomRing baseFragmentStreetZoomRing, float f10, int i10) {
        this.f5948a = baseFragmentStreetZoomRing;
        this.b = f10;
        this.f5949c = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        BaseFragmentStreetZoomRing baseFragmentStreetZoomRing = this.f5948a;
        baseFragmentStreetZoomRing.getClass();
        ((InterfaceC1098u0) obj).I1(this.b, this.f5949c);
        baseFragmentStreetZoomRing.f13230h = baseFragmentStreetZoomRing.f13229g;
    }
}
