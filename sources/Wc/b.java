package Wc;

import A.B2;
import A.C0589l2;
import A.C0644w3;
import A.N2;
import A.O;
import A.S3;
import Bg.l;
import S3.g;
import Tc.t;
import Tc.v;
import V1.A;
import V3.E0;
import Yc.d;
import Yc.g;
import android.text.TextUtils;
import android.view.Surface;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.ui.TextureVideoView;
import com.xiaomi.Video2GifEditer.MediaProcess;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.mimoji.common.bean.MimojiItem;
import com.xiaomi.mimoji.common.bean.MimojiTimbreItem;
import java.io.File;
import java.util.HashMap;
import l4.C;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements g {
    public TextureVideoView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f9894c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9895f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f9896g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile C0132b f9899j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public volatile a f9900k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public HashMap f9901l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f9902m;
    public int d = 1920;
    public int e = 1080;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f9897h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile boolean f9898i = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f9893a = (v) Z.a.d().a(v.class);

    public class a implements MediaProcess.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9903a;

        public a() {
        }

        @Override // com.xiaomi.Video2GifEditer.MediaProcess.Callback
        public final void OnConvertProgress(int i10) {
            if (i10 == 100) {
                String str = t.f8593i;
                int i11 = this.f9903a;
                b bVar = b.this;
                bVar.n(i11, str);
                Log.d("MIMOJI_MimojiVideoEditorImpl", A.c(System.currentTimeMillis() - bVar.f9902m, "mimoji void combineVideoAudio[savePath] time  "), new Object[0]);
            }
            Log.d("MIMOJI_MimojiVideoEditorImpl", C0644w3.i("progress value: ", i10), new Object[0]);
        }
    }

    /* JADX INFO: renamed from: Wc.b$b, reason: collision with other inner class name */
    @JacocoForceIgnore
    public class C0132b implements TextureVideoView.d {
        public C0132b() {
        }

        @Override // com.android.camera.ui.TextureVideoView.d
        public final void a(int i10, int i11) {
            b bVar = b.this;
            if (bVar.b == null) {
                Log.d("MIMOJI_MimojiVideoEditorImpl", B2.e(i10, i11, "mimoji boolean onInfo[mp, what, extra] ", "  "), new Object[0]);
                bVar.m();
                return;
            }
            Log.d("MIMOJI_MimojiVideoEditorImpl", B2.e(i10, i11, "mimoji boolean onInfo[mp, what, extra] delay ", "  "), new Object[0]);
            if (Hg.g.r(bVar.b)) {
                bVar.b.postDelayed(new c(0), 200L);
            } else {
                bVar.m();
            }
        }

        @Override // com.android.camera.ui.TextureVideoView.d
        public final void b() {
            Log.d("MIMOJI_MimojiVideoEditorImpl", "onSurfaceTextureDestroyed: ", new Object[0]);
        }

        @Override // com.android.camera.ui.TextureVideoView.d
        public final void d(Surface surface) {
            Log.d("MIMOJI_MimojiVideoEditorImpl", "mimoji void onSurfaceReady[surface]", new Object[0]);
            b bVar = b.this;
            if (bVar.f9896g) {
                bVar.B(surface);
            }
        }

        @Override // com.android.camera.ui.TextureVideoView.d
        public final void f(int i10) {
            Log.d("MIMOJI_MimojiVideoEditorImpl", C0644w3.i("mimoji void onBufferingUpdate[mp, percent]", i10), new Object[0]);
        }

        @Override // com.android.camera.ui.TextureVideoView.d
        public final void g() {
            Log.d("MIMOJI_MimojiVideoEditorImpl", "mimoji void onCompletion[mp]", new Object[0]);
        }

        @Override // com.android.camera.ui.TextureVideoView.d
        public final void h() {
            Log.d("MIMOJI_MimojiVideoEditorImpl", "mimoji void onVideoSizeChanged[mp, width, height]", new Object[0]);
        }

        @Override // com.android.camera.ui.TextureVideoView.d
        public final void onError(int i10, int i11) {
            Log.e("MIMOJI_MimojiVideoEditorImpl", B2.e(i10, i11, "mimoji boolean onError[mp, what, extra]", "  "), new Object[0]);
        }

        @Override // com.android.camera.ui.TextureVideoView.d
        public final void onPrepared() {
            Log.d("MIMOJI_MimojiVideoEditorImpl", "mimoji void onPrepared[mp]", new Object[0]);
            Hg.g.F(b.this.b, true, false);
        }
    }

    static {
        try {
            System.loadLibrary("c++_shared");
            System.loadLibrary("ffmpeg");
            System.loadLibrary("mimoji_tracking");
            System.loadLibrary("mimoji_soundsupport");
            System.loadLibrary("mimoji_video2gif");
        } catch (UnsatisfiedLinkError e) {
            Log.e("MIMOJI_MimojiVideoEditorImpl", "can't loadLibrary, " + e.getMessage(), new Object[0]);
            E0.impl().ifPresent(new Wc.a(0));
        }
    }

    @Override // Yc.g
    public final boolean A7() {
        return Hg.g.r(this.b) && !this.f9897h;
    }

    public final void B(Surface surface) {
        Log.d("MIMOJI_MimojiVideoEditorImpl", "mimoji void startPlay[surface]", new Object[0]);
        if (!Hg.g.r(this.b) || surface == null || this.f9898i) {
            s();
            return;
        }
        this.f9896g = false;
        int i10 = this.f9895f;
        if (i10 == 0 || i10 == 180) {
            this.b.setScaleType(3);
            this.b.setRotation(this.f9895f);
        } else {
            this.b.setScaleType(6);
            this.b.setRotateDegrees(90);
            this.b.setRotation(this.f9895f == 270 ? 0.0f : 180.0f);
        }
        this.b.setLoop(true);
        this.b.setClearSurface(false);
        this.b.setVideoPath(this.f9894c);
        this.b.h(this.d, this.e);
        this.b.i();
    }

    @Override // Yc.g
    public final void Jg() {
        v vVar = this.f9893a;
        if (vVar.f8606g == 4) {
            vVar.h(0);
            Log.d("MIMOJI_MimojiVideoEditorImpl", "mimoji void onDestory[]", new Object[0]);
        }
        Xf(false);
        s();
    }

    @Override // Yc.g
    public final void O6() {
        if (t.a(t.f8592h)) {
            Xf(true);
            l.u(CameraSchedulers.sCameraWorkScheduler, new S3(this, 16));
        }
    }

    @Override // Yc.g
    public final boolean Se() {
        return this.f9897h;
    }

    @Override // Yc.g
    public final void Xf(boolean z4) {
        Log.d("MIMOJI_MimojiVideoEditorImpl", O.b("setComposing: ", z4), new Object[0]);
        this.f9897h = z4;
    }

    @Override // Yc.g
    public final void a2() {
        if (this.f9894c != null) {
            if (this.b.getPreviewSurface() != null) {
                B(this.b.getPreviewSurface());
            } else {
                this.f9896g = true;
                this.b.i();
            }
        }
    }

    @Override // Yc.g
    public final void aa(int i10, int i11, int i12) {
        this.f9895f = Math.max(0, i12);
        StringBuilder sbB = C0589l2.b(i10, i11, "setRecordParameter:  ", " | ", " | ");
        sbB.append(this.f9895f);
        Log.d("MIMOJI_MimojiVideoEditorImpl", sbB.toString(), new Object[0]);
        this.d = i10;
        this.e = i11;
    }

    @Override // Yc.g
    public final void jf(TextureVideoView textureVideoView, String str) {
        Log.v("MIMOJI_MimojiVideoEditorImpl", "mimoji videoeditor init videoUri " + str);
        this.f9896g = true;
        this.b = textureVideoView;
        this.f9894c = str;
        if (this.f9900k == null) {
            this.f9900k = new a();
        }
        if (this.f9899j == null) {
            this.f9899j = new C0132b();
        }
        this.b.setMediaPlayerCallback(this.f9899j);
        this.b.setIsNeedAudio(false);
    }

    @Override // Yc.g
    public final boolean k() {
        if (this.b == null) {
            return false;
        }
        Log.d("MIMOJI_MimojiVideoEditorImpl", "mimoji void pausePlay[]", new Object[0]);
        this.b.j();
        return true;
    }

    @JacocoForceIgnore
    public final synchronized void m() {
        try {
            Log.d("MIMOJI_MimojiVideoEditorImpl", "mimoji void onFail[]", new Object[0]);
            Xb.t.b(t.f8593i);
            d dVarA = d.a();
            if (dVarA != null) {
                dVarA.fg();
            } else {
                Log.e("MIMOJI_MimojiVideoEditorImpl", "mimoji void onFail null", new Object[0]);
            }
            Xf(false);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @JacocoForceIgnore
    public final synchronized void n(int i10, String str) {
        String str2;
        d dVarA = d.a();
        if (dVarA != null) {
            if (i10 == 0) {
                dVarA.N0(i10, str);
            } else {
                try {
                    if (str.contains("mimoji_normal") || str.contains("mimoji_deal")) {
                        String strB = t.b("MIMOJI", "mp4");
                        String str3 = C.f23452f + File.separator + strB;
                        q4.d.a(str, str3, strB, Global.getApplication(), 0);
                        str2 = str3;
                    } else {
                        str2 = null;
                    }
                    if (TextUtils.isEmpty(str2)) {
                        m();
                    } else {
                        dVarA.Y4(str2);
                    }
                } catch (Exception e) {
                    Log.e("MIMOJI_MimojiVideoEditorImpl", "mimoji void cnSuccess[savePath] Exception " + e.getMessage(), new Object[0]);
                    m();
                }
            }
            Xf(false);
        } else {
            Log.e("MIMOJI_MimojiVideoEditorImpl", "mimoji void cnSuccess[savePath] null", new Object[0]);
            m();
        }
    }

    @Override // S3.a
    public final void registerProtocol() {
        g.a.f8386a.a(Yc.g.class, this);
    }

    public final void s() {
        this.f9898i = true;
        synchronized (this) {
            try {
                if (t.a(null) && this.f9897h) {
                    MediaProcess.CancelGifConvert(null);
                }
                if (this.f9900k != null) {
                    this.f9900k = null;
                }
                TextureVideoView textureVideoView = this.b;
                if (textureVideoView != null) {
                    textureVideoView.j();
                    this.f9899j = null;
                    this.b.setMediaPlayerCallback(null);
                    this.b = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // Yc.g
    public final void s7(int i10, String str) {
        Log.d("MIMOJI_MimojiVideoEditorImpl", N2.g("mimoji void combineVideoAudio[savePath]", str), new Object[0]);
        this.f9902m = System.currentTimeMillis();
        Xf(true);
        if (i10 == 0) {
            this.f9898i = false;
        }
        synchronized (this) {
            try {
                if (this.f9900k == null) {
                    this.f9900k = new a();
                }
                MimojiItem mimojiItemA = ((v) Z.a.d().a(v.class)).a(3);
                if (mimojiItemA != null) {
                    Log.d("MIMOJI_MimojiVideoEditorImpl", "mimoji void startPlay[surface]  timbre start", new Object[0]);
                    if (this.f9901l == null) {
                        this.f9901l = new HashMap();
                    }
                    this.f9901l.put("mode", ((MimojiTimbreItem) mimojiItemA).f19368a + "");
                    MediaProcess.AddVoiceChangeFilter(this.f9901l);
                    this.f9900k.f9903a = i10;
                    MediaProcess.Convert(str, 2000L, t.f8593i, true, 30, 1500, 0L, 0L, 1.0f, this.f9900k);
                } else {
                    n(i10, t.f8592h);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // Yc.g
    public final void uf() {
        TextureVideoView textureVideoView = this.b;
        if (textureVideoView == null || textureVideoView.c()) {
            return;
        }
        Log.d("MIMOJI_MimojiVideoEditorImpl", "mimoji void resumePlay[]", new Object[0]);
        this.b.f16651m.obtainMessage(1, "fromResume").sendToTarget();
    }

    @Override // S3.a
    public final void unRegisterProtocol() {
        g.a.f8386a.b(Yc.g.class, this);
        s();
    }
}
