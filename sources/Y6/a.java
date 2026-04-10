package Y6;

import J6.C;
import L6.i;
import b7.C1354A;
import b7.InterfaceC1356b;
import java.util.HashMap;
import y6.InterfaceC3694r;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends X6.r {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final String f10257s;

    /* JADX WARN: Illegal instructions before constructor call */
    public a(String str, C1354A c1354a, InterfaceC1356b interfaceC1356b, J6.i iVar) {
        InterfaceC3694r.a aVar;
        Object obj;
        InterfaceC3694r.a aVar2 = InterfaceC3694r.a.f30293g;
        InterfaceC3694r.a aVar3 = InterfaceC3694r.a.f30290a;
        InterfaceC3694r.b bVar = c1354a.f11382f;
        boolean z4 = false;
        if (bVar != null && (aVar = bVar.f30295a) != aVar3 && aVar != aVar2) {
            z4 = true;
        }
        boolean z7 = z4;
        if (bVar == null) {
            obj = Boolean.FALSE;
        } else {
            InterfaceC3694r.a aVar4 = bVar.f30295a;
            obj = (aVar4 == aVar3 || aVar4 == InterfaceC3694r.a.b || aVar4 == aVar2) ? null : InterfaceC3694r.a.d;
        }
        super(c1354a, c1354a.f11381c, interfaceC1356b, iVar, null, null, null, z7, obj, null);
        this.f10257s = str;
    }

    @Override // X6.r
    public final Object m(C c6) throws Exception {
        Object obj;
        i.a aVar = c6.d;
        HashMap map = aVar.b;
        String str = this.f10257s;
        if (map == null || (obj = map.get(str)) == null) {
            return aVar.f4776a.get(str);
        }
        if (obj == i.a.d) {
            return null;
        }
        return obj;
    }

    @Override // X6.r
    public final X6.r n() {
        throw new IllegalStateException("Should not be called on this type");
    }
}
