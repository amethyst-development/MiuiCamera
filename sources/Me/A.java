package Me;

import A.RunnableC0650y;
import Ge.a;
import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.media.Image;
import android.media.ImageReader;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.annotation.WorkerThread;
import androidx.core.view.ViewCompat;
import com.android.camera.log.Log;
import com.android.camera.ui.d0;
import com.xiaomi.gl.MIGL;
import com.xiaomi.gl.texture.CameraNativeTool;
import com.xiaomi.renderengine.log.LogRE;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import o5.C3090f;
import o5.C3093i;

/* JADX INFO: loaded from: classes6.dex */
public final class A extends t {
    public C3093i e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Ge.f f5262g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Handler f5264i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public De.c f5265j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ImageReader f5266k;
    public final ArrayList d = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f5261f = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public HandlerThread f5263h = new HandlerThread("ImageListener", -19);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f5267l = new ArrayList();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final b f5268m = new b();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public De.c f5269a;
        public De.b b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f5270c;
    }

    public class b implements ImageReader.OnImageAvailableListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public volatile boolean f5271a;
        public volatile boolean b;

        public b() {
        }

        /* JADX WARN: Removed duplicated region for block: B:31:0x00d9  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x00df  */
        @Override // android.media.ImageReader.OnImageAvailableListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void onImageAvailable(ImageReader imageReader) {
            byte[] bArr;
            byte[] bArr2;
            Image imageAcquireNextImage = imageReader.acquireNextImage();
            boolean z4 = A.this.f5556c.b;
            if (imageAcquireNextImage != null && imageAcquireNextImage.getHardwareBuffer() != null) {
                byte[] bArr3 = new byte[0];
                if (!z4 || imageAcquireNextImage.getHardwareBuffer() == null) {
                    if (!z4) {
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
                            bArr3 = bArr;
                        } else {
                            int i11 = width * height * pixelStride;
                            byte[] bArr4 = new byte[buffer.limit()];
                            byte[] bArr5 = new byte[i11];
                            buffer.get(bArr4, 0, buffer.limit());
                            int i12 = 0;
                            int i13 = 0;
                            for (int i14 = 0; i14 < height; i14++) {
                                System.arraycopy(bArr4, i12, bArr5, i13, i10);
                                i12 += rowStride;
                                i13 += i10;
                            }
                            bArr3 = bArr5;
                        }
                    }
                    bArr2 = bArr3;
                    if (bArr2 == null) {
                        LogRE.w("ScreenshotRenderer", " Image data is null !!!");
                    } else {
                        LogRE.d("ScreenshotRenderer", "request processing completed.type:" + A.this.f5265j);
                        C3093i c3093i = A.this.e;
                        int width2 = imageAcquireNextImage.getWidth();
                        int height2 = imageAcquireNextImage.getHeight();
                        De.c cVar = A.this.f5265j;
                        C3090f c3090f = (C3090f) c3093i.f27145c;
                        d0 d0VarQ = c3090f.q();
                        if (d0VarQ != null) {
                            d0VarQ.onPreviewPixelsRead(bArr2, width2, height2, cVar, c3090f.f27122f);
                        }
                        imageAcquireNextImage.close();
                        this.f5271a = false;
                        if (this.b) {
                            A.this.i();
                            this.b = false;
                        }
                    }
                } else {
                    ByteBuffer byteBufferWrap = ByteBuffer.wrap(CameraNativeTool.readHardWareBuffer(imageAcquireNextImage.getHardwareBuffer()));
                    int width3 = imageAcquireNextImage.getHardwareBuffer().getWidth();
                    int height3 = imageAcquireNextImage.getHardwareBuffer().getHeight();
                    if (byteBufferWrap == null) {
                        Log.w("GLImageUtil", " removeImagePadding failed !!! , image is null", new Object[0]);
                        bArr = null;
                        bArr3 = bArr;
                        bArr2 = bArr3;
                        if (bArr2 == null) {
                        }
                    } else {
                        int iLimit = byteBufferWrap.limit() / height3;
                        int i15 = width3 * 4;
                        if (iLimit - i15 == 0) {
                            bArr3 = new byte[byteBufferWrap.limit()];
                            byteBufferWrap.get(bArr3, 0, byteBufferWrap.limit());
                        } else {
                            byte[] bArr6 = new byte[byteBufferWrap.limit()];
                            bArr3 = new byte[width3 * height3 * 4];
                            byteBufferWrap.get(bArr6, 0, byteBufferWrap.limit());
                            int i16 = 0;
                            int i17 = 0;
                            for (int i18 = 0; i18 < height3; i18++) {
                                System.arraycopy(bArr6, i16, bArr3, i17, i15);
                                i16 += iLimit;
                                i17 += i15;
                            }
                        }
                        bArr2 = bArr3;
                        if (bArr2 == null) {
                        }
                    }
                }
            }
            if (imageAcquireNextImage != null) {
                imageAcquireNextImage.close();
            }
        }
    }

    public A() {
        this.f5555a = true;
    }

    public static float[] k(Be.l lVar, De.b bVar) {
        float[] fArrCopyOf;
        if (lVar.f1173k) {
            fArrCopyOf = lVar.f1172j.e;
        } else {
            float[] fArr = lVar.f1171i;
            fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
        }
        Ge.i.e(bVar == De.b.b ? -1 : 1, bVar != De.b.f1937c ? -1 : 1, fArrCopyOf);
        return fArrCopyOf;
    }

    @Override // Me.t
    public final De.d a() {
        return De.d.f1942V;
    }

    @Override // Me.t
    @WorkerThread
    public final void b(Be.k kVar) {
        if (this.b) {
            LogRE.w("ScreenshotRenderer", "skip onAttach, this renderer already be attached");
        } else {
            super.b(kVar);
        }
    }

    @Override // Me.t
    @WorkerThread
    public final void d() {
        if (!this.b) {
            LogRE.w("ScreenshotRenderer", "skip onDetach, this renderer already be detached");
            return;
        }
        synchronized (this.f5261f) {
            try {
                Ge.f fVar = this.f5262g;
                if (fVar != null) {
                    fVar.d();
                    this.f5262g = null;
                }
                HandlerThread handlerThread = this.f5263h;
                if (handlerThread != null) {
                    handlerThread.quitSafely();
                    this.f5263h = null;
                }
                ImageReader imageReader = this.f5266k;
                if (imageReader != null) {
                    imageReader.close();
                    this.f5266k = null;
                }
                this.b = false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // Me.t
    @WorkerThread
    public final int e(Be.l lVar) {
        int iC;
        int iB;
        int iD;
        synchronized (this.f5261f) {
            try {
                iC = lVar.f1167c.c();
                if (this.d.size() > 0) {
                    a aVar = (a) this.d.remove(0);
                    De.c cVar = aVar.f5269a;
                    this.f5265j = cVar;
                    if (cVar == De.c.f1939c || cVar == De.c.d) {
                        iB = (lVar.f1167c.b() * 720) / lVar.f1167c.d();
                        iD = 720;
                    } else {
                        iD = lVar.f1167c.d();
                        iB = lVar.f1167c.b();
                    }
                    Rect rect = new Rect(0, 0, iD, iB);
                    Ge.f fVarG = g(rect.width(), rect.height());
                    if (fVarG != null) {
                        this.f5268m.f5271a = true;
                        fVarG.g();
                        h(lVar, rect.width(), rect.height(), aVar);
                        fVarG.h();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return iC;
    }

    @SuppressLint({"WrongConstant"})
    public final Ge.f g(int i10, int i11) {
        synchronized (this) {
            try {
                Ge.f fVar = this.f5262g;
                if (fVar == null || fVar.b() != i10 || this.f5262g.a() != i11) {
                    if (!this.f5263h.isAlive()) {
                        this.f5263h.start();
                        this.f5264i = new Handler(this.f5263h.getLooper());
                    }
                    j();
                    if (this.f5556c.b) {
                        z.b();
                        this.f5266k = y.b(i10, i11).setDefaultHardwareBufferFormat(43).build();
                    } else {
                        this.f5266k = ImageReader.newInstance(i10, i11, 1, 1);
                    }
                    LogRE.d("ScreenshotRenderer", "create imageReader width = " + i10 + " height = " + i11 + " imageReader : " + this.f5266k);
                    this.f5262g = new Ge.f(this.f5556c.f1144f, this.f5266k.getSurface(), (int[]) null);
                    this.f5266k.setOnImageAvailableListener(this.f5268m, new Handler(this.f5263h.getLooper()));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return this.f5262g;
    }

    public final void h(Be.l lVar, int i10, int i11, a aVar) {
        De.b bVar = aVar.b;
        lVar.f1172j.e();
        lVar.f1172j.b();
        boolean z4 = lVar.f1173k;
        a.C0042a c0042a = Ge.a.f3097a;
        if (z4) {
            this.f5556c.f1161w.a(lVar.f1167c.c(), lVar.e, 0, c0042a, i10, i11, k(lVar, bVar), new Rect(0, 0, i10, i11), lVar.f1172j);
        } else {
            this.f5556c.f1160v.a(lVar.f1166a.b, lVar.b, 0, c0042a, i10, i11, k(lVar, bVar), new Rect(0, 0, i10, i11), lVar.f1172j);
        }
        lVar.f1172j.d();
        if (aVar.f5270c) {
            Be.l lVar2 = new Be.l(lVar);
            lVar2.d = null;
            C0937d c0937d = (C0937d) this.f5556c.f1123A.b(De.d.d);
            int i12 = Ge.i.f3142a;
            if (c0937d != null) {
                Rect rect = lVar2.f1168f;
                if (rect.width() < rect.height()) {
                    int iWidth = (int) ((((double) rect.width()) - (((double) rect.height()) / 2.39d)) / 2.0d);
                    Rect rect2 = new Rect(0, 0, iWidth, rect.height());
                    c0937d.e = ViewCompat.MEASURED_STATE_MASK;
                    c0937d.f5402f = rect2;
                    c0937d.e(lVar2);
                    Rect rect3 = new Rect(rect.width() - iWidth, 0, (rect.width() - iWidth) + iWidth, rect.height());
                    c0937d.e = ViewCompat.MEASURED_STATE_MASK;
                    c0937d.f5402f = rect3;
                    c0937d.e(lVar2);
                } else {
                    int iHeight = (int) ((((double) rect.height()) - (((double) rect.width()) / 2.39d)) / 2.0d);
                    Rect rect4 = new Rect(0, 0, rect.width(), iHeight);
                    c0937d.e = ViewCompat.MEASURED_STATE_MASK;
                    c0937d.f5402f = rect4;
                    c0937d.e(lVar2);
                    Rect rect5 = new Rect(0, rect.height() - iHeight, rect.width(), (rect.height() - iHeight) + iHeight);
                    c0937d.e = ViewCompat.MEASURED_STATE_MASK;
                    c0937d.f5402f = rect5;
                    c0937d.e(lVar2);
                }
            }
        }
        GLES20.glFlush();
    }

    public final void i() {
        synchronized (this) {
            try {
                if (this.f5267l.isEmpty()) {
                    LogRE.d("ScreenshotRenderer", "DropImageReaderList is empty");
                    return;
                }
                if (this.f5268m.f5271a) {
                    this.f5268m.b = true;
                    LogRE.d("ScreenshotRenderer", "release ImageReader failed ,ImageReaderListener is busy");
                    return;
                }
                for (ImageReader imageReader : this.f5267l) {
                    imageReader.close();
                    LogRE.d("ScreenshotRenderer", "ScreenshotRenderer release ImageReader : " + imageReader);
                }
                this.f5267l.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void j() {
        Ge.f fVar = this.f5262g;
        if (fVar != null) {
            fVar.d();
            this.f5262g = null;
            Ge.c cVar = this.f5556c.f1144f;
            EGLDisplay eGLDisplay = cVar.f3130a;
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            MIGL.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, cVar.b);
        }
        ImageReader imageReader = this.f5266k;
        if (imageReader != null) {
            this.f5267l.add(imageReader);
            this.f5266k = null;
            this.f5264i.post(new RunnableC0650y(this, 9));
        }
        LogRE.d("ScreenshotRenderer", "ScreenshotRenderer release surface");
    }
}
