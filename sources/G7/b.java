package G7;

import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f3065a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f3066c;

    public /* synthetic */ b(f fVar, String str, boolean z4) {
        this.f3065a = fVar;
        this.b = str;
        this.f3066c = z4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z4 = this.f3066c;
        f this$0 = this.f3065a;
        l.f(this$0, "this$0");
        String module = this.b;
        l.f(module, "$module");
        try {
        } catch (Throwable th2) {
            We.l.a(th2);
        }
    }
}
