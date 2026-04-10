package com.xiaomi.microfilm.dualcam.mode;

import L0.X;
import P5.AbstractC0984a;
import com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class q implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18763a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q(Object obj, int i10) {
        this.f18763a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f18763a) {
            case 0:
                DualVideoModuleBase.a aVar = (DualVideoModuleBase.a) this.b;
                aVar.getClass();
                boolean zF = ((X) obj).f();
                DualVideoModuleBase dualVideoModuleBase = DualVideoModuleBase.this;
                if (dualVideoModuleBase.isRecording() && !dualVideoModuleBase.isRecordingPaused()) {
                    dualVideoModuleBase.mHasMiniComposeType = dualVideoModuleBase.getRenderManager().get().f();
                    dualVideoModuleBase.trackUnSupportChooseDualVideo();
                }
                if (!zF) {
                    dualVideoModuleBase.notifyLayoutTypeToRemoteDevice(0);
                } else {
                    dualVideoModuleBase.notifyLayoutTypeToRemoteDevice(1);
                }
                break;
            default:
                ((DualVideoModuleBase) this.b).lambda$setEvValue$24((AbstractC0984a) obj);
                break;
        }
    }
}
