package h2;

import A.K0;
import A3.C0693i0;
import com.android.camera.log.Log;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.function.BiConsumer;
import o3.C3084g;
import o3.r;
import o3.u;

/* JADX INFO: renamed from: h2.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2680g implements r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static C2680g f22310c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashMap f22311a;
    public HashSet b;

    /* JADX INFO: renamed from: h2.g$a */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f22312a;
        public C3084g b;

        public final String toString() {
            return "Item{count=" + this.f22312a + ", opt=" + this.b + '}';
        }
    }

    public static C2680g b() {
        if (f22310c == null) {
            C2680g c2680g = new C2680g();
            c2680g.f22311a = new HashMap();
            f22310c = c2680g;
        }
        return f22310c;
    }

    @Override // o3.r
    public final void a(m mVar, final HashMap map) {
        if (this.f22311a.isEmpty()) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("combineOpts E : ");
        sb2.append(u.c(map));
        sb2.append(", dynamic : ");
        HashMap map2 = this.f22311a;
        sb2.append(map2);
        Log.v("DataRequestCache", sb2.toString());
        map2.forEach(new BiConsumer() { // from class: h2.e
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((List) obj2).forEach(new K0(map, 29));
            }
        });
        final HashSet hashSet = new HashSet();
        map2.forEach(new BiConsumer() { // from class: h2.f
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((List) obj2).forEach(new C0693i0(hashSet, 25));
            }
        });
        HashSet hashSet2 = this.b;
        if (hashSet2 != null) {
            hashSet.addAll(hashSet2);
        }
        mVar.f27068a = hashSet;
        HashSet hashSet3 = this.b;
        if (hashSet3 != null) {
            hashSet3.clear();
            this.b = null;
        }
        Log.v("DataRequestCache", "combineOpts X : " + u.c(map));
    }

    @Override // o3.r
    public final boolean isEmpty() {
        return this.f22311a.isEmpty();
    }

    @Override // o3.r
    public final synchronized void reset() {
        if (this.f22311a.isEmpty()) {
            return;
        }
        this.f22311a.forEach(new C2677d(this, 0));
    }
}
