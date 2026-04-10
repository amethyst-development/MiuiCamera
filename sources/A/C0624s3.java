package A;

import android.content.res.AssetFileDescriptor;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.SoundPool;
import androidx.annotation.NonNull;
import androidx.annotation.RawRes;
import androidx.annotation.WorkerThread;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Flowable;
import io.reactivex.FlowableEmitter;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import t9.C3372b;
import w7.C3593b;

/* JADX INFO: renamed from: A.s3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0624s3 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @RawRes
    public static final int[] f381l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @RawRes
    public static final int[] f382m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @RawRes
    public static final int[] f383n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @RawRes
    public static final int[] f384o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String[] f385p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String[] f386q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f387r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static volatile C0624s3 f388s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f389a;
    public SoundPool b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SoundPool f390c;
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Disposable f391f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Disposable f392g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public FlowableEmitter<b> f393h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f394i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AudioManager f395j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList<Integer> f396k;

    /* JADX INFO: renamed from: A.s3$a */
    public class a implements Consumer<b> {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // io.reactivex.functions.Consumer
        @JacocoForceIgnore
        public final void accept(@NonNull b bVar) throws Exception {
            Log.e("MiuiCameraSound", "play sound too fast: " + bVar.f397a, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: A.s3$b */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f397a;
        public float b = 1.0f;
    }

    static {
        int i10 = C3372b.camera_click_default_cv;
        int i11 = C3372b.camera_focus_cv;
        int i12 = C3372b.video_record_start_cv;
        int i13 = C3372b.video_record_end_cv;
        int i14 = C3372b.camera_fast_burst_cv;
        int i15 = C3372b.camera_fast_burst_end_cv;
        f381l = new int[]{i10, i11, i12, i13, i14, i15, -1};
        f382m = new int[]{C3372b.camera_click_cv, i11, i12, i13, i14, i15, C3372b.camera_click_motor_cv};
        f383n = new int[]{C3372b.camera_click_classical_cv, i11, i12, i13, i14, i15, -1};
        f384o = new int[]{C3372b.camera_click_advanced_cv, i11, i12, i13, i14, i15, -1};
        String[] strArr = {"camera_click.ogg", "camera_focus.ogg", "video_record_start.ogg", "video_record_end.ogg", "camera_fast_burst.ogg", "camera_fast_burst_end.ogg", "camera_click_motor_sound.ogg"};
        f385p = strArr;
        String[] strArr2 = {"sounds/sound_shuter_delay_bee.ogg", "/system/media/audio/ui/NumberPickerValueChange.ogg", "sounds/audio_capture.ogg", "sounds/scanner_success.ogg", "sounds/sound_shuter_delay_mix.ogg"};
        f386q = strArr2;
        f387r = strArr.length + strArr2.length;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [A.m3] */
    public C0624s3() {
        int[] iArr = new int[f387r];
        this.f389a = iArr;
        this.f396k = new ArrayList<>();
        int i10 = 0;
        Log.d("MiuiCameraSound", "init SoundPool", new Object[0]);
        this.f395j = (AudioManager) Global.getContext().getSystemService(AudioManager.class);
        boolean z4 = C3593b.f29847h;
        boolean zY = C3593b.C0436b.f29857a.y();
        this.f394i = zY;
        Arrays.fill(iArr, -1);
        ?? r02 = new SoundPool.OnLoadCompleteListener() { // from class: A.m3
            @Override // android.media.SoundPool.OnLoadCompleteListener
            public final void onLoadComplete(SoundPool soundPool, int i11, int i12) {
                C0624s3 c0624s3 = this.f340a;
                if (i12 == 0) {
                    if (c0624s3.d == i11) {
                        soundPool.play(i11, 1.0f, 1.0f, 0, 0, 1.0f);
                        c0624s3.d = -1;
                        Log.d("MiuiCameraSound", K2.j.g(i11, "sound sample id load complete, play this id(", ") for sound id to play."), new Object[0]);
                    }
                    c0624s3.f396k.add(Integer.valueOf(i11));
                    return;
                }
                c0624s3.getClass();
                Log.e("MiuiCameraSound", "Unable to read sound for playback (status: " + i12 + ")", new Object[0]);
            }
        };
        this.b = b(1, 1, r02);
        if (zY) {
            this.f390c = b(20, 7, r02);
        }
        this.d = -1;
        this.f391f = Flowable.create(new C0600n3(this), BackpressureStrategy.DROP).observeOn(CameraSchedulers.sCameraSetupScheduler).onBackpressureDrop(new a()).subscribe(new C0605o3(this, i10), new C0610p3());
    }

    public static C0624s3 a() {
        if (f388s == null) {
            synchronized (C0624s3.class) {
                try {
                    if (f388s == null) {
                        f388s = new C0624s3();
                    }
                } finally {
                }
            }
        }
        return f388s;
    }

    public static SoundPool b(int i10, int i11, C0595m3 c0595m3) {
        SoundPool.Builder builder = new SoundPool.Builder();
        builder.setMaxStreams(i10);
        builder.setAudioAttributes(new AudioAttributes.Builder().setLegacyStreamType(i11).build());
        SoundPool soundPoolBuild = builder.build();
        soundPoolBuild.setOnLoadCompleteListener(c0595m3);
        return soundPoolBuild;
    }

    public static boolean c() {
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.y() || Z.a.f().g("pref_camerasound_key", true);
    }

    @JacocoForceIgnore
    public static int e(String str, SoundPool soundPool) {
        int iLoad = -1;
        if (soundPool != null) {
            try {
                AssetFileDescriptor assetFileDescriptorOpenFd = Global.getApplication().getAssets().openFd(str);
                try {
                    iLoad = soundPool.load(assetFileDescriptorOpenFd, 1);
                    if (assetFileDescriptorOpenFd != null) {
                        assetFileDescriptorOpenFd.close();
                    }
                } finally {
                }
            } catch (IOException unused) {
                Log.e("MiuiCameraSound", "IOException occurs when closing Camera Sound AssetFileDescriptor.", new Object[0]);
            }
        } else {
            Log.e("MiuiCameraSound", "SoundPool need reinit ", new Object[0]);
        }
        return iLoad;
    }

    public static int f(@RawRes int i10, SoundPool soundPool) {
        if (soundPool == null) {
            Log.e("MiuiCameraSound", "SoundPool need reinit ", new Object[0]);
            return -1;
        }
        if (i10 == -1) {
            Log.d("MiuiCameraSound", "The current audio does not need to be loaded.", new Object[0]);
            return -1;
        }
        try {
            return soundPool.load(Global.getContext(), i10, 1);
        } catch (Exception e) {
            Log.e("MiuiCameraSound", S.h(e, new StringBuilder("loadFromResource: fail e = ")), new Object[0]);
            return -1;
        }
    }

    public final void d(int... iArr) {
        Scheduler scheduler = CameraSchedulers.sCameraWorkScheduler;
        RunnableC0615q3 runnableC0615q3 = new RunnableC0615q3(0, this, iArr);
        boolean z4 = C3593b.f29847h;
        Bg.l.v(scheduler, runnableC0615q3, C3593b.C0436b.f29857a.e.c());
    }

    @WorkerThread
    public final int g(int i10, SoundPool soundPool) {
        String str;
        int iA;
        int iF;
        Xb.G.b();
        int[] iArr = this.f389a;
        int i11 = iArr[i10];
        int iLoad = -1;
        if (i11 != -1) {
            return i11;
        }
        if (i10 < 7 || i10 > 11) {
            String[] strArr = f385p;
            if (i10 == 0 || i10 == 6) {
                str = "sounds/" + ((Y.b) ((ArrayList) Y.b.b()).get(Y.b.a())).b + "/" + strArr[i10];
                iA = Y.b.a();
            } else {
                str = "sounds/" + ((Y.b) ((ArrayList) Y.b.b()).get(Y.b.c())).b + "/" + strArr[i10];
                iA = Y.b.c();
            }
            boolean z4 = C3593b.f29847h;
            iF = C3593b.C0436b.f29857a.v1() ? iA == 0 ? f(f381l[i10], soundPool) : iA == 1 ? f(f382m[i10], soundPool) : iA == 2 ? f(f383n[i10], soundPool) : iA == 3 ? f(f384o[i10], soundPool) : e(str, soundPool) : e(str, soundPool);
        } else {
            String str2 = f386q[i10 - 7];
            if (str2.startsWith("/")) {
                if (soundPool != null) {
                    iLoad = soundPool.load(str2, 1);
                } else {
                    Log.e("MiuiCameraSound", "SoundPool need reinit ", new Object[0]);
                }
                iF = iLoad;
            } else {
                iF = e(str2, soundPool);
            }
        }
        iArr[i10] = iF;
        return iF;
    }

    public final synchronized void h(int i10, SoundPool soundPool, float f10) {
        if (i10 >= 0) {
            if (i10 <= f387r) {
                int iK = k(i10, soundPool, f10, this.f396k);
                if (iK != -1) {
                    this.d = iK;
                    Log.d("MiuiCameraSound", "try play sound fail, record sound id (" + this.d + ") and wait for completion to play.", new Object[0]);
                }
            }
        }
        throw new RuntimeException("Unknown sound requested: " + i10);
    }

    public final void i(float f10, int i10) {
        if (this.f393h.isCancelled()) {
            return;
        }
        b bVar = new b();
        bVar.f397a = i10;
        bVar.b = f10;
        this.f393h.onNext(bVar);
    }

    public final void j(int i10) {
        i(1.0f, i10);
    }

    public final int k(int i10, SoundPool soundPool, float f10, ArrayList arrayList) {
        int[] iArr = this.f389a;
        int i11 = iArr[i10];
        if (i11 == -1) {
            return g(i10, soundPool);
        }
        if (i10 == 6) {
            this.e = soundPool.play(i11, f10, f10, 0, -1, 1.0f);
        } else {
            this.e = soundPool.play(i11, f10, f10, 0, 0, 1.0f);
        }
        if (this.e == 0) {
            StringBuilder sbG = Mf.f.g(i10, "tryPlaySound play fail, loadedSoundIds[", "]: ");
            sbG.append(iArr[i10]);
            Log.w("MiuiCameraSound", sbG.toString(), new Object[0]);
        }
        if ((arrayList.isEmpty() || !arrayList.contains(Integer.valueOf(i11))) && this.e == 0) {
            return i11;
        }
        return -1;
    }
}
