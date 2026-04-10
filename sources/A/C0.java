package A;

import com.android.camera.Camera;
import com.android.camera.features.mode.portrait.PortraitModule;
import com.android.camera.module.Camera2Module;
import com.xiaomi.mimoji.common.module.MimojiModule;
import java.util.concurrent.atomic.AtomicBoolean;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.G0.accept(java.lang.Object):void, A.i0.run():void, com.android.camera.features.mode.portrait.PortraitModule.onPictureTakenFinished(boolean, long, int):void, com.android.camera.module.Camera2Module.onCaptureCompleted(boolean):void, com.xiaomi.mimoji.common.module.MimojiModule.onInactive():void] */
    public /* synthetic */ C0(int i10) {
        this.f13a = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13a) {
            case 0:
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                boolean z4 = C3593b.f29847h;
                if (C3593b.C0436b.f29857a.e.f4()) {
                    V3.L0.impl().ifPresent(new P0(0));
                }
                V3.D0.impl().ifPresent(new A(1));
                break;
            case 1:
                V3.H.impl().ifPresent(new C0617r1(5));
                break;
            case 2:
                PortraitModule.lambda$onPictureTakenFinished$5();
                break;
            case 3:
                Camera2Module.lambda$onCaptureCompleted$24();
                break;
            default:
                MimojiModule.lambda$onInactive$2();
                break;
        }
    }
}
