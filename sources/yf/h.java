package yf;

import java.util.EnumMap;
import java.util.HashMap;
import lf.InterfaceC2906a;
import rg.J;
import yf.j;

/* JADX INFO: loaded from: classes6.dex */
public final class h implements InterfaceC2906a<j.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f30423a;

    public h(j jVar) {
        this.f30423a = jVar;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.InterfaceC2906a
    public final j.a invoke() {
        EnumMap enumMap = new EnumMap(k.class);
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        for (k kVar : k.values()) {
            String strB = kVar.f30437a.b();
            j jVar = this.f30423a;
            if (strB == null) {
                jVar.getClass();
                j.a(46);
                throw null;
            }
            J jM = jVar.j(strB).m();
            if (jM == null) {
                j.a(47);
                throw null;
            }
            String strB2 = kVar.b.b();
            if (strB2 == null) {
                j.a(46);
                throw null;
            }
            J jM2 = jVar.j(strB2).m();
            if (jM2 == null) {
                j.a(47);
                throw null;
            }
            enumMap.put(kVar, jM2);
            map.put(jM, jM2);
            map2.put(jM2, jM);
        }
        return new j.a(enumMap, map, map2);
    }
}
