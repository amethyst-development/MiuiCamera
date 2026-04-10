package C3;

import android.util.Log;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.module.BaseModule;
import com.android.camera.module.LongExposureModule;
import f0.C2308j;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: C3.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0785m extends B3.j<BaseModule> {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final boolean f1528o = Log.isLoggable("ApertureMultipleASD", 3);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1529g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Float f1530h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Float f1531i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1532j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Byte f1533k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public WeakReference<a> f1534l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public C2308j f1535m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f1536n;

    /* JADX INFO: renamed from: C3.m$a */
    public interface a {
        void m(int i10, boolean z4);
    }

    @Override // B3.d
    public final void a() {
        int iB;
        BaseModule baseModule = this.f1067a;
        if (baseModule != null) {
            iB = baseModule.getModuleIndex();
        } else {
            e0.q qVarF = Z.a.f();
            iB = qVarF.B(qVarF.f21573r);
        }
        boolean z4 = false;
        if (f1528o) {
            StringBuilder sbJ = A.N.j("ApertureMultipleASD", "<back facing>aecLux:" + this.f1530h + ",low_light_value:330.0", new Object[0], "<back facing> DarkScenereMindFlag :");
            sbJ.append(this.f1533k);
            com.android.camera.log.Log.d("ApertureMultipleASD", sbJ.toString(), new Object[0]);
        }
        C2308j c2308j = this.f1535m;
        int i10 = 12;
        if (c2308j.C() && this.f1530h.floatValue() >= 330.0f && c2308j.getComponentValue(iB).equals(this.f1536n)) {
            if (this.f1530h.floatValue() >= 330.0f && this.f1530h.floatValue() - this.f1531i.floatValue() > 50.0f) {
                z4 = true;
            }
            this.f1532j = z4;
            this.f1531i = this.f1530h;
        } else {
            int i11 = c2308j.f21870k0;
            if ((i11 == 2 || i11 == 3) && !c2308j.f21878o0 && !c2308j.f21876n0 && this.f1533k.byteValue() == 1) {
                if (this.f1530h.floatValue() >= 330.0f && this.f1530h.floatValue() - this.f1531i.floatValue() > 50.0f) {
                    z4 = true;
                }
                this.f1532j = z4;
                this.f1531i = this.f1530h;
            } else {
                i10 = -1;
            }
        }
        this.f1529g = i10;
    }

    @Override // B3.d
    public final void b() {
        int i10;
        a aVar = this.f1534l.get();
        if (aVar == null || (i10 = this.f1529g) != 12) {
            return;
        }
        aVar.m(i10, this.f1532j);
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
        return "ApertureMultipleASD";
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
        n(d6.I.L.a());
        n(d6.I.f20823n2.a());
    }

    @Override // B3.j
    public final void s() {
        this.f1530h = (Float) r(0, this.f1531i);
        this.f1533k = (Byte) r(1, (byte) 0);
    }
}
