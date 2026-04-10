package Xf;

import Vf.m;
import Vf.p;
import Vf.t;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public final class f {
    public static final p a(p pVar, g typeTable) {
        l.f(pVar, "<this>");
        l.f(typeTable, "typeTable");
        int i10 = pVar.f9309c;
        if ((i10 & 256) == 256) {
            return pVar.f9317m;
        }
        if ((i10 & 512) == 512) {
            return typeTable.a(pVar.f9318n);
        }
        return null;
    }

    public static final p b(Vf.h hVar, g typeTable) {
        l.f(hVar, "<this>");
        l.f(typeTable, "typeTable");
        if (hVar.l()) {
            return hVar.f9211j;
        }
        if ((hVar.f9206c & 64) == 64) {
            return typeTable.a(hVar.f9212k);
        }
        return null;
    }

    public static final p c(Vf.h hVar, g typeTable) {
        l.f(hVar, "<this>");
        l.f(typeTable, "typeTable");
        int i10 = hVar.f9206c;
        if ((i10 & 8) == 8) {
            p returnType = hVar.f9208g;
            l.e(returnType, "returnType");
            return returnType;
        }
        if ((i10 & 16) == 16) {
            return typeTable.a(hVar.f9209h);
        }
        throw new IllegalStateException("No returnType in ProtoBuf.Function");
    }

    public static final p d(m mVar, g typeTable) {
        l.f(mVar, "<this>");
        l.f(typeTable, "typeTable");
        int i10 = mVar.f9261c;
        if ((i10 & 8) == 8) {
            p returnType = mVar.f9263g;
            l.e(returnType, "returnType");
            return returnType;
        }
        if ((i10 & 16) == 16) {
            return typeTable.a(mVar.f9264h);
        }
        throw new IllegalStateException("No returnType in ProtoBuf.Property");
    }

    public static final p e(t tVar, g typeTable) {
        l.f(typeTable, "typeTable");
        int i10 = tVar.f9392c;
        if ((i10 & 4) == 4) {
            p type = tVar.f9393f;
            l.e(type, "type");
            return type;
        }
        if ((i10 & 8) == 8) {
            return typeTable.a(tVar.f9394g);
        }
        throw new IllegalStateException("No type in ProtoBuf.ValueParameter");
    }
}
