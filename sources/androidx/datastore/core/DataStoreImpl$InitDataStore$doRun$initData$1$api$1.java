package androidx.datastore.core;

import We.l;
import af.InterfaceC1188e;
import bf.EnumC1371a;
import kotlin.Metadata;
import kotlin.jvm.internal.C;
import kotlin.jvm.internal.z;
import lf.p;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J4\u0010\u0006\u001a\u00028\u00002\"\u0010\u0005\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002H\u0096@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"androidx/datastore/core/DataStoreImpl$InitDataStore$doRun$initData$1$api$1", "Landroidx/datastore/core/InitializerApi;", "Lkotlin/Function2;", "Laf/e;", "", "transform", "updateData", "(Llf/p;Laf/e;)Ljava/lang/Object;", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DataStoreImpl$InitDataStore$doRun$initData$1$api$1<T> implements InitializerApi<T> {
    final /* synthetic */ C<T> $currentData;
    final /* synthetic */ z $initializationComplete;
    final /* synthetic */ Ng.a $updateLock;
    final /* synthetic */ DataStoreImpl<T> this$0;

    public DataStoreImpl$InitDataStore$doRun$initData$1$api$1(Ng.a aVar, z zVar, C<T> c6, DataStoreImpl<T> dataStoreImpl) {
        this.$updateLock = aVar;
        this.$initializationComplete = zVar;
        this.$currentData = c6;
        this.this$0 = dataStoreImpl;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00b6 A[Catch: all -> 0x0054, TRY_LEAVE, TryCatch #1 {all -> 0x0054, blocks: (B:21:0x0050, B:35:0x00ae, B:37:0x00b6), top: B:53:0x0050 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.datastore.core.InitializerApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object updateData(p<? super T, ? super InterfaceC1188e<? super T>, ? extends Object> pVar, InterfaceC1188e<? super T> interfaceC1188e) throws Throwable {
        DataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1 dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1;
        Ng.a aVar;
        z zVar;
        C<T> c6;
        DataStoreImpl dataStoreImpl;
        Ng.a aVar2;
        Ng.a aVar3;
        C<T> c10;
        DataStoreImpl dataStoreImpl2;
        T t10;
        if (interfaceC1188e instanceof DataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1) {
            dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1 = (DataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1) interfaceC1188e;
            int i10 = dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.label = i10 - Integer.MIN_VALUE;
            } else {
                dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1 = new DataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1(this, interfaceC1188e);
            }
        }
        Object obj = dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.result;
        Object obj2 = EnumC1371a.f11494a;
        int i11 = dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.label;
        try {
            if (i11 == 0) {
                l.b(obj);
                aVar = this.$updateLock;
                zVar = this.$initializationComplete;
                c6 = this.$currentData;
                DataStoreImpl dataStoreImpl3 = (DataStoreImpl<T>) this.this$0;
                dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.L$0 = pVar;
                dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.L$1 = aVar;
                dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.L$2 = zVar;
                dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.L$3 = c6;
                dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.L$4 = dataStoreImpl3;
                dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.label = 1;
                dataStoreImpl = dataStoreImpl3;
                if (aVar.b(dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1) == obj2) {
                    return obj2;
                }
            } else {
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        t10 = (T) dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.L$2;
                        c10 = (C) dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.L$1;
                        aVar2 = (Ng.a) dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.L$0;
                        try {
                            l.b(obj);
                            c10.f23410a = t10;
                            T t11 = c10.f23410a;
                            aVar2.c(null);
                            return t11;
                        } catch (Throwable th2) {
                            th = th2;
                            aVar2.c(null);
                            throw th;
                        }
                    }
                    DataStoreImpl dataStoreImpl4 = (DataStoreImpl) dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.L$2;
                    c10 = (C) dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.L$1;
                    aVar3 = (Ng.a) dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.L$0;
                    try {
                        l.b(obj);
                        dataStoreImpl2 = dataStoreImpl4;
                        if (!kotlin.jvm.internal.l.a(obj, c10.f23410a)) {
                            aVar2 = aVar3;
                            T t112 = c10.f23410a;
                            aVar2.c(null);
                            return t112;
                        }
                        dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.L$0 = aVar3;
                        dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.L$1 = c10;
                        dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.L$2 = obj;
                        dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.label = 3;
                        if (dataStoreImpl2.writeData$datastore_core_release(obj, false, dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1) == obj2) {
                            return obj2;
                        }
                        t10 = (T) obj;
                        aVar2 = aVar3;
                        c10.f23410a = t10;
                        T t1122 = c10.f23410a;
                        aVar2.c(null);
                        return t1122;
                    } catch (Throwable th3) {
                        th = th3;
                        aVar2 = aVar3;
                        aVar2.c(null);
                        throw th;
                    }
                }
                DataStoreImpl dataStoreImpl5 = (DataStoreImpl<T>) ((DataStoreImpl) dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.L$4);
                C<T> c11 = (C) dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.L$3;
                zVar = (z) dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.L$2;
                Ng.a aVar4 = (Ng.a) dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.L$1;
                p<? super T, ? super InterfaceC1188e<? super T>, ? extends Object> pVar2 = (p) dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.L$0;
                l.b(obj);
                aVar = aVar4;
                c6 = c11;
                pVar = pVar2;
                dataStoreImpl = dataStoreImpl5;
            }
            if (zVar.f23421a) {
                throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
            }
            T t12 = c6.f23410a;
            dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.L$0 = aVar;
            dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.L$1 = c6;
            dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.L$2 = dataStoreImpl;
            dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.L$3 = null;
            dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.L$4 = null;
            dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.label = 2;
            Object objMo1invoke = pVar.mo1invoke(t12, dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1);
            if (objMo1invoke == obj2) {
                return obj2;
            }
            aVar3 = aVar;
            obj = objMo1invoke;
            c10 = c6;
            dataStoreImpl2 = dataStoreImpl;
            if (!kotlin.jvm.internal.l.a(obj, c10.f23410a)) {
            }
        } catch (Throwable th4) {
            th = th4;
            aVar2 = aVar;
            aVar2.c(null);
            throw th;
        }
    }
}
