package U1;

import A.C0644w3;
import A3.C0742y;
import android.util.SparseArray;
import android.view.View;
import com.android.camera.log.Log;
import com.android.camera.module.L;
import java.util.Optional;
import s0.C3290b;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray<Optional<g>> f8746a;

    public c() {
        SparseArray<Optional<g>> sparseArray = new SparseArray<>();
        this.f8746a = sparseArray;
        sparseArray.put(1, Optional.of(new n()));
        sparseArray.put(5, Optional.of(new r()));
        sparseArray.put(163, Optional.of(new u()));
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        if (C3593b.T()) {
            sparseArray.put(2, Optional.of(new o()));
            sparseArray.put(3, Optional.of(new s()));
        }
        if (C3594c.c()) {
            sparseArray.put(8, Optional.of(new v()));
            sparseArray.put(160, Optional.of(new d()));
            sparseArray.put(161, Optional.of(new p()));
        }
        if (c3593b.O0() && C3594c.d()) {
            sparseArray.put(4, Optional.of(new w()));
            sparseArray.put(162, Optional.of(new i()));
            sparseArray.put(6, Optional.of(new t()));
            sparseArray.put(7, Optional.of(new q()));
        }
    }

    @Override // U1.g
    public final void initView(View view) {
        if (view == null) {
            return;
        }
        int i10 = 0;
        while (true) {
            SparseArray<Optional<g>> sparseArray = this.f8746a;
            if (i10 >= sparseArray.size()) {
                return;
            }
            sparseArray.get(sparseArray.keyAt(i10)).ifPresent(new Nc.j(view, 1));
            i10++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0059  */
    @Override // U1.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateLayout() {
        int i10;
        if (C3290b.U() && L.j()) {
            i10 = 3;
        } else if (C3290b.N() && L.j()) {
            i10 = 6;
        } else if (C3290b.P() && L.j()) {
            i10 = 7;
        } else if (C3290b.L() && L.j()) {
            i10 = 161;
        } else if (C3290b.S() && L.j()) {
            i10 = 5;
        } else if (C3290b.Y()) {
            i10 = 163;
        } else if (!C3290b.b0()) {
            i10 = C3290b.U() ? 2 : C3290b.N() ? 4 : C3290b.P() ? 162 : C3290b.Z() ? 8 : C3290b.L() ? 160 : 1;
        }
        Log.d("BottomTipsLayoutManager", C0644w3.i("getCurrentBottomTipsLayout layoutMode: ", i10), new Object[0]);
        this.f8746a.get(i10, Optional.of(new n())).ifPresent(new C0742y(20));
    }
}
