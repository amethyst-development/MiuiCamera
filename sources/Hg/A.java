package Hg;

import Eg.C0843k;
import Eg.p0;
import af.InterfaceC1188e;
import af.InterfaceC1191h;
import bf.EnumC1371a;
import cf.AbstractC1446c;
import cf.InterfaceC1448e;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes6.dex */
public final class A<T> extends Ig.b<C> implements w<T>, InterfaceC0882e, Ig.k<T> {
    public static final /* synthetic */ AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(A.class, Object.class, "_state$volatile");
    private volatile /* synthetic */ Object _state$volatile;
    public int d;

    @InterfaceC1448e(c = "kotlinx.coroutines.flow.StateFlowImpl", f = "StateFlow.kt", l = {389, 401, 406}, m = "collect")
    public static final class a extends AbstractC1446c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public A f3563a;
        public InterfaceC0883f b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public C f3564c;
        public p0 d;
        public Object e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public /* synthetic */ Object f3565f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ A<T> f3566g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f3567h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(A<T> a10, InterfaceC1188e<? super a> interfaceC1188e) {
            super(interfaceC1188e);
            this.f3566g = a10;
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) throws Throwable {
            this.f3565f = obj;
            this.f3567h |= Integer.MIN_VALUE;
            this.f3566g.collect(null, this);
            return EnumC1371a.f11494a;
        }
    }

    public A(Object obj) {
        this._state$volatile = obj;
    }

    @Override // Ig.k
    public final InterfaceC0882e<T> a(InterfaceC1191h interfaceC1191h, int i10, Gg.a aVar) {
        return B.b(this, interfaceC1191h, i10, aVar);
    }

    public final boolean b(Object obj, Object obj2) {
        int i10;
        Object obj3;
        Ja.a aVar;
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e;
            Object obj4 = atomicReferenceFieldUpdater.get(this);
            if (obj != null && !kotlin.jvm.internal.l.a(obj4, obj)) {
                return false;
            }
            if (kotlin.jvm.internal.l.a(obj4, obj2)) {
                return true;
            }
            atomicReferenceFieldUpdater.set(this, obj2);
            int i11 = this.d;
            if ((i11 & 1) != 0) {
                this.d = i11 + 2;
                return true;
            }
            int i12 = i11 + 1;
            this.d = i12;
            Object obj5 = this.f3762a;
            We.s sVar = We.s.f9920a;
            while (true) {
                C[] cArr = (C[]) obj5;
                if (cArr != null) {
                    for (C c6 : cArr) {
                        if (c6 != null) {
                            AtomicReference<Object> atomicReference = c6.f3569a;
                            while (true) {
                                Object obj6 = atomicReference.get();
                                if (obj6 != null && obj6 != (aVar = B.b)) {
                                    Ja.a aVar2 = B.f3568a;
                                    if (obj6 != aVar2) {
                                        while (!atomicReference.compareAndSet(obj6, aVar2)) {
                                            if (atomicReference.get() != obj6) {
                                                break;
                                            }
                                        }
                                        ((C0843k) obj6).resumeWith(We.s.f9920a);
                                        break;
                                    }
                                    while (!atomicReference.compareAndSet(obj6, aVar)) {
                                        if (atomicReference.get() != obj6) {
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i10 = this.d;
                    if (i10 == i12) {
                        this.d = i12 + 1;
                        return true;
                    }
                    obj3 = this.f3762a;
                    We.s sVar2 = We.s.f9920a;
                }
                obj5 = obj3;
                i12 = i10;
            }
        }
    }

    /* JADX DEBUG: Duplicate block (B:89:0x015b) to fix multi-entry loop: BACK_EDGE: B:89:0x015b -> B:56:0x00d9 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:107:0x0029 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:111:0x00d9 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:26:0x0067 */
    /* JADX DEBUG: Multi-variable search result rejected for r11v10, resolved type: Hg.f */
    /* JADX DEBUG: Multi-variable search result rejected for r11v11, resolved type: Hg.f */
    /* JADX DEBUG: Multi-variable search result rejected for r11v12, resolved type: Hg.f */
    /* JADX DEBUG: Multi-variable search result rejected for r11v5, resolved type: Hg.f */
    /* JADX DEBUG: Multi-variable search result rejected for r11v6, resolved type: Hg.f */
    /* JADX DEBUG: Multi-variable search result rejected for r11v8, resolved type: Hg.f */
    /* JADX DEBUG: Multi-variable search result rejected for r5v17, resolved type: Hg.C */
    /* JADX DEBUG: Multi-variable search result rejected for r5v2, resolved type: Hg.C */
    /* JADX DEBUG: Multi-variable search result rejected for r5v26, resolved type: Hg.C */
    /* JADX DEBUG: Multi-variable search result rejected for r5v27, resolved type: Hg.C */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x00d9, code lost:
    
        if (We.s.f9920a == r4) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00f3, code lost:
    
        if (r0.equals(r12) == false) goto L66;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x0043: MOVE (r1 I:??[OBJECT, ARRAY]) = (r12 I:??[OBJECT, ARRAY]), block:B:17:0x0043 */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e1 A[Catch: all -> 0x0067, TryCatch #2 {all -> 0x0067, blocks: (B:56:0x00d9, B:58:0x00e1, B:61:0x00e8, B:62:0x00ec, B:64:0x00ef, B:75:0x0114, B:78:0x0124, B:79:0x013e, B:85:0x0150, B:88:0x0159, B:82:0x0145, B:84:0x014b, B:66:0x00f5, B:70:0x00fc, B:24:0x0063, B:55:0x00cb, B:50:0x00b5, B:52:0x00b9), top: B:107:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ef A[Catch: all -> 0x0067, TryCatch #2 {all -> 0x0067, blocks: (B:56:0x00d9, B:58:0x00e1, B:61:0x00e8, B:62:0x00ec, B:64:0x00ef, B:75:0x0114, B:78:0x0124, B:79:0x013e, B:85:0x0150, B:88:0x0159, B:82:0x0145, B:84:0x014b, B:66:0x00f5, B:70:0x00fc, B:24:0x0063, B:55:0x00cb, B:50:0x00b5, B:52:0x00b9), top: B:107:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x010e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0124 A[Catch: all -> 0x0067, TryCatch #2 {all -> 0x0067, blocks: (B:56:0x00d9, B:58:0x00e1, B:61:0x00e8, B:62:0x00ec, B:64:0x00ef, B:75:0x0114, B:78:0x0124, B:79:0x013e, B:85:0x0150, B:88:0x0159, B:82:0x0145, B:84:0x014b, B:66:0x00f5, B:70:0x00fc, B:24:0x0063, B:55:0x00cb, B:50:0x00b5, B:52:0x00b9), top: B:107:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v18, types: [Hg.C] */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v21, types: [Hg.C] */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v8, types: [Ig.c[], S extends Ig.c<?>[]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x0123 -> B:56:0x00d9). Please report as a decompilation issue!!! */
    @Override // Hg.InterfaceC0882e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object collect(InterfaceC0883f<? super T> interfaceC0883f, InterfaceC1188e<?> interfaceC1188e) throws Throwable {
        a aVar;
        Ig.c[] cVarArr;
        Ig.c cVar;
        A<T> a10;
        ?? r11;
        ?? r52;
        p0 p0Var;
        Object obj;
        p0 p0Var2;
        InterfaceC0883f interfaceC0883f2;
        Object andSet;
        Object obj2;
        A<T> a11;
        A<T> a12 = this;
        InterfaceC0883f<? super T> interfaceC0883f3 = interfaceC0883f;
        if (interfaceC1188e instanceof a) {
            aVar = (a) interfaceC1188e;
            int i10 = aVar.f3567h;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f3567h = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(a12, interfaceC1188e);
            }
        }
        Object obj3 = aVar.f3565f;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        C c6 = aVar.f3567h;
        try {
            if (c6 == 0) {
                We.l.b(obj3);
                synchronized (this) {
                    try {
                        Ig.c[] cVarArr2 = a12.f3762a;
                        if (cVarArr2 == null) {
                            C[] cArr = new C[2];
                            a12.f3762a = cArr;
                            cVarArr = cArr;
                        } else {
                            int i11 = a12.b;
                            int length = cVarArr2.length;
                            cVarArr = cVarArr2;
                            if (i11 >= length) {
                                Object[] objArrCopyOf = Arrays.copyOf(cVarArr2, cVarArr2.length * 2);
                                kotlin.jvm.internal.l.e(objArrCopyOf, "copyOf(...)");
                                a12.f3762a = (Ig.c[]) objArrCopyOf;
                                cVarArr = (Ig.c[]) objArrCopyOf;
                            }
                        }
                        int i12 = a12.f3763c;
                        do {
                            Ig.c cVar2 = cVarArr[i12];
                            cVar = cVar2;
                            if (cVar2 == null) {
                                C c10 = new C();
                                cVarArr[i12] = c10;
                                cVar = c10;
                            }
                            i12++;
                            if (i12 >= cVarArr.length) {
                                i12 = 0;
                            }
                        } while (!cVar.a(a12));
                        a12.f3763c = i12;
                        a12.b++;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                C c11 = (C) cVar;
                c6 = c11;
                if (interfaceC0883f3 instanceof E) {
                    aVar.f3563a = a12;
                    aVar.b = interfaceC0883f3;
                    aVar.f3564c = c11;
                    aVar.f3567h = 1;
                    c6 = c11;
                    if (((E) interfaceC0883f3).a(aVar) == enumC1371a) {
                        return enumC1371a;
                    }
                }
            } else if (c6 != 1) {
                try {
                    if (c6 == 2) {
                        obj = aVar.e;
                        p0Var = aVar.d;
                        C c12 = aVar.f3564c;
                        InterfaceC0883f interfaceC0883f4 = aVar.b;
                        a10 = aVar.f3563a;
                        We.l.b(obj3);
                        r52 = c12;
                        r11 = interfaceC0883f4;
                        p0Var2 = p0Var;
                        a12 = a10;
                        c6 = r52;
                        interfaceC0883f2 = r11;
                        AtomicReference<Object> atomicReference = c6.f3569a;
                        Ja.a aVar2 = B.f3568a;
                        andSet = atomicReference.getAndSet(aVar2);
                        kotlin.jvm.internal.l.c(andSet);
                        if (andSet == B.b) {
                        }
                        Object obj4 = e.get(a12);
                        if (p0Var2 != null) {
                        }
                        if (obj != null) {
                        }
                        if (obj4 != Ig.m.f3774a) {
                        }
                        aVar.f3563a = a12;
                        aVar.b = interfaceC0883f2;
                        aVar.f3564c = c6;
                        aVar.d = p0Var2;
                        aVar.e = obj4;
                        aVar.f3567h = 2;
                        if (interfaceC0883f2.emit(obj2, aVar) != enumC1371a) {
                        }
                    } else {
                        if (c6 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        obj = aVar.e;
                        p0 p0Var3 = aVar.d;
                        c6 = aVar.f3564c;
                        interfaceC0883f2 = aVar.b;
                        A<T> a13 = aVar.f3563a;
                        We.l.b(obj3);
                        p0Var2 = p0Var3;
                        a12 = a13;
                        Object obj42 = e.get(a12);
                        if (p0Var2 != null && !p0Var2.isActive()) {
                            throw p0Var2.t();
                        }
                        if (obj != null) {
                            c6 = c6;
                            interfaceC0883f2 = interfaceC0883f2;
                        }
                        obj2 = obj42 != Ig.m.f3774a ? null : obj42;
                        aVar.f3563a = a12;
                        aVar.b = interfaceC0883f2;
                        aVar.f3564c = c6;
                        aVar.d = p0Var2;
                        aVar.e = obj42;
                        aVar.f3567h = 2;
                        if (interfaceC0883f2.emit(obj2, aVar) != enumC1371a) {
                            return enumC1371a;
                        }
                        obj = obj42;
                        a10 = a12;
                        p0Var = p0Var2;
                        r52 = c6;
                        r11 = interfaceC0883f2;
                        p0Var2 = p0Var;
                        a12 = a10;
                        c6 = r52;
                        interfaceC0883f2 = r11;
                        AtomicReference<Object> atomicReference2 = c6.f3569a;
                        Ja.a aVar22 = B.f3568a;
                        andSet = atomicReference2.getAndSet(aVar22);
                        kotlin.jvm.internal.l.c(andSet);
                        if (andSet == B.b) {
                            aVar.f3563a = a12;
                            aVar.b = interfaceC0883f2;
                            aVar.f3564c = c6;
                            aVar.d = p0Var2;
                            aVar.e = obj;
                            aVar.f3567h = 3;
                            C0843k c0843k = new C0843k(1, Ae.b.m(aVar));
                            c0843k.s();
                            AtomicReference<Object> atomicReference3 = c6.f3569a;
                            while (true) {
                                if (atomicReference3.compareAndSet(aVar22, c0843k)) {
                                    break;
                                }
                                if (atomicReference3.get() != aVar22) {
                                    c0843k.resumeWith(We.s.f9920a);
                                    break;
                                }
                            }
                            Object objQ = c0843k.q();
                            if (objQ == EnumC1371a.f11494a) {
                                if (objQ == enumC1371a) {
                                    return enumC1371a;
                                }
                            }
                        }
                        Object obj422 = e.get(a12);
                        if (p0Var2 != null) {
                            throw p0Var2.t();
                        }
                        if (obj != null) {
                        }
                        if (obj422 != Ig.m.f3774a) {
                        }
                        aVar.f3563a = a12;
                        aVar.b = interfaceC0883f2;
                        aVar.f3564c = c6;
                        aVar.d = p0Var2;
                        aVar.e = obj422;
                        aVar.f3567h = 2;
                        if (interfaceC0883f2.emit(obj2, aVar) != enumC1371a) {
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    a12 = a11;
                    synchronized (a12) {
                        try {
                            int i13 = a12.b - 1;
                            a12.b = i13;
                            if (i13 == 0) {
                                a12.f3763c = 0;
                            }
                            kotlin.jvm.internal.l.d(c6, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                            c6.f3569a.set(null);
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                    throw th;
                }
            } else {
                C c13 = aVar.f3564c;
                interfaceC0883f3 = aVar.b;
                a12 = aVar.f3563a;
                We.l.b(obj3);
                c6 = c13;
            }
            p0Var2 = (p0) aVar.getContext().get(p0.a.f2475a);
            interfaceC0883f2 = interfaceC0883f3;
            obj = null;
            Object obj4222 = e.get(a12);
            if (p0Var2 != null) {
            }
            if (obj != null) {
            }
            if (obj4222 != Ig.m.f3774a) {
            }
            aVar.f3563a = a12;
            aVar.b = interfaceC0883f2;
            aVar.f3564c = c6;
            aVar.d = p0Var2;
            aVar.e = obj4222;
            aVar.f3567h = 2;
            if (interfaceC0883f2.emit(obj2, aVar) != enumC1371a) {
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    @Override // Hg.w
    public final boolean compareAndSet(T t10, T t11) {
        Ja.a aVar = Ig.m.f3774a;
        if (t10 == null) {
            t10 = (T) aVar;
        }
        if (t11 == null) {
            t11 = (T) aVar;
        }
        return b(t10, t11);
    }

    @Override // Hg.InterfaceC0883f
    public final Object emit(T t10, InterfaceC1188e<? super We.s> interfaceC1188e) {
        setValue(t10);
        return We.s.f9920a;
    }

    @Override // Hg.w, Hg.z
    public final T getValue() {
        Ja.a aVar = Ig.m.f3774a;
        T t10 = (T) e.get(this);
        if (t10 == aVar) {
            return null;
        }
        return t10;
    }

    @Override // Hg.w
    public final void setValue(T t10) {
        if (t10 == null) {
            t10 = (T) Ig.m.f3774a;
        }
        b(null, t10);
    }
}
