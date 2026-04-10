package C3;

import A.T0;
import P5.C0998h;
import V3.c1;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.module.BaseModule;
import com.google.common.primitives.UnsignedBytes;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public final class M extends B3.j<BaseModule> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[] f1377g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1378h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f1379i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1380j = 3;

    @Override // B3.d
    public final void a() {
        if (C3594c.f29863i && !this.f1378h) {
            this.f1377g = null;
        }
        int[] iArr = this.f1377g;
        if (iArr != null) {
            this.f1380j = iArr.length / 256;
            for (int i10 = 0; i10 < 256; i10++) {
                this.f1379i[i10] = this.f1377g[C3594c.f29863i ? i10 : this.f1380j * i10];
            }
        }
    }

    @Override // B3.d
    public final void b() {
        if (this.f1377g != null) {
            c1.impl().ifPresent(new T0(this, 3));
        }
    }

    @Override // B3.d
    public final boolean c() {
        return true;
    }

    @Override // B3.d
    public final int d() {
        return 100;
    }

    @Override // B3.d
    @NonNull
    @JacocoForceIgnore
    public final String f() {
        return "HistogramSimpleASD";
    }

    @Override // B3.d
    public final boolean g() {
        if (this.f1067a.getModuleIndex() != 167 && this.f1067a.getModuleIndex() != 180 && this.f1067a.getModuleIndex() != 164) {
            return false;
        }
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.t1() || !C0998h.X1(this.b)) {
            return false;
        }
        this.f1379i = new int[256];
        return true;
    }

    @Override // B3.d
    public final boolean h() {
        return true;
    }

    @Override // B3.j
    public final void q() {
        n(d6.I.f20765X.a());
        n(d6.I.f20845t0.a());
    }

    @Override // B3.j
    public final void s() {
        this.f1377g = (int[]) r(0, null);
        this.f1378h = ((Byte) r(1, Byte.valueOf(UnsignedBytes.MAX_POWER_OF_TWO))).byteValue() == 1;
    }
}
