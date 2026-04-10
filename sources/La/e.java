package La;

import A.C0542c0;
import A.C0589l2;
import A.C0594m2;
import A.M;
import A.O;
import A.Q;
import A.W;
import La.c;
import Ma.b;
import V1.A;
import android.annotation.SuppressLint;
import android.media.Image;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.work.WorkRequest;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.arcsoft.camera.wideselfie.ArcWideSelfieDef;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import rc.RunnableC3235a;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes5.dex */
public final class e extends d {

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final long f4916T = Wb.f.f("camera.debug.prev.min.microsecond", 250000);

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final long f4917U = Wb.f.f("camera.debug.next.min.microsecond", 250000);

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final long f4918V = Wb.f.f("camera.debug.prev.min.microsecond.gl", 500000);

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final boolean f4919W = Wb.f.c("camera.debug.shake.print", false);

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public b.C0075b f4920K;
    public HandlerThread L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public a f4921M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public long f4922N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public volatile boolean f4923O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public volatile boolean f4924P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public long f4925Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public Boolean f4926R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public StringBuilder f4927S;

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(@NonNull Message message) {
            h hVarPoll;
            Exception e;
            Image image;
            Image image2;
            super.handleMessage(message);
            if (message.what != 0) {
                return;
            }
            e eVar = e.this;
            eVar.getClass();
            try {
                hVarPoll = eVar.f4908E.poll(30L, TimeUnit.MILLISECONDS);
                if (hVarPoll != null) {
                    try {
                        if (!hVarPoll.f4938c) {
                            boolean[] zArr = {false};
                            if (eVar.f4905B != null) {
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                Ma.b bVar = eVar.f4905B;
                                RunnableC3235a runnableC3235a = new RunnableC3235a(new f(eVar, jCurrentTimeMillis, zArr, hVarPoll));
                                long j10 = 50;
                                b.a aVar = bVar.f5212k;
                                if (aVar != null) {
                                    runnableC3235a.a(aVar, j10);
                                }
                            }
                            if (!zArr[0] && (image2 = hVarPoll.f4937a) != null) {
                                image2.close();
                            }
                        }
                    } catch (Exception e2) {
                        e = e2;
                        Log.e("CircularVideoEncoderV2", " toDrawWatermarkGL err", e);
                        if (hVarPoll != null && (image = hVarPoll.f4937a) != null) {
                            image.close();
                        }
                    }
                }
            } catch (Exception e4) {
                hVarPoll = null;
                e = e4;
            }
            if (e.this.f4923O && e.this.f4870n) {
                e eVar2 = e.this;
                eVar2.f4921M.sendEmptyMessageDelayed(0, eVar2.f4922N);
            }
        }
    }

    @SuppressLint({"PrintStackTrace"})
    public e() {
        throw null;
    }

    @Override // La.d
    public final void B(c.d dVar) {
        i(dVar);
        super.B(dVar);
    }

    @Override // La.d
    public final void E(Size size) {
        Size size2;
        if (C3594c.f29863i) {
            boolean z4 = C3593b.f29847h;
            if (!C3593b.C0436b.f29857a.e.K3() && (size2 = this.f4913J) != null && !size.equals(size2)) {
                this.f4866j.sendEmptyMessage(ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_B5G5R5T);
            }
        }
        super.E(size);
    }

    @JacocoForceIgnore
    public final void F(Ka.e eVar, c.d dVar) {
        if (c.f4859x) {
            String str = (eVar == null || eVar.f4291c / 1000 <= dVar.f4891f) ? ">" : "<";
            if (this.f4927S == null) {
                this.f4927S = new StringBuilder("[");
            }
            this.f4927S.append(eVar == null ? " || " : C0542c0.k(new StringBuilder(), str, eVar.f4292f));
        }
    }

    public final void G() {
        Log.d("CircularVideoEncoderV2", "doStopOnly E needReStartMediaCodec = " + this.f4924P, new Object[0]);
        try {
            if (this.f4867k == null || this.f4924P) {
                return;
            }
            this.f4867k.stop();
            this.f4868l = null;
            this.f4924P = true;
            Log.d("CircularVideoEncoderV2", "doStopOnly : X ", new Object[0]);
        } catch (Exception e) {
            Log.w("CircularVideoEncoderV2", "doStopOnly err", e);
        }
    }

    public final void H(h hVar) {
        Image image = hVar.f4937a;
        if (image == null) {
            Log.e("CircularVideoEncoderV2", "drawFilter shuiyinGL image null ", new Object[0]);
            return;
        }
        if (!this.f4926R.booleanValue() || !this.f4923O) {
            image.close();
            return;
        }
        try {
            this.f4920K.f5242w = image;
            if (this.f4905B != null) {
                long timestamp = image.getTimestamp();
                this.f4905B.c(this.f4920K, timestamp);
                this.f4879w = timestamp / 1000;
            }
        } catch (IllegalStateException | NullPointerException e) {
            Log.e("CircularVideoEncoderV2", " drawFilter Error ", e);
        }
    }

    @SuppressLint({"ThreadUsage"})
    public final void I(boolean z4) {
        long j10;
        Log.d("CircularVideoEncoderV2", O.b("queueData queueData = ", z4), new Object[0]);
        this.f4872p = 0L;
        try {
            if (z4) {
                long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
                c.a aVar = this.f4869m;
                int i10 = aVar.f4885i;
                int i11 = aVar.f4884h;
                if ((i10 == i11 ? -1 : i10) < 0) {
                    j10 = 0;
                } else {
                    if (i10 == i11) {
                        i10 = -1;
                    }
                    j10 = aVar.d[i10];
                }
                Log.d("CircularVideoEncoderV2", "nowUs = " + jElapsedRealtimeNanos + ",dyTime = " + (jElapsedRealtimeNanos - j10), new Object[0]);
                StringBuilder sb2 = new StringBuilder("mCyclicBufferFirstPts = ");
                sb2.append(j10);
                Log.d("CircularVideoEncoderV2", sb2.toString(), new Object[0]);
                if (K()) {
                    c.a aVar2 = this.f4869m;
                    int i12 = aVar2.f4884h;
                    long[] jArr = aVar2.d;
                    int length = (i12 - 1) % jArr.length;
                    long j11 = -1;
                    if ((length < 0 ? -1L : jArr[length]) > 0) {
                        int length2 = (i12 - 1) % jArr.length;
                        if (length2 >= 0) {
                            j11 = jArr[length2];
                        }
                        long j12 = j11 + WorkRequest.MIN_BACKOFF_MILLIS;
                        this.f4925Q = j12;
                        b(j12);
                    }
                    this.f4868l = null;
                }
                this.f4866j.removeMessages(258);
                this.f4866j.sendEmptyMessage(257);
            } else {
                this.f4866j.sendEmptyMessage(258);
            }
            Log.d("CircularVideoEncoderV2", "queueData X", new Object[0]);
        } catch (Exception e) {
            Log.d("CircularVideoEncoderV2", W.d(e, "queueData err = "), new Object[0]);
        }
    }

    @SuppressLint({"ThreadUsage"})
    public final void J() {
        MediaFormat mediaFormat;
        Log.d("CircularVideoEncoderV2", "initGltoCodecThread E", new Object[0]);
        if (this.f4867k != null && (mediaFormat = this.b) != null) {
            String string = mediaFormat.getString(IMediaFormat.KEY_MIME);
            int integer = this.b.getInteger("width");
            int integer2 = this.b.getInteger("height");
            MediaCodec mediaCodec = this.f4867k;
            Double dValueOf = null;
            try {
                Log.d("CED_RecorderUtils", "getCodecAchievableMaxFps mimeType = " + string + ", wxh = " + integer + " x " + integer2, new Object[0]);
                MediaCodecInfo.VideoCapabilities videoCapabilities = mediaCodec.getCodecInfo().getCapabilitiesForType(string).getVideoCapabilities();
                if (videoCapabilities.isSizeSupported(integer, integer2)) {
                    Range<Double> achievableFrameRatesFor = videoCapabilities.getAchievableFrameRatesFor(integer, integer2);
                    Range<Double> supportedFrameRatesFor = videoCapabilities.getSupportedFrameRatesFor(integer, integer2);
                    Log.d("CED_RecorderUtils", "getCodecAchievableMaxFps rangeAchievable = " + achievableFrameRatesFor + ", rangeSupported = " + supportedFrameRatesFor, new Object[0]);
                    if (achievableFrameRatesFor == null || supportedFrameRatesFor == null) {
                        Log.e("CED_RecorderUtils", "rangeAchievable or rangeSupported is null", new Object[0]);
                    } else {
                        dValueOf = Double.valueOf(Math.min(((Double) achievableFrameRatesFor.getUpper()).doubleValue(), ((Double) supportedFrameRatesFor.getUpper()).doubleValue()));
                    }
                } else {
                    Log.e("CED_RecorderUtils", "Unsupported size: " + integer + "x" + integer2, new Object[0]);
                }
            } catch (IllegalArgumentException e) {
                Log.e("CED_RecorderUtils", "IllegalArgumentException in getCodecEstimateFps: " + e.getMessage(), new Object[0]);
            }
            this.f4922N = dValueOf == null ? 10L : Math.min(1000 / dValueOf.intValue(), 10);
        }
        Log.i("CircularVideoEncoderV2", "initGltoCodecThread codecFrameRateTimeMs = " + this.f4922N, new Object[0]);
        if (this.L == null) {
            HandlerThread handlerThread = new HandlerThread("CircularGltoCodecThread");
            this.L = handlerThread;
            handlerThread.start();
            this.f4921M = new a(this.L.getLooper());
            if (this.f4923O && this.f4870n) {
                this.f4921M.sendEmptyMessage(0);
            }
        }
        Log.d("CircularVideoEncoderV2", "initGltoCodecThread X", new Object[0]);
    }

    public final boolean K() {
        Size size;
        MediaFormat mediaFormat = this.b;
        if (mediaFormat == null || (size = this.f4913J) == null) {
            return false;
        }
        return (size.getWidth() == mediaFormat.getInteger("width", 0) && this.f4913J.getHeight() == mediaFormat.getInteger("height", 0)) ? false : true;
    }

    @Override // La.d, La.c
    public final synchronized void f() {
        super.f();
        Surface surface = this.f4907D;
        if (surface != null) {
            surface.release();
            this.f4907D = null;
        }
        Surface surface2 = this.f4909F;
        if (surface2 != null) {
            surface2.release();
            this.f4909F = null;
        }
        Log.d("CircularVideoEncoderV2", "releaseGltoCodecThread E", new Object[0]);
        HandlerThread handlerThread = this.L;
        if (handlerThread != null) {
            handlerThread.quit();
        }
        this.L = null;
        Log.d("CircularVideoEncoderV2", "releaseGltoCodecThread X", new Object[0]);
    }

    @Override // La.d, La.c
    public final synchronized void g() {
        super.g();
        J();
    }

    @Override // La.d, La.c
    public final synchronized void h() {
        Image image;
        super.h();
        Log.i("CircularVideoEncoderV2", "clearCache ", new Object[0]);
        while (true) {
            ArrayBlockingQueue<h> arrayBlockingQueue = this.f4908E;
            if (!arrayBlockingQueue.isEmpty()) {
                try {
                    h hVarPoll = arrayBlockingQueue.poll(30L, TimeUnit.MILLISECONDS);
                    if (hVarPoll != null && (image = hVarPoll.f4937a) != null) {
                        image.close();
                    }
                } catch (InterruptedException e) {
                    Log.w("CircularVideoEncoderV2", "clearCache Err", e);
                }
            }
        }
    }

    @Override // La.c
    @JacocoForceIgnore
    public final void i(c.d dVar) {
        long j10;
        long j11;
        long j12;
        int i10;
        Object[] objArr;
        long j13;
        long j14;
        e eVar = this;
        StringBuilder sb2 = new StringBuilder("eosSnapTailOffet[");
        sb2.append(dVar.d);
        sb2.append(", ");
        long j15 = dVar.f4891f;
        sb2.append(j15);
        sb2.append(", ");
        Log.d("CircularVideoEncoderV2", M.e(dVar.e, "] ", sb2), new Object[0]);
        LinkedBlockingQueue linkedBlockingQueue = eVar.f4873q;
        if (linkedBlockingQueue == null || linkedBlockingQueue.isEmpty() || dVar.f4896k >= 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j16 = dVar.e;
        long j17 = f4917U;
        long j18 = -1;
        if (j15 != j16) {
            Object[] array = linkedBlockingQueue.toArray();
            int i11 = -1;
            int i12 = 0;
            while (i12 < array.length - 1) {
                Ka.e eVar2 = (Ka.e) array[i12];
                eVar.F(eVar2, dVar);
                if (eVar2 == null) {
                    objArr = array;
                    i10 = i11;
                    j13 = jCurrentTimeMillis;
                    j14 = j18;
                } else {
                    i10 = i11;
                    long j19 = eVar2.f4291c / 1000;
                    if (f4919W) {
                        j14 = j18;
                        StringBuilder sbG = Mf.f.g(i12, "eosSnapTailOffet i: ", ", frameShake = ");
                        sbG.append(eVar2.f4292f);
                        sbG.append(", ");
                        sbG.append(j19);
                        sbG.append("-");
                        j13 = jCurrentTimeMillis;
                        long j20 = j15 + j17;
                        sbG.append(j20);
                        objArr = array;
                        sbG.append("=");
                        sbG.append(j19 - j20);
                        sbG.append(", ");
                        sbG.append(j19);
                        sbG.append("-");
                        sbG.append(dVar.e);
                        sbG.append("=");
                        Log.d("CircularVideoEncoderV2", Q.d(j19, dVar.e, sbG), new Object[0]);
                    } else {
                        objArr = array;
                        j13 = jCurrentTimeMillis;
                        j14 = j18;
                    }
                    if (i10 < 0 && j19 > j15 + j17 && j19 < dVar.e && eVar2.f4292f >= 1) {
                        StringBuilder sb3 = new StringBuilder("eosSnapTailOffet find first shake = ");
                        sb3.append(i12);
                        sb3.append(", noShakePts = ");
                        sb3.append(j19);
                        Log.d("CircularVideoEncoderV2", C0594m2.c(j17, ", nextMinDuration: ", sb3), new Object[0]);
                        int i13 = i12 - 1;
                        if (i13 < 0) {
                            i13 = 0;
                        }
                        int i14 = eVar2.f4292f;
                        int i15 = i14 >= 2 ? i14 - 1 : 0;
                        int i16 = i13 - i15;
                        if (i16 <= 0) {
                            i16 = 0;
                        }
                        Log.i("CircularVideoEncoderV2", "eosSnapTailOffet newNoShakeI = " + i16 + ", livePhotoResultPrenoShake = " + eVar2 + ", preFrameCnt = " + i15, new Object[0]);
                        Ka.e eVar3 = (Ka.e) objArr[i16];
                        if (eVar3 != null) {
                            long j21 = eVar3.f4291c / 1000;
                            Log.i("CircularVideoEncoderV2", A.c(j21, "eosSnapTailOffet noShakePts = "), new Object[0]);
                            dVar.f4895j = i16;
                            i11 = i13;
                            j18 = j21;
                            i12++;
                            eVar = this;
                            jCurrentTimeMillis = j13;
                            array = objArr;
                        } else {
                            i11 = i13;
                        }
                    }
                    j18 = j14;
                    i12++;
                    eVar = this;
                    jCurrentTimeMillis = j13;
                    array = objArr;
                }
                i11 = i10;
                j18 = j14;
                i12++;
                eVar = this;
                jCurrentTimeMillis = j13;
                array = objArr;
            }
            j10 = jCurrentTimeMillis;
            j11 = 0;
        } else {
            j10 = jCurrentTimeMillis;
            j11 = 0;
        }
        if (j18 > j11) {
            long j22 = j15 != dVar.e ? f4916T + j17 : f4918V;
            long j23 = dVar.d;
            if (j18 - j23 < j22) {
                j12 = j22 + j23;
                Log.d("CircularVideoEncoderV2", A.c(j12, "setShakePts adjust noShakePts = "), new Object[0]);
            } else {
                j12 = j18;
            }
            dVar.f4896k = dVar.e - j12;
            StringBuilder sbC = C0589l2.c(j12, "setShakePts noShakePts = ", ", snapshot.offset = ");
            sbC.append(dVar.f4893h);
            Log.i("CircularVideoEncoderV2", sbC.toString(), new Object[0]);
            Log.i("CircularVideoEncoderV2", "setShakePts SnapshotFix[" + dVar.d + ", " + j15 + ", " + dVar.e + "], tailOffset = " + dVar.f4896k, new Object[0]);
        } else {
            dVar.f4896k = 0L;
        }
        Log.d("CircularVideoEncoderV2", "eosSnapTailOffet " + (System.currentTimeMillis() - j10) + "Ms [" + ((Object) this.f4927S) + "]", new Object[0]);
    }

    @Override // La.d, La.c
    public final long j(long j10) {
        return j10;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006f  */
    @Override // La.c
    @JacocoForceIgnore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(Message message) {
        long j10;
        switch (message.what) {
            case 257:
                this.f4866j.removeMessages(258);
                Log.d("CircularVideoEncoderV2", "doReStart E needReStartMediaCodec = " + this.f4924P, new Object[0]);
                try {
                    if (this.f4867k == null) {
                        y(this.b);
                        this.f4924P = true;
                    }
                    if (!this.f4924P && K()) {
                        G();
                        this.f4924P = true;
                    }
                    if (this.f4924P && this.f4867k != null) {
                        w();
                        this.f4867k.start();
                        this.f4924P = false;
                        Log.d("CircularVideoEncoderV2", "doReStart X ", new Object[0]);
                    }
                    this.f4923O = true;
                    this.f4921M.sendEmptyMessage(0);
                    break;
                } catch (IllegalStateException e) {
                    Log.e("CircularVideoEncoderV2", "doReStart err", e);
                }
                Object obj = message.obj;
                if (obj != null) {
                    Message messageObtainMessage = ((Handler) obj).obtainMessage();
                    messageObtainMessage.obj = new Object();
                    messageObtainMessage.sendToTarget();
                    return;
                }
                return;
            case 258:
                this.f4923O = false;
                this.f4921M.removeMessages(0);
                this.f4866j.removeMessages(258);
                long j11 = this.f4879w;
                if (j11 >= 0) {
                    long j12 = this.f4878v;
                    j10 = j12 >= 0 ? (j11 - j12) / 1000 : 0L;
                }
                StringBuilder sbC = C0589l2.c(j10, "doStopOnly diffTimeMs = ", ", mlastCodecInputBufferPts = ");
                sbC.append(this.f4879w);
                sbC.append(", mlastCodecOutputBufferPts = ");
                sbC.append(this.f4878v);
                Log.d("CircularVideoEncoderV2", sbC.toString(), new Object[0]);
                if (j10 > 0) {
                    long j13 = j10 / 2;
                    Log.d("CircularVideoEncoderV2", A.d(j13, "doStopOnly excute delay ", "Ms"), new Object[0]);
                    this.f4866j.sendEmptyMessageDelayed(258, j13);
                    return;
                }
                G();
                Object obj2 = message.obj;
                if (obj2 != null) {
                    Message messageObtainMessage2 = ((Handler) obj2).obtainMessage();
                    messageObtainMessage2.obj = new Object();
                    messageObtainMessage2.sendToTarget();
                    return;
                }
                return;
            case ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_B4G4R4 /* 259 */:
                if (this.f4869m != null) {
                    Log.w("CircularVideoEncoderV2", "mCyclicBuffer.clear()", new Object[0]);
                    this.f4869m.a();
                    return;
                }
                return;
            case ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_B5G5R5T /* 260 */:
                String str = this.f4860a;
                Log.i(str, "releaseCodec E", new Object[0]);
                MediaCodec mediaCodec = this.f4867k;
                if (mediaCodec != null) {
                    mediaCodec.release();
                    this.f4867k = null;
                }
                Log.i(str, "releaseCodec X", new Object[0]);
                Object obj3 = message.obj;
                if (obj3 != null) {
                    Message messageObtainMessage3 = ((Handler) obj3).obtainMessage();
                    messageObtainMessage3.obj = new Object();
                    messageObtainMessage3.sendToTarget();
                }
                break;
        }
        super.k(message);
    }

    @Override // La.c
    public final boolean l() {
        return this.f4924P;
    }

    @Override // La.c, android.media.MediaCodec.Callback
    public final void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        boolean z4 = this.f4868l == null;
        super.onOutputFormatChanged(mediaCodec, mediaFormat);
        if (this.f4862f.isEmpty() && z4) {
            p();
            this.f4866j.sendEmptyMessage(ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_B4G4R4);
        }
    }

    @Override // La.c
    public final void p() {
        Log.i("CircularVideoEncoderV2", "pauseCodec", new Object[0]);
        I(false);
    }

    @Override // La.c
    public final Ka.e q() {
        return null;
    }

    @Override // La.c
    public final c.d s(int i10, boolean z4, long j10) {
        long j11;
        Object[] objArr;
        boolean z7;
        int i11;
        String str;
        MediaFormat mediaFormat;
        h hVarPeek;
        e eVar = this;
        if (j10 == 0) {
            eVar.f4872p = SystemClock.elapsedRealtimeNanos() / 1000;
            Log.d("CircularVideoEncoderV2", "mCurrentPresentationTimeUs = 0，use SystemClock mCurrentPresentationTimeUs = " + eVar.f4872p, new Object[0]);
        }
        Log.d("CircularVideoEncoderV2", "Video.snapshot filterId = " + i10 + ", snapshotTimeUs: " + j10 + ", mCachedImages size = " + eVar.f4908E.size(), new Object[0]);
        c.d dVarS = super.s(i10, z4, j10);
        if (!C3594c.f29867m) {
            boolean z10 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (!C3593b.x0() && eVar.f4908E.remainingCapacity() == 0 && (hVarPeek = eVar.f4908E.peek()) != null) {
                long j12 = hVarPeek.b / 1000;
                long j13 = dVarS.e - dVarS.d;
                dVarS.d = j12;
                dVarS.e = j12 + j13;
                Log.d("CircularVideoEncoderV2", "rebase head timeStamp to cache time: " + dVarS, new Object[0]);
            }
        }
        if (dVarS != null && (mediaFormat = eVar.b) != null) {
            dVarS.d -= (long) (mediaFormat.getFloat("i-frame-interval", 0.0f) * 1000000.0f);
        }
        if (dVarS != null) {
            long j14 = eVar.f4925Q;
            if (j14 > 0 && j14 > dVarS.d && j14 < dVarS.e) {
                dVarS.d = j14 + WorkRequest.MIN_BACKOFF_MILLIS;
            }
        }
        LinkedBlockingQueue linkedBlockingQueue = eVar.f4873q;
        if (linkedBlockingQueue != null && !linkedBlockingQueue.isEmpty() && dVarS != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Object[] array = linkedBlockingQueue.toArray();
            long j15 = dVarS.e;
            long j16 = dVarS.f4891f;
            long j17 = ((long) (eVar.b.getFloat("i-frame-interval", 0.0f) * 1000000.0f)) + (j16 != j15 ? f4916T : f4918V);
            int length = array.length - 1;
            boolean z11 = false;
            int i12 = -1;
            while (length >= 0) {
                Ka.e eVar2 = (Ka.e) array[length];
                eVar.F(eVar2, dVarS);
                if (eVar2 == null) {
                    objArr = array;
                    z7 = z11;
                    j11 = jCurrentTimeMillis;
                } else {
                    j11 = jCurrentTimeMillis;
                    long j18 = eVar2.f4291c / 1000;
                    objArr = array;
                    boolean z12 = eVar2.f4292f >= 1;
                    if (!z11 && j18 < j16 && j18 >= j16 - j17) {
                        z11 = z12;
                    }
                    if (f4919W) {
                        str = "snapHeadOffet noShakeI = ";
                        StringBuilder sbG = Mf.f.g(length, "snapHeadOffet i: ", ", frameShake = ");
                        sbG.append(eVar2.f4292f);
                        sbG.append(", ");
                        sbG.append(j18);
                        sbG.append("-");
                        i11 = i12;
                        sbG.append(dVarS.d);
                        sbG.append("=");
                        sbG.append(j18 - dVarS.d);
                        sbG.append(", ");
                        sbG.append(j18);
                        sbG.append("-");
                        long j19 = j16 - j17;
                        sbG.append(j19);
                        sbG.append("=");
                        sbG.append(j18 - j19);
                        sbG.append(", checkedShake = ");
                        sbG.append(z11);
                        z7 = z11;
                        Log.d("CircularVideoEncoderV2", sbG.toString(), new Object[0]);
                    } else {
                        z7 = z11;
                        i11 = i12;
                        str = "snapHeadOffet noShakeI = ";
                    }
                    if (i11 >= 0 || j18 < dVarS.d || j18 >= j16 - j17 || !(z12 || z7)) {
                        i12 = i11;
                    } else {
                        Log.i("CircularVideoEncoderV2", str + length + ", prevMinDuration: " + j17, new Object[0]);
                        i12 = length;
                    }
                }
                length--;
                eVar = this;
                z11 = z7;
                jCurrentTimeMillis = j11;
                array = objArr;
            }
            Object[] objArr2 = array;
            long j20 = jCurrentTimeMillis;
            int i13 = i12;
            if (i13 >= 0) {
                dVarS.d = ((Ka.e) objArr2[i13]).f4291c / 1000;
                dVarS.f4894i = i13;
                StringBuilder sbG2 = Mf.f.g(i13, "snapHeadOffet noShakeI = ", ", pts = ");
                sbG2.append(dVarS.d);
                Log.i("CircularVideoEncoderV2", sbG2.toString(), new Object[0]);
                StringBuilder sb2 = new StringBuilder("snapHeadOffet SnapshotFix[");
                sb2.append(dVarS.d);
                sb2.append(", ");
                sb2.append(j16);
                sb2.append(", ");
                Log.i("CircularVideoEncoderV2", M.e(dVarS.e, "]", sb2), new Object[0]);
            }
            if (dVarS.f4900o && j16 - dVarS.d < j17) {
                dVarS.d = j16 - j17;
            }
            Log.d("CircularVideoEncoderV2", "snapHeadOffet length = " + objArr2.length + ", " + (System.currentTimeMillis() - j20) + "Ms [" + ((Object) this.f4927S) + "]", new Object[0]);
        }
        return dVarS;
    }

    @Override // La.c
    public final synchronized void t() {
        Log.i("CircularVideoEncoderV2", "startMediaCodec E ", new Object[0]);
        super.t();
        this.f4924P = false;
        Log.i("CircularVideoEncoderV2", "startMediaCodec X ", new Object[0]);
    }

    @Override // La.d, La.c
    public final void u(boolean z4) {
        Image image;
        Log.i("CircularVideoEncoderV2", "stop", new Object[0]);
        h hVar = new h();
        hVar.f4938c = true;
        this.f4923O = false;
        this.f4921M.removeMessages(0);
        ArrayBlockingQueue<h> arrayBlockingQueue = this.f4908E;
        try {
            if (!arrayBlockingQueue.offer(hVar)) {
                h hVarPoll = arrayBlockingQueue.poll();
                if (hVarPoll != null && (image = hVarPoll.f4937a) != null) {
                    image.close();
                }
                arrayBlockingQueue.add(hVar);
            }
        } catch (IllegalStateException e) {
            Log.w("CircularVideoEncoderV2", "addImageByteBuffer err illegalState", e);
        } catch (NullPointerException e2) {
            Log.w("CircularVideoEncoderV2", "addImageByteBuffer err npe", e2);
        }
        super.u(z4);
    }

    @Override // La.c
    public final synchronized void v() {
        Log.i("CircularVideoEncoderV2", "stopMediaCodec E ", new Object[0]);
        super.v();
        this.f4924P = true;
        Log.i("CircularVideoEncoderV2", "stopMediaCodec X ", new Object[0]);
    }

    @Override // La.d
    public final void w() {
        this.f4926R = Boolean.FALSE;
        if (this.f4909F == null) {
            this.f4909F = MediaCodec.createPersistentInputSurface();
        }
        boolean zK = K();
        if (zK) {
            this.b.setInteger("width", this.f4913J.getWidth());
            this.b.setInteger("height", this.f4913J.getHeight());
        }
        synchronized (this.f4909F) {
            try {
                super.w();
                if (zK && this.f4905B != null) {
                    Log.e("CircularVideoEncoderV2", "configureMediaCodec notifySurfaceSizeChange", new Object[0]);
                    this.f4905B.f5221t = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f4926R = Boolean.TRUE;
    }

    @Override // La.d
    @Nullable
    public final Surface x() {
        return null;
    }
}
