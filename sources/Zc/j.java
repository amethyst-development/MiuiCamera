package Zc;

import A.X1;
import A3.q2;
import P5.AbstractC0984a;
import Tc.v;
import Xb.I;
import ae.C1182b;
import android.graphics.Rect;
import android.media.Image;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.Looper;
import com.android.camera.ActivityBase;
import com.android.camera.Camera;
import com.android.camera.data.data.o;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.gl.MIGL;
import dd.C2237a;
import dd.C2238b;
import ed.C2268b;
import java.nio.ByteBuffer;
import java.util.LinkedHashMap;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes6.dex */
public final class j implements g, AbstractC0984a.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f10579a;
    public final ActivityBase b;
    public boolean d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Yc.b f10581f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10583h;
    public final int[] e = new int[2];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Handler f10582g = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v f10580c = (v) Z.a.d().a(v.class);

    public j(h hVar) {
        this.f10579a = hVar;
        this.b = hVar.f10573l.get();
    }

    public static ec.b c() {
        boolean zN0 = com.android.camera.data.data.h.n0();
        boolean zR0 = com.android.camera.data.data.h.r0();
        boolean z4 = com.android.camera.data.data.h.m0() && com.android.camera.data.data.h.Y0();
        ec.e eVarH = o.h(z4);
        ec.e eVarW = o.w(z4);
        ec.e eVarM = o.m();
        if (I.b(Global.getApplication())) {
            eVarH = ec.e.a(eVarH);
            eVarW = ec.e.a(eVarW);
        }
        com.android.camera.data.data.j.a0();
        ec.b bVar = new ec.b(zR0);
        bVar.f21664c = !I.b(Global.getContext());
        bVar.d = zN0 ? o.g() : "";
        bVar.e = eVarH;
        bVar.f21665f = eVarW;
        bVar.f21666g = eVarM;
        return bVar;
    }

    @Override // Zc.g
    public final void O(Image image) {
        Yc.b bVar = this.f10581f;
        if (bVar == null || this.f10579a == null) {
            Log.e("MIMOJI_PhotoState", "onPreviewFrame: control is null", new Object[0]);
            return;
        }
        int iO = bVar.O(image);
        if (this.f10583h == iO) {
            return;
        }
        this.f10583h = iO;
        this.f10582g.post(new X1(this, iO, 3));
    }

    @Override // Zc.g
    public final void P() {
        Log.d("MIMOJI_PhotoState", "onCaptureImage: ", new Object[0]);
        ActivityBase activityBase = this.b;
        if (activityBase == null || !((Camera) activityBase).Zi() || this.f10581f == null) {
            Log.e("MIMOJI_PhotoState", "onCaptureImage:is currentModule alive or control is null", new Object[0]);
            return;
        }
        this.d = true;
        String strH = com.android.camera.data.data.j.h(activityBase.Zh());
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "M_funArMimoji2_";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.b(new C2238b());
        iVar.a(new C2237a(strH, false));
        iVar.d();
    }

    /* JADX WARN: Type inference failed for: r2v18, types: [byte[], java.io.Serializable] */
    @Override // Zc.g
    public final boolean a(Rect rect, int i10, int i11, boolean z4, boolean z7) {
        v vVar;
        Yc.b bVar = this.f10581f;
        if (bVar == null || this.b == null || (vVar = this.f10580c) == null) {
            Log.e("MIMOJI_PhotoState", "onDrawFrame: control is null", new Object[0]);
            return false;
        }
        int[] iArr = this.e;
        boolean zMh = bVar.Mh(rect, i10, i11, z4, iArr, z7, this.d);
        if (z4 || !zMh || !vVar.b) {
            return zMh;
        }
        if (!this.d) {
            return true;
        }
        this.d = false;
        int i12 = C3294f.f28100f - rect.bottom;
        h hVar = this.f10579a;
        hVar.n().a(rect.height(), rect.height() + i12);
        C1182b c1182bN = hVar.n();
        MIGL.glBindFramebuffer(c1182bN.f10846f[0]);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, c1182bN.f10847g[0], 0);
        this.f10581f.Mh(rect, i10, i11, false, iArr, z7, true);
        C2268b.c().b(0);
        Rect rect2 = new Rect(rect.left & (-2), rect.top & (-2), rect.right & (-2), rect.bottom & (-2));
        boolean z10 = C3593b.f29847h;
        int i13 = !C3593b.C0436b.f29857a.o0() ? C3294f.f28100f - rect2.bottom : 0;
        int iHeight = rect2.height();
        int i14 = rect2.right;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i14 * iHeight * 4);
        GLES20.glFinish();
        GLES20.glReadPixels(0, i13, i14, iHeight, 6408, 5121, byteBufferAllocate);
        ?? Array = byteBufferAllocate.array();
        C1182b c1182bN2 = hVar.n();
        c1182bN2.getClass();
        MIGL.glBindFramebuffer(0);
        c1182bN2.b();
        hVar.d.execute(new q2(2, Array, this, rect2));
        return true;
    }

    @Override // Zc.g
    public final void b() {
        this.f10581f = Yc.b.a();
        this.f10583h = 0;
    }

    public final v9.f d() {
        v9.f fVar = new v9.f();
        h hVar = this.f10579a;
        fVar.b(hVar.f10571j && o.J());
        fVar.f(hVar.f10571j);
        fVar.f29209f = false;
        fVar.c("off");
        fVar.e(32779);
        fVar.a();
        return fVar;
    }

    @Override // Zc.g
    @JacocoForceIgnore
    public final void g0(int i10) {
        Log.d("MIMOJI_PhotoState", "onModeStateBack: ", new Object[0]);
    }
}
