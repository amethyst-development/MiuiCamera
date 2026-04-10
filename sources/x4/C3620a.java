package x4;

import Ib.g;
import com.android.camera.data.data.h;
import com.android.camera.data.data.j;
import e0.q;
import kotlin.jvm.internal.l;
import w7.C3593b;

/* JADX INFO: renamed from: x4.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3620a extends Ib.a {
    @Override // Ib.f
    public final String a() {
        return "key_beauty_click";
    }

    @Override // Ib.a
    public final void d(g params) {
        l.f(params, "params");
        q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        params.a((iB == 162 || iB == 183 || iB == 204) ? "video" : "photo", "attr_mode");
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (!c3593b.g0() || j.N()) {
            return;
        }
        if (!c3593b.O()) {
            params.a(j.e(), "attr_beauty_mode");
            return;
        }
        if (h.d1("male")) {
            params.a("texture", "attr_beauty_mode");
        }
        if (h.d1("female")) {
            params.a("classic", "attr_beauty_mode");
        }
    }
}
