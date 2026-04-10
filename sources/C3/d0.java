package C3;

import android.util.Log;
import androidx.annotation.NonNull;
import b0.U0;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.module.BaseModule;
import e6.C2259c;
import java.lang.ref.WeakReference;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class d0 extends B3.j<BaseModule> {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final boolean f1445m = Log.isLoggable("ProParamWBASD", 3);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f1446n;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1447g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte[] f1448h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Integer f1450j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final WeakReference<R3.e> f1452l;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final byte[] f1449i = new byte[0];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final U0 f1451k = (U0) Z.a.a().v(U0.class);

    static {
        int iS0 = U0.f11229c;
        if (iS0 <= 0) {
            iS0 = C3593b.C0436b.f29857a.e.s0();
        }
        f1446n = iS0;
    }

    public d0(R3.d dVar) {
        this.f1452l = new WeakReference<>(dVar);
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
        U0 u02 = this.f1451k;
        if (u02.f11234a) {
            if (f1445m) {
                com.android.camera.log.Log.d("ProParamWBASD", "auto mWBValue:" + this.f1450j, new Object[0]);
            }
            if (this.f1450j.intValue() > 0 && this.f1450j != Integer.valueOf(u02.b)) {
                u02.b = this.f1450j.intValue();
            }
            i10 = 14;
        } else {
            i10 = -1;
        }
        this.f1447g = i10;
    }

    @Override // B3.d
    public final void b() {
        int i10;
        R3.e eVar = this.f1452l.get();
        if (eVar == null || (i10 = this.f1447g) != 14) {
            return;
        }
        eVar.n(i10, this.f1450j.intValue());
    }

    @Override // B3.d
    public final boolean c() {
        return this.f1067a.getCameraManager().D() != 3;
    }

    @Override // B3.d
    public final int d() {
        return 1000;
    }

    @Override // B3.d
    @NonNull
    @JacocoForceIgnore
    public final String f() {
        return "ProParamWBASD";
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
        n(d6.I.f20756U.a());
    }

    @Override // B3.j
    public final void s() {
        byte[] bArr = (byte[]) r(0, this.f1449i);
        this.f1448h = bArr;
        if (C2259c.a(bArr) == null) {
            this.f1450j = 0;
            return;
        }
        int i10 = C2259c.a(this.f1448h).d;
        int i11 = f1446n;
        this.f1450j = Integer.valueOf((i10 / i11) * i11);
    }
}
