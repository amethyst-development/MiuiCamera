package I6;

import java.io.IOException;
import java.io.Serializable;
import org.apache.xmlbeans.impl.common.NameUtil;
import z6.InterfaceC3753n;

/* JADX INFO: loaded from: classes2.dex */
public final class l implements InterfaceC3753n, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f3717a;
    public m b;

    @Override // z6.InterfaceC3753n
    public final void a(F6.i iVar) throws IOException {
    }

    @Override // z6.InterfaceC3753n
    public final void b(F6.i iVar) throws IOException {
        this.b.getClass();
        iVar.h0(',');
    }

    @Override // z6.InterfaceC3753n
    public final void c(F6.i iVar) throws IOException {
        iVar.h0('[');
    }

    @Override // z6.InterfaceC3753n
    public final void d(F6.i iVar, int i10) throws IOException {
        iVar.h0('}');
    }

    @Override // z6.InterfaceC3753n
    public final void e(F6.i iVar, int i10) throws IOException {
        iVar.h0(']');
    }

    @Override // z6.InterfaceC3753n
    public final void f(F6.i iVar) throws IOException {
        this.b.getClass();
        iVar.h0(NameUtil.COLON);
    }

    @Override // z6.InterfaceC3753n
    public final void g(F6.i iVar) throws IOException {
        iVar.h0('{');
    }

    @Override // z6.InterfaceC3753n
    public final void h(F6.i iVar) throws IOException {
        this.b.getClass();
        iVar.h0(',');
    }

    @Override // z6.InterfaceC3753n
    public final void j(F6.i iVar) throws IOException {
        String str = this.f3717a;
        if (str != null) {
            iVar.E(str);
        }
    }

    @Override // z6.InterfaceC3753n
    public final void k(F6.i iVar) throws IOException {
    }
}
