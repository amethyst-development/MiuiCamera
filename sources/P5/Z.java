package P5;

import A.B2;
import A.C0542c0;
import A.C0570h3;
import A.C0589l2;
import A.C0594m2;
import A.C0644w3;
import A.G2;
import A.H1;
import A.J3;
import A.N2;
import A.R2;
import A.RunnableC0621s0;
import L0.C0927t;
import P5.AbstractC0984a;
import We.k;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraConstrainedHighSpeedCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.impl.CameraMetadataNative;
import android.hardware.camera2.params.HighSpeedVideoConfiguration;
import android.hardware.camera2.params.MeteringRectangle;
import android.hardware.camera2.params.OutputConfiguration;
import android.location.Location;
import android.media.Image;
import android.media.ImageReader;
import android.media.ImageWriter;
import android.os.Build;
import android.os.Handler;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Range;
import android.util.Size;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import androidx.annotation.NonNull;
import androidx.core.math.MathUtils;
import androidx.work.WorkRequest;
import c0.C1411c;
import com.android.camera.b;
import com.android.camera.fragment.beauty.C1497p;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.DumpTrace;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.android.camera.log.LogK;
import com.android.camera.log.LogP;
import com.android.camera.module.C1556t;
import com.android.camera.module.Camera2Module;
import com.android.camera.module.loader.camera2.FocusTask;
import com.android.camera2.compat.MiCameraCompat;
import com.xiaomi.camera.mivi.MIVICaptureManager;
import com.xiaomi.camera.mivi.PostProcServiceClient;
import com.xiaomi.camera.mivi.mtk.OfflineSessionManager;
import com.xiaomi.camera.mivi.util.LogPrefixUtil;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase;
import com.xiaomi.onetrack.util.ab;
import com.xiaomi.protocol.IImageReaderParameterSets;
import d5.C2199c;
import d6.C2215h;
import d6.C2217j;
import defpackage.C0491;
import e6.C2259c;
import hc.C2698a;
import io.reactivex.Completable;
import j6.C2797b;
import j6.C2801f;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import l0.C2862b;
import o0.C3074b;
import org.json.JSONObject;
import r9.C3231b;
import s0.C3290b;
import v9.C3497a;
import w7.C3593b;
import w7.C3594c;
import x9.C3627b;
import x9.EnumC3628c;
import z9.C3766a;

/* JADX INFO: loaded from: classes2.dex */
public final class Z extends AbstractC0984a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public CaptureRequest.Builder f6862A;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public final g f6863A0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public CaptureRequest f6864B;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public final h f6865B0;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final AtomicBoolean f6866C;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public long f6867C0;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final G0 f6868D;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public da.f f6869D0;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final C0996g f6870E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public G f6871F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public Range<Integer> f6872G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f6873H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public int f6874I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public boolean f6875J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public int f6876K;
    public int L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public volatile boolean f6877M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public int f6878N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public int f6879O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public final CountDownLatch f6880P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f6881Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public final ArrayList f6882R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public final SparseArray<Y5.e> f6883S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final Object f6884T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public AbstractC1001i0 f6885U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final ConcurrentLinkedDeque<AbstractC1001i0> f6886V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final ConcurrentLinkedDeque<AbstractC1001i0> f6887W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public long f6888X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public long f6889Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f6890Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f6891a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final Object f6892b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final Object f6893c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final int f6894d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final int f6895e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f6896f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f6897g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f6898h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public long f6899i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f6900j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public long f6901k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final HashMap<Integer, Boolean> f6902l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public a1 f6903m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public boolean f6904n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public int f6905o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final ArrayList f6906p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public volatile boolean f6907q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f6908r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final L3.o f6909r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Handler f6910s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final a f6911s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Handler f6912t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public final b f6913t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Y f6914u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final c f6915u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final C3627b f6916v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final d f6917v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public CameraCaptureSession f6918w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final ImageReader.OnImageAvailableListener f6919w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public volatile boolean f6920x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public final e f6921x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public i f6922y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final f f6923y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final k f6924z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final ImageReader.OnImageAvailableListener f6925z0;

    public class a implements ImageReader.OnImageAvailableListener {
        public a() {
        }

        @Override // android.media.ImageReader.OnImageAvailableListener
        public final void onImageAvailable(ImageReader imageReader) {
            AbstractC1001i0 abstractC1001i0Peek;
            Image imageAcquireNextImage = imageReader.acquireNextImage();
            if (imageAcquireNextImage == null) {
                Log.w("MiCamera2", "onImageAvailable: null main image", new Object[0]);
                return;
            }
            LogK.d("MiCamera2", "onImageAvailable: main timestamp = " + imageAcquireNextImage.getTimestamp());
            boolean z4 = C3593b.f29847h;
            if (!C3593b.C0436b.f29857a.e.J3()) {
                L3.l.g().c("shot_device_capture");
            }
            synchronized (Z.this.f6892b0) {
                try {
                    if (Z.this.s2()) {
                        abstractC1001i0Peek = Z.this.f6885U;
                    } else {
                        abstractC1001i0Peek = Z.this.f6886V.peek();
                        if (abstractC1001i0Peek instanceof C0) {
                            long timestamp = imageAcquireNextImage.getTimestamp();
                            P9.o oVar = ((C0) abstractC1001i0Peek).f6510v;
                            if (timestamp != (oVar == null ? 0L : oVar.e)) {
                                ConcurrentLinkedDeque<AbstractC1001i0> concurrentLinkedDeque = Z.this.f6886V;
                                Iterator<AbstractC1001i0> it = concurrentLinkedDeque.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        abstractC1001i0Peek = concurrentLinkedDeque.pollFirst();
                                        break;
                                    }
                                    abstractC1001i0Peek = it.next();
                                    if (abstractC1001i0Peek instanceof C0) {
                                        P9.o oVar2 = ((C0) abstractC1001i0Peek).f6510v;
                                        if ((oVar2 == null ? 0L : oVar2.e) == imageAcquireNextImage.getTimestamp()) {
                                            it.remove();
                                            break;
                                        }
                                    }
                                }
                            } else {
                                Z.this.f6886V.removeFirst();
                            }
                        } else if (abstractC1001i0Peek instanceof C1005k0) {
                            Log.d("MiCamera2", "repeating request is ongoing", new Object[0]);
                        } else if (abstractC1001i0Peek instanceof AbstractC0985a0) {
                            if (((AbstractC0985a0) abstractC1001i0Peek).B() != imageAcquireNextImage.getTimestamp()) {
                                abstractC1001i0Peek = Z.y1(Z.this, imageAcquireNextImage);
                            }
                            Log.d("MiCamera2", "MIVI2.0 request, peek a correct shot: " + abstractC1001i0Peek, new Object[0]);
                            if (abstractC1001i0Peek == null) {
                                MIVICaptureManager.putPendingEarlyImage(imageAcquireNextImage);
                            }
                        } else if (abstractC1001i0Peek instanceof J0) {
                            Log.d("MiCamera2", "Mtk MIVI2.0 request is ongoing", new Object[0]);
                            abstractC1001i0Peek = Z.w1(Z.this, imageAcquireNextImage);
                            LogK.d("MiCamera2", "onImageAvailable: main shot:" + abstractC1001i0Peek);
                        } else {
                            Z.this.f6886V.removeFirst();
                        }
                        Z.this.x2(true);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (abstractC1001i0Peek != null) {
                abstractC1001i0Peek.j(imageAcquireNextImage, 0);
            } else {
                imageAcquireNextImage.close();
                Log.w("MiCamera2", "onImageAvailable: NO main image processor!", new Object[0]);
            }
        }
    }

    public class b implements ImageReader.OnImageAvailableListener {
        public b() {
        }

        @Override // android.media.ImageReader.OnImageAvailableListener
        @JacocoIgnore(ignore = false, key = "isSupportMIVI2InMTK", type = 0)
        public final void onImageAvailable(ImageReader imageReader) {
            Image imageAcquireNextImage = imageReader.acquireNextImage();
            if (imageAcquireNextImage == null) {
                Log.w("MiCamera2", "onImageAvailable: null jpeg image", new Object[0]);
                return;
            }
            LogK.d("MiCamera2", "onImageAvailable: jpeg timestamp = " + imageAcquireNextImage.getTimestamp());
            synchronized (Z.this.f6892b0) {
                if (Z.this.s2()) {
                    Log.e("MiCamera2", "onImageAvailable: NO match shotInstance", new Object[0]);
                    imageAcquireNextImage.close();
                    return;
                }
                AbstractC1001i0 abstractC1001i0W1 = Z.w1(Z.this, imageAcquireNextImage);
                LogK.d("MiCamera2", "onImageAvailable: jpeg shot:" + abstractC1001i0W1);
                if (abstractC1001i0W1 != null) {
                    abstractC1001i0W1.j(imageAcquireNextImage, 0);
                } else {
                    imageAcquireNextImage.close();
                    Log.w("MiCamera2", "onImageAvailable: No match shotInstance", new Object[0]);
                }
            }
        }
    }

    public class c implements ImageReader.OnImageAvailableListener {
        public c() {
        }

        @Override // android.media.ImageReader.OnImageAvailableListener
        @JacocoIgnore(ignore = false, key = "isSupportMIVI2InMTK", type = 0)
        public final void onImageAvailable(ImageReader imageReader) {
            Image imageAcquireNextImage = imageReader.acquireNextImage();
            if (imageAcquireNextImage == null) {
                Log.w("MiCamera2", "onImageAvailable: null bokeh image", new Object[0]);
                return;
            }
            LogK.d("MiCamera2", "onImageAvailable: bokeh timestamp = " + imageAcquireNextImage.getTimestamp());
            synchronized (Z.this.f6892b0) {
                if (Z.this.s2()) {
                    Log.e("MiCamera2", "onImageAvailable: NO match shotInstance", new Object[0]);
                    imageAcquireNextImage.close();
                    return;
                }
                AbstractC1001i0 abstractC1001i0W1 = Z.w1(Z.this, imageAcquireNextImage);
                LogK.d("MiCamera2", "onImageAvailable: bokeh shot:" + abstractC1001i0W1);
                if (abstractC1001i0W1 != null) {
                    abstractC1001i0W1.j(imageAcquireNextImage, 4);
                } else {
                    imageAcquireNextImage.close();
                    Log.w("MiCamera2", "onImageAvailable: No match shotInstance", new Object[0]);
                }
            }
        }
    }

    public class d implements ImageReader.OnImageAvailableListener {
        public d() {
        }

        @Override // android.media.ImageReader.OnImageAvailableListener
        @JacocoIgnore(ignore = false, key = "isSupportMIVI2InMTK", type = 0)
        public final void onImageAvailable(ImageReader imageReader) {
            AbstractC1001i0 abstractC1001i0W1;
            Image imageAcquireNextImage = imageReader.acquireNextImage();
            if (imageAcquireNextImage == null) {
                Log.w("MiCamera2", "onImageAvailable: null tuning image", new Object[0]);
                return;
            }
            LogK.d("MiCamera2", "onImageAvailable: tuning timestamp = " + imageAcquireNextImage.getTimestamp());
            synchronized (Z.this.f6892b0) {
                try {
                    if (Z.this.s2()) {
                        abstractC1001i0W1 = Z.this.f6885U;
                    } else {
                        abstractC1001i0W1 = Z.w1(Z.this, imageAcquireNextImage);
                        LogK.d("MiCamera2", "onImageAvailable: tuning shot:" + abstractC1001i0W1);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (abstractC1001i0W1 != null) {
                abstractC1001i0W1.j(imageAcquireNextImage, 5);
            } else {
                imageAcquireNextImage.close();
                Log.w("MiCamera2", "onImageAvailable: No match shotInstance", new Object[0]);
            }
        }
    }

    public class e implements ImageReader.OnImageAvailableListener {
        public e() {
        }

        @Override // android.media.ImageReader.OnImageAvailableListener
        @JacocoIgnore(ignore = false, key = "isSupportMIVI2InMTK", type = 0)
        public final void onImageAvailable(ImageReader imageReader) {
            AbstractC1001i0 next;
            Image imageAcquireNextImage = imageReader.acquireNextImage();
            if (imageAcquireNextImage == null) {
                Log.w("MiCamera2", "onImageAvailable: null quickview image", new Object[0]);
                return;
            }
            Log.d("MiCamera2", "onImageAvailable: quickview timestamp = " + imageAcquireNextImage.getTimestamp(), new Object[0]);
            synchronized (Z.this.f6893c0) {
                if (Z.this.f6887W.isEmpty()) {
                    Log.e("MiCamera2", "onImageAvailable: mMiCamera2QuickViewQueue isEmpty", new Object[0]);
                    imageAcquireNextImage.close();
                    return;
                }
                Z z4 = Z.this;
                Iterator<AbstractC1001i0> it = z4.f6887W.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (next instanceof J0) {
                        J0 j02 = (J0) next;
                        j02.f7488w = z4.f6924z.c();
                        if (j02.B() == imageAcquireNextImage.getTimestamp()) {
                            break;
                        }
                    }
                }
                LogK.d("MiCamera2", "onImageAvailable: quickview shot:" + next);
                if (next == null) {
                    imageAcquireNextImage.close();
                    Log.w("MiCamera2", "onImageAvailable: No match shotInstance", new Object[0]);
                    return;
                }
                next.j(imageAcquireNextImage, 6);
                Z.this.f6887W.pollFirst();
                LogK.d("MiCamera2", "onImageAvailable: mMiCamera2QuickViewQueue.poll, size:" + Z.this.f6887W.size());
            }
        }
    }

    public class f implements ImageReader.OnImageAvailableListener {
        public f() {
        }

        @Override // android.media.ImageReader.OnImageAvailableListener
        @JacocoIgnore(ignore = false, key = "isSupportMIVI2InMTK", type = 0)
        public final void onImageAvailable(ImageReader imageReader) {
            AbstractC0985a0 abstractC0985a0Y1;
            Image imageAcquireNextImage = imageReader.acquireNextImage();
            if (imageAcquireNextImage == null) {
                Log.w("MiCamera2", "onImageAvailable: null raw image", new Object[0]);
                return;
            }
            LogK.d("MiCamera2", "onImageAvailable: raw timestamp = " + imageAcquireNextImage.getTimestamp());
            boolean z4 = C3593b.f29847h;
            if (!C3593b.C0436b.f29857a.e.J3()) {
                AbstractC1001i0 abstractC1001i0 = Z.this.f6885U;
                if ((abstractC1001i0 instanceof AbstractC0985a0) && ((AbstractC0985a0) abstractC1001i0).B() != imageAcquireNextImage.getTimestamp() && !Z.this.s2() && (abstractC0985a0Y1 = Z.y1(Z.this, imageAcquireNextImage)) != null) {
                    abstractC1001i0 = abstractC0985a0Y1;
                }
                Z.this.getClass();
                Z.U1(abstractC1001i0, "raw", imageAcquireNextImage, 3);
                return;
            }
            synchronized (Z.this.f6892b0) {
                if (Z.this.s2()) {
                    Log.e("MiCamera2", "onImageAvailable: No match shotInstance", new Object[0]);
                    imageAcquireNextImage.close();
                    return;
                }
                AbstractC1001i0 abstractC1001i0W1 = Z.w1(Z.this, imageAcquireNextImage);
                LogK.d("MiCamera2", "onImageAvailable: raw shot:" + abstractC1001i0W1);
                if (abstractC1001i0W1 != null) {
                    abstractC1001i0W1.j(imageAcquireNextImage, 3);
                } else {
                    imageAcquireNextImage.close();
                    Log.w("MiCamera2", "onImageAvailable: No match shotInstance!", new Object[0]);
                }
            }
        }
    }

    public class g implements ImageReader.OnImageAvailableListener {
        public g() {
        }

        @Override // android.media.ImageReader.OnImageAvailableListener
        @JacocoIgnore(ignore = false, key = "!supportAlgoUp", type = 0)
        public final void onImageAvailable(@NonNull ImageReader imageReader) {
            Image imageAcquireNextImage = imageReader.acquireNextImage();
            if (imageAcquireNextImage == null) {
                Log.w("MiCamera2", "onImageAvailable: null depth image", new Object[0]);
                return;
            }
            LogK.d("MiCamera2", "onImageAvailable: depth timestamp = " + imageAcquireNextImage.getTimestamp());
            boolean z4 = C3593b.f29847h;
            if (!C3593b.C0436b.f29857a.e.J3()) {
                Z.U1(Z.this.f6885U, "depth", imageAcquireNextImage, 2);
                return;
            }
            synchronized (Z.this.f6892b0) {
                if (Z.this.s2()) {
                    Log.e("MiCamera2", "onImageAvailable: No match shotInstance", new Object[0]);
                    imageAcquireNextImage.close();
                    return;
                }
                AbstractC1001i0 abstractC1001i0W1 = Z.w1(Z.this, imageAcquireNextImage);
                LogK.d("MiCamera2", "onImageAvailable: depth shot:" + abstractC1001i0W1);
                if (abstractC1001i0W1 != null) {
                    abstractC1001i0W1.j(imageAcquireNextImage, 2);
                } else {
                    imageAcquireNextImage.close();
                    Log.w("MiCamera2", "onImageAvailable: No match shotInstance", new Object[0]);
                }
            }
        }
    }

    public class h implements ImageReader.OnImageAvailableListener {
        public h() {
        }

        @Override // android.media.ImageReader.OnImageAvailableListener
        @JacocoIgnore(ignore = false, key = "!supportAlgoUp", type = 0)
        public final void onImageAvailable(ImageReader imageReader) {
            Z.U1(Z.this.f6885U, "portrait", imageReader.acquireNextImage(), 1);
        }
    }

    public class i extends CameraCaptureSession.StateCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f6934a;
        public WeakReference<AbstractC0984a.d> b;

        public i(int i10, AbstractC0984a.d dVar) {
            this.f6934a = i10;
            this.b = new WeakReference<>(dVar);
        }

        public final void a() {
            WeakReference<AbstractC0984a.d> weakReference;
            AbstractC0984a.d dVar;
            Z z4 = Z.this;
            if (z4.f6882R.isEmpty()) {
                if (this.f6934a != z4.f6876K || (weakReference = this.b) == null || (dVar = weakReference.get()) == null) {
                    return;
                }
                dVar.onPreviewSessionSuccess(z4.q());
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        @JacocoForceIgnore
        public final void onClosed(@NonNull CameraCaptureSession cameraCaptureSession) {
            WeakReference<AbstractC0984a.d> weakReference;
            AbstractC0984a.d dVar;
            Log.e("MiCamera2", "onClosed: id=" + this.f6934a + " sessionId=" + Z.this.f6876K + ";session = " + cameraCaptureSession, new Object[0]);
            if (this.f6934a == Z.this.f6876K && (weakReference = this.b) != null && (dVar = weakReference.get()) != null) {
                dVar.onPreviewSessionClosed(cameraCaptureSession);
            }
            Z.this.f6920x = true;
            Z z4 = Z.this;
            z4.f6905o0 = 2;
            z4.f6918w = null;
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        @JacocoForceIgnore
        public final void onConfigureFailed(@NonNull CameraCaptureSession cameraCaptureSession) {
            WeakReference<AbstractC0984a.d> weakReference;
            AbstractC0984a.d dVar;
            StringBuilder sb2 = new StringBuilder("onConfigureFailed: id=");
            int i10 = this.f6934a;
            sb2.append(i10);
            sb2.append(" sessionId=");
            Z z4 = Z.this;
            sb2.append(z4.f6876K);
            LogK.e("MiCamera2", sb2.toString());
            if (i10 != z4.f6876K || (weakReference = this.b) == null || (dVar = weakReference.get()) == null) {
                return;
            }
            dVar.onPreviewSessionFailed(cameraCaptureSession);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public final void onConfigured(@NonNull CameraCaptureSession cameraCaptureSession) {
            boolean z4;
            int i10 = this.f6934a;
            Z z7 = Z.this;
            if (i10 == z7.f6876K) {
                synchronized (z7.f6884T) {
                    try {
                        Z.this.f6905o0 = 0;
                        LogK.i("MiCamera2", "onConfigured: id = " + this.f6934a + ", session = " + cameraCaptureSession + ", Reprocessable = " + cameraCaptureSession.isReprocessable());
                        String id2 = cameraCaptureSession.getDevice().getId();
                        L3.l lVarG = L3.l.g();
                        StringBuilder sb2 = new StringBuilder("4:[HAL]createCaptureSession@");
                        sb2.append(id2);
                        lVarG.c(sb2.toString());
                        L3.l lVarG2 = L3.l.g();
                        synchronized (lVarG2.e) {
                            z4 = lVarG2.d;
                        }
                        if (z4) {
                            L3.l.g().m("5:captureSessionReady2startPreview");
                        }
                        Z.this.f6918w = cameraCaptureSession;
                        if (cameraCaptureSession.isReprocessable()) {
                            Z z10 = Z.this;
                            G0 g02 = z10.f6868D;
                            Surface inputSurface = z10.f6918w.getInputSurface();
                            Handler handler = Z.this.f6910s;
                            ImageWriter imageWriter = g02.f6534m;
                            if (imageWriter != null) {
                                imageWriter.close();
                            }
                            F0 f02 = new F0();
                            ImageWriter imageWriterNewInstance = ImageWriter.newInstance(inputSurface, 2);
                            g02.f6534m = imageWriterNewInstance;
                            imageWriterNewInstance.setOnImageReleasedListener(f02, handler);
                        }
                        Z.this.f6920x = false;
                        if (Z.this.f6877M) {
                            int i11 = this.f6934a;
                            Z z11 = Z.this;
                            if (i11 == z11.f6878N) {
                                z11.d0();
                                Z.this.f6877M = false;
                            }
                        }
                        boolean zIsEmpty = Z.this.f6882R.isEmpty();
                        LogK.i("MiCamera2", "onConfigured: is mDeferOutputConfigurations null: " + zIsEmpty);
                        if (zIsEmpty) {
                            a();
                        } else {
                            Z z12 = Z.this;
                            z12.s1(z12.f6868D.f6540s);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
    }

    public class j extends CameraCaptureSession.StateCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f6936a;
        public final WeakReference<AbstractC0984a.d> b;

        public j(int i10, AbstractC0984a.d dVar) {
            this.f6936a = i10;
            this.b = new WeakReference<>(dVar);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public final void onClosed(@NonNull CameraCaptureSession cameraCaptureSession) {
            Log.d("MiCamera2", "onHighSpeedClosed: " + cameraCaptureSession, new Object[0]);
            synchronized (Z.this.f6884T) {
                try {
                    CameraCaptureSession cameraCaptureSession2 = Z.this.f6918w;
                    if (cameraCaptureSession2 != null && cameraCaptureSession2.equals(cameraCaptureSession)) {
                        Z.this.f6918w = null;
                    }
                    Z z4 = Z.this;
                    z4.f6905o0 = 2;
                    z4.f6920x = true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (this.b.get() != null) {
                this.b.get().onPreviewSessionClosed(cameraCaptureSession);
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        @JacocoForceIgnore
        public final void onConfigureFailed(@NonNull CameraCaptureSession cameraCaptureSession) {
            Log.e("MiCamera2", "onHighSpeedConfigureFailed: id=" + this.f6936a + " sessionId=" + Z.this.f6876K, new Object[0]);
            WeakReference<AbstractC0984a.d> weakReference = this.b;
            if (weakReference.get() != null) {
                weakReference.get().onPreviewSessionFailed(cameraCaptureSession);
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public final void onConfigured(@NonNull CameraCaptureSession cameraCaptureSession) {
            int i10 = this.f6936a;
            Z z4 = Z.this;
            if (i10 == z4.f6876K) {
                synchronized (z4.f6884T) {
                    Log.d("MiCamera2", "onHighSpeedConfigured: id=" + this.f6936a + " highSpeedSession=" + cameraCaptureSession, new Object[0]);
                    Z z7 = Z.this;
                    z7.f6918w = cameraCaptureSession;
                    z7.f6905o0 = 0;
                    z7.f6920x = false;
                }
                Z z10 = Z.this;
                z10.J1(z10.f6862A);
                MiCameraCompat.instance().applyIsHfrPreview(Z.this.f6862A, true);
                if (this.b.get() != null) {
                    this.b.get().onPreviewSessionSuccess(cameraCaptureSession);
                }
            }
        }
    }

    public class k extends CameraCaptureSession.CaptureCallback {
        public volatile FocusTask d;
        public FocusTask e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public FocusTask f6940f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public TotalCaptureResult f6941g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f6943i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f6944j;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f6938a = -1;
        public int b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AtomicInteger f6939c = new AtomicInteger(0);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Object f6942h = new Object();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f6945k = 0;

        public k() {
            boolean z4 = false;
            C0996g c0996g = Z.this.f6870E;
            if (c0996g != null) {
                boolean zW0 = C0998h.w0(c0996g);
                this.f6943i = zW0;
                if (!zW0 && C0998h.v0(c0996g) && C0998h.u0(c0996g)) {
                    z4 = true;
                }
                this.f6944j = z4;
            }
        }

        public static Boolean d(Integer num) {
            int iIntValue = num.intValue();
            if (iIntValue == 2 || iIntValue == 4) {
                return Boolean.TRUE;
            }
            if (iIntValue == 5 || iIntValue == 6) {
                return Boolean.FALSE;
            }
            Log.w("MiCamera2", A.W.e("isFocusLocked: ", num), new Object[0]);
            return null;
        }

        public final Integer a() {
            if (c() == null) {
                return null;
            }
            return (Integer) c().get(CaptureResult.CONTROL_AE_STATE);
        }

        public final Integer b() {
            if (c() == null) {
                return null;
            }
            return (Integer) c().get(CaptureResult.FLASH_STATE);
        }

        public final CaptureResult c() {
            TotalCaptureResult totalCaptureResult;
            synchronized (this.f6942h) {
                try {
                    if (this.f6941g == null) {
                        Log.w("MiCamera2", "returned a null PreviewCaptureResult, mState is " + this.f6939c, new Object[0]);
                    }
                    totalCaptureResult = this.f6941g;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return totalCaptureResult;
        }

        public final void e(CaptureResult captureResult) {
            AbstractC0984a.f fVarU;
            Integer num = (Integer) captureResult.get(CaptureResult.CONTROL_AE_STATE);
            if (num == null || (fVarU = Z.this.u()) == null || this.d == null) {
                return;
            }
            Locale locale = Locale.ENGLISH;
            LogC.v("MiCamera2", N2.h("aeState changed from ", Hg.g.h(Integer.valueOf(this.b)), " to ", Hg.g.h(num), ab.b), new Object[0]);
            this.b = num.intValue();
            if (this.e != null) {
                this.e = null;
                return;
            }
            if (!this.d.f15665f) {
                Log.d("MiCamera2", "the task's request is not process yet. task=" + this.d.hashCode() + ", request=" + captureResult.getRequest().hashCode(), new Object[0]);
                return;
            }
            int iIntValue = num.intValue();
            if (iIntValue == 2 || iIntValue == 3 || iIntValue == 4) {
                Log.d("MiCamera2", "AE has been already converged, lock AE", new Object[0]);
                Z.x1(Z.this, this.d, true);
                FocusTask focusTask = this.d;
                if (!focusTask.f15665f && focusTask.f15663a == 1) {
                    Log.d("FocusTask", "warning. set the focus result before the request is processed.", new Object[0]);
                }
                focusTask.f15667h = true;
                fVarU.onFocusStateChanged(this.d);
                this.d = null;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:163:0x03f4  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00b5  */
        /* JADX WARN: Removed duplicated region for block: B:42:0x00bd  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x00d9  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void f(@NonNull CaptureResult captureResult, @NonNull CaptureRequest captureRequest) {
            WeakReference<AbstractC0984a.h> weakReference;
            AbstractC0984a.f fVarU;
            Z z4;
            WeakReference<AbstractC0984a.h> weakReference2;
            Boolean bool;
            FocusTask focusTask;
            if (this.f6943i) {
                Integer num = (Integer) captureResult.get(CaptureResult.CONTROL_AF_STATE);
                if (num != null && (((weakReference = Z.this.f6962p) == null || weakReference.get() == null || Z.this.f6962p.get().H()) && (fVarU = Z.this.u()) != null)) {
                    int iIntValue = num.intValue();
                    int i10 = this.f6938a;
                    if (iIntValue != i10) {
                        Locale locale = Locale.ENGLISH;
                        Log.d("MiCamera2", "processAfResult: afState changed from " + i10 + " to " + num, new Object[0]);
                        this.f6938a = num.intValue();
                        if (num.intValue() == 4) {
                            L3.l.g().c("touch_2_af_lock");
                        }
                        if (this.d == null) {
                            boolean zF = L.f(Z.this.f6870E, captureResult);
                            int iIntValue2 = num.intValue();
                            if (iIntValue2 != 0) {
                                bool = (iIntValue2 == 1 || iIntValue2 == 3) ? Boolean.TRUE : Boolean.FALSE;
                                if (bool.booleanValue()) {
                                    Boolean boolD = d(num);
                                    if (boolD != null && (focusTask = this.e) != null) {
                                        Z.x1(Z.this, focusTask, boolD.booleanValue());
                                        fVarU.onFocusStateChanged(this.e);
                                        this.e = null;
                                    }
                                } else {
                                    FocusTask focusTask2 = new FocusTask(2);
                                    this.e = focusTask2;
                                    Z z7 = Z.this;
                                    z7.getClass();
                                    z7.f6890Z = focusTask2.b;
                                    z7.f6891a0 = 0L;
                                    FocusTask focusTask3 = this.e;
                                    focusTask3.f15666g = zF;
                                    fVarU.onFocusStateChanged(focusTask3);
                                }
                            } else {
                                if (zF && (weakReference2 = (z4 = Z.this).f6962p) != null && weakReference2.get() != null && z4.f6962p.get().m()) {
                                    bool = Boolean.TRUE;
                                }
                                if (bool.booleanValue()) {
                                }
                            }
                        } else {
                            int iIntValue3 = ((Integer) captureResult.get(CaptureResult.CONTROL_AF_MODE)).intValue();
                            if (iIntValue3 != 4 && iIntValue3 != 3) {
                                if (this.e != null) {
                                    Log.d("MiCamera2", "reset auto focus task", new Object[0]);
                                    this.e = null;
                                } else {
                                    Boolean boolD2 = d(num);
                                    if (boolD2 != null) {
                                        Z.x1(Z.this, this.d, boolD2.booleanValue());
                                        fVarU.onFocusStateChanged(this.d);
                                        this.d = null;
                                    }
                                }
                            }
                        }
                    }
                }
            } else if (this.f6944j) {
                e(captureResult);
            }
            int i11 = this.f6939c.get();
            if (i11 == 3) {
                Integer num2 = (Integer) captureResult.get(CaptureResult.CONTROL_AF_STATE);
                if (num2 == null) {
                    return;
                }
                if (4 != num2.intValue() && 5 != num2.intValue() && 2 != num2.intValue() && 6 != num2.intValue() && (Z.this.f6896f0 != captureResult.getRequest().hashCode() || num2.intValue() != 0)) {
                    if (Z.this.f6896f0 == captureResult.getRequest().hashCode()) {
                        Z.this.f6896f0 = 0;
                        return;
                    }
                    return;
                } else {
                    if (Z.this.f6896f0 == captureResult.getRequest().hashCode() || Z.this.f6896f0 == 0) {
                        Y y10 = Z.this.f6914u;
                        if (y10 != null) {
                            y10.removeMessages(1);
                        }
                        if (!Z.this.v2() && !C3594c.f29863i && !C3594c.f29866l) {
                            Z z10 = Z.this;
                            if (!z10.f6871F.f6521a.f6725p2) {
                                z10.H2();
                                return;
                            }
                        }
                        Z.this.G2();
                        return;
                    }
                    return;
                }
            }
            if (i11 == 4) {
                Integer num3 = (Integer) captureResult.get(CaptureResult.CONTROL_AF_STATE);
                Integer num4 = (Integer) captureResult.get(CaptureResult.CONTROL_AE_STATE);
                Integer num5 = (Integer) captureResult.get(CaptureResult.CONTROL_AWB_STATE);
                StringBuilder sbJ = A.N.j("MiCamera2", "STATE_WAITING_AE_LOCK:  AF = " + Hg.g.i(num3), new Object[0], "STATE_WAITING_AE_LOCK:  AE = ");
                sbJ.append(Hg.g.h(num4));
                Log.d("MiCamera2", sbJ.toString(), new Object[0]);
                Log.d("MiCamera2", "STATE_WAITING_AE_LOCK: AWB = ".concat(Hg.g.j(num5)), new Object[0]);
                if (num4 == null && C3594c.f29863i) {
                    num4 = -1;
                }
                if (num4 != null && num4.intValue() != 3) {
                    Log.d("MiCamera2", "STATE_WAITING_AE_LOCK: keep stay in STATE_WAITING_AE_LOCK", new Object[0]);
                    return;
                } else {
                    Log.d("MiCamera2", "STATE_WAITING_AE_LOCK: runCaptureSequence()", new Object[0]);
                    Z.this.G2();
                    return;
                }
            }
            if (i11 == 5) {
                Integer num6 = (Integer) captureResult.get(CaptureResult.CONTROL_AF_STATE);
                Integer num7 = (Integer) captureResult.get(CaptureResult.CONTROL_AE_STATE);
                Integer num8 = (Integer) captureResult.get(CaptureResult.CONTROL_AWB_STATE);
                StringBuilder sbJ2 = A.N.j("MiCamera2", "STATE_WAITING_AE_CONVERGED:  AF = " + Hg.g.i(num6), new Object[0], "STATE_WAITING_AE_CONVERGED:  AE = ");
                sbJ2.append(Hg.g.h(num7));
                Log.d("MiCamera2", sbJ2.toString(), new Object[0]);
                Log.d("MiCamera2", "STATE_WAITING_AE_CONVERGED: AWB = ".concat(Hg.g.j(num8)), new Object[0]);
                if (num7 == null && C3594c.f29863i) {
                    num7 = -1;
                }
                if (num7 != null && num7.intValue() != 2 && num7.intValue() != 4) {
                    Log.d("MiCamera2", "STATE_WAITING_AE_CONVERGED: keep stay in STATE_WAITING_AE_CONVERGED", new Object[0]);
                    return;
                }
                C0996g c0996g = Z.this.f6870E;
                if (c0996g != null) {
                    if (c0996g.f7381s2 == null) {
                        d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f21092q0;
                        if (c0996g.B0(j10.b())) {
                            Integer num9 = (Integer) d6.K.g(c0996g.d, j10, d6.K.f20871a);
                            c0996g.f7381s2 = Boolean.valueOf(num9 != null && num9.intValue() == 1);
                        } else {
                            c0996g.f7381s2 = Boolean.FALSE;
                        }
                    }
                    if (!c0996g.f7381s2.booleanValue()) {
                    }
                } else if (C0998h.B0(Z.this.f6870E) && Z.this.f6871F.f6521a.f6694j0 != 0) {
                    Log.d("MiCamera2", "STATE_WAITING_AE_CONVERGED: lockFocus()", new Object[0]);
                    Z.this.t2();
                    return;
                }
                Log.d("MiCamera2", "STATE_WAITING_AE_CONVERGED: runCaptureSequence()", new Object[0]);
                Z.this.G2();
                return;
            }
            if (i11 == 6) {
                Integer num10 = (Integer) captureResult.get(CaptureResult.CONTROL_AF_STATE);
                Integer num11 = (Integer) captureResult.get(CaptureResult.CONTROL_AE_STATE);
                Integer num12 = (Integer) captureResult.get(CaptureResult.CONTROL_AWB_STATE);
                StringBuilder sbJ3 = A.N.j("MiCamera2", "STATE_WAITING_PRECAPTURE:  AF = " + Hg.g.i(num10), new Object[0], "STATE_WAITING_PRECAPTURE:  AE = ");
                sbJ3.append(Hg.g.h(num11));
                Log.d("MiCamera2", sbJ3.toString(), new Object[0]);
                Log.d("MiCamera2", "STATE_WAITING_PRECAPTURE: AWB = ".concat(Hg.g.j(num12)), new Object[0]);
                if (num11 == null && C3594c.f29863i) {
                    num11 = -1;
                }
                if (num11 == null || num11.intValue() == 5 || (num11.intValue() == 4 && !C3594c.f29863i)) {
                    Log.d("MiCamera2", "STATE_WAITING_PRECAPTURE: switch to STATE_WAITING_NON_PRECAPTURE(1)", new Object[0]);
                    g(7);
                    return;
                } else if (Z.this.f6897g0 != captureResult.getRequest().hashCode() || num11.intValue() == -1) {
                    Log.d("MiCamera2", "STATE_WAITING_PRECAPTURE: keep stay in STATE_WAITING_PRECAPTURE", new Object[0]);
                    return;
                } else {
                    Log.d("MiCamera2", "STATE_WAITING_PRECAPTURE: switch to STATE_WAITING_NON_PRECAPTURE(2)", new Object[0]);
                    g(7);
                    return;
                }
            }
            if (i11 != 7) {
                if (i11 != 12) {
                    return;
                }
                Integer num13 = (Integer) captureResult.get(CaptureResult.CONTROL_AF_STATE);
                Integer num14 = (Integer) captureResult.get(CaptureResult.CONTROL_AE_STATE);
                Integer num15 = (Integer) captureResult.get(CaptureResult.CONTROL_AWB_STATE);
                StringBuilder sbJ4 = A.N.j("MiCamera2", "STATE_WAITING_MF_3A_LOCKED:  AF = " + Hg.g.i(num13), new Object[0], "STATE_WAITING_MF_3A_LOCKED:  AE = ");
                sbJ4.append(Hg.g.h(num14));
                Log.d("MiCamera2", sbJ4.toString(), new Object[0]);
                Log.d("MiCamera2", "STATE_WAITING_MF_3A_LOCKED: AWB = ".concat(Hg.g.j(num15)), new Object[0]);
                if ((num14 != null && num14.intValue() != 3) || (num15 != null && num15.intValue() != 3)) {
                    Log.d("MiCamera2", "STATE_WAITING_MF_3A_LOCKED: keep stay in STATE_WAITING_MF_3A_LOCKED", new Object[0]);
                    return;
                } else {
                    Log.d("MiCamera2", "STATE_WAITING_MF_3A_LOCKED: runCaptureSequence()", new Object[0]);
                    Z.this.G2();
                    return;
                }
            }
            Integer num16 = (Integer) captureResult.get(CaptureResult.CONTROL_AF_STATE);
            Integer num17 = (Integer) captureResult.get(CaptureResult.CONTROL_AE_STATE);
            Integer num18 = (Integer) captureResult.get(CaptureResult.CONTROL_AWB_STATE);
            Boolean bool2 = (Boolean) captureRequest.get(CaptureRequest.CONTROL_AE_LOCK);
            StringBuilder sbJ5 = A.N.j("MiCamera2", "STATE_WAITING_NON_PRECAPTURE:  aeRequestLock = " + bool2, new Object[0], "STATE_WAITING_NON_PRECAPTURE:  AF = ");
            sbJ5.append(Hg.g.i(num16));
            StringBuilder sbJ6 = A.N.j("MiCamera2", sbJ5.toString(), new Object[0], "STATE_WAITING_NON_PRECAPTURE:  AE = ");
            sbJ6.append(Hg.g.h(num17));
            Log.d("MiCamera2", sbJ6.toString(), new Object[0]);
            Log.d("MiCamera2", "STATE_WAITING_NON_PRECAPTURE: AWB = ".concat(Hg.g.j(num18)), new Object[0]);
            if (num17 == null && C3594c.f29863i) {
                num17 = 5;
            }
            if (num17 != null && num17.intValue() == 5) {
                LogC.v("MiCamera2", "STATE_WAITING_NON_PRECAPTURE: keep stay in STATE_WAITING_NON_PRECAPTURE", new Object[0]);
                return;
            }
            if (Z.this.v2()) {
                g(5);
                return;
            }
            if ((!C3594c.f29863i && !C3594c.f29866l) || Z.this.w2()) {
                Log.d("MiCamera2", "STATE_WAITING_NON_PRECAPTURE: lockExposure()", new Object[0]);
                Z.this.b0(false);
            } else if ((num17.intValue() == 2 || num17.intValue() == 4) && bool2 != null && bool2.booleanValue()) {
                g(4);
            } else if (num17.intValue() == 3) {
                Z.this.G2();
            } else {
                g(5);
            }
        }

        public final void g(int i10) {
            Log.d("MiCamera2", C0644w3.i("setState: ", i10), new Object[0]);
            this.f6939c.set(i10);
        }

        public final void h() {
            Z z4 = Z.this;
            AbstractC0984a.f fVarU = z4.u();
            if (fVarU != null) {
                FocusTask focusTask = new FocusTask(3);
                this.f6940f = focusTask;
                z4.f6890Z = focusTask.b;
                z4.f6891a0 = 0L;
                fVarU.onFocusStateChanged(focusTask);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:31:0x00d1  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x0159  */
        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void onCaptureCompleted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull TotalCaptureResult totalCaptureResult) {
            AbstractC0984a.c cVar;
            Integer num;
            byte[] bArr;
            H h10 = Z.this.f6871F.f6521a;
            if (h10 != null) {
                h10.f6677f2 = ((Long) totalCaptureResult.get(CaptureResult.SENSOR_TIMESTAMP)).longValue();
                Z z4 = Z.this;
                C0996g c0996g = z4.f6870E;
                if (c0996g != null && c0996g.B0(d6.s.f21406o4.b()) && (bArr = (byte[]) d6.K.j(totalCaptureResult, d6.I.f20696A2, 47806)) != null) {
                    z4.f6871F.f6521a.f6768y3 = bArr;
                }
            }
            O0.a.b("preview for camera " + Z.this.f6950a, totalCaptureResult);
            int sequenceId = totalCaptureResult.getSequenceId();
            if (Boolean.TRUE.equals(Z.this.f6902l0.get(Integer.valueOf(sequenceId)))) {
                Locale locale = Locale.ENGLISH;
                Log.d("MiCamera2", "onCaptureCompleted: sequenceId = " + sequenceId + ", frameNumber = " + totalCaptureResult.getFrameNumber(), new Object[0]);
                Z.this.f6902l0.remove(Integer.valueOf(sequenceId));
            }
            if (this.f6939c.get() == 0) {
                g(1);
            }
            C0996g c0996g2 = Z.this.f6870E;
            if (c0996g2 == null) {
                f(totalCaptureResult, captureRequest);
            } else {
                if (c0996g2.f7280f1 == null) {
                    Integer num2 = (Integer) c0996g2.d.get(CameraCharacteristics.REQUEST_PARTIAL_RESULT_COUNT);
                    c0996g2.f7280f1 = Boolean.valueOf(num2 != null && num2.intValue() > 1);
                }
                if (!c0996g2.f7280f1.booleanValue()) {
                }
            }
            synchronized (this.f6942h) {
                this.f6941g = totalCaptureResult;
            }
            if (this.d != null) {
                FocusTask focusTask = this.d;
                focusTask.getClass();
                int iHashCode = totalCaptureResult.getRequest().hashCode();
                if (iHashCode == focusTask.e) {
                    if (!focusTask.f15665f) {
                        Log.d("FocusTask", "processResult the task=" + focusTask.hashCode() + ", fn:" + totalCaptureResult.getFrameNumber() + ", request=" + iHashCode, new Object[0]);
                    }
                    focusTask.f15665f = true;
                }
            }
            if (this.f6944j) {
                e(totalCaptureResult);
            }
            boolean z7 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.h7()) {
                Z z10 = Z.this;
                C0996g c0996g3 = z10.f6870E;
                boolean z11 = L.f6802a;
                if (c0996g3 != null) {
                    d6.J<CaptureResult.Key<Integer>> j10 = d6.I.f20819m2;
                    long jIntValue = (!c0996g3.B0(j10.b()) || (num = (Integer) d6.K.j(totalCaptureResult, j10, 47806)) == null) ? 0L : num.intValue();
                    z10.f6901k0 = jIntValue;
                }
            }
            Z z12 = Z.this;
            synchronized (z12.d) {
                try {
                    WeakReference<AbstractC0984a.c> weakReference = z12.f6958l;
                    cVar = weakReference != null ? weakReference.get() : null;
                } finally {
                }
            }
            if (cVar != null) {
                cVar.onPreviewMetaDataUpdate(totalCaptureResult);
            }
            int i10 = this.f6939c.get();
            if (i10 == 1) {
                if (C2797b.d) {
                    long jNanoTime = System.nanoTime();
                    Z z13 = Z.this;
                    long j11 = z13.f6898h0;
                    if (j11 == 0) {
                        z13.f6898h0 = jNanoTime;
                    } else if (jNanoTime - j11 > 1000000000) {
                        LogK.i("MiCamera2", "camera hal output fps: " + ((z13.f6899i0 * 1.0E9d) / (jNanoTime - z13.f6898h0)));
                        z13.f6898h0 = jNanoTime;
                        z13.f6899i0 = 0L;
                    }
                    z13.f6899i0++;
                    return;
                }
                return;
            }
            if (i10 == 13) {
                Z z14 = Z.this;
                int i11 = z14.f6871F.f6521a.f6741s3;
                if (z14.f6867C0 != 0) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Z z15 = Z.this;
                    if (jCurrentTimeMillis - z15.f6867C0 > i11) {
                        z15.O2();
                        Z.this.f6867C0 = 0L;
                        return;
                    }
                    return;
                }
                return;
            }
            switch (i10) {
                case 9:
                    synchronized (Z.this.f6884T) {
                        try {
                            if (Z.this.f6920x) {
                                Log.w("MiCamera2", "process: STATE_WAITING_FLASH_CLOSE but capture session is closed", new Object[0]);
                            } else {
                                Integer num3 = (Integer) totalCaptureResult.get(CaptureResult.FLASH_STATE);
                                if (num3 == null || num3.intValue() == 2) {
                                    g(8);
                                    Z.this.O1();
                                }
                            }
                        } finally {
                        }
                    }
                    return;
                case 10:
                    Integer num4 = (Integer) totalCaptureResult.get(CaptureResult.FLASH_STATE);
                    int sequenceId2 = totalCaptureResult.getSequenceId();
                    if (num4 == null || 3 != num4.intValue() || sequenceId2 < this.f6945k) {
                        return;
                    }
                    Z.this.O2();
                    return;
                case 11:
                    Integer num5 = (Integer) totalCaptureResult.get(CaptureResult.FLASH_STATE);
                    if (num5 == null || num5.intValue() == 2) {
                        g(0);
                        Z.this.j0();
                        return;
                    }
                    return;
                default:
                    return;
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public final void onCaptureProgressed(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull CaptureResult captureResult) {
            f(captureResult, captureRequest);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Z() {
        super(0);
        this.f6908r = 10;
        this.f6866C = new AtomicBoolean(false);
        G0 g02 = new G0();
        this.f6868D = g02;
        this.f6879O = -1;
        this.f6880P = new CountDownLatch(1);
        this.f6882R = new ArrayList();
        this.f6883S = new SparseArray<>(8);
        this.f6884T = new Object();
        this.f6886V = new ConcurrentLinkedDeque<>();
        this.f6887W = new ConcurrentLinkedDeque<>();
        this.f6888X = 0L;
        this.f6889Y = 0L;
        this.f6892b0 = new Object();
        this.f6893c0 = new Object();
        this.f6898h0 = 0L;
        this.f6899i0 = 0L;
        this.f6900j0 = false;
        this.f6901k0 = 0L;
        this.f6902l0 = new HashMap<>();
        this.f6904n0 = false;
        this.f6905o0 = 2;
        this.f6906p0 = new ArrayList();
        this.f6907q0 = true;
        this.f6909r0 = new L3.o();
        this.f6911s0 = new a();
        this.f6913t0 = new b();
        this.f6915u0 = new c();
        this.f6917v0 = new d();
        this.f6919w0 = new ImageReader.OnImageAvailableListener() { // from class: P5.U
            @Override // android.media.ImageReader.OnImageAvailableListener
            public final void onImageAvailable(ImageReader imageReader) {
                Z.v1(this.f6842a, imageReader);
            }
        };
        this.f6921x0 = new e();
        this.f6923y0 = new f();
        this.f6925z0 = new ImageReader.OnImageAvailableListener() { // from class: P5.V
            @Override // android.media.ImageReader.OnImageAvailableListener
            public final void onImageAvailable(ImageReader imageReader) {
                Z z4 = this.f6844a;
                z4.getClass();
                Z.U1(z4.f6885U, "video", imageReader.acquireNextImage(), 0);
            }
        };
        this.f6863A0 = new g();
        this.f6865B0 = new h();
        this.f6867C0 = 0L;
        this.f6869D0 = null;
        Log.d("MiCamera2", "MiCamera2: preload", new Object[0]);
        this.f6894d0 = 0;
        this.f6895e0 = 0;
        this.f6870E = null;
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.J3()) {
            OfflineSessionManager.getInstance().setOfflineStateListener(new L2.k(g02, 3));
        }
    }

    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public static void S1() {
        int iR0;
        b.C0201b c0201bA = b.c.f12763a.a();
        if (c0201bA != null) {
            boolean z4 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            c3593b.getClass();
            long j10 = C2801f.f23014a;
            C0491 c0491 = c3593b.e;
            if (j10 < 4 ? c0491.G3() : false) {
                Log.d("MiCamera2", "set prNum = 1 for <4G memory device", new Object[0]);
                iR0 = 1;
            } else if (j10 < 6) {
                int iB0 = c0491.b0();
                if (iB0 >= 0 || (iR0 = c0491.r0()) <= 0 || iR0 >= 5) {
                    iR0 = iB0;
                }
            } else {
                iR0 = c0491.r0();
            }
            LogK.i("MiCamera2", "configMaxParallelRequestNumber: prNum = " + iR0);
            int i10 = iR0 > 0 ? iR0 : 5;
            com.android.camera.b bVar = com.android.camera.b.this;
            bVar.f12758c = i10;
            P9.r rVarC = c0201bA.c();
            if (rVarC == null) {
                Log.w("LocalParallelService", "configMaxParallelRequestNumber: null processor", new Object[0]);
                return;
            }
            int i11 = bVar.f12758c;
            if (i11 > 0) {
                rVarC.f7873a = i11;
            }
        }
    }

    public static void U1(AbstractC1001i0 abstractC1001i0, @NonNull String str, Image image, int i10) {
        if (image != null) {
            if (abstractC1001i0 != null) {
                abstractC1001i0.j(image, i10);
            } else {
                Log.w("MiCamera2", A.Q.e("onImageAvailable: NO ", str, " image processor!"), new Object[0]);
                image.close();
            }
        }
    }

    public static boolean m2(CameraCaptureSession cameraCaptureSession, int i10, String str) {
        if (cameraCaptureSession != null && i10 == 0) {
            return true;
        }
        Log.e("MiCamera2", "isConfiguredReady:session =" + cameraCaptureSession + " ,sessionState =" + i10 + " ,when " + str, new Object[0]);
        return false;
    }

    public static void v1(Z z4, ImageReader imageReader) {
        AbstractC0984a.j jVar;
        G3.a aVar;
        z4.getClass();
        Image imageAcquireNextImage = imageReader.acquireNextImage();
        if (imageAcquireNextImage == null) {
            return;
        }
        synchronized (z4.d) {
            jVar = z4.e;
        }
        if (!(jVar != null ? jVar.onPreviewFrame(imageAcquireNextImage, z4, z4.f6871F.f6521a.f6627T) : true)) {
            Log.w("MiCamera2", "mPreviewListener: ohh, someone handles the image shutdown before anchor", new Object[0]);
            return;
        }
        if ((z4.f6873H & 16) != 0) {
            synchronized (z4.d) {
                aVar = z4.f6952f;
            }
            if (aVar != null && !aVar.onPreviewFrame(imageAcquireNextImage, z4, z4.f6871F.f6521a.f6627T)) {
                return;
            }
        }
        imageAcquireNextImage.close();
    }

    public static AbstractC1001i0 w1(Z z4, Image image) {
        for (AbstractC1001i0 abstractC1001i0 : z4.f6886V) {
            if (abstractC1001i0 instanceof J0) {
                StringBuilder sb2 = new StringBuilder("getRightOfflineBaseShot timesmp = ");
                J0 j02 = (J0) abstractC1001i0;
                sb2.append(j02.B());
                sb2.append(" image timestap = ");
                sb2.append(image.getTimestamp());
                sb2.append(" shot = ");
                sb2.append(abstractC1001i0);
                LogC.v("MiCamera2", sb2.toString(), new Object[0]);
                if (j02.B() == image.getTimestamp()) {
                    Log.d("MiCamera2", "getRightOfflineBaseShot = " + abstractC1001i0 + " timeStamp = " + image.getTimestamp(), new Object[0]);
                    return abstractC1001i0;
                }
            }
        }
        Log.d("MiCamera2", "getRightOfflineBaseShot is null.timeStamp = " + image.getTimestamp(), new Object[0]);
        return z4.f6885U;
    }

    public static void x1(Z z4, FocusTask focusTask, boolean z7) {
        z4.getClass();
        if (!focusTask.f15665f && focusTask.f15663a == 1) {
            Log.d("FocusTask", "warning. set the focus result before the request is processed.", new Object[0]);
        }
        focusTask.d = z7;
        focusTask.f15664c = System.currentTimeMillis() - focusTask.b;
        z4.f6891a0 = focusTask.c();
    }

    public static AbstractC0985a0 y1(Z z4, Image image) {
        AbstractC1001i0 next;
        Iterator<AbstractC1001i0> it = z4.f6886V.iterator();
        while (true) {
            if (!it.hasNext()) {
                Log.d("MiCamera2", "peekCorrectMiCamera2MIVIBaseShot: no matching shot found.", new Object[0]);
                next = null;
                break;
            }
            next = it.next();
            if ((next instanceof AbstractC0985a0) && ((AbstractC0985a0) next).B() == image.getTimestamp()) {
                break;
            }
        }
        return (AbstractC0985a0) next;
    }

    @Override // P5.AbstractC0984a
    public final CaptureResult A() {
        return this.f6924z.c();
    }

    @Override // P5.AbstractC0984a
    @JacocoIgnore(ignore = false, key = "isSupportCvLens", type = 2)
    public final void A0(int i10, int i11) {
        StringBuilder sbG = Mf.f.g(i10, "setCvLens ", " for ");
        sbG.append(this.f6862A);
        Log.d("MiCamera2", sbG.toString(), new Object[0]);
        H h10 = this.f6871F.f6521a;
        if (h10.f6601M1 != i10) {
            h10.f6601M1 = i10;
        }
        C0996g c0996g = this.f6870E;
        if (i11 != 171 || !C0998h.w1(c0996g)) {
            K.M(c0996g, this.f6871F.f6521a, this.f6862A);
        }
        CaptureRequest.Builder builder = this.f6862A;
        byte b4 = (byte) this.f6871F.f6521a.f6601M1;
        MeteringRectangle[] meteringRectangleArr = K.f6799a;
        if (builder == null || c0996g == null || !c0996g.B0(d6.s.f21245J.b())) {
            return;
        }
        Log.d("CaptureRequestBuilder", C0644w3.i("applyCvLensSessionMode ", b4), new Object[0]);
        MiCameraCompat.instance().applyCvLensSessionMode(builder, Byte.valueOf(b4));
    }

    public final void A1() {
        AbstractC0984a.f6949q.add(Integer.valueOf(P9.c.b().f(2000, 6)));
        synchronized (this.f6884T) {
            if (this.f6918w != null) {
                try {
                    Log.i("MiCamera2", LogPrefixUtil.getPrefix("ABORT_CAPTURES", 1, "") + "abortCaptures E", new Object[0]);
                    L3.l lVarG = L3.l.g();
                    lVarG.m("abortCaptures");
                    this.f6918w.abortCaptures();
                    lVarG.c("abortCaptures");
                    Log.i("MiCamera2", LogPrefixUtil.getPrefix("ABORT_CAPTURES", 0, "") + "abortCaptures X", new Object[0]);
                } catch (CameraAccessException | IllegalStateException e2) {
                    h2(e2, "abort capture", false);
                }
            }
        }
        C3593b.C0436b.f29857a.getClass();
        if (C3593b.x0()) {
            LogP.i("MiCamera2", "E: abortCaptures PostProcServiceClient close");
            PostProcServiceClient.getInstance().close();
            LogP.i("MiCamera2", "X: abortCaptures PostProcServiceClient close");
        }
    }

    public final void A2(AbstractC1001i0 abstractC1001i0, boolean z4) {
        Log.d("MiCamera2", "onMultiSnapEnd: " + z4 + " | " + abstractC1001i0, new Object[0]);
        ConcurrentLinkedDeque<AbstractC1001i0> concurrentLinkedDeque = this.f6886V;
        if (concurrentLinkedDeque.remove(abstractC1001i0)) {
            x2(z4);
        }
        Log.d("MiCamera2", "onMultiSnapEnd: mMiCamera2ShotQueue = " + concurrentLinkedDeque.size(), new Object[0]);
    }

    @Override // P5.AbstractC0984a
    public final CaptureRequest.Builder B() {
        return this.f6862A;
    }

    @Override // P5.AbstractC0984a
    public final void B0(long j10) {
        H h10 = this.f6871F.f6521a;
        if (h10.f6738s0 != j10) {
            h10.f6738s0 = j10;
            C1(this.f6862A, 1);
            CaptureRequest.Builder builder = this.f6862A;
            H h11 = this.f6871F.f6521a;
            C0996g c0996g = this.f6870E;
            K.Q(1, c0996g, h11, builder);
            K.g0(1, c0996g, this.f6871F.f6521a, this.f6862A);
            K.S(1, c0996g, this.f6871F.f6521a, this.f6862A);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:200:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B1(CaptureRequest.Builder builder, int i10) {
        boolean z4;
        int i11;
        int i12;
        d6.J<CaptureRequest.Key<Boolean>> j10;
        int i13 = this.f6871F.f6521a.f6556B3;
        d6.K.b(builder, CaptureRequest.CONTROL_MODE, 1, false);
        if (i10 != 3) {
            K.h(builder, this.f6871F.f6521a.f6694j0);
        }
        boolean z7 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        if (C3593b.x0()) {
            boolean zL = com.android.camera.data.data.j.L();
            MeteringRectangle[] meteringRectangleArr = K.f6799a;
            if (builder != null) {
                MiCameraCompat.instance().applyLiveShot(builder, zL ? 1 : 0);
            }
        }
        K.c(builder, this.f6871F.f6521a);
        K.b(builder, this.f6871F.f6521a);
        K.V(builder, this.f6871F.f6521a);
        K.o(builder, this.f6871F.f6521a);
        H h10 = this.f6871F.f6521a;
        C0996g c0996g = this.f6870E;
        K.Q(i10, c0996g, h10, builder);
        K.O0(c0996g, this.f6871F.f6521a, builder);
        K.t(c0996g, this.f6871F.f6521a, builder);
        K.d0(c0996g, this.f6871F.f6521a, builder);
        K.a(builder, this.f6871F.f6521a.f6578G0);
        K.f(builder, this.f6871F.f6521a.f6582H0);
        K.v0(c0996g, this.f6871F.f6521a, builder);
        K.A(c0996g, builder, this.f6871F.f6521a.f6753v1);
        H h11 = this.f6871F.f6521a;
        if (builder != null && h11 != null && c0996g != null && c0996g.B0(d6.s.x2.b())) {
            MiCameraCompat.instance().applyThermalLevel(builder, h11.f6715n2);
        }
        if (Hg.g.x(this.f6871F.f6521a.f6556B3)) {
            K.F(c0996g, this.f6871F.f6521a, builder);
            K.r0(builder, this.f6871F.f6521a);
            K.t0(builder, this.f6871F.f6521a);
            H h12 = this.f6871F.f6521a;
            if (builder != null) {
                MiCameraCompat.instance().applyCustomQualityEnable(builder, h12.f6743t0);
            }
            K.J(builder, this.f6871F.f6521a);
            K.K(c0996g, this.f6871F.f6521a, builder);
            K.L(builder, this.f6871F.f6521a);
            K.I(builder, this.f6871F.f6521a);
            K.R(builder, this.f6871F.f6521a);
            H h13 = this.f6871F.f6521a;
            if (builder != null) {
                MiCameraCompat.instance().applyPureViewEnabled(builder, false);
            }
            H h14 = this.f6871F.f6521a;
            if (builder != null && h14 != null && c0996g != null && c0996g.B0(d6.s.f21279Q0.b())) {
                if (h14.f6635V0 == 9) {
                    Log.d("CaptureRequestBuilder", "PARALLEL_REPEATING: false", new Object[0]);
                } else if (i10 == 1) {
                    Log.d("CaptureRequestBuilder", "APPLY_PREVIEW: false", new Object[0]);
                } else if (h14.f6689i0 && (i12 = h14.f6684h0) != 105 && i12 != 104 && i12 != 106 && c0996g.w() != 0) {
                    Log.d("CaptureRequestBuilder", "FLASH_DISABLE_NIGHT:   FALSH_MODE " + h14.f6684h0, new Object[0]);
                } else if (!c3593b.y0() && C0998h.c1(c0996g) && (i11 = h14.U2) != 0 && i11 != 10) {
                    Log.d("CaptureRequestBuilder", "isMiviSatSuperNightSupported: false", new Object[0]);
                } else if (c3593b.e.i() && i10 == 3 && h14.f6578G0) {
                    Log.d("CaptureRequestBuilder", "disableSuperNightWhenEvChanged && APPLY_CAPTURE && aeLocked: false", new Object[0]);
                } else {
                    z4 = h14.f6734r1;
                    Log.d("CaptureRequestBuilder", A.O.b("isSuperNightEnabled: ", z4), new Object[0]);
                    Log.d("CaptureRequestBuilder", A.O.b("applySuperNightScene: ", z4), new Object[0]);
                    MiCameraCompat.instance().applySuperNightScene(builder, z4);
                    j10 = d6.s.f21248J2;
                    if (c0996g.B0(j10.b())) {
                        boolean z10 = C2797b.f22961D;
                        Log.d("CaptureRequestBuilder", A.O.b("show debug info as watermark: ", z10), new Object[0]);
                        d6.K.e(builder, j10, Boolean.valueOf(z10));
                    }
                }
                z4 = false;
                Log.d("CaptureRequestBuilder", A.O.b("applySuperNightScene: ", z4), new Object[0]);
                MiCameraCompat.instance().applySuperNightScene(builder, z4);
                j10 = d6.s.f21248J2;
                if (c0996g.B0(j10.b())) {
                }
            }
            K.k0(i10, c0996g, this.f6871F.f6521a, builder);
            H h15 = this.f6871F.f6521a;
            if (builder != null && c0996g != null && c0996g.B0(d6.s.f21330a3.b())) {
                MiCameraCompat.instance().applyForceDisableLLS(builder, h15.f6600M0 ? 1 : 0);
            }
            K.j0(c0996g, this.f6871F.f6521a, builder);
            H h16 = this.f6871F.f6521a;
            if (builder != null && i10 == 3 && c0996g != null && c0996g.B0(d6.s.f21429t.b())) {
                MiCameraCompat.instance().applyHHT(builder, false);
            }
            K.a0(i10, c0996g, this.f6871F.f6521a, builder);
            K.y0(i10, c0996g, this.f6871F.f6521a, builder);
            K.f0(i10, c0996g, this.f6871F.f6521a, builder);
            K.z0(i10, c0996g, this.f6871F.f6521a, builder);
            K.u0(c0996g, this.f6871F.f6521a, builder);
            K.P(c0996g, this.f6871F.f6521a, builder);
            K.U(c0996g, this.f6871F.f6521a, builder);
            K.Y(i10, c0996g, this.f6871F.f6521a, builder);
            H h17 = this.f6871F.f6521a;
            if (builder != null && c0996g != null && c0996g.B0(d6.s.f21321Z.b())) {
                MiCameraCompat.instance().applyCameraAi30Enable(builder, h17.f6709m1);
            }
            K.i0(c0996g, this.f6871F.f6521a, builder);
            if (C0998h.t3(c0996g)) {
                K.C(c0996g, this.f6871F.f6521a, builder);
            }
            if (c0996g != null) {
                if (c0996g.f7389t3 == null) {
                    d6.J<CameraCharacteristics.Key<Byte>> j11 = C2215h.f21065l2;
                    if (c0996g.B0(j11.b())) {
                        Byte b4 = (Byte) d6.K.g(c0996g.d, j11, 47806);
                        c0996g.f7389t3 = Boolean.valueOf(b4 != null && b4.byteValue() > 0);
                    } else {
                        c0996g.f7389t3 = Boolean.FALSE;
                    }
                }
                if (c0996g.f7389t3.booleanValue() && builder != null && c0996g.B0(d6.s.f21354f3.b())) {
                    MiCameraCompat.instance().applyAiPortraitDeblur(builder, false);
                }
            }
            H h18 = this.f6871F.f6521a;
            if (builder != null && C0998h.x2(i13, c0996g)) {
                MiCameraCompat.instance().applyPortraitRepair(builder, h18.f6563D0);
            }
            H h19 = this.f6871F.f6521a;
            if (builder != null) {
                MiCameraCompat.instance().applyStreetShoot(builder, h19.f6568E0);
            }
            H h20 = this.f6871F.f6521a;
            if (builder != null && C0998h.E1(c0996g) && c0996g != null && c0996g.B0(d6.s.f21211C.b())) {
                int i14 = (h20.f6678f3 && i10 == 3) ? 1 : 0;
                Log.d("CaptureRequestBuilder", C0644w3.i("applyCaptureInSensorZoomEnable ", i14), new Object[0]);
                MiCameraCompat.instance().applyCaptureInSensorZoomMode(builder, i14);
            }
            H h21 = this.f6871F.f6521a;
            if (builder != null && h21 != null && C0998h.J2(c0996g)) {
                MiCameraCompat.instance().applySdsrMode(builder, h21.f6644X1);
            }
        }
        if (Hg.g.A(this.f6871F.f6521a.f6556B3)) {
            M1(builder, this.f6871F.f6521a.f6773z3);
        }
        H h22 = this.f6871F.f6521a;
        if (h22.f6556B3 == 171) {
            if (builder != null && C0998h.x2(i13, c0996g)) {
                MiCameraCompat.instance().applyPortraitRepair(builder, h22.f6563D0);
            }
            K.F(c0996g, this.f6871F.f6521a, builder);
            K.r0(builder, this.f6871F.f6521a);
            K.t0(builder, this.f6871F.f6521a);
            H h23 = this.f6871F.f6521a;
            if (h23.f6551A3 == 1) {
                K.Y(i10, c0996g, h23, builder);
                K.U(c0996g, this.f6871F.f6521a, builder);
                K.f0(i10, c0996g, this.f6871F.f6521a, builder);
                K.z0(i10, c0996g, this.f6871F.f6521a, builder);
            } else {
                if (Q1.e.c().d() || C3290b.Y()) {
                    K.Y(i10, c0996g, this.f6871F.f6521a, builder);
                }
                K.P(c0996g, this.f6871F.f6521a, builder);
                K.u(c0996g, this.f6871F.f6521a, builder);
            }
            if (c0996g != null) {
                if (c0996g.f7364q1 == null) {
                    d6.J<CameraCharacteristics.Key<Byte>> j12 = C2215h.f20936M;
                    Byte b10 = c0996g.B0(j12.b()) ? (Byte) d6.K.g(c0996g.d, j12, d6.K.f20871a) : null;
                    Log.d("CameraCapabilities", "isMFNRBokehSupported: " + b10, new Object[0]);
                    c0996g.f7364q1 = Boolean.valueOf(b10 != null && b10.byteValue() == 1);
                }
                if (c0996g.f7364q1.booleanValue()) {
                    K.f0(i10, c0996g, this.f6871F.f6521a, builder);
                }
            }
            if (C0998h.V1(c0996g) && builder != null && i10 == 1 && C0998h.V1(c0996g)) {
                Log.d("CaptureRequestBuilder", "applyHdrBokeh: false", new Object[0]);
                MiCameraCompat.instance().applyHdrBokeh(builder, false);
            }
            if (C0998h.X0(c0996g)) {
                K.k0(i10, c0996g, this.f6871F.f6521a, builder);
            }
            if (C0998h.w1(c0996g)) {
                e0.q qVarF = Z.a.f();
                if (qVarF.B(qVarF.f21573r) == 171) {
                    K.w(c0996g, this.f6871F.f6521a, builder);
                } else {
                    K.u0(c0996g, this.f6871F.f6521a, builder);
                    K.T(c0996g, this.f6871F.f6521a, builder);
                    K.M(c0996g, this.f6871F.f6521a, builder);
                }
                K.x0(c0996g, builder, false);
                H h24 = this.f6871F.f6521a;
                if (builder != null && c0996g != null && c0996g.l() > 0) {
                    MiCameraCompat.instance().applyBeautyLens(builder, (byte) h24.f6597L1);
                }
                K.x(c0996g, this.f6871F.f6521a, builder);
                K.v(c0996g, this.f6871F.f6521a, builder);
            }
        }
        int i15 = this.f6871F.f6521a.f6556B3;
        if (i15 == 163 || i15 == 167 || i15 == 175 || i15 == 171 || com.android.camera.module.L.m(i15)) {
            H h25 = this.f6871F.f6521a;
            if (builder != null && i10 == 3) {
                Long lValueOf = Long.valueOf(h25.f6677f2);
                Log.d("CaptureRequestBuilder", "applyAnchorTimeStamp: " + lValueOf, new Object[0]);
                MiCameraCompat.instance().applyAnchorTimestamp(builder, lValueOf);
            }
        }
        if (Hg.g.y(this.f6871F.f6521a.f6556B3)) {
            K.g(builder, this.f6871F.f6521a.f6708m0, c0996g);
            K.H(builder, this.f6871F.f6521a.f6713n0, c0996g);
            K.g0(i10, c0996g, this.f6871F.f6521a, builder);
            K.S(i10, c0996g, this.f6871F.f6521a, builder);
            K.Q(i10, c0996g, this.f6871F.f6521a, builder);
        }
        H h26 = this.f6871F.f6521a;
        int i16 = h26.f6556B3;
        if (i16 == 163) {
            if (com.android.camera.data.data.h.O0(c0996g) && !com.android.camera.data.data.h.D0(c0996g) && !com.android.camera.data.data.h.E0(c0996g)) {
                H h27 = this.f6871F.f6521a;
                if (builder != null && i10 == 3) {
                    boolean z11 = h27.f6665c2 != 0;
                    Log.d("CaptureRequestBuilder", A.O.b("applyAiShutterExistMotion.isAiShutterEnable: ", z11), new Object[0]);
                    if (z11) {
                        boolean z12 = h27.e2;
                        Log.d("CaptureRequestBuilder", A.O.b("applyAiShutterExistMotion.isAiShutterExistMotion: ", z12), new Object[0]);
                        MiCameraCompat.instance().applyAiShutterExistMotion(builder, z12);
                    }
                }
            }
        } else if (i16 == 191) {
            if (builder != null && c0996g != null && c0996g.B0(d6.s.f21389l4.b())) {
                MiCameraCompat.instance().applyLongExposureType(builder, h26.f6745t3);
            }
            H h28 = this.f6871F.f6521a;
            if (builder != null && c0996g != null && c0996g.B0(d6.s.m4.b())) {
                MiCameraCompat.instance().applyLongExposureMode(builder, h28.f6750u3);
            }
        }
        K.W(builder, this.f6871F.f6521a);
        K.G0(c0996g, this.f6871F.f6521a, builder);
        K.l0(c0996g, this.f6871F.f6521a, builder);
        K.Q0(builder, this.f6871F.f6521a);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0030  */
    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final SparseArray<Y5.e> B2() {
        boolean z4;
        int[] iArrD = D();
        int i10 = 0;
        boolean z7 = iArrD != null;
        boolean z10 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.F1() || c3593b.L() || c3593b.U()) {
            z4 = true;
        } else {
            c3593b.q1();
            c3593b.H1();
            if (!com.android.camera.data.data.m.d()) {
                z4 = false;
            }
        }
        C0491 c0491 = c3593b.e;
        this.f6908r = c0491.e0();
        int iU = com.android.camera.data.data.j.X() ? c0491.U() : (this.f6874I == 16 && R()) ? c0491.e0() : this.f6908r;
        this.f6908r = iU;
        H h10 = this.f6871F.f6521a;
        boolean zD = com.android.camera.data.data.m.d();
        Y5.c cVar = new Y5.c();
        cVar.b = this.f6950a;
        cVar.f10239a = h10;
        cVar.d = z7;
        cVar.e = z4;
        cVar.f10241f = iU;
        cVar.f10250o = zD;
        C0996g c0996g = this.f6870E;
        cVar.f10243h = C0998h.c0(c0996g);
        cVar.f10247l = C0998h.a1(c0996g);
        boolean z11 = (!z4 && C0998h.c1(c0996g)) || 4 == C0998h.c0(c0996g);
        Log.i("ImageReaderParam", A.O.b("setNeedMultipleRaw: ", z11), new Object[0]);
        cVar.f10242g = z11;
        cVar.f10244i = this.f6871F.f6521a.f6729q1 && !c3593b.R();
        int iC = c0996g.C();
        cVar.f10245j = iC == 32775 || iC == 36865;
        cVar.f10240c = iArrD;
        cVar.f10246k = this.f6874I;
        cVar.f10248m = R();
        if (c0996g.f7173P3 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f20912G2;
            if (c0996g.B0(j10.b())) {
                Integer num = (Integer) d6.K.g(c0996g.d, j10, 47806);
                if (num == null || num.intValue() == 0) {
                    c0996g.f7173P3 = new int[0];
                } else {
                    int iBitCount = Integer.bitCount(num.intValue());
                    int[] iArr = new int[iBitCount];
                    for (int i11 = 0; i11 < iBitCount; i11++) {
                        if ((num.intValue() & 1) != 0) {
                            iArr[i11] = 0;
                        } else if ((num.intValue() & 2) != 0) {
                            iArr[i11] = 1;
                        } else if ((num.intValue() & 4) != 0) {
                            iArr[i11] = 2;
                        }
                    }
                    c0996g.f7173P3 = iArr;
                }
            } else {
                c0996g.f7173P3 = new int[0];
            }
        }
        cVar.f10249n = c0996g.f7173P3;
        Y5.i iVar = new Y5.i(cVar);
        Y5.f fVar = new Y5.f(cVar);
        Y5.g gVar = new Y5.g(cVar);
        Y5.a aVar = new Y5.a(cVar);
        iVar.b = fVar;
        fVar.b = gVar;
        gVar.b = aVar;
        Y5.d dVarB = iVar.b();
        if (dVarB == null) {
            Log.e("MiCamera2", "could not get surfaces", new Object[0]);
            return new SparseArray<>();
        }
        SparseArray<Y5.e> sparseArray = dVarB.f10251a;
        if (sparseArray == null) {
            Log.e("MiCamera2", "could not get surface spec", new Object[0]);
            return new SparseArray<>();
        }
        b.C0201b c0201bA = b.c.f12763a.a();
        if (c0201bA != null) {
            try {
                SparseArray<Y5.e> sparseArrayA = c0201bA.a(sparseArray, hashCode(), this.f6916v.f30011a.hashCode());
                if (sparseArrayA == null || sparseArrayA.size() <= 0) {
                    throw new RemoteException("Config capture output buffer failed!");
                }
                return sparseArrayA;
            } catch (RemoteException e2) {
                Log.w("MiCamera2", e2);
                LogK.e("MiCamera2", e2.getMessage());
                return null;
            }
        }
        Log.d("MiCamera2", "prepareRemoteImageReader: ParallelService is not ready", new Object[0]);
        while (true) {
            int size = sparseArray.size();
            SparseArray<Y5.e> sparseArray2 = this.f6883S;
            if (i10 >= size) {
                return sparseArray2;
            }
            Y5.e eVarValueAt = sparseArray.valueAt(i10);
            if (eVarValueAt.f10253c) {
                IImageReaderParameterSets iImageReaderParameterSets = eVarValueAt.f10254f;
                ImageReader imageReaderNewInstance = ImageReader.newInstance(iImageReaderParameterSets.width, iImageReaderParameterSets.height, iImageReaderParameterSets.format, iImageReaderParameterSets.maxImages);
                eVarValueAt.e = imageReaderNewInstance;
                int i12 = eVarValueAt.b;
                if (i12 != -1) {
                    sparseArray.get(i12).e = imageReaderNewInstance;
                }
            }
            sparseArray2.put(sparseArray.keyAt(i10), eVarValueAt);
            i10++;
        }
    }

    @Override // P5.AbstractC0984a
    public final int C() {
        return this.f6874I;
    }

    @Override // P5.AbstractC0984a
    public final void C0(int i10) {
        C0594m2.k(i10, "setFlashMode: ", "MiCamera2");
        this.f6871F.f6521a.f6684h0 = i10;
        C1(this.f6862A, 1);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v31, resolved type: com.android.camera2.compat.MiCameraCompatBaseImpl */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x016c  */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r15v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C1(CaptureRequest.Builder builder, int i10) {
        boolean z4;
        ?? r15;
        boolean z7;
        Integer num;
        C2259c c2259cB;
        AbstractC0984a.k kVar;
        Integer numH;
        Integer num2;
        int i11;
        Log.d("MiCamera2", "applyFlashMode: request " + builder + ", applyType = " + i10, new Object[0]);
        if (builder == null) {
            return;
        }
        int i12 = this.f6871F.f6521a.f6684h0;
        boolean z10 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.e.h7() && i12 == 3 && this.f6871F.f6521a.f6734r1 && i10 != 1) {
            Log.w("MiCamera2", "applyFlashMode, force disable flash for SuperNight", new Object[0]);
            i12 = 0;
        }
        H h10 = this.f6871F.f6521a;
        MeteringRectangle[] meteringRectangleArr = K.f6799a;
        C0996g c0996g = this.f6870E;
        if (c0996g != null && c0996g.B0(d6.s.f21253K2.b()) && (i11 = h10.f6684h0) != -1) {
            MiCameraCompat.instance().applyFlashMode(builder, i11);
        }
        if (i10 != 1) {
            if (i10 == 3) {
                if (v2()) {
                    H h11 = this.f6871F.f6521a;
                    if (h11.f6738s0 <= 166700000) {
                        if (Hg.g.x(h11.f6556B3)) {
                        }
                        i12 = 2;
                    }
                } else if (i12 != 3 || c3593b.e.h7()) {
                }
                z4 = false;
                i12 = 0;
            } else if (i10 != 6) {
                if (i10 == 7 && C0998h.G1(c0996g) && i12 == 3) {
                    K.s(c0996g, this.f6862A, false);
                    H h12 = this.f6871F.f6521a;
                    h12.f6720o2 = 0;
                    CaptureRequest.Builder builder2 = this.f6862A;
                    if (builder2 != null && C0998h.G1(c0996g)) {
                        MiCameraCompat.instance().applyFlashCurrent(builder2, h12.f6720o2);
                    }
                }
            } else if (v2()) {
                z4 = Hg.g.x(this.f6871F.f6521a.f6556B3);
                i12 = 2;
            }
            AbstractC0984a.l lVarI = I();
            Log.d("MiCamera2", "applyFlashMode: flashMode = " + i12 + ", mScreenLightCallback = " + lVarI, new Object[0]);
            r15 = (i12 != 101 || i12 == 104 || i12 == 106) ? 1 : 0;
            if (c0996g != null && c0996g.B0(d6.s.f21375j1.b())) {
                Log.d("CaptureRequestBuilder", A.O.b("applyScreenLightHint(): ", r15), new Object[0]);
                MiCameraCompat.instance().applyScreenLightHint(builder, r15);
            }
            if (i12 != 200 && i12 != 0) {
                K.s(c0996g, builder, false);
            }
            z7 = C3594c.f29863i;
            if (!z7 || C3594c.f29866l) {
                H h13 = this.f6871F.f6521a;
                num = 0;
                int i13 = (h13.f6723p0 <= 0 || h13.f6738s0 > 0) ? 1 : 0;
                if (i12 == 0) {
                    Integer num3 = num;
                    if (i13 != 0) {
                        d6.K.b(builder, CaptureRequest.CONTROL_AE_MODE, num3, false);
                    } else {
                        d6.K.b(builder, CaptureRequest.CONTROL_AE_MODE, 1, false);
                    }
                    d6.K.b(builder, CaptureRequest.FLASH_MODE, num3, false);
                    return;
                }
                if (i12 != 1) {
                    if (i12 == 2) {
                        if (c0996g != null && c0996g.B0(d6.s.f21202A0.b())) {
                            MiCameraCompat.instance().applySnapshotTorch(builder, z4);
                        }
                        d6.K.b(builder, CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(i13 ^ 1), false);
                        d6.K.b(builder, CaptureRequest.FLASH_MODE, 2, false);
                        if (R() && i10 == 1) {
                            c3593b.s0();
                            return;
                        }
                        return;
                    }
                    if (i12 == 3) {
                        d6.K.b(builder, CaptureRequest.CONTROL_AE_MODE, 2, false);
                        d6.K.b(builder, CaptureRequest.FLASH_MODE, Integer.valueOf(!z7 ? 1 : 0), false);
                        return;
                    }
                    if (i12 == 101) {
                        if (lVarI != null) {
                            if (i10 == 6) {
                                CaptureResult captureResultC = this.f6924z.c();
                                this.L = (captureResultC == null || (c2259cB = M.b(captureResultC)) == null) ? 0 : c2259cB.d;
                            }
                            int iB = J3.d.b(Wb.f.e("camera_screen_light_wb", this.L));
                            int iT = C0998h.T();
                            int iE = Wb.f.e("camera_screen_light_delay", 0);
                            StringBuilder sbB = C0589l2.b(iB, iT, "applyFlashMode: FLASH_MODE_SCREEN_LIGHT_ON color = ", ", brightness = ", ", delay = ");
                            sbB.append(iE);
                            sbB.append(", mCameraHandler = ");
                            Handler handler = this.f6910s;
                            sbB.append(handler);
                            Log.d("MiCamera2", sbB.toString(), new Object[0]);
                            if (i10 == 6 || i10 == 3) {
                                lVarI.a(iB, iT);
                                K.s0(builder, iT, c0996g);
                                return;
                            } else {
                                if (i10 == 7) {
                                    if (iE == 0) {
                                        lVarI.b();
                                        return;
                                    } else {
                                        handler.postDelayed(new H1(lVarI, 9), iE);
                                        return;
                                    }
                                }
                                return;
                            }
                        }
                        return;
                    }
                    if (i12 == 200) {
                        d6.K.b(builder, CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(!z7 ? 1 : 0), false);
                        d6.K.b(builder, CaptureRequest.FLASH_MODE, num, false);
                        return;
                    }
                    num = null;
                    num = null;
                    Integer num4 = null;
                    switch (i12) {
                        case 103:
                            Log.d("MiCamera2", C0644w3.i("applyFlashMode: FLASH_MODE_SCREEN_LIGHT_AUTO applyType = ", i10), new Object[0]);
                            if (lVarI != null) {
                                lVarI.b();
                                return;
                            }
                            return;
                        case 104:
                        case 105:
                            Integer num5 = num;
                            synchronized (this.d) {
                                try {
                                    WeakReference<AbstractC0984a.k> weakReference = this.f6955i;
                                    kVar = weakReference != null ? weakReference.get() : null;
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                                break;
                            }
                            if (!c3593b.e.k2() || kVar == null) {
                                d6.K.b(builder, CaptureRequest.FLASH_MODE, num5, false);
                                return;
                            }
                            int iT2 = C0998h.T();
                            if (i10 == 6 || i10 == 3) {
                                kVar.b();
                                K.s0(builder, iT2, c0996g);
                            } else if (i10 == 7 && !com.android.camera.module.L.n()) {
                                kVar.a();
                            }
                            d6.K.b(builder, CaptureRequest.FLASH_MODE, num5, false);
                            return;
                        case 106:
                            if (this.f6871F.f6521a.f6593K0.a() || i10 == 1) {
                                d6.K.b(builder, CaptureRequest.FLASH_MODE, num, false);
                                return;
                            } else {
                                d6.K.b(builder, CaptureRequest.FLASH_MODE, 2, false);
                                return;
                            }
                        case 107:
                            d6.K.b(builder, CaptureRequest.CONTROL_AE_MODE, 1, false);
                            d6.K.b(builder, CaptureRequest.FLASH_MODE, 2, false);
                            if (C0998h.T1()) {
                                f0.f0 f0Var = (f0.f0) Z.a.i().v(f0.f0.class);
                                String componentValue = f0Var.getComponentValue(160);
                                numH = f0Var.h();
                                H h14 = this.f6871F.f6521a;
                                componentValue.getClass();
                                switch (componentValue) {
                                    case "1":
                                        num2 = null;
                                        num4 = numH;
                                        numH = null;
                                        break;
                                    case "2":
                                        num2 = null;
                                        break;
                                    case "3":
                                        num2 = numH;
                                        numH = null;
                                        break;
                                    default:
                                        numH = null;
                                        num2 = null;
                                        break;
                                }
                                MiCameraCompat.instance().applyFrontSoftLightBrightnessParameter(builder, c0996g.f7278f, num4);
                                K.Z(builder, c0996g, numH, h14);
                                MiCameraCompat.instance().applyFrontSoftLightLightModeParameter(builder, c0996g.f7278f, num2);
                                return;
                            }
                            return;
                        case 108:
                            break;
                        default:
                            return;
                    }
                }
                d6.K.b(builder, CaptureRequest.CONTROL_AE_MODE, 3, false);
                d6.K.b(builder, CaptureRequest.FLASH_MODE, 1, false);
                return;
            }
            num = 0;
            if (i12 == 0) {
            }
        } else {
            c3593b.s0();
        }
        z4 = false;
        AbstractC0984a.l lVarI2 = I();
        Log.d("MiCamera2", "applyFlashMode: flashMode = " + i12 + ", mScreenLightCallback = " + lVarI2, new Object[0]);
        if (i12 != 101) {
        }
        if (c0996g != null) {
            Log.d("CaptureRequestBuilder", A.O.b("applyScreenLightHint(): ", r15), new Object[0]);
            MiCameraCompat.instance().applyScreenLightHint(builder, r15);
        }
        if (i12 != 200) {
            K.s(c0996g, builder, false);
        }
        z7 = C3594c.f29863i;
        if (z7) {
            H h132 = this.f6871F.f6521a;
            num = 0;
            if (h132.f6723p0 <= 0) {
            }
        }
        if (i12 == 0) {
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportMIVI2", type = 0)
    public final void C2(AbstractC1001i0 abstractC1001i0, boolean z4) {
        synchronized (this.f6892b0) {
            try {
                if (this.f6886V.removeIf(new C0927t(abstractC1001i0, 2))) {
                    Log.d("MiCamera2", "removeShotIfMatch: removed:" + abstractC1001i0 + " ,size:" + this.f6886V.size() + " ,succeed:" + z4, new Object[0]);
                    x2(z4);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // P5.AbstractC0984a
    public final int[] D() {
        if (!U()) {
            if (!q2()) {
                return null;
            }
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.U0();
            return new int[]{F3.f.T().A(), F3.f.T().x(), F3.f.T().j()};
        }
        Set<String> setF = this.f6870E.F();
        final HashMap map = new HashMap(setF.size());
        Iterator<String> it = setF.iterator();
        while (it.hasNext()) {
            int i10 = Integer.parseInt(it.next());
            map.put(Integer.valueOf(i10), Float.valueOf(C0998h.l0(F3.f.T().O(i10), false)));
        }
        ArrayList arrayList = new ArrayList(map.keySet());
        arrayList.sort(new Comparator() { // from class: P5.S
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                HashMap map2 = map;
                return ((Float) map2.get((Integer) obj)).floatValue() < ((Float) map2.get((Integer) obj2)).floatValue() ? 1 : -1;
            }
        });
        int[] iArr = new int[arrayList.size()];
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            iArr[i11] = ((Integer) arrayList.get(i11)).intValue();
        }
        return iArr;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v27, resolved type: com.android.camera2.compat.MiCameraCompatBaseImpl */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r2v53 */
    public final void D1(CaptureRequest.Builder builder, int i10) {
        byte[] bArr;
        int i11;
        d6.K.b(builder, CaptureRequest.CONTROL_AF_TRIGGER, 0, false);
        C1(builder, i10);
        B1(builder, i10);
        LogC.v("MiCamera2", "  bokehCaps.info = " + Arrays.toString((byte[]) d6.K.i(builder.build(), d6.s.f21378j4, 47806)), new Object[0]);
        F1(builder);
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        boolean zX1 = c3593b.x1();
        C0996g c0996g = this.f6870E;
        if (zX1) {
            int width = this.f6871F.f6521a.f6679g.getWidth();
            int height = this.f6871F.f6521a.f6679g.getHeight();
            H h10 = this.f6871F.f6521a;
            a6.e eVar = new a6.e(width, height, h10.f6627T, h10.f6623S, C0998h.t(c0996g).floatValue(), true);
            int i12 = eVar.f8792a;
            MeteringRectangle[] meteringRectangleArr = K.f6799a;
            Log.d("CaptureRequestBuilder", C0644w3.i("applyMIVIRenderType: ", i12), new Object[0]);
            MiCameraCompat.instance().applyMIVIRenderType(builder, i12);
            if (eVar.f8792a != 0) {
                JSONObject jSONObject = (JSONObject) eVar.b;
                if (jSONObject == null) {
                    Log.e("MiCamera2", "MIVIRenderTag has not been initialized!", new Object[0]);
                } else {
                    Log.d("MiCamera2", "applySettingsForMIVIRender: " + jSONObject, new Object[0]);
                    K.h0(builder, jSONObject.toString().getBytes());
                }
            }
        }
        if (c3593b.x1()) {
            H h11 = this.f6871F.f6521a;
            Location location = h11.f6653a;
            List<Size> listD0 = c0996g.d0(h11.f6634V);
            float fO = Hg.g.o(this.f6871F.f6521a.f6688i);
            H h12 = this.f6871F.f6521a;
            int i13 = h12.f6641W2;
            boolean z7 = h12.f6753v1;
            int i14 = h12.f6627T;
            int i15 = h12.f6623S;
            float fFloatValue = C0998h.u(c0996g).floatValue();
            H h13 = this.f6871F.f6521a;
            b6.e eVar2 = new b6.e(location, listD0, fO, i13, z7, i14, i15, fFloatValue, h13.f6679g, h13.f6566D3);
            int i16 = eVar2.f8792a;
            MeteringRectangle[] meteringRectangleArr2 = K.f6799a;
            Log.d("CaptureRequestBuilder", C0644w3.i("applyMIVIWatermarkType: ", i16), new Object[0]);
            MiCameraCompat.instance().applyMIVIWatermarkType(builder, i16);
            if (eVar2.f8792a != 0) {
                JSONObject jSONObject2 = (JSONObject) eVar2.b;
                if (jSONObject2 == null) {
                    Log.e("MiCamera2", "MIVIWatermarkTag has not been initialized!", new Object[0]);
                } else {
                    Log.d("MiCamera2", "applySettingsForMIVIWatermark: " + jSONObject2, new Object[0]);
                    byte[] bytes = (jSONObject2.toString() + (char) 0).getBytes();
                    StringBuilder sb2 = new StringBuilder("applyMIVIWatermark: ");
                    sb2.append(Arrays.toString(bytes));
                    Log.d("CaptureRequestBuilder", sb2.toString(), new Object[0]);
                    MiCameraCompat.instance().applyMIVIWatermark(builder, bytes);
                }
            }
        }
        if (!c3593b.e.h7()) {
            H h14 = this.f6871F.f6521a;
            if (c0996g != null) {
                long j10 = h14.f6764y;
                StringBuilder sb3 = new StringBuilder("isFlashDurationSupported: ");
                d6.J<CaptureRequest.Key<Integer>> j11 = d6.s.f21256L2;
                sb3.append(c0996g.B0(j11.b()));
                Log.d("CaptureRequestBuilder", sb3.toString(), new Object[0]);
                if (c0996g.B0(j11.b())) {
                    MiCameraCompat.instance().applyTorchTimeBeforeShot(builder, j10);
                }
            }
        }
        K.P0(builder, this.f6871F.f6521a);
        K.p(c0996g, this.f6871F.f6521a, builder);
        H h15 = this.f6871F.f6521a;
        if (c0996g != null && c0996g.B0(d6.s.f21377j3.b())) {
            Log.e("CaptureRequestBuilder", "applyShutterTimestamp: " + h15.f6767y2, new Object[0]);
            MiCameraCompat.instance().applyShutterTimestamp(builder, h15.f6767y2);
        }
        K.X(builder, this.f6871F.f6521a);
        ?? r22 = (w2() || v2()) ? 1 : 0;
        if (c0996g != null && c0996g.B0(d6.s.f21392m1.b())) {
            Log.d("CaptureRequestBuilder", A.O.b("applyBackwardCaptureHint(): ", r22), new Object[0]);
            MiCameraCompat.instance().applyBackwardCaptureHint(builder, r22);
        }
        if (C3594c.f29863i && w2()) {
            Log.d("MiCamera2", "applySettingsForCapture: mtk needScreenLight, applyZsl false", new Object[0]);
            MiCameraCompat.instance().applyZsl(builder, false);
        }
        if (q2()) {
            int iG = G();
            int i17 = this.f6879O;
            if (i17 == -1 || i17 == iG) {
                int iHashCode = hashCode();
                int i18 = C0570h3.b;
                SparseIntArray sparseIntArray = C0570h3.f314a;
                if (i18 == 5 ? sparseIntArray.get(iHashCode) >= 30 : !(i18 == 10 ? sparseIntArray.get(iHashCode) < 20 : i18 != 15 || sparseIntArray.get(iHashCode) < 10)) {
                    int iHashCode2 = hashCode();
                    synchronized (C0570h3.class) {
                        C0570h3.f314a.put(iHashCode2, 0);
                    }
                }
            } else {
                int iHashCode3 = hashCode();
                SparseIntArray sparseIntArray2 = C0570h3.f314a;
                synchronized (C0570h3.class) {
                    C0570h3.f314a.put(iHashCode3, 0);
                }
            }
            this.f6879O = iG;
        }
        if (c3593b.B1()) {
            MiCameraCompat.instance().applyIspMetaType(builder, (byte) 2);
        }
        K.n(builder, this.f6871F.f6521a);
        K.l(c0996g, this.f6871F.f6521a, builder);
        K.m(c0996g, this.f6871F.f6521a, builder);
        K.N(i10, c0996g, this.f6871F.f6521a, builder);
        if (i10 == 3 && c0996g != null && c0996g.B0(d6.s.f21311W3.b())) {
            MiCameraCompat.instance().applyAbfFeatureEnable(builder, 1);
        }
        if (C0998h.R2(c0996g)) {
            K.G(builder, this.f6871F.f6521a);
        }
        if (i10 == 3 && (((i11 = this.f6871F.f6521a.f6635V0) == 6 || i11 == 11 || i11 == 15 || i11 == 5 || i11 == 8 || i11 == 13 || i11 == 7 || i11 == 19) && c0996g != null && c0996g.B0(d6.s.f21335b3.b()))) {
            Log.d("CaptureRequestBuilder", "applyParallelSnapshot: true", new Object[0]);
            MiCameraCompat.instance().applyParallelSnapshot(builder, true);
        }
        int i19 = this.f6871F.f6521a.f6641W2;
        if (i10 == 3 && i19 != -1 && c0996g != null && c0996g.B0(d6.s.f21349e3.b())) {
            Log.d("CaptureRequestBuilder", C0644w3.i("applyFrameRatio: ", i19), new Object[0]);
            MiCameraCompat.instance().applyFrameRatio(builder, i19);
        }
        Log.d("MiCamera2", "quickshot | applySettingsForCapture -> applyMixQuickShot", new Object[0]);
        H h16 = this.f6871F.f6521a;
        if (c0996g != null && c0996g.B0(d6.s.f21411p3.b()) && c3593b.e.V4()) {
            MiCameraCompat.instance().applyMixQuickShot(builder, h16.f6673e3);
        }
        K.d(c0996g, this.f6871F.f6521a, builder);
        K.r(c0996g, this.f6871F.f6521a, builder);
        K.O(c0996g, this.f6871F.f6521a, builder);
        H h17 = this.f6871F.f6521a;
        if (c0996g != null && c0996g.B0(d6.s.f21406o4.b()) && (bArr = h17.f6768y3) != null) {
            MiCameraCompat.instance().applyMiFdBeautyData(builder, bArr);
        }
        MiCameraCompat.instance().applyLiveShot(builder, com.android.camera.data.data.j.L() ? 1 : 0);
        Log.d("MiCamera2", "applySettingsForCapture: applyLiveShot: " + com.android.camera.data.data.j.L(), new Object[0]);
    }

    public final void D2() {
        Log.v("MiCamera2", "E: reset");
        Log.v("MiCamera2", "reset: hashcode:" + this.f6916v.f30011a.hashCode());
        synchronized (this.f6884T) {
            this.f6920x = true;
            this.f6918w = null;
        }
        G0 g02 = this.f6868D;
        g02.f6535n = null;
        g02.f6539r = null;
        g02.f6540s = null;
        g02.f6541t = null;
        g02.f6546y = null;
        g02.f6525a = null;
        g02.b = null;
        g02.f6533l = null;
        g02.f6527f = null;
        g02.f6536o = null;
        g02.f6537p = null;
        g02.d = null;
        g02.e = null;
        g02.f6528g = null;
        g02.f6538q = null;
        this.f6876K = 0;
        l0();
        F2("reset");
        SparseIntArray sparseIntArray = C0570h3.f314a;
        synchronized (C0570h3.class) {
            C0570h3.f314a.clear();
        }
        Log.v("MiCamera2", "X: reset");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00d9  */
    @Override // P5.AbstractC0984a
    @NonNull
    @JacocoIgnore(ignore = false, key = "isSatFusionShotSupported", type = 0)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final v9.d E() {
        C0996g c0996g;
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.e.getClass();
        v9.d dVar = new v9.d(0, 0, com.android.camera.data.data.o.s(), com.android.camera.data.data.o.s());
        StringBuilder sbJ = A.N.j("MiCamera2", "SAT_FUSION_SHOT_USER_CONFIG: " + dVar, new Object[0], "SAT_FUSION_SHOT_SUPPORTED: ");
        sbJ.append(C0998h.j1(this.f6870E));
        Log.d("MiCamera2", sbJ.toString(), new Object[0]);
        if (!C0998h.j1(this.f6870E)) {
            return v9.d.b;
        }
        CaptureResult captureResultC = this.f6924z.c();
        Byte b4 = captureResultC == null ? null : (Byte) d6.K.j(captureResultC, d6.I.f20818m1, 47806);
        Log.d("MiCamera2", "SAT_FUSION_PIPELINE_READY: " + b4, new Object[0]);
        if (b4 == null || b4.byteValue() == 0) {
            return v9.d.b;
        }
        boolean zS = com.android.camera.data.data.v.S();
        Log.d("MiCamera2", A.O.b("SAT_FUSION_SUPER_NIGHT_SE_ENABLED: ", zS), new Object[0]);
        if (zS) {
            return v9.d.b;
        }
        b.C0201b c0201bA = b.c.f12763a.a();
        if (c0201bA != null) {
            if (c0201bA.h()) {
                H h10 = this.f6871F.f6521a;
                boolean z7 = !h10.e2 && (!h10.f6666c3 || ((c0996g = this.f6870E) != null && (c0996g.U() & 255852544) != 0 && this.f6871F.f6521a.f6666c3 && x() > this.f6895e0)) && this.f6959m && c3593b.e.f2();
                Log.d("MiCamera2", A.O.b("SAT_FUSION_QUICKSHOT_NEEDED: ", z7), new Object[0]);
                if (z7) {
                    return v9.d.b;
                }
            }
        }
        H h11 = this.f6871F.f6521a;
        boolean z10 = h11.f6689i0 || 2 == h11.f6684h0;
        Log.d("MiCamera2", A.O.b("SAT_FUSION_FLASH_NEEDED: ", z10), new Object[0]);
        if (z10) {
            return v9.d.b;
        }
        boolean zA = this.f6871F.f6521a.f6593K0.a();
        Log.d("MiCamera2", A.O.b("SAT_FUSION_HDR_NEEDED: ", zA), new Object[0]);
        if (zA) {
            return v9.d.b;
        }
        int i10 = this.f6950a;
        Log.d("MiCamera2", C0644w3.i("SAT_FUSION_ACTUAL_CAMERA_ID: ", i10), new Object[0]);
        if (i10 != F3.f.T().F()) {
            return v9.d.b;
        }
        Surface surfaceK = r2() ? this.f6868D.k(G(), r2()) : null;
        Log.d("MiCamera2", "SAT_FUSION_MAIN_CAPTURE_SURFACE: " + surfaceK, new Object[0]);
        if (surfaceK == null) {
            return v9.d.b;
        }
        float f10 = this.f6871F.f6521a.f6658b0;
        Log.d("MiCamera2", A.S.e(f10, "SAT_FUSION_ZOOM_RATIO: "), new Object[0]);
        if (this.f6868D.n(2) != null && this.f6868D.n(3) != null && surfaceK == this.f6868D.n(2) && this.f6868D.n(3) != null && f10 >= 3.0f && f10 < 5.0f) {
            Log.d("MiCamera2", "SAT_FUSION_T_UT_COMBINATION: true", new Object[0]);
            return dVar.d() == 0 ? new v9.d(3, 1, dVar.b(), dVar.c()) : dVar.d() == 3 ? dVar : v9.d.b;
        }
        if (this.f6868D.n(1) != null && this.f6868D.n(3) != null && surfaceK == this.f6868D.n(1) && this.f6868D.n(3) != null && f10 >= 3.0f && f10 < 5.0f) {
            Log.d("MiCamera2", "SAT_FUSION_W_UT_COMBINATION: true", new Object[0]);
            return dVar.d() == 0 ? new v9.d(2, 1, dVar.b(), dVar.c()) : dVar.d() == 2 ? dVar : v9.d.b;
        }
        if (this.f6868D.n(0) == null || this.f6868D.n(1) == null || surfaceK != this.f6868D.n(0) || this.f6868D.n(1) == null || f10 >= 1.0f) {
            return v9.d.b;
        }
        Log.d("MiCamera2", "SAT_FUSION_UW_W_COMBINATION: true", new Object[0]);
        return dVar.d() == 0 ? new v9.d(1, 2, 1, 1) : dVar.d() == 1 ? dVar : v9.d.b;
    }

    @Override // P5.AbstractC0984a
    @JacocoIgnore(ignore = false, key = "isSupportFrontSoftLightAdjustSetting", type = 2)
    public final void E0(Integer num) {
        CaptureRequest.Builder builder = this.f6862A;
        MeteringRectangle[] meteringRectangleArr = K.f6799a;
        if (builder == null) {
            return;
        }
        MiCameraCompat.instance().applyFrontSoftLightBrightnessParameter(builder, this.f6870E.f7278f, num);
    }

    public final void E1(CaptureRequest.Builder builder) {
        K.c(builder, this.f6871F.f6521a);
        K.b(builder, this.f6871F.f6521a);
        H h10 = this.f6871F.f6521a;
        C0996g c0996g = this.f6870E;
        K.O0(c0996g, h10, builder);
        K.d0(c0996g, this.f6871F.f6521a, builder);
        K.g(builder, this.f6871F.f6521a.f6708m0, c0996g);
        K.H(builder, this.f6871F.f6521a.f6713n0, c0996g);
        K.Q(1, c0996g, this.f6871F.f6521a, builder);
        K.p(c0996g, this.f6871F.f6521a, builder);
        K.t(c0996g, this.f6871F.f6521a, builder);
        K.Y(3, c0996g, this.f6871F.f6521a, builder);
        if (Hg.g.x(this.f6871F.f6521a.f6556B3)) {
            K.F(c0996g, this.f6871F.f6521a, builder);
            K.r0(builder, this.f6871F.f6521a);
            K.t0(builder, this.f6871F.f6521a);
            MiCameraCompat.instance().applyCustomQualityEnable(builder, this.f6871F.f6521a.f6743t0);
            K.J(builder, this.f6871F.f6521a);
            K.K(c0996g, this.f6871F.f6521a, builder);
            K.L(builder, this.f6871F.f6521a);
            K.I(builder, this.f6871F.f6521a);
            K.j0(c0996g, this.f6871F.f6521a, builder);
        }
        if (Hg.g.y(this.f6871F.f6521a.f6556B3)) {
            K.g0(1, c0996g, this.f6871F.f6521a, builder);
            K.S(1, c0996g, this.f6871F.f6521a, builder);
        }
        if (Hg.g.A(this.f6871F.f6521a.f6556B3)) {
            K.N0(builder, this.f6871F.f6521a);
        }
        H h11 = this.f6871F.f6521a;
        if (Hg.g.z(h11.f6556B3, h11.f6551A3)) {
            int i10 = this.f6900j0 ? 3 : 1;
            K.g(builder, this.f6871F.f6521a.f6708m0, c0996g);
            K.H(builder, this.f6871F.f6521a.f6713n0, c0996g);
            K.g0(i10, c0996g, this.f6871F.f6521a, builder);
            K.S(i10, c0996g, this.f6871F.f6521a, builder);
            K.Q(i10, c0996g, this.f6871F.f6521a, builder);
            K.h(builder, this.f6871F.f6521a.f6694j0);
            K.c(builder, this.f6871F.f6521a);
            K.b(builder, this.f6871F.f6521a);
            K.W(builder, this.f6871F.f6521a);
        }
        H h12 = this.f6871F.f6521a;
        if (h12.f6556B3 == 169) {
            K.B0(builder, h12);
        }
        K.h(builder, 1);
        d6.K.b(builder, CaptureRequest.CONTROL_AF_TRIGGER, 0, false);
        C1(builder, 1);
        K.X(builder, this.f6871F.f6521a);
        K.G0(c0996g, this.f6871F.f6521a, builder);
        K.l0(c0996g, this.f6871F.f6521a, builder);
    }

    public final void E2() {
        Z0 z02;
        Log.v("MiCamera2", "E: resetConfigs");
        G g2 = this.f6871F;
        if (g2 != null) {
            g2.f6521a = new H();
        }
        G g10 = this.f6871F;
        if (g10 != null && (z02 = g10.b) != null) {
            synchronized (z02) {
                z02.b.clear();
            }
        }
        this.f6876K = 0;
        l0();
        Log.v("MiCamera2", "X: resetConfigs");
    }

    @Override // P5.AbstractC0984a
    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public final C0996g F() {
        return F3.f.T().O(C3231b.c(G(), R()));
    }

    @Override // P5.AbstractC0984a
    @JacocoIgnore(ignore = false, key = "isSupportFrontSoftLightAdjust", type = 2)
    public final void F0(Integer num) {
        K.Z(this.f6862A, this.f6870E, num, this.f6871F.f6521a);
    }

    public final void F1(CaptureRequest.Builder builder) {
        Object objA;
        int i10;
        Location location = this.f6871F.f6521a.f6653a;
        if (location != null) {
            d6.K.b(builder, CaptureRequest.JPEG_GPS_LOCATION, new Location(location), false);
        }
        Log.d("MiCamera2", "jpegRotation=" + this.f6871F.f6521a.f6623S, new Object[0]);
        d6.K.b(builder, CaptureRequest.JPEG_ORIENTATION, Integer.valueOf(this.f6871F.f6521a.f6623S), false);
        Size size = this.f6871F.f6521a.f6588J;
        if (size != null) {
            d6.K.b(builder, CaptureRequest.JPEG_THUMBNAIL_SIZE, new Size(size.getWidth(), size.getHeight()), false);
        }
        byte b4 = (byte) this.f6871F.f6521a.f6619R;
        if (C3594c.f29863i && (i10 = C2797b.f22971O) > 0 && i10 <= 100) {
            b4 = (byte) i10;
            Log.d("MiCamera2", C0644w3.i("applySettingsForJpeg, debug jpeg quality: ", b4), new Object[0]);
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        D9.c.a(Integer.class);
        try {
            Object obj = D9.c.b.get("captureExifThumbnailQuality");
            objA = obj instanceof Long ? Integer.valueOf((int) ((Number) obj).longValue()) : (Integer) obj;
        } catch (Throwable th2) {
            objA = We.l.a(th2);
        }
        Throwable thA = We.k.a(objA);
        if (thA != null) {
            C3766a.f30664a.getClass();
            if (!C3766a.b()) {
                thA = null;
            }
            Object obj2 = D9.c.b.get("captureExifThumbnailQuality");
            Log.w("CameraDynamicRepository", "failed cast " + (obj2 != null ? obj2.getClass() : null) + " to " + Integer.class, thA);
        }
        if (objA instanceof k.a) {
            objA = null;
        }
        int iIntValue = ((Number) (objA != null ? objA : 60)).intValue();
        byte b10 = (byte) (R2.e.contains(Integer.valueOf(iIntValue)) ? iIntValue : 60);
        Log.d("MiCamera2", B2.e(b4, b10, "jpegQuality = ", " thumbnailQuality = "), new Object[0]);
        d6.K.b(builder, CaptureRequest.JPEG_THUMBNAIL_QUALITY, Byte.valueOf(b10), false);
        d6.K.b(builder, CaptureRequest.JPEG_QUALITY, Byte.valueOf(b4), false);
    }

    public final void F2(String str) {
        synchronized (this.f6892b0) {
            try {
                if (s2()) {
                    return;
                }
                Log.d("MiCamera2", "resetShotQueue !!! " + str + " size:" + this.f6886V.size(), new Object[0]);
                Iterator<AbstractC1001i0> it = this.f6886V.iterator();
                while (it.hasNext()) {
                    it.next().getClass();
                }
                this.f6886V.clear();
                x2(false);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // P5.AbstractC0984a
    public final int G() {
        return L.d(this.f6924z.c());
    }

    @Override // P5.AbstractC0984a
    @JacocoIgnore(ignore = false, key = "isSupportFrontSoftLightAdjustSetting", type = 2)
    public final void G0(Integer num) {
        CaptureRequest.Builder builder = this.f6862A;
        MeteringRectangle[] meteringRectangleArr = K.f6799a;
        if (builder == null) {
            return;
        }
        MiCameraCompat.instance().applyFrontSoftLightLightModeParameter(builder, this.f6870E.f7278f, num);
    }

    public final void G1(CaptureRequest.Builder builder, boolean z4) {
        d6.K.b(builder, CaptureRequest.CONTROL_AF_TRIGGER, 1, false);
        K.c(builder, this.f6871F.f6521a);
        K.b(builder, this.f6871F.f6521a);
        K.X(builder, this.f6871F.f6521a);
        B1(builder, 1);
        if (!C3593b.C0436b.f29857a.e.h7() && !z4) {
            K.h(builder, 1);
        }
        if (v2() || w2() || C3594c.f29863i || C3594c.f29866l || z4) {
            C1(builder, 6);
        }
        K.p(this.f6870E, this.f6871F.f6521a, builder);
        K1(builder);
    }

    public final void G2() {
        Z z4;
        AbstractC0984a.f fVarU;
        k kVar = this.f6924z;
        if (kVar.f6940f != null && (fVarU = (z4 = Z.this).u()) != null) {
            x1(z4, kVar.f6940f, true);
            fVarU.onFocusStateChanged(kVar.f6940f);
            kVar.f6940f = null;
        }
        if (C3594c.f29863i || this.f6871F.f6521a.f6738s0 <= 166700000) {
            kVar.g(8);
            y().onFlashReady();
            O1();
        } else {
            d6.K.b(this.f6862A, CaptureRequest.CONTROL_AE_MODE, 1, false);
            d6.K.b(this.f6862A, CaptureRequest.FLASH_MODE, 0, false);
            q0();
            kVar.g(9);
        }
    }

    @Override // P5.AbstractC0984a
    public final int H() {
        return C3231b.c(G(), R());
    }

    @Override // P5.AbstractC0984a
    @JacocoIgnore(ignore = false, key = "isSupportFrontSoftLightAdjustSetting", type = 2)
    public final void H0(String str, Integer num) {
        Integer num2;
        Integer num3;
        CaptureRequest.Builder builder = this.f6862A;
        H h10 = this.f6871F.f6521a;
        MeteringRectangle[] meteringRectangleArr = K.f6799a;
        str.getClass();
        num2 = null;
        switch (str) {
            case "1":
                num3 = null;
                break;
            case "2":
                num3 = null;
                num2 = num;
                num = num3;
                break;
            case "3":
                num3 = num;
                num = null;
                break;
            default:
                num3 = null;
                num = num3;
                break;
        }
        C0996g c0996g = this.f6870E;
        if (builder != null) {
            MiCameraCompat.instance().applyFrontSoftLightBrightnessParameter(builder, c0996g.f7278f, num);
        }
        K.Z(builder, c0996g, num2, h10);
        if (builder == null) {
            return;
        }
        MiCameraCompat.instance().applyFrontSoftLightLightModeParameter(builder, c0996g.f7278f, num3);
    }

    public final void H1(CaptureRequest.Builder builder) {
        B1(builder, 1);
        C1(builder, 6);
        d6.K.b(builder, CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 1, false);
        K.X(builder, this.f6871F.f6521a);
    }

    public final void H2() {
        k kVar = this.f6924z;
        G0 g02 = this.f6868D;
        Log.v("MiCamera2", "runPreCaptureSequence");
        if (P1("runPreCaptureSequence")) {
            try {
                CaptureRequest.Builder builderA = this.f6916v.a(EnumC3628c.f30012a, this.f6871F.b);
                builderA.addTarget(g02.f6535n);
                if (C0998h.z0(this.f6870E) && (this.f6873H & 16) != 0) {
                    builderA.addTarget(g02.f6527f.getSurface());
                }
                H1(builderA);
                CaptureRequest captureRequestBuild = builderA.build();
                this.f6897g0 = captureRequestBuild.hashCode();
                kVar.g(6);
                N1(captureRequestBuild, kVar, this.f6910s, null);
            } catch (CameraAccessException | IllegalStateException e2) {
                g2(e2, "run pre capture sequence");
            }
        }
    }

    @Override // P5.AbstractC0984a
    public final void I0(int i10) {
        C0594m2.k(i10, "setISO: ", "MiCamera2");
        H h10 = this.f6871F.f6521a;
        if (h10.f6723p0 != i10) {
            h10.f6723p0 = i10;
            C1(this.f6862A, 1);
            CaptureRequest.Builder builder = this.f6862A;
            H h11 = this.f6871F.f6521a;
            C0996g c0996g = this.f6870E;
            K.Q(1, c0996g, h11, builder);
            K.g0(1, c0996g, this.f6871F.f6521a, this.f6862A);
            K.S(1, c0996g, this.f6871F.f6521a, this.f6862A);
        }
    }

    public final void I1(CaptureRequest.Builder builder) {
        Log.d("MiCamera2", "applySettingsForPreview: " + builder, new Object[0]);
        if (builder == null) {
            return;
        }
        C1(builder, 1);
        B1(builder, 1);
        K.a(builder, this.f6871F.f6521a.f6578G0);
        K.f(builder, this.f6871F.f6521a.f6582H0);
        H h10 = this.f6871F.f6521a;
        C0996g c0996g = this.f6870E;
        K.p(c0996g, h10, builder);
        K.O(c0996g, this.f6871F.f6521a, builder);
        d6.K.b(builder, CaptureRequest.CONTROL_AF_TRIGGER, 0, false);
        K.X(builder, this.f6871F.f6521a);
        if (C0998h.t3(c0996g)) {
            K.C(c0996g, this.f6871F.f6521a, builder);
        }
        K.q0(c0996g, builder, this.f6871F.f6521a.f6565D2);
        K.i(builder, 1, this.f6871F.f6521a);
        K.e(c0996g, this.f6871F.f6521a, builder);
        K1(builder);
        K.E0(c0996g, this.f6871F.f6521a, builder);
        CaptureRequest.Builder builder2 = this.f6862A;
        H h11 = this.f6871F.f6521a;
        if (builder2 != null && C0998h.V2(c0996g)) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.A();
        }
        K.C0(c0996g, this.f6871F.f6521a, builder);
        K.e0(c0996g, this.f6871F.f6521a, builder);
        d6.K.d(builder, d6.s.f21262M3, Byte.valueOf(this.f6871F.f6521a.f6692i3));
        if (C0998h.l2(c0996g)) {
            K.c0(1, c0996g, this.f6871F.f6521a, builder);
        }
        T0(com.android.camera.data.data.v.f0());
    }

    public final void I2(int i10) {
        Log.d("MiCamera2", C0644w3.i("setAFModeToPreview: focusMode=", i10), new Object[0]);
        K.h(this.f6862A, i10);
        d6.K.b(this.f6862A, CaptureRequest.CONTROL_AF_TRIGGER, 0, false);
        K.c(this.f6862A, this.f6871F.f6521a);
        K.b(this.f6862A, this.f6871F.f6521a);
        K.o0(this.f6862A, this.f6871F.f6521a);
        K.n0(this.f6862A, this.f6871F.f6521a);
        q0();
    }

    @Override // P5.AbstractC0984a
    @JacocoIgnore(ignore = false, key = "supportAlgoTypeShotInstance", type = 0)
    public final a1 J() {
        return this.f6903m0;
    }

    public final void J1(CaptureRequest.Builder builder) {
        if (builder == null) {
            return;
        }
        d6.K.b(builder, CaptureRequest.CONTROL_MODE, 1, false);
        C1(builder, 1);
        K.h(builder, this.f6871F.f6521a.f6694j0);
        K.c(builder, this.f6871F.f6521a);
        K.W(builder, this.f6871F.f6521a);
        K.b(builder, this.f6871F.f6521a);
        K.V(builder, this.f6871F.f6521a);
        K.o(builder, this.f6871F.f6521a);
        K.R(builder, this.f6871F.f6521a);
        H h10 = this.f6871F.f6521a;
        C0996g c0996g = this.f6870E;
        K.Q(1, c0996g, h10, builder);
        K.O0(c0996g, this.f6871F.f6521a, builder);
        K.p(c0996g, this.f6871F.f6521a, builder);
        K.a(builder, this.f6871F.f6521a.f6578G0);
        K.t(c0996g, this.f6871F.f6521a, builder);
        K.L0(c0996g, this.f6871F.f6521a, builder);
        K.M0(c0996g, this.f6871F.f6521a, builder);
        K.K0(c0996g, this.f6871F.f6521a, builder);
        K.N0(builder, this.f6871F.f6521a);
        K.F0(c0996g, this.f6871F.f6521a, builder);
        K.Y(3, c0996g, this.f6871F.f6521a, builder);
        K.O(c0996g, this.f6871F.f6521a, builder);
        K.G0(c0996g, this.f6871F.f6521a, builder);
        K.i0(c0996g, this.f6871F.f6521a, builder);
        K.J0(c0996g, this.f6871F.f6521a, builder);
        K.E(c0996g, this.f6871F.f6521a, builder);
        K.I0(c0996g, this.f6871F.f6521a, builder);
        K.D(c0996g, this.f6871F.f6521a, builder);
        K.b0(c0996g, this.f6871F.f6521a, builder);
        K.E0(c0996g, this.f6871F.f6521a, builder);
        K.B(c0996g, this.f6871F.f6521a, builder);
        H h11 = this.f6871F.f6521a;
        if (C0998h.V2(c0996g)) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.A();
        }
        K.A0(c0996g, this.f6871F.f6521a, builder);
        H h12 = this.f6871F.f6521a;
        if (Hg.g.z(h12.f6556B3, h12.f6551A3)) {
            int i10 = this.f6900j0 ? 3 : 1;
            K.g(builder, this.f6871F.f6521a.f6708m0, c0996g);
            K.H(builder, this.f6871F.f6521a.f6713n0, c0996g);
            K.g0(i10, c0996g, this.f6871F.f6521a, builder);
            K.S(i10, c0996g, this.f6871F.f6521a, builder);
            K.Q(i10, c0996g, this.f6871F.f6521a, builder);
            K.e0(c0996g, this.f6871F.f6521a, builder);
        }
        H h13 = this.f6871F.f6521a;
        if (h13.f6556B3 == 169) {
            K.B0(builder, h13);
        }
        K.Q0(builder, this.f6871F.f6521a);
        M1(builder, this.f6871F.f6521a.f6773z3);
    }

    public final void J2(da.f fVar) {
        Log.d("MiCamera2", "setCaptureBusyCallback: " + fVar, new Object[0]);
        if (fVar == null) {
            this.f6869D0 = null;
            return;
        }
        if (OfflineSessionManager.getInstance().isSessionOffline()) {
            synchronized (this.f6892b0) {
                try {
                    if (s2()) {
                        Log.d("MiCamera2", "setCaptureBusyCallback: shot queue empty", new Object[0]);
                        fVar.e(this, true);
                    } else {
                        this.f6869D0 = fVar;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // P5.AbstractC0984a
    public final float K() {
        return this.f6871F.f6521a.f6550A2;
    }

    @Override // P5.AbstractC0984a
    public final void K0(int i10, int i11) {
        Log.d("MiCamera2", A.S.g(5, new StringBuilder("setModuleParameter: ")), new Object[0]);
        H h10 = this.f6871F.f6521a;
        if (h10.f6556B3 != i10) {
            h10.f6556B3 = i10;
        }
        if (h10.f6551A3 != i11) {
            h10.f6551A3 = i11;
        }
    }

    @JacocoIgnore(ignore = false, key = "isMTKPlatform", type = 1)
    public final void K1(CaptureRequest.Builder builder) {
        if ((this.f6874I & 8) != 0) {
            MiCameraCompat.instance().applySuperNightRawEnabled(builder, true);
        }
    }

    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public final void K2(IImageReaderParameterSets iImageReaderParameterSets, OutputConfiguration outputConfiguration, boolean z4) {
        int i10 = iImageReaderParameterSets.imageType;
        if (i10 == 0) {
            if (z4) {
                return;
            }
            int iE2 = e2(this.f6871F.f6521a.c());
            outputConfiguration.setPhysicalCameraId(String.valueOf(iE2));
            Log.d("MiCamera2", "Binds main output stream to camera " + iE2, new Object[0]);
            return;
        }
        if (i10 == 1) {
            int iF2 = f2(this.f6871F.f6521a.c());
            outputConfiguration.setPhysicalCameraId(String.valueOf(iF2));
            Log.d("MiCamera2", "Binds sub output stream to camera " + iF2, new Object[0]);
        }
    }

    @Override // P5.AbstractC0984a
    public final void L() {
        if (Q1("handleLockFocus")) {
            K.a(this.f6862A, true);
            K.h(this.f6862A, 1);
            q0();
        }
    }

    @Override // P5.AbstractC0984a
    public final void L0(boolean z4) {
        this.f6871F.f6521a.f6733r0 = z4;
    }

    public final void L1(CaptureRequest.Builder builder, int i10) {
        if (i10 == 162 || i10 == 180 || i10 == 169 || i10 == 227 || i10 == 164) {
            H h10 = this.f6871F.f6521a;
            C0996g c0996g = this.f6870E;
            K.L0(c0996g, h10, builder);
            K.M0(c0996g, this.f6871F.f6521a, builder);
        }
    }

    public final void L2() throws CameraAccessException {
        Log.d("MiCamera2", "setVideoRecordControl: Enter with -> 2", new Object[0]);
        CaptureRequest.Builder builderA = this.f6916v.a(EnumC3628c.f30013c, this.f6871F.b);
        G0 g02 = this.f6868D;
        Surface surface = g02.f6535n;
        if (surface != null && surface.isValid()) {
            builderA.addTarget(g02.f6535n);
        }
        Surface surface2 = g02.f6541t;
        if (surface2 != null) {
            builderA.addTarget(surface2);
        }
        M1(builderA, 2);
        J1(builderA);
        this.f6862A = builderA;
        q0();
        Log.d("MiCamera2", C0644w3.i("setVideoRecordControl: Exit 2, reqId->", N1(this.f6864B, this.f6924z, this.f6910s, null)), new Object[0]);
    }

    @Override // P5.AbstractC0984a
    public final boolean M() {
        return this.f6907q0;
    }

    @Override // P5.AbstractC0984a
    public final void M0(int i10) {
        H h10 = this.f6871F.f6521a;
        int i11 = h10.f6634V;
        if (i11 != i10) {
            if (i11 != i10) {
                h10.f6634V = i10;
            }
            this.f6868D.v(h10, this.f6911s0, this.f6910s);
        }
    }

    public final void M1(CaptureRequest.Builder builder, int i10) {
        this.f6871F.f6521a.getClass();
        this.f6871F.f6521a.f6773z3 = i10;
        MeteringRectangle[] meteringRectangleArr = K.f6799a;
        if (builder == null) {
            return;
        }
        Log.d("CaptureRequestBuilder", C0644w3.i("applyVideoRecordControl: control=", i10), new Object[0]);
        d6.K.e(builder, d6.s.f21385l, Integer.valueOf(i10));
    }

    public final void M2(Surface surface, int i10, int i11, Surface surface2, Surface surface3, int i12, boolean z4, AbstractC0984a.d dVar, EnumC3628c enumC3628c) {
        if (P1("startPreviewSession")) {
            LogK.i("MiCamera2", String.format(Locale.ENGLISH, "startPreviewSession: ---------------------------operatingMode=0x%x previewCallback=%d rawCallbackType=%d", Integer.valueOf(i12), Integer.valueOf(i10), Integer.valueOf(i11)));
            CameraSchedulers.assertCameraSetupThread();
            this.f6881Q = z4;
            G0 g02 = this.f6868D;
            g02.f6535n = surface;
            g02.f6539r = surface2;
            g02.f6546y = surface3;
            this.f6873H = i10;
            this.f6874I = i11;
            this.f6876K = c2();
            synchronized (this.f6884T) {
                this.f6882R.clear();
            }
            try {
                if (z4) {
                    a2(i12, this.f6906p0);
                } else {
                    boolean z7 = C3593b.f29847h;
                    if (C3593b.C0436b.f29857a.e.J3()) {
                        X1(this.f6906p0);
                    } else {
                        Z1(this.f6906p0);
                    }
                }
                CaptureRequest.Builder builderA = this.f6916v.a(enumC3628c, this.f6871F.b);
                this.f6862A = builderA;
                I1(builderA);
                synchronized (this.f6884T) {
                    this.f6918w = null;
                    this.f6920x = true;
                }
                this.f6922y = new i(this.f6876K, dVar);
                W1(this.f6906p0, i10, i11, surface2);
                Y1(this.f6906p0);
                LogK.i("MiCamera2", "startPreviewSession: setup output configuration number: " + this.f6906p0.size());
                L3.l.g().c("3:cameraOpened2createCaptureSession@".concat(this.f6916v.c()));
                L3.l.g().m("4:[HAL]createCaptureSession@".concat(this.f6916v.c()));
                this.f6916v.b(i12, this.f6906p0, this.f6862A.build(), this.f6922y, this.f6910s, null);
            } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e2) {
                g2(e2, "start preview session");
            }
        }
    }

    @Override // P5.AbstractC0984a
    public final boolean N(boolean z4) {
        Byte b4;
        if (!s2()) {
            boolean z7 = C3593b.f29847h;
            if (!C3593b.C0436b.f29857a.e.J3()) {
                long jCurrentTimeMillis = System.currentTimeMillis() - this.f6888X;
                if (jCurrentTimeMillis > WorkRequest.MIN_BACKOFF_MILLIS) {
                    F2("isCaptureBusy: timeout:" + jCurrentTimeMillis);
                    return false;
                }
                if (z4) {
                    Log.d("MiCamera2", "isCaptureBusy: simple return true", new Object[0]);
                    return true;
                }
                k kVar = this.f6924z;
                if (kVar != null && kVar.c() != null && Jg.i.s()) {
                    Integer num = (Integer) kVar.c().get(CaptureResult.SENSOR_SENSITIVITY);
                    if (num == null || num.intValue() >= 800) {
                        Log.d("MiCamera2", A.W.e("isCaptureBusy: iso:", num), new Object[0]);
                        return true;
                    }
                    C0996g c0996g = this.f6870E;
                    if (c0996g != null) {
                        d6.J<CaptureResult.Key<Byte>> j10 = d6.I.f20727K;
                        if (c0996g.B0(j10.b()) && (b4 = (Byte) d6.K.j(kVar.c(), j10, d6.K.f20871a)) != null && b4.byteValue() > 0) {
                            Log.d("MiCamera2", "isCaptureBusy: sensorHdr:" + b4, new Object[0]);
                            return true;
                        }
                    }
                }
                if (jCurrentTimeMillis < 50) {
                    Log.d("MiCamera2", V1.A.c(jCurrentTimeMillis, "isCaptureBusy: time:"), new Object[0]);
                    return true;
                }
                int size = this.f6886V.size();
                if (size > this.f6894d0) {
                    Log.d("MiCamera2", C0644w3.i("isCaptureBusy: MiCamera2ShotQueue size:", size), new Object[0]);
                    return true;
                }
                int iX = x();
                if (iX > this.f6895e0 && !this.f6871F.f6521a.f6673e3) {
                    Log.d("MiCamera2", C0644w3.i("isCaptureBusy: number of HighQualityQuickShot:", iX), new Object[0]);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // P5.AbstractC0984a
    public final void N0(int i10) {
        H h10 = this.f6871F.f6521a;
        if (i10 > h10.f6646Y) {
            h10.f6646Y = i10;
            this.f6868D.v(h10, this.f6911s0, this.f6910s);
        }
    }

    public final int N1(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback, Handler handler, FocusTask focusTask) throws CameraAccessException {
        synchronized (this.f6884T) {
            try {
                CameraCaptureSession cameraCaptureSession = this.f6918w;
                if (cameraCaptureSession == null) {
                    Log.w("MiCamera2", "capture: null session", new Object[0]);
                    return 0;
                }
                boolean z4 = cameraCaptureSession instanceof CameraConstrainedHighSpeedCaptureSession;
                Log.d("MiCamera2", "capture, isHighSpeed " + z4, new Object[0]);
                if (!z4) {
                    if (this.f6905o0 != 0) {
                        Log.w("MiCamera2", "capture: session state is " + this.f6905o0, new Object[0]);
                        return 0;
                    }
                    O0.a.a("capture for camera " + this.f6950a, captureRequest);
                    return this.f6918w.capture(captureRequest, captureCallback, handler);
                }
                List<CaptureRequest> listCreateHighSpeedRequestList = C3594c.f29864j ? ((CameraConstrainedHighSpeedCaptureSession) this.f6918w).createHighSpeedRequestList(captureRequest) : T1(captureRequest);
                if (focusTask != null) {
                    focusTask.e(listCreateHighSpeedRequestList.get(0));
                }
                Iterator<CaptureRequest> it = listCreateHighSpeedRequestList.iterator();
                while (it.hasNext()) {
                    O0.a.a("capture burst for camera " + this.f6950a, it.next());
                }
                if (this.f6905o0 == 0) {
                    return this.f6918w.captureBurst(listCreateHighSpeedRequestList, captureCallback, handler);
                }
                Log.w("MiCamera2", "capture: session state is " + this.f6905o0, new Object[0]);
                return 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void N2(AbstractC1001i0 abstractC1001i0) {
        l4.j jVar;
        if (this.f6886V.offerLast(abstractC1001i0)) {
            this.f6888X = System.currentTimeMillis();
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.J3()) {
                this.f6887W.offerLast(abstractC1001i0);
                LogK.d("MiCamera2", "capture:mMiCamera2QuickViewQueue.offer,size: " + this.f6887W.size());
            }
            Log.d("MiCamera2", "capture: mMiCamera2ShotQueue.offer, size: " + this.f6886V.size(), new Object[0]);
        } else {
            Log.e("MiCamera2", "capture: mMiCamera2ShotQueue.offer failure, size: " + this.f6886V.size(), new Object[0]);
        }
        this.f6885U = abstractC1001i0;
        if (abstractC1001i0 != null) {
            if (q2() && !C3594c.f29863i) {
                Log.d("MiCamera2", "disableSat: E", new Object[0]);
                K.w0(this.f6870E, this.f6862A, false);
                q0();
                Log.d("MiCamera2", "disableSat: X", new Object[0]);
            }
            H h10 = this.f6871F.f6521a;
            boolean z7 = h10.f6666c3;
            boolean z10 = h10.f6670d3;
            Log.d("MiCamera2", "startShot holder: " + this.f6885U + ", isHQQuickShot:" + z7 + ", isQuickShot:" + z10, new Object[0]);
            AbstractC1001i0 abstractC1001i02 = this.f6885U;
            abstractC1001i02.f7447j = z7;
            abstractC1001i02.f7448k = z10;
            abstractC1001i02.f7444g = y();
            AbstractC1001i0 abstractC1001i03 = this.f6885U;
            synchronized (this.d) {
                jVar = this.f6956j;
            }
            abstractC1001i03.f7445h = jVar;
            this.f6885U.n();
        }
    }

    @Override // P5.AbstractC0984a
    public final boolean O() {
        k kVar = this.f6924z;
        if (kVar.c() != null) {
            AtomicInteger atomicInteger = kVar.f6939c;
            if (atomicInteger.get() != 0 && atomicInteger.get() != 1) {
                return true;
            }
        }
        return false;
    }

    @Override // P5.AbstractC0984a
    public final void O0(Size size) {
        if (Objects.equals(this.f6871F.f6521a.f6688i, size)) {
            return;
        }
        this.f6871F.f6521a.e(size);
        this.f6868D.v(this.f6871F.f6521a, this.f6911s0, this.f6910s);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:109:0x0290 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:136:0x02ea */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:142:0x030d */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:161:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x012e  */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [P5.y0] */
    /* JADX WARN: Type inference failed for: r14v10, types: [P5.V0, P5.o0] */
    /* JADX WARN: Type inference failed for: r14v11, types: [P5.T0, P5.o0] */
    /* JADX WARN: Type inference failed for: r14v12, types: [P5.J0, P5.o0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v13, types: [P5.J0, P5.o0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v16, types: [P5.i0] */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v20, types: [P5.i0] */
    /* JADX WARN: Type inference failed for: r14v21, types: [P5.g0, P5.i0] */
    /* JADX WARN: Type inference failed for: r14v22 */
    /* JADX WARN: Type inference failed for: r14v23 */
    /* JADX WARN: Type inference failed for: r14v24 */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v26 */
    /* JADX WARN: Type inference failed for: r14v27 */
    /* JADX WARN: Type inference failed for: r14v28 */
    /* JADX WARN: Type inference failed for: r14v29 */
    /* JADX WARN: Type inference failed for: r14v3, types: [P5.y0] */
    /* JADX WARN: Type inference failed for: r14v30 */
    /* JADX WARN: Type inference failed for: r14v31 */
    /* JADX WARN: Type inference failed for: r14v32 */
    /* JADX WARN: Type inference failed for: r14v33 */
    /* JADX WARN: Type inference failed for: r14v34 */
    /* JADX WARN: Type inference failed for: r14v35 */
    /* JADX WARN: Type inference failed for: r14v36 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6, types: [P5.y0] */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9, types: [P5.m0, P5.o0] */
    /* JADX WARN: Type inference failed for: r15v0, types: [P5.Z, P5.a] */
    /* JADX WARN: Type inference failed for: r4v29, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r4v32, types: [java.lang.StringBuilder] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void O1() {
        ?? a02;
        boolean z4;
        AbstractC1001i0 gVar;
        if (Q1("capture")) {
            Y y10 = this.f6914u;
            if (y10 != null) {
                y10.removeMessages(1);
            }
            a1 a1Var = this.f6903m0;
            if (a1Var != null && a1Var.f6993h == 2 && a1Var.f6991f != 0 && a1Var.f6989a != -1) {
                boolean z7 = C3593b.f29847h;
                if (C3593b.C0436b.f29857a.o1()) {
                    int i10 = a1Var.f6989a;
                    Log.w("MiCamera2", C0644w3.i("captureStillV2: algoType: ", i10), new Object[0]);
                    if (i10 == 1) {
                        gVar = new Q5.g(this, m(), a1Var);
                    } else if (i10 == 2) {
                        gVar = new Q5.c(this, m(), a1Var);
                    } else if (i10 == 3) {
                        gVar = new Q5.n(this, m(), a1Var);
                    } else if (i10 == 6) {
                        gVar = new Q5.m(this, m(), a1Var);
                    } else if (i10 == 7) {
                        gVar = new Q5.h(this, m(), a1Var);
                    } else if (i10 == 8) {
                        gVar = new Q5.i(this, m(), a1Var);
                    } else if (i10 == 10) {
                        gVar = new Q5.o(this, m(), a1Var);
                    } else if (i10 == 21) {
                        gVar = new Q5.l(this, m(), a1Var);
                    } else if (i10 != 24) {
                        switch (i10) {
                            case 17:
                                gVar = new Q5.b(this, m(), a1Var);
                                break;
                            case 18:
                                gVar = new Q5.k(this, m(), a1Var);
                                break;
                            case 19:
                                gVar = new Q5.f(this, m(), a1Var);
                                break;
                            default:
                                gVar = new Q5.e(this, m(), a1Var);
                                break;
                        }
                    } else {
                        gVar = new Q5.j(this, m(), a1Var);
                    }
                    N2(gVar);
                    return;
                }
            }
            int i11 = this.f6871F.f6521a.f6635V0;
            Log.w("MiCamera2", C0644w3.i("captureStillV1: algoType: ", i11), new Object[0]);
            boolean z10 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            boolean zY0 = c3593b.y0();
            k kVar = this.f6924z;
            ?? J22 = 0;
            J22 = 0;
            J22 = 0;
            J22 = 0;
            J22 = 0;
            J22 = 0;
            J22 = 0;
            J22 = 0;
            J22 = 0;
            J22 = 0;
            J22 = 0;
            if (zY0) {
                if (i11 == -10) {
                    J22 = Wb.c.c() ? true : Wb.c.a().isEmpty() ^ true ? new C0997g0(this, m(), this.f6903m0) : new C0989c0(this, m(), this.f6903m0);
                    J22.f7443f = this.f6871F.f6521a.g2;
                } else if (i11 == -9 || i11 == 16) {
                    J22 = new C0997g0(this, m(), this.f6903m0);
                    J22.f7443f = this.f6871F.f6521a.g2;
                } else if (i11 != 18) {
                    if (i11 == 20) {
                    }
                }
            } else if (c3593b.e.J3()) {
                int i12 = this.f6871F.f6521a.f6635V0;
                CaptureResult captureResultC = kVar.c();
                if (i12 == -11 || i12 == 101) {
                    J22 = new Q0(this, m());
                    J22.f7488w = captureResultC;
                    Log.d("MiCamera2", "initMtkMivi2ShotInstance: " + J22, new Object[0]);
                } else if (i12 != 102) {
                    Log.w("MiCamera2", C0644w3.i("no shot instance initialized for type ", i12), new Object[0]);
                } else {
                    J22 = new M0(this, m());
                    J22.f7488w = captureResultC;
                    Log.d("MiCamera2", "initMtkMivi2ShotInstance: " + J22, new Object[0]);
                }
            } else if (i11 == -7 || i11 == -6 || i11 == -5) {
                J22 = j2();
            } else if (i11 == 5) {
                v9.d dVarE = E();
                if (c3593b.F1()) {
                    H h10 = this.f6871F.f6521a;
                    int i13 = h10.f6684h0;
                    if ((i13 == 0 || (i13 == 3 && !h10.f6689i0)) && dVarE.d() != 1) {
                        C1024u0 c1024u0 = new C1024u0(this, kVar.c(), m());
                        if (c1024u0.y()) {
                            Log.d("MiCamera2", "mfnr raw algo", new Object[0]);
                            J22 = c1024u0;
                        }
                    }
                }
                if (J22 == 0) {
                    J22 = j2();
                }
            } else if (i11 == 6 || i11 == 7) {
                if (i11 == 7 && c3593b.F1()) {
                    H h11 = this.f6871F.f6521a;
                    int i14 = h11.f6684h0;
                    if (i14 == 0 || (i14 == 3 && !h11.f6689i0)) {
                        C1024u0 c1024u02 = new C1024u0(this, kVar.c(), m());
                        if (c1024u02.y()) {
                            Log.d("MiCamera2", "[portrait] mfnr raw algo", new Object[0]);
                            J22 = c1024u02;
                        }
                    }
                }
                if (J22 == 0) {
                    J22 = j2();
                }
            } else if (i11 == 8 || i11 == 11 || i11 == 13) {
                AbstractC1001i0 abstractC1001i0 = this.f6885U;
                boolean z11 = (abstractC1001i0 == null || (abstractC1001i0 instanceof C1017q0)) ? false : true;
                CaptureResult captureResultC2 = kVar.c();
                int i15 = this.f6871F.f6521a.f6637V2;
                v9.d dVarE2 = E();
                C1017q0 c1017q0 = new C1017q0(this, m());
                c1017q0.f7503J = 0;
                c1017q0.f7510R = false;
                c1017q0.f7511S = null;
                c1017q0.f7512T = null;
                c1017q0.f7514V = -1;
                c1017q0.f7515W = -1;
                c1017q0.f7516X = -1;
                c1017q0.f7517Y = -1;
                c1017q0.f7519a0 = false;
                c1017q0.f7488w = captureResultC2;
                c1017q0.f7518Z = i15;
                Log.d(c1017q0.f7441a, "fusionType -> " + dVarE2, new Object[0]);
                c1017q0.f7509Q = dVarE2;
                c1017q0.f7521c0 = z11;
                c1017q0.f7524f0 = this.f6903m0;
                J22 = c1017q0;
            } else if (i11 == 15) {
                CaptureResult captureResultC3 = kVar.c();
                J22 = new C1009m0(this, m());
                J22.f7478G = 19;
                J22.f7479H = -1;
                J22.f7480I = -1;
                J22.f7488w = captureResultC3;
            } else if (i11 == 19) {
                CaptureResult captureResultC4 = kVar.c();
                J22 = new V0(this, m());
                J22.f6848E = 21;
                J22.f6852I = false;
                J22.f6853J = -1;
                J22.f7488w = captureResultC4;
            } else if (i11 == 21) {
                C3497a c3497aM = m();
                CaptureResult captureResultC5 = kVar.c();
                J22 = new T0(this, c3497aM);
                J22.f6839E = 22;
                J22.f6841G = false;
                J22.f7488w = captureResultC5;
            }
            if (i11 == -8) {
                a02 = new A0(this);
            } else if (i11 == 12) {
                a02 = new C1005k0(this, -1, this.f6871F.f6521a.f6719o1);
            } else if (i11 == 14 || i11 == -3) {
                CaptureResult captureResultC6 = kVar.c();
                C3497a c3497aM2 = m();
                C0 c02 = new C0(this);
                c02.f6506A = captureResultC6;
                Z z12 = c02.b;
                if (z12.V1()) {
                    Log.d(c02.f7441a, "flash disable anchor", new Object[0]);
                    z4 = false;
                } else {
                    z4 = z12.f6871F.f6521a.f6560C2;
                }
                c02.f7450m = z4;
                if (c3497aM2 != null) {
                    synchronized (c3497aM2) {
                        c3497aM2.f29147c = 1;
                    }
                    c02.b.y2(c3497aM2);
                }
                c02.f6507B = new P9.i();
                D5.b.a().getClass();
                c02.f6508C = D5.b.b();
                c02.f7443f = this.f6871F.f6521a.g2;
                a02 = c02;
            } else {
                a02 = J22;
                if (i11 != -2) {
                    if (i11 == -1) {
                        kVar.c();
                        a02 = new C1034z0(this);
                    } else if (i11 == 0 || i11 == 1 || i11 == 2) {
                    }
                }
            }
            if (a02 == 0) {
                Log.e("MiCamera2", C0644w3.i("unexpected shot type: ", i11), new Object[0]);
            }
            if (i11 == -8) {
                this.f6885U = a02;
            } else {
                N2(a02);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void O2() {
        long j10;
        H h10 = this.f6871F.f6521a;
        boolean z4 = h10.f6723p0 == 0 || h10.f6738s0 == 0;
        if (C0998h.B0(this.f6870E)) {
            H h11 = this.f6871F.f6521a;
            if (h11.f6694j0 != 0) {
                int i10 = h11.f6684h0;
                if (i10 == 108 || i10 == 106) {
                    t2();
                } else {
                    boolean z7 = C3593b.f29847h;
                    C3593b c3593b = C3593b.C0436b.f29857a;
                    if (c3593b.e.q5() && z4) {
                        H2();
                    } else if (v2()) {
                        String strF7 = c3593b.e.f7();
                        if ((TextUtils.isEmpty(strF7) ? !r1.h7() : Boolean.parseBoolean(strF7)) && z4) {
                            this.f6924z.g(5);
                        } else {
                            t2();
                        }
                    }
                }
                Y y10 = this.f6914u;
                if (y10 != null) {
                    y10.removeMessages(1);
                    boolean z10 = C3593b.f29847h;
                    if (C3593b.C0436b.f29857a.e.h7()) {
                        Log.d("MiCamera2", "triggerPrecapture: current mFlashMaxTimeoutMs=" + this.f6901k0, new Object[0]);
                        j10 = this.f6901k0;
                        if (j10 <= 0) {
                            j10 = 4000;
                        }
                    } else {
                        j10 = com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS;
                    }
                    y10.sendEmptyMessageDelayed(1, j10);
                    return;
                }
                return;
            }
        }
        if (z4) {
            H2();
        } else {
            G2();
        }
    }

    @Override // P5.AbstractC0984a
    public final boolean P() {
        return L.f(this.f6870E, this.f6924z.c());
    }

    @JacocoForceIgnore
    public final boolean P1(String str) {
        C3627b c3627b = this.f6916v;
        if (!c3627b.b) {
            return true;
        }
        String str2 = "camera " + this.f6950a + " is closed when " + str;
        if (c3627b.b) {
            Log.d("MiCamera2", str2, new Object[0]);
            return false;
        }
        RuntimeException runtimeException = new RuntimeException(str2);
        if (C3594c.b) {
            throw runtimeException;
        }
        Log.w("MiCamera2", str2, runtimeException);
        return false;
    }

    @Override // P5.AbstractC0984a
    public final boolean Q() {
        return this.f6916v.b;
    }

    @Override // P5.AbstractC0984a
    @JacocoIgnore(ignore = false, key = "supportAlgoTypeShotInstance", type = 0)
    public final void Q0(a1 a1Var) {
        this.f6903m0 = a1Var;
    }

    @JacocoForceIgnore
    public final boolean Q1(String str) {
        synchronized (this.f6884T) {
            try {
                if (this.f6918w != null) {
                    return true;
                }
                String str2 = "session for camera " + this.f6950a + " is closed when " + str;
                if (this.f6920x) {
                    Log.d("MiCamera2", str2, new Object[0]);
                    return false;
                }
                RuntimeException runtimeException = new RuntimeException(str2);
                if (C3594c.b && !C3594c.d) {
                    throw runtimeException;
                }
                Log.w("MiCamera2", str2, runtimeException);
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // P5.AbstractC0984a
    public final boolean R() {
        return this.f6870E.w() == 0;
    }

    @Override // P5.AbstractC0984a
    @JacocoIgnore(ignore = false, key = "supportTeleFallbackSwitch", type = 2)
    public final void R0(boolean z4) {
        this.f6871F.f6521a.f6570E2 = z4;
    }

    public final boolean R1(int i10) {
        boolean z4;
        Locale locale = Locale.ENGLISH;
        StringBuilder sb2 = new StringBuilder("E: close: cameraId = ");
        int i11 = this.f6950a;
        sb2.append(i11);
        sb2.append(", reason = ");
        sb2.append(i10);
        LogK.i("MiCamera2", sb2.toString());
        if (i10 == 0) {
            A1();
        }
        C3627b c3627b = this.f6916v;
        if (c3627b.b) {
            z4 = false;
        } else {
            L3.l lVarG = L3.l.g();
            L3.a aVar = L3.a.f4706u0;
            lVarG.n(aVar);
            c3627b.f30011a.close();
            z4 = true;
            c3627b.b = true;
            this.f6880P.countDown();
            L3.l.g().p(aVar);
        }
        L3.l.g().q();
        if (OfflineSessionManager.getInstance().isOfflineSessionAllClosed()) {
            this.f6868D.a();
            if (this.f6885U != null) {
                this.f6885U = null;
            }
            D2();
        }
        LogK.i("MiCamera2", "X: close: cameraId = " + i11);
        return z4;
    }

    @Override // P5.AbstractC0984a
    public final boolean S(long j10) {
        for (AbstractC1001i0 abstractC1001i0 : this.f6886V) {
            if (j10 == abstractC1001i0.c()) {
                StringBuilder sbC = C0589l2.c(j10, "HQQuickShot timestamp match,ts:", ", isHQQuickShot:");
                sbC.append(abstractC1001i0.f7447j);
                Log.d("MiCamera2", sbC.toString(), new Object[0]);
                return abstractC1001i0.f7447j;
            }
        }
        return false;
    }

    @Override // P5.AbstractC0984a
    public final void S0(int i10) {
        boolean z4;
        H h10 = this.f6871F.f6521a;
        if (h10.f6628T0 != i10) {
            h10.f6628T0 = i10;
            z4 = true;
        } else {
            z4 = false;
        }
        Log.d("MiCamera2", "setTimeLapseSpeed timeLapseSpeed =  " + i10 + " changed = " + z4, new Object[0]);
        if (z4) {
            K.B0(this.f6862A, this.f6871F.f6521a);
        }
    }

    @Override // P5.AbstractC0984a
    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public final boolean T() {
        for (AbstractC1001i0 abstractC1001i0 : this.f6886V) {
            if (!abstractC1001i0.h()) {
                Log.d("MiCamera2", "isHighQualityQuickShotBusy: shutter is not return shot:" + abstractC1001i0, new Object[0]);
                return true;
            }
            if (abstractC1001i0 instanceof C1028w0) {
                Log.d("MiCamera2", "HighQualityQuickShotBusy: repeating shot exists", new Object[0]);
                return true;
            }
        }
        Log.d("MiCamera2", "HighQualityQuickShot shutter return", new Object[0]);
        return false;
    }

    @Override // P5.AbstractC0984a
    @JacocoIgnore(ignore = false, key = "isSupportTimedContinuousTag", type = 2)
    public final void T0(boolean z4) {
        if (this.f6871F.f6521a.f6556B3 == 163) {
            CaptureRequest.Builder builder = this.f6862A;
            MeteringRectangle[] meteringRectangleArr = K.f6799a;
            if (builder == null) {
                return;
            }
            Log.d("CaptureRequestBuilder", A.O.b("applyTimedContinuousEnable  = ", z4), new Object[0]);
            C0996g c0996g = this.f6870E;
            if (c0996g != null) {
                d6.J<CaptureRequest.Key<Boolean>> j10 = d6.s.e4;
                if (c0996g.B0(j10.b())) {
                    d6.K.d(builder, j10, Boolean.valueOf(z4));
                }
            }
        }
    }

    public final List<CaptureRequest> T1(CaptureRequest captureRequest) {
        CaptureRequest.Builder builder;
        if (captureRequest == null) {
            throw new IllegalArgumentException("Input capture request must not be null");
        }
        Collection targets = captureRequest.getTargets();
        Range range = (Range) captureRequest.get(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE);
        Log.d("MiCamera2", "createHighSpeedRequestList() fpsRange = " + range, new Object[0]);
        int iIntValue = ((Integer) range.getUpper()).intValue() / 30;
        if ((C3594c.f29864j || C3594c.f29865k) && ((Integer) range.getLower()).intValue() >= 120 && ((Integer) range.getUpper()).intValue() >= 120) {
            C0996g c0996g = this.f6870E;
            if (c0996g.f7397u3 == null) {
                try {
                    c0996g.f7397u3 = (HighSpeedVideoConfiguration[]) c0996g.d.get(C2698a.f22412a);
                } catch (Exception unused) {
                    Log.w("CameraCapabilities", "do not configuration android.control.availableHighSpeedVideoConfigurations", new Object[0]);
                    c0996g.f7397u3 = new HighSpeedVideoConfiguration[0];
                }
            }
            HighSpeedVideoConfiguration[] highSpeedVideoConfigurationArr = c0996g.f7397u3;
            if (highSpeedVideoConfigurationArr != null && highSpeedVideoConfigurationArr.length != 0) {
                int iIntValue2 = ((Integer) range.getUpper()).intValue();
                int length = highSpeedVideoConfigurationArr.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        break;
                    }
                    HighSpeedVideoConfiguration highSpeedVideoConfiguration = highSpeedVideoConfigurationArr[i10];
                    if (iIntValue2 == highSpeedVideoConfiguration.getFpsMax() && iIntValue2 == highSpeedVideoConfiguration.getFpsMin() && highSpeedVideoConfiguration.getBatchSizeMax() == 1) {
                        LogK.i("MiCamera2", "Qualcomm platform enable super buffer mode for " + iIntValue2 + " fps.");
                        iIntValue = 1;
                        break;
                    }
                    i10++;
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        CaptureRequest.Builder builder2 = new CaptureRequest.Builder(new CameraMetadataNative(captureRequest.getNativeCopy()), false, -1, captureRequest.getLogicalCameraId(), null);
        Iterator it = targets.iterator();
        Surface surface = (Surface) it.next();
        if (targets.size() != 1 || Xb.E.e(surface)) {
            d6.K.b(builder2, CaptureRequest.CONTROL_CAPTURE_INTENT, 3, false);
        } else {
            d6.K.b(builder2, CaptureRequest.CONTROL_CAPTURE_INTENT, 1, false);
        }
        builder2.setPartOfCHSRequestList(true);
        if (targets.size() == 2) {
            builder = new CaptureRequest.Builder(new CameraMetadataNative(captureRequest.getNativeCopy()), false, -1, captureRequest.getLogicalCameraId(), null);
            d6.K.b(builder, CaptureRequest.CONTROL_CAPTURE_INTENT, 3, false);
            builder.addTarget(surface);
            Surface surface2 = (Surface) it.next();
            builder.addTarget(surface2);
            builder.setPartOfCHSRequestList(true);
            if (!Xb.E.e(surface)) {
                surface = surface2;
            }
            builder2.addTarget(surface);
        } else {
            builder2.addTarget(surface);
            builder = null;
        }
        for (int i11 = 0; i11 < iIntValue; i11++) {
            if (i11 != 0 || builder == null) {
                arrayList.add(builder2.build());
            } else {
                arrayList.add(builder.build());
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    @Override // P5.AbstractC0984a
    @JacocoIgnore(ignore = false, key = "isSupportCameraRole", type = 0)
    public final boolean U() {
        C0996g c0996g = this.f6870E;
        if (36866 == c0996g.C() && c0996g.F() != null && !c0996g.F().isEmpty()) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.W2()) {
                return true;
            }
        }
        return false;
    }

    @Override // P5.AbstractC0984a
    public final void U0(int i10, Rect rect) {
        CaptureRequest captureRequest;
        Handler handler = this.f6910s;
        k kVar = this.f6924z;
        G0 g02 = this.f6868D;
        Log.d("MiCamera2", B2.f(rect, "startCinematicDollyRegion: "), new Object[0]);
        try {
            CaptureRequest.Builder builderK2 = k2(i10);
            builderK2.addTarget(g02.f6535n);
            Surface surface = g02.f6541t;
            if (surface != null && (captureRequest = this.f6864B) != null && captureRequest.containsTarget(surface)) {
                builderK2.addTarget(surface);
                Log.d("MiCamera2", "startCinematicDollyRegion addTarget recordSurface", new Object[0]);
            }
            I1(builderK2);
            L1(builderK2, i10);
            K.z(builderK2, rect);
            N1(builderK2.build(), kVar, handler, null);
            K.z(builderK2, new Rect(0, 0, 0, 0));
            N1(builderK2.build(), kVar, handler, null);
            q0();
            Z.a.i().m("pref_cinematic_intell_dolly_is_double_click", true);
        } catch (CameraAccessException unused) {
            Log.w("MiCamera2", "startCinematicDollyRegion error", new Object[0]);
        }
        Log.d("MiCamera2", "startCinematicDollyRegion end", new Object[0]);
    }

    @Override // P5.AbstractC0984a
    public final boolean V(int i10, Integer num) {
        k kVar = this.f6924z;
        if (num != null && num.intValue() < 0) {
            num = kVar.a();
        }
        LogC.v("MiCamera2", "isNeedFlashForAuto: currentAEState=" + num + ",flashMode=" + i10 + ",FlashState=" + kVar.b(), new Object[0]);
        if (i10 < 0) {
            i10 = this.f6871F.f6521a.f6684h0;
        }
        boolean z4 = num != null && num.intValue() == 4;
        boolean z7 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if ((1 & c3593b.e.R5()) == 0) {
            z4 = false;
        }
        if (3 != i10) {
            z4 = false;
        }
        boolean z10 = o2() ? false : z4;
        c3593b.e.getClass();
        return z10;
    }

    @Override // P5.AbstractC0984a
    public final void V0(Rect rect, int i10, byte b4) {
        CaptureRequest captureRequest;
        Handler handler = this.f6910s;
        k kVar = this.f6924z;
        C0996g c0996g = this.f6870E;
        G0 g02 = this.f6868D;
        Log.d("MiCamera2", "startCinematicFocus: " + rect + "  " + ((int) b4), new Object[0]);
        try {
            CaptureRequest.Builder builderK2 = k2(i10);
            builderK2.addTarget(g02.f6535n);
            Surface surface = g02.f6541t;
            if (surface != null && (captureRequest = this.f6864B) != null && captureRequest.containsTarget(surface)) {
                builderK2.addTarget(surface);
                Log.d("MiCamera2", "startCinematicFocus addTarget recordSurface", new Object[0]);
            }
            I1(builderK2);
            L1(builderK2, i10);
            K.y(builderK2, rect, b4);
            K.I0(c0996g, this.f6871F.f6521a, builderK2);
            H h10 = this.f6871F.f6521a;
            if (Hg.g.z(h10.f6556B3, h10.f6551A3)) {
                K.g(builderK2, this.f6871F.f6521a.f6708m0, c0996g);
            }
            N1(builderK2.build(), kVar, handler, null);
            K.y(builderK2, new Rect(0, 0, 0, 0), (byte) 0);
            N1(builderK2.build(), kVar, handler, null);
            q0();
        } catch (CameraAccessException unused) {
            Log.w("MiCamera2", "startCinematicFocus error", new Object[0]);
        } catch (IllegalStateException unused2) {
            Log.w("MiCamera2", "startCinematicFocus: camera is closed.", new Object[0]);
        }
        Log.d("MiCamera2", "startCinematicFocus end", new Object[0]);
    }

    @JacocoIgnore(ignore = false, key = "!useLegacyFlashMode", type = 0)
    public final boolean V1() {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.e.h7() && this.f6871F.f6521a.f6689i0) {
            Log.d("MiCamera2", "disableAnchorWhenFlash isNeedFlashOn", new Object[0]);
            return true;
        }
        c3593b.e.getClass();
        return false;
    }

    @Override // P5.AbstractC0984a
    public final boolean W() {
        int i10 = this.f6871F.f6521a.f6684h0;
        if (i10 != 1) {
            if (i10 == 3) {
                StringBuilder sb2 = new StringBuilder("isNeedFlashOn: auto mode state:  ae:");
                k kVar = this.f6924z;
                sb2.append(kVar.a());
                sb2.append(", flash:");
                sb2.append(kVar.b());
                Log.d("MiCamera2", sb2.toString(), new Object[0]);
                boolean z4 = C3593b.f29847h;
                C3593b.C0436b.f29857a.e.getClass();
                Integer numA = kVar.a();
                Integer numB = kVar.b();
                if (numA == null || numB == null || o2()) {
                    return false;
                }
                int iIntValue = numA.intValue();
                if (iIntValue != 1 && iIntValue != 2) {
                    if (iIntValue == 4) {
                        return true;
                    }
                    if (iIntValue != 5) {
                        return false;
                    }
                }
                return numB.intValue() == 3;
            }
            if (i10 != 101) {
                if (i10 == 106) {
                    return !r0.f6593K0.a();
                }
                if (i10 != 108) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v17, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r5v18, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r5v26, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r7v11, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r7v12, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r7v15, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // P5.AbstractC0984a
    public final void W0(FocusTask focusTask, int i10) {
        Log.v("MiCamera2", "startFocus: " + i10);
        if (P1("startFocus")) {
            try {
                this.f6924z.d = focusTask;
                this.f6890Z = focusTask.b;
                this.f6891a0 = 0L;
                CaptureRequest.Builder builderI2 = i2(i10);
                if (builderI2 == null) {
                    Log.w("MiCamera2", "startFocus afBuilder == null, return", new Object[0]);
                    return;
                }
                CaptureRequest.Key key = CaptureRequest.CONTROL_MODE;
                d6.K.b(builderI2, key, 1, false);
                E1(builderI2);
                d6.K.b(builderI2, CaptureRequest.CONTROL_AF_TRIGGER, 1, false);
                K1(builderI2);
                L1(builderI2, i10);
                MiCameraCompat.instance().applyLiveShot(builderI2, com.android.camera.data.data.j.L() ? 1 : 0);
                K.j(this.f6870E, this.f6871F.f6521a, builderI2);
                K.k(this.f6870E, this.f6871F.f6521a, builderI2);
                C0996g c0996g = this.f6870E;
                boolean zN0 = com.android.camera.data.data.o.n0();
                if (c0996g != null && c0996g.B0(d6.s.f21369i1.b())) {
                    MiCameraCompat.instance().applySATUltraWideLDC(builderI2, zN0);
                }
                if (Hg.g.A(this.f6871F.f6521a.f6556B3)) {
                    M1(builderI2, this.f6871F.f6521a.f6773z3);
                }
                if (i10 == 162 || i10 == 227) {
                    K.J0(this.f6870E, this.f6871F.f6521a, builderI2);
                    K.I0(this.f6870E, this.f6871F.f6521a, builderI2);
                    K.O(this.f6870E, this.f6871F.f6521a, builderI2);
                } else if (i10 == 171) {
                    if (C0998h.w1(this.f6870E)) {
                        K.w(this.f6870E, this.f6871F.f6521a, builderI2);
                    } else {
                        K.T(this.f6870E, this.f6871F.f6521a, builderI2);
                    }
                    K.O(this.f6870E, this.f6871F.f6521a, builderI2);
                    K.u0(this.f6870E, this.f6871F.f6521a, builderI2);
                    K.x(this.f6870E, this.f6871F.f6521a, builderI2);
                    K.v(this.f6870E, this.f6871F.f6521a, builderI2);
                    H h10 = this.f6871F.f6521a;
                    if ((h10.f6551A3 == 1) == false) {
                        K.u(this.f6870E, h10, builderI2);
                        e0.q qVarF = Z.a.f();
                        if (qVarF.B(qVarF.f21573r) == 171 && C0998h.w1(this.f6870E)) {
                            K.w(this.f6870E, this.f6871F.f6521a, builderI2);
                        } else {
                            K.M(this.f6870E, this.f6871F.f6521a, builderI2);
                        }
                    }
                }
                C1411c c1411c = (C1411c) Z.a.a().v(C1411c.class);
                if ((c1411c != null && c1411c.e) != false) {
                    K.b0(this.f6870E, this.f6871F.f6521a, builderI2);
                }
                if (com.android.camera.data.data.o.k0(i10)) {
                    C2199c.a(builderI2, true);
                    C2199c.c(builderI2, true);
                }
                if (C0998h.l2(this.f6870E)) {
                    K.c0(1, this.f6870E, this.f6871F.f6521a, builderI2);
                }
                CaptureRequest captureRequestBuild = builderI2.build();
                focusTask.e(captureRequestBuild);
                N1(captureRequestBuild, this.f6924z, this.f6910s, focusTask);
                H h11 = this.f6871F.f6521a;
                if (h11.f6694j0 != 1) {
                    h11.f6694j0 = 1;
                }
                d6.K.b(this.f6862A, key, 1, false);
                if (com.android.camera.data.data.o.k0(i10)) {
                    C2199c.a(this.f6862A, false);
                }
                if (Hg.g.A(this.f6871F.f6521a.f6556B3)) {
                    J1(this.f6862A);
                } else {
                    I1(this.f6862A);
                }
                q0();
            } catch (CameraAccessException e2) {
                LogK.e("MiCamera2", e2.getMessage());
                c0(e2.getReason());
            } catch (IllegalArgumentException e4) {
                Log.w("MiCamera2", "Failed to start focus: ", e4);
            }
        }
    }

    public final void W1(ArrayList arrayList, int i10, int i11, Surface surface) {
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.J3()) {
            H h10 = this.f6871F.f6521a;
            if (h10.f6683h != null) {
                G0 g02 = this.f6868D;
                e eVar = this.f6921x0;
                Handler handler = this.f6910s;
                ImageReader imageReader = g02.f6528g;
                if (imageReader != null) {
                    imageReader.close();
                    g02.f6528g = null;
                }
                Size size = h10.f6683h;
                if (size != null) {
                    Log.d("MiCameraSurfaceManager", C0644w3.j("getAlgorithmPreviewSize = ", size), new Object[0]);
                } else {
                    Log.e("MiCameraSurfaceManager", "getAlgorithmPreviewSize  is null", new Object[0]);
                }
                ImageReader imageReaderNewInstance = ImageReader.newInstance(size.getWidth(), size.getHeight(), h10.f6631U, h10.f6642X);
                g02.f6528g = imageReaderNewInstance;
                imageReaderNewInstance.setOnImageAvailableListener(eVar, handler);
                arrayList.add(new OutputConfiguration(this.f6868D.f6528g.getSurface()));
                LogK.i("MiCamera2", String.format(Locale.ENGLISH, "startPreviewSession: add QuickViewImageReader configuration: format=0x%x size=%dx%d", Integer.valueOf(this.f6868D.f6528g.getImageFormat()), Integer.valueOf(this.f6868D.f6528g.getWidth()), Integer.valueOf(this.f6868D.f6528g.getHeight())));
            }
        }
        if (i10 > 0) {
            this.f6868D.w(this.f6871F.f6521a, this.f6919w0, this.f6912t);
            arrayList.add(new OutputConfiguration(this.f6868D.f6527f.getSurface()));
            LogK.i("MiCamera2", String.format(Locale.ENGLISH, "startPreviewSession: add PreviewImageReader configuration: format=0x%x size=%dx%d", Integer.valueOf(this.f6868D.f6527f.getImageFormat()), Integer.valueOf(this.f6868D.f6527f.getWidth()), Integer.valueOf(this.f6868D.f6527f.getHeight())));
        }
        if ((this.f6874I & 1) != 0) {
            int i12 = i11 == 1 ? 4 : 10;
            G0 g03 = this.f6868D;
            Size size2 = this.f6871F.f6521a.f6712n;
            f fVar = this.f6923y0;
            Handler handler2 = this.f6910s;
            ImageReader imageReader2 = g03.f6533l;
            if (imageReader2 != null && (imageReader2.getWidth() != size2.getWidth() || g03.f6533l.getHeight() != size2.getHeight() || g03.f6533l.getMaxImages() != i12)) {
                g03.f();
            }
            ImageReader imageReaderNewInstance2 = ImageReader.newInstance(size2.getWidth(), size2.getHeight(), 32, i12);
            g03.f6533l = imageReaderNewInstance2;
            imageReaderNewInstance2.setOnImageAvailableListener(fVar, handler2);
            G0.t(g03.f6533l);
            arrayList.add(new OutputConfiguration(this.f6868D.f6533l.getSurface()));
            LogK.i("MiCamera2", String.format(Locale.ENGLISH, "startPreviewSession: add RawImageReader configuration: format=0x%x size=%dx%d", Integer.valueOf(this.f6868D.f6533l.getImageFormat()), Integer.valueOf(this.f6868D.f6533l.getWidth()), Integer.valueOf(this.f6868D.f6533l.getHeight())));
        }
        if (surface != null) {
            OutputConfiguration outputConfiguration = new OutputConfiguration(surface);
            outputConfiguration.setStreamUseCase(524549L);
            arrayList.add(outputConfiguration);
            LogK.i("MiCamera2", String.format(Locale.ENGLISH, "startPreviewSession: add zoomMapSurface configuration: format=0x%x size=%s", Integer.valueOf(Xb.E.b(surface)), Xb.E.d(surface).toString()));
        }
        G0 g04 = this.f6868D;
        if (g04.f6535n != null) {
            arrayList.add(0, new OutputConfiguration(this.f6868D.f6535n));
            this.f6862A.addTarget(this.f6868D.f6535n);
            LogK.i("MiCamera2", String.format(Locale.ENGLISH, "startPreviewSession: add PreviewSurface configuration: format=0x%x size=%s", Integer.valueOf(Xb.E.b(this.f6868D.f6535n)), Xb.E.d(this.f6868D.f6535n).toString()));
            return;
        }
        Size size3 = this.f6871F.f6521a.f6679g;
        g04.f6542u = new SurfaceTexture(false);
        OutputConfiguration outputConfiguration2 = new OutputConfiguration(new Size(size3.getWidth(), size3.getHeight()), SurfaceHolder.class);
        synchronized (this.f6884T) {
            this.f6882R.add(0, new Y5.h(100, outputConfiguration2));
        }
        arrayList.add(0, outputConfiguration2);
        LogK.i("MiCamera2", "startPreviewSession: first add PreviewSurface configuration: size=" + size3.getWidth() + "x" + size3.getHeight());
    }

    @Override // P5.AbstractC0984a
    public final boolean X() {
        k kVar = this.f6924z;
        return (kVar.c() == null || kVar.f6939c.get() == 0) ? false : true;
    }

    @Override // P5.AbstractC0984a
    public final void X0() {
        if (P1("startHighSpeedRecordPreview")) {
            Log.d("MiCamera2", "startHighSpeedRecordPreview", new Object[0]);
            M1(this.f6862A, 0);
            J1(this.f6862A);
            MiCameraCompat.instance().applyIsHfrPreview(this.f6862A, true);
            q0();
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportMIVI2InMTK", type = 0)
    public final void X1(ArrayList arrayList) {
        int i10 = this.f6871F.f6521a.f6556B3;
        boolean zR2 = r2();
        b bVar = this.f6913t0;
        a aVar = this.f6911s0;
        Handler handler = this.f6910s;
        C0996g c0996g = this.f6870E;
        G0 g02 = this.f6868D;
        if (zR2) {
            int[] iArrD = D();
            int length = iArrD.length;
            int i11 = 0;
            while (i11 < length) {
                int i12 = iArrD[i11];
                H h10 = this.f6871F.f6521a;
                g02.getClass();
                Size sizeJ = G0.j(h10, i12);
                int width = sizeJ.getWidth();
                int height = sizeJ.getHeight();
                int[] iArr = iArrD;
                ImageReader imageReaderNewInstance = ImageReader.newInstance(width, height, h10.f6634V, h10.f6646Y);
                imageReaderNewInstance.setOnImageAvailableListener(aVar, handler);
                g02.f6530i.put(Integer.valueOf(i12), imageReaderNewInstance);
                G0.t(imageReaderNewInstance);
                OutputConfiguration outputConfiguration = new OutputConfiguration(imageReaderNewInstance.getSurface());
                if (C0998h.T3(c0996g)) {
                    outputConfiguration.setPhysicalCameraId(String.valueOf(i12));
                }
                arrayList.add(outputConfiguration);
                Locale locale = Locale.ENGLISH;
                int i13 = length;
                LogK.i("MiCamera2", String.format(locale, "startPreviewSession: add SatImageReader configuration: format=0x%x size=%dx%d  satId=%d", Integer.valueOf(imageReaderNewInstance.getImageFormat()), Integer.valueOf(imageReaderNewInstance.getWidth()), Integer.valueOf(imageReaderNewInstance.getHeight()), Integer.valueOf(i12)));
                if (i10 == 163 && com.android.camera.data.data.h.X0(i10, c0996g) && C0998h.m2(c0996g)) {
                    H h11 = this.f6871F.f6521a;
                    Size sizeJ2 = G0.j(h11, i12);
                    ImageReader imageReaderNewInstance2 = ImageReader.newInstance(sizeJ2.getWidth(), sizeJ2.getHeight(), 256, h11.f6646Y);
                    imageReaderNewInstance2.setOnImageAvailableListener(bVar, handler);
                    g02.f6531j.put(Integer.valueOf(i12), imageReaderNewInstance2);
                    OutputConfiguration outputConfiguration2 = new OutputConfiguration(imageReaderNewInstance2.getSurface());
                    if (C0998h.T3(c0996g)) {
                        outputConfiguration2.setPhysicalCameraId(String.valueOf(i12));
                    }
                    arrayList.add(outputConfiguration2);
                    LogK.i("MiCamera2", String.format(locale, "startPreviewSession: add JpegImageReader configuration: format=0x%x size=%dx%d  satId=%d", Integer.valueOf(imageReaderNewInstance2.getImageFormat()), Integer.valueOf(imageReaderNewInstance2.getWidth()), Integer.valueOf(imageReaderNewInstance2.getHeight()), Integer.valueOf(i12)));
                }
                i11++;
                iArrD = iArr;
                length = i13;
            }
        } else {
            H h12 = this.f6871F.f6521a;
            if (h12.f6688i != null) {
                g02.v(h12, aVar, handler);
                arrayList.add(new OutputConfiguration(g02.f6525a.getSurface()));
                Locale locale2 = Locale.ENGLISH;
                LogK.i("MiCamera2", String.format(locale2, "startPreviewSession: add PhotoImageReader configuration: format=0x%x size=%dx%d", Integer.valueOf(g02.f6525a.getImageFormat()), Integer.valueOf(g02.f6525a.getWidth()), Integer.valueOf(g02.f6525a.getHeight())));
                if (i10 == 163 && com.android.camera.data.data.h.X0(i10, c0996g) && C0998h.m2(c0996g)) {
                    H h13 = this.f6871F.f6521a;
                    g02.d();
                    Size size = h13.f6688i;
                    ImageReader imageReaderNewInstance3 = ImageReader.newInstance(size.getWidth(), size.getHeight(), 256, h13.f6646Y);
                    g02.f6526c = imageReaderNewInstance3;
                    imageReaderNewInstance3.setOnImageAvailableListener(bVar, handler);
                    arrayList.add(new OutputConfiguration(g02.f6526c.getSurface()));
                    LogK.i("MiCamera2", String.format(locale2, "startPreviewSession: add JpegImageReader configuration: format=0x%x size=%dx%d", Integer.valueOf(g02.f6526c.getImageFormat()), Integer.valueOf(g02.f6526c.getWidth()), Integer.valueOf(g02.f6526c.getHeight())));
                }
            }
            if (this.f6871F.f6521a.f6703l != null && com.android.camera.data.data.m.j()) {
                H h14 = this.f6871F.f6521a;
                ImageReader imageReader = g02.b;
                if (imageReader != null) {
                    if (g02.f6545x) {
                        g02.f6532k.add(imageReader);
                        G0.r(g02.b);
                    } else {
                        imageReader.close();
                        G0.s(g02.b);
                        g02.b = null;
                    }
                }
                Size size2 = h14.f6703l;
                ImageReader imageReaderNewInstance4 = ImageReader.newInstance(size2.getWidth(), size2.getHeight(), h14.f6634V, h14.f6646Y);
                g02.b = imageReaderNewInstance4;
                imageReaderNewInstance4.setOnImageAvailableListener(aVar, handler);
                G0.t(g02.b);
                arrayList.add(new OutputConfiguration(g02.b.getSurface()));
                Locale locale3 = Locale.ENGLISH;
                LogK.i("MiCamera2", String.format(locale3, "startPreviewSession: add BinningImageReader configuration: format=0x%x size=%dx%d", Integer.valueOf(g02.b.getImageFormat()), Integer.valueOf(g02.b.getWidth()), Integer.valueOf(g02.b.getHeight())));
                H h15 = this.f6871F.f6521a;
                ImageReader imageReader2 = g02.f6544w;
                if (imageReader2 != null) {
                    if (g02.f6545x) {
                        g02.f6532k.add(imageReader2);
                        G0.r(g02.f6544w);
                    } else {
                        imageReader2.close();
                        G0.s(g02.f6544w);
                        g02.f6544w = null;
                    }
                }
                Size size3 = h15.f6707m;
                ImageReader imageReaderNewInstance5 = ImageReader.newInstance(size3.getWidth(), size3.getHeight(), h15.f6634V, h15.f6646Y);
                g02.f6544w = imageReaderNewInstance5;
                imageReaderNewInstance5.setOnImageAvailableListener(aVar, handler);
                G0.t(g02.f6544w);
                arrayList.add(new OutputConfiguration(g02.f6544w.getSurface()));
                LogK.i("MiCamera2", String.format(locale3, "startPreviewSession: add BinningTo16ImageReader configuration: format=0x%x size=%dx%d", Integer.valueOf(g02.f6544w.getImageFormat()), Integer.valueOf(g02.f6544w.getWidth()), Integer.valueOf(g02.f6544w.getHeight())));
            }
        }
        H h16 = this.f6871F.f6521a;
        int i14 = h16.f6635V0;
        if (i14 == 2 || i14 == -3 || i14 == 102) {
            if (h16.f6688i != null) {
                c cVar = this.f6915u0;
                g02.b();
                Size size4 = h16.f6688i;
                ImageReader imageReaderNewInstance6 = ImageReader.newInstance(size4.getWidth(), size4.getHeight(), h16.f6634V, h16.f6646Y);
                g02.d = imageReaderNewInstance6;
                imageReaderNewInstance6.setOnImageAvailableListener(cVar, handler);
                G0.t(g02.d);
                arrayList.add(new OutputConfiguration(g02.d.getSurface()));
                LogK.i("MiCamera2", String.format(Locale.ENGLISH, "startPreviewSession: add BokehImageReader configuration: format=0x%x size=%dx%d", Integer.valueOf(g02.d.getImageFormat()), Integer.valueOf(g02.d.getWidth()), Integer.valueOf(g02.d.getHeight())));
            }
            g02.u(this.f6871F.f6521a.f6688i, this.f6863A0, handler);
            arrayList.add(new OutputConfiguration(g02.f6537p.getSurface()));
            LogK.i("MiCamera2", String.format(Locale.ENGLISH, "startPreviewSession: add DepthReader configuration: format=0x%x size=%dx%d", Integer.valueOf(g02.f6537p.getImageFormat()), Integer.valueOf(g02.f6537p.getWidth()), Integer.valueOf(g02.f6537p.getHeight())));
        }
        H h17 = this.f6871F.f6521a;
        if (h17.f6592K != null) {
            d dVar = this.f6917v0;
            g02.g();
            Size size5 = h17.f6592K;
            ImageReader imageReaderNewInstance7 = ImageReader.newInstance(size5.getWidth(), size5.getHeight(), 842094169, h17.f6646Y);
            g02.e = imageReaderNewInstance7;
            imageReaderNewInstance7.setOnImageAvailableListener(dVar, handler);
            G0.t(g02.e);
            arrayList.add(new OutputConfiguration(g02.e.getSurface()));
            LogK.i("MiCamera2", String.format(Locale.ENGLISH, "startPreviewSession: add TuningImageReader configuration: format=0x%x size=%dx%d", Integer.valueOf(g02.e.getImageFormat()), Integer.valueOf(g02.e.getWidth()), Integer.valueOf(g02.e.getHeight())));
        }
    }

    @Override // P5.AbstractC0984a
    public final boolean Y(long j10) {
        for (AbstractC1001i0 abstractC1001i0 : this.f6886V) {
            if (j10 == abstractC1001i0.c()) {
                StringBuilder sbC = C0589l2.c(j10, "QuickShot timestamp match,ts:", ", isQuickShot:");
                sbC.append(abstractC1001i0.f7448k);
                Log.d("MiCamera2", sbC.toString(), new Object[0]);
                return abstractC1001i0.f7448k;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x010b A[Catch: CameraAccessException -> 0x00b9, TryCatch #1 {CameraAccessException -> 0x00b9, blocks: (B:6:0x0030, B:8:0x007e, B:11:0x00bc, B:12:0x00dd, B:15:0x00fa, B:17:0x00fe, B:19:0x0102, B:22:0x0114, B:23:0x011d, B:25:0x0123, B:26:0x0132, B:21:0x010b, B:30:0x01a9, B:13:0x00de, B:14:0x00f9), top: B:35:0x0030, inners: #0 }] */
    @Override // P5.AbstractC0984a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Y0(@NonNull Surface surface, @NonNull Surface surface2, int i10, Range range, AbstractC0984a.d dVar) {
        if (P1("startHighSpeedRecordSession")) {
            Locale locale = Locale.ENGLISH;
            LogK.i("MiCamera2", String.format(locale, "startHighSpeedRecordSession: operatingMode=0x%x previewSurface=%s recordSurface=%s fpsRange=%s", Integer.valueOf(i10), surface, surface2, range));
            G0 g02 = this.f6868D;
            g02.f6535n = surface;
            g02.f6541t = surface2;
            this.f6872G = range;
            this.f6876K = c2();
            try {
                CaptureRequest.Builder builderA = this.f6916v.a(EnumC3628c.f30013c, this.f6871F.b);
                this.f6862A = builderA;
                builderA.addTarget(this.f6868D.f6535n);
                List listAsList = Arrays.asList(this.f6868D.f6535n);
                LogK.i("MiCamera2", String.format(locale, "startHighSpeedRecordSession: add PreviewSurface configuration: format=0x%x size=%s", Integer.valueOf(Xb.E.b(this.f6868D.f6535n)), Xb.E.d(this.f6868D.f6535n).toString()));
                Surface surface3 = this.f6868D.f6541t;
                if (surface3 != null) {
                    this.f6862A.addTarget(surface3);
                    G0 g03 = this.f6868D;
                    listAsList = Arrays.asList(g03.f6535n, g03.f6541t);
                    LogK.i("MiCamera2", String.format(locale, "startHighSpeedRecordSession: add RecordSurface configuration: format=0x%x size=%s", Integer.valueOf(Xb.E.b(this.f6868D.f6541t)), Xb.E.d(this.f6868D.f6541t).toString()));
                }
                LogK.i("MiCamera2", "startHighSpeedRecordSession: setup output configuration number: " + listAsList.size());
                d6.K.b(this.f6862A, CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, this.f6872G, false);
                synchronized (this.f6884T) {
                    Log.d("MiCamera2", "startHighSpeedRecordSession: reset session " + this.f6918w, new Object[0]);
                    this.f6918w = null;
                    this.f6920x = true;
                }
                i iVar = this.f6922y;
                if (iVar == null) {
                    this.f6922y = new i(this.f6876K, dVar);
                } else {
                    WeakReference<AbstractC0984a.d> weakReference = iVar.b;
                    if ((weakReference != null ? weakReference.get() : null) == null) {
                    }
                }
                ArrayList arrayList = new ArrayList();
                Iterator it = listAsList.iterator();
                while (it.hasNext()) {
                    arrayList.add(new OutputConfiguration((Surface) it.next()));
                }
                LogK.i("MiCamera2", String.format(Locale.ENGLISH, "startHighSpeedRecordSession: operatingMode=0x%x", Integer.valueOf(i10)));
                L3.l.g().c("3:cameraOpened2createCaptureSession@" + this.f6916v.c());
                L3.l.g().m("4:[HAL]createCaptureSession@" + this.f6916v.c());
                C3627b c3627b = this.f6916v;
                CaptureRequest sessionParams = this.f6862A.build();
                j jVar = new j(this.f6876K, dVar);
                Handler handler = this.f6910s;
                c3627b.getClass();
                kotlin.jvm.internal.l.f(sessionParams, "sessionParams");
                kotlin.jvm.internal.l.f(handler, "handler");
                c3627b.b(i10, arrayList, sessionParams, jVar, handler, null);
            } catch (CameraAccessException e2) {
                c0(e2.getReason());
                Log.e("MiCamera2", "Failed to start high speed record session", e2);
            }
        }
    }

    public final void Y1(ArrayList arrayList) {
        G0 g02 = this.f6868D;
        if (g02.f6546y != null) {
            LogK.i("MiCamera2", "fillConfigureLivephoto E 524553");
            OutputConfiguration outputConfiguration = new OutputConfiguration(g02.f6546y);
            outputConfiguration.setStreamUseCase(524553L);
            arrayList.add(outputConfiguration);
            LogK.i("MiCamera2", "fillConfigureLivephoto X " + Xb.E.b(g02.f6546y) + ab.b + Xb.E.d(g02.f6546y).toString());
            LogK.i("MiCamera2", String.format(Locale.ENGLISH, "startPreviewSession: add LivephotoSurface configuration: format=0x%x size=%s", Integer.valueOf(Xb.E.b(g02.f6546y)), Xb.E.d(g02.f6546y).toString()));
        }
    }

    @Override // P5.AbstractC0984a
    public final boolean Z() {
        boolean z4;
        synchronized (this.f6884T) {
            try {
                z4 = this.f6918w != null && this.f6905o0 == 0;
            } finally {
            }
        }
        return z4;
    }

    @Override // P5.AbstractC0984a
    public final void Z0() {
        if (Q1("startHighSpeedRecording")) {
            Log.d("MiCamera2", "startHighSpeedRecording", new Object[0]);
            MiCameraCompat.instance().applyIsHfrPreview(this.f6862A, false);
            K.h(this.f6862A, 1);
            M1(this.f6862A, 1);
            q0();
        }
    }

    @JacocoIgnore(ignore = false, key = "!supportAlgoUp", type = 0)
    public final void Z1(ArrayList arrayList) {
        H h10 = this.f6871F.f6521a;
        Size size = h10.f6688i;
        Handler handler = this.f6910s;
        G0 g02 = this.f6868D;
        if (size != null) {
            g02.v(h10, this.f6911s0, handler);
            arrayList.add(new OutputConfiguration(g02.f6525a.getSurface()));
            LogK.i("MiCamera2", String.format(Locale.ENGLISH, "startPreviewSession: add PhotoImageReader configuration: format=0x%x size=%dx%d", Integer.valueOf(g02.f6525a.getImageFormat()), Integer.valueOf(g02.f6525a.getWidth()), Integer.valueOf(g02.f6525a.getHeight())));
        }
        H h11 = this.f6871F.f6521a;
        int i10 = h11.f6635V0;
        if (i10 == 2 || i10 == -3) {
            g02.u(h11.f6688i, this.f6863A0, handler);
            arrayList.add(new OutputConfiguration(g02.f6537p.getSurface()));
            Locale locale = Locale.ENGLISH;
            LogK.i("MiCamera2", String.format(locale, "startPreviewSession: add DepthReader configuration: format=0x%x size=%dx%d", Integer.valueOf(g02.f6537p.getImageFormat()), Integer.valueOf(g02.f6537p.getWidth()), Integer.valueOf(g02.f6537p.getHeight())));
            Size size2 = this.f6871F.f6521a.f6688i;
            h hVar = this.f6865B0;
            ImageReader imageReader = g02.f6538q;
            if (imageReader != null) {
                imageReader.close();
                g02.f6538q = null;
            }
            ImageReader imageReaderNewInstance = ImageReader.newInstance(size2.getWidth(), size2.getHeight(), 256, 2);
            g02.f6538q = imageReaderNewInstance;
            imageReaderNewInstance.setOnImageAvailableListener(hVar, handler);
            arrayList.add(new OutputConfiguration(g02.f6538q.getSurface()));
            LogK.i("MiCamera2", String.format(locale, "startPreviewSession: add PortraitRawImageReader configuration: format=0x%x size=%dx%d", Integer.valueOf(g02.f6538q.getImageFormat()), Integer.valueOf(g02.f6538q.getWidth()), Integer.valueOf(g02.f6538q.getHeight())));
        }
        if (C3594c.f29866l) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
        }
    }

    @Override // P5.AbstractC0984a
    public final void a(int i10) {
        C0996g c0996g;
        C0594m2.k(i10, "applyAudio2micStatus: ", "MiCamera2");
        H h10 = this.f6871F.f6521a;
        h10.f6728q0 = i10;
        CaptureRequest.Builder builder = this.f6862A;
        MeteringRectangle[] meteringRectangleArr = K.f6799a;
        if (builder == null || (c0996g = this.f6870E) == null) {
            return;
        }
        d6.J<CaptureRequest.Key<Integer>> j10 = d6.s.f21244I3;
        if (c0996g.B0(j10.b())) {
            int i11 = h10.f6728q0;
            Log.d("CaptureRequestBuilder", C0644w3.i("applyAudio2micStatus: ", i11), new Object[0]);
            d6.K.c(builder, j10, Integer.valueOf(i11), false);
        }
    }

    @Override // P5.AbstractC0984a
    public final boolean a0() {
        boolean z4;
        synchronized (this.f6892b0) {
            z4 = true;
            if (this.f6886V.size() <= 1) {
                z4 = false;
            }
        }
        return z4;
    }

    @Override // P5.AbstractC0984a
    public final void a1(Surface surface, Ka.q qVar, Handler handler) {
        Log.i("MiCamera2", "startLivephoto E", new Object[0]);
        CaptureRequest.Builder builder = this.f6862A;
        G0 g02 = this.f6868D;
        if (builder != null && surface != null) {
            g02.f6546y = surface;
            builder.addTarget(surface);
            Log.i("MiCamera2", "startLivephoto addTarget " + Xb.E.a(g02.f6546y), new Object[0]);
            q0();
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3593b.x0()) {
            Size size = this.f6871F.f6521a.f6755w;
            if (size == null) {
                Log.e("MiCamera2", "startLivephoto: get video size failed", new Object[0]);
                return;
            }
            PostProcServiceClient.getInstance().close();
            H h10 = this.f6871F.f6521a;
            ImageReader imageReader = g02.f6529h;
            if (imageReader != null) {
                imageReader.close();
                g02.f6529h = null;
            }
            if (qVar == null || handler == null) {
                Log.e("MiCameraSurfaceManager", "prepareLiverPhotoImageReader err listener = " + qVar + ", handler = " + handler, new Object[0]);
            } else {
                ImageReader imageReaderNewInstance = ImageReader.newInstance(size.getWidth(), size.getHeight(), 35, h10.f6646Y);
                g02.f6529h = imageReaderNewInstance;
                imageReaderNewInstance.setOnImageAvailableListener(qVar, handler);
            }
            PostProcServiceClient.getInstance().configSurface(size, 35, g02.f6529h.getSurface());
        }
        Log.i("MiCamera2", "startLivephoto X", new Object[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0124  */
    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a2(int i10, ArrayList arrayList) {
        S1();
        this.f6868D.f6543v = B2();
        boolean z4 = C3593b.f29847h;
        boolean z7 = (!C3593b.C0436b.f29857a.y0() && this.f6881Q && b.c.f12763a.a() == null) ? false : true;
        Log.d("MiCamera2", "startPreviewSessionImpl: " + C0998h.d1(this.f6870E), new Object[0]);
        int size = this.f6868D.f6543v.size();
        for (int i11 = 0; i11 < size; i11++) {
            Y5.e eVarValueAt = this.f6868D.f6543v.valueAt(i11);
            if (!eVarValueAt.f10254f.isParallel && eVarValueAt.f10253c) {
                Surface surface = eVarValueAt.e.getSurface();
                IImageReaderParameterSets iImageReaderParameterSets = eVarValueAt.f10254f;
                OutputConfiguration outputConfiguration = new OutputConfiguration(surface);
                int i12 = C0998h.d1(this.f6870E) ? 3 : 2;
                boolean z10 = C3594c.f29863i;
                if (z10 && this.f6871F.f6521a.d() && this.f6870E.w() == 1 && i11 < i12) {
                    K2(iImageReaderParameterSets, outputConfiguration, !C0998h.d1(this.f6870E));
                    if (C0998h.d1(this.f6870E) && iImageReaderParameterSets.imageType == 2) {
                        int iE2 = e2(this.f6871F.f6521a.c());
                        Log.d("MiCamera2", C0644w3.i("Binds tuning output stream to camera ", iE2), new Object[0]);
                        outputConfiguration.setPhysicalCameraId(String.valueOf(iE2));
                    }
                } else if (this.f6871F.f6521a.d() && C0998h.T3(this.f6870E)) {
                    K2(iImageReaderParameterSets, outputConfiguration, false);
                }
                if (iImageReaderParameterSets.getPhysicCameraId() == -1) {
                    if (!z7) {
                        outputConfiguration.enableSurfaceSharing();
                        synchronized (this.f6884T) {
                            Log.d("MiCamera2", "add surface to deferredOutputConfig: " + surface, new Object[0]);
                            this.f6882R.add(new Y5.h(this.f6868D.f6543v.keyAt(i11), outputConfiguration));
                        }
                    }
                    arrayList.add(outputConfiguration);
                    LogK.i("MiCamera2", String.format(Locale.ENGLISH, "startPreviewSession: add RemoteImageReader configuration: getPhysicCameraId=%d format=0x%x size=%s", Integer.valueOf(iImageReaderParameterSets.getPhysicCameraId()), Integer.valueOf(Xb.E.b(surface)), Xb.E.d(surface).toString()));
                } else {
                    if (C0998h.T3(this.f6870E)) {
                        outputConfiguration.setPhysicalCameraId(String.valueOf(iImageReaderParameterSets.getPhysicCameraId()));
                    } else {
                        if (z10) {
                            if (i10 == 36866 && C0998h.j1(this.f6870E) && eVarValueAt.d) {
                                outputConfiguration.setPhysicalCameraId(String.valueOf(iImageReaderParameterSets.getPhysicCameraId()));
                            }
                        }
                        if (!z7) {
                        }
                        arrayList.add(outputConfiguration);
                        LogK.i("MiCamera2", String.format(Locale.ENGLISH, "startPreviewSession: add RemoteImageReader configuration: getPhysicCameraId=%d format=0x%x size=%s", Integer.valueOf(iImageReaderParameterSets.getPhysicCameraId()), Integer.valueOf(Xb.E.b(surface)), Xb.E.d(surface).toString()));
                    }
                    if (!z7) {
                    }
                    arrayList.add(outputConfiguration);
                    LogK.i("MiCamera2", String.format(Locale.ENGLISH, "startPreviewSession: add RemoteImageReader configuration: getPhysicCameraId=%d format=0x%x size=%s", Integer.valueOf(iImageReaderParameterSets.getPhysicCameraId()), Integer.valueOf(Xb.E.b(surface)), Xb.E.d(surface).toString()));
                }
            }
        }
    }

    @Override // P5.AbstractC0984a
    @JacocoForceIgnore
    public final void b(int i10) {
        G0 g02 = this.f6868D;
        try {
            CaptureRequest.Builder builderK2 = k2(i10);
            builderK2.addTarget(g02.f6535n);
            if (p2()) {
                builderK2.addTarget(g02.f6541t);
                d6.K.b(builderK2, CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, this.f6872G, false);
            } else if (g02.f6541t != null && this.f6862A.build().containsTarget(g02.f6541t)) {
                builderK2.addTarget(g02.f6541t);
            }
            I1(builderK2);
            C0996g c0996g = this.f6870E;
            MeteringRectangle[] meteringRectangleArr = K.f6799a;
            if (c0996g != null && c0996g.B0(d6.s.f21240H3.b())) {
                LogP.i("CaptureRequestBuilder", "applyOfflineFlushEnable: 1");
                MiCameraCompat.instance().applyOfflineFlushEnable(builderK2, (byte) 1);
            }
            N1(builderK2.build(), this.f6924z, this.f6910s, null);
        } catch (CameraAccessException e2) {
            Log.e("MiCamera2", "CameraAccessException:" + e2.getMessage(), new Object[0]);
        }
    }

    @Override // P5.AbstractC0984a
    public final void b0(boolean z4) {
        if (Q1("lockExposure")) {
            if (z4) {
                this.f6871F.d(true);
            } else {
                this.f6924z.g(4);
            }
            K.a(this.f6862A, true);
            q0();
        }
    }

    @Override // P5.AbstractC0984a
    public final void b1(AbstractC0984a.j jVar, G3.a aVar) {
        if (Q1("startPreviewCallback")) {
            Log.v("MiCamera2", "startPreviewCallback");
            int i10 = this.f6873H;
            if (i10 > 0) {
                if ((i10 & 16) != 0 && aVar != null) {
                    synchronized (this.d) {
                        this.f6952f = aVar;
                    }
                }
                if (jVar != null) {
                    synchronized (this.d) {
                        this.e = jVar;
                    }
                }
                if (this.f6875J) {
                    return;
                }
                this.f6875J = true;
                this.f6862A.addTarget(this.f6868D.f6527f.getSurface());
            }
        }
    }

    public final ArrayList b2(@NonNull Surface surface, @NonNull Surface surface2, boolean z4) {
        List<Surface> listAsList;
        Size size;
        Locale locale = Locale.ENGLISH;
        G0 g02 = this.f6868D;
        LogK.i("MiCamera2", String.format(locale, "startRecordSession: add PreviewSurface configuration: format=0x%x size=%s", Integer.valueOf(Xb.E.b(g02.f6535n)), Xb.E.d(g02.f6535n)));
        Surface surface3 = g02.f6541t;
        if (surface3 == null) {
            listAsList = Arrays.asList(g02.f6535n);
        } else {
            LogK.i("MiCamera2", String.format(locale, "startRecordSession: add RecordSurface configuration: format=0x%x size=%s", Integer.valueOf(Xb.E.b(surface3)), Xb.E.d(g02.f6541t)));
            if (z4) {
                H h10 = this.f6871F.f6521a;
                if (h10 != null && (size = h10.f6569E1) != null) {
                    ImageReader imageReader = g02.f6536o;
                    if (imageReader != null) {
                        imageReader.close();
                        g02.f6536o = null;
                    }
                    ImageReader imageReaderNewInstance = ImageReader.newInstance(size.getWidth(), size.getHeight(), 256, 2);
                    g02.f6536o = imageReaderNewInstance;
                    imageReaderNewInstance.setOnImageAvailableListener(this.f6925z0, this.f6910s);
                }
                ImageReader imageReader2 = g02.f6536o;
                if (imageReader2 != null) {
                    List listAsList2 = Arrays.asList(g02.f6535n, g02.f6541t, imageReader2.getSurface());
                    LogK.i("MiCamera2", String.format(locale, "startRecordSession: add VideoSnapshotImageReader configuration: format=0x%x size=%dx%d", Integer.valueOf(imageReader2.getImageFormat()), Integer.valueOf(imageReader2.getWidth()), Integer.valueOf(imageReader2.getHeight())));
                    listAsList = listAsList2;
                } else {
                    listAsList = Arrays.asList(g02.f6535n, g02.f6541t);
                }
            } else {
                listAsList = Arrays.asList(g02.f6535n, g02.f6541t);
            }
        }
        ArrayList arrayList = new ArrayList(listAsList.size());
        for (Surface surface4 : listAsList) {
            OutputConfiguration outputConfiguration = new OutputConfiguration(surface4);
            if (Build.VERSION.SDK_INT >= 33 && this.f6870E.r0()) {
                boolean zT0 = com.android.camera.data.data.h.t0();
                Log.d("MiCamera2", A.O.b("isHdr10PlusOn = ", zT0), new Object[0]);
                if (zT0 && (surface4 == surface || surface4 == surface2)) {
                    outputConfiguration.setDynamicRangeProfile(8L);
                }
            }
            arrayList.add(outputConfiguration);
        }
        LogK.i("MiCamera2", "startRecordSession: setup output configuration number: " + listAsList.size());
        return arrayList;
    }

    @Override // P5.AbstractC0984a
    @JacocoIgnore(ignore = false, key = "isSupportSprdCaptureMode", type = 2)
    public final void c(boolean z4) {
        int iD;
        C0996g c0996g = this.f6870E;
        if (c0996g == null || !c0996g.B0(d6.s.f21217D0.b())) {
            return;
        }
        if (z4) {
            boolean z7 = C3593b.f29847h;
            iD = C3593b.C0436b.f29857a.e.D();
        } else {
            iD = 1;
        }
        Log.d("MiCamera2", C0644w3.i("applySprdCaptureMode for preview request: ", iD), new Object[0]);
        MiCameraCompat.instance().applySprdCaptureMode(this.f6862A, iD);
    }

    @Override // P5.AbstractC0984a
    public final void c1(Surface surface, int i10, int i11, Surface surface2, Surface surface3, int i12, boolean z4, Camera2Module camera2Module) {
        M2(surface, i10, i11, surface2, surface3, i12, z4, camera2Module, EnumC3628c.f30012a);
    }

    public final int c2() {
        int i10 = this.f6876K + 1;
        this.f6876K = i10;
        if (i10 == Integer.MAX_VALUE) {
            this.f6876K = 0;
        }
        Log.v("MiCamera2", "generateSessionId: id=" + this.f6876K);
        return this.f6876K;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r7v2, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r7v3, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r7v5, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // P5.AbstractC0984a
    public final void d(int i10) {
        k kVar = this.f6924z;
        C0996g c0996g = this.f6870E;
        if (Q1("cancelFocus")) {
            try {
                CaptureRequest.Builder builderI2 = i2(i10);
                if (builderI2 == null) {
                    Log.w("MiCamera2", "cancelFocus afBuilder == null, return", new Object[0]);
                    return;
                }
                boolean zL = com.android.camera.data.data.j.L();
                MeteringRectangle[] meteringRectangleArr = K.f6799a;
                MiCameraCompat.instance().applyLiveShot(builderI2, zL ? 1 : 0);
                boolean z4 = true;
                K.h(builderI2, 1);
                d6.K.b(builderI2, CaptureRequest.CONTROL_AF_TRIGGER, 2, false);
                K.O0(c0996g, this.f6871F.f6521a, builderI2);
                int i11 = 3;
                C1(builderI2, kVar.f6939c.get() == 3 ? 6 : 1);
                K.g(builderI2, this.f6871F.f6521a.f6708m0, c0996g);
                K.H(builderI2, this.f6871F.f6521a.f6713n0, c0996g);
                K.Q(1, c0996g, this.f6871F.f6521a, builderI2);
                K.p(c0996g, this.f6871F.f6521a, builderI2);
                K.Y(3, c0996g, this.f6871F.f6521a, builderI2);
                if (Hg.g.x(this.f6871F.f6521a.f6556B3)) {
                    K.F(c0996g, this.f6871F.f6521a, builderI2);
                    K.r0(builderI2, this.f6871F.f6521a);
                    K.t0(builderI2, this.f6871F.f6521a);
                    MiCameraCompat.instance().applyCustomQualityEnable(builderI2, this.f6871F.f6521a.f6743t0);
                    K.J(builderI2, this.f6871F.f6521a);
                    K.K(c0996g, this.f6871F.f6521a, builderI2);
                    K.L(builderI2, this.f6871F.f6521a);
                    K.I(builderI2, this.f6871F.f6521a);
                    K.j0(c0996g, this.f6871F.f6521a, builderI2);
                }
                if (Hg.g.A(this.f6871F.f6521a.f6556B3)) {
                    M1(builderI2, this.f6871F.f6521a.f6773z3);
                }
                if (Hg.g.y(this.f6871F.f6521a.f6556B3)) {
                    K.g0(1, c0996g, this.f6871F.f6521a, builderI2);
                    K.S(1, c0996g, this.f6871F.f6521a, builderI2);
                }
                H h10 = this.f6871F.f6521a;
                if (Hg.g.z(h10.f6556B3, h10.f6551A3)) {
                    if (!this.f6900j0) {
                        i11 = 1;
                    }
                    K.g(builderI2, this.f6871F.f6521a.f6708m0, c0996g);
                    K.H(builderI2, this.f6871F.f6521a.f6713n0, c0996g);
                    K.g0(i11, c0996g, this.f6871F.f6521a, builderI2);
                    K.S(i11, c0996g, this.f6871F.f6521a, builderI2);
                    K.Q(i11, c0996g, this.f6871F.f6521a, builderI2);
                    K.W(builderI2, this.f6871F.f6521a);
                }
                if (i10 == 169) {
                    K.B0(builderI2, this.f6871F.f6521a);
                }
                if (i10 == 162 || i10 == 227) {
                    K.J0(c0996g, this.f6871F.f6521a, builderI2);
                    K.I0(c0996g, this.f6871F.f6521a, builderI2);
                    K.O(c0996g, this.f6871F.f6521a, builderI2);
                } else if (i10 == 171) {
                    if (C0998h.w1(c0996g)) {
                        K.w(c0996g, this.f6871F.f6521a, builderI2);
                    } else {
                        K.T(c0996g, this.f6871F.f6521a, builderI2);
                    }
                    K.O(c0996g, this.f6871F.f6521a, builderI2);
                    K.u0(c0996g, this.f6871F.f6521a, builderI2);
                    K.x(c0996g, this.f6871F.f6521a, builderI2);
                    K.v(c0996g, this.f6871F.f6521a, builderI2);
                    H h11 = this.f6871F.f6521a;
                    if ((h11.f6551A3 == 1) == false) {
                        K.u(c0996g, h11, builderI2);
                        e0.q qVarF = Z.a.f();
                        if (qVarF.B(qVarF.f21573r) == 171 && C0998h.w1(c0996g)) {
                            K.w(c0996g, this.f6871F.f6521a, builderI2);
                        } else {
                            K.M(c0996g, this.f6871F.f6521a, builderI2);
                        }
                    }
                }
                K.X(builderI2, this.f6871F.f6521a);
                K.t(c0996g, this.f6871F.f6521a, builderI2);
                K.l0(c0996g, this.f6871F.f6521a, builderI2);
                if (C0998h.l2(c0996g)) {
                    K.c0(1, c0996g, this.f6871F.f6521a, builderI2);
                }
                C1411c c1411c = (C1411c) Z.a.a().v(C1411c.class);
                if (c1411c == null || !c1411c.e) {
                    z4 = false;
                }
                if (z4) {
                    K.b0(c0996g, this.f6871F.f6521a, builderI2);
                }
                K1(builderI2);
                L1(builderI2, i10);
                N1(builderI2.build(), kVar, this.f6910s, null);
                H h12 = this.f6871F.f6521a;
                if (!Arrays.equals(h12.b, (Object[]) null)) {
                    h12.b = null;
                }
                H h13 = this.f6871F.f6521a;
                if (!Arrays.equals(h13.f6662c, (Object[]) null)) {
                    h13.f6662c = null;
                }
                H h14 = this.f6871F.f6521a;
                if (!Arrays.equals(h14.d, (Object[]) null)) {
                    h14.d = null;
                }
                H h15 = this.f6871F.f6521a;
                if (h15.e) {
                    h15.e = false;
                }
                I2(h15.f6694j0);
            } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e2) {
                g2(e2, "cancel focus");
            }
        }
    }

    @Override // P5.AbstractC0984a
    public final void d0() {
        Surface surface;
        try {
            synchronized (this.f6884T) {
                try {
                    if (!m2(this.f6918w, this.f6905o0, "notifyVideoStreamEnd") || this.f6916v.b || this.f6868D.f6541t == null) {
                        Log.w("MiCamera2", "notifyVideoStreamEnd: isDeviceClosed = " + this.f6916v.b + ", nullSurface = " + (this.f6868D.f6541t == null), new Object[0]);
                        this.f6877M = true;
                        return;
                    }
                    this.f6918w.stopRepeating();
                    L3.l.g().q();
                    CaptureRequest.Builder builderA = this.f6916v.a(EnumC3628c.f30013c, this.f6871F.b);
                    C0996g c0996g = this.f6870E;
                    if (c0996g.f7321k3 == null) {
                        d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f21001Z1;
                        if (c0996g.B0(j10.b())) {
                            Integer num = (Integer) d6.K.g(c0996g.d, j10, 47806);
                            c0996g.f7321k3 = Integer.valueOf(num == null ? 0 : num.intValue());
                        } else {
                            c0996g.f7321k3 = 0;
                        }
                    }
                    if (1 == c0996g.f7321k3.intValue() && (surface = this.f6868D.f6535n) != null && surface.isValid()) {
                        builderA.addTarget(this.f6868D.f6535n);
                    } else {
                        builderA.addTarget(this.f6868D.f6541t);
                    }
                    J1(builderA);
                    MiCameraCompat.instance().applyVideoStreamState(builderA, false);
                    Log.v("MiCamera2", "notifyVideoStreamEnd: requestId=" + N1(builderA.build(), this.f6924z, this.f6910s, null));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e2) {
            g2(e2, "notify video stream end");
        }
    }

    @Override // P5.AbstractC0984a
    public final void d1(Surface surface, int i10, Surface surface2, int i11, boolean z4, AbstractC0984a.d dVar) {
        M2(surface, i10, 0, surface2, null, i11, z4, dVar, EnumC3628c.f30012a);
    }

    @JacocoIgnore(ignore = false, key = "isFakeSatV2Supported", type = 2)
    public final Size d2() {
        Size size;
        if (r2()) {
            int iG = G();
            Log.d("MiCamera2", C0644w3.i("getFakeSatOutputSize: satMasterCameraId = ", iG), new Object[0]);
            if (iG == 1) {
                size = this.f6871F.f6521a.f6557C;
            } else if (iG == 2) {
                size = this.f6871F.f6521a.f6567E;
            } else if (iG == 3) {
                size = this.f6871F.f6521a.f6577G;
            } else if (iG != 4) {
                Log.e("MiCamera2", C0644w3.i("getFakeSatOutputSize: invalid satMasterCameraId ", iG), new Object[0]);
                size = null;
            } else {
                size = this.f6871F.f6521a.f6585I;
            }
        } else {
            size = null;
        }
        if (size == null) {
            return null;
        }
        return size;
    }

    @Override // P5.AbstractC0984a
    public final void e() {
        Log.d("MiCamera2", "captureAbortBurst: shot queue size: " + this.f6886V.size(), new Object[0]);
        synchronized (this.f6884T) {
            CameraCaptureSession cameraCaptureSession = this.f6918w;
            if (cameraCaptureSession == null || this.f6916v.b) {
                Log.w("MiCamera2", "captureAbortBurst: session is null %s, cameraDevice is close %s", Boolean.valueOf(cameraCaptureSession == null), Boolean.valueOf(this.f6916v.b));
                return;
            }
            try {
                if (m2(cameraCaptureSession, this.f6905o0, "captureAbortBurst")) {
                    this.f6918w.stopRepeating();
                    L3.l.g().q();
                }
            } catch (CameraAccessException | IllegalStateException e2) {
                g2(e2, "abort burst");
            }
        }
    }

    @Override // P5.AbstractC0984a
    @JacocoForceIgnore
    public final void e0() {
        Log.d("MiCamera2", "E: onCameraError", new Object[0]);
        C3627b c3627b = this.f6916v;
        c3627b.f30011a.close();
        c3627b.b = true;
        synchronized (this.f6884T) {
            this.f6920x = true;
        }
        G2 g2 = this.b;
        if (g2 != null) {
            g2.a(this.f6950a, 2);
        }
        Log.d("MiCamera2", "X: onCameraError", new Object[0]);
    }

    @Override // P5.AbstractC0984a
    public final void e1() {
        if (P1("startRecordPreview")) {
            Log.d("MiCamera2", "startRecordPreview", new Object[0]);
            try {
                CaptureRequest.Builder builderA = this.f6916v.a(EnumC3628c.f30013c, this.f6871F.b);
                builderA.addTarget(this.f6868D.f6535n);
                M1(builderA, 0);
                this.f6900j0 = false;
                J1(builderA);
                this.f6862A = builderA;
                q0();
            } catch (CameraAccessException | IllegalStateException e2) {
                g2(e2, "start record preview");
            }
        }
    }

    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public final int e2(boolean z4) {
        C0996g c0996g = this.f6870E;
        boolean z7 = C0998h.B1(c0996g) && z4;
        int iM = (!z7 || C0998h.C(c0996g) == -1) ? (z7 || C0998h.E(c0996g) == -1) ? R() ? F3.f.T().m() : F3.f.T().x() : C0998h.E(c0996g) : C0998h.C(c0996g);
        Log.d("MiCamera2", "getPhysicalBokehMainId is " + iM + " bokeh1x is " + z4, new Object[0]);
        return iM;
    }

    @Override // P5.AbstractC0984a
    public final void f(int i10, @NonNull AbstractC0984a.i iVar, @NonNull l4.j jVar) {
        g(i10, false, iVar, jVar);
    }

    @Override // P5.AbstractC0984a
    public final void f0(C0996g c0996g) {
        k kVar = this.f6924z;
        if (kVar == null || c0996g == null) {
            return;
        }
        boolean zW0 = C0998h.w0(c0996g);
        kVar.f6943i = zW0;
        kVar.f6944j = !zW0 && C0998h.v0(c0996g) && C0998h.u0(c0996g);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0089 A[Catch: CameraAccessException | IllegalStateException -> 0x00dc, CameraAccessException | IllegalStateException -> 0x00dc, TryCatch #0 {CameraAccessException | IllegalStateException -> 0x00dc, blocks: (B:6:0x0036, B:7:0x005b, B:10:0x0079, B:10:0x0079, B:12:0x007d, B:12:0x007d, B:14:0x0081, B:14:0x0081, B:17:0x0092, B:17:0x0092, B:16:0x0089, B:16:0x0089, B:23:0x00e0, B:23:0x00e0), top: B:26:0x0036 }] */
    @Override // P5.AbstractC0984a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f1(@NonNull Surface surface, @NonNull Surface surface2, boolean z4, int i10, AbstractC0984a.d dVar) {
        if (P1("startRecordSession")) {
            LogK.i("MiCamera2", String.format(Locale.ENGLISH, "startRecordSession: operatingMode=0x%x previewSurface=%s recordSurface=%s enableVideoSnapshot=%s", Integer.valueOf(i10), surface, surface2, Boolean.valueOf(z4)));
            G0 g02 = this.f6868D;
            g02.f6535n = surface;
            g02.f6541t = surface2;
            int iC2 = c2();
            this.f6876K = iC2;
            this.f6878N = iC2;
            try {
                CaptureRequest.Builder builderA = this.f6916v.a(EnumC3628c.f30013c, this.f6871F.b);
                this.f6862A = builderA;
                builderA.addTarget(this.f6868D.f6535n);
                J1(this.f6862A);
                K.X(this.f6862A, this.f6871F.f6521a);
                synchronized (this.f6884T) {
                    Log.d("MiCamera2", "startRecordSession: reset session " + this.f6918w, new Object[0]);
                    this.f6918w = null;
                    this.f6920x = true;
                }
                i iVar = this.f6922y;
                if (iVar == null) {
                    this.f6922y = new i(this.f6876K, dVar);
                } else {
                    WeakReference<AbstractC0984a.d> weakReference = iVar.b;
                    if ((weakReference != null ? weakReference.get() : null) == null) {
                    }
                }
                L3.l.g().c("3:cameraOpened2createCaptureSession@".concat(this.f6916v.c()));
                L3.l.g().m("4:[HAL]createCaptureSession@".concat(this.f6916v.c()));
                C3627b c3627b = this.f6916v;
                ArrayList arrayListB2 = b2(surface, surface2, z4);
                CaptureRequest sessionParams = this.f6862A.build();
                i stateCallback = this.f6922y;
                Handler handler = this.f6910s;
                c3627b.getClass();
                kotlin.jvm.internal.l.f(sessionParams, "sessionParams");
                kotlin.jvm.internal.l.f(stateCallback, "stateCallback");
                kotlin.jvm.internal.l.f(handler, "handler");
                c3627b.b(i10, arrayListB2, sessionParams, stateCallback, handler, null);
            } catch (CameraAccessException | IllegalStateException e2) {
                g2(e2, "start recording session");
            }
        }
    }

    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public final int f2(boolean z4) {
        int iK;
        C0996g c0996g = this.f6870E;
        boolean z7 = C0998h.B1(c0996g) && z4;
        if (z7 && C0998h.G(c0996g) != -1) {
            iK = C0998h.G(c0996g);
        } else if (z7 || C0998h.I(c0996g) == -1) {
            boolean z10 = C3593b.f29847h;
            iK = C3593b.C0436b.f29857a.e.W2() ? k() : R() ? F3.f.T().f() : F3.f.T().j();
        } else {
            iK = C0998h.I(c0996g);
        }
        Log.d("MiCamera2", "getPhysicalBokehSubId is " + iK + " bokeh1x is " + z4, new Object[0]);
        return iK;
    }

    @Override // P5.AbstractC0984a
    public final void g(int i10, boolean z4, @NonNull AbstractC0984a.i iVar, @NonNull l4.j jVar) {
        boolean z7 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        boolean zY0 = c3593b.y0();
        ConcurrentLinkedDeque<AbstractC1001i0> concurrentLinkedDeque = this.f6886V;
        C0996g c0996g = this.f6870E;
        G0 g02 = this.f6868D;
        if (!zY0 && this.f6871F.f6521a.f6635V0 == 9) {
            if (q2() && !C3594c.f29863i) {
                Log.d("MiCamera2", "disableSat: E", new Object[0]);
                K.w0(c0996g, this.f6862A, false);
                q0();
                Log.d("MiCamera2", "disableSat: X", new Object[0]);
            }
            Surface surface = this.f6871F.f6521a.f6658b0 >= C0998h.S(c0996g) ? g02.f6539r : null;
            if (c3593b.F0()) {
                this.f6885U = new C1020s0(this, i10, surface);
            } else {
                this.f6885U = new C1028w0(this, surface);
            }
            AbstractC1001i0 abstractC1001i0 = this.f6885U;
            abstractC1001i0.f7444g = iVar;
            abstractC1001i0.f7445h = jVar;
            concurrentLinkedDeque.offerLast(abstractC1001i0);
            this.f6888X = System.currentTimeMillis();
            this.f6885U.n();
            return;
        }
        if (c3593b.y0()) {
            H h10 = this.f6871F.f6521a;
            if (h10.f6635V0 == 17) {
                C0993e0 c0993e0 = new C0993e0(this, z4, h10.f6658b0 >= C0998h.S(c0996g) ? g02.f6539r : null, this.f6903m0);
                this.f6885U = c0993e0;
                c0993e0.f7444g = iVar;
                c0993e0.f7445h = jVar;
                concurrentLinkedDeque.offerLast(c0993e0);
                this.f6888X = System.currentTimeMillis();
                this.f6885U.n();
                return;
            }
        }
        if (c3593b.e.J3()) {
            H h11 = this.f6871F.f6521a;
            if (h11.f6635V0 == 103) {
                O0 o02 = new O0(this, z4, h11.f6658b0 >= C0998h.S(c0996g) ? g02.f6539r : null);
                this.f6885U = o02;
                o02.f7444g = iVar;
                o02.f7445h = jVar;
                concurrentLinkedDeque.offerLast(o02);
                this.f6888X = System.currentTimeMillis();
                this.f6885U.n();
                return;
            }
        }
        C1005k0 c1005k0 = new C1005k0(this, i10, this.f6871F.f6521a.f6719o1);
        this.f6885U = c1005k0;
        c1005k0.f7444g = iVar;
        c1005k0.f7445h = jVar;
        concurrentLinkedDeque.offerLast(c1005k0);
        this.f6885U.n();
    }

    @Override // P5.AbstractC0984a
    public final void g0() {
        synchronized (this.f6892b0) {
            try {
                Log.d("MiCamera2", "onParallelImagePostProcStart: mMiCamera2ShotQueue.poll, size:" + this.f6886V.size(), new Object[0]);
                if (!s2()) {
                    this.f6886V.pollFirst();
                }
                x2(true);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // P5.AbstractC0984a
    public final void g1(boolean z4) {
        G0 g02 = this.f6868D;
        if (Q1("startRecording")) {
            try {
                Log.d("MiCamera2", "E: startRecording", new Object[0]);
                CaptureRequest.Builder builderA = this.f6916v.a(EnumC3628c.f30013c, this.f6871F.b);
                M1(builderA, 1);
                builderA.addTarget(g02.f6535n);
                builderA.addTarget(g02.f6541t);
                this.f6900j0 = true;
                J1(builderA);
                if (z4) {
                    z1(builderA);
                }
                this.f6862A = builderA;
                q0();
                Log.d("MiCamera2", "X: startRecording", new Object[0]);
            } catch (CameraAccessException | IllegalStateException e2) {
                g2(e2, "start recording");
            }
        }
    }

    @JacocoForceIgnore
    public final void g2(Exception exc, @NonNull String str) {
        boolean z4 = C3593b.f29847h;
        h2(exc, str, !C3593b.C0436b.f29857a.e.J3());
    }

    @Override // P5.AbstractC0984a
    public final void h(com.android.camera.module.video.q qVar) {
        E0 e02 = new E0(this);
        this.f6885U = e02;
        e02.f7444g = qVar;
        e02.n();
    }

    @Override // P5.AbstractC0984a
    public final void h0() {
        int i10;
        synchronized (this.f6892b0) {
            try {
                if (!s2()) {
                    for (AbstractC1001i0 abstractC1001i0 : this.f6886V) {
                        if (abstractC1001i0.f7443f && (i10 = abstractC1001i0.e) != 0 && i10 < 2) {
                            int i11 = i10 + 1;
                            abstractC1001i0.e = i11;
                            if (i11 == 2) {
                                abstractC1001i0.e = 2;
                                abstractC1001i0.i();
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // P5.AbstractC0984a
    @JacocoIgnore(ignore = false, key = "isSupportTrackFocus", type = 2)
    public final int h1(int i10, Rect rect) {
        int iN1;
        C0996g c0996g;
        CaptureRequest captureRequest;
        G0 g02 = this.f6868D;
        Log.d("MiCamera2", C0644w3.i("startTrackFocus: ", i10), new Object[0]);
        try {
            CaptureRequest.Builder builderK2 = k2(i10);
            builderK2.addTarget(g02.f6535n);
            Surface surface = g02.f6541t;
            if (surface != null && (captureRequest = this.f6864B) != null && captureRequest.containsTarget(surface)) {
                builderK2.addTarget(surface);
                Log.d("MiCamera2", "startTrackFocus addTarget recordSurface", new Object[0]);
            }
            I1(builderK2);
            L1(builderK2, i10);
            c0996g = this.f6870E;
            if (i10 == 180) {
                K.g0(1, c0996g, this.f6871F.f6521a, builderK2);
                K.S(1, c0996g, this.f6871F.f6521a, builderK2);
            }
            K.D0(builderK2, c0996g, rect);
            H h10 = this.f6871F.f6521a;
            if (Hg.g.z(h10.f6556B3, h10.f6551A3)) {
                K.g(builderK2, this.f6871F.f6521a.f6708m0, c0996g);
                K.H(builderK2, this.f6871F.f6521a.f6713n0, c0996g);
            }
            if (C0998h.l2(c0996g)) {
                K.c0(1, c0996g, this.f6871F.f6521a, builderK2);
            }
            iN1 = N1(builderK2.build(), this.f6924z, this.f6910s, null);
        } catch (CameraAccessException unused) {
            iN1 = 0;
        }
        try {
            K.D0(this.f6862A, c0996g, new Rect(0, 0, 0, 0));
            q0();
        } catch (CameraAccessException unused2) {
            Log.w("MiCamera2", "startTrackFocus error", new Object[0]);
        }
        Log.d("MiCamera2", "startTrackFocus end", new Object[0]);
        return iN1;
    }

    @JacocoForceIgnore
    public final void h2(Exception exc, @NonNull String str, boolean z4) {
        Log.e("MiCamera2", "[K_PROCESS]: failed to ".concat(str), exc);
        if (z4) {
            if (exc instanceof CameraAccessException) {
                c0(((CameraAccessException) exc).getReason());
            } else if (exc instanceof IllegalStateException) {
                c0(256);
            } else if (exc instanceof IllegalArgumentException) {
                c0(257);
            }
        }
    }

    @Override // P5.AbstractC0984a
    public final void i() {
        synchronized (this.f6892b0) {
            try {
                if (s2()) {
                    return;
                }
                Log.d("MiCamera2", "clearUndoneShots !!! onActionPause, size: " + this.f6886V.size(), new Object[0]);
                Iterator<AbstractC1001i0> it = this.f6886V.iterator();
                while (it.hasNext()) {
                    AbstractC1001i0 next = it.next();
                    boolean z4 = C3593b.f29847h;
                    if (C3593b.C0436b.f29857a.e.J3()) {
                        C3074b c3074bB = C2862b.b();
                        String str = next.f7449l;
                        c3074bB.getClass();
                        if (C3074b.G(str) == null) {
                            next.f7444g = null;
                            it.remove();
                        }
                    } else {
                        C3074b c3074bB2 = C2862b.b();
                        String str2 = next.f7449l;
                        int iB = r9.d.b();
                        c3074bB2.getClass();
                        C3074b.C(iB, str2, MIVICaptureManager.SMALL_REASON_INTERRUPT);
                        next.f7444g = null;
                        it.remove();
                    }
                }
                Log.d("MiCamera2", "clearUndoneShots: clear done, remain size: " + this.f6886V.size(), new Object[0]);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // P5.AbstractC0984a
    @JacocoForceIgnore
    public final void i0(int i10) {
        AbstractC1001i0 abstractC1001i0 = this.f6885U;
        if (abstractC1001i0 != null) {
            abstractC1001i0.f7446i = i10;
        }
    }

    @Override // P5.AbstractC0984a
    public final void i1(Surface surface, int i10, DualVideoModuleBase dualVideoModuleBase) {
        M2(surface, 0, 0, null, null, i10, false, dualVideoModuleBase, EnumC3628c.f30013c);
    }

    public final CaptureRequest.Builder i2(int i10) throws CameraAccessException {
        if (i10 == 160) {
            throw new IllegalArgumentException("Module index is error!");
        }
        if (i10 == 166) {
            Log.e("MiCamera2", C0644w3.i("initFocusRequestBuilder: error caller for ", i10), new Object[0]);
            return null;
        }
        CaptureRequest.Builder builderK2 = k2(i10);
        G0 g02 = this.f6868D;
        builderK2.addTarget(g02.f6535n);
        if (p2()) {
            builderK2.addTarget(g02.f6541t);
            d6.K.b(builderK2, CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, this.f6872G, false);
        } else if (g02.f6541t != null && this.f6862A.build().containsTarget(g02.f6541t)) {
            builderK2.addTarget(g02.f6541t);
        }
        return builderK2;
    }

    @Override // P5.AbstractC0984a
    public final void j() {
        this.f6871F.f6521a.f6684h0 = 0;
        C1(this.f6862A, 1);
        q0();
        this.f6924z.g(11);
    }

    @Override // P5.AbstractC0984a
    public final void j0() {
        if (Q1("pausePreview")) {
            Log.v("MiCamera2", "pausePreview: cameraId=" + this.f6950a);
            synchronized (this.f6884T) {
                CameraCaptureSession cameraCaptureSession = this.f6918w;
                if (cameraCaptureSession == null) {
                    Log.w("MiCamera2", "pausePreview: null session", new Object[0]);
                    return;
                }
                try {
                    if (m2(cameraCaptureSession, this.f6905o0, "pausePreview")) {
                        LogK.i("MiCamera2", "pausePreview: reason stopRepeating");
                        this.f6918w.stopRepeating();
                        L3.l.g().q();
                    }
                } catch (CameraAccessException | IllegalStateException e2) {
                    g2(e2, "pause preview");
                }
            }
        }
    }

    @Override // P5.AbstractC0984a
    public final void j1() {
        Surface surface;
        G0 g02 = this.f6868D;
        Log.i("MiCamera2", "stopLivephoto E", new Object[0]);
        try {
            CaptureRequest.Builder builder = this.f6862A;
            if (builder != null && (surface = g02.f6546y) != null) {
                builder.removeTarget(surface);
                g02.f6546y = null;
                Log.i("MiCamera2", "stopLivephoto removeTarget " + Xb.E.a(g02.f6546y), new Object[0]);
                q0();
            }
        } catch (Exception e2) {
            Log.w("MiCamera2", "stopLivephoto removeTarget Err", e2);
        }
        Log.i("MiCamera2", "stopLivephoto X", new Object[0]);
    }

    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public final C1032y0 j2() {
        C1032y0 c1032y0 = new C1032y0(this, this.f6924z.c(), this.f6871F.f6521a.f6622R2, E(), m());
        c1032y0.f7443f = this.f6871F.f6521a.g2;
        return c1032y0;
    }

    @Override // P5.AbstractC0984a
    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public final int k() {
        HashSet hashSet = new HashSet(this.f6870E.F());
        hashSet.remove(String.valueOf(F3.f.T().x()));
        hashSet.remove(String.valueOf(F3.f.T().m()));
        if (hashSet.isEmpty()) {
            return -1;
        }
        return Integer.parseInt(((String[]) hashSet.toArray(new String[0]))[0]);
    }

    @Override // P5.AbstractC0984a
    public final void k0() {
        Size size = this.f6871F.f6521a.f6755w;
        if (size != null) {
            G0 g02 = this.f6868D;
            if (g02.f6529h != null) {
                PostProcServiceClient.getInstance().configSurface(size, 35, g02.f6529h.getSurface());
                return;
            }
        }
        Log.e("MiCamera2", "reConfigLivephotoSurfaceIfNeed: get video size failed", new Object[0]);
    }

    @Override // P5.AbstractC0984a
    @JacocoIgnore(ignore = false, key = "isSupportPureSurfaceView", type = 0)
    public final void k1() {
        if (Q1("stopPreview")) {
            Log.v("MiCamera2", "stopPreview: cameraId=" + this.f6950a);
            synchronized (this.f6884T) {
                CameraCaptureSession cameraCaptureSession = this.f6918w;
                if (cameraCaptureSession == null) {
                    Log.w("MiCamera2", "stopPreview: null session", new Object[0]);
                    return;
                }
                try {
                    if (m2(cameraCaptureSession, this.f6905o0, "stopPreview")) {
                        L3.l.g().q();
                        this.f6918w.stopRepeating();
                        A1();
                    }
                } catch (CameraAccessException | IllegalStateException e2) {
                    g2(e2, "stop preview");
                }
            }
        }
    }

    public final CaptureRequest.Builder k2(int i10) throws CameraAccessException {
        C3627b c3627b = this.f6916v;
        return (i10 == 162 || i10 == 164 || i10 == 169 || i10 == 172 || i10 == 180 || i10 == 204 || i10 == 214 || i10 == 207 || i10 == 208) ? c3627b.a(EnumC3628c.f30013c, this.f6871F.b) : c3627b.a(EnumC3628c.f30012a, this.f6871F.b);
    }

    @Override // P5.AbstractC0984a
    public final CopyOnWriteArrayList l() {
        return AbstractC0984a.f6949q;
    }

    @Override // P5.AbstractC0984a
    public final void l0() {
        i iVar = this.f6922y;
        if (iVar != null) {
            iVar.b = new WeakReference<>(null);
        }
    }

    @Override // P5.AbstractC0984a
    public final void l1(boolean z4) {
        Log.v("MiCamera2", "stopPreviewCallback(): isRelease = " + z4);
        ImageReader imageReader = this.f6868D.f6527f;
        if (this.f6873H <= 0 || !this.f6875J || imageReader == null) {
            return;
        }
        this.f6875J = false;
        synchronized (this.d) {
            this.e = null;
        }
        synchronized (this.d) {
            this.f6952f = null;
        }
        Surface surface = imageReader.getSurface();
        this.f6862A.removeTarget(surface);
        surface.release();
        if (z4 || !Q1("stopPreviewCallback")) {
            return;
        }
        q0();
    }

    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public final boolean l2() {
        C1497p c1497p = this.f6871F.f6521a.f6579G1;
        if (c1497p != null) {
            return c1497p.e();
        }
        Log.d("MiCamera2", "Assume front beauty is off in case beautyValues is unavailable.", new Object[0]);
        return false;
    }

    @Override // P5.AbstractC0984a
    public final void m0() {
        G0 g02 = this.f6868D;
        if (g02.f6542u != null) {
            g02.f6542u = null;
        }
    }

    @Override // P5.AbstractC0984a
    public final void m1() {
        if (Q1("stopRecording")) {
            Log.d("MiCamera2", "stopRecording", new Object[0]);
            this.f6871F.f6521a.getClass();
            try {
                L2();
            } catch (CameraAccessException | IllegalStateException e2) {
                g2(e2, "stop recording");
            }
        }
    }

    @Override // P5.AbstractC0984a
    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public final AbstractC0984a.b n() {
        return this.f6961o;
    }

    @Override // P5.AbstractC0984a
    public final void n0(int i10) {
        C0594m2.k(i10, "E: releasePreview: reason = ", "MiCamera2");
        Y y10 = this.f6914u;
        if (y10 != null) {
            y10.removeCallbacksAndMessages(null);
        }
        synchronized (this.f6884T) {
            this.f6920x = true;
            if (i10 == 0) {
                CameraCaptureSession cameraCaptureSession = this.f6918w;
                if (cameraCaptureSession == null) {
                    Log.w("MiCamera2", "X: releasePreview: null session", new Object[0]);
                    return;
                }
                try {
                    try {
                        if (m2(cameraCaptureSession, this.f6905o0, "releasePreview")) {
                            L3.l.g().q();
                            this.f6918w.stopRepeating();
                            A1();
                            this.f6918w.close();
                        }
                    } catch (CameraAccessException | IllegalStateException e2) {
                        g2(e2, "release preview");
                    }
                    this.f6918w = null;
                } finally {
                    this.f6918w = null;
                }
            }
            Log.v("MiCamera2", "X: releasePreview");
        }
    }

    @Override // P5.AbstractC0984a
    @JacocoIgnore(ignore = false, key = "isSupportMIVI2InMTK", type = 0)
    public final Completable n1(boolean z4) {
        OfflineSessionManager.getInstance().setExitCamera(z4);
        boolean z7 = C3593b.f29847h;
        if (!C3593b.C0436b.f29857a.e.J3() || s2() || this.f6918w == null || this.f6905o0 != 0) {
            Log.d("MiCamera2", A.S.g(3, new StringBuilder("switchToOffline: no need, no in flight request, and caller=")), new Object[0]);
        } else {
            ArrayList arrayList = new ArrayList();
            Iterator it = this.f6906p0.iterator();
            while (it.hasNext()) {
                Surface surface = ((OutputConfiguration) it.next()).getSurface();
                if (surface != null) {
                    try {
                        CameraCaptureSession cameraCaptureSession = this.f6918w;
                        if (cameraCaptureSession != null && cameraCaptureSession.supportsOfflineProcessing(surface)) {
                            Log.d("MiCamera2", "offline surface: " + Xb.E.a(surface), new Object[0]);
                            arrayList.add(surface);
                        }
                    } catch (Exception e2) {
                        Log.w("MiCamera2", "getOfflineSurfaceList: failed!", e2);
                    }
                }
            }
            if (arrayList.size() > 0) {
                long jLongValue = ((Long) Optional.ofNullable(this.f6886V.peekLast()).map(new A3.C0(5)).orElse(-1L)).longValue();
                LogK.d("MiCamera2", "switchToOffline: last shotInstance startCaptureTime=" + jLongValue);
                this.f6905o0 = 1;
                OfflineSessionManager.getInstance().setSwitchToOffline(true);
                return Completable.create(new X(this, OfflineSessionManager.getInstance().switchToOffline(this.f6918w, arrayList, new Executor() { // from class: P5.W
                    @Override // java.util.concurrent.Executor
                    public final void execute(Runnable runnable) {
                        this.f6854a.f6910s.post(runnable);
                    }
                }, jLongValue)));
            }
            Log.d("MiCamera2", "switchToOffline: no need, offlineSurfaceList size <= 0", new Object[0]);
        }
        return Completable.complete();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x008c  */
    @JacocoIgnore(ignore = false, key = "isFakeSatV1Supported", type = 2)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean n2(CaptureResult captureResult) {
        boolean z4;
        Integer num;
        List<String> list = M.f6804a;
        boolean z7 = (captureResult == null || (num = (Integer) d6.K.j(captureResult, d6.I.f20706D0, 57005)) == null || num.intValue() != 1) ? false : true;
        Log.d("MiCamera2", A.O.b("FAKE_SAT_ENABLED: ", z7), new Object[0]);
        if (!z7) {
            return false;
        }
        boolean z10 = this.f6871F.f6521a.f6689i0;
        Log.d("MiCamera2", A.O.b("FAKE_SAT_FLASH_NEEDED: ", z10), new Object[0]);
        if (z10) {
            return false;
        }
        boolean zA = this.f6871F.f6521a.f6593K0.a();
        Log.d("MiCamera2", A.O.b("FAKE_SAT_HDR_NEEDED: ", zA), new Object[0]);
        if (zA) {
            return false;
        }
        boolean z11 = this.f6871F.f6521a.f6596L0;
        Log.d("MiCamera2", A.O.b("FAKE_SAT_LLS_NEEDED: ", z11), new Object[0]);
        if (z11) {
            return false;
        }
        if (q2() || U()) {
            if (this.f6868D.h(G(), true) != null) {
                z4 = d2() != null;
            }
        }
        Log.d("MiCamera2", A.O.b("FAKE_SAT_HAS_VALID_SURFACE: ", z4), new Object[0]);
        if (!z4) {
            return false;
        }
        if (C0998h.Q0(F())) {
            Log.d("MiCamera2", A.S.e(this.f6871F.f6521a.f6658b0, "FAKE_SAT_ZOOM_RATIO: "), new Object[0]);
        }
        return true;
    }

    @Override // P5.AbstractC0984a
    public final C3627b o() {
        return this.f6916v;
    }

    @Override // P5.AbstractC0984a
    @JacocoIgnore(ignore = false, key = "isSupportPureSurfaceView", type = 0)
    public final void o0(Surface surface) {
        Log.d("MiCamera2", "removePreviewSurface: surface=" + surface, new Object[0]);
        this.f6862A.removeTarget(surface);
        q0();
    }

    @Override // P5.AbstractC0984a
    public final void o1(@NonNull AbstractC0984a.i iVar, @NonNull l4.j jVar, C3497a c3497a) {
        AbstractC0984a.k kVar;
        C2259c c2259cB;
        int i10;
        int iQ;
        H h10;
        CaptureRequest.Builder builder;
        int i11;
        Log.v("MiCamera2", "takePicture " + iVar);
        synchronized (this.d) {
            this.f6951c = iVar;
        }
        synchronized (this.d) {
            this.f6956j = jVar;
        }
        x0(c3497a);
        this.f6889Y = 0L;
        boolean zW = W();
        Log.d("MiCamera2", A.O.b("isNeedFlashOn:", zW), new Object[0]);
        C0996g c0996g = this.f6870E;
        boolean z4 = (C0998h.j2(c0996g) || (i11 = this.f6871F.f6521a.U2) == 0 || i11 == 10) ? false : true;
        k kVar2 = this.f6924z;
        if (!zW || z4) {
            if (this.f6871F.f6521a.f6725p2) {
                u2(true);
                this.f6871F.i(true);
                if (Q1("lockExposure")) {
                    this.f6871F.d(true);
                    K.a(this.f6862A, true);
                    q0();
                }
                boolean z7 = C3593b.f29847h;
                if (C3593b.C0436b.f29857a.N1()) {
                    e0.q qVarF = Z.a.f();
                    if (qVarF.B(qVarF.f21573r) == 187) {
                        kVar2.g(12);
                        return;
                    }
                }
            }
            int i12 = this.f6871F.f6521a.f6684h0;
            if (i12 == 104 || i12 == 106) {
                synchronized (this.d) {
                    try {
                        WeakReference<AbstractC0984a.k> weakReference = this.f6955i;
                        kVar = weakReference != null ? weakReference.get() : null;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (kVar != null) {
                    boolean z10 = C3593b.f29847h;
                    if (C3593b.C0436b.f29857a.h() > 0) {
                        this.f6867C0 = System.currentTimeMillis();
                        kVar2.g(13);
                    }
                    d6.K.b(this.f6862A, CaptureRequest.CONTROL_AE_MODE, 1, false);
                    q0();
                    kVar.b();
                    return;
                }
            }
            H h11 = this.f6871F.f6521a;
            if (h11.f6689i0) {
                h11.f6689i0 = false;
            }
            O1();
            return;
        }
        Log.d("MiCamera2", "trigger capture need flash", new Object[0]);
        H h12 = this.f6871F.f6521a;
        if (!h12.f6689i0) {
            h12.f6689i0 = true;
        }
        if (!v2()) {
            if (!w2()) {
                O2();
                return;
            }
            AbstractC0984a.l lVarI = I();
            boolean z11 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.h() <= 0 || lVarI == null) {
                d6.K.b(this.f6862A, CaptureRequest.CONTROL_AE_MODE, 1, false);
                q0();
                O2();
                return;
            }
            CaptureResult captureResultC = kVar2.c();
            int iB = J3.d.b(Wb.f.e("camera_screen_light_wb", (captureResultC == null || (c2259cB = M.b(captureResultC)) == null) ? 0 : c2259cB.d));
            int iT = C0998h.T();
            this.f6867C0 = System.currentTimeMillis();
            kVar2.g(13);
            d6.K.b(this.f6862A, CaptureRequest.CONTROL_AE_MODE, 1, false);
            q0();
            I().a(iB, iT);
            return;
        }
        d6.K.b(this.f6862A, CaptureRequest.CONTROL_AE_MODE, 1, false);
        d6.K.b(this.f6862A, CaptureRequest.FLASH_MODE, 2, false);
        K.a(this.f6862A, false);
        if (c0996g != null && c0996g.B0(d6.s.f21202A0.b())) {
            MiCameraCompat.instance().applySnapshotTorch(this.f6862A, true);
        }
        if (C0998h.G1(c0996g) && ((i10 = this.f6871F.f6521a.f6684h0) == 3 || i10 == 106)) {
            int iP = 80;
            if (R()) {
                iQ = 80;
            } else {
                boolean z12 = C3593b.f29847h;
                iQ = C3593b.C0436b.f29857a.e.Q();
            }
            if (!R()) {
                boolean z13 = C3593b.f29847h;
                iP = C3593b.C0436b.f29857a.e.P();
            }
            if (this.f6871F.f6521a.f6744t2) {
                int iE = Wb.f.e("flash_auto_face", -1);
                if (iE > 0) {
                    iQ = iE;
                }
            } else {
                iQ = Wb.f.e("flash_auto_no_face", -1);
                if (iQ > 0) {
                }
                CaptureRequest.Builder builder2 = this.f6862A;
                C0996g c0996g2 = this.f6870E;
                K.s(c0996g2, builder2, true);
                Log.d("MiCamera2", "triggerCapture: softLight-flashCurrentValue: " + iP, new Object[0]);
                h10 = this.f6871F.f6521a;
                h10.f6720o2 = iP;
                builder = this.f6862A;
                if (builder != null && C0998h.G1(c0996g2)) {
                    MiCameraCompat.instance().applyFlashCurrent(builder, h10.f6720o2);
                }
            }
            iP = iQ;
            CaptureRequest.Builder builder22 = this.f6862A;
            C0996g c0996g22 = this.f6870E;
            K.s(c0996g22, builder22, true);
            Log.d("MiCamera2", "triggerCapture: softLight-flashCurrentValue: " + iP, new Object[0]);
            h10 = this.f6871F.f6521a;
            h10.f6720o2 = iP;
            builder = this.f6862A;
            if (builder != null) {
                MiCameraCompat.instance().applyFlashCurrent(builder, h10.f6720o2);
            }
        }
        int iQ0 = q0();
        this.f6889Y = System.currentTimeMillis();
        kVar2.f6945k = iQ0;
        kVar2.g(10);
    }

    public final boolean o2() {
        if (!this.f6871F.f6521a.f6593K0.a()) {
            return false;
        }
        e0.q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        C0996g c0996g = this.f6870E;
        return iB == 162 ? !C0998h.h3(c0996g) : !C0998h.Q1(c0996g);
    }

    @Override // P5.AbstractC0984a
    public final C0996g p() {
        return this.f6870E;
    }

    @Override // P5.AbstractC0984a
    @JacocoIgnore(ignore = false, key = "supportFlashTimeLock", type = 0)
    public final void p0() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
    }

    @Override // P5.AbstractC0984a
    public final void p1(@NonNull AbstractC0984a.i iVar) {
        Log.v("MiCamera2", "takeSimplePicture");
        synchronized (this.d) {
            this.f6951c = iVar;
        }
        O1();
        AbstractC1001i0 abstractC1001i0 = this.f6885U;
        if (abstractC1001i0 == null || !(abstractC1001i0 instanceof A0)) {
            return;
        }
        abstractC1001i0.f7444g = y();
        this.f6885U.n();
    }

    public final boolean p2() {
        Object obj;
        synchronized (this.f6884T) {
            try {
                if (this.f6918w instanceof CameraConstrainedHighSpeedCaptureSession) {
                    return true;
                }
                Z0 z02 = this.f6871F.b;
                if (z02 == null) {
                    return false;
                }
                d6.J<CaptureRequest.Key<int[]>> j10 = C2217j.f21178l;
                synchronized (z02) {
                    obj = z02.b.get(j10);
                }
                return ((int[]) obj) != null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // P5.AbstractC0984a
    @JacocoForceIgnore
    public final CameraCaptureSession q() {
        CameraCaptureSession cameraCaptureSession;
        synchronized (this.f6884T) {
            cameraCaptureSession = this.f6918w;
        }
        return cameraCaptureSession;
    }

    @Override // P5.AbstractC0984a
    public final int q0() {
        boolean z4;
        int i10 = 0;
        if (!P1("resumePreview") || !Q1("resumePreview")) {
            return 0;
        }
        if (this.f6918w == null) {
            Log.v("MiCamera2", "resumePreview: ignore for mCaptureSession is null");
            return 0;
        }
        synchronized (this.f6884T) {
            try {
                boolean z7 = this.f6918w instanceof CameraConstrainedHighSpeedCaptureSession;
                Log.v("MiCamera2", "resumePreview: cameraId=" + this.f6950a + " highSpeed=" + z7 + " | caller=" + DumpTrace.getCallers(4));
                if (this.f6918w != null) {
                    int repeatingBurst = 0;
                    int i11 = 0;
                    do {
                        z4 = true;
                        if (z7) {
                            try {
                                CaptureRequest captureRequestBuild = this.f6862A.build();
                                this.f6864B = captureRequestBuild;
                                List<CaptureRequest> listCreateHighSpeedRequestList = C3594c.f29864j ? ((CameraConstrainedHighSpeedCaptureSession) this.f6918w).createHighSpeedRequestList(captureRequestBuild) : T1(captureRequestBuild);
                                Iterator<CaptureRequest> it = listCreateHighSpeedRequestList.iterator();
                                while (it.hasNext()) {
                                    O0.a.a("high speed repeating for camera " + this.f6950a, it.next());
                                }
                                repeatingBurst = this.f6918w.setRepeatingBurst(listCreateHighSpeedRequestList, this.f6924z, this.f6910s);
                                L3.l.g().o(this.f6909r0);
                                Log.d("MiCamera2", "resumePreview: high speed repeating sequenceId: " + repeatingBurst, new Object[0]);
                            } catch (CameraAccessException | IllegalStateException e2) {
                                g2(e2, "resume preview");
                            } catch (IllegalArgumentException e4) {
                                String message = e4.getMessage();
                                if (message == null || (!(message.contains("Request settings are empty") || message.contains("Each request must have at least one Surface target")) || (i11 = i11 + 1) >= 5)) {
                                    g2(e4, "resume preview");
                                } else {
                                    Log.e("MiCamera2", "resumePreview: " + message + "! Rebuild and submit again! count = " + i11, new Object[0]);
                                }
                            }
                        } else {
                            if (this.f6868D.f6539r != null) {
                                float fS = C0998h.S(this.f6870E);
                                if (this.f6871F.f6521a.f6658b0 >= fS && this.f6866C.compareAndSet(false, true)) {
                                    Log.d("MiCamera2", "resumePreview: addTarget mZoomMapSurface at " + fS, new Object[0]);
                                    this.f6862A.addTarget(this.f6868D.f6539r);
                                } else if (this.f6871F.f6521a.f6658b0 < fS && this.f6866C.compareAndSet(true, false)) {
                                    Log.d("MiCamera2", "resumePreview: removeTarget mZoomMapSurface at " + fS, new Object[0]);
                                    this.f6862A.removeTarget(this.f6868D.f6539r);
                                }
                            }
                            this.f6864B = this.f6862A.build();
                            O0.a.a("preview for camera " + this.f6950a, this.f6864B);
                            if (m2(this.f6918w, this.f6905o0, "resumePreview")) {
                                repeatingBurst = this.f6918w.setRepeatingRequest(this.f6864B, this.f6924z, this.f6910s);
                                this.f6902l0.put(Integer.valueOf(repeatingBurst), Boolean.TRUE);
                                LogK.i("MiCamera2", "resumePreview: repeating sequenceId: " + repeatingBurst);
                                L3.l.g().o(this.f6909r0);
                            }
                        }
                        z4 = false;
                    } while (z4);
                    i10 = repeatingBurst;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return i10;
    }

    @Override // P5.AbstractC0984a
    @JacocoForceIgnore
    public final void q1(String str) {
        G0 g02 = this.f6868D;
        try {
            CaptureRequest.Builder builderA = this.f6916v.a(EnumC3628c.d, this.f6871F.b);
            Surface surface = g02.f6535n;
            if (surface != null) {
                builderA.addTarget(surface);
            }
            Surface surface2 = g02.f6541t;
            if (surface2 != null) {
                builderA.addTarget(surface2);
            }
            J1(builderA);
            Log.d("MiCamera2", "videoPreviewSnapShot: pictureName=" + str, new Object[0]);
            if (str != null) {
                K.m0(builderA, this.f6870E, str);
            }
            N1(builderA.build(), null, this.f6910s, null);
        } catch (CameraAccessException e2) {
            Log.w("MiCamera2", "takeVideoPreviewSnapShot Exception:" + e2.getMessage(), new Object[0]);
        }
    }

    public final boolean q2() {
        if (36866 == this.f6870E.C()) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3593b.u()) {
                return true;
            }
        }
        return false;
    }

    @Override // P5.AbstractC0984a
    public final G r() {
        return this.f6871F;
    }

    @Override // P5.AbstractC0984a
    public final void r0() {
        G0 g02 = this.f6868D;
        if (Q1("startRecording")) {
            try {
                Log.d("MiCamera2", "E: resumeRecording", new Object[0]);
                CaptureRequest.Builder builderA = this.f6916v.a(EnumC3628c.f30013c, this.f6871F.b);
                this.f6862A = builderA;
                M1(builderA, 1);
                this.f6862A.addTarget(g02.f6535n);
                this.f6862A.addTarget(g02.f6541t);
                this.f6900j0 = true;
                J1(this.f6862A);
                q0();
                Log.d("MiCamera2", "X: resumeRecording", new Object[0]);
            } catch (CameraAccessException | IllegalStateException e2) {
                g2(e2, "resumeRecording");
            }
        }
    }

    @Override // P5.AbstractC0984a
    public final void r1() {
        if (Q1("unlockExposure")) {
            this.f6924z.g(1);
            this.f6871F.d(false);
            K.a(this.f6862A, false);
            q0();
        }
    }

    public final boolean r2() {
        return q2() || U();
    }

    @Override // P5.AbstractC0984a
    public final H s() {
        return this.f6871F.f6521a;
    }

    @Override // P5.AbstractC0984a
    @JacocoIgnore(ignore = false, key = "supportNearRangeMode", type = 2)
    public final void s0(boolean z4) {
        Log.d("MiCamera2", "sendSatFallbackDisableRequest: E. disable = " + z4 + ", isRepeatingRequest = true", new Object[0]);
        this.f6871F.f6521a.f6565D2 = z4;
        K.q0(this.f6870E, this.f6862A, z4);
        Log.d("MiCamera2", "sendSatFallbackDisableRequest: X.", new Object[0]);
    }

    @Override // P5.AbstractC0984a
    public final boolean s1(Surface surface) {
        Log.d("MiCamera2", "E: updateDeferPreviewSession", new Object[0]);
        synchronized (this.f6884T) {
            try {
                G0 g02 = this.f6868D;
                if (g02.f6535n == null) {
                    g02.f6535n = surface;
                    g02.f6540s = surface;
                }
                if (this.f6882R.isEmpty()) {
                    Log.d("MiCamera2", "X: updateDeferPreviewSession: it is no need to update", new Object[0]);
                    return false;
                }
                if (this.f6918w == null) {
                    Log.w("MiCamera2", "X: updateDeferPreviewSession: capture session is not ready", new Object[0]);
                    return false;
                }
                if (this.f6868D.f6535n == null) {
                    Log.w("MiCamera2", "X: updateDeferPreviewSession: preview surface is not ready", new Object[0]);
                    return false;
                }
                boolean z4 = C3593b.f29847h;
                if (!((!C3593b.C0436b.f29857a.y0() && this.f6881Q && b.c.f12763a.a() == null) ? false : true)) {
                    Log.d("MiCamera2", "updateDeferPreviewSession: ParallelService is not ready", new Object[0]);
                    this.f6914u.removeMessages(2);
                    this.f6914u.sendEmptyMessageDelayed(2, 10L);
                    return false;
                }
                this.f6862A.addTarget(this.f6868D.f6535n);
                try {
                    ArrayList arrayList = new ArrayList();
                    if (this.f6868D.f6542u != null) {
                        OutputConfiguration outputConfiguration = ((Y5.h) this.f6882R.get(0)).b;
                        this.f6882R.remove(0);
                        outputConfiguration.addSurface(this.f6868D.f6535n);
                        arrayList.add(outputConfiguration);
                    }
                    if (this.f6881Q && this.f6883S.size() != 0) {
                        this.f6868D.f6543v = B2();
                        SparseArray<Y5.e> sparseArray = this.f6868D.f6543v;
                        if (sparseArray != null && sparseArray.size() > 0) {
                            for (int i10 = 0; i10 < this.f6882R.size(); i10++) {
                                int i11 = ((Y5.h) this.f6882R.get(i10)).f10255a;
                                OutputConfiguration outputConfiguration2 = ((Y5.h) this.f6882R.get(i10)).b;
                                Y5.e eVar = this.f6868D.f6543v.get(i11);
                                if (eVar != null) {
                                    outputConfiguration2.addSurface(eVar.e.getSurface());
                                    arrayList.add(outputConfiguration2);
                                }
                            }
                        }
                    }
                    this.f6918w.finalizeOutputConfigurations(arrayList);
                    Log.d("MiCamera2", "updateDeferPreviewSession: finalizeOutputConfigurations success", new Object[0]);
                } catch (Exception e2) {
                    Log.e("MiCamera2", "updateDeferPreviewSession: finalizeOutputConfigurations failed", e2);
                }
                Iterator it = Y5.d.d(this.f6883S).iterator();
                while (it.hasNext()) {
                    ((Y5.e) it.next()).e.close();
                }
                this.f6883S.clear();
                this.f6882R.clear();
                if (this.f6881Q) {
                    S1();
                }
                i iVar = this.f6922y;
                if (iVar != null) {
                    iVar.a();
                }
                Log.d("MiCamera2", "X: updateDeferPreviewSession", new Object[0]);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean s2() {
        boolean zIsEmpty;
        synchronized (this.f6892b0) {
            zIsEmpty = this.f6886V.isEmpty();
        }
        return zIsEmpty;
    }

    @Override // P5.AbstractC0984a
    public final Float t() {
        CaptureResult captureResultC = this.f6924z.c();
        if (captureResultC == null) {
            return null;
        }
        return (Float) captureResultC.get(CaptureResult.LENS_FOCUS_DISTANCE);
    }

    @Override // P5.AbstractC0984a
    @JacocoForceIgnore
    public final int t0(int i10) {
        int iN1 = -1;
        if (!s2()) {
            return -1;
        }
        Log.d("MiCamera2", "sendSatFallbackRequest: E", new Object[0]);
        try {
            CaptureRequest.Builder builderK2 = k2(i10);
            builderK2.addTarget(this.f6868D.f6535n);
            if (i10 == 162) {
                J1(builderK2);
            } else {
                I1(builderK2);
            }
            K.p0(this.f6870E, builderK2, true);
            iN1 = N1(builderK2.build(), this.f6924z, this.f6910s, null);
        } catch (CameraAccessException e2) {
            h2(e2, "send SAT fallback request", false);
        }
        Log.d("MiCamera2", C0644w3.i("sendSatFallbackRequest: X. requestId = ", iN1), new Object[0]);
        return iN1;
    }

    @Override // P5.AbstractC0984a
    @JacocoIgnore(ignore = false, key = "supportFlashTimeLock", type = 0)
    public final void t1() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
    }

    public final void t2() {
        if (Q1("lockFocus")) {
            if (this.f6924z.d != null) {
                boolean z4 = C3593b.f29847h;
                if (C3593b.C0436b.f29857a.e.h7()) {
                    this.f6896f0 = 0;
                    this.f6924z.g(3);
                    return;
                }
            }
            Log.v("MiCamera2", "lockFocus");
            try {
                CaptureRequest.Builder builderA = this.f6916v.a(EnumC3628c.f30012a, this.f6871F.b);
                builderA.addTarget(this.f6868D.f6535n);
                if (C0998h.z0(this.f6870E) && (this.f6873H & 16) != 0) {
                    builderA.addTarget(this.f6868D.f6527f.getSurface());
                }
                G1(builderA, false);
                CaptureRequest captureRequestBuild = builderA.build();
                this.f6896f0 = captureRequestBuild.hashCode();
                this.f6924z.g(3);
                this.f6924z.h();
                N1(captureRequestBuild, this.f6924z, this.f6910s, null);
                if (C3593b.C0436b.f29857a.e.h7() || C3594c.f29863i) {
                    return;
                }
                I2(1);
            } catch (CameraAccessException e2) {
                LogK.e("MiCamera2", e2.getMessage());
                c0(e2.getReason());
            } catch (IllegalStateException e4) {
                LogK.e("MiCamera2", e4.getMessage());
                c0(256);
            }
        }
    }

    @Override // P5.AbstractC0984a
    @JacocoForceIgnore
    public final void u0(int i10) {
        H h10 = this.f6871F.f6521a;
        int i11 = h10.f6631U;
        if (i10 != i11) {
            if (i11 != i10) {
                h10.f6631U = i10;
            }
            if (this.f6873H > 0) {
                this.f6868D.w(h10, this.f6919w0, this.f6912t);
            }
        }
    }

    @Override // P5.AbstractC0984a
    @JacocoForceIgnore
    public final boolean u1(C0996g c0996g) {
        int iC0 = C0998h.c0(c0996g);
        if (iC0 == 0) {
            return true;
        }
        if (iC0 != 1) {
            C0996g c0996g2 = this.f6870E;
            if (iC0 != 2 && iC0 != 3) {
                if (iC0 == 4) {
                    return false;
                }
                if (com.android.camera.data.data.o.N() && C3593b.C0436b.f29857a.e.w5() && c0996g2.w() == 1) {
                    H h10 = this.f6871F.f6521a;
                    if (!h10.f6656a2 && !h10.f6672e1) {
                        return true;
                    }
                }
                return false;
            }
            if (this.f6950a == F3.f.T().F()) {
                return C0998h.W1(c0996g2) && com.android.camera.data.data.o.N();
            }
        }
        return false;
    }

    public final void u2(boolean z4) {
        G0 g02 = this.f6868D;
        if (Q1("lockFocusInCAF")) {
            C3627b c3627b = this.f6916v;
            if (c3627b.b) {
                Log.w("MiCamera2", C0542c0.k(new StringBuilder("camera "), " is closed when lockFocusInCAF", this.f6950a), new Object[0]);
                return;
            }
            Integer num = (Integer) this.f6862A.get(CaptureRequest.CONTROL_MODE);
            Integer num2 = (Integer) this.f6862A.get(CaptureRequest.CONTROL_AF_MODE);
            if (num != null && num2 != null && num.intValue() == 1 && num2.intValue() == 4) {
                k kVar = this.f6924z;
                if (kVar.f6943i) {
                    try {
                        CaptureRequest.Builder builderA = c3627b.a(EnumC3628c.f30012a, this.f6871F.b);
                        builderA.addTarget(g02.f6535n);
                        if (C0998h.z0(this.f6870E) && (this.f6873H & 16) != 0) {
                            builderA.addTarget(g02.f6527f.getSurface());
                        }
                        G1(builderA, true);
                        if (z4) {
                            Log.d("MiCamera2", "lockFocusInCAF lock!", new Object[0]);
                        } else {
                            Log.d("MiCamera2", "lockFocusInCAF unlock!", new Object[0]);
                            d6.K.b(builderA, CaptureRequest.CONTROL_AF_TRIGGER, 2, false);
                        }
                        N1(builderA.build(), kVar, this.f6910s, null);
                        return;
                    } catch (CameraAccessException | IllegalStateException e2) {
                        h2(e2, "lock focus in CAF", false);
                        return;
                    }
                }
            }
            Log.w("MiCamera2", "should call this in CAF!", new Object[0]);
        }
    }

    @Override // P5.AbstractC0984a
    @JacocoForceIgnore
    public final int v() {
        return this.f6895e0;
    }

    @Override // P5.AbstractC0984a
    public final void v0(Size size) {
        boolean z4;
        Log.d("MiCamera2", C0644w3.j("setAlgorithmPreviewSize size = ", size), new Object[0]);
        if (Objects.equals(this.f6871F.f6521a.f6683h, size)) {
            return;
        }
        H h10 = this.f6871F.f6521a;
        if (Objects.equals(h10.f6683h, size)) {
            z4 = false;
        } else {
            h10.f6683h = size;
            z4 = true;
        }
        Log.d("MiCamera2", A.O.b("setAlgorithmPreviewSize = ", z4), new Object[0]);
        if (this.f6873H > 0) {
            this.f6868D.w(this.f6871F.f6521a, this.f6919w0, this.f6912t);
        }
    }

    public final boolean v2() {
        int i10;
        H h10 = this.f6871F.f6521a;
        if (h10.f6689i0 && ((i10 = h10.f6684h0) == 1 || i10 == 108 || ((!h10.f6593K0.a() && h10.f6684h0 == 106) || h10.f6684h0 == 3 || h10.f6738s0 > 0))) {
            if (!Z.a.f().I()) {
                return true;
            }
            boolean z4 = C3593b.f29847h;
            if (!C3593b.C0436b.f29857a.e.h7()) {
                return true;
            }
            e0.q qVarF = Z.a.f();
            if (qVarF.B(qVarF.f21573r) == 191) {
                return true;
            }
        }
        return false;
    }

    @Override // P5.AbstractC0984a
    public final int w() {
        return this.f6886V.size();
    }

    @Override // P5.AbstractC0984a
    public final void w0(boolean z4) {
        this.f6907q0 = z4;
    }

    @JacocoIgnore(ignore = false, key = "!isSupportFlashScreenHalo", type = 0)
    public final boolean w2() {
        H h10 = this.f6871F.f6521a;
        return h10.f6689i0 && h10.f6684h0 == 101;
    }

    @Override // P5.AbstractC0984a
    public final int x() {
        Iterator<AbstractC1001i0> it = this.f6886V.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            if (it.next().f7447j) {
                i10++;
            }
        }
        return i10;
    }

    public final void x2(boolean z4) {
        boolean zS2;
        synchronized (this.f6892b0) {
            try {
                zS2 = s2();
                if (zS2 && q2() && !C3594c.f29863i) {
                    Bg.l.u(CameraSchedulers.sCameraSetupScheduler, new RunnableC0621s0(this, 9));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (this.f6869D0 == null || !zS2) {
            return;
        }
        Log.d("MiCamera2", A.O.b("notifyCaptureBusyCallback, onCaptureCompleted: ", z4), new Object[0]);
        this.f6869D0.e(this, z4);
        this.f6869D0 = null;
    }

    @Override // P5.AbstractC0984a
    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public final void y0(C1556t c1556t) {
        this.f6961o = c1556t;
    }

    public final void y2(C3497a c3497a) {
        AbstractC0984a.i iVarY;
        C3497a c3497aM = m();
        if (c3497aM == null || c3497aM != c3497a || (iVarY = y()) == null) {
            return;
        }
        iVarY.onButtonStatusFocused(c3497a);
    }

    @Override // P5.AbstractC0984a
    public final int z() {
        return this.f6873H;
    }

    @Override // P5.AbstractC0984a
    public final void z0(G g2) {
        this.f6871F = g2;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003c  */
    @JacocoIgnore(ignore = false, key = "isSupportFastmotionMoreET", type = 0)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z1(CaptureRequest.Builder builder) {
        CaptureResult captureResultC;
        C0996g c0996g = this.f6870E;
        if (c0996g == null) {
            A1();
        } else {
            if (c0996g.f7118H6 == null) {
                d6.J<CameraCharacteristics.Key<Boolean>> j10 = C2215h.f21056j4;
                Boolean bool = c0996g.B0(j10.b()) ? (Boolean) d6.K.g(c0996g.d, j10, 47806) : null;
                c0996g.f7118H6 = Boolean.valueOf(bool != null && bool.booleanValue());
            }
            if (!c0996g.f7118H6.booleanValue()) {
            }
        }
        if (this.f6871F.f6521a.f6723p0 != 0 || (captureResultC = this.f6924z.c()) == null) {
            return;
        }
        Integer num = (Integer) captureResultC.get(CaptureResult.SENSOR_SENSITIVITY);
        Integer num2 = (Integer) captureResultC.get(CaptureResult.CONTROL_POST_RAW_SENSITIVITY_BOOST);
        int iIntValue = num != null ? num.intValue() : 0;
        int iIntValue2 = num2 != null ? num2.intValue() : 0;
        int iClamp = MathUtils.clamp((int) (((long) ((iIntValue * iIntValue2) / 100)) / (this.f6871F.f6521a.f6738s0 / 125000000)), C0998h.z(c0996g), C0998h.w(c0996g));
        if (iClamp > 0) {
            MiCameraCompat.instance().applyISO(builder, iClamp);
        }
        StringBuilder sbB = C0589l2.b(iIntValue, iIntValue2, "previewIso=", ", postRawSensitivityBoost=", ", recordIso=");
        sbB.append(iClamp);
        Log.d("MiCamera2", sbB.toString(), new Object[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x012e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z2(AbstractC1001i0 abstractC1001i0, boolean z4) {
        H h10;
        int i10;
        Log.d("MiCamera2", "onCapturePictureFinished: ", new Object[0]);
        if (!Z()) {
            Log.e("MiCamera2", "onCapturePictureFinished: It's worth noting that session has been closed!", new Object[0]);
        }
        H h11 = this.f6871F.f6521a;
        boolean z7 = h11.f6689i0;
        this.f6904n0 = z7 || h11.f6734r1;
        if (z7) {
            h11.f6689i0 = false;
        }
        boolean z10 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.h7() && 2 != (i10 = this.f6871F.f6521a.f6684h0) && i10 != 0 && 200 != i10 && 104 != i10 && 106 != i10 && 107 != i10 && 108 != i10) {
            k kVar = this.f6924z;
            C0996g c0996g = this.f6870E;
            if (Q1("unlockFocusForCapture")) {
                Log.d("MiCamera2", "unlockFocusForCapture", new Object[0]);
                try {
                    CaptureRequest.Builder builderA = this.f6916v.a(EnumC3628c.f30012a, this.f6871F.b);
                    builderA.addTarget(this.f6868D.f6535n);
                    CaptureRequest.Key key = CaptureRequest.CONTROL_AF_TRIGGER;
                    d6.K.b(builderA, key, 2, false);
                    B1(builderA, 1);
                    C1(builderA, 1);
                    if (C0998h.l2(c0996g)) {
                        K.c0(1, c0996g, this.f6871F.f6521a, builderA);
                    }
                    N1(builderA.build(), kVar, this.f6910s, null);
                    K.h(this.f6862A, this.f6871F.f6521a.f6694j0);
                    K.c(this.f6862A, this.f6871F.f6521a);
                    K.b(this.f6862A, this.f6871F.f6521a);
                    C1(this.f6862A, 1);
                    K.a(this.f6862A, this.f6871F.f6521a.f6578G0);
                    d6.K.b(this.f6862A, key, 0, false);
                    d6.K.b(this.f6862A, CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 0, false);
                    kVar.g(1);
                    I2(this.f6871F.f6521a.f6694j0);
                } catch (CameraAccessException | IllegalStateException e2) {
                    g2(e2, "unlock focus for capture");
                }
            }
        }
        if (!abstractC1001i0.f7447j || s2()) {
            G g2 = this.f6871F;
            h10 = g2.f6521a;
            if (h10.f6725p2) {
                h10.f6725p2 = false;
                g2.i(false);
                r1();
                u2(false);
            }
        } else {
            Iterator<AbstractC1001i0> it = this.f6886V.iterator();
            while (it.hasNext()) {
                if (!it.next().h()) {
                    Log.d("MiCamera2", "shot shutter is not return", new Object[0]);
                    break;
                }
            }
            G g22 = this.f6871F;
            h10 = g22.f6521a;
            if (h10.f6725p2) {
            }
        }
        this.f6924z.g(1);
        C1(this.f6862A, 7);
        I1(this.f6862A);
        if (this.f6904n0 && this.f6907q0) {
            q0();
        }
        AbstractC0984a.i iVar = abstractC1001i0.f7444g;
        if (iVar != null) {
            iVar.onCaptureCompleted(z4);
            if (!z4) {
                iVar.onPictureTakenFinished(false, 0L, 0);
            }
        }
        if (z4 || C3593b.C0436b.f29857a.e.J3()) {
            return;
        }
        synchronized (this.f6892b0) {
            try {
                if (!s2()) {
                    Log.d("MiCamera2", "onCapturePictureFinished failure: mMiCamera2ShotQueue.poll, size: " + this.f6886V.size() + " removeResult: " + this.f6886V.remove(abstractC1001i0), new Object[0]);
                }
                x2(false);
            } finally {
            }
        }
    }

    public Z(int i10, CameraDevice cameraDevice, C0996g c0996g, @NonNull Handler handler, @NonNull Handler handler2) {
        super(i10);
        this.f6908r = 10;
        this.f6866C = new AtomicBoolean(false);
        this.f6868D = new G0();
        this.f6879O = -1;
        this.f6880P = new CountDownLatch(1);
        this.f6882R = new ArrayList();
        this.f6883S = new SparseArray<>(8);
        this.f6884T = new Object();
        this.f6886V = new ConcurrentLinkedDeque<>();
        this.f6887W = new ConcurrentLinkedDeque<>();
        this.f6888X = 0L;
        this.f6889Y = 0L;
        this.f6892b0 = new Object();
        this.f6893c0 = new Object();
        this.f6898h0 = 0L;
        this.f6899i0 = 0L;
        this.f6900j0 = false;
        this.f6901k0 = 0L;
        this.f6902l0 = new HashMap<>();
        this.f6904n0 = false;
        int iT0 = 2;
        this.f6905o0 = 2;
        this.f6906p0 = new ArrayList();
        this.f6907q0 = true;
        this.f6909r0 = new L3.o();
        this.f6911s0 = new a();
        this.f6913t0 = new b();
        this.f6915u0 = new c();
        this.f6917v0 = new d();
        this.f6919w0 = new ImageReader.OnImageAvailableListener() { // from class: P5.U
            @Override // android.media.ImageReader.OnImageAvailableListener
            public final void onImageAvailable(ImageReader imageReader) {
                Z.v1(this.f6842a, imageReader);
            }
        };
        this.f6921x0 = new e();
        this.f6923y0 = new f();
        this.f6925z0 = new ImageReader.OnImageAvailableListener() { // from class: P5.V
            @Override // android.media.ImageReader.OnImageAvailableListener
            public final void onImageAvailable(ImageReader imageReader) {
                Z z4 = this.f6844a;
                z4.getClass();
                Z.U1(z4.f6885U, "video", imageReader.acquireNextImage(), 0);
            }
        };
        this.f6863A0 = new g();
        this.f6865B0 = new h();
        this.f6867C0 = 0L;
        this.f6869D0 = null;
        this.f6916v = new C3627b(cameraDevice);
        this.f6870E = c0996g;
        this.f6910s = handler;
        this.f6912t = handler2;
        this.f6914u = new Y(this, handler.getLooper(), 0);
        this.f6924z = new k();
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        boolean zJ = androidx.concurrent.futures.a.j(c3593b.s1(), Locale.ENGLISH, ":", "WIDE");
        C0491 c0491 = c3593b.e;
        if (zJ) {
            if (C2801f.f23015c >= 6) {
                iT0 = c0491.X();
            }
        } else if (C2801f.f23015c < 6) {
            iT0 = c0491.t0();
        } else {
            c0491.getClass();
            iT0 = 11;
        }
        this.f6894d0 = iT0;
        if (c0996g != null && c0996g.U() != 0) {
            this.f6895e0 = (c0996g.U() & 983040) >> 16;
        } else {
            this.f6895e0 = iT0;
        }
    }
}
