package vb;

import A.C0644w3;
import A.W;
import P5.X;
import android.os.Bundle;
import android.view.Surface;
import com.android.camera.log.Log;
import com.android.camera.module.video.x;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.util.function.IntFunction;
import vb.p;

/* JADX INFO: loaded from: classes4.dex */
public final class s implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f29365a = new k();

    @Override // vb.p
    public final void b(p.b bVar) {
        this.f29365a.b = new com.google.android.datatransport.runtime.scheduling.jobscheduling.e(4, this, bVar);
    }

    @Override // vb.p
    public final void c(boolean z4) {
        k kVar = this.f29365a;
        kVar.getClass();
        Log.d(kVar.f29289f, "setSupportVideoThumbnailOptimize = " + z4, new Object[0]);
        kVar.f29280R = z4;
    }

    @Override // vb.p
    public final void d(Surface surface) {
        this.f29365a.f29266C = surface;
    }

    @Override // vb.p
    public final void e(File file) throws IOException {
        k kVar = this.f29365a;
        kVar.getClass();
        Log.d(kVar.f29289f, Mf.f.e(file, new StringBuilder("setNextOutputFile filePath = ")), new Object[0]);
        kVar.f29309z = file;
    }

    @Override // vb.p
    public final void f(long j10) throws IllegalArgumentException {
        this.f29365a.p(j10);
    }

    @Override // vb.p
    public final void i(int i10) throws IllegalStateException {
        yb.h hVar = this.f29365a.f29294k;
        if (hVar != null) {
            StringBuilder sb2 = new StringBuilder();
            String str = hVar.b;
            sb2.append(str);
            sb2.append(" [VideoSwitch] updateCodecMirror E :: mirror = ");
            sb2.append(i10);
            String str2 = hVar.f30362a;
            Log.d(str2, sb2.toString(), new Object[0]);
            if (hVar.f30363c != null && hVar.h()) {
                Bundle bundle = new Bundle();
                bundle.putInt("vendor.qti-ext-enc-preprocess-mirror.flip", i10);
                hVar.f30363c.setParameters(bundle);
                Log.d(str2, str + " [VideoSwitch] updateCodecMirror X", new Object[0]);
            }
        }
        Log.d("CED_MiMediaCodecRecorder", C0644w3.i("updateCodecMirror >>>>>>>>>>>>>>>>>> ", i10), new Object[0]);
    }

    @Override // vb.p
    public final void j(q qVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f29365a.b(qVar);
        Log.d("CED_MiMediaCodecRecorder", W.a(jCurrentTimeMillis, "Ms", new StringBuilder("setMediaRecorderParameter >>>>>>>>>>>>>>>>>> ")), new Object[0]);
    }

    @Override // vb.p
    public final void l(IntFunction intFunction) throws IllegalStateException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f29365a.i(500L, intFunction);
        Log.d("CED_MiMediaCodecRecorder", W.a(jCurrentTimeMillis, "Ms", new StringBuilder("pause block >>>>>>>>>>>>>>>>>> ")), new Object[0]);
    }

    @Override // vb.p
    public final void m(p.a aVar) {
        this.f29365a.f29252a = new X(this, aVar);
    }

    @Override // vb.p
    public final void n(FileDescriptor fileDescriptor) throws IllegalStateException {
        k kVar = this.f29365a;
        kVar.f29308y = fileDescriptor;
        kVar.f29307x = null;
    }

    @Override // vb.p
    public final void p(x xVar) {
        this.f29365a.d = new Pd.a(xVar);
    }

    @Override // vb.p
    public final void pause() throws IllegalStateException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f29365a.i(0L, null);
        Log.d("CED_MiMediaCodecRecorder", W.a(jCurrentTimeMillis, "Ms", new StringBuilder("pause >>>>>>>>>>>>>>>>>> ")), new Object[0]);
    }

    @Override // vb.p
    public final void prepare() throws IllegalStateException, IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f29365a.j();
        Log.d("CED_MiMediaCodecRecorder", W.a(jCurrentTimeMillis, "Ms", new StringBuilder("prepare >>>>>>>>>>>>>>>>>> ")), new Object[0]);
    }

    @Override // vb.p
    public final void q(String str) throws IllegalStateException {
        k kVar = this.f29365a;
        kVar.f29307x = str;
        kVar.f29308y = null;
    }

    @Override // vb.p
    public final void release() throws IllegalStateException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f29365a.l();
        Log.d("CED_MiMediaCodecRecorder", W.a(jCurrentTimeMillis, "Ms", new StringBuilder("release >>>>>>>>>>>>>>>>>> ")), new Object[0]);
    }

    @Override // vb.p
    public final void reset() throws IllegalStateException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f29365a.n();
        Log.d("CED_MiMediaCodecRecorder", W.a(jCurrentTimeMillis, "Ms", new StringBuilder("reset >>>>>>>>>>>>>>>>>> ")), new Object[0]);
    }

    @Override // vb.p
    public final void resume() throws IllegalStateException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f29365a.o();
        Log.d("CED_MiMediaCodecRecorder", W.a(jCurrentTimeMillis, "Ms", new StringBuilder("resume >>>>>>>>>>>>>>>>>> ")), new Object[0]);
    }

    @Override // vb.p
    public final void start() throws IllegalStateException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f29365a.q();
        Log.d("CED_MiMediaCodecRecorder", W.a(jCurrentTimeMillis, "Ms", new StringBuilder("start >>>>>>>>>>>>>>>>>> ")), new Object[0]);
    }

    @Override // vb.p
    public final void stop() throws IllegalStateException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        k kVar = this.f29365a;
        kVar.getClass();
        kVar.t(null, w.e());
        Log.d("CED_MiMediaCodecRecorder", W.a(jCurrentTimeMillis, "Ms", new StringBuilder("stop >>>>>>>>>>>>>>>>>> ")), new Object[0]);
    }
}
