package com.xiaomi.microfilm.dualcam.mode;

import L0.X;
import P5.AbstractC0984a;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class k implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18755a;
    public final /* synthetic */ DualVideoModuleBase b;

    public /* synthetic */ k(DualVideoModuleBase dualVideoModuleBase, int i10) {
        this.f18755a = i10;
        this.b = dualVideoModuleBase;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i10 = this.f18755a;
        DualVideoModuleBase dualVideoModuleBase = this.b;
        switch (i10) {
            case 0:
                dualVideoModuleBase.lambda$unlockAEAF$23((AbstractC0984a) obj);
                break;
            default:
                dualVideoModuleBase.lambda$registerRenderManager$9((X) obj);
                break;
        }
    }
}
