package androidx.room;

import Eg.F;
import We.s;
import af.InterfaceC1188e;
import af.InterfaceC1191h;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import kotlin.Metadata;
import lf.l;
import lf.p;

/* JADX INFO: Add missing generic type declarations: [R] */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, d2 = {"R", "LEg/F;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@InterfaceC1448e(c = "androidx.room.RoomDatabaseKt$withTransaction$transactionBlock$1", f = "RoomDatabaseExt.kt", l = {62}, m = "invokeSuspend")
public final class RoomDatabaseKt$withTransaction$transactionBlock$1<R> extends AbstractC1452i implements p<F, InterfaceC1188e<? super R>, Object> {
    final /* synthetic */ l<InterfaceC1188e<? super R>, Object> $block;
    final /* synthetic */ RoomDatabase $this_withTransaction;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: lf.l<? super af.e<? super R>, ? extends java.lang.Object> */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RoomDatabaseKt$withTransaction$transactionBlock$1(RoomDatabase roomDatabase, l<? super InterfaceC1188e<? super R>, ? extends Object> lVar, InterfaceC1188e<? super RoomDatabaseKt$withTransaction$transactionBlock$1> interfaceC1188e) {
        super(2, interfaceC1188e);
        this.$this_withTransaction = roomDatabase;
        this.$block = lVar;
    }

    @Override // cf.AbstractC1444a
    public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
        RoomDatabaseKt$withTransaction$transactionBlock$1 roomDatabaseKt$withTransaction$transactionBlock$1 = new RoomDatabaseKt$withTransaction$transactionBlock$1(this.$this_withTransaction, this.$block, interfaceC1188e);
        roomDatabaseKt$withTransaction$transactionBlock$1.L$0 = obj;
        return roomDatabaseKt$withTransaction$transactionBlock$1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    @Override // lf.p
    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final Object mo1invoke(F f10, InterfaceC1188e<? super R> interfaceC1188e) {
        return ((RoomDatabaseKt$withTransaction$transactionBlock$1) create(f10, interfaceC1188e)).invokeSuspend(s.f9920a);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:28:0x0063 */
    /* JADX DEBUG: Multi-variable search result rejected for r5v1, resolved type: androidx.room.TransactionElement */
    /* JADX DEBUG: Multi-variable search result rejected for r5v2, resolved type: androidx.room.TransactionElement */
    /* JADX DEBUG: Multi-variable search result rejected for r5v7, resolved type: androidx.room.TransactionElement */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // cf.AbstractC1444a
    public final Object invokeSuspend(Object obj) throws Throwable {
        TransactionElement transactionElement;
        Throwable th2;
        TransactionElement transactionElement2;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i10 = this.label;
        try {
            if (i10 == 0) {
                We.l.b(obj);
                InterfaceC1191h.a aVar = ((F) this.L$0).getCoroutineContext().get(TransactionElement.INSTANCE);
                kotlin.jvm.internal.l.c(aVar);
                transactionElement = (TransactionElement) aVar;
                transactionElement.acquire();
                try {
                    this.$this_withTransaction.beginTransaction();
                    try {
                        l<InterfaceC1188e<? super R>, Object> lVar = this.$block;
                        this.L$0 = transactionElement;
                        this.label = 1;
                        Object objInvoke = lVar.invoke(this);
                        if (objInvoke == enumC1371a) {
                            return enumC1371a;
                        }
                        transactionElement2 = transactionElement;
                        obj = objInvoke;
                    } catch (Throwable th3) {
                        th2 = th3;
                        this.$this_withTransaction.endTransaction();
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    transactionElement.release();
                    throw th;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                TransactionElement transactionElement3 = (TransactionElement) this.L$0;
                try {
                    We.l.b(obj);
                    transactionElement2 = transactionElement3;
                } catch (Throwable th5) {
                    th2 = th5;
                    this.$this_withTransaction.endTransaction();
                    throw th2;
                }
            }
            this.$this_withTransaction.setTransactionSuccessful();
            this.$this_withTransaction.endTransaction();
            transactionElement2.release();
            return obj;
        } catch (Throwable th6) {
            th = th6;
            transactionElement = enumC1371a;
        }
    }
}
