package a9;

import A.W;
import A3.H2;
import Nf.j;
import Y8.g;
import Z8.e;
import android.content.Context;
import d9.C2230b;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f10820a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f10821c;

    public b(e eVar, int i10) {
        this.f10820a = eVar.f10515l;
        this.f10821c = eVar;
        this.b = i10 == 2 ? "staging" : i10 == 1 ? "preview" : "production";
        this.b = W.h(new StringBuilder(), this.b, "_DAA-TOKEN-V1");
        j jVar = eVar.b;
        if (jVar.a("auth.support_multiply_client_id", false)) {
            String str = this.b + "_" + eVar.f10517n.f22129a.a();
            this.b = str;
            StringBuilder sbI = H2.i(str, "_");
            sbI.append(jVar.c("auth.client_id"));
            this.b = sbI.toString();
        }
        this.b = W.h(new StringBuilder(), this.b, "_");
    }

    @Override // Y8.g
    public final String a(String str) {
        if ("access_token".equals(str) || "refresh_token".equals(str) || "expire_at".equals(str)) {
            this.f10821c.getClass();
        }
        return C2230b.a(this.f10820a, "aivs_user_data.xml", W.h(new StringBuilder(), this.b, str));
    }

    @Override // Y8.g
    public final void b(String str) {
        if ("access_token".equals(str) || "refresh_token".equals(str) || "expire_at".equals(str)) {
            this.f10821c.getClass();
        }
        C2230b.c(this.f10820a, "aivs_user_data.xml", W.h(new StringBuilder(), this.b, str));
    }

    @Override // Y8.g
    public final void c(String str, String str2) {
        if ("access_token".equals(str) || "refresh_token".equals(str) || "expire_at".equals(str)) {
            this.f10821c.getClass();
        }
        C2230b.b(this.f10820a, "aivs_user_data.xml", W.h(new StringBuilder(), this.b, str), str2);
    }
}
