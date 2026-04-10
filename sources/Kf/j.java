package Kf;

import ag.C1196c;
import ag.C1197d;
import ag.C1199f;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import yf.m;

/* JADX INFO: loaded from: classes6.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f4458a;
    public static final LinkedHashMap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Set<C1196c> f4459c;
    public static final Set<C1199f> d;

    /* JADX DEBUG: Multi-variable search result rejected for r3v15, resolved type: A */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.lang.Object, java.util.Map] */
    static {
        C1197d c1197d = m.a.f30490j;
        C1196c c1196cG = c1197d.b(C1199f.f("name")).g();
        kotlin.jvm.internal.l.e(c1196cG, "child(Name.identifier(name)).toSafe()");
        We.j jVar = new We.j(c1196cG, C1199f.f("name"));
        C1196c c1196cG2 = c1197d.b(C1199f.f("ordinal")).g();
        kotlin.jvm.internal.l.e(c1196cG2, "child(Name.identifier(name)).toSafe()");
        We.j jVar2 = new We.j(c1196cG2, C1199f.f("ordinal"));
        We.j jVar3 = new We.j(m.a.f30457B.c(C1199f.f("size")), C1199f.f("size"));
        C1196c c1196c = m.a.f30461F;
        We.j jVar4 = new We.j(c1196c.c(C1199f.f("size")), C1199f.f("size"));
        C1196c c1196cG3 = m.a.e.b(C1199f.f(SessionDescription.ATTR_LENGTH)).g();
        kotlin.jvm.internal.l.e(c1196cG3, "child(Name.identifier(name)).toSafe()");
        Map mapL = Xe.G.L(jVar, jVar2, jVar3, jVar4, new We.j(c1196cG3, C1199f.f(SessionDescription.ATTR_LENGTH)), new We.j(c1196c.c(C1199f.f(UserMetadata.KEYDATA_FILENAME)), C1199f.f("keySet")), new We.j(c1196c.c(C1199f.f("values")), C1199f.f("values")), new We.j(c1196c.c(C1199f.f("entries")), C1199f.f("entrySet")));
        f4458a = mapL;
        Set<Map.Entry> setEntrySet = mapL.entrySet();
        ArrayList<We.j> arrayList = new ArrayList(Xe.m.y(setEntrySet, 10));
        for (Map.Entry entry : setEntrySet) {
            arrayList.add(new We.j(((C1196c) entry.getKey()).f(), entry.getValue()));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (We.j jVar5 : arrayList) {
            C1199f c1199f = (C1199f) jVar5.b;
            Object arrayList2 = linkedHashMap.get(c1199f);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(c1199f, arrayList2);
            }
            ((List) arrayList2).add((C1199f) jVar5.f9910a);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(Xe.F.H(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            Object key = entry2.getKey();
            Iterable iterable = (Iterable) entry2.getValue();
            kotlin.jvm.internal.l.f(iterable, "<this>");
            linkedHashMap2.put(key, Xe.u.s0(Xe.u.v0(iterable)));
        }
        b = linkedHashMap2;
        Set<C1196c> setKeySet = f4458a.keySet();
        f4459c = setKeySet;
        ArrayList arrayList3 = new ArrayList(Xe.m.y(setKeySet, 10));
        Iterator<T> it = setKeySet.iterator();
        while (it.hasNext()) {
            arrayList3.add(((C1196c) it.next()).f());
        }
        d = Xe.u.w0(arrayList3);
    }
}
