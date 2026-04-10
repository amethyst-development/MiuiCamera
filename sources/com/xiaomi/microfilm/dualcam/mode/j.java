package com.xiaomi.microfilm.dualcam.mode;

import P5.AbstractC0984a;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class j implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18754a;
    public final /* synthetic */ DualVideoModuleBase b;

    public /* synthetic */ j(DualVideoModuleBase dualVideoModuleBase, int i10) {
        this.f18754a = i10;
        this.b = dualVideoModuleBase;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i10 = this.f18754a;
        DualVideoModuleBase dualVideoModuleBase = this.b;
        AbstractC0984a abstractC0984a = (AbstractC0984a) obj;
        switch (i10) {
            case 0:
                dualVideoModuleBase.lambda$updateFaceDetection$15(abstractC0984a);
                break;
            default:
                dualVideoModuleBase.lambda$updateBeauty$49(abstractC0984a);
                break;
        }
    }
}
