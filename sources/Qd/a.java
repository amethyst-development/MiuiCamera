package Qd;

import Gd.d;
import Kd.e;
import Md.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f8099a;
    public final HashMap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f8100c;

    public a() {
        HashMap<String, List<b>> map;
        d dVar = d.f3091h;
        this.f8099a = dVar;
        ReentrantLock reentrantLock = dVar.e;
        reentrantLock.lock();
        AtomicBoolean atomicBoolean = dVar.f3095f;
        try {
            boolean z4 = atomicBoolean.get();
            Nd.b bVar = dVar.b;
            HashMap<String, List<Md.a>> map2 = null;
            if (z4) {
                map = bVar.f5803h;
                reentrantLock.unlock();
            } else {
                Cc.b.b(4, "FUDataCenter", "getConfigMap Uninitialized");
                reentrantLock.unlock();
                map = null;
            }
            this.b = map;
            dVar.e.lock();
            try {
                if (atomicBoolean.get()) {
                    map2 = bVar.f5804i;
                } else {
                    Cc.b.b(4, "FUDataCenter", "getColorMap Uninitialized");
                }
                this.f8100c = map2;
            } finally {
            }
        } finally {
        }
    }

    public final void a(e eVar, String str, int i10) {
        ArrayList arrayList;
        int i11 = eVar.b;
        HashMap map = this.b;
        b bVar = null;
        if (map == null || !map.containsKey(str)) {
            arrayList = null;
        } else {
            List<b> list = (List) map.get(str);
            arrayList = new ArrayList();
            for (b bVar2 : list) {
                int i12 = bVar2.f5257c;
                if (i12 == i11 || i12 == 2) {
                    arrayList.add(bVar2);
                }
            }
        }
        if (arrayList != null && arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            loop1: while (true) {
                if (!it.hasNext()) {
                    break;
                }
                b bVar3 = (b) it.next();
                int[] iArr = bVar3.d;
                if (iArr != null && iArr.length > 0) {
                    for (int i13 : iArr) {
                        if (i13 == i10) {
                            bVar = bVar3;
                            break loop1;
                        }
                    }
                }
            }
        }
        if (bVar != null) {
            ((ArrayList) eVar.f4374c).add(bVar);
        }
    }
}
