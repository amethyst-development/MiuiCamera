package ob;

import A.N2;
import A3.B2;
import com.android.camera.log.Log;
import java.util.concurrent.ExecutorService;
import java.util.function.Consumer;
import ob.b;

/* JADX INFO: loaded from: classes4.dex */
public final class h implements b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f27187a;

    public h(j jVar) {
        this.f27187a = jVar;
    }

    @Override // ob.b.a
    public final void a(String str) {
        Log.d("FileChannelSession", N2.g("onTCPError: ", str), new Object[0]);
        j jVar = this.f27187a;
        f fVar = jVar.b;
        if (fVar != null) {
            ExecutorService executorService = fVar.b;
            if (executorService != null && !executorService.isShutdown() && !executorService.isTerminated()) {
                executorService.execute(new B2(fVar, 25));
            }
            jVar.b = null;
        }
    }

    @Override // ob.b.a
    public final void b() {
    }

    @Override // ob.b.a
    public final void c() {
        Log.d("FileChannelSession", "onTCPConnected: ", new Object[0]);
    }

    @Override // ob.b.a
    public final void d(final int i10, final String str, final byte[] bArr) {
        Log.d("FileChannelSession", "onFileHandleSuccess: ", new Object[0]);
        S3.d.impl().ifPresent(new Consumer() { // from class: ob.g
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((S3.d) obj).callHostPictureReceived(bArr, str, i10);
            }
        });
    }

    @Override // ob.b.a
    public final void e() {
        Log.d("FileChannelSession", "onTCPClose: ", new Object[0]);
    }
}
