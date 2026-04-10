package Ce;

import A.C0589l2;
import A.C0644w3;
import androidx.annotation.NonNull;
import com.xiaomi.renderengine.log.LogRE;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f1720c;
    public b d;

    public c(@NonNull d dVar, boolean z4) {
        if (z4) {
            this.d = dVar;
            this.f1720c = new b(dVar.f1722g, dVar.f1723h);
        } else {
            this.f1720c = dVar;
            this.d = new b(dVar.f1722g, dVar.f1723h);
        }
    }

    @Override // Ce.a
    public final int a() {
        return this.f1720c.b();
    }

    @Override // Ce.a
    public final b b() {
        return this.f1720c;
    }

    @Override // Ce.a
    public final b c() {
        return this.d;
    }

    @Override // Ce.a
    public final int d() {
        return this.f1720c.d();
    }

    @Override // Ce.a
    public final void e() {
        b bVar = this.f1720c;
        if (bVar != null) {
            bVar.e();
            this.f1720c = null;
        }
        b bVar2 = this.d;
        if (bVar2 != null) {
            bVar2.e();
            this.d = null;
        }
        LogRE.d("PictureDoubleBuffer", "Release DoubleBuffer");
    }

    @Override // Ce.a
    public final void f() {
        b bVar = this.f1720c;
        this.f1720c = this.d;
        this.d = bVar;
    }

    @Override // Ce.a
    @NonNull
    public final String toString() {
        Locale locale = Locale.ENGLISH;
        int iA = this.f1720c.a();
        int iC = this.f1720c.c();
        int iA2 = this.d.a();
        int iC2 = this.d.c();
        int iD = this.f1720c.d();
        int iB = this.f1720c.b();
        StringBuilder sbB = C0589l2.b(iA, iC, "PictureDoubleBuffer: fboIn(", ") texIn(", ") fboOut(");
        androidx.concurrent.futures.a.h(sbB, iA2, ") texOut(", iC2, ") width(");
        return C0644w3.k(sbB, iD, ") height(", iB, ")");
    }
}
