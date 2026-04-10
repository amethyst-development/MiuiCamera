package C3;

import P5.C0996g;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureResult;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.VideoModule;
import d6.C2215h;

/* JADX INFO: loaded from: classes2.dex */
public final class x0 extends B3.l<byte[], VideoModule> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1631h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1632i = 2560;

    @Override // B3.d
    public final void a() {
        byte[] bArrU = u(null);
        if (bArrU != null) {
            ((VideoModule) this.f1067a).holdTag(bArrU);
        }
    }

    @Override // B3.d
    @JacocoForceIgnore
    public final void b() {
    }

    @Override // B3.d
    public final boolean c() {
        return true;
    }

    @Override // B3.d
    public final int d() {
        return 0;
    }

    @Override // B3.d
    @NonNull
    @JacocoForceIgnore
    public final String f() {
        return "VideoExif";
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0059  */
    @Override // B3.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g() {
        boolean z4;
        C0996g c0996g = this.b;
        int iIntValue = 0;
        if (c0996g == null) {
            z4 = false;
        } else {
            if (c0996g.f7247a1 == null) {
                d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.b4;
                if (c0996g.B0(j10.b())) {
                    Integer num = (Integer) d6.K.g(c0996g.d, j10, d6.K.f20871a);
                    c0996g.f7247a1 = Boolean.valueOf((num == null || (num.intValue() & 255) == 0) ? false : true);
                    Log.w("CameraCapabilities", "isSupportVideo3AExifInfo: mSupportVideo3AExif = " + c0996g.f7247a1, new Object[0]);
                } else {
                    c0996g.f7247a1 = Boolean.FALSE;
                }
            }
            if (c0996g.f7247a1.booleanValue()) {
                z4 = true;
            }
        }
        this.f1631h = z4;
        C0996g c0996g2 = this.b;
        if (c0996g2 != null) {
            if (c0996g2.f7254b1 == null) {
                d6.J<CameraCharacteristics.Key<Integer>> j11 = C2215h.b4;
                if (c0996g2.B0(j11.b())) {
                    Integer num2 = (Integer) d6.K.g(c0996g2.d, j11, d6.K.f20871a);
                    if (num2 != null) {
                        c0996g2.f7254b1 = Integer.valueOf(num2.intValue() >> 8);
                    }
                    Log.w("CameraCapabilities", "getVideo3AExifInfoCount: mVideo3AExifCount = " + c0996g2.f7254b1, new Object[0]);
                }
                if (c0996g2.f7254b1 == null) {
                    c0996g2.f7254b1 = 0;
                }
            }
            iIntValue = c0996g2.f7254b1.intValue();
        }
        this.f1632i = iIntValue;
        return true;
    }

    @Override // B3.d
    public final boolean h() {
        return false;
    }

    @Override // B3.d
    public final void j(CaptureResult captureResult) {
        byte[] bArr;
        if (this.f1631h && ((VideoModule) this.f1067a).isRecording() && (bArr = (byte[]) d6.K.j(captureResult, d6.I.f20810k0, 47806)) != null) {
            ((VideoModule) this.f1067a).record3AExifInfo(bArr, this.f1632i);
        }
    }

    @Override // B3.l
    @NonNull
    public final CaptureResult.Key<byte[]> t() {
        return d6.I.f20806j0.a();
    }
}
