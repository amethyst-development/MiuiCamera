package sa;

import A.N;
import A.N2;
import F3.h;
import Ge.i;
import O1.u;
import We.n;
import Xb.A;
import android.app.Application;
import android.graphics.Rect;
import android.media.Image;
import android.os.SystemClock;
import android.os.Trace;
import ba.AbstractC1364a;
import ba.f;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.android.camera2.compat.theme.custom.mm.top.X0;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.ocr.sdk_ocr.OCRData;
import com.xiaomi.ocr.sdk_ocr.OCREngine;
import gb.C2641a;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Flowable;
import io.reactivex.FlowableEmitter;
import io.reactivex.Scheduler;
import io.reactivex.functions.Action;
import io.reactivex.functions.Function;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.l;
import qa.C3189a;

/* JADX INFO: renamed from: sa.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3323c extends AbstractC1364a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final A f28300i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final n f28301j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public volatile FlowableEmitter<OCRData.FocusPoint> f28302k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile boolean f28303l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile boolean f28304m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public volatile boolean f28305n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public volatile boolean f28306o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final String f28307p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f28308q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3323c(f decoderParams) {
        super(decoderParams);
        l.f(decoderParams, "decoderParams");
        this.f28300i = new A();
        this.f28301j = Ag.a.w(new nd.d(decoderParams, 1));
        this.f28303l = true;
        this.f28307p = "OCRDecoder";
        this.f28308q = true;
    }

    @Override // ba.AbstractC1364a
    public final String e() {
        return this.f28307p;
    }

    @Override // ba.AbstractC1364a
    public final boolean f() {
        return this.f28308q;
    }

    @Override // ba.AbstractC1364a
    public final boolean h() {
        if (this.f28303l) {
            this.f28303l = false;
            A a10 = this.f28300i;
            a10.b();
            Log.d(this.f28307p, "onDecodeFirstFrameReceived: delay startRealDecode", new Object[0]);
            Action action = new Action() { // from class: sa.a
                @Override // io.reactivex.functions.Action
                public final void run() {
                    boolean zInit;
                    C3323c c3323c = this.f28298a;
                    c3323c.f28304m = true;
                    Log.d(c3323c.f28307p, "startDecode: init OCR engine", new Object[0]);
                    C3189a c3189a = C3189a.f27673g;
                    Application application = Global.getApplication();
                    C2641a c2641a = c3189a.f27674a;
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    try {
                        try {
                            Trace.beginSection("OCR_INIT");
                            String absolutePath = application.getCacheDir().getAbsolutePath();
                            AtomicReference<OCREngine> atomicReference = c2641a.f22232a;
                            if (atomicReference.get() != null) {
                                zInit = true;
                            } else {
                                OCREngine oCREngine = OCREngine.getInstance();
                                zInit = oCREngine.init(absolutePath, "odm/etc/camera/ocr_aio");
                                if (zInit) {
                                    atomicReference.set(oCREngine);
                                }
                            }
                            if (zInit) {
                                StringBuilder sbJ = N.j("OCRManager", "initEngine: cost time " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + "ms", new Object[0], "initEngine: version ");
                                OCREngine oCREngine2 = c2641a.f22232a.get();
                                sbJ.append(oCREngine2 == null ? null : oCREngine2.version());
                                Log.i("OCRManager", sbJ.toString(), new Object[0]);
                                G3.a aVar = new G3.a(c3189a, 8);
                                c3189a.b.getClass();
                                V9.a.d = aVar;
                                if (!V9.a.a()) {
                                    c3189a.f(true);
                                }
                            }
                            Log.d("OCRManager", "initEngine: done", new Object[0]);
                        } catch (IllegalStateException e) {
                            Log.e("OCRManager", "initEngine: " + e.getMessage(), new Object[0]);
                            Trace.endSection();
                            zInit = false;
                        }
                        if (!zInit) {
                            Log.e(c3323c.f28307p, "startDecode: init OCR engine failed!", new Object[0]);
                        } else {
                            if (c3323c.e) {
                                return;
                            }
                            Flowable flowableObserveOn = Flowable.create(new Fc.b(c3323c, 10), BackpressureStrategy.LATEST).observeOn(CameraSchedulers.sCameraWorkScheduler, false, 1);
                            final u uVar = new u(2);
                            flowableObserveOn.map(new Function() { // from class: sa.b
                                @Override // io.reactivex.functions.Function
                                public final Object apply(Object p02) {
                                    l.f(p02, "p0");
                                    return (Optional) uVar.invoke(p02);
                                }
                            }).observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(new h(new X0(c3323c, 1), 7));
                            Log.d(c3323c.f28307p, "startDecode: done", new Object[0]);
                        }
                    } finally {
                        Trace.endSection();
                    }
                }
            };
            Scheduler sSDKScheduler = CameraSchedulers.sSDKScheduler;
            l.e(sSDKScheduler, "sSDKScheduler");
            a10.c(action, sSDKScheduler, 1000L);
        }
        return super.h() && C3189a.f27673g.f27674a.a() && this.f28302k != null && !this.f28305n;
    }

    @Override // ba.AbstractC1364a
    public final void i(Image image) {
        Rect rect;
        l.f(image, "image");
        n();
        FlowableEmitter<OCRData.FocusPoint> flowableEmitter = this.f28302k;
        if (flowableEmitter == null || flowableEmitter.isCancelled()) {
            Log.w(this.f28307p, "onPreviewImageReceived: region detection task finished", new Object[0]);
            return;
        }
        try {
            int width = image.getWidth();
            int height = image.getHeight();
            C3189a c3189a = C3189a.f27673g;
            long timestamp = image.getTimestamp() / ((long) 1000000);
            OCREngine oCREngine = c3189a.f27674a.f22232a.get();
            if (oCREngine == null ? false : oCREngine.isOCRRegionDetectNeedFrame(timestamp)) {
                Rect cropRect = image.getCropRect();
                if (this.f11463a.f11474c) {
                    int i10 = i.f3142a;
                    if (width > height) {
                        int i11 = (int) ((((double) height) - (((double) width) / 2.39d)) / 2.0d);
                        rect = new Rect(0, i11, width, height - i11);
                    } else {
                        int i12 = (int) ((((double) width) - (((double) height) / 2.39d)) / 2.0d);
                        rect = new Rect(i12, 0, width - i12, height);
                    }
                    image.setCropRect(rect);
                }
                c3189a.e(image, (OCRData.RotateFlags) this.f28301j.getValue());
                image.setCropRect(cropRect);
            } else if (!this.f28306o) {
                LogC.v(this.f28307p, "onPreviewImageReceived: need no frame", new Object[0]);
                return;
            }
            this.f28305n = true;
            c3189a.d(width, height);
            OCRData.FocusPoint focusPointA = c3189a.a(this.f11463a.d);
            LogC.v(this.f28307p, "onPreviewImageReceived: FocusPoint norm_x=" + focusPointA.norm_x + ", norm_y=" + focusPointA.norm_y, new Object[0]);
            FlowableEmitter<OCRData.FocusPoint> flowableEmitter2 = this.f28302k;
            if (flowableEmitter2 != null) {
                flowableEmitter2.onNext(focusPointA);
            }
        } catch (IllegalStateException e) {
            Log.w(this.f28307p, N2.g("onPreviewImageReceived: ", e.getMessage()), new Object[0]);
        }
    }

    @Override // ba.AbstractC1364a
    public final void k() {
        C3189a.f27673g.c(null);
    }

    @Override // ba.AbstractC1364a
    public final void l() {
        super.l();
        if (this.f28304m) {
            Scheduler sSDKScheduler = CameraSchedulers.sSDKScheduler;
            l.e(sSDKScheduler, "sSDKScheduler");
            Bg.l.u(sSDKScheduler, new gd.h(this, 5));
            this.f28304m = false;
            FlowableEmitter<OCRData.FocusPoint> flowableEmitter = this.f28302k;
            if (flowableEmitter != null) {
                flowableEmitter.onComplete();
            }
            this.f28302k = null;
        } else {
            this.f28300i.b();
        }
        Log.d(this.f28307p, "quit: done", new Object[0]);
    }
}
