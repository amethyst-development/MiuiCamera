package com.android.camera.module;

/* JADX INFO: renamed from: com.android.camera.module.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC1542e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15648a;
    public final /* synthetic */ BaseModule b;

    public /* synthetic */ RunnableC1542e(BaseModule baseModule, int i10) {
        this.f15648a = i10;
        this.b = baseModule;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.module.BaseModule.h0(com.android.camera.module.BaseModule):void */
    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f15648a;
        BaseModule baseModule = this.b;
        switch (i10) {
            case 0:
                baseModule.lambda$release$4();
                break;
            default:
                baseModule.lambda$init$3();
                break;
        }
    }
}
