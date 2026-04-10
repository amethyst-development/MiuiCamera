package L0;

import A.C0534a2;
import A.C0644w3;
import A.G0;
import A.R2;
import A.S2;
import A.W1;
import A3.C0681f0;
import A3.C0684g;
import A3.C0709m1;
import A3.C0739x;
import A3.C0742y;
import A3.X1;
import L0.Y;
import Xb.C1115e;
import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.camera2.CaptureResult;
import android.media.Image;
import android.media.ImageReader;
import android.opengl.EGLContext;
import android.opengl.Matrix;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import android.util.SparseArray;
import android.view.Surface;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.android.camera.module.BaseModule;
import com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase;
import com.xiaomi.microfilm.dualcam.mode.DualVideoRecordModule;
import f6.C2336a;
import f6.C2338c;
import f6.C2341f;
import f6.InterfaceC2342g;
import io.reactivex.CompletableEmitter;
import io.reactivex.ObservableEmitter;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import l4.C2877d;
import s0.C3290b;
import s0.C3294f;
import s0.C3299k;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final class X implements S2 {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public Rect f4529V;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public DualVideoRecordModule.b f4530a;
    public C0929v b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Q0.e f4534h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CaptureResult f4535i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Resources f4538l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public DualVideoModuleBase.a f4541o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f4542p;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public HandlerThread f4547u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Handler f4548w;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SparseArray<u3.h> f4531c = new SparseArray<>();
    public final ArrayList<ImageReader> d = new ArrayList<>();
    public final ArrayList<u3.h> e = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0932y f4532f = new C0932y();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4533g = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList<Y> f4536j = new ArrayList<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f4537k = new Object();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f4539m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ConditionVariable f4540n = new ConditionVariable();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final F f4543q = new F();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final AtomicBoolean f4544r = new AtomicBoolean(false);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f4545s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f4546t = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f4549x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f4550y = 0;

    public class a implements Y.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C0910b f4551a;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public a(C0910b c0910b) {
            this.f4551a = c0910b;
        }

        @Override // L0.Y.a
        public final void a() {
            if (this.f4551a.f4568j) {
                DualVideoModuleBase.a aVar = X.this.f4541o;
                Z z4 = DualVideoModuleBase.this.mRenderTrigger;
                ObservableEmitter<Integer> observableEmitter = z4.f4553c;
                if (observableEmitter != null && !observableEmitter.isDisposed()) {
                    synchronized (z4.f4558j) {
                        z4.f4553c.onNext(2);
                    }
                }
                DualVideoModuleBase.this.mSubFrameReady = true;
                DualVideoModuleBase.this.tryAnimBlackCover();
            }
        }

        @Override // L0.Y.a
        public final void b(M0.g gVar) {
            Log.d("RenderManager", "onNewStreamAvailable: " + gVar, new Object[0]);
            X x2 = X.this;
            if (x2.f4542p) {
                x2.m();
                x2.c(false);
            }
        }
    }

    public static Point g(Point point, int i10) {
        boolean z4 = C3593b.f29847h;
        boolean zO0 = C3593b.C0436b.f29857a.o0();
        boolean z7 = C3294f.z();
        if (!zO0) {
            return z7 ? C3299k.e(C3290b.g(5), point, i10) : new Point(point);
        }
        Ec.a.m();
        return C3299k.e(C3294f.h(1), point, i10);
    }

    public final boolean b(InterfaceC2342g interfaceC2342g, Size size) {
        boolean zAllMatch;
        F f10;
        float f11;
        float f12;
        int i10 = 0;
        int i11 = 1;
        F f13 = this.f4543q;
        Resources resources = this.f4538l;
        if (!f13.e) {
            synchronized (f13) {
                M0.f.f().f5072a.forEach(new C0681f0(i11, f13, resources));
                f13.d.add(new C("remote", new C2338c(d0.i(-1, resources.getString(R.string.gem)), 0)));
            }
            f13.d.add(new C("s_1", new C2338c(d0.d(resources, R.drawable.ic_dual_video_selected_1), 0)));
            f13.d.add(new C("s_2", new C2338c(d0.d(resources, R.drawable.ic_dual_video_selected_2), 0)));
            f13.d.add(new C("d_c_t", new C2338c(d0.d(resources, R.drawable.ic_dual_video_dark_corner_top), 0)));
            f13.d.add(new C("d_c_b", new C2338c(d0.d(resources, R.drawable.ic_dual_video_dark_corner_bottom), 0)));
            f13.d.add(new C("d_c_t_f", new C2338c(d0.d(resources, R.drawable.ic_dual_video_dark_corner_top_f), 0)));
            f13.d.add(new C("d_c_b_f", new C2338c(d0.d(resources, R.drawable.ic_dual_video_dark_corner_bottom_f), 0)));
            f13.d.add(new C("exp", new C2338c(d0.d(resources, R.drawable.ic_dual_video_preview_expand), 0)));
            f13.d.add(new C("shr", new C2338c(d0.d(resources, R.drawable.ic_dual_video_preview_shrink), 0)));
            f13.d.add(new C("s_frame_s", new C2338c(d0.g(false), 0)));
            f13.d.add(new C("s_frame_f", new C2338c(d0.g(true), 0)));
            ArrayList<C> arrayList = f13.d;
            int iB = C3294f.b(25.45f);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iB, iB, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            Paint paint = new Paint();
            paint.setColor(-1);
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.FILL);
            float f14 = iB;
            float f15 = d0.f4576a;
            canvas.drawRoundRect(0.0f, 0.0f, f14, f14, f15, f15, paint);
            arrayList.add(new C("s_bg", new C2338c(bitmapCreateBitmap, 0)));
            f13.d.forEach(new C0739x(interfaceC2342g, 6));
            f13.e = true;
        }
        boolean z4 = false;
        Y yOrElse = this.f4536j.stream().filter(new C0916h(i11)).findFirst().orElse(null);
        if (yOrElse == null) {
            Log.d("RenderManager", "prepare: add main source", new Object[0]);
            ArrayList<Y> arrayList2 = this.f4536j;
            C2341f c2341f = this.f4534h.d;
            B b = new B();
            b.b = true;
            b.f4497a = c2341f;
            arrayList2.add(b);
        } else {
            ((B) yOrElse).f4497a = this.f4534h.d;
        }
        synchronized (this.f4537k) {
            this.f4536j.forEach(new C0684g(interfaceC2342g));
        }
        if (this.b == null) {
            this.b = new C0929v(this.f4537k, this.f4536j, this.f4550y);
        }
        this.f4536j.forEach(new G0(18));
        if (this.f4536j.size() < 2) {
            return false;
        }
        synchronized (this.f4537k) {
            zAllMatch = this.f4536j.stream().allMatch(new C3.C(i11));
        }
        if (!this.f4542p && (this.f4536j.size() <= 1 || !zAllMatch)) {
            return false;
        }
        if (this.f4533g) {
            SparseArray<u3.h> sparseArray = this.f4531c;
            int size2 = sparseArray.size();
            ArrayList<u3.h> arrayList3 = this.e;
            AtomicBoolean atomicBoolean = this.f4544r;
            if (size2 == 1) {
                C0929v c0929v = this.b;
                c0929v.getClass();
                Rect rectP = C3290b.p(1);
                int iHeight = C3294f.f28108n ? rectP.height() : rectP.width();
                int width = d0.d.getWidth();
                final float f16 = iHeight != width ? width / iHeight : 1.0f;
                final ArrayList arrayList4 = new ArrayList();
                final Rect rectA = c0929v.b.f4509a.a();
                c0929v.b(true).stream().filter(new C0709m1(i11)).sorted(new C0925q()).forEachOrdered(new Consumer() { // from class: L0.r
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        Q0.e eVar = (Q0.e) ((InterfaceC0915g) obj).t();
                        Rect rect = new Rect(eVar.b);
                        Rect rect2 = rectA;
                        rect.offset(-rect2.left, -rect2.top);
                        arrayList4.add(new Q0.e(eVar.d, eVar.f7955c, Ec.a.p(rect, f16)));
                    }
                });
                for (int i12 = 0; i12 < sparseArray.size(); i12++) {
                    sparseArray.valueAt(i12).b(arrayList4);
                }
                if (atomicBoolean.get()) {
                    arrayList3.forEach(new W1(arrayList4, 4));
                    atomicBoolean.set(false);
                }
            } else if (sparseArray.size() == 2) {
                int i13 = 0;
                while (i13 < sparseArray.size()) {
                    int iKeyAt = sparseArray.keyAt(i13);
                    u3.h hVar = sparseArray.get(iKeyAt);
                    M0.g gVar = (M0.g) Arrays.stream(M0.g.values()).filter(new X1(iKeyAt, i11)).findAny().orElse(z4);
                    if (gVar == null) {
                        Log.d("RenderManager", C0644w3.i("tag is null cause key is ", iKeyAt), new Object[0]);
                    } else {
                        C2341f c2341fC = this.b.c(gVar);
                        Size size3 = d0.d;
                        Rect rect = new Rect(0, 0, size3.getWidth(), size3.getHeight());
                        Q0.e eVar = new Q0.e(c2341fC, d0.c(gVar == M0.g.REMOTE_SOURCE ? EnumC0933z.f4626c : F3.f.T().b0(com.android.camera.data.data.v.g().g().get(gVar).intValue()) ? EnumC0933z.f4625a : EnumC0933z.b, A.FULL, c2341fC, rect), new Rect(0, 0, size3.getWidth(), size3.getHeight()));
                        hVar.getClass();
                        ArrayList arrayList5 = new ArrayList();
                        arrayList5.add(eVar);
                        hVar.b(arrayList5);
                        if (atomicBoolean.get()) {
                            u3.h hVar2 = arrayList3.get(i13);
                            hVar2.getClass();
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.add(eVar);
                            hVar2.b(arrayList6);
                            hVar2.g();
                        }
                    }
                    i13++;
                    z4 = false;
                }
                if (atomicBoolean.get()) {
                    atomicBoolean.set(false);
                }
            }
        }
        List<InterfaceC0915g> list = (List) this.b.b(true).stream().filter(new C0709m1(i11)).sorted(new C0925q()).collect(Collectors.toList());
        Iterator it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            f10 = this.f4543q;
            if (!zHasNext) {
                break;
            }
            InterfaceC0915g interfaceC0915g = (InterfaceC0915g) it.next();
            C2336a c2336a = (C2336a) interfaceC2342g;
            c2336a.f21996c.f6492g = interfaceC0915g.r();
            if (this.f4542p) {
                interfaceC0915g.s(interfaceC2342g, f10, size);
            } else {
                interfaceC0915g.f(interfaceC2342g, EnumC0930w.f4620a, f10);
                boolean z7 = C3593b.f29847h;
                C3593b.C0436b.f29857a.n0();
                if (interfaceC0915g.q().a()) {
                    interfaceC0915g.f(interfaceC2342g, EnumC0930w.e, f10);
                }
            }
            if (!this.f4542p) {
                interfaceC0915g.j(interfaceC2342g, EnumC0930w.b, this.f4543q, this.f4549x, null);
            }
            c2336a.f21996c.f6492g = 1.0f;
        }
        for (InterfaceC0915g interfaceC0915g2 : list) {
            C2336a c2336a2 = (C2336a) interfaceC2342g;
            c2336a2.f21996c.f6492g = interfaceC0915g2.r();
            if (!this.f4542p) {
                interfaceC0915g2.f(interfaceC2342g, EnumC0930w.f4621c, f10);
            }
            c2336a2.f21996c.f6492g = 1.0f;
        }
        C0932y c0932y = this.f4532f;
        c0932y.getClass();
        if (c0932y.b > System.currentTimeMillis() - c0932y.f4624a) {
            float fCurrentTimeMillis = (System.currentTimeMillis() - c0932y.f4624a) / c0932y.b;
            f11 = 1.0f;
            if (fCurrentTimeMillis > 1.0f) {
                fCurrentTimeMillis = 1.0f;
            }
            f12 = 1.0f - (fCurrentTimeMillis * 0.7f);
        } else {
            f11 = 1.0f;
            f12 = -1.0f;
        }
        if (f12 > 0.0f) {
            ((C2336a) interfaceC2342g).f21996c.f6492g = f11 - f12;
            interfaceC2342g.b(new Q0.f(this.b.b.f4509a.a()));
            ((C2336a) interfaceC2342g).f21996c.f6492g = 1.0f;
        }
        if (this.f4533g) {
            int i14 = 0;
            while (true) {
                SparseArray<u3.h> sparseArray2 = this.f4531c;
                if (i14 >= sparseArray2.size()) {
                    break;
                }
                sparseArray2.valueAt(i14).g();
                i14++;
            }
        }
        Rect rectA2 = this.b.b.f4509a.a();
        C2336a c2336a3 = (C2336a) interfaceC2342g;
        if (c2336a3.f22001j > rectA2.height() && this.b.f4617a.stream().anyMatch(new C0917i(i11)) && this.f4533g) {
            interfaceC2342g.b(new Q0.f(Ec.a.h(rectA2.left, rectA2.bottom, rectA2.width(), c2336a3.f22001j)));
        }
        if (this.f4539m) {
            for (EnumC0933z enumC0933z : EnumC0933z.values()) {
                this.b.b(true).stream().filter(new Q(enumC0933z, i10)).findAny().ifPresent(new C0912d(this, enumC0933z, interfaceC2342g, i11));
            }
            this.f4539m = false;
            this.f4540n.open();
        }
        return true;
    }

    @Override // A.S2
    public final boolean blockPreviewForPrepare() {
        return true;
    }

    public final void c(boolean z4) {
        C0929v c0929v;
        if (this.f4542p == z4) {
            return;
        }
        Log.d("RenderManager", A.S.g(3, A.P.h("enableDrawBlur: ", "->", z4)), new Object[0]);
        if (z4) {
            this.f4542p = true;
        } else {
            if (!this.f4536j.stream().allMatch(new C3.C(1)) || (c0929v = this.b) == null) {
                return;
            }
            c0929v.g(false);
            this.f4542p = false;
        }
    }

    public final Surface d(M0.g gVar, Size size, CompletableEmitter completableEmitter) {
        boolean zNoneMatch;
        Surface surface;
        Log.d("RenderManager", "createRemoteCameraSurfaceIfNeed: ", new Object[0]);
        if (this.f4547u == null) {
            HandlerThread handlerThread = new HandlerThread("dual video handler");
            this.f4547u = handlerThread;
            handlerThread.start();
            this.f4548w = new Handler(this.f4547u.getLooper());
        }
        synchronized (this.f4537k) {
            zNoneMatch = this.f4536j.stream().noneMatch(new T(gVar, 0));
        }
        if (zNoneMatch) {
            C0910b c0910b = new C0910b(gVar, this.f4548w, completableEmitter);
            c0910b.c(size);
            c0910b.e();
            c0910b.f4565g = new a(c0910b);
            synchronized (this.f4537k) {
                Log.d("RenderManager", "genOrUpdateRenderSource: " + gVar, new Object[0]);
                this.f4536j.add(c0910b);
            }
        } else {
            synchronized (this.f4537k) {
                this.f4536j.forEach(new A3.r(1, gVar, size));
            }
        }
        synchronized (this.f4537k) {
            surface = (Surface) this.f4536j.stream().filter(new U(gVar, 0)).findFirst().map(new A.J(6)).orElse(null);
        }
        return surface;
    }

    public final boolean f() {
        C0929v c0929v = this.b;
        if (c0929v == null || c0929v.b(true).isEmpty()) {
            return false;
        }
        return this.b.b(true).stream().anyMatch(new W(0));
    }

    @Override // A.S2
    public final int getProcessorType() {
        return 1;
    }

    @SuppressLint({"WrongConstant"})
    public final void h(EGLContext eGLContext) {
        Size size = d0.d;
        ImageReader imageReaderNewInstance = ImageReader.newInstance(size.getWidth(), size.getHeight(), 1, 1);
        imageReaderNewInstance.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: L0.V
            @Override // android.media.ImageReader.OnImageAvailableListener
            public final void onImageAvailable(ImageReader imageReader) {
                byte[] bArr;
                X x2 = this.f4527a;
                x2.getClass();
                Image imageAcquireNextImage = imageReader.acquireNextImage();
                if (imageAcquireNextImage != null) {
                    Log.d("RenderManager", "saveJpeg: width = " + imageAcquireNextImage.getWidth() + " height = " + imageAcquireNextImage.getHeight(), new Object[0]);
                    if (x2.f4530a != null) {
                        String str = r9.e.f27879a;
                        Image.Plane[] planes = imageAcquireNextImage.getPlanes();
                        ByteBuffer buffer = planes[0].getBuffer();
                        int width = imageAcquireNextImage.getWidth();
                        int height = imageAcquireNextImage.getHeight();
                        int pixelStride = planes[0].getPixelStride();
                        int rowStride = planes[0].getRowStride();
                        int i10 = pixelStride * width;
                        if (rowStride - i10 == 0) {
                            bArr = new byte[buffer.limit()];
                            buffer.get(bArr, 0, buffer.limit());
                        } else {
                            int i11 = width * height * pixelStride;
                            byte[] bArr2 = new byte[buffer.limit()];
                            byte[] bArr3 = new byte[i11];
                            buffer.get(bArr2, 0, buffer.limit());
                            int i12 = 0;
                            int i13 = 0;
                            for (int i14 = 0; i14 < height; i14++) {
                                System.arraycopy(bArr2, i12, bArr3, i13, i10);
                                i12 += rowStride;
                                i13 += i10;
                            }
                            bArr = bArr3;
                        }
                        int width2 = imageAcquireNextImage.getWidth();
                        int height2 = imageAcquireNextImage.getHeight();
                        ColorSpace colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
                        kotlin.jvm.internal.l.e(colorSpace, "get(...)");
                        Bitmap bitmapB = C1115e.b(ByteBuffer.wrap(bArr), width2, height2, colorSpace);
                        R2 r22 = R2.NORMAL;
                        byte[] bArrF = C1115e.f(87, bitmapB);
                        bitmapB.recycle();
                        C2877d.a aVarI = C2877d.i(bArrF);
                        aVarI.b(x2.f4545s, imageAcquireNextImage.getWidth(), imageAcquireNextImage.getHeight());
                        aVarI.a(x2.f4535i);
                        Boolean bool = Boolean.TRUE;
                        Boolean bool2 = Boolean.FALSE;
                        aVarI.f23540o = bool;
                        aVarI.f23541p = bool2;
                        aVarI.f23530c = System.currentTimeMillis();
                        aVarI.f23535j = q3.b.j().f27599a.c();
                        aVarI.d = -1L;
                        byte[] bArrE = aVarI.e();
                        if (bArrE == null) {
                            Log.e("RenderManager", "updateExif error", new Object[0]);
                        } else {
                            bArrF = bArrE;
                        }
                        x2.f4530a.onPictureTaken(bArrF, null);
                    }
                    imageAcquireNextImage.close();
                }
            }
        }, null);
        this.d.add(imageReaderNewInstance);
        u3.h hVarA = u3.h.a(size.getWidth(), size.getHeight(), "RenderManager");
        hVarA.f(eGLContext, imageReaderNewInstance.getSurface());
        this.e.add(hVarA);
    }

    public final void i() {
        SparseArray<u3.h> sparseArray = this.f4531c;
        if (sparseArray.size() != 0) {
            for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                sparseArray.valueAt(i10).e();
            }
            sparseArray.clear();
        }
        ArrayList<ImageReader> arrayList = this.d;
        if (arrayList.isEmpty()) {
            return;
        }
        arrayList.forEach(new C0684g(20));
        arrayList.clear();
        ArrayList<u3.h> arrayList2 = this.e;
        arrayList2.forEach(new C0534a2(20));
        arrayList2.clear();
    }

    @Override // A.S2
    public final boolean isProcessorReady() {
        boolean zAllMatch;
        if (this.f4536j.isEmpty()) {
            return false;
        }
        synchronized (this.f4537k) {
            zAllMatch = this.f4536j.stream().filter(new C0917i(2)).allMatch(new C3.C(1));
        }
        return this.f4542p || zAllMatch;
    }

    public final void j() {
        Log.d("RenderManager", "releaseSurfaceTexture: ", new Object[0]);
        synchronized (this.f4537k) {
            this.f4536j.forEach(new C0742y(16));
            this.f4536j.clear();
        }
        HandlerThread handlerThread = this.f4547u;
        if (handlerThread != null) {
            handlerThread.quit();
            this.f4547u = null;
            this.f4548w = null;
        }
    }

    public final void k(int i10) {
        F f10 = this.f4543q;
        synchronized (f10) {
            int i11 = f10.f4503c;
            if (i11 == i10) {
                return;
            }
            f10.a(i11, i10);
            f10.f4503c = i10;
            Matrix.setIdentityM(f10.f4502a, 0);
            f10.d(f10.f4502a, i10);
        }
    }

    public final void l() {
        Log.d("RenderManager", "triggerUpdateBlurTex: ", new Object[0]);
        ConditionVariable conditionVariable = this.f4540n;
        conditionVariable.close();
        this.f4539m = true;
        conditionVariable.block(500L);
    }

    public final void m() {
        synchronized (this.f4537k) {
            Optional.ofNullable(this.b).ifPresent(new A.C(20));
        }
    }

    @Override // A.S2
    public final boolean onDrawFrame(InterfaceC2342g interfaceC2342g, float[] fArr, Rect rect, C2341f c2341f, Size size) {
        boolean zB;
        InterfaceC2342g.a();
        float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
        if (rect == null) {
            Log.d("RenderManager", "onDrawFrame: display rect is null", new Object[0]);
            return false;
        }
        if (this.f4529V == null) {
            this.f4529V = new Rect(rect);
        }
        this.f4534h = new Q0.e(c2341f, fArrCopyOf, rect);
        synchronized (this.f4537k) {
            zB = b(interfaceC2342g, size);
        }
        if (this.f4542p) {
            DualVideoModuleBase dualVideoModuleBase = DualVideoModuleBase.this;
            if (((BaseModule) dualVideoModuleBase).mCallback != null) {
                ((BaseModule) dualVideoModuleBase).mCallback.Cf().requestRender();
            }
        }
        return zB;
    }

    @Override // A.S2
    public final void prepareGL() {
        synchronized (this.f4537k) {
            this.f4536j.forEach(new A.F(26));
        }
    }
}
