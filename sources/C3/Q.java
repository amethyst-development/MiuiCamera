package C3;

import P5.C0996g;
import android.hardware.camera2.CaptureResult;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.LogC;
import com.android.camera.module.Camera2Module;
import java.lang.ref.WeakReference;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class Q extends B3.j<Camera2Module> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Integer f1387g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Integer f1388h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Long f1389i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Integer f1390j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public short f1391k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f1392l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f1393m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1394n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Integer f1395o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public WeakReference<Ka.f> f1396p;

    @Override // B3.d
    public final void a() {
        Ka.f fVar = this.f1396p.get();
        if (fVar.a()) {
            Ka.e eVar = new Ka.e();
            Integer num = this.f1387g;
            eVar.f4290a = num == null ? 0 : num.intValue();
            Integer num2 = this.f1388h;
            eVar.b = num2 == null ? 0 : num2.intValue();
            Long l8 = this.f1389i;
            long jLongValue = l8 == null ? 0L : l8.longValue();
            eVar.f4291c = jLongValue;
            eVar.d = fVar.e();
            eVar.e = fVar.d();
            boolean z4 = C3593b.f29847h;
            if (!C3593b.C0436b.f29857a.v0() || jLongValue == 0) {
                eVar.f4292f = this.f1390j.intValue();
            } else {
                int iC = fVar.c(jLongValue);
                LogC.v("CircularLivePhotoResultMultipleASD", "acceptResult, timestamp: " + jLongValue + ", detectFrameShake: " + iC, new Object[0]);
                eVar.f4292f = iC;
            }
            eVar.f4293g = this.f1391k;
            eVar.f4294h = this.f1392l;
            eVar.f4295i = this.f1393m;
            eVar.f4296j = this.f1394n;
            Integer num3 = this.f1395o;
            if (num3 != null && (num3.intValue() & 32) != 0) {
                eVar.f4292f = 0;
            }
            fVar.f(eVar);
        }
    }

    @Override // B3.d
    public final void b() {
    }

    @Override // B3.d
    public final boolean c() {
        Ka.f fVar = this.f1396p.get();
        if (fVar == null) {
            return false;
        }
        return fVar.a();
    }

    @Override // B3.d
    public final int d() {
        return 30;
    }

    @Override // B3.d
    @NonNull
    @JacocoForceIgnore
    public final String f() {
        return "CircularLivePhotoResultMultipleASD";
    }

    @Override // B3.d
    public final boolean g() {
        C0996g c0996g = this.b;
        if (c0996g == null || !c0996g.B0(d6.I.f20857w2.b())) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.v0();
        }
        boolean z7 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.w0() || C3593b.x0();
    }

    @Override // B3.d
    public final boolean h() {
        return false;
    }

    @Override // B3.j
    public final void q() {
        n(CaptureResult.CONTROL_AE_STATE);
        n(CaptureResult.CONTROL_AWB_STATE);
        n(CaptureResult.SENSOR_TIMESTAMP);
        n(d6.I.f20857w2.a());
        n(d6.I.f20774a.a());
        n(CaptureResult.LENS_APERTURE);
        n(CaptureResult.SENSOR_EXPOSURE_TIME);
        n(CaptureResult.SENSOR_SENSITIVITY);
        n(CaptureResult.CONTROL_POST_RAW_SENSITIVITY_BOOST);
        n(d6.I.f20776a1.a());
    }

    @Override // B3.j
    public final void s() {
        this.f1387g = (Integer) r(0, null);
        this.f1388h = (Integer) r(1, null);
        this.f1389i = (Long) r(2, null);
        this.f1390j = (Integer) r(3, 0);
        Float fValueOf = Float.valueOf(0.0f);
        this.f1391k = (short) Math.round(((Float) r(4, fValueOf)).floatValue());
        this.f1392l = ((Float) r(5, fValueOf)).floatValue();
        this.f1393m = ((Long) r(6, 0L)).longValue();
        Integer num = (Integer) r(7, 0);
        Integer num2 = (Integer) r(8, 0);
        int iIntValue = num != null ? num.intValue() : 0;
        if (num2 != null && num2.intValue() > 100) {
            iIntValue = (num2.intValue() * num.intValue()) / 100;
        }
        this.f1394n = Hg.g.n(iIntValue);
        this.f1395o = (Integer) r(9, null);
    }
}
