package xb;

import A.C0644w3;
import A.N2;
import A.P;
import L2.k;
import Mf.f;
import android.media.AudioFormat;
import android.media.AudioRecord;
import android.media.AudioTimestamp;
import com.android.camera.log.Log;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.concurrent.ArrayBlockingQueue;
import miuix.animation.internal.AnimTask;
import wb.C3598a;

/* JADX INFO: renamed from: xb.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3631b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AudioRecord f30019a;
    public Thread b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f30020c = false;
    public volatile boolean d = false;
    public AudioFormat e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f30021f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f30022g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f30023h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C3630a f30024i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f30025j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AudioTimestamp f30026k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f30027l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public C3598a f30028m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f30029n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f30030o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public k f30031p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f30032q;

    /* JADX INFO: renamed from: xb.b$a */
    public class a {
        public a() {
        }
    }

    public C3631b() {
        C3630a c3630a = new C3630a();
        c3630a.f30018a = new ArrayBlockingQueue<>(1024);
        this.f30024i = c3630a;
        this.f30025j = new Object();
        this.f30026k = new AudioTimestamp();
        this.f30027l = false;
        this.f30029n = 0;
        this.f30032q = 0L;
    }

    public static void a(C3631b c3631b, String str, int i10) {
        c3631b.getClass();
        if (System.currentTimeMillis() - c3631b.f30032q > 1000) {
            Log.e("CED_MAudioRecorder", P.c(i10, str, " read err result = "), new Object[0]);
            c3631b.f30032q = System.currentTimeMillis();
        }
    }

    public static void b(C3631b c3631b) {
        Log.d("CED_MAudioRecorder", "startAudioRecord E " + c3631b.f30019a, new Object[0]);
        synchronized (c3631b.f30025j) {
            try {
                AudioRecord audioRecord = c3631b.f30019a;
                if (audioRecord == null || audioRecord.getRecordingState() != 1) {
                    Log.e("CED_MAudioRecorder", "startAudioRecord fail，AudioRecord State Err", new Object[0]);
                } else {
                    c3631b.f30019a.startRecording();
                    Log.d("CED_MAudioRecorder", "getBufferSizeInFrames =  " + c3631b.f30019a.getBufferSizeInFrames(), new Object[0]);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Log.d("CED_MAudioRecorder", "startAudioRecord X", new Object[0]);
    }

    public final void c() {
        String str;
        if (this.b == null) {
            if (!this.f30027l) {
                Log.d("CED_MAudioRecorder", "createAudioRecordThread", new Object[0]);
                this.b = new C3632c(this);
                return;
            }
            int i10 = this.f30023h;
            if (i10 < 0) {
                Log.d("CED_MAudioRecorder", "setDSPAACBitrate audioBitRate = 0", new Object[0]);
            } else {
                Log.d("CED_MAudioRecorder", C0644w3.i("setDSPAACBitrate E audioBitRate = ", i10), new Object[0]);
                String str2 = "dsp_aac_audio_bitrate=" + i10;
                AudioRecord audioRecord = this.f30019a;
                Log.d("CED_RecorderUtils", "setAudioRecordParameters audioRecord =  " + audioRecord + ", keyValuePairs = " + str2, new Object[0]);
                try {
                    AudioRecord.class.getMethod("setParameters", String.class).invoke(audioRecord, str2);
                } catch (IllegalAccessException e) {
                    Log.e("CED_RecorderUtils", "setAudioRecordParameters err =  ", e);
                } catch (NoSuchMethodException e2) {
                    Log.e("CED_RecorderUtils", "setAudioRecordParameters err =  ", e2);
                } catch (InvocationTargetException e4) {
                    Log.e("CED_RecorderUtils", "setAudioRecordParameters err =  ", e4);
                }
                AudioRecord audioRecord2 = this.f30019a;
                Log.d("CED_RecorderUtils", "getAudioRecordParameters audioRecord =  " + audioRecord2 + ", key = dsp_aac_audio_bitrate", new Object[0]);
                try {
                    str = (String) AudioRecord.class.getMethod("getParameters", String.class).invoke(audioRecord2, "dsp_aac_audio_bitrate");
                } catch (IllegalAccessException e7) {
                    Log.e("CED_RecorderUtils", "getAudioRecordParameters err =  ", e7);
                    str = "";
                } catch (NoSuchMethodException e10) {
                    Log.e("CED_RecorderUtils", "getAudioRecordParameters err =  ", e10);
                    str = "";
                } catch (InvocationTargetException e11) {
                    Log.e("CED_RecorderUtils", "getAudioRecordParameters err =  ", e11);
                    str = "";
                }
                Log.d("CED_MAudioRecorder", N2.g("setDSPAACBitrate X ", str), new Object[0]);
            }
            Log.d("CED_MAudioRecorder", "createAACDirectAudioRecordThread", new Object[0]);
            this.b = new C3633d(this);
        }
    }

    public final void d(AudioFormat audioFormat, int i10, int i11, int i12, int i13) throws IllegalStateException {
        this.e = audioFormat;
        this.f30022g = i10;
        this.f30021f = i11;
        this.f30023h = i12;
        this.f30029n = i13;
        if (audioFormat.getEncoding() == 10) {
            this.f30027l = true;
            int sampleRate = audioFormat.getSampleRate();
            C3598a c3598a = new C3598a();
            c3598a.f29904c = null;
            c3598a.d = -1L;
            c3598a.e = 0L;
            c3598a.f29905f = false;
            c3598a.f29903a = sampleRate;
            c3598a.b = null;
            c3598a.f29904c = ByteBuffer.allocate(AnimTask.MAX_MAIN_THREAD_TASK_SIZE);
            this.f30028m = c3598a;
            c3598a.f29906g = new a();
        } else {
            this.f30027l = false;
        }
        StringBuilder sbG = f.g(i10, "initAudioRecorder bufferSize =  ", ",supportDirectAAC = ");
        sbG.append(this.f30027l);
        Log.d("CED_MAudioRecorder", sbG.toString(), new Object[0]);
        Log.d("CED_MAudioRecorder", "createAudioRecord", new Object[0]);
        try {
            this.f30019a = new AudioRecord.Builder().setAudioFormat(this.e).setAudioSource(this.f30021f).setBufferSizeInBytes(this.f30022g).build();
            c();
        } catch (UnsupportedOperationException e) {
            Log.e("CED_MAudioRecorder", "createAudioRecord Err", e);
            throw new IllegalStateException(e);
        }
    }

    public final void e() {
        Log.d("CED_MAudioRecorder", "release E", new Object[0]);
        this.f30020c = false;
        synchronized (this.f30025j) {
            try {
                AudioRecord audioRecord = this.f30019a;
                if (audioRecord != null) {
                    if (audioRecord.getRecordingState() == 3 || this.f30020c) {
                        g();
                    }
                    this.f30019a.release();
                }
                this.f30019a = null;
                this.f30024i.a();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C3598a c3598a = this.f30028m;
        if (c3598a != null) {
            c3598a.b = null;
            c3598a.f29904c = null;
            c3598a.f29906g = null;
            c3598a.d = -1L;
            c3598a.e = 0L;
        }
        this.f30028m = null;
        this.b = null;
        this.f30027l = false;
        Log.d("CED_MAudioRecorder", "release X", new Object[0]);
    }

    public final void f() {
        Log.d("CED_MAudioRecorder", "startRecorder E", new Object[0]);
        this.f30020c = true;
        this.f30024i.a();
        if (this.b == null) {
            c();
        }
        this.b.start();
        Log.d("CED_MAudioRecorder", "startRecorder X", new Object[0]);
    }

    public final void g() {
        Log.d("CED_MAudioRecorder", "stopRecorder E", new Object[0]);
        this.f30020c = false;
        if (this.d) {
            synchronized (this.f30025j) {
                this.f30025j.notifyAll();
            }
        }
        if (this.f30028m != null) {
            synchronized (this.f30025j) {
                C3598a c3598a = this.f30028m;
                ByteBuffer byteBuffer = c3598a.b;
                if (byteBuffer != null) {
                    byteBuffer.clear();
                }
                c3598a.b = null;
                ByteBuffer byteBuffer2 = c3598a.f29904c;
                if (byteBuffer2 != null) {
                    byteBuffer2.clear();
                }
                c3598a.e = 0L;
            }
        }
        this.b = null;
        Log.d("CED_MAudioRecorder", "stopRecord X", new Object[0]);
    }
}
