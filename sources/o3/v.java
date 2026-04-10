package o3;

import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@JacocoForceIgnore
public class v implements r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static v f27108c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f27109a = new ArrayList();
    public HashSet b;

    @Override // o3.r
    public final synchronized void a(h2.m mVar, HashMap map) {
        try {
            if (this.f27109a == null) {
                return;
            }
            Log.v(b(), "combineOpts E : " + u.c(map) + ", dynamic : " + this.f27109a);
            for (C3084g c3084g : this.f27109a) {
                if (c3084g.f27071i.i()) {
                    ((List) map.computeIfAbsent(Integer.valueOf(c3084g.b), new e0.o(3))).add(c3084g);
                }
            }
            HashSet hashSet = new HashSet();
            Iterator it = this.f27109a.iterator();
            while (it.hasNext()) {
                hashSet.add(Integer.valueOf(((C3084g) it.next()).b));
            }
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
            Log.v(b(), "combineOpts X : " + u.c(map));
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public String b() {
        return "SimpleRequestCache";
    }

    @Override // o3.r
    public final boolean isEmpty() {
        return this.f27109a.isEmpty();
    }

    @Override // o3.r
    public final synchronized void reset() {
        ArrayList arrayList = this.f27109a;
        if (arrayList == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C3084g c3084g = (C3084g) it.next();
            c3084g.getClass();
            it.remove();
            if (this.b == null) {
                HashSet hashSet = new HashSet();
                this.b = hashSet;
                hashSet.add(Integer.valueOf(c3084g.b));
            }
        }
    }
}
