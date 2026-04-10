package P4;

import Ib.g;
import Ib.i;
import com.android.camera.data.data.h;
import f0.e0;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.l;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public final class c {
    public static final void a(int i10, String str, boolean z4) {
        b(str, z4, i10, h.J(i10));
    }

    public static final void b(String str, boolean z4, int i10, float f10) {
        int length;
        if (i10 == 224 && !C3294f.t()) {
            Object objV = Z.a.i().v(e0.class);
            l.c(objV);
            e0 e0Var = (e0) objV;
            float[] fArr = e0Var.d;
            if (fArr != null && (length = fArr.length) >= 6) {
                int i11 = 4;
                while (true) {
                    if (i11 > length - 2) {
                        f10 = e0Var.h(f10, length - 5);
                        break;
                    } else {
                        if (f10 < e0Var.d[i11]) {
                            f10 = e0Var.h(f10, i11 - 3);
                            break;
                        }
                        i11 += 2;
                    }
                }
            }
        }
        i iVar = new i();
        iVar.f3746a = "key_zoom";
        g gVar = new g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.a(new a(Ag.a.z(f10), str, false, Boolean.valueOf(z4)));
        iVar.d();
    }

    public static final void c(int i10, String str, float f10) {
        i iVar = new i();
        iVar.f3746a = "key_zoom";
        g gVar = new g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.a(new a(Ag.a.z(f10), str, true, null));
        iVar.c(String.valueOf(i10), "attr_value");
        iVar.d();
    }
}
