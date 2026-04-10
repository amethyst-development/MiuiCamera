package P5;

import A.C0644w3;
import P5.Z;
import android.annotation.SuppressLint;
import android.graphics.SurfaceTexture;
import android.media.ImageReader;
import android.media.ImageWriter;
import android.os.Handler;
import android.util.Size;
import android.util.SparseArray;
import android.view.Surface;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class G0 {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f6524z = Wb.f.e("persist.vendor.camera.mibokeh.depth.scale", 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ImageReader f6525a;
    public ImageReader b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ImageReader f6526c;
    public ImageReader d;
    public ImageReader e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ImageReader f6527f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ImageReader f6528g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ImageReader f6529h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ConcurrentHashMap<Integer, ImageReader> f6530i = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ConcurrentHashMap<Integer, ImageReader> f6531j = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final CopyOnWriteArrayList<ImageReader> f6532k = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ImageReader f6533l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ImageWriter f6534m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Surface f6535n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ImageReader f6536o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ImageReader f6537p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ImageReader f6538q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Surface f6539r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Surface f6540s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Surface f6541t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public SurfaceTexture f6542u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public SparseArray<Y5.e> f6543v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ImageReader f6544w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f6545x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Surface f6546y;

    @JacocoIgnore(ignore = false, key = "isFakeSatV2Supported", type = 2)
    public static int i(int i10) {
        Log.d("MiCameraSurfaceManager", C0644w3.i("getFakeSatMainCaptureSurface: satMasterCameraId = ", i10), new Object[0]);
        if (i10 == 1) {
            return 7;
        }
        if (i10 == 2) {
            return 8;
        }
        if (i10 == 3) {
            return 9;
        }
        if (i10 == 4) {
            return 10;
        }
        Log.e("MiCameraSurfaceManager", C0644w3.i("getFakeSatMainCaptureSurface: invalid satMasterCameraId ", i10), new Object[0]);
        return -1;
    }

    public static Size j(H h10, int i10) {
        if (i10 == F3.f.T().A()) {
            return h10.f6722p;
        }
        if (i10 == F3.f.T().x()) {
            return h10.f6727q;
        }
        if (i10 == F3.f.T().j()) {
            return h10.f6732r;
        }
        if (i10 == F3.f.T().m()) {
            return h10.f6746u;
        }
        if (i10 == F3.f.T().p()) {
            return h10.f6751v;
        }
        Log.e("MiCameraSurfaceManager", "getIdCameraSize error, get id camera size fail, instead a preview size.", new Object[0]);
        return h10.f6679g;
    }

    @JacocoIgnore(ignore = false, key = "supportAlgoTypeShotInstance", type = 0)
    public static int l(int i10) {
        Log.d("MiCameraSurfaceManager", C0644w3.i("getMainCaptureSurface: satMasterCameraId = ", i10), new Object[0]);
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        if (i10 == 3) {
            return 2;
        }
        if (i10 == 4) {
            return 3;
        }
        Log.e("MiCameraSurfaceManager", C0644w3.i("getMainCaptureSurface: invalid satMasterCameraId ", i10), new Object[0]);
        return 1;
    }

    @JacocoIgnore(ignore = false, key = "supportAlgoTypeShotInstance", type = 0)
    public static int p(int i10) {
        if (i10 == 1) {
            return 18;
        }
        if (i10 == 2) {
            return 19;
        }
        if (i10 == 3) {
            return 20;
        }
        if (i10 == 4) {
            return 21;
        }
        Log.e("MiCameraSurfaceManager", C0644w3.i("getSatRawSurface: invalid satMasterCameraId ", i10), new Object[0]);
        return -1;
    }

    public static void r(ImageReader imageReader) {
        Log.d("MiCameraSurfaceManager", "add imageReader " + imageReader + " to mInflightImageReaders", new Object[0]);
    }

    public static void s(ImageReader imageReader) {
        Log.d("MiCameraSurfaceManager", "close imageReader " + imageReader, new Object[0]);
    }

    public static void t(ImageReader imageReader) {
        Log.d("MiCameraSurfaceManager", "prepare imageReader " + imageReader, new Object[0]);
    }

    public final void a() {
        e();
        ImageReader imageReader = this.f6527f;
        if (imageReader != null) {
            imageReader.close();
            this.f6527f = null;
        }
        f();
        ImageReader imageReader2 = this.f6536o;
        if (imageReader2 != null) {
            imageReader2.close();
            this.f6536o = null;
        }
        c();
        g();
        ImageReader imageReader3 = this.f6538q;
        if (imageReader3 != null) {
            imageReader3.close();
            this.f6538q = null;
        }
        ImageReader imageReader4 = this.f6528g;
        if (imageReader4 != null) {
            imageReader4.close();
            this.f6528g = null;
        }
        b();
        d();
        ConcurrentHashMap<Integer, ImageReader> concurrentHashMap = this.f6530i;
        for (Map.Entry<Integer, ImageReader> entry : concurrentHashMap.entrySet()) {
            Log.d("MiCameraSurfaceManager", "close imageReader (" + entry.getKey() + "):" + entry.getValue(), new Object[0]);
            entry.getValue().close();
        }
        concurrentHashMap.clear();
        ConcurrentHashMap<Integer, ImageReader> concurrentHashMap2 = this.f6531j;
        for (Map.Entry<Integer, ImageReader> entry2 : concurrentHashMap2.entrySet()) {
            Log.d("MiCameraSurfaceManager", "closeJpegImageReaders:" + entry2.getValue(), new Object[0]);
            entry2.getValue().close();
        }
        concurrentHashMap2.clear();
        int i10 = 0;
        while (true) {
            CopyOnWriteArrayList<ImageReader> copyOnWriteArrayList = this.f6532k;
            if (i10 >= copyOnWriteArrayList.size()) {
                copyOnWriteArrayList.clear();
                return;
            }
            ImageReader imageReader5 = copyOnWriteArrayList.get(i10);
            Log.d("MiCameraSurfaceManager", "close imageReader (" + i10 + "):" + imageReader5, new Object[0]);
            imageReader5.close();
            i10++;
        }
    }

    public final void b() {
        ImageReader imageReader = this.d;
        if (imageReader != null) {
            if (this.f6545x) {
                this.f6532k.add(imageReader);
                r(this.d);
            } else {
                imageReader.close();
                s(this.d);
                this.d = null;
            }
        }
    }

    @JacocoIgnore(ignore = false, key = "!supportAlgoUp", type = 0)
    public final void c() {
        ImageReader imageReader = this.f6537p;
        if (imageReader != null) {
            if (this.f6545x) {
                this.f6532k.add(imageReader);
                r(this.f6537p);
            } else {
                imageReader.close();
                s(this.f6537p);
                this.f6537p = null;
            }
        }
    }

    public final void d() {
        ImageReader imageReader = this.f6526c;
        if (imageReader != null) {
            if (this.f6545x) {
                this.f6532k.add(imageReader);
                r(this.f6526c);
            } else {
                imageReader.close();
                s(this.f6526c);
                this.f6526c = null;
            }
        }
    }

    public final void e() {
        ImageReader imageReader = this.f6525a;
        if (imageReader != null) {
            if (this.f6545x) {
                this.f6532k.add(imageReader);
                r(this.f6525a);
            } else {
                imageReader.close();
                s(this.f6525a);
                this.f6525a = null;
            }
        }
    }

    public final void f() {
        ImageReader imageReader = this.f6533l;
        if (imageReader != null) {
            if (this.f6545x) {
                this.f6532k.add(imageReader);
                r(this.f6533l);
            } else {
                imageReader.close();
                s(this.f6533l);
                this.f6533l = null;
            }
        }
    }

    public final void g() {
        ImageReader imageReader = this.e;
        if (imageReader != null) {
            if (this.f6545x) {
                this.f6532k.add(imageReader);
                r(this.e);
            } else {
                imageReader.close();
                s(this.e);
                this.e = null;
            }
        }
    }

    @JacocoIgnore(ignore = false, key = "isFakeSatV2Supported", type = 2)
    public final Surface h(int i10, boolean z4) {
        if (!z4) {
            Log.w("MiCameraSurfaceManager", "getFakeSatMainCaptureSurface: unavailable for non-SAT mode", new Object[0]);
            return null;
        }
        Log.d("MiCameraSurfaceManager", C0644w3.i("getFakeSatMainCaptureSurface: satMasterCameraId = ", i10), new Object[0]);
        if (i10 == 1) {
            return n(7);
        }
        if (i10 == 2) {
            return n(8);
        }
        if (i10 == 3) {
            return n(9);
        }
        if (i10 == 4) {
            return n(10);
        }
        Log.e("MiCameraSurfaceManager", C0644w3.i("getFakeSatMainCaptureSurface: invalid satMasterCameraId ", i10), new Object[0]);
        return null;
    }

    public final Surface k(int i10, boolean z4) {
        if (!z4) {
            Log.w("MiCameraSurfaceManager", "getMainCaptureSurface: non-SAT mode", new Object[0]);
            return n(1);
        }
        Log.d("MiCameraSurfaceManager", C0644w3.i("getMainCaptureSurface: satMasterCameraId = ", i10), new Object[0]);
        if (i10 == 1) {
            return n(0);
        }
        if (i10 == 2) {
            return n(1);
        }
        if (i10 == 3) {
            return n(2);
        }
        if (i10 == 4) {
            return n(3);
        }
        Log.e("MiCameraSurfaceManager", C0644w3.i("getMainCaptureSurface: invalid satMasterCameraId ", i10), new Object[0]);
        return n(1);
    }

    public final SparseArray<Y5.e> m() {
        SparseArray<Y5.e> sparseArray = this.f6543v;
        return sparseArray != null ? sparseArray : new SparseArray<>();
    }

    public final Surface n(int i10) {
        Y5.e eVar = this.f6543v.get(i10);
        if (eVar != null) {
            return eVar.e.getSurface();
        }
        return null;
    }

    public final Surface o(int i10) {
        Log.d("MiCameraSurfaceManager", C0644w3.i("getSatRawSurface: satMasterCameraId = ", i10), new Object[0]);
        if (i10 == 1) {
            return n(18);
        }
        if (i10 == 2) {
            return n(19);
        }
        if (i10 == 3) {
            return n(20);
        }
        if (i10 == 4) {
            return n(21);
        }
        Log.e("MiCameraSurfaceManager", C0644w3.i("getSatRawSurface: invalid satMasterCameraId ", i10), new Object[0]);
        return n(19);
    }

    public final Surface q(int i10, boolean z4) {
        if (!z4) {
            Log.w("MiCameraSurfaceManager", "getTiledMainCaptureSurface: unavailable for non-SAT mode", new Object[0]);
            return null;
        }
        Log.d("MiCameraSurfaceManager", C0644w3.i("getTiledMainCaptureSurface: satMasterCameraId = ", i10), new Object[0]);
        if (i10 == 1) {
            return n(11);
        }
        if (i10 == 2) {
            return n(12);
        }
        if (i10 == 3) {
            return n(13);
        }
        if (i10 == 4) {
            return n(14);
        }
        Log.e("MiCameraSurfaceManager", C0644w3.i("getTiledMainCaptureSurface: invalid satMasterCameraId ", i10), new Object[0]);
        return null;
    }

    @JacocoIgnore(ignore = false, key = "!supportAlgoUp", type = 0)
    @SuppressLint({"WrongConstant"})
    public final void u(Size size, Z.g gVar, Handler handler) {
        c();
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.J3()) {
            int width = size.getWidth();
            int height = size.getHeight();
            if (f6524z > 1) {
                width *= 3;
                height *= 2;
            }
            this.f6537p = ImageReader.newInstance(width, height, 540422489, 2);
        } else {
            this.f6537p = ImageReader.newInstance(size.getWidth() / 2, size.getHeight() / 2, 540422489, 2);
        }
        this.f6537p.setOnImageAvailableListener(gVar, handler);
        t(this.f6537p);
    }

    public final void v(H h10, Z.a aVar, Handler handler) {
        e();
        Size size = h10.f6688i;
        ImageReader imageReaderNewInstance = ImageReader.newInstance(size.getWidth(), size.getHeight(), h10.f6634V, h10.f6646Y);
        this.f6525a = imageReaderNewInstance;
        imageReaderNewInstance.setOnImageAvailableListener(aVar, handler);
        t(this.f6525a);
    }

    public final void w(H h10, ImageReader.OnImageAvailableListener onImageAvailableListener, Handler handler) {
        ImageReader imageReader = this.f6527f;
        if (imageReader != null) {
            imageReader.close();
            this.f6527f = null;
        }
        Size size = h10.f6683h;
        if (size != null) {
            Log.d("MiCameraSurfaceManager", C0644w3.j("getAlgorithmPreviewSize = ", size), new Object[0]);
        } else {
            Log.e("MiCameraSurfaceManager", "getAlgorithmPreviewSize  is null", new Object[0]);
        }
        ImageReader imageReaderNewInstance = ImageReader.newInstance(size.getWidth(), size.getHeight(), h10.f6631U, h10.f6642X);
        this.f6527f = imageReaderNewInstance;
        imageReaderNewInstance.setOnImageAvailableListener(onImageAvailableListener, handler);
    }
}
