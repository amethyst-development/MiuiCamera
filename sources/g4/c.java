package g4;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ArrayList f22211a;

    static {
        ArrayList arrayList = new ArrayList();
        f22211a = arrayList;
        d dVar = new d();
        dVar.f22212a = 4;
        arrayList.add(dVar);
        d dVar2 = new d();
        dVar2.f22212a = 1003;
        arrayList.add(dVar2);
        d dVar3 = new d();
        dVar3.f22212a = 8;
        arrayList.add(dVar3);
    }

    public static void a() {
        ArrayList<d> arrayList = f22211a;
        if (arrayList != null) {
            for (d dVar : arrayList) {
                dVar.getClass();
                dVar.b = 1111111.0f;
            }
        }
    }
}
