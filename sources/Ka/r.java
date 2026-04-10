package Ka;

import A.B2;
import A.C0589l2;
import A.C0644w3;
import A.N;
import A.O;
import A.RunnableC0650y;
import A.W2;
import Fe.b;
import Ka.s;
import Ka.u;
import Ma.b;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.Image;
import android.media.ImageReader;
import android.media.ImageWriter;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.opengl.EGLContext;
import android.opengl.GLES30;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.android.camera.SensorStateManager;
import com.android.camera.effect.EffectController;
import com.android.camera.features.mode.capture.CaptureModule;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.Camera2Module;
import com.android.camera.module.J;
import com.android.camera.module.K;
import com.android.camera.ui.e0;
import com.xiaomi.camera.mivi.PostProcServiceClient;
import com.xiaomi.gl.MIGL;
import com.xiaomi.renderengine.log.LogRE;
import com.xiaomi.texture.jni.JniGraphicBuffer;
import f6.C2341f;
import java.lang.ref.WeakReference;
import java.util.Locale;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import o5.C3090f;
import org.apache.xmlbeans.XmlOptions;
import s0.C3294f;
import s0.C3299k;
import s3.C3305a;
import s3.InterfaceC3306b;
import v3.C3470n;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes5.dex */
public final class r implements f, EffectController.a {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final int f4310G;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public s f4311A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public HandlerThread f4312B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public Handler f4313C;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public q f4315E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public u.a f4316F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<J> f4317a;
    public e e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile boolean f4320g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float[] f4321h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float[] f4322i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Surface f4323j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Ce.b f4324k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Ke.a f4327n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public HandlerThread f4329p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Handler f4330q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ImageReader f4331r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public HandlerThread f4332s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Handler f4333t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ImageReader f4334u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ImageWriter f4335v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Ma.b f4336w;
    public final Object b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f4318c = null;
    public final LinkedBlockingQueue<e> d = new LinkedBlockingQueue<>(120);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile int f4319f = P0.d.f6479w;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Rect f4325l = new Rect();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Ge.h f4326m = new Ge.h();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Object f4328o = new Object();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ArrayBlockingQueue<La.h> f4337x = new ArrayBlockingQueue<>(f4310G);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Q0.e f4338y = new Q0.e(null, null, new Rect());

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f4339z = false;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f4314D = true;

    static {
        f4310G = C3594c.f29867m ? 60 : 45;
    }

    public r(CaptureModule captureModule) {
        this.f4317a = new WeakReference<>(captureModule);
    }

    @JacocoForceIgnore
    public static boolean o(float[] fArr) {
        return fArr != null && fArr.length == 3 && Math.abs(fArr[0]) < 0.7f && Math.abs(fArr[1]) < 5.0f && Math.abs(fArr[2]) < 0.7f;
    }

    public static boolean p() {
        if (com.android.camera.data.data.h.S() != 5) {
            return false;
        }
        if (t.f4357a == null) {
            t.f4357a = new MediaCodecList(0);
        }
        MediaCodecInfo[] codecInfos = t.f4357a.getCodecInfos();
        boolean z4 = false;
        for (int i10 = 0; i10 < codecInfos.length && !z4; i10++) {
            MediaCodecInfo mediaCodecInfo = codecInfos[i10];
            if (mediaCodecInfo.isEncoder()) {
                Log.d("MediaCodecCapability", "codec.name = " + mediaCodecInfo.getName(), new Object[0]);
                if (mediaCodecInfo.getName().toLowerCase(Locale.ENGLISH).contains("hevc")) {
                    z4 = true;
                }
            }
        }
        Log.d("MediaCodecCapability", O.b("isH265EncodingSupported(): ", z4), new Object[0]);
        return z4;
    }

    public static Bitmap r(Bitmap bitmap, int i10, int i11) {
        Matrix matrix = new Matrix();
        matrix.setScale((i10 * 1.0f) / bitmap.getWidth(), (i11 * 1.0f) / bitmap.getHeight(), bitmap.getWidth() / 2.0f, bitmap.getHeight() / 2.0f);
        matrix.postRotate(-90.0f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        bitmap.recycle();
        return bitmapCreateBitmap;
    }

    @Override // Ka.f
    public final boolean a() {
        return this.f4320g;
    }

    @Override // com.android.camera.effect.EffectController.a
    public final void b(int... iArr) {
        EffectController effectControllerQ = EffectController.q();
        for (int i10 : iArr) {
            if (i10 == 1) {
                this.f4319f = effectControllerQ.k();
                Log.d("LiveShotManager", "onEffectChanged: EFFECT_CHANGE_FILTER mEffectId = " + this.f4319f, new Object[0]);
                return;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0046, code lost:
    
        if (r2 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0058, code lost:
    
        if (java.lang.Math.abs(r2.f4355a - r9) >= java.lang.Math.abs(r5.f4355a - r9)) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005a, code lost:
    
        r3 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x005e, code lost:
    
        r3 = r5;
     */
    @Override // Ka.f
    @JacocoForceIgnore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int c(long j10) {
        s.c cVar;
        s sVar = this.f4311A;
        if (sVar == null) {
            Log.v("LiveShotManager", "shake detector is null");
            return 0;
        }
        s.b bVar = sVar.f4345c;
        if (bVar == null) {
            Log.v("LiveShotShakeDetector", "get detect result fail, mDetectResult is Null ");
            return 0;
        }
        synchronized (bVar) {
            int i10 = bVar.f4354a;
            cVar = null;
            if (i10 >= 0) {
                s.c cVar2 = bVar.b[i10];
                int i11 = 0;
                while (true) {
                    if (i11 >= 20) {
                        cVar = cVar2;
                        break;
                    }
                    int i12 = ((bVar.f4354a - i11) + 20) % 20;
                    if (cVar2 == null) {
                        cVar2 = null;
                    }
                    s.c cVar3 = bVar.b[i12];
                    if (cVar3 != null) {
                        if (cVar3.f4355a <= j10) {
                            break;
                        }
                        i11++;
                        cVar2 = cVar3;
                    } else {
                        cVar = cVar3;
                        break;
                    }
                }
            }
        }
        if (cVar != null) {
            return (int) cVar.b;
        }
        StringBuilder sbC = C0589l2.c(j10, "get detect result fail, timestamp: ", ", detect result: ");
        sbC.append(sVar.f4345c);
        Log.v("LiveShotShakeDetector", sbC.toString());
        return 0;
    }

    @Override // Ka.f
    @JacocoForceIgnore
    public final int d() {
        return this.f4319f;
    }

    @Override // Ka.f
    @JacocoForceIgnore
    public final boolean e() {
        float[] fArr;
        float[] fArr2 = this.f4321h;
        return fArr2 == null || (o(fArr2) && ((fArr = this.f4322i) == null || o(fArr)));
    }

    @Override // Ka.f
    @JacocoForceIgnore
    public final void f(e eVar) {
        eVar.f4297k = ((C3305a) this.f4317a.get().getAppStateMgr()).f28147c;
        LinkedBlockingQueue<e> linkedBlockingQueue = this.d;
        if (!linkedBlockingQueue.offer(eVar)) {
            linkedBlockingQueue.poll();
            linkedBlockingQueue.offer(eVar);
        }
        this.e = eVar;
    }

    public final void g(Image image) {
        La.h hVar;
        Image image2;
        long timestamp = image.getTimestamp();
        ArrayBlockingQueue<La.h> arrayBlockingQueue = this.f4337x;
        try {
            if (arrayBlockingQueue.size() >= f4310G) {
                hVar = arrayBlockingQueue.poll(30L, TimeUnit.MILLISECONDS);
                Image image3 = hVar.f4937a;
                if (image3 != null) {
                    image3.close();
                }
            } else {
                hVar = new La.h();
            }
            hVar.f4937a = image;
            hVar.b = timestamp;
            try {
                try {
                    if (arrayBlockingQueue.offer(hVar)) {
                        return;
                    }
                    La.h hVarPoll = arrayBlockingQueue.poll();
                    if (hVarPoll != null && (image2 = hVarPoll.f4937a) != null) {
                        image2.close();
                    }
                    arrayBlockingQueue.add(hVar);
                } catch (IllegalStateException e) {
                    Log.w("LiveShotManager", "addImageByteBuffer err illegalState", e);
                }
            } catch (NullPointerException e2) {
                Log.w("LiveShotManager", "addImageByteBuffer err npe", e2);
            }
        } catch (InterruptedException e4) {
            Log.w("LiveShotManager", "addImageBuffer Err", e4);
        }
    }

    public final void h() {
        Log.d("LiveShotManager", "createRenderThread ", new Object[0]);
        EGLContext eGLContext = this.f4317a.get().getModuleCallback().Cf().f27132p.f1146h;
        if (this.f4336w == null) {
            Surface surface = this.f4331r.getSurface();
            int width = l().getWidth();
            int height = l().getHeight();
            boolean z4 = C3593b.f29847h;
            Ma.b bVar = new Ma.b("LiveShotManager", eGLContext, surface, width, height, C3593b.C0436b.f29857a.w0());
            this.f4336w = bVar;
            bVar.f5223w = !this.f4314D;
            bVar.h(Float.POSITIVE_INFINITY);
            this.f4336w.start();
            this.f4336w.l();
        }
    }

    @JacocoForceIgnore
    public final void i(long j10) {
        K moduleCallback;
        C3090f c3090fCf;
        InterfaceC3306b appStateMgr;
        J j11 = this.f4317a.get();
        if (j11 == null || (moduleCallback = j11.getModuleCallback()) == null || (c3090fCf = moduleCallback.Cf()) == null || (appStateMgr = j11.getAppStateMgr()) == null) {
            return;
        }
        u(c3090fCf, appStateMgr);
        q(this.f4338y, j10);
    }

    @JacocoForceIgnore
    public final void j(boolean z4) {
        K moduleCallback;
        SensorStateManager sensorStateManagerZh;
        J j10 = this.f4317a.get();
        if (j10 == null || (moduleCallback = j10.getModuleCallback()) == null || (sensorStateManagerZh = moduleCallback.zh()) == null) {
            return;
        }
        if (!sensorStateManagerZh.d()) {
            Log.e(sensorStateManagerZh.f12681a, "setGyroscopeEnabled fail cause not init", new Object[0]);
        } else if (sensorStateManagerZh.f12677V != z4) {
            sensorStateManagerZh.f12677V = z4;
            sensorStateManagerZh.p(2, z4);
        }
    }

    public final int k(final long j10) {
        final AtomicReference atomicReference = new AtomicReference();
        AtomicInteger atomicInteger = new AtomicInteger(((C3305a) this.f4317a.get().getAppStateMgr()).f28147c);
        final AtomicReference atomicReference2 = new AtomicReference();
        this.d.forEach(new Consumer() { // from class: Ka.h
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                e eVar = (e) obj;
                AtomicReference atomicReference3 = atomicReference;
                if (eVar != null && atomicReference3.get() != null) {
                    long j11 = ((e) atomicReference3.get()).f4291c;
                    long j12 = j10;
                    if (j11 <= j12 && j12 <= eVar.f4291c) {
                        long jAbs = Math.abs(((e) atomicReference3.get()).f4291c - j12) - Math.abs(eVar.f4291c - j12);
                        AtomicReference atomicReference4 = atomicReference2;
                        if (jAbs >= 0) {
                            atomicReference4.set(eVar);
                        } else {
                            atomicReference4.set((e) atomicReference3.get());
                        }
                    }
                }
                atomicReference3.set(eVar);
            }
        });
        if (atomicReference2.get() != null) {
            atomicInteger.set(((e) atomicReference2.get()).f4297k);
        }
        return atomicInteger.get();
    }

    public final Size l() {
        WeakReference<J> weakReference = this.f4317a;
        if (weakReference == null || weakReference.get() == null) {
            Log.w("LiveShotManager", "getPreviewSize failed", new Object[0]);
            return null;
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3593b.x0()) {
            Size size = (Size) ((Camera2Module) weakReference.get()).mLoadStreamSizeBase.f28985H.get(C3470n.b.f29031a0);
            Log.d("LiveShotManager", C0644w3.j("getPreviewSize 2_5 previewSize = ", size), new Object[0]);
            return size;
        }
        Size size2 = ((Camera2Module) weakReference.get()).getImageCameraMgr().f28164C;
        Log.d("LiveShotManager", C0644w3.j("getPreviewSize previewSize = ", size2), new Object[0]);
        return w(size2);
    }

    public final Size m() {
        WeakReference<J> weakReference = this.f4317a;
        if (weakReference == null || weakReference.get() == null) {
            Log.w("LiveShotManager", "getVideoSize failed", new Object[0]);
            return null;
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (!C3593b.x0()) {
            Size size = ((Camera2Module) weakReference.get()).mLoadStreamSizeBase.f28980C;
            Log.d("LiveShotManager", C0644w3.j("getVideoSize videoSize = ", size), new Object[0]);
            return w(size);
        }
        Size size2 = (Size) ((Camera2Module) weakReference.get()).mLoadStreamSizeBase.f28985H.get(C3470n.b.f29031a0);
        Size size3 = new Size(size2.getHeight(), size2.getWidth());
        Log.d("LiveShotManager", C0644w3.j("getVideoSize 2_5 videoSize = ", size3), new Object[0]);
        return size3;
    }

    @Nullable
    public final Surface n() {
        K moduleCallback;
        C3090f c3090fCf;
        WeakReference<J> weakReference = this.f4317a;
        J j10 = weakReference.get();
        if (j10 == null || (moduleCallback = j10.getModuleCallback()) == null || (c3090fCf = moduleCallback.Cf()) == null) {
            return null;
        }
        if (weakReference.get().getModuleState().isDeparted()) {
            Log.w("LiveShotManager", "initImageReader Failed: mModule isDeparted", new Object[0]);
            return null;
        }
        String strO = c3090fCf.o();
        this.f4314D = c3090fCf.o().startsWith(XmlOptions.GENERATE_JAVA_15);
        StringBuilder sbI = N.i("initImageReader eglVersion = ", strO, " , supportEGLYUVExt = ");
        sbI.append(this.f4314D);
        Log.w("LiveShotManager", sbI.toString(), new Object[0]);
        if (this.f4329p == null) {
            HandlerThread handlerThread = new HandlerThread("LiveShotStream");
            this.f4329p = handlerThread;
            handlerThread.start();
        }
        if (this.f4330q == null) {
            this.f4330q = new Handler(this.f4329p.getLooper());
        }
        ImageReader imageReader = this.f4331r;
        int i10 = f4310G;
        if (imageReader == null) {
            Log.d("LiveShotManager", "initImageReaderStream", new Object[0]);
            if (this.f4339z) {
                this.f4331r = ImageReader.newInstance(l().getWidth(), l().getHeight(), 34, 2, 256L);
                Log.d("LiveShotManager", "createImageReader eis w*h " + this.f4331r.getWidth() + "x" + this.f4331r.getHeight() + ",format = " + this.f4331r.getImageFormat() + ",maxImages = " + this.f4331r.getImageFormat(), new Object[0]);
            } else {
                boolean z4 = this.f4314D;
                int i11 = z4 ? 35 : 1;
                int i12 = z4 ? i10 + 2 : 2;
                int width = z4 ? l().getWidth() : (int) Math.ceil(l().getWidth() * 0.5f);
                int height = this.f4314D ? l().getHeight() : (int) Math.ceil(l().getHeight() * 0.75f);
                this.f4331r = ImageReader.newInstance(width, height, i11, i12);
                StringBuilder sb2 = new StringBuilder("createImageReader supportEGLYUVExt = ");
                sb2.append(this.f4314D);
                sb2.append("w*h ");
                sb2.append(width);
                sb2.append("x");
                androidx.concurrent.futures.a.h(sb2, height, ",format = ", i11, ",maxImages = ");
                sb2.append(i12);
                Log.d("LiveShotManager", sb2.toString(), new Object[0]);
            }
            this.f4331r.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: Ka.k
                @Override // android.media.ImageReader.OnImageAvailableListener
                public final void onImageAvailable(ImageReader imageReader2) {
                    La.d dVar;
                    r rVar = this.f4302a;
                    if (rVar.f4331r == null) {
                        Log.w("LiveShotManager", "mImageReaderStream = null，return", new Object[0]);
                        return;
                    }
                    Image imageAcquireLatestImage = null;
                    try {
                        try {
                            imageAcquireLatestImage = imageReader2.acquireLatestImage();
                            if (imageAcquireLatestImage != null) {
                                b bVar = rVar.f4318c;
                                if (bVar == null || (dVar = bVar.b) == null || !dVar.f4870n) {
                                    imageAcquireLatestImage.close();
                                    if (rVar.f4314D || rVar.f4339z) {
                                        return;
                                    }
                                } else {
                                    if (rVar.f4339z) {
                                        rVar.i(imageAcquireLatestImage.getTimestamp());
                                        rVar.f4335v.queueInputImage(imageAcquireLatestImage);
                                    } else if (rVar.f4314D) {
                                        rVar.g(imageAcquireLatestImage);
                                    } else {
                                        Image imageDequeueInputImage = rVar.f4335v.dequeueInputImage();
                                        imageDequeueInputImage.setTimestamp(imageAcquireLatestImage.getTimestamp());
                                        long jCurrentTimeMillis = System.currentTimeMillis();
                                        JniGraphicBuffer.copyHWBufferRGBAToYUV(imageAcquireLatestImage.getHardwareBuffer(), imageDequeueInputImage.getHardwareBuffer());
                                        int iCurrentTimeMillis = (int) (System.currentTimeMillis() - jCurrentTimeMillis);
                                        if (iCurrentTimeMillis >= 10) {
                                            Log.w("LiveShotManager", "RGBAToYUVHardwareBuffer dtime = " + iCurrentTimeMillis + "Ms", new Object[0]);
                                        }
                                        rVar.f4335v.queueInputImage(imageDequeueInputImage);
                                    }
                                    if (rVar.f4314D || rVar.f4339z) {
                                        return;
                                    }
                                }
                            } else if (imageAcquireLatestImage == null || rVar.f4314D || rVar.f4339z) {
                                return;
                            }
                        } catch (Exception e) {
                            Log.w("LiveShotManager", "ImageReader Stream onImageAvailable  err", e);
                            if (0 == 0 || rVar.f4314D || rVar.f4339z) {
                                return;
                            }
                        }
                        imageAcquireLatestImage.close();
                    } catch (Throwable th2) {
                        if (0 != 0 && !rVar.f4314D && !rVar.f4339z) {
                            imageAcquireLatestImage.close();
                        }
                        throw th2;
                    }
                }
            }, this.f4330q);
        }
        if (this.f4332s == null) {
            HandlerThread handlerThread2 = new HandlerThread("LiveShotCache");
            this.f4332s = handlerThread2;
            handlerThread2.start();
        }
        if (this.f4333t == null) {
            this.f4333t = new Handler(this.f4332s.getLooper());
        }
        if (this.f4334u == null) {
            Log.d("LiveShotManager", "initImageReaderCache", new Object[0]);
            ImageReader imageReaderNewInstance = ImageReader.newInstance(l().getWidth(), l().getHeight(), this.f4339z ? 34 : 35, i10 + 2);
            this.f4334u = imageReaderNewInstance;
            imageReaderNewInstance.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: Ka.l
                @Override // android.media.ImageReader.OnImageAvailableListener
                public final void onImageAvailable(ImageReader imageReader2) {
                    La.d dVar;
                    r rVar = this.f4303a;
                    if (rVar.f4334u == null) {
                        Log.w("LiveShotManager", "mImageReaderCache = null，return", new Object[0]);
                        return;
                    }
                    try {
                        Image imageAcquireLatestImage = imageReader2.acquireLatestImage();
                        if (imageAcquireLatestImage != null) {
                            b bVar = rVar.f4318c;
                            if (bVar == null || (dVar = bVar.b) == null || !dVar.f4870n) {
                                imageAcquireLatestImage.close();
                            } else {
                                rVar.g(imageAcquireLatestImage);
                            }
                        }
                    } catch (Exception e) {
                        Log.w("LiveShotManager", "ImageReader Cache onImageAvailable  err", e);
                    }
                }
            }, this.f4333t);
            this.f4335v = ImageWriter.newInstance(this.f4334u.getSurface(), 2);
        }
        return this.f4331r.getSurface();
    }

    public final void q(Q0.e eVar, long j10) {
        long j11;
        boolean z4;
        long jGlFenceSync;
        Ma.b bVar;
        b bVar2 = this.f4318c;
        if (bVar2 != null) {
            if ((C3294f.t() || Z.a.f().K() || (Q1.e.c().d() && !C3294f.u())) && !com.android.camera.data.data.o.J()) {
                j11 = j10;
                z4 = true;
            } else {
                j11 = j10;
                z4 = false;
            }
            int iK = k(j11);
            boolean z7 = C3593b.f29847h;
            boolean zW0 = C3593b.C0436b.f29857a.w0();
            K moduleCallback = this.f4317a.get().getModuleCallback();
            if (moduleCallback == null) {
                Log.w("LiveShotManager", "moduleCallback is null", new Object[0]);
                return;
            }
            C3090f c3090fCf = moduleCallback.Cf();
            if (c3090fCf == null) {
                Log.w("LiveShotManager", "renderEngine is null", new Object[0]);
                return;
            }
            float[] fArrC = c3090fCf.c();
            if (C3294f.t()) {
                eVar.f7955c = fArrC;
            }
            if (!zW0 || this.f4339z || C3593b.x0()) {
                jGlFenceSync = 0;
            } else {
                MIGL.glBindFramebuffer(0);
                if (this.f4327n == null) {
                    this.f4327n = new Ke.a(De.e.b);
                }
                C2341f c2341f = eVar.d;
                int i10 = c2341f.f22005c;
                int i11 = c2341f.d;
                this.f4325l.set(0, 0, i10, i11);
                Ce.b bVar3 = this.f4324k;
                if (bVar3 == null) {
                    this.f4324k = new Ce.b(i10, i11);
                    LogRE.d("LiveShotManager", "initFrameBuffer new: " + this.f4324k);
                } else if (bVar3.d.getWidth() != i10 || this.f4324k.d.getHeight() != i11) {
                    this.f4324k.e();
                    this.f4324k = new Ce.b(i10, i11);
                    LogRE.d("LiveShotManager", "initFrameBuffer resize: " + this.f4324k);
                }
                Ke.a aVar = this.f4327n;
                int iB = eVar.d.b();
                Ge.a aVar2 = eVar.f7956f;
                int i12 = this.f4324k.f1719c[0];
                Ge.a aVar3 = eVar.f7957g;
                C2341f c2341f2 = eVar.d;
                int i13 = c2341f2.f22005c;
                int i14 = c2341f2.d;
                Ge.h hVar = this.f4326m;
                aVar.a(iB, aVar2, i12, aVar3, i13, i14, hVar.e, this.f4325l, hVar);
                jGlFenceSync = GLES30.glFenceSync(37143, 0);
            }
            long j12 = jGlFenceSync;
            if (!zW0) {
                b.a aVarB = EffectController.q().b();
                boolean zK = Z.a.f().K();
                if (bVar2.b != null) {
                    b.C0075b c0075b = bVar2.f4280i;
                    c0075b.getClass();
                    c0075b.a(eVar.d, eVar.f7955c, eVar.b);
                    b.C0075b c0075b2 = bVar2.f4280i;
                    c0075b2.f5229j = iK;
                    c0075b2.f5230k = z4;
                    c0075b2.f5232m = zK;
                    c0075b2.f5228B = aVarB;
                    La.d dVar = bVar2.b;
                    synchronized (dVar) {
                        if (dVar.f4871o && dVar.f4870n && (bVar = dVar.f4904A) != null) {
                            bVar.d(c0075b2, j10, 0L);
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            b.a aVarB2 = EffectController.q().b();
            Ce.b bVar4 = this.f4324k;
            Object obj = this.f4328o;
            boolean zK2 = Z.a.f().K();
            b bVar5 = this.f4318c;
            if (bVar5 != null) {
                b.C0075b c0075b3 = bVar5.f4280i;
                c0075b3.getClass();
                c0075b3.a(eVar.d, eVar.f7955c, eVar.b);
                c0075b3.f5229j = iK;
                c0075b3.f5230k = z4;
                c0075b3.f5227A = bVar4;
                c0075b3.f5245z = obj;
                c0075b3.f5244y = true;
                c0075b3.f5232m = zK2;
                c0075b3.f5228B = aVarB2;
                Ma.b bVar6 = this.f4336w;
                if (bVar6 == null || C3593b.x0()) {
                    return;
                }
                bVar6.d(c0075b3, j10, j12);
            }
        }
    }

    public final void s() {
        WeakReference<J> weakReference = this.f4317a;
        if (weakReference.get().getModuleCallback() == null || weakReference.get().getModuleCallback().Cf() == null) {
            return;
        }
        weakReference.get().getModuleCallback().Cf().t(new W2(this, 3));
    }

    public final void t() {
        Log.d("LiveShotManager", "releaseImageReader E", new Object[0]);
        Handler handler = this.f4330q;
        if (handler != null) {
            handler.post(new RunnableC0650y(this, 7));
        }
        HandlerThread handlerThread = this.f4329p;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
        this.f4329p = null;
        this.f4330q = null;
        ImageReader imageReader = this.f4334u;
        if (imageReader != null) {
            imageReader.close();
        }
        this.f4334u = null;
        Log.d("LiveShotManager", "mImageReaderCache closed", new Object[0]);
        HandlerThread handlerThread2 = this.f4332s;
        if (handlerThread2 != null) {
            handlerThread2.quitSafely();
        }
        this.f4332s = null;
        this.f4333t = null;
        ImageWriter imageWriter = this.f4335v;
        if (imageWriter != null) {
            try {
                imageWriter.close();
            } catch (IllegalStateException e) {
                Log.e("LiveShotManager", "Error closing ImageWriter: " + e.getMessage(), new Object[0]);
            }
        }
        this.f4335v = null;
        Log.d("LiveShotManager", "releaseImageReader X", new Object[0]);
    }

    public final void u(e0 e0Var, InterfaceC3306b interfaceC3306b) {
        float[] fArrC = e0Var.c();
        Rect rectA = e0Var.a();
        Q0.e eVar = this.f4338y;
        eVar.a(null, fArrC, rectA);
        if (!C3294f.z() || C3299k.g()) {
            return;
        }
        int i10 = ((C3305a) interfaceC3306b).f28150h;
        android.opengl.Matrix.translateM(eVar.f7955c, 0, 0.5f, 0.5f, 0.0f);
        android.opengl.Matrix.rotateM(eVar.f7955c, 0, i10, 0.0f, 0.0f, 1.0f);
        android.opengl.Matrix.translateM(eVar.f7955c, 0, -0.5f, -0.5f, 0.0f);
    }

    public final void v(boolean z4) {
        Log.d("LiveShotManager", O.b("stopLiveShot E ", z4), new Object[0]);
        boolean z7 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        if (C3593b.x0()) {
            PostProcServiceClient.getInstance().close();
        }
        this.f4320g = false;
        synchronized (this.b) {
            try {
                b bVar = this.f4318c;
                if (bVar != null) {
                    if (z4) {
                        Log.d("CircularMediaRecorder", "moduleSwitched(): E", new Object[0]);
                        La.d dVar = bVar.b;
                        if (dVar != null) {
                            dVar.o();
                        }
                        La.a aVar = bVar.f4276c;
                        if (aVar != null) {
                            aVar.o();
                        }
                        Log.d("CircularMediaRecorder", "moduleSwitched(): X", new Object[0]);
                    }
                    this.f4318c.n(z4);
                    if (z4) {
                        this.f4318c.k();
                        this.f4318c = null;
                        s();
                        t();
                        Surface surface = this.f4323j;
                        if (surface != null) {
                            surface.release();
                        }
                        this.f4323j = null;
                        Ma.b bVar2 = this.f4336w;
                        if (bVar2 != null) {
                            bVar2.f();
                            this.f4336w = null;
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        EffectController.q().G(this);
        if (c3593b.v0()) {
            x(this.f4320g);
        } else {
            j(false);
        }
        u.a aVar2 = this.f4316F;
        if (aVar2 != null) {
            aVar2.f4361a.e = null;
        }
        Log.d("LiveShotManager", O.b("stopLiveShot X ", z4), new Object[0]);
    }

    public final Size w(Size size) {
        if (!this.f4339z) {
            return size;
        }
        int width = (int) (size.getWidth() * 0.93333334f);
        int height = (int) (size.getHeight() * 0.93333334f);
        Log.d("LiveShotManager", B2.e(width, height, "wEis = ", ", hEis = "), new Object[0]);
        Size size2 = new Size(width, height);
        Log.d("LiveShotManager", "srcSize = " + size + "，toEisSize = " + size2, new Object[0]);
        return size2;
    }

    public final void x(boolean z4) {
        K moduleCallback;
        SensorStateManager sensorStateManagerZh;
        J j10 = this.f4317a.get();
        if (j10 == null || (moduleCallback = j10.getModuleCallback()) == null || (sensorStateManagerZh = moduleCallback.zh()) == null) {
            return;
        }
        boolean zD = sensorStateManagerZh.d();
        String str = sensorStateManagerZh.f12681a;
        if (!zD) {
            Log.e(str, "setLiveShotShakeEnabled fail cause not init", new Object[0]);
        } else if (sensorStateManagerZh.f12678W != z4) {
            sensorStateManagerZh.f12678W = z4;
            int i10 = sensorStateManagerZh.f12717w ? 2 : 10;
            if (!z4 && (sensorStateManagerZh.f12680Z & i10) != 0) {
                sensorStateManagerZh.o(i10);
            } else if (!z4 || (sensorStateManagerZh.f12680Z & i10) == i10) {
                Log.d(str, "update sensor %d, enable %b", Integer.valueOf(i10), Boolean.valueOf(z4));
            } else {
                sensorStateManagerZh.g(i10, true);
            }
        }
        s sVar = this.f4311A;
        if (sVar != null) {
            sVar.f4349i = z4;
            Log.v("LiveShotShakeDetector", "set enable: " + sVar.f4349i);
        }
    }
}
