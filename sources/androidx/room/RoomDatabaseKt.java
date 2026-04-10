package androidx.room;

import Ae.b;
import Eg.C0833f;
import Eg.C0843k;
import Eg.F;
import Eg.InterfaceC0839i;
import Eg.p0;
import Gg.t;
import Gg.v;
import Hg.InterfaceC0882e;
import Hg.g;
import Jg.B;
import We.l;
import We.s;
import af.InterfaceC1188e;
import af.InterfaceC1189f;
import af.InterfaceC1191h;
import androidx.room.InvalidationTracker;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import java.util.Set;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import lf.p;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\b\u0003\u001a;\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u001c\u0010\u0005\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001aI\u0010\r\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\t\u001a\u00020\b2\"\u0010\f\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\nH\u0082@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u001b\u0010\u0011\u001a\u00020\b*\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a;\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00190\u0018*\u00020\u00012\u0012\u0010\u0015\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00140\u0013\"\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u001a\u0010\u001b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001c"}, d2 = {"R", "Landroidx/room/RoomDatabase;", "Lkotlin/Function1;", "Laf/e;", "", "block", "withTransaction", "(Landroidx/room/RoomDatabase;Llf/l;Laf/e;)Ljava/lang/Object;", "Laf/h;", "context", "Lkotlin/Function2;", "LEg/F;", "transactionBlock", "startTransactionCoroutine", "(Landroidx/room/RoomDatabase;Laf/h;Llf/p;Laf/e;)Ljava/lang/Object;", "Laf/f;", "dispatcher", "createTransactionContext", "(Landroidx/room/RoomDatabase;Laf/f;)Laf/h;", "", "", "tables", "", "emitInitialState", "LHg/e;", "", "invalidationTrackerFlow", "(Landroidx/room/RoomDatabase;[Ljava/lang/String;Z)LHg/e;", "room-ktx_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class RoomDatabaseKt {

    /* JADX INFO: renamed from: androidx.room.RoomDatabaseKt$invalidationTrackerFlow$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"LGg/v;", "", "", "LWe/s;", "<anonymous>", "(LGg/v;)V"}, k = 3, mv = {1, 8, 0})
    @InterfaceC1448e(c = "androidx.room.RoomDatabaseKt$invalidationTrackerFlow$1", f = "RoomDatabaseExt.kt", l = {235}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends AbstractC1452i implements p<v<? super Set<? extends String>>, InterfaceC1188e<? super s>, Object> {
        final /* synthetic */ boolean $emitInitialState;
        final /* synthetic */ String[] $tables;
        final /* synthetic */ RoomDatabase $this_invalidationTrackerFlow;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.room.RoomDatabaseKt$invalidationTrackerFlow$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        public static final class C01861 extends Lambda implements InterfaceC2906a<s> {
            final /* synthetic */ p0 $job;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01861(p0 p0Var) {
                super(0);
                this.$job = p0Var;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            @Override // lf.InterfaceC2906a
            public /* bridge */ /* synthetic */ s invoke() {
                invoke2();
                return s.f9920a;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Possible override for method lf.a.invoke()Ljava/lang/Object; */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.$job.a(null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z4, RoomDatabase roomDatabase, String[] strArr, InterfaceC1188e<? super AnonymousClass1> interfaceC1188e) {
            super(2, interfaceC1188e);
            this.$emitInitialState = z4;
            this.$this_invalidationTrackerFlow = roomDatabase;
            this.$tables = strArr;
        }

        @Override // cf.AbstractC1444a
        public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$emitInitialState, this.$this_invalidationTrackerFlow, this.$tables, interfaceC1188e);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(v<? super Set<String>> vVar, InterfaceC1188e<? super s> interfaceC1188e) {
            return ((AnonymousClass1) create(vVar, interfaceC1188e)).invokeSuspend(s.f9920a);
        }

        /* JADX WARN: Type inference failed for: r5v0, types: [androidx.room.RoomDatabaseKt$invalidationTrackerFlow$1$observer$1] */
        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            InterfaceC1189f queryDispatcher;
            EnumC1371a enumC1371a = EnumC1371a.f11494a;
            int i10 = this.label;
            if (i10 == 0) {
                l.b(obj);
                final v vVar = (v) this.L$0;
                final AtomicBoolean atomicBoolean = new AtomicBoolean(this.$emitInitialState);
                final String[] strArr = this.$tables;
                ?? r52 = new InvalidationTracker.Observer(strArr) { // from class: androidx.room.RoomDatabaseKt$invalidationTrackerFlow$1$observer$1
                    @Override // androidx.room.InvalidationTracker.Observer
                    public void onInvalidated(Set<String> tables) {
                        if (atomicBoolean.get()) {
                            return;
                        }
                        vVar.j(tables);
                    }
                };
                TransactionElement transactionElement = (TransactionElement) vVar.getCoroutineContext().get(TransactionElement.INSTANCE);
                if (transactionElement == null || (queryDispatcher = transactionElement.getTransactionDispatcher()) == null) {
                    queryDispatcher = CoroutinesRoomKt.getQueryDispatcher(this.$this_invalidationTrackerFlow);
                }
                C01861 c01861 = new C01861(C0833f.b(vVar, queryDispatcher, new RoomDatabaseKt$invalidationTrackerFlow$1$job$1(this.$this_invalidationTrackerFlow, r52, this.$emitInitialState, vVar, this.$tables, atomicBoolean, null), 2));
                this.label = 1;
                if (t.a(vVar, c01861, this) == enumC1371a) {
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

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // lf.p
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Object mo1invoke(v<? super Set<? extends String>> vVar, InterfaceC1188e<? super s> interfaceC1188e) {
            return invoke2((v<? super Set<String>>) vVar, interfaceC1188e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC1191h createTransactionContext(RoomDatabase roomDatabase, InterfaceC1189f interfaceC1189f) {
        TransactionElement transactionElement = new TransactionElement(interfaceC1189f);
        return interfaceC1189f.plus(transactionElement).plus(new B(Integer.valueOf(System.identityHashCode(transactionElement)), roomDatabase.getSuspendingTransactionId()));
    }

    public static final InterfaceC0882e<Set<String>> invalidationTrackerFlow(RoomDatabase roomDatabase, String[] strArr, boolean z4) {
        return g.c(new AnonymousClass1(z4, roomDatabase, strArr, null));
    }

    public static /* synthetic */ InterfaceC0882e invalidationTrackerFlow$default(RoomDatabase roomDatabase, String[] strArr, boolean z4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z4 = true;
        }
        return invalidationTrackerFlow(roomDatabase, strArr, z4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <R> Object startTransactionCoroutine(final RoomDatabase roomDatabase, final InterfaceC1191h interfaceC1191h, final p<? super F, ? super InterfaceC1188e<? super R>, ? extends Object> pVar, InterfaceC1188e<? super R> interfaceC1188e) throws Throwable {
        final C0843k c0843k = new C0843k(1, b.m(interfaceC1188e));
        c0843k.s();
        try {
            roomDatabase.getTransactionExecutor().execute(new Runnable() { // from class: androidx.room.RoomDatabaseKt$startTransactionCoroutine$2$1

                /* JADX INFO: renamed from: androidx.room.RoomDatabaseKt$startTransactionCoroutine$2$1$1, reason: invalid class name */
                @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"R", "LEg/F;", "LWe/s;", "<anonymous>", "(LEg/F;)V"}, k = 3, mv = {1, 8, 0})
                @InterfaceC1448e(c = "androidx.room.RoomDatabaseKt$startTransactionCoroutine$2$1$1", f = "RoomDatabaseExt.kt", l = {103}, m = "invokeSuspend")
                public static final class AnonymousClass1 extends AbstractC1452i implements p<F, InterfaceC1188e<? super s>, Object> {
                    final /* synthetic */ InterfaceC0839i<R> $continuation;
                    final /* synthetic */ RoomDatabase $this_startTransactionCoroutine;
                    final /* synthetic */ p<F, InterfaceC1188e<? super R>, Object> $transactionBlock;
                    private /* synthetic */ Object L$0;
                    int label;

                    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: Eg.i<? super R> */
                    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: lf.p<? super Eg.F, ? super af.e<? super R>, ? extends java.lang.Object> */
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public AnonymousClass1(RoomDatabase roomDatabase, InterfaceC0839i<? super R> interfaceC0839i, p<? super F, ? super InterfaceC1188e<? super R>, ? extends Object> pVar, InterfaceC1188e<? super AnonymousClass1> interfaceC1188e) {
                        super(2, interfaceC1188e);
                        this.$this_startTransactionCoroutine = roomDatabase;
                        this.$continuation = interfaceC0839i;
                        this.$transactionBlock = pVar;
                    }

                    @Override // cf.AbstractC1444a
                    public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_startTransactionCoroutine, this.$continuation, this.$transactionBlock, interfaceC1188e);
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

                    @Override // cf.AbstractC1444a
                    public final Object invokeSuspend(Object obj) {
                        InterfaceC1188e interfaceC1188e;
                        EnumC1371a enumC1371a = EnumC1371a.f11494a;
                        int i10 = this.label;
                        if (i10 == 0) {
                            l.b(obj);
                            InterfaceC1191h.a aVar = ((F) this.L$0).getCoroutineContext().get(InterfaceC1189f.a.f10856a);
                            kotlin.jvm.internal.l.c(aVar);
                            InterfaceC1191h interfaceC1191hCreateTransactionContext = RoomDatabaseKt.createTransactionContext(this.$this_startTransactionCoroutine, (InterfaceC1189f) aVar);
                            InterfaceC1188e interfaceC1188e2 = this.$continuation;
                            p<F, InterfaceC1188e<? super R>, Object> pVar = this.$transactionBlock;
                            this.L$0 = interfaceC1188e2;
                            this.label = 1;
                            obj = C0833f.e(pVar, interfaceC1191hCreateTransactionContext, this);
                            if (obj == enumC1371a) {
                                return enumC1371a;
                            }
                            interfaceC1188e = interfaceC1188e2;
                        } else {
                            if (i10 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            interfaceC1188e = (InterfaceC1188e) this.L$0;
                            l.b(obj);
                        }
                        interfaceC1188e.resumeWith(obj);
                        return s.f9920a;
                    }
                }

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        C0833f.c(interfaceC1191h.minusKey(InterfaceC1189f.a.f10856a), new AnonymousClass1(roomDatabase, c0843k, pVar, null));
                    } catch (Throwable th2) {
                        c0843k.d(th2);
                    }
                }
            });
        } catch (RejectedExecutionException e) {
            c0843k.d(new IllegalStateException("Unable to acquire a thread to perform the database transaction.", e));
        }
        Object objQ = c0843k.q();
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        return objQ;
    }

    public static final <R> Object withTransaction(RoomDatabase roomDatabase, lf.l<? super InterfaceC1188e<? super R>, ? extends Object> lVar, InterfaceC1188e<? super R> interfaceC1188e) {
        RoomDatabaseKt$withTransaction$transactionBlock$1 roomDatabaseKt$withTransaction$transactionBlock$1 = new RoomDatabaseKt$withTransaction$transactionBlock$1(roomDatabase, lVar, null);
        TransactionElement transactionElement = (TransactionElement) interfaceC1188e.getContext().get(TransactionElement.INSTANCE);
        InterfaceC1189f transactionDispatcher = transactionElement != null ? transactionElement.getTransactionDispatcher() : null;
        return transactionDispatcher != null ? C0833f.e(roomDatabaseKt$withTransaction$transactionBlock$1, transactionDispatcher, interfaceC1188e) : startTransactionCoroutine(roomDatabase, interfaceC1188e.getContext(), roomDatabaseKt$withTransaction$transactionBlock$1, interfaceC1188e);
    }
}
