package V6;

import H6.c;
import J6.InterfaceC0893c;
import java.io.IOException;
import z6.AbstractC3745f;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
public abstract class t extends U6.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U6.f f9003a;
    public final InterfaceC0893c b;

    public t(U6.f fVar, InterfaceC0893c interfaceC0893c) {
        this.f9003a = fVar;
        this.b = interfaceC0893c;
    }

    @Override // U6.h
    public String b() {
        return null;
    }

    @Override // U6.h
    public final H6.c e(AbstractC3745f abstractC3745f, H6.c cVar) throws IOException {
        if (cVar.f3314c == null) {
            Object obj = cVar.f3313a;
            Class<?> cls = cVar.b;
            U6.f fVar = this.f9003a;
            cVar.f3314c = cls == null ? fVar.a(obj) : fVar.c(cls, obj);
        }
        if (cVar.f3314c == null) {
            return null;
        }
        abstractC3745f.getClass();
        Object obj2 = cVar.f3314c;
        boolean zD = abstractC3745f.d();
        EnumC3751l enumC3751l = cVar.f3315f;
        if (zD) {
            cVar.f3316g = false;
            abstractC3745f.R(obj2);
        } else {
            String strValueOf = obj2 instanceof String ? (String) obj2 : String.valueOf(obj2);
            cVar.f3316g = true;
            c.a aVar = cVar.e;
            if (enumC3751l != EnumC3751l.START_OBJECT) {
                aVar.getClass();
                if (aVar == c.a.f3318c || aVar == c.a.d) {
                    aVar = c.a.f3317a;
                    cVar.e = aVar;
                }
            }
            int iOrdinal = aVar.ordinal();
            if (iOrdinal == 1) {
                abstractC3745f.L();
                abstractC3745f.r(strValueOf);
            } else {
                if (iOrdinal == 2) {
                    abstractC3745f.M(cVar.f3313a);
                    abstractC3745f.r(cVar.d);
                    abstractC3745f.O(strValueOf);
                    return cVar;
                }
                if (iOrdinal != 3 && iOrdinal != 4) {
                    abstractC3745f.I();
                    abstractC3745f.O(strValueOf);
                }
            }
        }
        if (enumC3751l == EnumC3751l.START_OBJECT) {
            abstractC3745f.M(cVar.f3313a);
        } else if (enumC3751l == EnumC3751l.START_ARRAY) {
            abstractC3745f.I();
        }
        return cVar;
    }

    @Override // U6.h
    public final H6.c f(AbstractC3745f abstractC3745f, H6.c cVar) throws IOException {
        if (cVar == null) {
            return null;
        }
        abstractC3745f.getClass();
        EnumC3751l enumC3751l = EnumC3751l.START_OBJECT;
        EnumC3751l enumC3751l2 = cVar.f3315f;
        if (enumC3751l2 == enumC3751l) {
            abstractC3745f.q();
        } else if (enumC3751l2 == EnumC3751l.START_ARRAY) {
            abstractC3745f.p();
        }
        if (cVar.f3316g) {
            int iOrdinal = cVar.e.ordinal();
            if (iOrdinal == 0) {
                abstractC3745f.p();
            } else if (iOrdinal != 2 && iOrdinal != 3) {
                if (iOrdinal != 4) {
                    abstractC3745f.q();
                } else {
                    Object obj = cVar.f3314c;
                    String strValueOf = obj instanceof String ? (String) obj : String.valueOf(obj);
                    abstractC3745f.r(cVar.d);
                    abstractC3745f.O(strValueOf);
                }
            }
        }
        return cVar;
    }
}
