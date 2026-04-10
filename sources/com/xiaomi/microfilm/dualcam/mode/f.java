package com.xiaomi.microfilm.dualcam.mode;

import L0.X;
import P5.AbstractC0984a;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18750a;
    public final /* synthetic */ DualVideoModuleBase b;

    public /* synthetic */ f(DualVideoModuleBase dualVideoModuleBase, int i10) {
        this.f18750a = i10;
        this.b = dualVideoModuleBase;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i10 = this.f18750a;
        DualVideoModuleBase dualVideoModuleBase = this.b;
        switch (i10) {
            case 0:
                dualVideoModuleBase.lambda$startPreviewSession$56((AbstractC0984a) obj);
                break;
            default:
                dualVideoModuleBase.lambda$registerRenderManager$6((X) obj);
                break;
        }
    }
}
