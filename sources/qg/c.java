package qg;

import A.C0594m2;
import A.W;
import Ag.h;
import Cg.p;
import ag.C1196c;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import o5.C3085a;
import rg.AbstractC3261h;

/* JADX INFO: loaded from: classes6.dex */
public class c implements qg.l {
    public static final String d = p.m0(c.class.getCanonicalName(), "");
    public static final a e = new a("NO_LOCKS", qg.b.f27751a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final qg.k f27752a;
    public final d.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f27753c;

    public static class a extends c {
        @Override // qg.c
        public final m h(Object obj, String str) {
            return new m(null, true);
        }
    }

    public static class b<K, V> extends C0389c<K, V> implements InterfaceC3195a<K, V> {
        public static /* synthetic */ void a(int i10) {
            String str = i10 != 3 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i10 != 3 ? 3 : 2];
            if (i10 == 1) {
                objArr[0] = "map";
            } else if (i10 == 2) {
                objArr[0] = "computation";
            } else if (i10 != 3) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNotNullValuesBasedOnMemoizedFunction";
            }
            if (i10 != 3) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNotNullValuesBasedOnMemoizedFunction";
            } else {
                objArr[1] = "computeIfAbsent";
            }
            if (i10 == 2) {
                objArr[2] = "computeIfAbsent";
            } else if (i10 != 3) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 == 3) {
                throw new IllegalStateException(str2);
            }
        }
    }

    /* JADX INFO: renamed from: qg.c$c, reason: collision with other inner class name */
    public static class C0389c<K, V> extends j<e<K, V>, V> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0389c(c cVar, ConcurrentHashMap concurrentHashMap) {
            super(cVar, concurrentHashMap, new qg.f());
            if (cVar == null) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "storageManager", "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNullableValuesBasedOnMemoizedFunction", "<init>"));
            }
        }
    }

    public interface d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f27754a = new a();

        public static class a implements d {
        }
    }

    public static class e<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C1196c f27755a;
        public final Lambda b;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: lf.a */
        /* JADX WARN: Multi-variable type inference failed */
        public e(C1196c c1196c, InterfaceC2906a interfaceC2906a) {
            this.f27755a = c1196c;
            this.b = (Lambda) interfaceC2906a;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && e.class == obj.getClass() && this.f27755a.equals(((e) obj).f27755a);
        }

        public final int hashCode() {
            return this.f27755a.hashCode();
        }
    }

    public static class f<T> implements qg.j<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f27756a;
        public final InterfaceC2906a<? extends T> b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile Object f27757c;

        public f(c cVar, InterfaceC2906a<? extends T> interfaceC2906a) {
            if (cVar == null) {
                a(0);
                throw null;
            }
            if (interfaceC2906a == null) {
                a(1);
                throw null;
            }
            this.f27757c = l.f27760a;
            this.f27756a = cVar;
            this.b = interfaceC2906a;
        }

        public static /* synthetic */ void a(int i10) {
            String str = (i10 == 2 || i10 == 3) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i10 == 2 || i10 == 3) ? 2 : 3];
            if (i10 == 1) {
                objArr[0] = "computable";
            } else if (i10 == 2 || i10 == 3) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
            } else {
                objArr[0] = "storageManager";
            }
            if (i10 == 2) {
                objArr[1] = "recursionDetected";
            } else if (i10 != 3) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
            } else {
                objArr[1] = "renderDebugInformation";
            }
            if (i10 != 2 && i10 != 3) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 != 2 && i10 != 3) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        public void b(T t10) {
        }

        public m<T> c(boolean z4) {
            m<T> mVarH = this.f27756a.h(null, "in a lazy value");
            if (mVarH != null) {
                return mVarH;
            }
            a(2);
            throw null;
        }

        /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0038  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0046 A[Catch: all -> 0x0022, TRY_LEAVE, TryCatch #0 {all -> 0x0022, blocks: (B:7:0x0011, B:9:0x0017, B:16:0x002a, B:18:0x0035, B:20:0x003a, B:22:0x0043, B:23:0x0046, B:27:0x0055, B:29:0x005b, B:31:0x005f, B:32:0x0066, B:33:0x006d, B:34:0x006e, B:35:0x0074, B:24:0x0048), top: B:38:0x0011, inners: #1 }] */
        @Override // lf.InterfaceC2906a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public T invoke() throws Throwable {
            T t10 = (T) this.f27757c;
            if (!(t10 instanceof l)) {
                Ag.h.a(t10);
                return t10;
            }
            this.f27756a.f27752a.lock();
            try {
                T tInvoke = (T) this.f27757c;
                if (tInvoke instanceof l) {
                    l lVar = l.b;
                    l lVar2 = l.f27761c;
                    if (tInvoke == lVar) {
                        this.f27757c = lVar2;
                        m<T> mVarC = c(true);
                        if (!mVarC.b) {
                            tInvoke = mVarC.f27762a;
                        } else if (tInvoke == lVar2) {
                            m<T> mVarC2 = c(false);
                            if (mVarC2.b) {
                                this.f27757c = lVar;
                                try {
                                    tInvoke = this.b.invoke();
                                    b(tInvoke);
                                    this.f27757c = tInvoke;
                                } catch (Throwable th2) {
                                    if (Ag.d.n(th2)) {
                                        this.f27757c = l.f27760a;
                                        throw th2;
                                    }
                                    if (this.f27757c == lVar) {
                                        this.f27757c = new h.b(th2);
                                    }
                                    this.f27756a.b.getClass();
                                    throw th2;
                                }
                            } else {
                                tInvoke = mVarC2.f27762a;
                            }
                        }
                    }
                } else {
                    Ag.h.a(tInvoke);
                }
                return tInvoke;
            } finally {
                this.f27756a.f27752a.unlock();
            }
        }
    }

    public static abstract class g<T> extends f<T> {
        public volatile Ib.c d;

        /* JADX DEBUG: Class process forced to load method for inline: qg.e.a(int):void */
        @Override // qg.c.f
        public final void b(T t10) {
            Ib.c cVar = new Ib.c();
            cVar.f3741a = t10;
            cVar.b = Thread.currentThread();
            this.d = cVar;
            try {
                qg.e eVar = (qg.e) this;
                if (t10 != null) {
                    eVar.f27763f.invoke(t10);
                } else {
                    qg.e.a(2);
                    throw null;
                }
            } finally {
                this.d = null;
            }
        }

        @Override // qg.c.f, lf.InterfaceC2906a
        public T invoke() {
            Ib.c cVar = this.d;
            if (cVar == null || ((Thread) cVar.b) != Thread.currentThread()) {
                return (T) super.invoke();
            }
            if (((Thread) cVar.b) == Thread.currentThread()) {
                return (T) cVar.f3741a;
            }
            throw new IllegalStateException("No value in this thread (hasValue should be checked before)");
        }
    }

    public static class h<T> extends f<T> implements qg.i<T> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(c cVar, InterfaceC2906a<? extends T> interfaceC2906a) {
            super(cVar, interfaceC2906a);
            if (cVar == null) {
                a(0);
                throw null;
            }
            if (interfaceC2906a != null) {
            } else {
                a(1);
                throw null;
            }
        }

        public static /* synthetic */ void a(int i10) {
            String str = i10 != 2 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i10 != 2 ? 3 : 2];
            if (i10 == 1) {
                objArr[0] = "computable";
            } else if (i10 != 2) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValue";
            }
            if (i10 != 2) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValue";
            } else {
                objArr[1] = "invoke";
            }
            if (i10 != 2) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 == 2) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // qg.c.f, lf.InterfaceC2906a
        public final T invoke() {
            T t10 = (T) super.invoke();
            if (t10 != null) {
                return t10;
            }
            a(2);
            throw null;
        }
    }

    public static abstract class i<T> extends g<T> implements qg.i<T> {
        public static /* synthetic */ void a(int i10) {
            String str = i10 != 2 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i10 != 2 ? 3 : 2];
            if (i10 == 1) {
                objArr[0] = "computable";
            } else if (i10 != 2) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
            }
            if (i10 != 2) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
            } else {
                objArr[1] = "invoke";
            }
            if (i10 != 2) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 == 2) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // qg.c.g, qg.c.f, lf.InterfaceC2906a
        public final T invoke() {
            T t10 = (T) super.invoke();
            if (t10 != null) {
                return t10;
            }
            a(2);
            throw null;
        }
    }

    public static class j<K, V> implements qg.h<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f27758a;
        public final ConcurrentHashMap b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final lf.l<? super K, ? extends V> f27759c;

        public j(c cVar, ConcurrentHashMap concurrentHashMap, lf.l lVar) {
            if (cVar == null) {
                a(0);
                throw null;
            }
            this.f27758a = cVar;
            this.b = concurrentHashMap;
            this.f27759c = lVar;
        }

        public static /* synthetic */ void a(int i10) {
            String str = (i10 == 3 || i10 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i10 == 3 || i10 == 4) ? 2 : 3];
            if (i10 == 1) {
                objArr[0] = "map";
            } else if (i10 == 2) {
                objArr[0] = "compute";
            } else if (i10 == 3 || i10 == 4) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
            } else {
                objArr[0] = "storageManager";
            }
            if (i10 == 3) {
                objArr[1] = "recursionDetected";
            } else if (i10 != 4) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
            } else {
                objArr[1] = "raceCondition";
            }
            if (i10 != 3 && i10 != 4) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 != 3 && i10 != 4) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        public final AssertionError b(K k10, Object obj) {
            AssertionError assertionError = new AssertionError("Race condition detected on input " + k10 + ". Old value is " + obj + " under " + this.f27758a);
            c.i(assertionError);
            return assertionError;
        }

        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:70:0x0063 */
        /* JADX DEBUG: Finally have unexpected throw blocks count: 4, expect 1 */
        /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: java.util.concurrent.ConcurrentHashMap */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // lf.l
        public V invoke(K k10) throws Throwable {
            ConcurrentHashMap concurrentHashMap = this.b;
            V v2 = (V) concurrentHashMap.get(k10);
            l lVar = l.b;
            Object obj = Ag.h.f989a;
            RuntimeException runtimeException = (V) null;
            if (v2 != null && v2 != lVar) {
                Ag.h.a(v2);
                if (v2 == obj) {
                    return null;
                }
                return v2;
            }
            c cVar = this.f27758a;
            qg.k kVar = cVar.f27752a;
            qg.k kVar2 = cVar.f27752a;
            kVar.lock();
            try {
                Object obj2 = concurrentHashMap.get(k10);
                l lVar2 = l.f27761c;
                if (obj2 == lVar) {
                    m mVarH = cVar.h(k10, "");
                    if (mVarH == null) {
                        a(3);
                        throw null;
                    }
                    if (!mVarH.b) {
                        V v10 = (V) mVarH.f27762a;
                        kVar2.unlock();
                        return v10;
                    }
                    obj2 = lVar2;
                }
                if (obj2 == lVar2) {
                    m mVarH2 = cVar.h(k10, "");
                    if (mVarH2 == null) {
                        a(3);
                        throw null;
                    }
                    if (!mVarH2.b) {
                        V v11 = (V) mVarH2.f27762a;
                        kVar2.unlock();
                        return v11;
                    }
                }
                if (obj2 != null) {
                    Ag.h.a(obj2);
                    Object obj3 = runtimeException;
                    if (obj2 != obj) {
                        obj3 = (V) obj2;
                    }
                    kVar2.unlock();
                    return (V) obj3;
                }
                try {
                    concurrentHashMap.put(k10, lVar);
                    V vInvoke = this.f27759c.invoke(k10);
                    if (vInvoke != null) {
                        obj = vInvoke;
                    }
                    Object objPut = concurrentHashMap.put(k10, obj);
                    if (objPut == lVar) {
                        kVar2.unlock();
                        return vInvoke;
                    }
                    runtimeException = (V) b(k10, objPut);
                    throw runtimeException;
                } catch (Throwable th2) {
                    if (Ag.d.n(th2)) {
                        concurrentHashMap.remove(k10);
                        throw th2;
                    }
                    d.a aVar = cVar.b;
                    if (th2 == runtimeException) {
                        aVar.getClass();
                        throw th2;
                    }
                    Object objPut2 = concurrentHashMap.put(k10, new h.b(th2));
                    if (objPut2 != lVar) {
                        throw b(k10, objPut2);
                    }
                    aVar.getClass();
                    throw th2;
                }
            } catch (Throwable th3) {
                kVar2.unlock();
                throw th3;
            }
        }
    }

    public static class k<K, V> extends j<K, V> implements qg.g<K, V> {
        @Override // qg.c.j, lf.l
        public final V invoke(K k10) {
            V v2 = (V) super.invoke(k10);
            if (v2 != null) {
                return v2;
            }
            throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunctionToNotNull", "invoke"));
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final l f27760a;
        public static final l b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final l f27761c;
        public static final /* synthetic */ l[] d;

        static {
            l lVar = new l("NOT_COMPUTED", 0);
            f27760a = lVar;
            l lVar2 = new l("COMPUTING", 1);
            b = lVar2;
            l lVar3 = new l("RECURSION_WAS_DETECTED", 2);
            f27761c = lVar3;
            d = new l[]{lVar, lVar2, lVar3};
        }

        public l() {
            throw null;
        }

        public static l valueOf(String str) {
            return (l) Enum.valueOf(l.class, str);
        }

        public static l[] values() {
            return (l[]) d.clone();
        }
    }

    public static class m<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T f27762a;
        public final boolean b;

        public m(T t10, boolean z4) {
            this.f27762a = t10;
            this.b = z4;
        }

        public final String toString() {
            return this.b ? "FALL_THROUGH" : String.valueOf(this.f27762a);
        }
    }

    public c() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public c(String str) {
        this(str, new C3085a(0));
    }

    public static void i(AssertionError assertionError) {
        StackTraceElement[] stackTrace = assertionError.getStackTrace();
        int length = stackTrace.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                i10 = -1;
                break;
            } else if (!stackTrace[i10].getClassName().startsWith(d)) {
                break;
            } else {
                i10++;
            }
        }
        List listSubList = Arrays.asList(stackTrace).subList(i10, length);
        assertionError.setStackTrace((StackTraceElement[]) listSubList.toArray(new StackTraceElement[listSubList.size()]));
    }

    @Override // qg.l
    public final qg.e a(AbstractC3261h.b bVar, AbstractC3261h.c cVar, AbstractC3261h.d dVar) {
        return new qg.e(this, bVar, cVar, dVar);
    }

    @Override // qg.l
    public final j b(lf.l lVar) {
        return new j(this, new ConcurrentHashMap(3, 1.0f, 2), lVar);
    }

    @Override // qg.l
    public final k c(lf.l lVar) {
        return new k(this, new ConcurrentHashMap(3, 1.0f, 2), lVar);
    }

    @Override // qg.l
    public final f d(InterfaceC2906a interfaceC2906a) {
        return new f(this, interfaceC2906a);
    }

    @Override // qg.l
    public final h e(InterfaceC2906a interfaceC2906a) {
        if (interfaceC2906a != null) {
            return new h(this, interfaceC2906a);
        }
        Object[] objArr = new Object[3];
        switch (23) {
            case 8:
                objArr[0] = "exceptionHandlingStrategy";
                break;
            case 9:
            case 11:
            case 14:
            case 16:
            case 19:
            case 21:
                objArr[0] = "compute";
                break;
            case 10:
            case 13:
            case 20:
            case 37:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager";
                break;
            case 12:
            case 17:
            case 25:
            case 27:
                objArr[0] = "onRecursiveCall";
                break;
            case 15:
            case 18:
            case 22:
                objArr[0] = "map";
                break;
            case 23:
            case 24:
            case 26:
            case 28:
            case 30:
            case 31:
            case 32:
            case 34:
                objArr[0] = "computable";
                break;
            case 29:
            case 33:
                objArr[0] = "postCompute";
                break;
            case 35:
                objArr[0] = "source";
                break;
            case 36:
                objArr[0] = "throwable";
                break;
            default:
                objArr[0] = "debugText";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager";
        switch (23) {
            case 4:
            case 5:
            case 6:
                objArr[2] = "<init>";
                break;
            case 7:
            case 8:
                objArr[2] = "replaceExceptionHandling";
                break;
            case 9:
            case 11:
            case 12:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createMemoizedFunction";
                break;
            case 10:
            case 13:
            case 20:
            case 37:
                break;
            case 19:
            case 21:
            case 22:
                objArr[2] = "createMemoizedFunctionWithNullableValues";
                break;
            case 23:
            case 24:
            case 25:
                objArr[2] = "createLazyValue";
                break;
            case 26:
            case 27:
                objArr[2] = "createRecursionTolerantLazyValue";
                break;
            case 28:
            case 29:
                objArr[2] = "createLazyValueWithPostCompute";
                break;
            case 30:
                objArr[2] = "createNullableLazyValue";
                break;
            case 31:
                objArr[2] = "createRecursionTolerantNullableLazyValue";
                break;
            case 32:
            case 33:
                objArr[2] = "createNullableLazyValueWithPostCompute";
                break;
            case 34:
                objArr[2] = "compute";
                break;
            case 35:
                objArr[2] = "recursionDetectedDefault";
                break;
            case 36:
                objArr[2] = "sanitizeStackTrace";
                break;
            default:
                objArr[2] = "createWithExceptionHandling";
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // qg.l
    public final C0389c f() {
        return new C0389c(this, new ConcurrentHashMap(3, 1.0f, 2));
    }

    public final b g() {
        return new b(this, new ConcurrentHashMap(3, 1.0f, 2));
    }

    public m h(Object obj, String str) {
        StringBuilder sb2 = new StringBuilder("Recursion detected ");
        sb2.append(str);
        sb2.append(obj == null ? "" : C0594m2.e(obj, "on input: "));
        sb2.append(" under ");
        sb2.append(this);
        AssertionError assertionError = new AssertionError(sb2.toString());
        i(assertionError);
        throw assertionError;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append("@");
        sb2.append(Integer.toHexString(hashCode()));
        sb2.append(" (");
        return W.h(sb2, this.f27753c, ")");
    }

    public c(String str, qg.k kVar) {
        d.a aVar = d.f27754a;
        this.f27752a = kVar;
        this.b = aVar;
        this.f27753c = str;
    }
}
