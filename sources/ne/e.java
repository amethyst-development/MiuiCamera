package ne;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import ie.C2772a;
import ie.C2773b;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import ke.C2849a;
import ke.g;
import le.EnumC2904a;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26796a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f26797c;
    public final ArrayList d;
    public final ArrayList e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicInteger f26798f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public volatile ThreadPoolExecutor f26799g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicInteger f26800h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public g f26801i;

    public e() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        this.f26796a = 5;
        this.f26798f = new AtomicInteger();
        this.f26800h = new AtomicInteger();
        this.b = arrayList;
        this.f26797c = arrayList2;
        this.d = arrayList3;
        this.e = arrayList4;
    }

    public final synchronized void a(C2772a c2772a) {
        try {
            oe.e eVar = new oe.e(c2772a, this.f26801i);
            if (this.f26797c.size() - this.f26798f.get() < this.f26796a) {
                this.f26797c.add(eVar);
                ((ThreadPoolExecutor) c()).execute(eVar);
            } else {
                this.b.add(eVar);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void b(@NonNull C2772a c2772a, @NonNull ArrayList arrayList, @NonNull ArrayList arrayList2) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            oe.e eVar = (oe.e) it.next();
            C2772a c2772a2 = eVar.b;
            if (c2772a2 == c2772a || c2772a2.b == c2772a.b) {
                if (!eVar.f27236f && !eVar.f27237g) {
                    it.remove();
                    arrayList.add(eVar);
                    return;
                }
                return;
            }
        }
        for (oe.e eVar2 : this.f26797c) {
            C2772a c2772a3 = eVar2.b;
            if (c2772a3 == c2772a || c2772a3.b == c2772a.b) {
                arrayList.add(eVar2);
                arrayList2.add(eVar2);
                return;
            }
        }
        for (oe.e eVar3 : this.d) {
            C2772a c2772a4 = eVar3.b;
            if (c2772a4 == c2772a || c2772a4.b == c2772a.b) {
                arrayList.add(eVar3);
                arrayList2.add(eVar3);
                return;
            }
        }
    }

    public final synchronized ExecutorService c() {
        try {
            if (this.f26799g == null) {
                this.f26799g = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), new je.c("OkDownload Download"));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f26799g;
    }

    public final synchronized void d(@NonNull ArrayList arrayList, @NonNull ArrayList arrayList2) {
        try {
            arrayList2.size();
            if (!arrayList2.isEmpty()) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    oe.e eVar = (oe.e) it.next();
                    if (!eVar.e()) {
                        arrayList.remove(eVar);
                    }
                }
            }
            arrayList.size();
            if (!arrayList.isEmpty()) {
                if (arrayList.size() <= 1) {
                    C2773b.a().b.f26779a.d(((oe.e) arrayList.get(0)).b, EnumC2904a.f23876c, null);
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(((oe.e) it2.next()).b);
                    }
                    C2773b.a().b.a(arrayList3);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e(@NonNull C2772a c2772a) {
        String strA;
        if (!c2772a.f22746j) {
            return false;
        }
        g gVar = C2773b.a().f22769c;
        ke.c cVar = gVar.get(c2772a.b);
        String str = c2772a.f22752p.f27257a;
        File file = c2772a.f22754r;
        File fileJ = c2772a.j();
        ie.d dVar = ie.d.f22778a;
        ie.d dVar2 = ie.d.f22779c;
        long length = 0;
        if (cVar != null) {
            if (cVar.f23329i || cVar.d() > 0) {
                if (fileJ != null && fileJ.equals(cVar.c()) && fileJ.exists() && cVar.e() == cVar.d()) {
                    dVar2 = dVar;
                } else {
                    ie.d dVar3 = ie.d.b;
                    if ((str == null && cVar.c() != null && cVar.c().exists()) || (fileJ != null && fileJ.equals(cVar.c()) && fileJ.exists())) {
                        dVar2 = dVar3;
                    }
                }
            }
        } else if (!gVar.d() && !gVar.g(c2772a.b) && ((fileJ != null && fileJ.exists()) || ((strA = gVar.a(c2772a.f22741c)) != null && new File(file, strA).exists()))) {
        }
        if (dVar2 != dVar) {
            return false;
        }
        if (c2772a.f22752p.f27257a == null) {
            C2773b.a().f22771g.getClass();
            String strA2 = C2773b.a().f22769c.a(c2772a.f22741c);
            if (strA2 == null) {
                return false;
            }
            c2772a.f22752p.f27257a = strA2;
        }
        oe.g gVar2 = C2773b.a().f22771g;
        g gVar3 = this.f26801i;
        gVar2.getClass();
        gVar3.getClass();
        ke.c cVar2 = new ke.c(c2772a.f22741c, c2772a.f22752p.f27257a, c2772a.b, c2772a.f22754r);
        if (c2772a.d.getScheme().equals("content")) {
            length = je.d.a(c2772a.d);
        } else {
            File fileJ2 = c2772a.j();
            if (fileJ2 == null) {
                c2772a.toString();
            } else {
                length = fileJ2.length();
            }
        }
        long j10 = length;
        cVar2.f23327g.add(new C2849a(0L, j10, j10));
        c2772a.e = cVar2;
        C2773b.a().b.f26779a.d(c2772a, EnumC2904a.f23875a, null);
        return true;
    }

    public final boolean f(@NonNull C2772a c2772a, @NonNull Collection collection) {
        C3038b c3038b = C2773b.a().b;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            oe.e eVar = (oe.e) it.next();
            if (!eVar.f27236f) {
                if (eVar.b.equals(c2772a)) {
                    if (!eVar.f27237g) {
                        c3038b.f26779a.d(c2772a, EnumC2904a.e, null);
                        return true;
                    }
                    int i10 = c2772a.b;
                    this.e.add(eVar);
                    it.remove();
                    return false;
                }
                File fileJ = eVar.b.j();
                File fileJ2 = c2772a.j();
                if (fileJ != null && fileJ2 != null && fileJ.equals(fileJ2)) {
                    c3038b.f26779a.d(c2772a, EnumC2904a.d, null);
                    return true;
                }
            }
        }
        return false;
    }

    public final synchronized boolean g(@NonNull C2772a c2772a) {
        C2772a c2772a2;
        File fileJ;
        C2772a c2772a3;
        File fileJ2;
        int i10 = c2772a.b;
        File fileJ3 = c2772a.j();
        if (fileJ3 == null) {
            return false;
        }
        for (oe.e eVar : this.d) {
            if (!eVar.f27236f && (c2772a3 = eVar.b) != c2772a && (fileJ2 = c2772a3.j()) != null && fileJ3.equals(fileJ2)) {
                return true;
            }
        }
        for (oe.e eVar2 : this.f26797c) {
            if (!eVar2.f27236f && (c2772a2 = eVar2.b) != c2772a && (fileJ = c2772a2.j()) != null && fileJ3.equals(fileJ)) {
                return true;
            }
        }
        return false;
    }

    public final synchronized void h() {
        try {
            if (this.f26800h.get() > 0) {
                return;
            }
            if (this.f26797c.size() - this.f26798f.get() >= this.f26796a) {
                return;
            }
            if (this.b.isEmpty()) {
                return;
            }
            Iterator it = this.b.iterator();
            while (it.hasNext()) {
                oe.e eVar = (oe.e) it.next();
                it.remove();
                C2772a c2772a = eVar.b;
                if (g(c2772a)) {
                    C2773b.a().b.f26779a.d(c2772a, EnumC2904a.d, null);
                } else {
                    this.f26797c.add(eVar);
                    ((ThreadPoolExecutor) c()).execute(eVar);
                    if (this.f26797c.size() - this.f26798f.get() >= this.f26796a) {
                        return;
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
