package Ce;

import A.C0589l2;
import A.C0644w3;
import androidx.annotation.NonNull;
import com.xiaomi.renderengine.log.LogRE;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f1717a;
    public b b;

    public a(int i10, int i11) {
        this.f1717a = new b(i10, i11);
        this.b = new b(i10, i11);
        LogRE.d("DoubleBuffer", "New DoubleBuffer");
    }

    public int a() {
        return this.f1717a.b();
    }

    public b b() {
        return this.f1717a;
    }

    public b c() {
        return this.b;
    }

    public int d() {
        return this.f1717a.d();
    }

    public void e() {
        b bVar = this.f1717a;
        if (bVar != null) {
            bVar.e();
            this.f1717a = null;
        }
        b bVar2 = this.b;
        if (bVar2 != null) {
            bVar2.e();
            this.b = null;
        }
        LogRE.d("DoubleBuffer", "Release DoubleBuffer");
    }

    public void f() {
        b bVar = this.f1717a;
        this.f1717a = this.b;
        this.b = bVar;
    }

    @NonNull
    public String toString() {
        Locale locale = Locale.ENGLISH;
        int iA = this.f1717a.a();
        int iC = this.f1717a.c();
        int iA2 = this.b.a();
        int iC2 = this.b.c();
        int iD = d();
        int iA3 = a();
        StringBuilder sbB = C0589l2.b(iA, iC, "DoubleBuffer: fboIn(", ") texIn(", ") fboOut(");
        androidx.concurrent.futures.a.h(sbB, iA2, ") texOut(", iC2, ") width(");
        return C0644w3.k(sbB, iD, ") height(", iA3, ")");
    }
}
