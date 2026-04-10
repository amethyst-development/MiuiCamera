package S6;

import J6.AbstractC0891a;
import J6.AbstractC0892b;
import J6.f;
import J6.g;
import R6.C1044f;
import R6.q;
import b7.i;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0892b f8393a;
    public final f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractC0891a f8394c;
    public final List<C1044f> d;
    public final C1044f e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b[] f8395f;

    public a(g gVar, AbstractC0892b abstractC0892b) {
        b[] bVarArr;
        this.f8393a = abstractC0892b;
        this.f8394c = gVar.f3950c.d();
        this.b = gVar.f3950c;
        RuntimeException runtimeException = c.e;
        if (runtimeException != null) {
            throw runtimeException;
        }
        c cVar = c.d;
        Class<?> cls = abstractC0892b.f3941a.f3983a;
        Object[] objArrA = cVar.a(cls);
        C1044f c1044f = null;
        if (objArrA == null) {
            bVarArr = null;
        } else {
            bVarArr = new b[objArrA.length];
            for (int i10 = 0; i10 < objArrA.length; i10++) {
                try {
                    try {
                        bVarArr[i10] = new b((Class) cVar.f8399c.invoke(objArrA[i10], null), (String) cVar.b.invoke(objArrA[i10], null), 0);
                    } catch (Exception e) {
                        throw new IllegalArgumentException(String.format("Failed to access type of field #%d (of %d) of Record type %s", Integer.valueOf(i10), Integer.valueOf(objArrA.length), i.z(cls)), e);
                    }
                } catch (Exception e2) {
                    throw new IllegalArgumentException(String.format("Failed to access name of field #%d (of %d) of Record type %s", Integer.valueOf(i10), Integer.valueOf(objArrA.length), i.z(cls)), e2);
                }
            }
        }
        this.f8395f = bVarArr;
        if (bVarArr == null) {
            this.d = ((q) abstractC0892b).e.g().b;
            this.e = null;
            return;
        }
        int length = bVarArr.length;
        if (length != 0) {
            List<C1044f> list = ((q) abstractC0892b).e.g().b;
            this.d = list;
            Iterator<C1044f> it = list.iterator();
            loop0: while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C1044f next = it.next();
                if (next.d.getParameterCount() == length) {
                    for (int i11 = 0; i11 < length; i11++) {
                        if (!next.u(i11).equals((Class) this.f8395f[i11].b)) {
                            break;
                        }
                    }
                    c1044f = next;
                    break loop0;
                }
            }
        } else {
            c1044f = ((q) abstractC0892b).e.g().f8222a;
            this.d = Collections.singletonList(c1044f);
        }
        if (c1044f == null) {
            throw new IllegalArgumentException("Failed to find the canonical Record constructor of type " + i.r(this.f8393a.f3941a));
        }
        this.e = c1044f;
    }
}
