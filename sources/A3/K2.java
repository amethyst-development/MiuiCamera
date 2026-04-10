package A3;

import A.C0644w3;
import A.N2;
import A.S2;
import Xb.C1115e;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.android.camera.ActivityBase;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.faceunity.toolbox.media.FUMediaConstants;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.gl.MIGL;
import com.xiaomi.gl.MIGLUtil;
import com.xiaomi.microfilm.vlogpro.mode.VlogProModule;
import com.xiaomi.microfilm.vlogpro.vp.VPItem;
import com.xiaomi.microfilm.vlogpro.vp.a;
import com.xiaomi.milab.videosdk.XmsAudioTrack;
import com.xiaomi.milab.videosdk.XmsContext;
import com.xiaomi.milab.videosdk.XmsTimeline;
import com.xiaomi.milab.videosdk.XmsVideoClip;
import com.xiaomi.milab.videosdk.XmsVideoTrack;
import com.xiaomi.milab.videosdk.interfaces.ExportCallback;
import io.reactivex.Single;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.io.File;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.TreeMap;
import java.util.concurrent.locks.ReentrantLock;
import o5.C3090f;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class K2 implements S2, SurfaceTexture.OnFrameAvailableListener {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public float[] f516V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final boolean f517W;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public G2 f518Y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<ActivityBase> f520a;
    public boolean b;
    public final C3090f d;
    public SurfaceTexture e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public t2 f524f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f525g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public XmsTimeline f526h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public XmsVideoTrack f527i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public XmsAudioTrack f528j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public XmsVideoClip f529k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public VPItem f530l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f532n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f533o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f534p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f535q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f536r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f537s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f538t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f539u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f540w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f541x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f542y;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f523c = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f531m = -1;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public volatile int f519Z = 0;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final ReentrantLock f521a0 = new ReentrantLock();

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final a f522b0 = new a();

    public class a implements ExportCallback {
        public a() {
        }

        @Override // com.xiaomi.milab.videosdk.interfaces.ExportCallback
        @JacocoForceIgnore
        public final void onExportCancel() {
            Log.d("VlogProRecorder", "onExportCancel", new Object[0]);
        }

        @Override // com.xiaomi.milab.videosdk.interfaces.ExportCallback
        @JacocoForceIgnore
        public final void onExportFail() {
            Log.d("VlogProRecorder", "onExportFail", new Object[0]);
        }

        @Override // com.xiaomi.milab.videosdk.interfaces.ExportCallback
        public final void onExportProgress(int i10) {
            if (i10 > 100) {
                i10 = 100;
            }
            K2 k22 = K2.this;
            k22.f538t = i10;
            long j10 = k22.f537s;
            Log.d("VlogProRecorder", C0644w3.i("onExportProgress :", i10), new Object[0]);
        }

        @Override // com.xiaomi.milab.videosdk.interfaces.ExportCallback
        public final void onExportSuccess() {
            Log.d("VlogProRecorder", "onExportSuccess", new Object[0]);
            if (K2.this.f519Z == 3 || K2.this.f519Z == 4) {
                K2.this.g(5);
            }
        }
    }

    static {
        String str = X.g.f9968a;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public K2(WeakReference<ActivityBase> weakReference) {
        this.f520a = weakReference;
        ActivityBase activityBase = weakReference.get();
        if (activityBase != null) {
            this.d = activityBase.f11988k0;
            if (activityBase.getResources().getConfiguration().isScreenWideColorGamut()) {
                boolean z4 = C3593b.f29847h;
                boolean z7 = C3593b.C0436b.f29857a.e.k5();
                this.f517W = z7;
            }
        }
        Log.d("VlogProRecorder", "create VlogProRecorder, mNeedP3ColorSpace: " + this.f517W, new Object[0]);
    }

    public static void b(String str) {
        File file = new File(str);
        if (file.exists()) {
            Log.d("VlogProRecorder", "cancelRecording delete video : " + str + " success: " + file.delete(), new Object[0]);
        }
    }

    public final void c() {
        t2 t2Var = this.f524f;
        if (t2Var != null) {
            t2Var.getClass();
            Log.d("OESRenderer", "release", new Object[0]);
            t2Var.d = null;
            int[] iArr = t2Var.f816a;
            MIGL.glDeleteTextures(iArr, "OESRenderer");
            MIGLUtil.resetArray(iArr);
            MIGL.glDeleteProgram(t2Var.b, "OESRenderer");
            t2Var.b = 0;
            MIGL.glDeleteShader(t2Var.e, "OESRenderer");
            MIGL.glDeleteShader(t2Var.f818f, "OESRenderer");
            this.f524f = null;
            this.e.release();
            this.e = null;
        }
    }

    public final void d(int i10) {
        int iMax;
        int iMin;
        if (i10 == 90 || i10 == 270) {
            iMax = Math.max(this.f534p, this.f535q);
            iMin = Math.min(this.f532n, this.f533o);
        } else {
            iMax = Math.min(this.f534p, this.f535q);
            iMin = Math.max(this.f534p, this.f535q);
        }
        this.f534p = iMax;
        this.f535q = iMin;
        if (!C3290b.U()) {
            i10 = 0;
        }
        this.f536r = i10;
        Log.d("VlogProRecorder", "resetVideoSize size " + this.f534p + "x" + this.f535q, new Object[0]);
    }

    public final void f(int i10) {
        ActivityBase activityBase = this.f520a.get();
        if (activityBase != null) {
            activityBase.f11988k0.t(new J2(this, i10, 0));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0132  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(int i10) {
        String str;
        if (i10 != this.f519Z) {
            StringBuilder sb2 = new StringBuilder("live state change from ");
            String str2 = "IDLE";
            switch (this.f519Z) {
                case 0:
                    str = "IDLE";
                    break;
                case 1:
                    str = "PENDING_PREVIEWING";
                    break;
                case 2:
                    str = "PREVIEWING";
                    break;
                case 3:
                    str = "RECORDING";
                    break;
                case 4:
                    str = "RECORDING_PAUSED";
                    break;
                case 5:
                    str = "PENDING_RECORDING_DONE";
                    break;
                case 6:
                    str = "RECORDING_DONE";
                    break;
                case 7:
                    str = "RECORDING_ERROR";
                    break;
                default:
                    str = "UNKNOWN";
                    break;
            }
            sb2.append(str);
            sb2.append(" to ");
            switch (i10) {
                case 0:
                    break;
                case 1:
                    str2 = "PENDING_PREVIEWING";
                    break;
                case 2:
                    str2 = "PREVIEWING";
                    break;
                case 3:
                    str2 = "RECORDING";
                    break;
                case 4:
                    str2 = "RECORDING_PAUSED";
                    break;
                case 5:
                    str2 = "PENDING_RECORDING_DONE";
                    break;
                case 6:
                    str2 = "RECORDING_DONE";
                    break;
                case 7:
                    str2 = "RECORDING_ERROR";
                    break;
                default:
                    str2 = "UNKNOWN";
                    break;
            }
            sb2.append(str2);
            Log.d("VlogProRecorder", sb2.toString(), new Object[0]);
            this.f519Z = i10;
            final G2 g2 = this.f518Y;
            if (g2 != null) {
                int i11 = this.f519Z;
                g2.f479j = i11;
                if (i11 == 1) {
                    com.xiaomi.microfilm.vlogpro.vp.a aVar = g2.f477h;
                    if (aVar != null) {
                        int iE = aVar.e();
                        ArrayList arrayList = g2.f476g.f19139j;
                        if (iE != (arrayList != null ? arrayList.size() : 0)) {
                            g2.Z(g2.f477h.f19178f);
                        }
                    }
                    g2.f474c.post(new C2(g2, 0));
                    return;
                }
                if (i11 != 5) {
                    return;
                }
                final String str3 = g2.e;
                if (g2.f477h == null) {
                    return;
                }
                Log.d("VlogProConfigChangeImpl", N2.g("onRecordingFinished videoPath: ", str3), new Object[0]);
                if (g2.f480k == null) {
                    g2.f480k = V3.s1.a();
                }
                if (!TextUtils.isEmpty(str3)) {
                    g2.f483n = true;
                    final int i12 = g2.f477h.f19178f;
                    final String str4 = g2.f477h.f19177c + "/" + i12 + "_thumb_" + System.currentTimeMillis() + FUMediaConstants.IMAGE_FORMAT_JPG;
                    com.xiaomi.microfilm.vlogpro.vp.a aVar2 = g2.f477h;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(aVar2.f19177c);
                    final String strH = A.W.h(sb3, File.separator, "raw_info");
                    final String strG = g2.f477h.g();
                    Single.just(str3).observeOn(CameraSchedulers.sCameraSetupScheduler).map(new D2(g2, 0)).map(new Function() { // from class: A3.E2
                        @Override // io.reactivex.functions.Function
                        public final Object apply(Object obj) {
                            G2 g22 = g2;
                            g22.getClass();
                            Bitmap bitmap = (Bitmap) ((E3.i) obj).get();
                            if (bitmap == null) {
                                return Boolean.FALSE;
                            }
                            C1115e.k(bitmap, str4);
                            File file = new File(strH);
                            if (!file.exists() || file.length() < 20) {
                                Xb.t.o(file, g22.f476g.f19145p);
                            }
                            File file2 = new File(strG);
                            if (!file2.exists()) {
                                Xb.t.o(file2, g22.f476g.f19133a);
                            }
                            com.xiaomi.microfilm.vlogpro.vp.a aVar3 = g22.f477h;
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(aVar3.f19177c);
                            File file3 = new File(A.W.h(sb4, File.separator, "video_orientation"));
                            if (!file3.exists()) {
                                Xb.t.o(file3, String.valueOf(C3294f.f(g22.f473a)));
                            }
                            aVar3.f19181i = -1;
                            return Boolean.TRUE;
                        }
                    }).observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(new Consumer() { // from class: A3.F2
                        @Override // io.reactivex.functions.Consumer
                        public final void accept(Object obj) {
                            G2 g22 = g2;
                            g22.getClass();
                            String str5 = str3;
                            boolean zExists = new File(str5).exists();
                            Log.d("VlogProConfigChangeImpl", "create bitmap success: " + ((Boolean) obj) + ", video file exists: " + zExists, new Object[0]);
                            if (zExists) {
                                com.xiaomi.microfilm.vlogpro.vp.a aVar3 = g22.f477h;
                                int i13 = i12;
                                aVar3.b(i13);
                                TreeMap<Integer, a.b> treeMapD = aVar3.d();
                                Integer numValueOf = Integer.valueOf(i13 + 1);
                                a.b bVar = new a.b();
                                bVar.f19183a = str5;
                                bVar.b = str4;
                                treeMapD.put(numValueOf, bVar);
                            }
                            g22.f483n = false;
                            g22.f480k.z0(g22.f477h);
                        }
                    });
                }
                com.android.camera.module.J j10 = g2.f473a.Si().f18266i;
                if (j10.getModuleIndex() == 219) {
                    ((VlogProModule) j10).stopVideoRecording(false);
                }
            }
        }
    }

    @Override // A.S2
    public final int getProcessorType() {
        return 2;
    }

    public final void h() {
        if (this.f540w || this.f526h == null) {
            return;
        }
        Log.d("VlogProRecorder", "startSDKPreview", new Object[0]);
        this.f526h.startPreview();
        g(2);
        this.f540w = true;
    }

    public final void i() {
        if (!this.f540w || this.f526h == null) {
            return;
        }
        Log.d("VlogProRecorder", "stopSDKPreview", new Object[0]);
        g(0);
        this.f526h.stopPreview();
        this.f540w = false;
    }

    @Override // A.S2
    public final boolean isGamutMappingSupported(@NonNull Ge.a aVar, @NonNull Ge.a aVar2) {
        if (aVar == Ge.a.f3097a) {
            return aVar2 == Ge.a.b || aVar2 == Ge.a.f3098c;
        }
        return false;
    }

    @Override // A.S2
    public final boolean isNeedCopyPreviewFromExternal() {
        return true;
    }

    @Override // A.S2
    public final boolean isProcessorReady() {
        return this.b;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[GOTO]}, finally: {[GOTO, IGET, INVOKE] complete} */
    @Override // A.S2
    public final boolean onDrawFrame(Rect rect, int i10, int i11, boolean z4) {
        SurfaceTexture surfaceTexture;
        try {
            this.f521a0.lock();
            ActivityBase activityBase = this.f520a.get();
            if (this.b && (surfaceTexture = this.e) != null && activityBase != null && !surfaceTexture.isReleased() && rect != null && this.f530l != null) {
                if (this.f524f == null) {
                    XmsContext.getInstance().setContext(activityBase.getApplicationContext());
                    XmsContext.getInstance().attachPreviewGLThread();
                    t2 t2Var = new t2();
                    t2Var.f816a = new int[1];
                    t2Var.f823k = Ge.a.f3097a;
                    FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
                    t2Var.f817c = floatBufferAsFloatBuffer;
                    floatBufferAsFloatBuffer.put(new float[]{-1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f, -1.0f});
                    floatBufferAsFloatBuffer.position(0);
                    this.f524f = t2Var;
                    if (this.f517W) {
                        t2Var.f823k = Ge.a.f3098c;
                    }
                    t2Var.a();
                    t2 t2Var2 = this.f524f;
                    SurfaceTexture surfaceTexture2 = this.e;
                    t2Var2.getClass();
                    Log.d("OESRenderer", "registerSurfaceTexture : " + surfaceTexture2, new Object[0]);
                    surfaceTexture2.attachToGLContext(t2Var2.f816a[0]);
                    t2Var2.d = surfaceTexture2;
                    t2 t2Var3 = this.f524f;
                    SurfaceTexture surfaceTexture3 = t2Var3.d;
                    if (surfaceTexture3 != null && !surfaceTexture3.isReleased()) {
                        t2Var3.d.updateTexImage();
                    }
                }
                if (this.f516V != null && this.f526h == null) {
                    Log.d("VlogProRecorder", "createTimeline mSTMatrix: " + Arrays.toString(this.f516V), new Object[0]);
                    XmsTimeline xmsTimelineCreateTimeline = XmsContext.getInstance().createTimeline();
                    this.f526h = xmsTimelineCreateTimeline;
                    xmsTimelineCreateTimeline.setPreviewProfile(this.f532n, this.f533o, 30.0d);
                    XmsContext.getInstance().setPreviewRecordCallback(this.f522b0);
                    this.f527i = this.f526h.appendVideoTrack();
                    this.f528j = this.f526h.appendAudioTrack();
                    this.f529k = this.f527i.appendPreviewClip(this.f524f.f816a[0], this.f516V);
                    this.f528j.appendPreviewAudioClipWithFps(this.f530l.f19136g, 30.0d);
                    g(1);
                }
                if (this.f525g && this.f516V != null) {
                    Log.d("VlogProRecorder", "updatePreviewMatrix mSTMatrix: " + Arrays.toString(this.f516V), new Object[0]);
                    this.f529k.updatePreviewMatrix(this.f516V);
                    this.f525g = false;
                    int i12 = this.f538t;
                    g((i12 <= 0 || i12 >= 100) ? 2 : 4);
                }
                XmsTimeline xmsTimeline = this.f526h;
                if (xmsTimeline != null && !this.f525g) {
                    if (this.f540w && !z4) {
                        xmsTimeline.feedPreview(0, 0, 0, rect.width(), rect.height(), this.f519Z == 3, this.f517W);
                    } else if (z4) {
                        Ge.i.e(1, -1, this.f516V);
                        this.f524f.b(i10, i11, this.f516V);
                    } else {
                        this.f524f.b(rect.width(), rect.height(), this.f516V);
                    }
                    this.f521a0.unlock();
                    return true;
                }
                return true;
            }
            this.f521a0.unlock();
            return false;
        } finally {
            this.f521a0.unlock();
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        ActivityBase activityBase = this.f520a.get();
        if (this.e != surfaceTexture || activityBase == null) {
            return;
        }
        C3090f c3090f = this.d;
        if (!this.b) {
            this.b = true;
        }
        activityBase.f11988k0.t(new A.O1(this, 1));
        if (this.f516V == null && surfaceTexture.getTimestamp() != 0) {
            this.f516V = new float[16];
            Log.d("VlogProRecorder", "onFrameAvailable UpdateMatrix: " + this.f525g, new Object[0]);
            surfaceTexture.getTransformMatrix(this.f516V);
        }
        if (c3090f != null) {
            c3090f.f27126j.e();
            c3090f.requestRender();
            c3090f.f27126j.f();
        }
    }

    @Override // A.S2
    public final int skipFrameDrawnNum() {
        return 1;
    }
}
