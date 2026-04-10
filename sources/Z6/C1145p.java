package Z6;

import J6.InterfaceC0893c;
import java.io.IOException;
import java.net.InetAddress;
import y6.InterfaceC3687k;
import z6.AbstractC3745f;
import z6.EnumC3751l;

/* JADX INFO: renamed from: Z6.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1145p extends P<InetAddress> implements X6.i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f10464c;

    public C1145p(boolean z4) {
        super(InetAddress.class);
        this.f10464c = z4;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0016  */
    @Override // X6.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final J6.n<?> a(J6.C c6, InterfaceC0893c interfaceC0893c) throws J6.k {
        boolean z4;
        InterfaceC3687k.d dVarK = Q.k(c6, interfaceC0893c, this.f10442a);
        if (dVarK != null) {
            InterfaceC3687k.c cVar = dVarK.b;
            z4 = cVar.a() || cVar == InterfaceC3687k.c.d;
        }
        return z4 != this.f10464c ? new C1145p(z4) : this;
    }

    @Override // J6.n
    public final /* bridge */ /* synthetic */ void f(Object obj, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
        o((InetAddress) obj, abstractC3745f);
    }

    @Override // Z6.P, J6.n
    public final void g(Object obj, AbstractC3745f abstractC3745f, J6.C c6, U6.h hVar) throws IOException {
        InetAddress inetAddress = (InetAddress) obj;
        H6.c cVarD = hVar.d(inetAddress, EnumC3751l.VALUE_STRING);
        cVarD.b = InetAddress.class;
        H6.c cVarE = hVar.e(abstractC3745f, cVarD);
        o(inetAddress, abstractC3745f);
        hVar.f(abstractC3745f, cVarE);
    }

    public final void o(InetAddress inetAddress, AbstractC3745f abstractC3745f) throws IOException {
        String strTrim;
        if (this.f10464c) {
            strTrim = inetAddress.getHostAddress();
        } else {
            strTrim = inetAddress.toString().trim();
            int iIndexOf = strTrim.indexOf(47);
            if (iIndexOf >= 0) {
                strTrim = iIndexOf == 0 ? strTrim.substring(1) : strTrim.substring(0, iIndexOf);
            }
        }
        abstractC3745f.O(strTrim);
    }
}
