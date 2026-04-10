package androidx.room;

import Eg.C0833f;
import Eg.F;
import Eg.G;
import Gg.c;
import Gg.h;
import Gg.j;
import Gg.k;
import Hg.InterfaceC0883f;
import We.l;
import We.s;
import af.InterfaceC1188e;
import af.InterfaceC1189f;
import androidx.room.InvalidationTracker;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import lf.p;

/* JADX INFO: Add missing generic type declarations: [R] */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"R", "LHg/f;", "LWe/s;", "<anonymous>", "(LHg/f;)V"}, k = 3, mv = {1, 8, 0})
@InterfaceC1448e(c = "androidx.room.CoroutinesRoom$Companion$createFlow$1", f = "CoroutinesRoom.kt", l = {111}, m = "invokeSuspend")
public final class CoroutinesRoom$Companion$createFlow$1<R> extends AbstractC1452i implements p<InterfaceC0883f<R>, InterfaceC1188e<? super s>, Object> {
    final /* synthetic */ Callable<R> $callable;
    final /* synthetic */ RoomDatabase $db;
    final /* synthetic */ boolean $inTransaction;
    final /* synthetic */ String[] $tableNames;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: androidx.room.CoroutinesRoom$Companion$createFlow$1$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"R", "LEg/F;", "LWe/s;", "<anonymous>", "(LEg/F;)V"}, k = 3, mv = {1, 8, 0})
    @InterfaceC1448e(c = "androidx.room.CoroutinesRoom$Companion$createFlow$1$1", f = "CoroutinesRoom.kt", l = {137}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends AbstractC1452i implements p<F, InterfaceC1188e<? super s>, Object> {
        final /* synthetic */ InterfaceC0883f<R> $$this$flow;
        final /* synthetic */ Callable<R> $callable;
        final /* synthetic */ RoomDatabase $db;
        final /* synthetic */ boolean $inTransaction;
        final /* synthetic */ String[] $tableNames;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.room.CoroutinesRoom$Companion$createFlow$1$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"R", "LEg/F;", "LWe/s;", "<anonymous>", "(LEg/F;)V"}, k = 3, mv = {1, 8, 0})
        @InterfaceC1448e(c = "androidx.room.CoroutinesRoom$Companion$createFlow$1$1$1", f = "CoroutinesRoom.kt", l = {128, 130}, m = "invokeSuspend")
        public static final class C01851 extends AbstractC1452i implements p<F, InterfaceC1188e<? super s>, Object> {
            final /* synthetic */ Callable<R> $callable;
            final /* synthetic */ RoomDatabase $db;
            final /* synthetic */ CoroutinesRoom$Companion$createFlow$1$1$observer$1 $observer;
            final /* synthetic */ h<s> $observerChannel;
            final /* synthetic */ h<R> $resultChannel;
            Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01851(RoomDatabase roomDatabase, CoroutinesRoom$Companion$createFlow$1$1$observer$1 coroutinesRoom$Companion$createFlow$1$1$observer$1, h hVar, Callable callable, h hVar2, InterfaceC1188e interfaceC1188e) {
                super(2, interfaceC1188e);
                this.$db = roomDatabase;
                this.$observer = coroutinesRoom$Companion$createFlow$1$1$observer$1;
                this.$observerChannel = hVar;
                this.$callable = callable;
                this.$resultChannel = hVar2;
            }

            @Override // cf.AbstractC1444a
            public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
                return new C01851(this.$db, this.$observer, this.$observerChannel, this.$callable, this.$resultChannel, interfaceC1188e);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
            @Override // lf.p
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public final Object mo1invoke(F f10, InterfaceC1188e<? super s> interfaceC1188e) {
                return ((C01851) create(f10, interfaceC1188e)).invokeSuspend(s.f9920a);
            }

            /* JADX WARN: Removed duplicated region for block: B:20:0x0045 A[RETURN] */
            /* JADX WARN: Removed duplicated region for block: B:21:0x0046  */
            /* JADX WARN: Removed duplicated region for block: B:24:0x0051 A[Catch: all -> 0x0015, TRY_LEAVE, TryCatch #0 {all -> 0x0015, blocks: (B:7:0x0010, B:18:0x003b, B:22:0x0049, B:24:0x0051, B:14:0x0023, B:17:0x0035), top: B:31:0x0006 }] */
            /* JADX WARN: Removed duplicated region for block: B:27:0x0067  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0064 -> B:8:0x0013). Please report as a decompilation issue!!! */
            @Override // cf.AbstractC1444a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                j<s> it;
                j<s> jVar;
                Object objA;
                EnumC1371a enumC1371a = EnumC1371a.f11494a;
                int i10 = this.label;
                try {
                    if (i10 == 0) {
                        l.b(obj);
                        this.$db.getInvalidationTracker().addObserver(this.$observer);
                        it = this.$observerChannel.iterator();
                        this.L$0 = it;
                        this.label = 1;
                        objA = it.a(this);
                        if (objA == enumC1371a) {
                        }
                    } else if (i10 == 1) {
                        jVar = (j) this.L$0;
                        l.b(obj);
                        if (((Boolean) obj).booleanValue()) {
                        }
                    } else {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        jVar = (j) this.L$0;
                        l.b(obj);
                        it = jVar;
                        this.L$0 = it;
                        this.label = 1;
                        objA = it.a(this);
                        if (objA == enumC1371a) {
                            return enumC1371a;
                        }
                        jVar = it;
                        obj = objA;
                        if (((Boolean) obj).booleanValue()) {
                            this.$db.getInvalidationTracker().removeObserver(this.$observer);
                            return s.f9920a;
                        }
                        jVar.next();
                        R rCall = this.$callable.call();
                        h<R> hVar = this.$resultChannel;
                        this.L$0 = jVar;
                        this.label = 2;
                        if (hVar.s(this, rCall) == enumC1371a) {
                            return enumC1371a;
                        }
                        it = jVar;
                        this.L$0 = it;
                        this.label = 1;
                        objA = it.a(this);
                        if (objA == enumC1371a) {
                        }
                    }
                } catch (Throwable th2) {
                    this.$db.getInvalidationTracker().removeObserver(this.$observer);
                    throw th2;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z4, RoomDatabase roomDatabase, InterfaceC0883f<R> interfaceC0883f, String[] strArr, Callable<R> callable, InterfaceC1188e<? super AnonymousClass1> interfaceC1188e) {
            super(2, interfaceC1188e);
            this.$inTransaction = z4;
            this.$db = roomDatabase;
            this.$$this$flow = interfaceC0883f;
            this.$tableNames = strArr;
            this.$callable = callable;
        }

        @Override // cf.AbstractC1444a
        public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$inTransaction, this.$db, this.$$this$flow, this.$tableNames, this.$callable, interfaceC1188e);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
        @Override // lf.p
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo1invoke(F f10, InterfaceC1188e<? super s> interfaceC1188e) {
            return ((AnonymousClass1) create(f10, interfaceC1188e)).invokeSuspend(s.f9920a);
        }

        /* JADX WARN: Type inference failed for: r7v0, types: [androidx.room.CoroutinesRoom$Companion$createFlow$1$1$observer$1] */
        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC1189f transactionDispatcher;
            EnumC1371a enumC1371a = EnumC1371a.f11494a;
            int i10 = this.label;
            if (i10 == 0) {
                l.b(obj);
                F f10 = (F) this.L$0;
                final c cVarA = k.a(-1, null, 6);
                final String[] strArr = this.$tableNames;
                ?? r72 = new InvalidationTracker.Observer(strArr) { // from class: androidx.room.CoroutinesRoom$Companion$createFlow$1$1$observer$1
                    @Override // androidx.room.InvalidationTracker.Observer
                    public void onInvalidated(Set<String> tables) {
                        cVarA.j(s.f9920a);
                    }
                };
                Object obj2 = s.f9920a;
                cVarA.j(obj2);
                TransactionElement transactionElement = (TransactionElement) f10.getCoroutineContext().get(TransactionElement.INSTANCE);
                if (transactionElement == null || (transactionDispatcher = transactionElement.getTransactionDispatcher()) == null) {
                    transactionDispatcher = this.$inTransaction ? CoroutinesRoomKt.getTransactionDispatcher(this.$db) : CoroutinesRoomKt.getQueryDispatcher(this.$db);
                }
                c cVarA2 = k.a(0, null, 7);
                C0833f.b(f10, transactionDispatcher, new C01851(this.$db, r72, cVarA, this.$callable, cVarA2, null), 2);
                InterfaceC0883f<R> interfaceC0883f = this.$$this$flow;
                this.label = 1;
                Object objC = Ch.j.c(interfaceC0883f, cVarA2, true, this);
                if (objC == enumC1371a) {
                    obj2 = objC;
                }
                if (obj2 == enumC1371a) {
                    return enumC1371a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l.b(obj);
            }
            return s.f9920a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutinesRoom$Companion$createFlow$1(boolean z4, RoomDatabase roomDatabase, String[] strArr, Callable<R> callable, InterfaceC1188e<? super CoroutinesRoom$Companion$createFlow$1> interfaceC1188e) {
        super(2, interfaceC1188e);
        this.$inTransaction = z4;
        this.$db = roomDatabase;
        this.$tableNames = strArr;
        this.$callable = callable;
    }

    @Override // cf.AbstractC1444a
    public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
        CoroutinesRoom$Companion$createFlow$1 coroutinesRoom$Companion$createFlow$1 = new CoroutinesRoom$Companion$createFlow$1(this.$inTransaction, this.$db, this.$tableNames, this.$callable, interfaceC1188e);
        coroutinesRoom$Companion$createFlow$1.L$0 = obj;
        return coroutinesRoom$Companion$createFlow$1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    @Override // lf.p
    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final Object mo1invoke(InterfaceC0883f<R> interfaceC0883f, InterfaceC1188e<? super s> interfaceC1188e) {
        return ((CoroutinesRoom$Companion$createFlow$1) create(interfaceC0883f, interfaceC1188e)).invokeSuspend(s.f9920a);
    }

    @Override // cf.AbstractC1444a
    public final Object invokeSuspend(Object obj) {
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i10 = this.label;
        if (i10 == 0) {
            l.b(obj);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$inTransaction, this.$db, (InterfaceC0883f) this.L$0, this.$tableNames, this.$callable, null);
            this.label = 1;
            if (G.b(anonymousClass1, this) == enumC1371a) {
                return enumC1371a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l.b(obj);
        }
        return s.f9920a;
    }
}
