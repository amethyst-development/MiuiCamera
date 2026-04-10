package k8;

import android.util.SparseArray;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SparseArray<Integer> f23287a;
    public TreeMap<Integer, k8.a> b;

    public class a implements Comparator<Integer> {
        public a() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // java.util.Comparator
        public final int compare(Integer num, Integer num2) {
            b bVar = b.this;
            return bVar.f23287a.get(num.intValue()).intValue() - bVar.f23287a.get(num2.intValue()).intValue();
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        Iterator<Map.Entry<Integer, k8.a>> it = this.b.entrySet().iterator();
        while (it.hasNext()) {
            sb2.append(it.next().getValue().toString());
            sb2.append("\n");
        }
        return sb2.toString();
    }
}
