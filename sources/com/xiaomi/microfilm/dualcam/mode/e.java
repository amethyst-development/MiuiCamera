package com.xiaomi.microfilm.dualcam.mode;

import V3.G;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18749a;
    public final /* synthetic */ DualVideoModuleBase b;

    public /* synthetic */ e(DualVideoModuleBase dualVideoModuleBase, int i10) {
        this.f18749a = i10;
        this.b = dualVideoModuleBase;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i10 = this.f18749a;
        DualVideoModuleBase dualVideoModuleBase = this.b;
        switch (i10) {
            case 0:
                dualVideoModuleBase.lambda$resetRecordingAudio$42((S3.e) obj);
                break;
            default:
                dualVideoModuleBase.lambda$registerRenderManager$5((G) obj);
                break;
        }
    }
}
