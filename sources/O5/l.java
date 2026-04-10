package O5;

import A.C0644w3;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.util.Size;
import com.android.camera.log.Log;
import f6.C2341f;
import f6.C2343h;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f6023a = new float[16];
    public final Q0.l b = new Q0.l();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C2343h f6024c;
    public final SurfaceTexture d;
    public final C2341f e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile Rect f6025f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public f6.k f6026g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Q0.c f6027h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f6.k f6028i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Q0.c f6029j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Size f6030k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f6031l;

    public l(SurfaceTexture surfaceTexture, C2341f c2341f, f6.k kVar, f6.k kVar2, Size size, float f10) {
        this.f6024c = new C2343h(C3594c.f29865k ? 2.7f : 3.0f, -1);
        this.f6025f = new Rect();
        this.f6026g = kVar;
        this.f6028i = kVar2;
        this.d = surfaceTexture;
        this.e = c2341f;
        this.f6031l = f10;
        this.f6030k = size;
        this.f6027h = new Q0.c(kVar, Ec.a.g(size.getWidth(), size.getHeight()));
        this.f6029j = new Q0.c(this.f6028i, Ec.a.h(size.getWidth() - this.f6028i.d(), 0, this.f6028i.d(), this.f6028i.a()));
        Log.d("ZoomMapRender", C0644w3.j("mWindowSize = ", size), new Object[0]);
    }
}
