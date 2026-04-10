package P5;

import P5.AbstractC0984a;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.media.Image;
import android.os.Handler;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera2.compat.MiCameraCompat;
import com.android.camera2.compat.MiCameraCompatBaseImpl;
import w7.C3593b;
import w7.C3594c;
import x9.C3627b;
import x9.EnumC3628c;

/* JADX INFO: renamed from: P5.k0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1005k0 extends AbstractC1001i0<byte[]> {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f7461A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public int f7462B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f7463C;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f7464u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f7465v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public TotalCaptureResult f7466w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f7467x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f7468y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f7469z;

    public C1005k0(Z z4, int i10, boolean z7) {
        super(z4);
        this.f7465v = 0;
        this.f7468y = true;
        this.f7462B = 0;
        this.f7463C = false;
        this.f7469z = i10;
        this.f7467x = z7;
    }

    @Override // P5.AbstractC1001i0
    public final String f() {
        return "MiCamera2ShotBurst";
    }

    @Override // P5.AbstractC1001i0
    @JacocoIgnore(ignore = false, key = "!supportAlgoTypeShotInstance", type = 0)
    public final void j(Image image, int i10) {
        AbstractC0984a.i iVar = this.f7444g;
        if (iVar == null) {
            image.close();
            return;
        }
        if (iVar.onPictureTakenImageConsumed(image, this.f7466w)) {
            return;
        }
        this.f7462B++;
        byte[] bArrH = r9.e.h(image);
        image.close();
        TotalCaptureResult totalCaptureResult = this.f7466w;
        AbstractC0984a.i iVar2 = this.f7444g;
        String str = this.f7441a;
        if (iVar2 != null) {
            iVar2.onPictureTaken(bArrH, totalCaptureResult);
        } else {
            Log.w(str, "notifyResultData: null picture callback", new Object[0]);
        }
        if (this.f7463C && this.f7462B == this.f7461A) {
            p(this.f7465v, true);
            Log.d(str, "onImageReceived: [cshot] receive last img.", new Object[0]);
        }
    }

    @Override // P5.AbstractC1001i0
    public final void k() {
    }

    @Override // P5.AbstractC1001i0
    public final void m() {
        Z z4 = this.b;
        boolean z7 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        boolean zF0 = c3593b.F0();
        int i10 = this.f7469z;
        if (!zF0 || i10 <= 0 || this.f7461A < i10) {
            String str = this.f7441a;
            Log.d(str, "startSessionCapture", new Object[0]);
            try {
                C1003j0 c1003j0 = new C1003j0(this);
                CaptureRequest.Builder builderO = o();
                if (builderO == null) {
                    return;
                }
                boolean zF02 = c3593b.F0();
                Handler handler = this.f7442c;
                if (!zF02 || i10 <= 0) {
                    this.f7465v = z4.q().setRepeatingRequest(builderO.build(), c1003j0, handler);
                    Log.d(str, "repeating sequenceId: " + this.f7465v, new Object[0]);
                    return;
                }
                int i11 = this.f7468y ? 3 : 1;
                this.f7468y = false;
                for (int i12 = 0; i12 < i11; i12++) {
                    int iCapture = z4.q().capture(builderO.build(), c1003j0, handler);
                    int i13 = this.f7461A + 1;
                    this.f7461A = i13;
                    this.f7464u = iCapture;
                    if (i13 == i10) {
                        this.f7465v = iCapture;
                        Log.d(str, "mtk cshot repeating latestSequenceId: " + this.f7465v, new Object[0]);
                    }
                    Log.d(str, "mtk cshot repeating sequenceId: " + iCapture + " captureRequestNum=" + this.f7461A, new Object[0]);
                }
            } catch (CameraAccessException e) {
                Log.w(str, e);
                z4.c0(e.getReason());
            } catch (IllegalStateException e2) {
                Log.e(str, "Failed to capture burst, IllegalState", e2);
                z4.c0(257);
            }
        }
    }

    public final CaptureRequest.Builder o() throws IllegalStateException, CameraAccessException {
        CaptureRequest.Builder builderA;
        Z z4 = this.b;
        C3627b c3627b = z4.f6916v;
        if (c3627b.b) {
            return null;
        }
        boolean z7 = C3594c.f29863i;
        int i10 = this.f7469z;
        String str = this.f7441a;
        if (z7) {
            boolean z10 = C3593b.f29847h;
            if (!C3593b.C0436b.f29857a.F0() || i10 <= 0) {
                builderA = z4.f6916v.a(EnumC3628c.f30012a, z4.f6871F.b);
                d6.K.b(builderA, CaptureRequest.CONTROL_CAPTURE_INTENT, 1, false);
                Log.d(str, "applyPanoramaP2SEnabled true", new Object[0]);
                MiCameraCompat.instance().applyPanoramaP2SEnabled(builderA, true);
            } else {
                builderA = z4.f6916v.a(EnumC3628c.b, z4.f6871F.b);
                MiCameraCompat.instance().applyCShotFeatureCapture(builderA, true);
                MiCameraCompat.instance().applyNotificationTrigger(builderA, true);
            }
        } else if (!C3594c.f29866l || i10 <= 0) {
            builderA = c3627b.a(EnumC3628c.b, z4.f6871F.b);
            d6.K.b(builderA, CaptureRequest.CONTROL_CAPTURE_INTENT, 2, false);
        } else {
            builderA = c3627b.a(EnumC3628c.b, z4.f6871F.b);
        }
        G0 g02 = z4.f6868D;
        builderA.addTarget(g02.f6525a.getSurface());
        if (!this.f7467x) {
            builderA.addTarget(g02.f6535n);
        }
        z4.D1(builderA, 4);
        if (z7) {
            Log.d(str, "mtk applyZsl false", new Object[0]);
            MiCameraCompat.instance().applyZsl(builderA, false);
        }
        C0996g c0996g = z4.f6870E;
        if (C0998h.C1(c0996g)) {
            MiCameraCompat.instance().applyBurstHint(builderA, 1);
        }
        if (c0996g != null && c0996g.B0(d6.s.f21217D0.b())) {
            Log.d(str, "applySprdCaptureMode", new Object[0]);
            MiCameraCompatBaseImpl miCameraCompatBaseImplInstance = MiCameraCompat.instance();
            boolean z11 = C3593b.f29847h;
            miCameraCompatBaseImplInstance.applySprdCaptureMode(builderA, C3593b.C0436b.f29857a.e.D());
        }
        return builderA;
    }

    public final void p(int i10, boolean z4) {
        Z z7 = this.b;
        z7.f6871F.i(false);
        z7.c(false);
        z7.q0();
        if (-1 != i10) {
            AbstractC0984a.i iVar = this.f7444g;
            if (iVar != null) {
                iVar.onPictureTakenFinished(z4, 0L, 0);
            } else {
                Log.w(this.f7441a, "onRepeatingEnd: null picture callback", new Object[0]);
            }
            z7.A2(this, z4);
        }
    }
}
