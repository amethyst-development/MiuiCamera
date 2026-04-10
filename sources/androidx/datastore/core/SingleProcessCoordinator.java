package androidx.datastore.core;

import Hg.InterfaceC0882e;
import Hg.y;
import Ng.e;
import We.s;
import af.InterfaceC1188e;
import androidx.exifinterface.media.ExifInterface;
import bf.EnumC1371a;
import cf.AbstractC1446c;
import cf.InterfaceC1448e;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import lf.p;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J4\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00062\u001c\u0010\n\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007H\u0096@¢\u0006\u0004\b\u000b\u0010\fJ:\u0010\u000f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00062\"\u0010\n\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\rH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR \u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Landroidx/datastore/core/SingleProcessCoordinator;", "Landroidx/datastore/core/InterProcessCoordinator;", "", "filePath", "<init>", "(Ljava/lang/String;)V", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlin/Function1;", "Laf/e;", "", "block", "lock", "(Llf/l;Laf/e;)Ljava/lang/Object;", "Lkotlin/Function2;", "", "tryLock", "(Llf/p;Laf/e;)Ljava/lang/Object;", "", "getVersion", "(Laf/e;)Ljava/lang/Object;", "incrementAndGetVersion", "Ljava/lang/String;", "LNg/a;", "mutex", "LNg/a;", "Landroidx/datastore/core/AtomicInt;", "version", "Landroidx/datastore/core/AtomicInt;", "LHg/e;", "LWe/s;", "updateNotifications", "LHg/e;", "getUpdateNotifications", "()LHg/e;", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SingleProcessCoordinator implements InterProcessCoordinator {
    private final String filePath;
    private final Ng.a mutex;
    private final InterfaceC0882e<s> updateNotifications;
    private final AtomicInt version;

    /* JADX INFO: renamed from: androidx.datastore.core.SingleProcessCoordinator$lock$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @InterfaceC1448e(c = "androidx.datastore.core.SingleProcessCoordinator", f = "SingleProcessCoordinator.kt", l = {66, 41}, m = "lock")
    public static final class AnonymousClass1<T> extends AbstractC1446c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(InterfaceC1188e<? super AnonymousClass1> interfaceC1188e) {
            super(interfaceC1188e);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SingleProcessCoordinator.this.lock(null, this);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.core.SingleProcessCoordinator$tryLock$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @InterfaceC1448e(c = "androidx.datastore.core.SingleProcessCoordinator", f = "SingleProcessCoordinator.kt", l = {50}, m = "tryLock")
    public static final class C12441<T> extends AbstractC1446c {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C12441(InterfaceC1188e<? super C12441> interfaceC1188e) {
            super(interfaceC1188e);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SingleProcessCoordinator.this.tryLock(null, this);
        }
    }

    public SingleProcessCoordinator(String filePath) {
        l.f(filePath, "filePath");
        this.filePath = filePath;
        this.mutex = e.a();
        this.version = new AtomicInt(0);
        this.updateNotifications = new y(new SingleProcessCoordinator$updateNotifications$1(null));
    }

    @Override // androidx.datastore.core.InterProcessCoordinator
    public InterfaceC0882e<s> getUpdateNotifications() {
        return this.updateNotifications;
    }

    @Override // androidx.datastore.core.InterProcessCoordinator
    public Object getVersion(InterfaceC1188e<? super Integer> interfaceC1188e) {
        return new Integer(this.version.get());
    }

    @Override // androidx.datastore.core.InterProcessCoordinator
    public Object incrementAndGetVersion(InterfaceC1188e<? super Integer> interfaceC1188e) {
        return new Integer(this.version.incrementAndGet());
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:30:0x0021 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v0, types: [androidx.datastore.core.SingleProcessCoordinator] */
    /* JADX WARN: Type inference failed for: r6v1, types: [Ng.a] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v4, types: [Ng.a] */
    @Override // androidx.datastore.core.InterProcessCoordinator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <T> Object lock(lf.l<? super InterfaceC1188e<? super T>, ? extends Object> lVar, InterfaceC1188e<? super T> interfaceC1188e) {
        AnonymousClass1 anonymousClass1;
        Ng.a aVar;
        if (interfaceC1188e instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) interfaceC1188e;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(interfaceC1188e);
            }
        }
        Object objInvoke = anonymousClass1.result;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i11 = anonymousClass1.label;
        try {
            if (i11 == 0) {
                We.l.b(objInvoke);
                Ng.a aVar2 = this.mutex;
                anonymousClass1.L$0 = lVar;
                anonymousClass1.L$1 = aVar2;
                anonymousClass1.label = 1;
                Object objB = aVar2.b(anonymousClass1);
                aVar = aVar2;
                if (objB == enumC1371a) {
                    return enumC1371a;
                }
            } else {
                if (i11 != 1) {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Ng.a aVar3 = (Ng.a) anonymousClass1.L$0;
                    We.l.b(objInvoke);
                    this = aVar3;
                    return objInvoke;
                }
                Ng.a aVar4 = (Ng.a) anonymousClass1.L$1;
                lVar = (lf.l) anonymousClass1.L$0;
                We.l.b(objInvoke);
                aVar = aVar4;
            }
            anonymousClass1.L$0 = aVar;
            anonymousClass1.L$1 = null;
            anonymousClass1.label = 2;
            objInvoke = lVar.invoke(anonymousClass1);
            this = aVar;
            if (objInvoke == enumC1371a) {
                return enumC1371a;
            }
            return objInvoke;
        } finally {
            this.c(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.datastore.core.InterProcessCoordinator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <T> Object tryLock(p<? super Boolean, ? super InterfaceC1188e<? super T>, ? extends Object> pVar, InterfaceC1188e<? super T> interfaceC1188e) throws Throwable {
        C12441 c12441;
        Ng.a aVar;
        boolean z4;
        Throwable th2;
        if (interfaceC1188e instanceof C12441) {
            c12441 = (C12441) interfaceC1188e;
            int i10 = c12441.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c12441.label = i10 - Integer.MIN_VALUE;
            } else {
                c12441 = new C12441(interfaceC1188e);
            }
        }
        Object obj = c12441.result;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i11 = c12441.label;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z4 = c12441.Z$0;
            aVar = (Ng.a) c12441.L$0;
            try {
                We.l.b(obj);
                if (z4) {
                    aVar.c(null);
                }
                return obj;
            } catch (Throwable th3) {
                th2 = th3;
                if (z4) {
                }
                throw th2;
            }
        }
        We.l.b(obj);
        Ng.a aVar2 = this.mutex;
        boolean zA = aVar2.a(null);
        try {
            Boolean boolValueOf = Boolean.valueOf(zA);
            c12441.L$0 = aVar2;
            c12441.Z$0 = zA;
            c12441.label = 1;
            Object objMo1invoke = pVar.mo1invoke(boolValueOf, c12441);
            if (objMo1invoke == enumC1371a) {
                return enumC1371a;
            }
            aVar = aVar2;
            z4 = zA;
            obj = objMo1invoke;
            if (z4) {
            }
            return obj;
        } catch (Throwable th4) {
            aVar = aVar2;
            z4 = zA;
            th2 = th4;
            if (z4) {
                aVar.c(null);
            }
            throw th2;
        }
    }
}
