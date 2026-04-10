package gd;

import A.C0644w3;
import A.N;
import A.O;
import A.Q;
import A.RunnableC0571i;
import A3.C2;
import Fc.k;
import S3.g;
import Tc.t;
import V3.InterfaceC1106y0;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import android.view.Surface;
import android.view.TextureView;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.exifinterface.media.ExifInterface;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.xiaomi.MediaRecord.SystemUtil;
import com.xiaomi.Video2GifEditer.EffectMediaPlayer;
import com.xiaomi.Video2GifEditer.EffectNotifier;
import com.xiaomi.Video2GifEditer.EffectType;
import com.xiaomi.Video2GifEditer.MediaEffect;
import com.xiaomi.Video2GifEditer.MediaEffectGraph;
import com.xiaomi.Video2GifEditer.MediaProcess;
import com.xiaomi.Video2GifEditer.PreViewStatus;
import com.xiaomi.Video2GifPlayer.enums.PlayerWorkingMode;
import com.xiaomi.mimoji.gif.GifEditLayout;
import ed.C2268b;
import java.util.HashMap;
import q4.C3179c;

/* JADX INFO: loaded from: classes6.dex */
public final class g implements TextureView.SurfaceTextureListener {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static volatile boolean f22238b0;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public HandlerThread f22239V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public Handler f22240W;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public long f22241Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public boolean f22242Z;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f22245c;
    public final Context d;
    public TextureView e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ImageView f22246f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ProgressBar f22247g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public GifEditLayout f22248h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Surface f22249i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public MediaEffectGraph f22250j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public EffectMediaPlayer f22251k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f22252l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f22253m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f22254n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f22255o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f22256p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f22257q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f22258r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f22259s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f22260t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f22261u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public String f22262w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f22263x;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f22243a = new a();
    public final b b = new b();

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f22244a0 = -1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Handler f22264y = new Handler(Looper.getMainLooper());

    public class a extends d {
        public a() {
        }

        @Override // com.xiaomi.Video2GifEditer.MediaProcess.Callback
        public final void OnConvertProgress(int i10) {
            if (i10 != 100) {
                Log.d("MIMOJI_GifMediaPlayer", C0644w3.i("OnConvertProgress[progressValue]  ", i10), new Object[0]);
                return;
            }
            InterfaceC1106y0 interfaceC1106y0 = (InterfaceC1106y0) g.a.f8386a.c(InterfaceC1106y0.class);
            g gVar = g.this;
            if (interfaceC1106y0 != null) {
                interfaceC1106y0.re(this.f22267a);
            } else {
                gVar.k(false);
            }
            Log.d("MIMOJI_GifMediaPlayer", Q.d(System.currentTimeMillis(), gVar.f22241Y, new StringBuilder("OnConvertProgress[progressValue] time : ")), new Object[0]);
        }
    }

    public class b implements EffectNotifier {
        public b() {
        }

        @Override // com.xiaomi.Video2GifEditer.EffectNotifier
        public final void OnHaveFace() {
            Log.d("MIMOJI_GifMediaPlayer", "OnHaveFace: ", new Object[0]);
        }

        @Override // com.xiaomi.Video2GifEditer.EffectNotifier
        public final void OnReadyNow() {
            Log.d("MIMOJI_GifMediaPlayer", "OnReadyNow[]", new Object[0]);
            g.this.f22264y.post(new h(this, 0));
        }

        @Override // com.xiaomi.Video2GifEditer.EffectNotifier
        @JacocoForceIgnore
        public final void OnReceiveFailed() {
            Log.d("MIMOJI_GifMediaPlayer", "OnReceiveFailed: ", new Object[0]);
        }

        @Override // com.xiaomi.Video2GifEditer.EffectNotifier
        @JacocoForceIgnore
        public final void OnReceiveFinish() {
        }
    }

    public static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f22266a;

        static {
            int[] iArr = new int[EffectType.values().length];
            f22266a = iArr;
            try {
                iArr[EffectType.ReverseFilter.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22266a[EffectType.VideoSegmentFilter.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f22266a[EffectType.SubtitleFilter.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f22266a[EffectType.SetptsExtFilter.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @JacocoForceIgnore
    public static abstract class d implements MediaProcess.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public C3179c f22267a;
    }

    public g(Context context) {
        this.f22258r = "";
        this.d = context;
        HandlerThread handlerThread = new HandlerThread("mimoji-gif");
        this.f22239V = handlerThread;
        handlerThread.start();
        this.f22240W = new Handler(this.f22239V.getLooper());
        this.f22260t = false;
        this.f22242Z = false;
        this.f22261u = true;
        this.f22245c = true;
        this.f22258r = "";
        this.f22256p = 0;
        this.f22257q = 0;
        c();
    }

    public static long b(EffectType effectType) {
        int i10 = c.f22266a[EffectType.values()[Integer.parseInt(effectType.toString())].ordinal()];
        if (i10 == 1) {
            return MediaEffect.CreateEffect(EffectType.ReverseFilter);
        }
        if (i10 == 2) {
            return MediaEffect.CreateSegmentEffect(t.d + "model/model_front.dlc");
        }
        if (i10 == 3) {
            return MediaEffect.CreateEffect(EffectType.SubtitleFilter);
        }
        if (i10 != 4) {
            return 0L;
        }
        HashMap map = new HashMap();
        map.put("speed", ExifInterface.GPS_MEASUREMENT_2D);
        EffectType effectType2 = EffectType.SetptsExtFilter;
        long jCreateEffect = MediaEffect.CreateEffect(effectType2);
        MediaEffect.SetParamsForEffect(effectType2, jCreateEffect, map);
        return jCreateEffect;
    }

    public final synchronized void a(long j10, long j11) {
        MediaEffectGraph mediaEffectGraph = this.f22250j;
        if (mediaEffectGraph != null) {
            mediaEffectGraph.AddEffect(j10, j11, true);
        }
    }

    public final void c() {
        if (!f22238b0) {
            SystemUtil.Init(this.d, 123);
        }
        synchronized (g.class) {
            try {
                if (!f22238b0) {
                    System.loadLibrary("c++_shared");
                    System.loadLibrary("mimoji_tracking");
                    System.loadLibrary("mimoji_video2gif");
                    System.loadLibrary("mimoji_bokeh_845_video");
                    f22238b0 = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f22262w = null;
        if (this.f22250j == null) {
            MediaEffectGraph mediaEffectGraph = new MediaEffectGraph();
            this.f22250j = mediaEffectGraph;
            mediaEffectGraph.ConstructMediaEffectGraph();
            this.f22250j.SetAudioMute(true);
        }
        if (this.f22251k == null) {
            EffectMediaPlayer effectMediaPlayer = new EffectMediaPlayer(this.f22250j);
            this.f22251k = effectMediaPlayer;
            effectMediaPlayer.SetPlayLoop(true);
            this.f22251k.ConstructMediaPlayer(PlayerWorkingMode.PlayerWorkingDisableAudioDeviceMode);
        }
    }

    public final boolean d(int i10) {
        return (this.f22256p & i10) == i10;
    }

    public final boolean e() {
        boolean z4;
        GifEditLayout gifEditLayout = this.f22248h;
        if (gifEditLayout == null || this.f22258r.equals(gifEditLayout.getResult())) {
            z4 = false;
        } else {
            this.f22258r = this.f22248h.getResult();
            z4 = true;
        }
        int i10 = this.f22256p;
        int i11 = this.f22257q;
        boolean z7 = z4 | (i10 != i11);
        if (i10 != i11) {
            this.f22257q = i10;
        }
        return z7;
    }

    public final boolean f() {
        return (TextUtils.isEmpty(this.f22262w) || this.f22251k == null || this.f22250j == null || !this.f22260t) ? false : true;
    }

    public final boolean g() {
        EffectMediaPlayer effectMediaPlayer = this.f22251k;
        return effectMediaPlayer != null && effectMediaPlayer.GetPreViewStatus() == PreViewStatus.PreViewPlaying;
    }

    @JacocoForceIgnore
    public final void h() {
        Log.d("MIMOJI_GifMediaPlayer", "onError: ", new Object[0]);
        this.f22264y.post(new RunnableC0571i(this, 29));
    }

    public final void i(long j10, String str) {
        StringBuilder sbI = N.i(" openVideoUrl: ", str, " mIsVideoOpened ");
        sbI.append(this.f22242Z);
        Log.d("MIMOJI_GifMediaPlayer", sbI.toString(), new Object[0]);
        if (this.f22242Z) {
            return;
        }
        this.f22242Z = true;
        this.f22263x = j10;
        this.f22240W.post(new k(7, this, str));
    }

    public final synchronized void j(long j10, long j11) {
        MediaEffectGraph mediaEffectGraph = this.f22250j;
        if (mediaEffectGraph != null) {
            mediaEffectGraph.RemoveEffect(j10, j11, true);
        }
    }

    public final void k(boolean z4) {
        Log.d("MIMOJI_GifMediaPlayer", O.b("setIsComposing: ", z4), new Object[0]);
        this.f22259s = z4;
        this.f22264y.post(new com.google.firebase.installations.c(this, z4, 1));
    }

    public final void l() {
        if (!t.a(this.f22262w) || this.f22251k == null) {
            Log.e("MIMOJI_GifMediaPlayer", "startVideo2Gif[] videoPath " + this.f22262w, new Object[0]);
            return;
        }
        C2268b.c().a(0, 1);
        this.f22244a0 = P9.c.b().f(5000, 5);
        this.f22241Y = System.currentTimeMillis();
        k(true);
        if (g()) {
            this.f22251k.PausePreView();
        }
        Hg.g.F(this.f22247g, true, false);
        this.f22248h.setIsAllowInput(false);
        this.f22240W.post(new C2(this, 13));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
        Log.d("MIMOJI_GifMediaPlayer", "onSurfaceTextureAvailable[surface, width, height]", new Object[0]);
        if (this.f22249i == null) {
            Surface surface = new Surface(surfaceTexture);
            this.f22249i = surface;
            EffectMediaPlayer effectMediaPlayer = this.f22251k;
            if (effectMediaPlayer != null) {
                effectMediaPlayer.SetViewSurface(surface);
            }
            if (TextUtils.isEmpty(this.f22262w)) {
                return;
            }
            i(this.f22263x, this.f22262w);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        Log.d("MIMOJI_GifMediaPlayer", "onSurfaceTextureDestroyed[surface]", new Object[0]);
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    @JacocoForceIgnore
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
        Log.d("MIMOJI_GifMediaPlayer", "onSurfaceTextureSizeChanged[surface, width, height]", new Object[0]);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        if (this.f22260t) {
            return;
        }
        this.f22260t = true;
        Hg.g.F(this.f22246f, false, false);
        Hg.g.F(this.f22247g, false, false);
        Hg.g.F(this.f22248h, true, false);
        this.f22248h.setIsAllowInput(true);
    }
}
