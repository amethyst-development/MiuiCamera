package H;

import A.C0594m2;
import A.C0644w3;
import com.android.camera.log.Log;
import java.util.ArrayList;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile ArrayList<m> f3215a;
    public static final Object b = new Object();

    public static ArrayList c(int i10) {
        Log.d("AbstractWatermarkData", C0644w3.i("getWatermarkByType type = ", i10), new Object[0]);
        ArrayList arrayList = new ArrayList();
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (!c3593b.n1() && !c3593b.e.B4()) {
            return arrayList;
        }
        if (f3215a == null) {
            synchronized (b) {
                try {
                    if (f3215a == null) {
                        K.a aVar = new K.a();
                        aVar.f4176a = new ArrayList();
                        aVar.b = null;
                        f3215a = new ArrayList<>(aVar.b());
                        Log.d("AbstractWatermarkData", "mAllWatermarks.size()=" + f3215a.size(), new Object[0]);
                    }
                } finally {
                }
            }
        }
        if (f3215a != null && !f3215a.isEmpty()) {
            for (m mVar : f3215a) {
                if (mVar.b == i10) {
                    arrayList.add(mVar);
                }
            }
        }
        Log.d("AbstractWatermarkData", C0594m2.i(arrayList, new StringBuilder("getWatermarkByType list.size() = ")), new Object[0]);
        return arrayList;
    }

    public abstract ArrayList<m> a();

    public abstract ArrayList<m> b();
}
