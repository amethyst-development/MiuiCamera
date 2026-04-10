package ya;

import A.A2;
import A.C0583k1;
import A.C0591m;
import A.P1;
import A3.C2;
import F1.C0862a;
import V3.InterfaceC1086o;
import V3.c1;
import Xb.A;
import Xb.C1114d;
import android.media.Image;
import ba.AbstractC1364a;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.Camera2Module;
import com.android.camera2.compat.theme.custom.mm.top.U0;
import com.google.android.exoplayer2.C;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.libyuv.YuvUtils;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.FlowableEmitter;
import io.reactivex.Maybe;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import java.nio.ByteBuffer;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.l;
import w7.C3593b;
import xa.C3629a;

/* JADX INFO: loaded from: classes5.dex */
public class f extends AbstractC1364a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C1114d f30341i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final A f30342j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C3710c f30343k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile C3629a.C0446a f30344l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile ByteBuffer f30345m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public volatile FlowableEmitter<Integer> f30346n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public volatile Disposable f30347o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public volatile Disposable f30348p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile boolean f30349q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f30350r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final String f30351s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f30352t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final long f30353u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f30354v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f30355w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f30356x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(ba.f decoderParams) {
        super(decoderParams);
        l.f(decoderParams, "decoderParams");
        this.f30341i = new C1114d(0);
        this.f30342j = new A();
        this.f30343k = new C3710c(this);
        this.f30350r = "";
        this.f30351s = "QRCodeDecoder";
        this.f30352t = 15;
        this.f30353u = 1000L;
        this.f30354v = true;
        this.f30355w = 1;
        this.f30356x = true;
    }

    @Override // ba.AbstractC1364a
    public final long a() {
        return this.f30353u;
    }

    @Override // ba.AbstractC1364a
    public int b() {
        return this.f30352t;
    }

    @Override // ba.AbstractC1364a
    public final boolean c() {
        return this.f30356x;
    }

    @Override // ba.AbstractC1364a
    public final int d() {
        return this.f30355w;
    }

    @Override // ba.AbstractC1364a
    public String e() {
        return this.f30351s;
    }

    @Override // ba.AbstractC1364a
    public final boolean f() {
        return this.f30354v;
    }

    @Override // ba.AbstractC1364a
    public final void g() {
        FlowableEmitter<Integer> flowableEmitter = this.f30346n;
        if (flowableEmitter != null) {
            flowableEmitter.onNext(4);
        }
    }

    @Override // ba.AbstractC1364a
    public final boolean h() {
        FlowableEmitter<Integer> flowableEmitter = this.f30346n;
        if (flowableEmitter != null) {
            flowableEmitter.onNext(2);
        }
        return (!super.h() || this.f30344l == null || this.f30349q) ? false : true;
    }

    @Override // ba.AbstractC1364a
    public final void i(Image image) {
        C3629a.C0446a c0446a;
        l.f(image, "image");
        n();
        try {
            int width = image.getWidth();
            int height = image.getHeight();
            if (width == 0 || height == 0 || (c0446a = this.f30344l) == null) {
                return;
            }
            this.f30349q = true;
            Maybe maybeObserveOn = Maybe.create(new X0.d(6, c0446a, o(image))).observeOn(CameraSchedulers.sMainThreadScheduler);
            l.e(maybeObserveOn, "observeOn(...)");
            maybeObserveOn.subscribe(new Fc.g(new com.android.camera2.compat.theme.custom.mm.top.editor.b(this, 2), 7), new K2.h(new U0(this, 2), 4), new C0583k1(this, 1));
        } catch (Exception unused) {
            this.f30349q = false;
        }
    }

    @Override // ba.AbstractC1364a
    public final void k() {
        C1114d c1114d = this.f30341i;
        synchronized (c1114d) {
            c1114d.f10116a = 0;
        }
        c1114d.a(1);
        c1114d.a(2);
        c1114d.a(4);
        this.f30347o = Flowable.create(new W1.f(this), BackpressureStrategy.BUFFER).observeOn(CameraSchedulers.sSDKScheduler).subscribe(new A2(new X0.c(this, 2), 9));
        Scheduler sMainThreadScheduler = CameraSchedulers.sMainThreadScheduler;
        l.e(sMainThreadScheduler, "sMainThreadScheduler");
        Bg.l.u(sMainThreadScheduler, new z2.e(this, 1));
        this.f30342j.c(this.f30343k, sMainThreadScheduler, 0L);
        if (b() != -1) {
            this.f30348p = Completable.timer((((long) b()) + 1) * this.f30353u, TimeUnit.MILLISECONDS, sMainThreadScheduler).subscribe(new Action() { // from class: ya.d
                @Override // io.reactivex.functions.Action
                public final void run() {
                    boolean z4 = C3593b.f29847h;
                    boolean zG0 = C3593b.C0436b.f29857a.G0();
                    f fVar = this.f30339a;
                    if (!zG0) {
                        Log.d(fVar.e(), "initCountDownTimer: excess 15s, hide qr code tip", new Object[0]);
                        fVar.f30343k.run();
                    }
                    Scheduler sSDKScheduler = CameraSchedulers.sSDKScheduler;
                    l.e(sSDKScheduler, "sSDKScheduler");
                    Bg.l.u(sSDKScheduler, new C2(fVar, 23));
                }
            });
        }
    }

    @Override // ba.AbstractC1364a
    public final void l() {
        super.l();
        Disposable disposable = this.f30347o;
        if (disposable != null) {
            if (disposable.isDisposed()) {
                disposable = null;
            }
            if (disposable != null) {
                disposable.dispose();
                this.f30347o = null;
            }
        }
        Disposable disposable2 = this.f30348p;
        if (disposable2 != null) {
            if (disposable2.isDisposed()) {
                disposable2 = null;
            }
            if (disposable2 != null) {
                disposable2.dispose();
                this.f30348p = null;
            }
        }
        this.f30342j.b();
        Scheduler sSDKScheduler = CameraSchedulers.sSDKScheduler;
        l.e(sSDKScheduler, "sSDKScheduler");
        Bg.l.u(sSDKScheduler, new C2(this, 23));
        A a10 = this.f30342j;
        C3710c c3710c = this.f30343k;
        Scheduler sMainThreadScheduler = CameraSchedulers.sMainThreadScheduler;
        l.e(sMainThreadScheduler, "sMainThreadScheduler");
        a10.c(c3710c, sMainThreadScheduler, 0L);
    }

    @Override // ba.AbstractC1364a
    public final void m() {
        super.m();
        this.f11465f = true;
        this.f30350r = "";
        this.f30349q = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C3629a.b o(Image image) {
        ba.h hVar = new ba.h(image, true);
        byte[] bArr = hVar.f11475a;
        int i10 = hVar.b;
        int i11 = hVar.f11476c;
        int iIntValue = ((Camera2Module) this.f11463a.f11473a.b).lambda$generateDecoderParams$19().intValue();
        if (i10 <= 720 || i11 <= 720) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            l.e(byteBufferWrap, "wrap(...)");
            return new C3629a.b(byteBufferWrap, i10, i11, iIntValue);
        }
        int i12 = i10 / 2;
        int i13 = i11 / 2;
        int i14 = (int) (((double) (i12 * i13)) * 1.5d);
        ByteBuffer byteBufferAllocate = this.f30345m;
        if (byteBufferAllocate == null) {
            byteBufferAllocate = ByteBuffer.allocate(i14);
            this.f30345m = byteBufferAllocate;
        } else {
            if (byteBufferAllocate.capacity() != i14) {
                byteBufferAllocate = null;
            }
            if (byteBufferAllocate == null) {
            }
        }
        ByteBuffer byteBuffer = byteBufferAllocate;
        byteBuffer.clear();
        YuvUtils.NV21YScale(bArr, i10, i11, byteBuffer.array(), i12, i13, 0);
        return new C3629a.b(byteBuffer, i12, i13, iIntValue);
    }

    @JacocoIgnore(ignore = false, key = "!isSupportQrcodeNewStrategy", type = 0)
    public void p(String str) {
        int i10 = 27;
        int i11 = 2;
        Log.v(e(), "showOrHideQrCode: result=" + str);
        if (str == null || str.length() == 0) {
            this.f11465f = true;
            if (this.f30350r.length() <= 0) {
                return;
            }
        } else {
            this.f11465f = false;
            if (l.a(this.f30350r, str)) {
                return;
            }
        }
        this.f30350r = str == null ? "" : str;
        if (this.f11465f) {
            InterfaceC1086o.impl().ifPresent(new d3.f(new C3712e(false), 3));
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.G0()) {
                this.f30342j.a(this.f30343k);
                return;
            }
            return;
        }
        c1.impl().ifPresent(new C0591m(new C0862a(2), i10));
        InterfaceC1086o.impl().ifPresent(new P1(new X2.g(i11, this, str), i10));
        boolean z7 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.G0()) {
            Scheduler sMainThreadScheduler = CameraSchedulers.sMainThreadScheduler;
            l.e(sMainThreadScheduler, "sMainThreadScheduler");
            this.f30342j.c(this.f30343k, sMainThreadScheduler, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
        }
    }
}
