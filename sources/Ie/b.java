package Ie;

import A.RunnableC0567h0;
import A3.C0701k0;
import De.d;
import Ge.h;
import Ge.i;
import Ge.k;
import Me.t;
import Me.u;
import Wb.f;
import android.content.Context;
import android.graphics.Rect;
import android.opengl.EGL14;
import android.os.Handler;
import com.xiaomi.renderengine.log.LogRE;
import java.util.ArrayList;
import java.util.Optional;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final boolean f3755i = f.c("camera.debug.dump_post_pic", false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f3756a;
    public k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Ce.c f3757c;
    public final ArrayList d = new ArrayList();
    public final u e = new u();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f3758f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f3759g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final h f3760h;

    public b(Context context, String str) {
        a aVar = new a();
        aVar.f3751a = new Rect();
        this.f3758f = aVar;
        this.f3759g = new c();
        this.f3760h = new h();
        this.f3756a = context;
        this.b = new k(str.concat("_RenderEngine"), EGL14.EGL_NO_CONTEXT, i.e);
    }

    public final long a() {
        long jCount;
        synchronized (this.d) {
            jCount = this.d.stream().filter(new H0.b(2)).count();
        }
        return jCount;
    }

    public final Optional<t> b(d dVar) {
        Optional<t> optionalFindAny;
        synchronized (this.d) {
            optionalFindAny = this.d.stream().filter(new C0701k0(dVar, 1)).findAny();
        }
        return optionalFindAny;
    }

    public final void c() {
        LogRE.d("PictureRenderEngine", "release start");
        RunnableC0567h0 runnableC0567h0 = new RunnableC0567h0(this, 4);
        k kVar = this.b;
        if (kVar == null) {
            LogRE.w("PictureRenderEngine", "postToGL: GL thread is null");
        } else {
            Handler handler = kVar.b;
            if (handler != null) {
                handler.post(runnableC0567h0);
            }
        }
        k kVar2 = this.b;
        if (kVar2 != null) {
            this.b = null;
            kVar2.b();
        }
        LogRE.d("PictureRenderEngine", "release end");
    }
}
