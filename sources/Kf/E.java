package Kf;

import ag.C1196c;
import ag.C1198e;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Lambda;
import qg.c;

/* JADX INFO: loaded from: classes6.dex */
public final class E<T> implements D<T> {
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c.j f4420c = new qg.c("Java nullability annotation states").b(new a(this));

    public static final class a extends Lambda implements lf.l<C1196c, T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ E<T> f4421a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(E<T> e) {
            super(1);
            this.f4421a = e;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object, java.util.Map] */
        @Override // lf.l
        public final Object invoke(C1196c c1196c) {
            T next;
            C1196c it = c1196c;
            kotlin.jvm.internal.l.e(it, "it");
            ?? r52 = this.f4421a.b;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it2 = r52.entrySet().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it2.next();
                C1196c packageName = (C1196c) entry.getKey();
                if (!it.equals(packageName)) {
                    kotlin.jvm.internal.l.f(packageName, "packageName");
                    if (kotlin.jvm.internal.l.a(it.d() ? null : it.e(), packageName)) {
                    }
                }
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
            if (linkedHashMap.isEmpty()) {
                linkedHashMap = null;
            }
            if (linkedHashMap == null) {
                return null;
            }
            Iterator<T> it3 = linkedHashMap.entrySet().iterator();
            if (it3.hasNext()) {
                next = it3.next();
                if (it3.hasNext()) {
                    int length = C1198e.a((C1196c) ((Map.Entry) next).getKey(), it).b().length();
                    do {
                        T next2 = it3.next();
                        int length2 = C1198e.a((C1196c) ((Map.Entry) next2).getKey(), it).b().length();
                        if (length > length2) {
                            next = next2;
                            length = length2;
                        }
                    } while (it3.hasNext());
                }
            } else {
                next = null;
            }
            Map.Entry entry2 = (Map.Entry) next;
            if (entry2 != null) {
                return entry2.getValue();
            }
            return null;
        }
    }

    public E(Map<C1196c, ? extends T> map) {
        this.b = map;
    }
}
