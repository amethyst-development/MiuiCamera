package C3;

import A3.C0684g;
import android.hardware.camera2.CaptureResult;
import androidx.annotation.NonNull;
import b0.C1302i;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.BaseModule;
import f0.C2308j;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class i0 extends B3.j<BaseModule> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1498h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final BaseModule f1501k;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1497g = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C1302i f1499i = (C1302i) Z.a.a().v(C1302i.class);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C2308j f1500j = (C2308j) Z.a.i().v(C2308j.class);

    public interface a {
        void onSATMasterIdChanged(int i10);
    }

    public i0(BaseModule baseModule) {
        this.f1501k = baseModule;
    }

    @Override // B3.d
    public final void a() {
    }

    @Override // B3.d
    public final void b() {
        int i10;
        if (o()) {
            Log.d("SATMasterCameraId", "onPreviewMetaDataUpdate satMasterCameraId = " + this.f1498h, new Object[0]);
            int i11 = this.f1498h;
            this.f1497g = i11;
            BaseModule baseModule = this.f1501k;
            if (baseModule != null) {
                baseModule.onSATMasterIdChanged(i11);
            }
        } else {
            int i12 = this.f1497g;
            C2308j c2308j = this.f1500j;
            if (i12 != c2308j.f21883r) {
                c2308j.m(i12);
                W3.a.impl().ifPresent(new A.B(17));
            } else if (c2308j.f21862g0) {
                c2308j.m(i12);
                if (this.f1497g == 2) {
                    W3.a.impl().ifPresent(new A.C(14));
                } else {
                    W3.a.impl().ifPresent(new C0684g(17));
                }
            }
        }
        C1302i c1302i = this.f1499i;
        if (c1302i == null || (i10 = this.f1497g) == c1302i.f11289a) {
            return;
        }
        c1302i.f11289a = i10;
    }

    @Override // B3.d
    public final boolean c() {
        return true;
    }

    @Override // B3.d
    public final int d() {
        return 30;
    }

    @Override // B3.d
    @NonNull
    @JacocoForceIgnore
    public final String f() {
        return "SATMasterCameraId";
    }

    @Override // B3.d
    public final boolean g() {
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.a1();
    }

    @Override // B3.d
    public final boolean h() {
        return true;
    }

    @Override // B3.d
    public final void j(CaptureResult captureResult) {
        this.f1498h = P5.L.d(captureResult);
    }

    @Override // B3.j
    public final boolean o() {
        return this.f1497g != this.f1498h;
    }

    @Override // B3.j
    public final void q() {
        n(d6.I.f20702C0.a());
        n(d6.I.f20698B0.a());
    }

    @Override // B3.j
    public final void s() {
    }
}
