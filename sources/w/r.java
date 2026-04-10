package w;

import java.io.IOException;
import java.util.ArrayList;
import m.C2932d;
import p.C3129g;
import x.AbstractC3610b;
import z.C3731a;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AbstractC3610b.a f29809a = AbstractC3610b.a.a("k");

    public static ArrayList a(AbstractC3610b abstractC3610b, C2932d c2932d, float f10, H h10) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (abstractC3610b.j() == AbstractC3610b.EnumC0443b.f29978f) {
            c2932d.a("Lottie doesn't support expressions.");
            return arrayList;
        }
        abstractC3610b.b();
        while (abstractC3610b.e()) {
            if (abstractC3610b.l(f29809a) != 0) {
                abstractC3610b.n();
            } else if (abstractC3610b.j() == AbstractC3610b.EnumC0443b.f29976a) {
                abstractC3610b.a();
                if (abstractC3610b.j() == AbstractC3610b.EnumC0443b.f29979g) {
                    arrayList.add(q.a(abstractC3610b, c2932d, f10, h10, false));
                } else {
                    while (abstractC3610b.e()) {
                        arrayList.add(q.a(abstractC3610b, c2932d, f10, h10, true));
                    }
                }
                abstractC3610b.c();
            } else {
                arrayList.add(q.a(abstractC3610b, c2932d, f10, h10, false));
            }
        }
        abstractC3610b.d();
        b(arrayList);
        return arrayList;
    }

    public static void b(ArrayList arrayList) {
        int i10;
        T t10;
        int size = arrayList.size();
        int i11 = 0;
        while (true) {
            i10 = size - 1;
            if (i11 >= i10) {
                break;
            }
            C3731a c3731a = (C3731a) arrayList.get(i11);
            i11++;
            C3731a c3731a2 = (C3731a) arrayList.get(i11);
            c3731a.f30540f = Float.valueOf(c3731a2.e);
            if (c3731a.f30539c == 0 && (t10 = c3731a2.b) != 0) {
                c3731a.f30539c = t10;
                if (c3731a instanceof C3129g) {
                    ((C3129g) c3731a).d();
                }
            }
        }
        C3731a c3731a3 = (C3731a) arrayList.get(i10);
        if ((c3731a3.b == 0 || c3731a3.f30539c == 0) && arrayList.size() > 1) {
            arrayList.remove(c3731a3);
        }
    }
}
