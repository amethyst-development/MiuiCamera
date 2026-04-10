package a0;

import android.util.SparseArray;
import androidx.collection.SimpleArrayMap;
import b0.W0;
import com.android.camera.data.data.c;
import e0.q;
import f0.s0;
import j0.C2784a;
import s0.C3294f;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: renamed from: a0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1155a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SparseArray<SimpleArrayMap> f10662a;

    public final int a(int i10, int i11, s0 s0Var) {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (!C3594c.c()) {
            return -1;
        }
        int i12 = i10 & 255;
        q.a aVar = q.f21562y;
        boolean z7 = ((i10 & 16384) >> 14) == 1;
        int i13 = s0Var.f21939I;
        if (z7 == (((i13 & 16384) >> 14) == 1)) {
            return -1;
        }
        int iC = (C3294f.t() || C3294f.w()) ? Z.a.f().C(i12, i11, 1, false) : Z.a.f().C(i12, i11, 0, true);
        if (i10 == iC || i13 == i10) {
            return -1;
        }
        return iC;
    }

    public final void b(int i10, int i11, s0 s0Var) {
        SimpleArrayMap<String, Object> simpleArrayMap;
        SparseArray<SimpleArrayMap> sparseArray = this.f10662a;
        if (sparseArray == null) {
            this.f10662a = new SparseArray<>();
            simpleArrayMap = null;
        } else {
            simpleArrayMap = sparseArray.get(i11);
        }
        if (simpleArrayMap == null) {
            simpleArrayMap = new SimpleArrayMap<>();
            this.f10662a.put(i11, simpleArrayMap);
        }
        synchronized (s0Var.f8514a) {
            s0Var.b = simpleArrayMap;
        }
        s0Var.f21939I = i11;
    }

    public final void c(int i10, W0 w02, int i11, c[] cVarArr) {
        q.a aVar = q.f21562y;
        W0 w0B = ((C2784a.C0314a) Z.a.h()).b((i10 & 4096) >> 12);
        int i12 = i10 & 255;
        w02.f();
        boolean z4 = ((i11 & 16384) >> 14) == 1;
        for (c cVar : cVarArr) {
            String key = cVar.getKey(i12);
            w02.q(key, w0B.l(z4 ? c.removeExternalScreen(key) : c.getKey4ExternalScreen(key), cVar.getDefaultValue(i12)));
        }
        w02.b();
    }
}
