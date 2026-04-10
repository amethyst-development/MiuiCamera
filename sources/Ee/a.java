package Ee;

import A.RunnableC0556f;
import Be.l;
import Be.m;
import Ce.b;
import Fe.c;
import Ge.h;
import Me.C0942i;
import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.util.Size;
import com.xiaomi.gl.MIGL;
import com.xiaomi.renderengine.log.LogRE;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2239a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Ke.a f2240c;
    public Ke.a d;
    public b e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public h f2241f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Size f2244i;
    public final l b = new l();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public m f2242g = m.f1180a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Rect f2243h = new Rect();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final HashMap f2245j = new HashMap(16);

    public a(Context context, Handler handler) {
        LogRE.d("CoverRenderEngine", "New CoverRenderEngine instance");
        this.f2239a = context;
        RunnableC0556f runnableC0556f = new RunnableC0556f(this, 4);
        if (handler == null) {
            LogRE.w("CoverRenderEngine", "postToGL: GL handler released!");
        } else {
            handler.post(runnableC0556f);
        }
    }

    public final void a(Fe.b bVar) throws Throwable {
        MIGL.glBindFramebuffer(0);
        if (!bVar.f2911h) {
            this.f2243h.set(0, 0, this.e.d.getWidth(), this.e.d.getHeight());
            this.d.a(this.e.b[0], bVar.f2914k, 0, bVar.f2915l, bVar.f2921r, bVar.f2922s, bVar.f2916m, this.f2243h, this.f2241f);
            return;
        }
        int i10 = bVar.f2907a;
        c cVar = bVar.f2923t;
        HashMap map = this.f2245j;
        C0942i c0942i = (C0942i) map.get(Integer.valueOf(i10));
        if (c0942i == null) {
            c0942i = new C0942i();
            c0942i.d = this.f2239a;
            c0942i.b(null);
            c0942i.f5443G = cVar;
            map.put(Integer.valueOf(i10), c0942i);
            LogRE.d("CoverRenderEngine", "add id: " + i10 + " to map, size:" + map.size());
        }
        if (cVar != null && cVar.f2933l) {
            c0942i.f5443G = cVar;
        }
        l lVar = this.b;
        int i11 = bVar.f2921r;
        int i12 = bVar.f2922s;
        if (this.f2244i == null) {
            this.f2244i = new Size(i11, i12);
        }
        lVar.f1169g = this.f2244i;
        c0942i.f5452Q = bVar.f2908c;
        Ge.a aVar = bVar.f2914k;
        b bVar2 = this.e;
        lVar.b(null, aVar, bVar2, null, bVar.f2915l, bVar2.d.getWidth(), this.e.d.getHeight(), De.a.f1929a, bVar.f2916m, this.f2241f, false);
        c0942i.e(lVar);
    }
}
