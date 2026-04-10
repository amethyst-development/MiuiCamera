package H0;

import S3.g;
import V3.V0;
import com.android.camera.log.Log;
import l4.j;

/* JADX INFO: loaded from: classes.dex */
public final class g implements V0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f3256a;

    @Override // V3.V0
    public final f Wa(j jVar) {
        if (this.f3256a == null && jVar != null) {
            this.f3256a = new f(jVar);
        }
        return this.f3256a;
    }

    @Override // S3.a
    public final void registerProtocol() {
        Log.d("DualVideoRecorderProtocol", "registerProtocol: ", new Object[0]);
        g.a.f8386a.a(V0.class, this);
    }

    @Override // S3.a
    public final void unRegisterProtocol() {
        Log.d("DualVideoRecorderProtocol", "unRegisterProtocol: ", new Object[0]);
        g.a.f8386a.b(V0.class, this);
        f fVar = this.f3256a;
        if (fVar != null) {
            fVar.c(null);
            this.f3256a = null;
        }
    }
}
