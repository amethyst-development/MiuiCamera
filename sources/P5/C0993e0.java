package P5;

import P5.AbstractC0984a;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CaptureRequest;
import android.media.Image;
import android.view.Surface;
import com.android.camera.log.Log;
import com.android.camera2.compat.MiCameraCompat;
import com.xiaomi.camera.mivi.util.LogPrefixUtil;
import v3.C3477u;
import w7.C3593b;
import x9.EnumC3628c;

/* JADX INFO: renamed from: P5.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0993e0 extends AbstractC0985a0 {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final Surface f7047Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public String f7048a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final boolean f7049b0;

    public C0993e0(Z z4, boolean z7, Surface surface, a1 a1Var) {
        super(z4, null, a1Var);
        this.f7047Z = surface;
        this.f7049b0 = z7;
    }

    public static void R(C0993e0 c0993e0, boolean z4, int i10) {
        String str = c0993e0.f7441a;
        Log.d(str, c0993e0.f6983R + "onRepeatingEnd: " + z4, new Object[0]);
        Z z7 = c0993e0.b;
        z7.f6871F.i(false);
        z7.q0();
        if (-1 != i10) {
            AbstractC0984a.i iVar = c0993e0.f7444g;
            if (iVar != null) {
                iVar.onPictureTakenFinished(z4, 0L, 0);
            } else {
                Log.w(str, A.W.h(new StringBuilder(), c0993e0.f6983R, "onRepeatingEnd: null picture callback"), new Object[0]);
            }
            z7.A2(c0993e0, z4);
        }
    }

    public final CaptureRequest.Builder S() throws IllegalStateException, CameraAccessException {
        Z z4 = this.b;
        CaptureRequest.Builder builderA = z4.f6916v.a(EnumC3628c.b, z4.f6871F.b);
        boolean z7 = C3593b.f29847h;
        d6.K.e(builderA, d6.s.f21205A3, Boolean.valueOf(!C3593b.C0436b.f29857a.e.b() && z4.f6871F.f6521a.f6638W == 1212500294));
        G0 g02 = z4.f6868D;
        builderA.addTarget(g02.f6525a.getSurface());
        builderA.addTarget(g02.f6535n);
        K.h(builderA, ((Integer) z4.f6862A.get(CaptureRequest.CONTROL_AF_MODE)).intValue());
        z4.D1(builderA, 4);
        d6.J<CaptureRequest.Key<Byte>> j10 = d6.s.f21249J3;
        boolean z10 = this.f7049b0;
        d6.K.e(builderA, j10, Byte.valueOf(z10 ? (byte) 1 : (byte) 0));
        MiCameraCompat.instance().applyAiASDEnable(builderA, false);
        MiCameraCompat.instance().applyMultiFrameInputNum(builderA, 1);
        C0996g c0996g = z4.f6870E;
        if (C0998h.C1(c0996g)) {
            MiCameraCompat.instance().applyBurstHint(builderA, 1);
        }
        AbstractC0984a.i iVar = this.f7444g;
        String str = this.f7048a0;
        String str2 = this.f7441a;
        if (str == null && iVar != null && (iVar instanceof C3477u.b)) {
            String strA = ((C3477u.b) iVar).a();
            String strSubstring = strA.substring(0, strA.lastIndexOf("BURST") + 5);
            this.f7048a0 = strSubstring;
            this.f6983R = LogPrefixUtil.getPrefix(strSubstring);
            K.m0(builderA, c0996g, this.f7048a0);
            Log.d(str2, A.W.h(new StringBuilder(), this.f6983R, "generateRequestBuilder"), new Object[0]);
        }
        Log.d(str2, this.f6983R + "generateRequestBuilder: isCaptureDownScene: " + z10, new Object[0]);
        d6.K.d(builderA, d6.s.f21286R2, 1);
        if (C0998h.l2(c0996g)) {
            K.c0(3, c0996g, z4.f6871F.f6521a, builderA);
        }
        return builderA;
    }

    @Override // P5.AbstractC1001i0
    public final String f() {
        return "MIVIRepeating";
    }

    @Override // P5.AbstractC0985a0, P5.AbstractC1013o0, P5.AbstractC1001i0
    public final void j(Image image, int i10) {
        if (image != null) {
            image.close();
        }
    }

    @Override // P5.AbstractC1001i0
    public final void k() {
        H h10 = this.b.f6871F.f6521a;
        if (!h10.f6582H0) {
            h10.f6582H0 = true;
        }
    }

    @Override // P5.AbstractC1001i0
    public final void m() {
        String str = this.f7441a;
        Z z4 = this.b;
        z4.j0();
        try {
            C0991d0 c0991d0 = new C0991d0(this);
            CaptureRequest.Builder builderS = S();
            Surface surface = this.f7047Z;
            if (surface != null) {
                builderS.addTarget(surface);
            }
            O0.a.a("mivi repeating for camera ".concat(z4.f6916v.c()), builderS.build());
            L3.l.g().c("shot_prepare_capture");
            Log.i(str, LogPrefixUtil.getPrefix("CAPTURE", 1, this.f7048a0) + "requestId: " + z4.q().setRepeatingRequest(builderS.build(), c0991d0, this.f7442c), new Object[0]);
        } catch (CameraAccessException e) {
            Log.e(str, this.f6983R + "Failed to capture burst" + e, new Object[0]);
            z4.c0(e.getReason());
        } catch (IllegalArgumentException e2) {
            Log.e(str, this.f6983R + "Failed to capture a still picture, IllegalArgument" + e2, new Object[0]);
            z4.c0(257);
        } catch (IllegalStateException e4) {
            Log.e(str, this.f6983R + "Failed to capture burst, IllegalState" + e4, new Object[0]);
            z4.c0(256);
        }
    }
}
