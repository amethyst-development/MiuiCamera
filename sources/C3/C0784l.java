package C3;

import android.hardware.camera2.CaptureResult;
import android.util.Log;
import androidx.annotation.NonNull;
import b0.C1311m0;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.module.BaseModule;
import com.android.camera.module.LongExposureModule;
import f0.C2308j;
import java.lang.ref.WeakReference;
import w7.C3593b;

/* JADX INFO: renamed from: C3.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0784l extends B3.j<BaseModule> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final boolean f1521l = Log.isLoggable("ApertureAutoUpdateAsd", 3);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1522g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Float f1523h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Float f1524i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final WeakReference<P.e> f1525j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C2308j f1526k;

    public C0784l(P.f fVar) {
        this.f1525j = new WeakReference<>(fVar);
        C2308j c2308j = (C2308j) Z.a.i().v(C2308j.class);
        if (c2308j.f21860f0) {
            this.f1526k = (C2308j) Z.a.a().v(C1311m0.class);
        } else {
            this.f1526k = c2308j;
        }
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.A() == 2) {
            this.f1524i = Float.valueOf(1.42f);
        }
    }

    @Override // B3.d
    public final void a() {
        int i10;
        BaseModule baseModule = this.f1067a;
        if (baseModule != null) {
            baseModule.getModuleIndex();
        } else {
            e0.q qVarF = Z.a.f();
            qVarF.B(qVarF.f21573r);
        }
        C2308j c2308j = this.f1526k;
        if (c2308j.f21876n0) {
            if (f1521l) {
                com.android.camera.log.Log.d("ApertureAutoUpdateAsd", "auto aperture:" + this.f1523h, new Object[0]);
            }
            Float f10 = this.f1523h;
            this.f1524i = f10;
            if (f10 != c2308j.s()) {
                c2308j.f21880p0 = this.f1523h;
            }
            i10 = 13;
        } else {
            i10 = -1;
        }
        this.f1522g = i10;
    }

    @Override // B3.d
    public final void b() {
        int i10;
        P.e eVar = this.f1525j.get();
        if (eVar == null || (i10 = this.f1522g) != 13) {
            return;
        }
        eVar.n(this.f1523h.floatValue(), i10);
    }

    @Override // B3.d
    public final boolean c() {
        return this.f1067a.getCameraManager().D() != 3;
    }

    @Override // B3.d
    public final int d() {
        return LongExposureModule.NEXT_UPDATE_DELAY;
    }

    @Override // B3.d
    @NonNull
    @JacocoForceIgnore
    public final String f() {
        return "ApertureAutoUpdateAsd";
    }

    @Override // B3.d
    public final boolean g() {
        return true;
    }

    @Override // B3.d
    public final boolean h() {
        return true;
    }

    @Override // B3.j
    public final void q() {
        n(CaptureResult.LENS_APERTURE);
    }

    @Override // B3.j
    public final void s() {
        this.f1523h = (Float) r(0, this.f1524i);
    }
}
