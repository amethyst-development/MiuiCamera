package ob;

import A.N2;
import com.android.camera.log.Log;
import java.util.concurrent.ExecutorService;
import ob.b;

/* JADX INFO: loaded from: classes4.dex */
public final class i implements b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f27188a;

    public i(j jVar) {
        this.f27188a = jVar;
    }

    @Override // ob.b.a
    public final void a(String str) {
        Log.e("FileChannelSession", N2.g("onTCPError: ", str), new Object[0]);
        j jVar = this.f27188a;
        d dVar = jVar.f27189a;
        if (dVar != null) {
            ExecutorService executorService = dVar.f27168c;
            if (executorService != null && !executorService.isShutdown() && !executorService.isTerminated()) {
                executorService.execute(new com.xiaomi.mimoji.common.module.f(dVar, 4));
            }
            jVar.f27189a = null;
        }
    }

    @Override // ob.b.a
    public final void b() {
        Log.d("FileChannelSession", "onRemoteRevSuccess: ", new Object[0]);
    }

    @Override // ob.b.a
    public final void c() {
        Log.d("FileChannelSession", "onTCPConnected: ", new Object[0]);
    }

    @Override // ob.b.a
    public final void d(int i10, String str, byte[] bArr) {
        Log.d("FileChannelSession", "onFileHandleSuccess: ", new Object[0]);
    }

    @Override // ob.b.a
    public final void e() {
        Log.d("FileChannelSession", "onTCPClose: ", new Object[0]);
    }
}
