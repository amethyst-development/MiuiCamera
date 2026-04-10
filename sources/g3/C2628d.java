package g3;

import A3.U;
import P5.C0998h;
import Wb.g;
import a2.y;
import android.util.Range;
import com.android.camera.data.data.h;
import com.android.camera.data.data.j;
import com.android.camera.data.data.o;
import com.android.camera.log.Log;
import com.google.common.primitives.Floats;
import f0.k0;
import java.util.ArrayList;
import w7.C3593b;

/* JADX INFO: renamed from: g3.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2628d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f22208a;

    public final void a(int i10) {
        ArrayList arrayList;
        boolean z4 = i10 == 188;
        boolean zY0 = h.y0(i10);
        y.a aVar = new y.a();
        y.g(i10, aVar, false, false);
        new ArrayList();
        if (aVar.f10698a == 1) {
            if (j.X()) {
                boolean z7 = C3593b.f29847h;
                if (!C3593b.C0436b.f29857a.e.e4() && C0998h.p2()) {
                    this.f22208a.addAll(Floats.asList(C0998h.B(F3.f.T().P())));
                    return;
                }
            }
            boolean z10 = C3593b.f29847h;
            C3593b.C0436b.f29857a.e.getClass();
            if (aVar.d) {
                arrayList = h.R(z4, zY0, g.b);
            } else {
                arrayList = new ArrayList();
                for (float f10 : h.N(i10, false)) {
                    arrayList.add(Float.valueOf(f10));
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Range range = (Range) a4.c.impl().map(new U(8)).orElse(L5.b.f4757a);
            k0 k0Var = (k0) Z.a.i().v(k0.class);
            String strK = o.k();
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                Float f11 = (Float) arrayList.get(i11);
                float fFloatValue = f11.floatValue();
                if (range.contains(f11)) {
                    if (k0Var.n(i10) && Z.a.f().I() && fFloatValue == 1.0f) {
                        float fK = k0Var.k(strK);
                        if (fK != 1.0f) {
                            fFloatValue = fK;
                        }
                    }
                    arrayList2.add(Float.valueOf(fFloatValue));
                }
            }
            if (!arrayList2.contains(range.getUpper()) && aVar.d) {
                arrayList2.add((Float) range.getUpper());
            }
            Log.d("InputDeviceManager", "updateZoomSegment: moduleIndex: " + i10 + ", zoomSeg" + arrayList2, new Object[0]);
            this.f22208a = arrayList2;
        }
    }
}
