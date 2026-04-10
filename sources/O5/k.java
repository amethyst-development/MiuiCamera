package O5;

import A.C0597n0;
import A.RunnableC0532a0;
import A.RunnableC0571i;
import A.S3;
import A3.C0668c;
import A3.C0737w0;
import P5.C0996g;
import P5.C0998h;
import android.animation.AnimatorSet;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.opengl.GLSurfaceView;
import android.os.Handler;
import android.os.Looper;
import android.util.Size;
import android.view.Surface;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.android.camera.module.K;
import com.android.camera.ui.GLTextureView;
import com.xiaomi.camera.basic.Global;
import f6.C2341f;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SurfaceTexture f6000a;
    public C2341f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f6.k f6001c;
    public f6.k d;
    public Surface e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Size f6002f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Size f6003g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f6004h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f6005i;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public l f6010n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final float f6012p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final GLTextureView f6013q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final WeakReference f6014r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final C0996g f6015s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public d f6016t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Handler f6017u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final c f6018v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public AnimatorSet f6020x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f6021y;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AtomicBoolean f6006j = new AtomicBoolean(false);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AtomicBoolean f6007k = new AtomicBoolean(false);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AtomicBoolean f6008l = new AtomicBoolean(false);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final AtomicBoolean f6009m = new AtomicBoolean(false);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Rect f6011o = new Rect();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final AtomicBoolean f6019w = new AtomicBoolean(false);

    public static class a implements GLSurfaceView.Renderer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<k> f6022a;

        public a(k kVar) {
            this.f6022a = new WeakReference<>(kVar);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public final void onDrawFrame(GL10 gl10) {
            Optional.ofNullable(this.f6022a.get()).ifPresent(new C0668c(24));
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public final void onSurfaceChanged(GL10 gl10, int i10, int i11) {
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public final void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public k(K k10, boolean z4, List<Size> list, C0996g c0996g) {
        byte b;
        Size sizeB;
        float f10;
        float f11;
        this.f6012p = 1.0f;
        this.f6014r = new WeakReference(k10);
        this.f6015s = c0996g;
        GLTextureView gLTextureView = new GLTextureView(Global.getContext());
        this.f6013q = gLTextureView;
        gLTextureView.setOnTouchListener(new h(this));
        this.f6017u = new Handler(Looper.getMainLooper());
        String strS = com.android.camera.data.data.j.T() ? "1x1" : com.android.camera.data.data.j.s(163);
        if (list != null && !list.isEmpty()) {
            strS.getClass();
            switch (strS) {
                case "1x1":
                    float f12 = C0998h.v3(c0996g) ? 1.0f : 1.3333334f;
                    this.f6002f = b(f12, list);
                    Size sizeB2 = b(1.0f, list);
                    this.f6012p = 1.0f / f12;
                    sizeB = sizeB2;
                    break;
                case "3x2":
                    sizeB = b(1.5f, list);
                    this.f6002f = sizeB;
                    break;
                case "4x3":
                    sizeB = b(1.3333334f, list);
                    this.f6002f = sizeB;
                    break;
                case "9x8":
                    sizeB = b(1.125f, list);
                    this.f6002f = sizeB;
                    break;
                case "16x9":
                case "2.39x1":
                    sizeB = b(1.7777778f, list);
                    this.f6002f = sizeB;
                    break;
                case "20x9":
                    this.f6002f = b(2.2222223f, list);
                    sizeB = b(1.7777778f, list);
                    this.f6012p = 0.8f;
                    break;
                case "19.5x9":
                    this.f6002f = b(2.1666667f, list);
                    sizeB = b(1.7777778f, list);
                    this.f6012p = 0.82f;
                    break;
                default:
                    String[] strArrSplit = strS.split("x");
                    if (strArrSplit.length == 2) {
                        try {
                            f10 = Float.parseFloat(strArrSplit[0]) / Float.parseFloat(strArrSplit[1]);
                        } catch (NumberFormatException e) {
                            Log.e("ZoomMap", e.getMessage(), new Object[0]);
                            f10 = 0.0f;
                        }
                        if (Float.compare(f10, 0.0f) != 0) {
                            Log.w("ZoomMap", "Use the default ratio. previewRatio = ".concat(strS), new Object[0]);
                            f11 = 1.3333334f;
                        } else {
                            f11 = f10;
                        }
                        this.f6002f = b(f11, list);
                        sizeB = b(1.7777778f, list);
                        break;
                    } else {
                        f10 = 0.0f;
                        if (Float.compare(f10, 0.0f) != 0) {
                        }
                        this.f6002f = b(f11, list);
                        sizeB = b(1.7777778f, list);
                        break;
                    }
                    break;
            }
            if (sizeB != null) {
                this.f6003g = new Size(C3294f.A(sizeB.getHeight()), C3294f.A(sizeB.getWidth()));
            }
        }
        if (this.f6002f == null || this.f6003g == null) {
            switch (strS.hashCode()) {
                case 50858:
                    b = !strS.equals("1x1") ? (byte) -1 : (byte) 0;
                    break;
                case 53743:
                    if (strS.equals("4x3")) {
                        b = 1;
                        break;
                    }
                    break;
                case 1515430:
                    if (strS.equals("16x9")) {
                        b = 3;
                        break;
                    }
                    break;
                case 1539455:
                    if (strS.equals("20x9")) {
                        b = 4;
                        break;
                    }
                    break;
                case 1475517403:
                    if (strS.equals("2.39x1")) {
                        b = 2;
                        break;
                    }
                    break;
            }
            if (b == 0) {
                this.f6002f = new Size(408, 306);
                this.f6003g = new Size(306, 306);
            } else if (b == 1) {
                this.f6002f = new Size(408, 306);
                this.f6003g = new Size(306, 408);
            } else if (b == 2 || b == 3) {
                this.f6002f = new Size(544, 306);
                this.f6003g = new Size(306, 544);
            } else {
                this.f6002f = new Size(680, 306);
                this.f6003g = new Size(306, 544);
            }
        }
        this.f6018v = new c(this.f6013q, this.f6003g, z4);
        this.f6004h = Ba.b.ic_zoom_map_eis_cv;
        boolean z7 = C3593b.f29847h;
        this.f6005i = C3593b.C0436b.f29857a.v1() ? -16714496 : -18688;
        c();
    }

    public static Size b(float f10, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Size size = (Size) it.next();
            if (Math.abs(f10 - (size.getWidth() / size.getHeight())) < 0.1d) {
                return size;
            }
        }
        return null;
    }

    public final Surface a() {
        if (this.e == null) {
            Log.d("ZoomMap", "createZoomMapSurfaceIfNeeded " + this.f6002f, new Object[0]);
            SurfaceTexture surfaceTexture = new SurfaceTexture(0);
            this.f6000a = surfaceTexture;
            surfaceTexture.setDefaultBufferSize(this.f6002f.getWidth(), this.f6002f.getHeight());
            this.e = new Surface(this.f6000a);
            this.f6000a.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: O5.g
                @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
                public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                    k kVar = this.f5995a;
                    AtomicBoolean atomicBoolean = kVar.f6007k;
                    if (!atomicBoolean.get()) {
                        Log.d("ZoomMap", "createZoomMapSurfaceIfNeeded: OnFrameAvailable", new Object[0]);
                    }
                    atomicBoolean.set(true);
                    kVar.f6013q.d();
                }
            });
            if (this.f6013q.getRenderer() == null) {
                a aVar = new a(this);
                this.f6013q.setEGLContextClientVersion(3);
                this.f6013q.setRenderer(aVar);
                this.f6013q.c();
                this.f6013q.setRenderMode(0);
            }
        }
        return this.e;
    }

    @UiThread
    public final void c() {
        c cVar = this.f6018v;
        if (cVar == null) {
            Log.w("ZoomMap", "GlTextureView parent regionHelper not exit!", new Object[0]);
            return;
        }
        cVar.c();
        cVar.a();
        Log.d("RegionHelper", "initTranslation", new Object[0]);
        cVar.f5981a = 0;
        cVar.d = 0;
        View view = cVar.f5986i;
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        Optional.ofNullable((FrameLayout.LayoutParams) this.f6013q.getLayoutParams()).ifPresent(new e(0, this, cVar.b()));
        f();
    }

    public final void d() {
        Log.d("ZoomMap", "release", new Object[0]);
        GLTextureView gLTextureView = this.f6013q;
        if (gLTextureView != null) {
            S3 s32 = new S3(this, 9);
            GLTextureView.j jVar = gLTextureView.d;
            if (jVar != null) {
                GLTextureView.k kVar = GLTextureView.f16286n;
                synchronized (kVar) {
                    jVar.f16319q.add(s32);
                    kVar.notifyAll();
                }
            }
        }
        this.f6017u.post(new RunnableC0532a0(this, 8));
    }

    @UiThread
    public final void e(float f10) {
        c cVar;
        this.f6021y = f10;
        boolean z4 = C3593b.f29847h;
        if (f10 < C3593b.C0436b.f29857a.e.o1() || (cVar = this.f6018v) == null || !this.f6019w.compareAndSet(true, false)) {
            return;
        }
        Log.d("RegionHelper", "initTranslation", new Object[0]);
        cVar.f5981a = 0;
        cVar.d = 0;
        View view = cVar.f5986i;
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
    }

    public final void f() {
        if (C3290b.S() || C3290b.L()) {
            return;
        }
        int iIntValue = ((Integer) Optional.ofNullable(u9.a.b()).map(new C0597n0(1)).map(new C0737w0(5)).orElse(0)).intValue();
        if (iIntValue == 90) {
            this.f6013q.setRotation(270.0f);
        } else if (iIntValue != 270) {
            this.f6013q.setRotation(0.0f);
        } else {
            this.f6013q.setRotation(90.0f);
        }
    }

    public final void g(@NonNull D3.a aVar, boolean z4) {
        Boolean bool = aVar.f1837a;
        if (bool != null) {
            this.f6009m.set(bool.booleanValue());
        }
        Rect rect = aVar.b;
        if (z4) {
            if (rect == null) {
                rect = new Rect();
            }
            rect.setEmpty();
        } else if (rect == null) {
            float f10 = aVar.f1838c;
            Size size = this.f6003g;
            int width = (int) ((size.getWidth() / Math.min(f10, 60.0f)) * 2.0f);
            int height = (int) ((size.getHeight() / Math.min(f10, 60.0f)) * 2.0f);
            int width2 = (size.getWidth() - width) / 2;
            int height2 = (size.getHeight() - height) / 2;
            Rect rect2 = new Rect(width2, height2, width + width2, height + height2);
            LogC.v("ZoomMap", "getZoomMapROI zoomRatio " + f10 + ", " + rect2.toShortString(), new Object[0]);
            rect = rect2;
        }
        if (!this.f6019w.get() && this.f6007k.get()) {
            this.f6011o.set(rect);
            boolean z7 = (this.f6011o.width() == 0 || this.f6011o.height() == 0) ? false : true;
            if (this.f6006j.compareAndSet(!z7, z7)) {
                this.f6017u.post(new f(this, z7, 0));
                Log.d("ZoomMap", "setMapRect update to " + z7 + ", mZoomRatio = " + this.f6021y + ", " + rect, new Object[0]);
            } else if (z7 && this.f6013q.getVisibility() != 0) {
                this.f6017u.post(new RunnableC0571i(this, 4));
            }
            l lVar = this.f6010n;
            if (lVar != null) {
                lVar.f6025f = this.f6011o;
            }
        }
    }
}
