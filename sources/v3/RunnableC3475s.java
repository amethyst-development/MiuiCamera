package v3;

import V3.InterfaceC1064d;
import V3.InterfaceC1087o0;

/* JADX INFO: renamed from: v3.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC3475s implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29054a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [v3.u.e():void, v3.w.k(android.hardware.camera2.CaptureResult, P5.a1$a, int):void] */
    public /* synthetic */ RunnableC3475s(int i10) {
        this.f29054a = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f29054a) {
            case 0:
                InterfaceC1087o0.impl().ifPresent(new com.android.camera.features.mode.capture.f(28));
                break;
            default:
                InterfaceC1064d.impl().ifPresent(new com.android.camera.fragment.s(27, (byte) 0));
                break;
        }
    }
}
