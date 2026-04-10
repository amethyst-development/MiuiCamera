package Qa;

import K4.j;
import K4.s;
import We.n;
import kotlin.jvm.internal.l;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f8035a = Ag.a.w(new j(3));
    public final n b = Ag.a.w(new s(this, 1));

    /* JADX INFO: renamed from: Qa.a$a, reason: collision with other inner class name */
    public static final class C0092a implements Call.Factory {
        public C0092a() {
        }

        @Override // okhttp3.Call.Factory
        public final Call newCall(Request request) {
            l.f(request, "request");
            return ((OkHttpClient) a.this.f8035a.getValue()).newCall(request);
        }
    }

    static {
        Ec.a.l("\uf482\uf4a1\uf4a9\uf4a4\uf4b5\uf481\uf4b0\uf4a9\uf488\uf4a5\uf4ac\uf4b0\uf4a5\uf4b2");
        Ec.a.l("\uf4a8\uf4b4\uf4b4\uf4b0\uf4b3\uf4fa\uf4ef\uf4ef\uf4a1\uf4b0\uf4a9\uf4ee\uf4ad\uf4a1\uf4b0\uf4ee\uf4a2\uf4a1\uf4a9\uf4a4\uf4b5\uf4ee\uf4a3\uf4af\uf4ad");
    }
}
