package p3;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f27426a;
    public final /* synthetic */ int b;

    public /* synthetic */ f(g gVar, int i10) {
        this.f27426a = gVar;
        this.b = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f27426a.f27428c.remove(Integer.valueOf(this.b));
    }
}
