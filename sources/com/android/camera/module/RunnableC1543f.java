package com.android.camera.module;

/* JADX INFO: renamed from: com.android.camera.module.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC1543f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15650a;
    public final /* synthetic */ BaseModule b;

    public /* synthetic */ RunnableC1543f(BaseModule baseModule, int i10) {
        this.f15650a = i10;
        this.b = baseModule;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f15650a;
        BaseModule baseModule = this.b;
        switch (i10) {
            case 0:
                baseModule.onActionStop();
                break;
            default:
                baseModule.lambda$enterAutoHibernation$22();
                break;
        }
    }
}
