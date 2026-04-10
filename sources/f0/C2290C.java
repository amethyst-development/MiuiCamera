package f0;

import P5.C0996g;
import P5.C0998h;
import b0.B0;
import com.android.camera.jacoco.JacocoForceIgnore;
import java.util.ArrayList;
import w7.C3593b;

/* JADX INFO: renamed from: f0.C, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2290C extends B0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f21750f;

    public C2290C(s0 s0Var) {
        super(null);
        this.mParentDataItem = s0Var;
    }

    @JacocoForceIgnore
    public static boolean m(int i10, int i11, C0996g c0996g) {
        boolean zN1 = C0998h.n1(com.android.camera.data.data.o.v(173, c0996g), c0996g);
        if (i10 == 164 || i10 == 180 || i10 == 191 || i10 == 227 || i10 == 166 || i10 == 167 || i10 == 224 || i10 == 225 || com.android.camera.data.data.v.e0()) {
            return false;
        }
        if (i10 == 169) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.r0() && i11 == 0) {
                return false;
            }
        }
        boolean z7 = C3593b.f29847h;
        C3593b.C0436b.f29857a.H();
        if (i10 == 173 && !zN1) {
            return false;
        }
        if (i10 == 214 && C0998h.H3(c0996g)) {
            return false;
        }
        return (i10 == 162 && com.android.camera.data.data.v.T() && C0998h.H3(c0996g)) ? false : true;
    }

    @Override // b0.B0
    public final ArrayList i(int i10, int i11, C0996g c0996g) {
        this.f21750f = m(i10, i11, c0996g);
        return super.i(i10, i11, c0996g);
    }

    /* JADX DEBUG: Method merged with bridge method: c(Ljava/lang/Object;)V */
    @Override // b0.B0, com.android.camera.data.data.p
    /* JADX INFO: renamed from: j */
    public final void c(com.android.camera.data.data.t tVar) {
        i(tVar.f12821a, tVar.b, tVar.f12822c);
    }
}
