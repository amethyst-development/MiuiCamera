package I6;

import java.io.IOException;
import java.io.Serializable;
import org.apache.xmlbeans.impl.common.NameUtil;
import z6.InterfaceC3753n;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements InterfaceC3753n, f<e>, Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C6.j f3707h = new C6.j(" ");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f3708a;
    public final d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C6.j f3709c;
    public final boolean d;
    public transient int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m f3710f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f3711g;

    public static class a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f3712a = new a();

        public final void a(F6.i iVar, int i10) throws IOException {
            iVar.h0(' ');
        }
    }

    public static class b implements Serializable {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public e() {
        this.f3708a = a.f3712a;
        this.b = d.d;
        this.d = true;
        this.f3709c = f3707h;
        this.f3710f = InterfaceC3753n.f30637Q;
        this.f3711g = " : ";
    }

    @Override // z6.InterfaceC3753n
    public final void a(F6.i iVar) throws IOException {
        this.f3708a.a(iVar, this.e);
    }

    @Override // z6.InterfaceC3753n
    public final void b(F6.i iVar) throws IOException {
        this.f3710f.getClass();
        iVar.h0(',');
        this.b.a(iVar, this.e);
    }

    @Override // z6.InterfaceC3753n
    public final void c(F6.i iVar) throws IOException {
        this.f3708a.getClass();
        iVar.h0('[');
    }

    @Override // z6.InterfaceC3753n
    public final void d(F6.i iVar, int i10) throws IOException {
        d dVar = this.b;
        dVar.getClass();
        int i11 = this.e - 1;
        this.e = i11;
        if (i10 > 0) {
            dVar.a(iVar, i11);
        } else {
            iVar.h0(' ');
        }
        iVar.h0('}');
    }

    @Override // z6.InterfaceC3753n
    public final void e(F6.i iVar, int i10) throws IOException {
        a aVar = this.f3708a;
        aVar.getClass();
        if (i10 > 0) {
            aVar.a(iVar, this.e);
        } else {
            iVar.h0(' ');
        }
        iVar.h0(']');
    }

    @Override // z6.InterfaceC3753n
    public final void f(F6.i iVar) throws IOException {
        if (this.d) {
            iVar.E(this.f3711g);
        } else {
            this.f3710f.getClass();
            iVar.h0(NameUtil.COLON);
        }
    }

    @Override // z6.InterfaceC3753n
    public final void g(F6.i iVar) throws IOException {
        iVar.h0('{');
        this.b.getClass();
        this.e++;
    }

    @Override // z6.InterfaceC3753n
    public final void h(F6.i iVar) throws IOException {
        this.f3710f.getClass();
        iVar.h0(',');
        this.f3708a.a(iVar, this.e);
    }

    @Override // I6.f
    public final e i() {
        return new e(this);
    }

    @Override // z6.InterfaceC3753n
    public final void j(F6.i iVar) throws IOException {
        C6.j jVar = this.f3709c;
        if (jVar != null) {
            iVar.F(jVar);
        }
    }

    @Override // z6.InterfaceC3753n
    public final void k(F6.i iVar) throws IOException {
        this.b.a(iVar, this.e);
    }

    public e(e eVar) {
        C6.j jVar = eVar.f3709c;
        this.f3708a = a.f3712a;
        this.b = d.d;
        this.d = true;
        this.f3708a = eVar.f3708a;
        this.b = eVar.b;
        this.d = eVar.d;
        this.e = eVar.e;
        this.f3710f = eVar.f3710f;
        this.f3711g = eVar.f3711g;
        this.f3709c = jVar;
    }
}
