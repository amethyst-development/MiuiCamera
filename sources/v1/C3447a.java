package v1;

import V1.C1055f;
import android.util.SparseArray;
import c1.AbstractC1414c;
import c1.j;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import java.util.ArrayList;
import java.util.List;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: renamed from: v1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3447a extends AbstractC1414c {

    /* JADX INFO: renamed from: v1.a$a, reason: collision with other inner class name */
    public class C0413a implements j {
        @Override // c1.j
        public final boolean a() {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            return C3594c.d();
        }

        @Override // c1.j
        public final boolean e() {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            return C3594c.d();
        }

        @Override // c1.j
        public final int g() {
            return j.f11619a;
        }
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList a() {
        return new ArrayList();
    }

    @Override // c1.AbstractC1414c, c1.l
    public final C1055f c() {
        return null;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final SparseArray<List<Integer>> d() {
        super.d();
        m(22, 65525);
        return this.b;
    }

    @Override // c1.AbstractC1414c, c1.l
    @JacocoIgnore(ignore = false, key = "isSupportSplitInner", type = 0)
    public final j f() {
        if (this.f11613h == null) {
            this.f11613h = new C0413a();
        }
        return this.f11613h;
    }

    @Override // c1.k
    @JacocoForceIgnore
    public final int getModuleId() {
        return 254;
    }

    @Override // c1.AbstractC1414c, c1.l
    @JacocoIgnore(ignore = false, key = "isSupportSplitInner", type = 0)
    public final ArrayList k() {
        return new ArrayList();
    }
}
