package P5;

import A.RunnableC0556f;
import A.RunnableC0650y;
import A3.B2;
import P9.n;
import android.graphics.Rect;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.media.Image;
import android.os.Parcelable;
import android.util.Size;
import com.android.camera.b;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.xiaomi.engine.BufferFormat;
import com.xiaomi.engine.CameraOperationMode;
import com.xiaomi.engine.GraphDescriptorBean;
import com.xiaomi.engine.PreProcessData;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import q0.C3170a;
import r9.C3231b;
import v9.C3497a;

/* JADX INFO: renamed from: P5.o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1013o0<T> extends AbstractC1001i0<T> {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public BufferFormat f7485A;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Size f7486u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Rect f7487v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public CaptureResult f7488w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f7489x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f7490y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f7491z;

    public AbstractC1013o0(Z z4, C3497a c3497a) {
        super(z4);
        this.f7490y = true;
        this.f7491z = -1L;
        this.f7487v = C0998h.d(z4.f6870E);
        z4.f6871F.f6521a.getClass();
        this.f7455r = c3497a;
        if (c3497a != null) {
            synchronized (c3497a) {
                c3497a.f29147c = 1;
            }
            this.b.y2(this.f7455r);
        }
    }

    @Override // P5.AbstractC1001i0
    public void j(Image image, int i10) {
    }

    public final BufferFormat o(int i10, Size size, int i11, int i12) {
        GraphDescriptorBean graphDescriptorBean;
        StringBuilder sb2 = new StringBuilder("configParallelSession@3: mode = ");
        sb2.append(i10);
        sb2.append(", pictureSize = ");
        sb2.append(size);
        sb2.append(", imageFormat = ");
        String str = this.f7441a;
        Log.d(str, A.O.c(sb2, i11, i12, ", combinationMode = "), new Object[0]);
        if (com.android.camera.module.L.i()) {
            graphDescriptorBean = new GraphDescriptorBean(i10, s() ? 2 : 1, true, i12);
        } else {
            graphDescriptorBean = (i12 == 516 || i12 == 514) ? new GraphDescriptorBean(0, 2, true, i12) : new GraphDescriptorBean(i10, 1, true, i12);
        }
        int width = size.getWidth();
        int height = size.getHeight();
        BufferFormat bufferFormat = new BufferFormat(width, height, i11, graphDescriptorBean);
        LogK.i(str, "configParallelSession@3: bufferFormat is: " + bufferFormat);
        Size size2 = this.b.f6871F.f6521a.f6698k;
        if (size2 != null) {
            bufferFormat.setDepthBufferSize(size2);
        }
        n.a aVar = n.e.f7730a.b;
        if (aVar != null) {
            aVar.post(new RunnableC0650y(bufferFormat, 10));
        } else {
            Log.e(str, "error in zipper handler", new Object[0]);
        }
        this.f7486u = new Size(width, height);
        return bufferFormat;
    }

    public final BufferFormat p(Size size) {
        GraphDescriptorBean graphDescriptorBean;
        Z z4 = this.b;
        int iA = C3231b.a(z4.f6950a);
        if (com.android.camera.module.L.i()) {
            graphDescriptorBean = new GraphDescriptorBean(32770, s() ? 2 : 1, true, iA);
        } else {
            graphDescriptorBean = com.android.camera.module.L.k() ? new GraphDescriptorBean(CameraOperationMode.SESSION_OPERATION_MODE_MANUAL, 1, true, iA) : com.android.camera.module.L.f15593a == 175 ? new GraphDescriptorBean(CameraOperationMode.SESSION_OPERATION_MODE_NORMAL_ULTRA_PIXEL_PHOTOGRAPHY, 1, true, iA) : (z4.f6871F.f6521a.f6734r1 && com.android.camera.module.L.n() && (Z.a.f().Q() || C0998h.a1(z4.f6870E))) ? new GraphDescriptorBean(CameraOperationMode.SESSION_OPERATION_MODE_SUPER_NIGHT, 1, true, iA) : new GraphDescriptorBean(0, 1, true, iA);
        }
        int width = size.getWidth();
        int height = size.getHeight();
        BufferFormat bufferFormat = new BufferFormat(width, height, 35, graphDescriptorBean);
        Size size2 = z4.f6871F.f6521a.f6698k;
        if (size2 != null) {
            bufferFormat.setDepthBufferSize(size2);
        }
        String str = this.f7441a;
        LogK.i(str, "configParallelSession@1: bufferFormat is: " + bufferFormat);
        n.a aVar = n.e.f7730a.b;
        if (aVar != null) {
            aVar.post(new B2(bufferFormat, 4));
        } else {
            Log.e(str, "error in zipper handler", new Object[0]);
        }
        this.f7486u = new Size(width, height);
        return bufferFormat;
    }

    public final BufferFormat q(Size size, int i10, int i11) {
        GraphDescriptorBean graphDescriptorBean;
        if (com.android.camera.module.L.i()) {
            graphDescriptorBean = new GraphDescriptorBean(32770, s() ? 2 : 1, true, i11);
        } else {
            graphDescriptorBean = (i11 == 516 || i11 == 514) ? new GraphDescriptorBean(0, 2, true, i11) : new GraphDescriptorBean(0, 1, true, i11);
        }
        int width = size.getWidth();
        int height = size.getHeight();
        BufferFormat bufferFormat = new BufferFormat(width, height, i10, graphDescriptorBean);
        Size size2 = this.b.f6871F.f6521a.f6698k;
        String str = this.f7441a;
        LogK.i(str, "configParallelSession@2: bufferFormat is: " + bufferFormat);
        if (size2 != null) {
            bufferFormat.setDepthBufferSize(size2);
        }
        n.a aVar = n.e.f7730a.b;
        if (aVar != null) {
            aVar.post(new RunnableC0556f(bufferFormat, 8));
        } else {
            Log.e(str, "error in zipper handler", new Object[0]);
        }
        this.f7486u = new Size(width, height);
        return bufferFormat;
    }

    public final PreProcessData r(CaptureRequest captureRequest, BufferFormat bufferFormat, int i10) {
        if (captureRequest == null) {
            return null;
        }
        try {
            Method method = CaptureRequest.class.getMethod("getNativeCopy", null);
            method.setAccessible(true);
            return new PreProcessData(i10, bufferFormat.getBufferWidth(), bufferFormat.getBufferHeight(), bufferFormat.getBufferFormat(), (Parcelable) method.invoke(captureRequest, null));
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            Log.e(this.f7441a, e.getMessage(), new Object[0]);
            return null;
        }
    }

    public final boolean s() {
        Z z4 = this.b;
        if (z4.f6950a != F3.f.T().J()) {
            int iF = F3.f.T().f();
            int i10 = z4.f6950a;
            if (i10 != iF && i10 != F3.f.T().F() && i10 != F3.f.T().l() && i10 != F3.f.T().w()) {
                return false;
            }
        }
        return true;
    }

    @JacocoIgnore(ignore = false, key = "isSupportP2done", type = 2)
    public final boolean t(CaptureResult captureResult) {
        boolean zK = M.k(captureResult);
        Z z4 = this.b;
        boolean z7 = z4 != null && z4.f6871F.f6521a.f6697j3;
        Log.d(this.f7441a, A.M.f("isCurrentModuleSupportP2done:", ",isP2doneReady:", z7, zK), new Object[0]);
        return z7 && zK;
    }

    public final void u(PreProcessData preProcessData) {
        b.C0201b c0201bA = b.c.f12763a.a();
        if (c0201bA != null) {
            n.a aVar = n.e.f7730a.b;
            if (aVar != null) {
                aVar.post(new RunnableC1011n0(0, c0201bA, preProcessData));
            } else {
                Log.e(this.f7441a, "error in zipper handler", new Object[0]);
            }
        }
    }

    @JacocoForceIgnore
    public final void v() {
        C3170a.b(this.f7449l);
    }
}
