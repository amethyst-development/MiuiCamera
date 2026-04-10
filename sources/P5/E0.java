package P5;

import P5.AbstractC0984a;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.media.Image;
import android.media.ImageReader;
import android.view.Surface;
import com.android.camera.log.Log;
import x9.C3627b;
import x9.EnumC3628c;

/* JADX INFO: loaded from: classes2.dex */
public final class E0 extends AbstractC1001i0<byte[]> {
    @Override // P5.AbstractC1001i0
    public final String f() {
        return "MiCamera2ShotVideo";
    }

    @Override // P5.AbstractC1001i0
    public final void j(Image image, int i10) {
        byte[] bArrH = r9.e.h(image);
        image.close();
        AbstractC0984a.i iVar = this.f7444g;
        if (iVar != null) {
            iVar.onPictureTaken(bArrH, null);
        } else {
            Log.w(this.f7441a, "notifyResultData: null picture callback", new Object[0]);
        }
    }

    @Override // P5.AbstractC1001i0
    public final void k() {
    }

    @Override // P5.AbstractC1001i0
    public final void m() {
        Z z4 = this.b;
        String str = this.f7441a;
        try {
            CaptureRequest.Builder builderO = o();
            if (builderO == null) {
                Log.e(str, "Cannot capture a video snapshot", new Object[0]);
            } else {
                z4.q().capture(builderO.build(), new D0(this), this.f7442c);
            }
        } catch (CameraAccessException e) {
            Log.w(str, e);
            Log.e(str, "Cannot capture a video snapshot", new Object[0]);
            z4.c0(e.getReason());
        } catch (IllegalStateException e2) {
            Log.e(str, "Failed to capture a video snapshot, IllegalState", e2);
            z4.c0(256);
        }
    }

    public final CaptureRequest.Builder o() throws IllegalStateException, CameraAccessException {
        Z z4 = this.b;
        C3627b c3627b = z4.f6916v;
        if (c3627b.b) {
            return null;
        }
        Z0 z02 = z4.f6871F.b;
        C0996g c0996g = z4.f6870E;
        if (c0996g.f7072C0 == null) {
            c0996g.f7072C0 = (Integer) c0996g.d.get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        }
        Integer num = c0996g.f7072C0;
        CaptureRequest.Builder builderA = 2 == (num != null ? num.intValue() : -1) ? c3627b.a(EnumC3628c.b, z02) : c3627b.a(EnumC3628c.d, z02);
        G0 g02 = z4.f6868D;
        ImageReader imageReader = g02.f6536o;
        if (imageReader != null) {
            builderA.addTarget(imageReader.getSurface());
            Log.d(this.f7441a, "size=" + imageReader.getWidth() + "x" + imageReader.getHeight(), new Object[0]);
        }
        Surface surface = g02.f6535n;
        if (surface != null) {
            builderA.addTarget(surface);
        }
        Surface surface2 = g02.f6541t;
        if (surface2 != null) {
            builderA.addTarget(surface2);
        }
        z4.F1(builderA);
        K.h(builderA, z4.f6871F.f6521a.f6694j0);
        K.c(builderA, z4.f6871F.f6521a);
        K.W(builderA, z4.f6871F.f6521a);
        K.b(builderA, z4.f6871F.f6521a);
        int i10 = z4.f6871F.f6521a.f6684h0;
        if (2 == i10 || 107 == i10) {
            d6.K.b(builderA, CaptureRequest.FLASH_MODE, 2, false);
        } else {
            d6.K.b(builderA, CaptureRequest.FLASH_MODE, 0, false);
        }
        z4.C1(builderA, 3);
        K.Q(3, c0996g, z4.f6871F.f6521a, builderA);
        K.O0(c0996g, z4.f6871F.f6521a, builderA);
        K.p(c0996g, z4.f6871F.f6521a, builderA);
        K.t(c0996g, z4.f6871F.f6521a, builderA);
        K.L0(c0996g, z4.f6871F.f6521a, builderA);
        K.M0(c0996g, z4.f6871F.f6521a, builderA);
        K.K0(c0996g, z4.f6871F.f6521a, builderA);
        K.J0(c0996g, z4.f6871F.f6521a, builderA);
        K.E(c0996g, z4.f6871F.f6521a, builderA);
        K.I0(c0996g, z4.f6871F.f6521a, builderA);
        K.D(c0996g, z4.f6871F.f6521a, builderA);
        K.Y(3, c0996g, z4.f6871F.f6521a, builderA);
        K.O(c0996g, z4.f6871F.f6521a, builderA);
        K.a(builderA, z4.f6871F.f6521a.f6578G0);
        K.X(builderA, z4.f6871F.f6521a);
        K.G0(c0996g, z4.f6871F.f6521a, builderA);
        K.i0(c0996g, z4.f6871F.f6521a, builderA);
        K.O(c0996g, z4.f6871F.f6521a, builderA);
        K.A(c0996g, builderA, z4.f6871F.f6521a.f6757w1);
        z4.M1(builderA, 1);
        H h10 = z4.f6871F.f6521a;
        if (Hg.g.z(h10.f6556B3, h10.f6551A3)) {
            K.g(builderA, z4.f6871F.f6521a.f6708m0, c0996g);
            K.H(builderA, z4.f6871F.f6521a.f6713n0, c0996g);
            K.g0(3, c0996g, z4.f6871F.f6521a, builderA);
            K.S(3, c0996g, z4.f6871F.f6521a, builderA);
            K.Q(3, c0996g, z4.f6871F.f6521a, builderA);
            K.R(builderA, z4.f6871F.f6521a);
        }
        H h11 = z4.f6871F.f6521a;
        if (h11.f6556B3 == 169) {
            K.B0(builderA, h11);
        }
        return builderA;
    }
}
