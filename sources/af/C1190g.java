package af;

import af.InterfaceC1189f;
import af.InterfaceC1191h;
import kotlin.jvm.internal.l;
import lf.p;

/* JADX INFO: renamed from: af.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class C1190g implements p {
    @Override // lf.p
    /* JADX INFO: renamed from: invoke */
    public final Object mo1invoke(Object obj, Object obj2) {
        C1187d c1187d;
        InterfaceC1191h acc = (InterfaceC1191h) obj;
        InterfaceC1191h.a element = (InterfaceC1191h.a) obj2;
        l.f(acc, "acc");
        l.f(element, "element");
        InterfaceC1191h interfaceC1191hMinusKey = acc.minusKey(element.getKey());
        C1192i c1192i = C1192i.f10857a;
        if (interfaceC1191hMinusKey == c1192i) {
            return element;
        }
        InterfaceC1189f.a aVar = InterfaceC1189f.a.f10856a;
        InterfaceC1189f interfaceC1189f = (InterfaceC1189f) interfaceC1191hMinusKey.get(aVar);
        if (interfaceC1189f == null) {
            c1187d = new C1187d(element, interfaceC1191hMinusKey);
        } else {
            InterfaceC1191h interfaceC1191hMinusKey2 = interfaceC1191hMinusKey.minusKey(aVar);
            if (interfaceC1191hMinusKey2 == c1192i) {
                return new C1187d(interfaceC1189f, element);
            }
            c1187d = new C1187d(interfaceC1189f, new C1187d(element, interfaceC1191hMinusKey2));
        }
        return c1187d;
    }
}
