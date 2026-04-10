package c3;

import V3.InterfaceC1098u0;
import com.android.camera.fragment.zoomring.FragmentZoomRing;
import java.util.function.Consumer;

/* JADX INFO: renamed from: c3.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1419c implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentZoomRing f11652a;
    public final /* synthetic */ float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f11653c;

    public /* synthetic */ C1419c(FragmentZoomRing fragmentZoomRing, float f10, int i10) {
        this.f11652a = fragmentZoomRing;
        this.b = f10;
        this.f11653c = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        FragmentZoomRing fragmentZoomRing = this.f11652a;
        fragmentZoomRing.getClass();
        ((InterfaceC1098u0) obj).I1(this.b, this.f11653c);
        fragmentZoomRing.f15365f = fragmentZoomRing.e;
    }
}
