package Vg;

import f8.C2347b;
import g8.C2637a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes6.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f9430a;
    public final Object b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public e() {
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        C2637a c2637a = new C2637a();
        c2637a.f22220a = new TreeMap<>();
        arrayList.add(c2637a);
        c();
    }

    public void a(C2347b exifInterface) {
        kotlin.jvm.internal.l.f(exifInterface, "exifInterface");
        if (this.f9430a) {
            for (g8.c cVar : (ArrayList) this.b) {
                if (cVar.a()) {
                    cVar.b(exifInterface);
                }
            }
        }
    }

    public void b() {
        this.f9430a = true;
    }

    public void c() {
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            if (((g8.c) it.next()).a()) {
                this.f9430a = true;
                return;
            }
        }
        this.f9430a = false;
    }

    public void d() {
        this.f9430a = false;
    }

    public void e() {
        this.f9430a = false;
    }

    public void f(char c6) {
        o oVar = (o) this.b;
        oVar.a(oVar.b, 1);
        char[] cArr = oVar.f9439a;
        int i10 = oVar.b;
        oVar.b = i10 + 1;
        cArr[i10] = c6;
    }

    public void g(String v2) {
        kotlin.jvm.internal.l.f(v2, "v");
        ((o) this.b).c(v2);
    }

    public void h() {
    }

    public void i() {
    }

    public e(o oVar) {
        this.b = oVar;
        this.f9430a = true;
    }
}
