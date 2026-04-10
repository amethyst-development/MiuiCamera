package f0;

import A.C0565g3;
import A.C0606p;
import A.C0611q;
import A.N0;
import A3.C0690h1;
import M0.f;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import d6.C2203A;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import w7.C3593b;

/* JADX INFO: renamed from: f0.B, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2289B extends com.android.camera.data.data.c implements com.android.camera.data.data.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21748a;
    public final a b;

    /* JADX INFO: renamed from: f0.B$a */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList<M0.i> f21749a = new ArrayList<>();

        public final ArrayList<M0.i> a() {
            return new ArrayList<>(this.f21749a);
        }
    }

    public C2289B(s0 s0Var) {
        super(s0Var);
        this.b = new a();
        i();
        k(1);
    }

    @Override // com.android.camera.data.data.l
    public final void clear(Object obj) {
        k(1);
        a aVar = this.b;
        synchronized (aVar) {
            aVar.f21749a.clear();
        }
        i();
    }

    public final ConcurrentHashMap<M0.g, Integer> g() {
        Integer[] numArr;
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.n0();
        a aVar = this.b;
        synchronized (aVar) {
            numArr = (Integer[]) aVar.f21749a.stream().map(new A.J(21)).map(new C0611q(29)).toArray(new C2323z());
        }
        ConcurrentHashMap<M0.g, Integer> concurrentHashMap = new ConcurrentHashMap<>();
        if (Stream.of((Object[]) numArr).anyMatch(new C3.C(2))) {
            Stream.of((Object[]) numArr).forEach(new N0(concurrentHashMap, 7));
        } else {
            M0.g gVar = M0.g.MAIN_SOURCE;
            concurrentHashMap.put(gVar, numArr[0]);
            M0.g gVar2 = M0.g.SUB_SOURCE;
            concurrentHashMap.put(gVar2, numArr[1]);
            if (!F3.f.T().b0(concurrentHashMap.get(gVar2).intValue())) {
                if (F3.f.T().b0(concurrentHashMap.get(gVar).intValue())) {
                    Integer num = concurrentHashMap.get(gVar);
                    num.getClass();
                    Integer num2 = concurrentHashMap.get(gVar2);
                    num2.getClass();
                    concurrentHashMap.put(gVar, num2);
                    concurrentHashMap.put(gVar2, num);
                } else {
                    M0.f fVarF = M0.f.f();
                    if (fVarF.e(concurrentHashMap.get(gVar2).intValue()) > fVarF.e(concurrentHashMap.get(gVar).intValue())) {
                        Integer num3 = concurrentHashMap.get(gVar);
                        num3.getClass();
                        Integer num4 = concurrentHashMap.get(gVar2);
                        num4.getClass();
                        concurrentHashMap.put(gVar, num4);
                        concurrentHashMap.put(gVar2, num3);
                    }
                }
            }
        }
        return concurrentHashMap;
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        int i11 = this.f21748a;
        if (i11 == 1) {
            return "MERGED";
        }
        if (i11 == 2) {
            return "STANDALONE";
        }
        throw null;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getDisplayTitleString() {
        return 0;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        ArrayList arrayList = new ArrayList();
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.f12793c = -1;
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12799k = -1;
        dVar.f12814z = 0;
        dVar.f12804p = "MERGED";
        dVar.f12799k = O9.f.dual_video_record_merged;
        dVar.f12801m = O9.f.accessibility_dual_video_merged;
        com.android.camera.data.data.d dVarB = A.P.b(arrayList, dVar);
        dVarB.f12793c = -1;
        dVarB.d = -1;
        dVarB.e = -1;
        dVarB.f12794f = -1;
        dVarB.f12797i = -1;
        dVarB.f12798j = -1;
        dVarB.f12799k = -1;
        dVarB.f12814z = 0;
        dVarB.f12804p = "STANDALONE";
        dVarB.f12799k = O9.f.dual_video_record_standalone;
        dVarB.f12801m = O9.f.accessibility_dual_video_standalone;
        arrayList.add(dVarB);
        return Collections.unmodifiableList(arrayList);
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return null;
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentRunningDualVideo";
    }

    public final ConcurrentHashMap<M0.g, Integer> h() {
        ConcurrentHashMap<M0.g, Integer> concurrentHashMapG = g();
        Collection<Integer> collectionValues = concurrentHashMapG.values();
        if (collectionValues.stream().anyMatch(new C3.C(4))) {
            collectionValues.stream().filter(new C0565g3(6)).findFirst().ifPresent(new C2322y(concurrentHashMapG, 0));
        }
        return concurrentHashMapG;
    }

    public final void i() {
        if (this.b.f21749a.isEmpty()) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.n0();
        }
        a aVar = this.b;
        synchronized (aVar) {
            if (aVar.f21749a.isEmpty()) {
                boolean z7 = C3593b.f29847h;
                C3593b.C0436b.f29857a.n0();
                aVar.f21749a.add(new M0.i(M0.h.b, L0.A.PATCH_0, L0.A.UP));
                aVar.f21749a.add(new M0.i(M0.h.f5078c, L0.A.PATCH_1, L0.A.DOWN));
            }
        }
    }

    @JacocoForceIgnore
    public final void j() {
        ArrayList<f.a> arrayList = M0.f.f().f5072a;
        a aVar = this.b;
        for (M0.i iVar : aVar.a()) {
            if (arrayList.stream().noneMatch(new L0.f0(iVar, 1))) {
                ArrayList arrayList2 = (ArrayList) M0.f.f().f5072a.stream().collect(Collectors.toCollection(new C2203A(9)));
                arrayList2.removeIf(new O1.e(this, 3));
                L0.A a10 = (L0.A) arrayList2.stream().filter(new L0.P(3)).findFirst().map(new A3.V(17)).orElse(null);
                if (a10 == null) {
                    a10 = ((f.a) arrayList2.get(0)).f5073a;
                }
                iVar.f5079a = a10;
            }
        }
        Optional<f.a> optionalFindFirst = arrayList.stream().filter(new He.b(5)).findFirst();
        Optional<M0.i> optionalFindFirst2 = aVar.a().stream().filter(new H0.b(4)).findFirst();
        if (optionalFindFirst.isPresent()) {
            optionalFindFirst2.ifPresent(new com.xiaomi.microfilm.dualcam.mode.c(optionalFindFirst, 4));
            aVar.a().forEach(new C0690h1((L0.A) M0.f.f().f5072a.stream().filter(new C0606p(2)).findFirst().map(new C0611q(7)).orElse(L0.A.UNDEFINED), 28));
        }
    }

    public final void k(int i10) {
        Log.d(this.TAG, "setRecordType: ".concat(i10 != 1 ? i10 != 2 ? "null" : "STANDALONE" : "MERGED"), new Object[0]);
        if (this.f21748a == i10) {
            return;
        }
        this.f21748a = i10;
        int iA = t.i.a(i10);
        a aVar = this.b;
        if (iA == 0) {
            aVar.f21749a.forEach(new C2288A(0));
        } else {
            if (iA != 1) {
                return;
            }
            aVar.f21749a.forEach(new com.xiaomi.microfilm.dualcam.mode.d(5));
        }
    }
}
