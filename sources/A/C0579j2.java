package A;

import V3.InterfaceC1086o;
import V3.InterfaceC1095t;
import com.android.camera.Camera;
import com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManually;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import w7.C3593b;

/* JADX INFO: renamed from: A.j2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0579j2 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f325a;
    public final /* synthetic */ int b;

    public /* synthetic */ C0579j2(int i10, int i11) {
        this.f325a = i11;
        this.b = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i10 = this.b;
        switch (this.f325a) {
            case 0:
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                ((V3.B) obj).V(i10);
                break;
            case 1:
                if (((V3.j1) obj).isShowing() && i10 == 167) {
                    boolean z4 = C3593b.f29847h;
                    if (!C3593b.C0436b.f29857a.e.w2()) {
                        V3.j1.A9();
                    }
                    break;
                }
                break;
            case 2:
                ((a4.b) obj).je(i10, true);
                break;
            case 3:
                ((a4.c) obj).X(i10);
                break;
            case 4:
                FragmentCineManually.lambda$onManuallyDataChanged$0(i10, (InterfaceC1095t) obj);
                break;
            default:
                InterfaceC1086o interfaceC1086o = (InterfaceC1086o) obj;
                fb.d dVar = new fb.d();
                dVar.b = i10;
                if (com.android.camera.data.data.o.f0()) {
                    dVar.f22145a = 3;
                } else {
                    dVar.f22145a = 2;
                }
                interfaceC1086o.ib(4, true, !com.android.camera.data.data.o.f0(), dVar);
                break;
        }
    }
}
