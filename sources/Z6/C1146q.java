package Z6;

import A3.H2;
import java.io.IOException;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import z6.AbstractC3745f;
import z6.EnumC3751l;

/* JADX INFO: renamed from: Z6.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1146q extends P<InetSocketAddress> {
    public static void o(InetSocketAddress inetSocketAddress, AbstractC3745f abstractC3745f) throws IOException {
        String strSubstring;
        InetAddress address = inetSocketAddress.getAddress();
        String hostName = address == null ? inetSocketAddress.getHostName() : address.toString().trim();
        int iIndexOf = hostName.indexOf(47);
        if (iIndexOf >= 0) {
            if (iIndexOf == 0) {
                if (address instanceof Inet6Address) {
                    strSubstring = "[" + hostName.substring(1) + "]";
                } else {
                    strSubstring = hostName.substring(1);
                }
                hostName = strSubstring;
            } else {
                hostName = hostName.substring(0, iIndexOf);
            }
        }
        StringBuilder sbI = H2.i(hostName, ":");
        sbI.append(inetSocketAddress.getPort());
        abstractC3745f.O(sbI.toString());
    }

    @Override // J6.n
    public final /* bridge */ /* synthetic */ void f(Object obj, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
        o((InetSocketAddress) obj, abstractC3745f);
    }

    @Override // Z6.P, J6.n
    public final void g(Object obj, AbstractC3745f abstractC3745f, J6.C c6, U6.h hVar) throws IOException {
        InetSocketAddress inetSocketAddress = (InetSocketAddress) obj;
        H6.c cVarD = hVar.d(inetSocketAddress, EnumC3751l.VALUE_STRING);
        cVarD.b = InetSocketAddress.class;
        H6.c cVarE = hVar.e(abstractC3745f, cVarD);
        o(inetSocketAddress, abstractC3745f);
        hVar.f(abstractC3745f, cVarE);
    }
}
