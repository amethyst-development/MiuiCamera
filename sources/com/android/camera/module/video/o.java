package com.android.camera.module.video;

import android.net.Uri;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import java.io.IOException;
import java.util.Iterator;
import ob.C3107a;
import vj.g;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15782a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15783c;
    public final /* synthetic */ Object d;

    public /* synthetic */ o(int i10, Object obj, Object obj2, Object obj3) {
        this.f15782a = i10;
        this.b = obj;
        this.f15783c = obj2;
        this.d = obj3;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.module.video.FilmTimeBackflowModule.lj(com.android.camera.module.video.FilmTimeBackflowModule, java.lang.String, android.net.Uri):void */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f15782a) {
            case 0:
                ((FilmTimeBackflowModule) this.b).lambda$onNewUriArrived$0((String) this.f15783c, (Uri) this.d);
                break;
            case 1:
                ((DrmSessionEventListener.EventDispatcher) this.b).lambda$drmSessionManagerError$2((DrmSessionEventListener) this.f15783c, (Exception) this.d);
                break;
            case 2:
                ob.q qVar = (ob.q) this.b;
                C3107a c3107a = qVar.d;
                if (c3107a != null) {
                    c3107a.f27162f = true;
                }
                ob.j jVar = qVar.f27198f;
                if (jVar.b == null) {
                    Log.d("FileChannelSession", "startServer:", new Object[0]);
                    jVar.b = new ob.f(new ob.h(jVar));
                } else {
                    Log.d("FileChannelSession", "startServer:server = null", new Object[0]);
                }
                Iterator it = qVar.b.iterator();
                while (it.hasNext()) {
                    ((ob.k) it.next()).onStreamStart((String) this.f15783c, (String) this.d);
                }
                break;
            default:
                g.b bVar = g.b.this;
                boolean zIsCanceled = bVar.b.isCanceled();
                vj.d dVar = (vj.d) this.f15783c;
                if (!zIsCanceled) {
                    dVar.a(bVar, (vj.u) this.d);
                } else {
                    dVar.b(bVar, new IOException("Canceled"));
                }
                break;
        }
    }
}
