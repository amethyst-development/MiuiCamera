package V0;

import A.W;
import A3.R0;
import P9.k;
import android.os.Handler;
import com.android.camera.effect.renders.p;
import com.android.camera.log.DumpTrace;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.gl.texture.CameraNativeTool;
import com.xiaomi.renderengine.log.LogRE;
import rc.RunnableC3235a;

/* JADX INFO: loaded from: classes.dex */
public final class h implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Ie.b f8905a;
    public p b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p f8906c;
    public p d;
    public Ce.b e;

    public final Ie.b a() {
        if (this.f8905a == null) {
            synchronized (this) {
                try {
                    if (this.f8905a == null) {
                        this.f8905a = new Ie.b(Global.getContext(), "YuvProcessor");
                    }
                } finally {
                }
            }
        }
        return this.f8905a;
    }

    public final void b(e eVar) {
        Log.d("YuvProcessor", "processSync size: " + eVar.f8877g + " from ==>" + DumpTrace.getCallers(2), new Object[0]);
        if (eVar.f8875c == null) {
            Log.e("YuvProcessor", "processSync: yuvHardwareBuffer is null", new Object[0]);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        RunnableC3235a runnableC3235a = new RunnableC3235a(new R0(5, this, eVar));
        Ge.k kVar = a().b;
        if (kVar == null) {
            LogRE.w("PictureRenderEngine", "postToGL: GL thread is null");
        } else {
            Handler handler = kVar.b;
            if (handler != null) {
                runnableC3235a.a(handler, 0L);
            }
        }
        if (eVar.b.f8903u) {
            CameraNativeTool.drawMiMovieBlackBridge(eVar.f8875c, 2.39f);
        }
        Log.d("YuvProcessor", W.a(jCurrentTimeMillis, "ms", new StringBuilder("processSync cost time = ")), new Object[0]);
    }
}
