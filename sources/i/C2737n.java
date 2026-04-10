package i;

import A.Q;
import h.C2661c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import okhttp3.HttpUrl;

/* JADX INFO: renamed from: i.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2737n implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f22543a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C2737n f22544c;
    public ArrayList d = null;
    public ArrayList e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public k.e f22545f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f22546g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f22547h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f22548i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f22549j;

    /* JADX INFO: renamed from: i.n$a */
    public class a implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Iterator f22550a;

        public a(Iterator it) {
            this.f22550a = it;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f22550a.hasNext();
        }

        @Override // java.util.Iterator
        public final Object next() {
            return this.f22550a.next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("remove() is not allowed due to the internal contraints");
        }
    }

    public C2737n(String str, String str2, k.e eVar) {
        this.f22543a = str;
        this.b = str2;
        this.f22545f = eVar;
    }

    public static C2737n f(String str, List list) {
        if (list == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C2737n c2737n = (C2737n) it.next();
            if (c2737n.f22543a.equals(str)) {
                return c2737n;
            }
        }
        return null;
    }

    public final void a(int i10, C2737n c2737n) throws C2661c {
        e(c2737n.f22543a);
        c2737n.f22544c = this;
        ((ArrayList) i()).add(i10 - 1, c2737n);
    }

    public final void b(C2737n c2737n) throws C2661c {
        e(c2737n.f22543a);
        c2737n.f22544c = this;
        ((ArrayList) i()).add(c2737n);
    }

    public final void c(C2737n c2737n) throws C2661c {
        String str = c2737n.f22543a;
        if (!HttpUrl.PATH_SEGMENT_ENCODE_SET_URI.equals(str) && f(str, this.e) != null) {
            throw new C2661c(Q.e("Duplicate '", str, "' qualifier"), 203);
        }
        c2737n.f22544c = this;
        c2737n.k().e(32, true);
        k().e(16, true);
        if ("xml:lang".equals(c2737n.f22543a)) {
            this.f22545f.e(64, true);
            ((ArrayList) m()).add(0, c2737n);
        } else {
            if (!"rdf:type".equals(c2737n.f22543a)) {
                ((ArrayList) m()).add(c2737n);
                return;
            }
            this.f22545f.e(128, true);
            ((ArrayList) m()).add(this.f22545f.c(64) ? 1 : 0, c2737n);
        }
    }

    public final Object clone() {
        k.e eVar;
        try {
            eVar = new k.e(k().f23122a);
        } catch (C2661c unused) {
            eVar = new k.e();
        }
        C2737n c2737n = new C2737n(this.f22543a, this.b, eVar);
        try {
            Iterator itP = p();
            while (itP.hasNext()) {
                c2737n.b((C2737n) ((C2737n) itP.next()).clone());
            }
            Iterator itQ = q();
            while (itQ.hasNext()) {
                c2737n.c((C2737n) ((C2737n) itQ.next()).clone());
            }
        } catch (C2661c unused2) {
        }
        return c2737n;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return k().c(Integer.MIN_VALUE) ? this.b.compareTo(((C2737n) obj).b) : this.f22543a.compareTo(((C2737n) obj).f22543a);
    }

    public final void e(String str) throws C2661c {
        if (!HttpUrl.PATH_SEGMENT_ENCODE_SET_URI.equals(str) && f(str, i()) != null) {
            throw new C2661c(Q.e("Duplicate property or field node '", str, "'"), 203);
        }
    }

    public final C2737n h(int i10) {
        return (C2737n) ((ArrayList) i()).get(i10 - 1);
    }

    public final List i() {
        if (this.d == null) {
            this.d = new ArrayList(0);
        }
        return this.d;
    }

    public final int j() {
        ArrayList arrayList = this.d;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    public final k.e k() {
        if (this.f22545f == null) {
            this.f22545f = new k.e();
        }
        return this.f22545f;
    }

    public final C2737n l(int i10) {
        return (C2737n) ((ArrayList) m()).get(i10 - 1);
    }

    public final List m() {
        if (this.e == null) {
            this.e = new ArrayList(0);
        }
        return this.e;
    }

    public final boolean n() {
        ArrayList arrayList = this.d;
        return arrayList != null && arrayList.size() > 0;
    }

    public final boolean o() {
        ArrayList arrayList = this.e;
        return arrayList != null && arrayList.size() > 0;
    }

    public final Iterator p() {
        return this.d != null ? ((ArrayList) i()).iterator() : Collections.EMPTY_LIST.listIterator();
    }

    public final Iterator q() {
        return this.e != null ? new a(((ArrayList) m()).iterator()) : Collections.EMPTY_LIST.iterator();
    }

    public final void r(C2737n c2737n) {
        k.e eVarK = k();
        if ("xml:lang".equals(c2737n.f22543a)) {
            eVarK.e(64, false);
        } else if ("rdf:type".equals(c2737n.f22543a)) {
            eVarK.e(128, false);
        }
        ((ArrayList) m()).remove(c2737n);
        if (this.e.isEmpty()) {
            eVarK.e(16, false);
            this.e = null;
        }
    }

    public final void s() {
        if (o()) {
            List listM = m();
            ArrayList arrayList = this.e;
            C2737n[] c2737nArr = (C2737n[]) ((ArrayList) listM).toArray(new C2737n[arrayList != null ? arrayList.size() : 0]);
            int i10 = 0;
            while (c2737nArr.length > i10 && ("xml:lang".equals(c2737nArr[i10].f22543a) || "rdf:type".equals(c2737nArr[i10].f22543a))) {
                c2737nArr[i10].s();
                i10++;
            }
            Arrays.sort(c2737nArr, i10, c2737nArr.length);
            ListIterator listIterator = this.e.listIterator();
            for (int i11 = 0; i11 < c2737nArr.length; i11++) {
                listIterator.next();
                listIterator.set(c2737nArr[i11]);
                c2737nArr[i11].s();
            }
        }
        if (n()) {
            if (!k().c(512)) {
                Collections.sort(this.d);
            }
            Iterator itP = p();
            while (itP.hasNext()) {
                ((C2737n) itP.next()).s();
            }
        }
    }
}
