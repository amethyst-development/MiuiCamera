package v3;

import P5.AbstractC0984a;
import com.android.camera.module.Camera2Module;
import java.lang.ref.WeakReference;
import s3.C3305a;

/* JADX INFO: renamed from: v3.r, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3474r implements P9.u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<AbstractC0984a> f29053a;
    public final WeakReference<Camera2Module> b;

    public C3474r(AbstractC0984a abstractC0984a, Camera2Module camera2Module) {
        this.f29053a = new WeakReference<>(abstractC0984a);
        this.b = new WeakReference<>(camera2Module);
    }

    @Override // P9.u
    public final void a(P9.o oVar, int i10) throws Throwable {
        v9.f fVar;
        Camera2Module camera2Module = this.b.get();
        if (camera2Module == null || 4 == oVar.f7732A) {
            return;
        }
        WeakReference<AbstractC0984a> weakReference = this.f29053a;
        AbstractC0984a abstractC0984a = weakReference.get();
        if (abstractC0984a != null) {
            abstractC0984a.g0();
        }
        if (!((C3305a) camera2Module.getAppStateMgr()).f28151i && ((!Z.a.f().Q() || !s3.k.a(weakReference.get())) && oVar.f7732A != 28)) {
            camera2Module.onPictureTakenFinished(true, oVar.e, i10);
        }
        P9.p pVar = oVar.f7788r;
        if (pVar == null || (fVar = pVar.f7815M) == null) {
            return;
        }
        fVar.L = camera2Module.getImageModuleState().f28957B;
        fVar.f29204K = camera2Module.getImageModuleState().f28956A;
        fVar.f29205M = camera2Module.getImageModuleState().f28958C;
    }

    @Override // P9.u
    public final void b(P9.o oVar) throws Throwable {
        Camera2Module camera2Module = this.b.get();
        if (camera2Module == null || oVar == null || !oVar.f()) {
            return;
        }
        if (((C3305a) camera2Module.getAppStateMgr()).f28151i || (Z.a.f().Q() && s3.k.a(this.f29053a.get()))) {
            camera2Module.onPictureTakenFinished(true, oVar.e, 0);
        }
    }
}
