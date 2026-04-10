package com.google.firebase.concurrent;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17977a;
    public final /* synthetic */ Runnable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f17978c;

    public /* synthetic */ a(Object obj, int i10, Runnable runnable) {
        this.f17977a = i10;
        this.f17978c = obj;
        this.b = runnable;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.firebase.concurrent.LimitedConcurrencyExecutor.a(com.google.firebase.concurrent.LimitedConcurrencyExecutor, java.lang.Runnable):void */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17977a) {
            case 0:
                ((CustomThreadFactory) this.f17978c).lambda$newThread$0(this.b);
                break;
            default:
                ((LimitedConcurrencyExecutor) this.f17978c).lambda$decorate$0(this.b);
                break;
        }
    }
}
