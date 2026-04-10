package hd;

import com.android.camera.effect.renders.n;

/* JADX INFO: renamed from: hd.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class RunnableC2700b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22430a;
    public final /* synthetic */ f b;

    public /* synthetic */ RunnableC2700b(f fVar, int i10) {
        this.f22430a = i10;
        this.b = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10;
        n nVarF;
        switch (this.f22430a) {
            case 0:
                f fVar = this.b;
                fVar.getClass();
                Gd.d.f3091h.a(fVar);
                break;
            default:
                f fVar2 = this.b;
                fVar2.f22470q.releaseAllAIProcessor();
                fVar2.S();
                O5.d dVar = fVar2.f22460l.f27131o;
                if (dVar != null && (nVarF = dVar.b.f((i10 = P0.d.f6477t))) != null) {
                    dVar.b.i(i10);
                    dVar.f21995a.i(i10);
                    nVarF.destroy();
                }
                fVar2.f22478u = false;
                break;
        }
    }
}
