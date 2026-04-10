package A3;

import A.C0534a2;
import P5.C0996g;
import P5.C0998h;
import S3.g;
import android.util.Range;
import b0.C1297f0;
import com.android.camera.R;
import com.android.camera.log.LogU;
import com.xiaomi.camera.basic.Global;
import java.util.HashMap;
import java.util.List;
import java.util.function.Consumer;
import org.apache.poi.openxml4j.opc.ContentTypes;

/* JADX INFO: renamed from: A3.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0692i implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f697a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f698c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ C0692i(Object obj, String str, Object obj2, int i10, int i11) {
        this.f697a = i11;
        this.d = obj;
        this.b = str;
        this.e = obj2;
        this.f698c = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int iIntValue;
        com.android.camera.module.J j10 = (com.android.camera.module.J) obj;
        switch (this.f697a) {
            case 0:
                Q0 q02 = (Q0) this.d;
                q02.getClass();
                C0996g capabilities = j10.getCameraManager().getCapabilities();
                StringBuilder sb2 = new StringBuilder("configRaw: ");
                String str = this.b;
                sb2.append(str);
                LogU.i("ConfigChangeImpl", sb2.toString());
                boolean zEquals = "RAW".equals(str);
                b0.V v2 = (b0.V) this.e;
                if (zEquals) {
                    if (com.android.camera.data.data.j.y()) {
                        com.android.camera.data.data.j.B0();
                        if (v2 != null) {
                            Q0.Aa("raw", true);
                            v2.f11238g = Global.getContext().getString(R.string.gkk);
                        }
                    } else if (C0998h.h1(capabilities)) {
                        com.android.camera.data.data.j.B0();
                    }
                    if (capabilities == null || (capabilities.e0() & 4) == 0) {
                        q02.fc("n", 190);
                    }
                    Z.a.i().f21951r = q02.b;
                    G4.a.d("M_manual_", "attr_format", "raw");
                } else if ("Ultra RAW".equals(str)) {
                    if (com.android.camera.data.data.j.y()) {
                        com.android.camera.data.data.j.B0();
                        if (v2 != null) {
                            Q0.Aa("raw", true);
                            v2.f11238g = Global.getContext().getString(R.string.gkk);
                        }
                    } else if (C0998h.h1(capabilities) || (com.android.camera.data.data.j.X() && C0998h.C3(capabilities))) {
                        com.android.camera.data.data.j.B0();
                    }
                    if ((capabilities == null || (capabilities.e0() & 4) == 0) ? false : true) {
                        q02.fc("n", 193);
                    } else {
                        q02.fc("n", 190, 193);
                    }
                    Z.a.i().f21951r = q02.b;
                    G4.a.d("M_manual_", "attr_format", "ultra_raw");
                } else {
                    Q0.Ld(false);
                    q02.b = Z.a.i().f21951r;
                    q02.Ie("n");
                    G4.a.d("M_manual_", "attr_format", ContentTypes.EXTENSION_JPG_2);
                }
                b0.D0 d02 = (b0.D0) Z.a.a().v(b0.D0.class);
                boolean z4 = d02.f11192h;
                int i10 = this.f698c;
                if (z4) {
                    if ("Ultra RAW".equals(str)) {
                        g.a.f8386a.d(W3.b.class).ifPresent(new B(d02, 0));
                    } else {
                        g.a.f8386a.d(W3.b.class).ifPresent(new C(d02, i10, 0));
                    }
                }
                V3.e1.impl().ifPresent(new C0534a2(1));
                com.android.camera.data.data.v.a(i10);
                q02.s(i10, false);
                boolean z7 = v2.b;
                e0.q qVarF = Z.a.f();
                if (("RAW".equals(str) || "Ultra RAW".equals(str)) && qVarF.g("first_show_raw_hint", true)) {
                    qVarF.f();
                    qVarF.m("first_show_raw_hint", false);
                    qVarF.b();
                    V3.c1.impl().ifPresent(new C0719q(z7 ? R.string.gke : R.string.gkd, 1));
                }
                break;
            default:
                C1297f0 c1297f0 = (C1297f0) this.d;
                HashMap<Integer, List<Integer>> map = c1297f0.f11285g;
                String str2 = (String) this.e;
                if (map == null || map.size() == 0) {
                    iIntValue = -1;
                } else {
                    int iE = b0.b1.e(this.b);
                    int iE2 = b0.b1.e(str2);
                    for (Integer num : c1297f0.f11285g.keySet()) {
                        List<Integer> list = c1297f0.f11285g.get(num);
                        if (list.contains(Integer.valueOf(iE)) && !list.contains(Integer.valueOf(iE2))) {
                            iIntValue = num.intValue();
                        }
                    }
                    iIntValue = -1;
                }
                int i11 = this.f698c;
                if (iIntValue != -1) {
                    f0.q0 q0Var = (f0.q0) Z.a.i().v(f0.q0.class);
                    HashMap<Integer, Range<Float>> map2 = q0Var.d;
                    Range<Float> range = (map2 == null || map2.size() == 0) ? null : q0Var.d.get(Integer.valueOf(iIntValue));
                    if (range != null && com.android.camera.data.data.h.J(i11) > ((Float) range.getUpper()).floatValue()) {
                        com.android.camera.data.data.v.j0();
                    }
                }
                if (c1297f0.m(str2) != -1) {
                    if (com.android.camera.data.data.h.d(i11, true) || com.android.camera.data.data.h.c(i11, true)) {
                        if ((str2.startsWith("8") || str2.startsWith("6,60")) && com.android.camera.data.data.h.J(i11) < 1.0f) {
                            com.android.camera.data.data.v.j0();
                        }
                    }
                }
                break;
        }
    }
}
