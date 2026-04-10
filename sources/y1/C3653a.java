package y1;

import android.util.SparseArray;
import c1.AbstractC1414c;
import c1.j;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import java.util.List;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: renamed from: y1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3653a extends AbstractC1414c {

    /* JADX INFO: renamed from: y1.a$a, reason: collision with other inner class name */
    public class C0450a implements j {
        @Override // c1.j
        @JacocoIgnore(ignore = false, key = "isFoldingPhone", type = 0)
        public final boolean a() {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            return C3594c.d();
        }

        @Override // c1.j
        @JacocoIgnore(ignore = false, key = "isFoldingPhone", type = 0)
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
    public final SparseArray<List<Integer>> d() {
        super.d();
        m(6, 16777208);
        return this.b;
    }

    @Override // c1.AbstractC1414c, c1.l
    @JacocoIgnore(ignore = false, key = "isSupportSplitInner", type = 0)
    public final j f() {
        if (this.f11613h == null) {
            this.f11613h = new C0450a();
        }
        return this.f11613h;
    }

    @Override // c1.k
    @JacocoForceIgnore
    public final int getModuleId() {
        return FragmentTopAlert.FRAGMENT_INFO;
    }
}
