package z6;

import A.C0644w3;
import G6.b;
import java.io.IOException;
import java.io.StringReader;
import java.io.Writer;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.util.concurrent.ConcurrentHashMap;
import z6.AbstractC3745f;
import z6.AbstractC3748i;

/* JADX INFO: renamed from: z6.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C3743d extends AbstractC3758s {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f30568i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f30569j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f30570k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C6.j f30571l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient G6.b f30572a;
    public final transient G6.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f30573c;
    public final int d;
    public final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public AbstractC3752m f30574f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C6.j f30575g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final char f30576h;

    static {
        int iC = 0;
        for (int i10 : t.i.b(4)) {
            if (i10 != 1 && i10 != 2 && i10 != 3 && i10 != 4) {
                throw null;
            }
            iC |= C0644w3.c(i10);
        }
        f30568i = iC;
        int i11 = 0;
        for (AbstractC3748i.a aVar : AbstractC3748i.a.values()) {
            if (aVar.f30611a) {
                i11 |= aVar.b;
            }
        }
        f30569j = i11;
        int i12 = 0;
        for (AbstractC3745f.a aVar2 : AbstractC3745f.a.values()) {
            if (aVar2.f30588a) {
                i12 |= aVar2.b;
            }
        }
        f30570k = i12;
        f30571l = I6.e.f3707h;
    }

    public C3743d(J6.t tVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f30572a = new G6.b((((int) jCurrentTimeMillis) + ((int) (jCurrentTimeMillis >>> 32))) | 1);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        this.b = new G6.a((((int) jCurrentTimeMillis2) + ((int) (jCurrentTimeMillis2 >>> 32))) | 1);
        this.f30573c = f30568i;
        this.d = f30569j;
        this.e = f30570k;
        this.f30575g = f30571l;
        this.f30574f = tVar;
        this.f30576h = '\"';
    }

    public C6.b a(Object obj) {
        return new C6.b(obj, !false);
    }

    public C6.c b(C6.b bVar, boolean z4) {
        if (bVar == null) {
            bVar = C6.b.f1674c;
        }
        return new C6.c(c(), bVar, z4);
    }

    public I6.a c() {
        SoftReference<I6.a> softReference;
        if (!C0644w3.b(4, this.f30573c)) {
            return new I6.a();
        }
        ThreadLocal<SoftReference<I6.a>> threadLocal = I6.b.b;
        SoftReference<I6.a> softReference2 = threadLocal.get();
        I6.a aVar = softReference2 == null ? null : softReference2.get();
        if (aVar == null) {
            aVar = new I6.a();
            I6.o oVar = I6.b.f3702a;
            if (oVar != null) {
                ReferenceQueue<I6.a> referenceQueue = oVar.b;
                softReference = new SoftReference<>(aVar, referenceQueue);
                ConcurrentHashMap concurrentHashMap = oVar.f3727a;
                concurrentHashMap.put(softReference, Boolean.TRUE);
                while (true) {
                    SoftReference softReference3 = (SoftReference) referenceQueue.poll();
                    if (softReference3 == null) {
                        break;
                    }
                    concurrentHashMap.remove(softReference3);
                }
            } else {
                softReference = new SoftReference<>(aVar);
            }
            threadLocal.set(softReference);
        }
        return aVar;
    }

    public AbstractC3745f d(Writer writer) throws IOException {
        F6.i iVar = new F6.i(b(a(writer), false), this.e, this.f30574f, writer, this.f30576h);
        C6.j jVar = this.f30575g;
        if (jVar != f30571l) {
            iVar.f2767j = jVar;
        }
        return iVar;
    }

    public AbstractC3748i e(String str) throws IOException {
        int length = str.length();
        if (length > 32768) {
            StringReader stringReader = new StringReader(str);
            C6.c cVarB = b(a(stringReader), false);
            AbstractC3752m abstractC3752m = this.f30574f;
            int i10 = this.f30573c;
            G6.b bVar = this.f30572a;
            return new F6.g(cVarB, this.d, stringReader, abstractC3752m, new G6.b(bVar, i10, bVar.f3050c, bVar.b.get()));
        }
        C6.c cVarB2 = b(a(str), true);
        C6.c.a(cVarB2.f1680h);
        char[] cArrB = cVarB2.e.b(0, length);
        cVarB2.f1680h = cArrB;
        str.getChars(0, length, cArrB, 0);
        AbstractC3752m abstractC3752m2 = this.f30574f;
        int i11 = this.f30573c;
        G6.b bVar2 = this.f30572a;
        b.C0041b c0041b = bVar2.b.get();
        return new F6.g(cVarB2, this.d, abstractC3752m2, new G6.b(bVar2, i11, bVar2.f3050c, c0041b), cArrB, 0, 0 + length, true);
    }

    public AbstractC3752m f() {
        return this.f30574f;
    }
}
