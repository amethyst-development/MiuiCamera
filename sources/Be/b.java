package Be;

import com.xiaomi.renderengine.log.LogRE;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1104a;
    public final /* synthetic */ k b;

    public /* synthetic */ b(k kVar, int i10) {
        this.f1104a = i10;
        this.b = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1104a) {
            case 0:
                m mVar = m.b;
                k kVar = this.b;
                kVar.f1143c = mVar;
                kVar.f1128F.b(kVar);
                break;
            default:
                k kVar2 = this.b;
                kVar2.getClass();
                LogRE.d("PreviewRenderEngine", "resetFrameAvailableFlag() called on gl thread");
                kVar2.f1132J.set(0L);
                break;
        }
    }
}
