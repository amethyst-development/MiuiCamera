package K4;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends Ib.a {
    @Override // Ib.f
    public final String a() {
        return "key_settings";
    }

    @Override // Ib.a
    public final void d(Ib.g params) {
        int i10;
        kotlin.jvm.internal.l.f(params, "params");
        for (Map.Entry entry : u.f4248c.entrySet()) {
            params.a(((e) entry.getValue()).f4231c.invoke(), ((e) entry.getValue()).b);
        }
        e0.p pVar = (e0.p) Z.a.f().v(e0.p.class);
        kotlin.jvm.internal.l.c(pVar);
        int[] iArrP = pVar.p();
        int i11 = 0;
        int i12 = 0;
        while (true) {
            i10 = -1;
            if (i12 >= iArrP.length) {
                i12 = -1;
                break;
            } else if (iArrP[i12] == 254) {
                break;
            } else {
                i12++;
            }
        }
        params.a(Integer.valueOf((int) Math.max(i12, 0.0d)), "attr_common_mode_count_after_edit");
        int length = pVar.p().length;
        int[] iArrP2 = pVar.p();
        while (true) {
            if (i11 >= iArrP2.length) {
                break;
            }
            if (iArrP2[i11] == 254) {
                i10 = i11;
                break;
            }
            i11++;
        }
        params.a(Integer.valueOf((length - i10) - 1), "attr_more_mode_count_after_edit");
    }
}
