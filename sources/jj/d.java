package jj;

import androidx.exifinterface.media.ExifInterface;
import com.xiaomi.onetrack.util.ab;
import fj.AbstractC2614a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Map;
import jj.f;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes7.dex */
public final class d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e<T> f23115a;
    public StringBuilder b;
    public final AbstractC2614a<T, ?> e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Integer f23117f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f23116c = new ArrayList();
    public final ArrayList d = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f23118g = " COLLATE NOCASE";

    public d(AbstractC2614a<T, ?> abstractC2614a) {
        this.e = abstractC2614a;
        this.f23115a = new e<>(abstractC2614a);
    }

    public final c<T> a() {
        a cVar;
        ij.a aVar = this.e.f22185a;
        StringBuilder sb2 = new StringBuilder(ij.d.b(aVar.b, aVar.d));
        ArrayList arrayList = this.f23116c;
        arrayList.clear();
        ArrayList arrayList2 = this.d;
        Iterator it = arrayList2.iterator();
        if (it.hasNext()) {
            b bVar = (b) it.next();
            sb2.append(" JOIN \"");
            bVar.getClass();
            throw null;
        }
        e<T> eVar = this.f23115a;
        if (!eVar.b.isEmpty()) {
            sb2.append(" WHERE ");
            ListIterator listIterator = eVar.b.listIterator();
            while (listIterator.hasNext()) {
                if (listIterator.hasPrevious()) {
                    sb2.append(" AND ");
                }
                f fVar = (f) listIterator.next();
                fVar.b(sb2);
                fVar.a(arrayList);
            }
        }
        Iterator it2 = arrayList2.iterator();
        if (it2.hasNext()) {
            ((b) it2.next()).getClass();
            throw null;
        }
        StringBuilder sb3 = this.b;
        if (sb3 != null && sb3.length() > 0) {
            sb2.append(" ORDER BY ");
            sb2.append((CharSequence) this.b);
        }
        if (this.f23117f != null) {
            sb2.append(" LIMIT ?");
            ArrayList arrayList3 = this.f23116c;
            arrayList3.add(this.f23117f);
            arrayList3.size();
        }
        String string = sb2.toString();
        AbstractC2614a<T, ?> abstractC2614a = this.e;
        Object[] array = this.f23116c.toArray();
        int length = array.length;
        String[] strArr = new String[length];
        for (int i10 = 0; i10 < length; i10++) {
            Object obj = array[i10];
            if (obj != null) {
                strArr[i10] = obj.toString();
            } else {
                strArr[i10] = null;
            }
        }
        HashMap map = new HashMap();
        long id2 = Thread.currentThread().getId();
        synchronized (map) {
            try {
                WeakReference weakReference = (WeakReference) map.get(Long.valueOf(id2));
                cVar = weakReference != null ? (a) weakReference.get() : null;
                if (cVar == null) {
                    synchronized (map) {
                        try {
                            Iterator it3 = map.entrySet().iterator();
                            while (it3.hasNext()) {
                                if (((WeakReference) ((Map.Entry) it3.next()).getValue()).get() == null) {
                                    it3.remove();
                                }
                            }
                            cVar = new c(abstractC2614a, string, (String[]) strArr.clone());
                            map.put(Long.valueOf(id2), new WeakReference(cVar));
                        } finally {
                        }
                    }
                } else {
                    System.arraycopy(strArr, 0, cVar.d, 0, length);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return (c) cVar;
    }

    public final void b(fj.d... dVarArr) {
        String str;
        for (fj.d dVar : dVarArr) {
            StringBuilder sb2 = this.b;
            if (sb2 == null) {
                this.b = new StringBuilder();
            } else if (sb2.length() > 0) {
                this.b.append(ab.b);
            }
            StringBuilder sb3 = this.b;
            this.f23115a.a(dVar);
            sb3.append(ExifInterface.GPS_DIRECTION_TRUE);
            sb3.append(NameUtil.PERIOD);
            sb3.append('\'');
            sb3.append(dVar.e);
            sb3.append('\'');
            if (String.class.equals(dVar.b) && (str = this.f23118g) != null) {
                this.b.append(str);
            }
            this.b.append(" DESC");
        }
    }

    public final void c(f.b bVar, f... fVarArr) {
        e<T> eVar = this.f23115a;
        eVar.getClass();
        eVar.a(bVar.b);
        ArrayList arrayList = eVar.b;
        arrayList.add(bVar);
        for (f fVar : fVarArr) {
            if (fVar instanceof f.b) {
                eVar.a(((f.b) fVar).b);
            }
            arrayList.add(fVar);
        }
    }
}
