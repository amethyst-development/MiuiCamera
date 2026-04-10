package Ya;

import A.C0581k;
import A.C0586l;
import A.C0594m2;
import A.C0598n1;
import A3.C0671c2;
import V1.C1055f;
import android.content.Context;
import android.util.SparseArray;
import androidx.core.view.GravityCompat;
import c1.AbstractC1414c;
import c1.j;
import c4.i;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import j6.C2802g;
import java.util.ArrayList;
import java.util.List;
import r2.g;
import r2.h;
import w7.C3593b;

/* JADX INFO: loaded from: classes5.dex */
public final class e extends AbstractC1414c {

    public class a implements j {
        @Override // c1.j
        public final int g() {
            return 0;
        }
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        if (((Boolean) this.f11610c.f11622f.get()).booleanValue()) {
            this.d.getClass();
            g.a flashItemBuilder = TopConfigItemUtil.INSTANCE.getFlashItemBuilder();
            C0594m2.o(flashItemBuilder, flashItemBuilder, arrayList);
        }
        if (((Boolean) T3.a.impl().map(new C0581k(8)).orElse(Boolean.FALSE)).booleanValue()) {
            arrayList.add(this.d.a());
        }
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.g4() && (!C2802g.e() || !C0671c2.j().isEmpty())) {
            g.a aVar = new g.a();
            aVar.b = GravityCompat.END;
            aVar.f27827a = 163;
            aVar.f27828c = new g.c() { // from class: Ya.c
                @Override // r2.g.c
                public final h updateResource(int i10) {
                    e eVar = this.f10296a;
                    eVar.getClass();
                    int[] iArr = new int[2];
                    String[] strArr = new String[2];
                    int i11 = i10 == 182 ? 0 : 8;
                    c4.j jVar = i.f11670a;
                    int iG = jVar.g();
                    int iIntValue = ((Integer) T3.a.impl().map(new C0586l(7)).map(new C0598n1(10)).orElse(Integer.valueOf(jVar.g()))).intValue();
                    boolean zP = C0671c2.p();
                    StringBuilder sb2 = new StringBuilder();
                    int i12 = Sa.h.accessibility_privacy_watermark;
                    Context context = eVar.f11609a;
                    sb2.append(context.getString(i12));
                    sb2.append(", ");
                    sb2.append(context.getString(C0671c2.p() ? Sa.h.accessibility_open : Sa.h.accessibility_closed));
                    String string = sb2.toString();
                    h hVar = new h();
                    hVar.f27833a = iG;
                    hVar.d = iIntValue;
                    hVar.e = 0;
                    hVar.f27835f = 0;
                    hVar.f27836g = string;
                    hVar.f27837h = zP;
                    hVar.f27838i = true;
                    hVar.f27839j = i11;
                    hVar.f27840k = null;
                    hVar.f27841l = false;
                    hVar.f27842m = true;
                    hVar.f27843n = true;
                    hVar.b = iArr;
                    hVar.f27834c = strArr;
                    return hVar;
                }
            };
            aVar.e = new d(0);
            androidx.constraintlayout.core.a.h(aVar, arrayList);
        }
        this.d.getClass();
        g.a backItemBuilder = TopBarUtils.getBackItemBuilder();
        backItemBuilder.getClass();
        androidx.constraintlayout.core.a.h(backItemBuilder, arrayList);
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final C1055f c() {
        return new C1055f(this.f11612g.q(-1), this.f11612g.f(), this.f11612g.g(192));
    }

    @Override // c1.AbstractC1414c, c1.l
    public final SparseArray<List<Integer>> d() {
        super.d();
        m(20, 1048560);
        return this.b;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final j f() {
        if (this.f11613h == null) {
            this.f11613h = new a();
        }
        return this.f11613h;
    }

    @Override // c1.k
    @JacocoForceIgnore
    public final int getModuleId() {
        return 182;
    }
}
