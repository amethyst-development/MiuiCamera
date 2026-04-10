package Zc;

import A.J2;
import A.O1;
import A.RunnableC0567h0;
import A.S;
import Ge.a;
import Ib.i;
import S3.g;
import Tc.t;
import Tc.v;
import V3.InterfaceC1064d;
import V3.InterfaceC1088p;
import V3.InterfaceC1106y0;
import Xb.C1115e;
import ae.C1182b;
import android.content.ContentValues;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.media.Image;
import android.net.Uri;
import android.opengl.EGLContext;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.android.camera.ActivityBase;
import com.android.camera.Camera;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.J;
import com.android.camera.module.LongExposureModule;
import com.android.camera.module.video.D;
import com.faceunity.pta_helper.gles.ProgramTexture2d;
import com.faceunity.pta_helper.gles.core.GlUtil;
import com.google.android.exoplayer2.util.MimeTypes;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.gl.MIGL;
import com.xiaomi.mimoji.common.module.MimojiVideoModule;
import dd.C2237a;
import dd.C2238b;
import dd.C2239c;
import ed.C2267a;
import fd.C2589a;
import j4.C2792a;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.Optional;
import l4.C;
import o5.C3090f;
import s0.C3294f;
import u3.C3407c;
import w7.C3593b;

/* JADX INFO: loaded from: classes6.dex */
public final class n implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ActivityBase f10588a;
    public final h d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C3407c f10590f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10591g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f10592h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f10593i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public m f10594j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f10595k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public a f10598n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f10600p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Yc.b f10601q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f10603s;
    public final Q0.e b = new Q0.e();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Q0.j f10589c = new Q0.j();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float[] f10596l = new float[16];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float[] f10597m = new float[16];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int[] f10599o = new int[2];

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Handler f10602r = new Handler(Looper.getMainLooper());
    public final v e = (v) Z.a.d().a(v.class);

    public class a implements C3407c.a {
        public a() {
        }

        @Override // u3.e.a
        public final void a(u3.e eVar, boolean z4) {
            Log.v("MIMOJI_VideoState", "onStopped: encoder=" + z4);
            if (!z4) {
                n.this.d.Bb(0);
                return;
            }
            n nVar = n.this;
            nVar.getClass();
            Log.d("MIMOJI_VideoState", "onRecordStopped: ", new Object[0]);
            nVar.d.Bb(0);
            Optional<InterfaceC1088p> optionalImpl = InterfaceC1088p.impl();
            if (nVar.e.f()) {
                InterfaceC1106y0 interfaceC1106y0 = (InterfaceC1106y0) g.a.f8386a.c(InterfaceC1106y0.class);
                if (interfaceC1106y0 != null) {
                    interfaceC1106y0.H6(nVar.f10595k, t.f8596l);
                    return;
                } else {
                    Log.e("MIMOJI_VideoState", "gifEditor is null : ", new Object[0]);
                    Bg.l.u(CameraSchedulers.sMainThreadScheduler, new RunnableC0567h0(optionalImpl, 15));
                    return;
                }
            }
            if (nVar.f10591g == 0) {
                Yc.g gVarA = Yc.g.a();
                if (gVarA != null) {
                    nVar.d.Bb(4);
                    gVarA.s7(nVar.f10591g, t.f8592h);
                    return;
                }
                return;
            }
            String str = t.f8592h;
            File file = new File(str);
            if (!file.exists() || file.length() == 0) {
                Xb.t.b(str);
                Log.e("MIMOJI_VideoState", "video file empty: ", new Object[0]);
                return;
            }
            try {
                String strB = t.b("MIMOJI", "mp4");
                String str2 = C.f23452f + File.separator + strB;
                Uri uriA = q4.d.a(str, str2, strB, nVar.f10588a, 0);
                ActivityBase activityBase = nVar.f10588a;
                if (activityBase != null) {
                    J j10 = activityBase.Si().f18266i;
                    if (j10 instanceof MimojiVideoModule) {
                        ((MimojiVideoModule) j10).startSaveToLocal(str2, uriA);
                    }
                }
            } catch (Exception e) {
                Log.e("MIMOJI_VideoState", S.h(e, new StringBuilder("saveVideoDirect: exception")), new Object[0]);
            }
            Xb.t.b(t.f8591g);
            Bg.l.u(CameraSchedulers.sMainThreadScheduler, new O1(optionalImpl, 13));
        }
    }

    public n(h hVar) {
        this.d = hVar;
        this.f10588a = hVar.f10573l.get();
    }

    @Override // Zc.g
    public final void J(int i10) {
        InterfaceC1064d interfaceC1064dA;
        v vVar = this.e;
        if (vVar.f8606g == 3) {
            Log.e("MIMOJI_VideoState", "repeat call stopRecording: ", new Object[0]);
            return;
        }
        Log.d("MIMOJI_VideoState", "stop record...", new Object[0]);
        this.d.Bb(3);
        this.f10591g = i10;
        if (i10 != 0 && vVar.f() && (interfaceC1064dA = InterfaceC1064d.a()) != null) {
            interfaceC1064dA.Rf();
        }
        m mVar = this.f10594j;
        if (mVar != null) {
            mVar.cancel();
        }
        Yc.d dVarA = Yc.d.a();
        if (dVarA != null) {
            dVarA.Z1(this.f10595k);
        }
        C3407c c3407c = this.f10590f;
        if (c3407c != null) {
            c3407c.i(this.f10593i);
        }
    }

    @Override // Zc.g
    public final void O(Image image) {
        Yc.b bVar = this.f10601q;
        if (bVar == null || this.d == null) {
            Log.e("MIMOJI_VideoState", "onPreviewFrame: control is null", new Object[0]);
            return;
        }
        int iO = bVar.O(image);
        if (this.f10603s == iO) {
            return;
        }
        this.f10603s = iO;
        this.f10602r.post(new M2.a(this, iO, 3));
    }

    @Override // Zc.g
    public final boolean a(Rect rect, int i10, int i11, boolean z4, boolean z7) {
        ActivityBase activityBase;
        Rect rect2;
        boolean z10;
        Yc.b bVar = this.f10601q;
        if (bVar == null || (activityBase = this.f10588a) == null) {
            Log.e("MIMOJI_VideoState", "onDrawFrame: control is null", new Object[0]);
            return false;
        }
        boolean zMh = bVar.Mh(rect, i10, i11, z4, this.f10599o, z7, false);
        if (z4) {
            return zMh;
        }
        final int iWidth = rect.width();
        final int iHeight = rect.height();
        v vVar = this.e;
        int i12 = vVar.f8606g;
        float[] fArr = this.f10597m;
        h hVar = this.d;
        if (i12 != 2 || this.f10590f == null) {
            rect2 = rect;
            z10 = true;
        } else {
            C3090f c3090f = activityBase.f11988k0;
            J2 j22 = c3090f.f27126j;
            int iWidth2 = j22.e.width();
            int iHeight2 = vVar.f() ? j22.b : j22.e.height();
            float[] fArrB = C2267a.b(iWidth, iHeight, iWidth2, iHeight2);
            float[] fArrA = C2267a.a(iWidth, iHeight, iWidth2, iHeight2);
            int[] iArr = this.f10599o;
            int i13 = iArr[1];
            Q0.j jVar = this.f10589c;
            if (i13 != -1) {
                C1182b c1182bN = hVar.n();
                boolean z11 = hVar.f10571j;
                c1182bN.a(iWidth, iHeight);
                int[] iArr2 = c1182bN.d;
                GLES20.glGetIntegerv(36006, iArr2, 0);
                int[] iArr3 = c1182bN.f10845c;
                GLES20.glGetIntegerv(2978, iArr3, 0);
                MIGL.glBindFramebuffer(c1182bN.f10846f[0]);
                GLES20.glViewport(0, 0, iWidth, iHeight);
                if (c1182bN.f10844a == null) {
                    c1182bN.f10844a = new Td.c();
                }
                c1182bN.f10844a.d(iArr[0], z11 ? C2267a.f21677a : C2267a.b, GlUtil.IDENTITY_MATRIX);
                GLES20.glViewport(iWidth / 2, 0, iWidth, iHeight);
                if (c1182bN.b == null) {
                    c1182bN.b = new ProgramTexture2d();
                }
                c1182bN.b.drawFrame(iArr[1], C2267a.f21678c, fArrA);
                MIGL.glBindFramebuffer(iArr2[0]);
                GLES20.glViewport(iArr3[0], iArr3[1], iArr3[2], iArr3[3]);
                int i14 = c1182bN.f10847g[0];
                float[] fArr2 = Ud.a.f8791a;
                this.f10589c.a(i14, fArr2, fArr2, 0, 0);
                z10 = true;
                this.f10590f.d(jVar, true);
            } else {
                z10 = true;
                int i15 = iArr[0];
                if (i15 != -1) {
                    jVar.a(i15, fArrB, fArrA, iWidth, iHeight);
                    C1182b c1182bN2 = hVar.n();
                    c1182bN2.getClass();
                    c1182bN2.a(jVar.b, jVar.f7963c);
                    int[] iArr4 = c1182bN2.d;
                    GLES20.glGetIntegerv(36006, iArr4, 0);
                    int[] iArr5 = c1182bN2.f10845c;
                    GLES20.glGetIntegerv(2978, iArr5, 0);
                    MIGL.glBindFramebuffer(c1182bN2.f10846f[0]);
                    GLES20.glViewport(0, 0, jVar.b, jVar.f7963c);
                    if (c1182bN2.e == null) {
                        c1182bN2.e = new C2589a(null);
                    }
                    c1182bN2.e.draw(jVar);
                    MIGL.glBindFramebuffer(iArr4[0]);
                    GLES20.glViewport(iArr5[0], iArr5[1], iArr5[2], iArr5[3]);
                    int i16 = c1182bN2.f10847g[0];
                    float[] fArr3 = Ud.a.f8791a;
                    this.f10589c.a(i16, fArr3, fArr3, 0, 0);
                    this.f10590f.d(jVar, true);
                } else {
                    activityBase.getSurfaceTexture().b(fArr);
                    float[] fArr4 = this.f10596l;
                    Matrix.setIdentityM(fArr4, 0);
                    C2267a.c(fArr4, iWidth, iHeight, iWidth2, iHeight2);
                    float[] fArr5 = this.f10596l;
                    float[] fArr6 = this.f10597m;
                    Matrix.multiplyMM(fArr6, 0, fArr5, 0, fArr6, 0);
                    Q0.e eVar = this.b;
                    rect2 = rect;
                    eVar.a(c3090f.h(), fArr, rect2);
                    this.f10590f.e(eVar);
                }
            }
            rect2 = rect;
        }
        if (this.f10592h) {
            this.f10592h = false;
            hVar.n().a(iHeight, (C3294f.f28100f - rect2.bottom) + iHeight);
            C1182b c1182bN3 = hVar.n();
            MIGL.glBindFramebuffer(c1182bN3.f10846f[0]);
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, c1182bN3.f10847g[0], 0);
            this.f10601q.Mh(rect, i10, i11, false, this.f10599o, z7, false);
            Camera camera = (Camera) activityBase;
            boolean z12 = C3593b.f29847h;
            int i17 = !C3593b.C0436b.f29857a.o0() ? C3294f.f28100f - rect2.bottom : 0;
            int iHeight3 = rect.height();
            int i18 = rect2.right;
            camera.getSurfaceTexture().b(fArr);
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i18 * iHeight3 * 4);
            GLES20.glReadPixels(0, i17, i18, iHeight3, 6408, 5121, byteBufferAllocate);
            final byte[] bArrArray = byteBufferAllocate.array();
            C1182b c1182bN4 = hVar.n();
            c1182bN4.getClass();
            MIGL.glBindFramebuffer(0);
            c1182bN4.b();
            hVar.d.execute(new Runnable() { // from class: Zc.k
                @Override // java.lang.Runnable
                public final void run() {
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iWidth, iHeight, Bitmap.Config.ARGB_8888);
                    bitmapCreateBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(bArrArray));
                    Bitmap bitmapN = C1115e.n(bitmapCreateBitmap, 180, 0.0f, true, false, false, 58);
                    Yc.d dVarA = Yc.d.a();
                    if (dVarA != null) {
                        dVarA.w0(bitmapN);
                    }
                }
            });
        }
        return z10;
    }

    @Override // Zc.g
    public final void b() {
        this.f10601q = Yc.b.a();
        this.d.Bb(0);
        this.f10603s = 0;
    }

    @Override // Zc.g
    public final void e() {
        v vVar;
        int i10;
        ContentValues contentValuesE;
        Log.d("MIMOJI_VideoState", "start record...", new Object[0]);
        ActivityBase activityBase = this.f10588a;
        if (activityBase == null || (i10 = (vVar = this.e).f8606g) == 3 || i10 == 2) {
            Log.e("MIMOJI_VideoState", "startRecording: control is null or error state", new Object[0]);
            return;
        }
        this.f10591g = 0;
        if (this.f10590f == null) {
            this.f10590f = new C3407c();
        }
        if (this.f10598n == null) {
            this.f10598n = new a();
        }
        String str = com.android.camera.data.data.h.S() == 5 ? MimeTypes.VIDEO_H265 : MimeTypes.VIDEO_H264;
        boolean zF = vVar.f();
        h hVar = this.d;
        if (zF) {
            String str2 = t.f8595k;
            Xb.t.b(str2);
            Xb.t.j(str2);
            contentValuesE = D.e(LongExposureModule.NEXT_UPDATE_DELAY, LongExposureModule.NEXT_UPDATE_DELAY, t.f8596l);
        } else {
            String str3 = t.f8591g;
            Xb.t.b(str3);
            Xb.t.j(str3);
            int height = (int) (((double) hVar.f10572k.getHeight()) / 1.5d);
            int width = (int) (((double) hVar.f10572k.getWidth()) / 1.5d);
            if (height % 2 != 0) {
                height++;
            }
            if (width % 2 != 0) {
                width++;
            }
            contentValuesE = D.e(height, width, t.f8592h);
        }
        ContentValues contentValues = contentValuesE;
        C3407c c3407c = this.f10590f;
        int i11 = vVar.f8612m;
        EGLContext eGLContext = activityBase.f11988k0.f27132p.f1146h;
        a.C0042a c0042a = Ge.a.f3097a;
        boolean zB = c3407c.b(contentValues, i11, eGLContext, c0042a, c0042a, str, this.f10598n, !vVar.f(), 1.0f);
        m mVar = this.f10594j;
        if (mVar != null) {
            this.f10595k = 0L;
            mVar.cancel();
        }
        if (vVar.f()) {
            this.f10600p = 5000;
        } else {
            this.f10600p = 15000;
        }
        m mVar2 = new m(this, ((long) this.f10600p) + 900);
        this.f10594j = mVar2;
        mVar2.start();
        boolean zG0 = com.android.camera.data.data.h.G0(activityBase.Zh());
        if (zB && this.f10590f.h(System.currentTimeMillis(), zG0)) {
            String strH = com.android.camera.data.data.j.h(activityBase.Zh());
            boolean zB2 = C2792a.b();
            if (this.f10601q != null) {
                Ib.i iVarA = i.a.a("M_funArMimoji2_");
                iVarA.b(new C2239c());
                iVarA.d();
                Ib.i iVarA2 = i.a.a("M_funArMimoji2_");
                iVarA2.b(new C2238b());
                iVarA2.a(new C2237a(strH, zB2));
                iVarA2.d();
            }
            hVar.Bb(2);
            this.f10592h = true;
            this.f10593i = SystemClock.uptimeMillis();
        }
    }

    @Override // Zc.g
    @JacocoForceIgnore
    public final void g0(int i10) {
        Log.d("MIMOJI_VideoState", "onModeStateBack: ", new Object[0]);
    }
}
