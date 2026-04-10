package androidx.datastore.core;

import A.M2;
import Eg.C0833f;
import Eg.E0;
import Eg.F;
import Eg.G;
import Eg.InterfaceC0853q;
import Eg.p0;
import Eg.r;
import Eg.v0;
import Hg.InterfaceC0882e;
import Hg.y;
import Ng.e;
import We.f;
import We.h;
import We.j;
import We.k;
import We.s;
import Xe.u;
import Xe.w;
import af.InterfaceC1188e;
import af.InterfaceC1191h;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.datastore.core.Message;
import androidx.datastore.core.UpdatingDataContextElement;
import androidx.datastore.core.handlers.NoOpCorruptionHandler;
import androidx.exifinterface.media.ExifInterface;
import bf.EnumC1371a;
import cf.AbstractC1446c;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.C;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import lf.p;
import org.apache.poi.ss.util.CellUtil;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000 ]*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0002]^Ba\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u00120\b\u0002\u0010\u000b\u001a*\u0012&\u0012$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00060\u0005\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J4\u0010\u0013\u001a\u00028\u00002\"\u0010\u0012\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0006H\u0096@¢\u0006\u0004\b\u0013\u0010\u0014J \u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00020\u0016H\u0080@¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\tH\u0082@¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\tH\u0082@¢\u0006\u0004\b\u001e\u0010\u001dJ\u001e\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000 2\u0006\u0010\u001f\u001a\u00020\u0016H\u0082@¢\u0006\u0004\b!\u0010\"J\u001e\u0010%\u001a\u00020\t2\f\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000#H\u0082@¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\tH\u0082@¢\u0006\u0004\b'\u0010\u001dJ\u001e\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00000 2\u0006\u0010\u001f\u001a\u00020\u0016H\u0082@¢\u0006\u0004\b(\u0010\"J\u0010\u0010)\u001a\u00028\u0000H\u0082@¢\u0006\u0004\b)\u0010\u001dJ<\u0010,\u001a\u00028\u00002\"\u0010\u0012\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00062\u0006\u0010+\u001a\u00020*H\u0082@¢\u0006\u0004\b,\u0010-J\u001e\u00100\u001a\b\u0012\u0004\u0012\u00028\u00000/2\u0006\u0010.\u001a\u00020\u0016H\u0082@¢\u0006\u0004\b0\u0010\"JI\u00104\u001a\u00028\u0001\"\u0004\b\u0001\u001012\u0006\u0010.\u001a\u00020\u00162\u001c\u00103\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\n02H\u0082@\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b4\u00105R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u00106R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00107R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00108R \u0010:\u001a\b\u0012\u0004\u0012\u00028\u0000098\u0016X\u0096\u0004¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0014\u0010?\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010A\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010D\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00028\u00000F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u001e\u0010J\u001a\f0IR\b\u0012\u0004\u0012\u00028\u00000\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR \u0010N\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000M0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u001b\u0010T\u001a\u00020P8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bQ\u0010O\u001a\u0004\bR\u0010SR \u0010V\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000#0U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR!\u0010\\\u001a\b\u0012\u0004\u0012\u00028\u00000M8@X\u0080\u0084\u0002¢\u0006\f\u001a\u0004\bX\u0010Y*\u0004\bZ\u0010[¨\u0006_"}, d2 = {"Landroidx/datastore/core/DataStoreImpl;", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/datastore/core/DataStore;", "Landroidx/datastore/core/Storage;", "storage", "", "Lkotlin/Function2;", "Landroidx/datastore/core/InitializerApi;", "Laf/e;", "LWe/s;", "", "initTasksList", "Landroidx/datastore/core/CorruptionHandler;", "corruptionHandler", "LEg/F;", "scope", "<init>", "(Landroidx/datastore/core/Storage;Ljava/util/List;Landroidx/datastore/core/CorruptionHandler;LEg/F;)V", "transform", "updateData", "(Llf/p;Laf/e;)Ljava/lang/Object;", "newData", "", "updateCache", "", "writeData$datastore_core_release", "(Ljava/lang/Object;ZLaf/e;)Ljava/lang/Object;", "writeData", "incrementCollector", "(Laf/e;)Ljava/lang/Object;", "decrementCollector", "requireLock", "Landroidx/datastore/core/State;", "readState", "(ZLaf/e;)Ljava/lang/Object;", "Landroidx/datastore/core/Message$Update;", "update", "handleUpdate", "(Landroidx/datastore/core/Message$Update;Laf/e;)Ljava/lang/Object;", "readAndInitOrPropagateAndThrowFailure", "readDataAndUpdateCache", "readDataFromFileOrDefault", "Laf/h;", "callerContext", "transformAndWrite", "(Llf/p;Laf/h;Laf/e;)Ljava/lang/Object;", "hasWriteFileLock", "Landroidx/datastore/core/Data;", "readDataOrHandleCorruption", "R", "Lkotlin/Function1;", "block", "doWithWriteFileLock", "(ZLlf/l;Laf/e;)Ljava/lang/Object;", "Landroidx/datastore/core/Storage;", "Landroidx/datastore/core/CorruptionHandler;", "LEg/F;", "LHg/e;", "data", "LHg/e;", "getData", "()LHg/e;", "LNg/a;", "collectorMutex", "LNg/a;", "collectorCounter", "I", "LEg/p0;", "collectorJob", "LEg/p0;", "Landroidx/datastore/core/DataStoreInMemoryCache;", "inMemoryCache", "Landroidx/datastore/core/DataStoreInMemoryCache;", "Landroidx/datastore/core/DataStoreImpl$InitDataStore;", "readAndInit", "Landroidx/datastore/core/DataStoreImpl$InitDataStore;", "LWe/f;", "Landroidx/datastore/core/StorageConnection;", "storageConnectionDelegate", "LWe/f;", "Landroidx/datastore/core/InterProcessCoordinator;", "coordinator$delegate", "getCoordinator", "()Landroidx/datastore/core/InterProcessCoordinator;", "coordinator", "Landroidx/datastore/core/SimpleActor;", "writeActor", "Landroidx/datastore/core/SimpleActor;", "getStorageConnection$datastore_core_release", "()Landroidx/datastore/core/StorageConnection;", "getStorageConnection$datastore_core_release$delegate", "(Landroidx/datastore/core/DataStoreImpl;)Ljava/lang/Object;", "storageConnection", "Companion", "InitDataStore", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DataStoreImpl<T> implements DataStore<T> {
    private static final String BUG_MESSAGE = "This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542";
    private int collectorCounter;
    private p0 collectorJob;
    private final Ng.a collectorMutex;

    /* JADX INFO: renamed from: coordinator$delegate, reason: from kotlin metadata */
    private final f coordinator;
    private final CorruptionHandler<T> corruptionHandler;
    private final InterfaceC0882e<T> data;
    private final DataStoreInMemoryCache<T> inMemoryCache;
    private final DataStoreImpl<T>.InitDataStore readAndInit;
    private final F scope;
    private final Storage<T> storage;
    private final f<StorageConnection<T>> storageConnectionDelegate;
    private final SimpleActor<Message.Update<T>> writeActor;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\b\u0082\u0004\u0018\u00002\u00020\u0001B7\u0012.\u0010\b\u001a*\u0012&\u0012$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00030\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0006H\u0094@¢\u0006\u0004\b\u000b\u0010\fR@\u0010\r\u001a,\u0012&\u0012$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/datastore/core/DataStoreImpl$InitDataStore;", "Landroidx/datastore/core/RunOnce;", "", "Lkotlin/Function2;", "Landroidx/datastore/core/InitializerApi;", "Laf/e;", "LWe/s;", "", "initTasksList", "<init>", "(Landroidx/datastore/core/DataStoreImpl;Ljava/util/List;)V", "doRun", "(Laf/e;)Ljava/lang/Object;", "initTasks", "Ljava/util/List;", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class InitDataStore extends RunOnce {
        private List<? extends p<? super InitializerApi<T>, ? super InterfaceC1188e<? super s>, ? extends Object>> initTasks;
        final /* synthetic */ DataStoreImpl<T> this$0;

        public InitDataStore(DataStoreImpl dataStoreImpl, List<? extends p<? super InitializerApi<T>, ? super InterfaceC1188e<? super s>, ? extends Object>> initTasksList) {
            l.f(initTasksList, "initTasksList");
            this.this$0 = dataStoreImpl;
            this.initTasks = u.s0(initTasksList);
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // androidx.datastore.core.RunOnce
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object doRun(InterfaceC1188e<? super s> interfaceC1188e) throws CorruptionException {
            DataStoreImpl$InitDataStore$doRun$1 dataStoreImpl$InitDataStore$doRun$1;
            Data data;
            if (interfaceC1188e instanceof DataStoreImpl$InitDataStore$doRun$1) {
                dataStoreImpl$InitDataStore$doRun$1 = (DataStoreImpl$InitDataStore$doRun$1) interfaceC1188e;
                int i10 = dataStoreImpl$InitDataStore$doRun$1.label;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    dataStoreImpl$InitDataStore$doRun$1.label = i10 - Integer.MIN_VALUE;
                } else {
                    dataStoreImpl$InitDataStore$doRun$1 = new DataStoreImpl$InitDataStore$doRun$1(this, interfaceC1188e);
                }
            }
            Object dataOrHandleCorruption = dataStoreImpl$InitDataStore$doRun$1.result;
            EnumC1371a enumC1371a = EnumC1371a.f11494a;
            int i11 = dataStoreImpl$InitDataStore$doRun$1.label;
            if (i11 == 0) {
                We.l.b(dataOrHandleCorruption);
                List<? extends p<? super InitializerApi<T>, ? super InterfaceC1188e<? super s>, ? extends Object>> list = this.initTasks;
                if (list != null) {
                    l.c(list);
                    if (!list.isEmpty()) {
                        InterProcessCoordinator coordinator = this.this$0.getCoordinator();
                        DataStoreImpl$InitDataStore$doRun$initData$1 dataStoreImpl$InitDataStore$doRun$initData$1 = new DataStoreImpl$InitDataStore$doRun$initData$1(this.this$0, this, null);
                        dataStoreImpl$InitDataStore$doRun$1.L$0 = this;
                        dataStoreImpl$InitDataStore$doRun$1.label = 2;
                        dataOrHandleCorruption = coordinator.lock(dataStoreImpl$InitDataStore$doRun$initData$1, dataStoreImpl$InitDataStore$doRun$1);
                        if (dataOrHandleCorruption == enumC1371a) {
                            return enumC1371a;
                        }
                        data = (Data) dataOrHandleCorruption;
                    }
                }
                DataStoreImpl<T> dataStoreImpl = this.this$0;
                dataStoreImpl$InitDataStore$doRun$1.L$0 = this;
                dataStoreImpl$InitDataStore$doRun$1.label = 1;
                dataOrHandleCorruption = dataStoreImpl.readDataOrHandleCorruption(false, dataStoreImpl$InitDataStore$doRun$1);
                if (dataOrHandleCorruption == enumC1371a) {
                    return enumC1371a;
                }
                data = (Data) dataOrHandleCorruption;
            } else if (i11 == 1) {
                this = (InitDataStore) dataStoreImpl$InitDataStore$doRun$1.L$0;
                We.l.b(dataOrHandleCorruption);
                data = (Data) dataOrHandleCorruption;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = (InitDataStore) dataStoreImpl$InitDataStore$doRun$1.L$0;
                We.l.b(dataOrHandleCorruption);
                data = (Data) dataOrHandleCorruption;
            }
            ((DataStoreImpl) this.this$0).inMemoryCache.tryUpdate(data);
            return s.f9920a;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.core.DataStoreImpl$decrementCollector$1, reason: invalid class name */
    @InterfaceC1448e(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", l = {544}, m = "decrementCollector")
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class AnonymousClass1 extends AbstractC1446c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ DataStoreImpl<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(DataStoreImpl<T> dataStoreImpl, InterfaceC1188e<? super AnonymousClass1> interfaceC1188e) {
            super(interfaceC1188e);
            this.this$0 = dataStoreImpl;
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.decrementCollector(this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: androidx.datastore.core.DataStoreImpl$doWithWriteFileLock$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0003\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u0002H\u008a@"}, d2 = {"<anonymous>", "R", ExifInterface.GPS_DIRECTION_TRUE}, k = 3, mv = {1, 8, 0}, xi = 48)
    @InterfaceC1448e(c = "androidx.datastore.core.DataStoreImpl$doWithWriteFileLock$3", f = "DataStoreImpl.kt", l = {TypedValues.CycleType.TYPE_PATH_ROTATE}, m = "invokeSuspend")
    public static final class AnonymousClass3<R> extends AbstractC1452i implements lf.l<InterfaceC1188e<? super R>, Object> {
        final /* synthetic */ lf.l<InterfaceC1188e<? super R>, Object> $block;
        int label;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: lf.l<? super af.e<? super R>, ? extends java.lang.Object> */
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass3(lf.l<? super InterfaceC1188e<? super R>, ? extends Object> lVar, InterfaceC1188e<? super AnonymousClass3> interfaceC1188e) {
            super(1, interfaceC1188e);
            this.$block = lVar;
        }

        @Override // cf.AbstractC1444a
        public final InterfaceC1188e<s> create(InterfaceC1188e<?> interfaceC1188e) {
            return new AnonymousClass3(this.$block, interfaceC1188e);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;)Ljava/lang/Object; */
        @Override // lf.l
        public final Object invoke(InterfaceC1188e<? super R> interfaceC1188e) {
            return ((AnonymousClass3) create(interfaceC1188e)).invokeSuspend(s.f9920a);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            EnumC1371a enumC1371a = EnumC1371a.f11494a;
            int i10 = this.label;
            if (i10 == 0) {
                We.l.b(obj);
                lf.l<InterfaceC1188e<? super R>, Object> lVar = this.$block;
                this.label = 1;
                obj = lVar.invoke(this);
                if (obj == enumC1371a) {
                    return enumC1371a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                We.l.b(obj);
            }
            return obj;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.core.DataStoreImpl$handleUpdate$1, reason: invalid class name and case insensitive filesystem */
    @InterfaceC1448e(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", l = {237, 243, 246}, m = "handleUpdate")
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class C12321 extends AbstractC1446c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ DataStoreImpl<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12321(DataStoreImpl<T> dataStoreImpl, InterfaceC1188e<? super C12321> interfaceC1188e) {
            super(interfaceC1188e);
            this.this$0 = dataStoreImpl;
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.handleUpdate(null, this);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.core.DataStoreImpl$incrementCollector$1, reason: invalid class name and case insensitive filesystem */
    @InterfaceC1448e(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", l = {544}, m = "incrementCollector")
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class C12331 extends AbstractC1446c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ DataStoreImpl<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12331(DataStoreImpl<T> dataStoreImpl, InterfaceC1188e<? super C12331> interfaceC1188e) {
            super(interfaceC1188e);
            this.this$0 = dataStoreImpl;
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.incrementCollector(this);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.core.DataStoreImpl$readAndInitOrPropagateAndThrowFailure$1, reason: invalid class name and case insensitive filesystem */
    @InterfaceC1448e(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", l = {264, 266}, m = "readAndInitOrPropagateAndThrowFailure")
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class C12341 extends AbstractC1446c {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ DataStoreImpl<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12341(DataStoreImpl<T> dataStoreImpl, InterfaceC1188e<? super C12341> interfaceC1188e) {
            super(interfaceC1188e);
            this.this$0 = dataStoreImpl;
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.readAndInitOrPropagateAndThrowFailure(this);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$1, reason: invalid class name and case insensitive filesystem */
    @InterfaceC1448e(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", l = {287, 296, 304}, m = "readDataAndUpdateCache")
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class C12351 extends AbstractC1446c {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ DataStoreImpl<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12351(DataStoreImpl<T> dataStoreImpl, InterfaceC1188e<? super C12351> interfaceC1188e) {
            super(interfaceC1188e);
            this.this$0 = dataStoreImpl;
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.readDataAndUpdateCache(false, this);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$3, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0004\u0012\u00020\u00030\u0001\"\u0004\b\u0000\u0010\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "LWe/j;", "Landroidx/datastore/core/State;", "", "<anonymous>", "()LWe/j;"}, k = 3, mv = {1, 8, 0})
    @InterfaceC1448e(c = "androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$3", f = "DataStoreImpl.kt", l = {298, 300}, m = "invokeSuspend")
    public static final class C12363 extends AbstractC1452i implements lf.l<InterfaceC1188e<? super j<? extends State<T>, ? extends Boolean>>, Object> {
        Object L$0;
        int label;
        final /* synthetic */ DataStoreImpl<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12363(DataStoreImpl<T> dataStoreImpl, InterfaceC1188e<? super C12363> interfaceC1188e) {
            super(1, interfaceC1188e);
            this.this$0 = dataStoreImpl;
        }

        @Override // cf.AbstractC1444a
        public final InterfaceC1188e<s> create(InterfaceC1188e<?> interfaceC1188e) {
            return new C12363(this.this$0, interfaceC1188e);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;)Ljava/lang/Object; */
        @Override // lf.l
        public final Object invoke(InterfaceC1188e<? super j<? extends State<T>, Boolean>> interfaceC1188e) {
            return ((C12363) create(interfaceC1188e)).invokeSuspend(s.f9920a);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            Throwable th2;
            State readException;
            EnumC1371a enumC1371a = EnumC1371a.f11494a;
            int i10 = this.label;
            try {
            } catch (Throwable th3) {
                InterProcessCoordinator coordinator = this.this$0.getCoordinator();
                this.L$0 = th3;
                this.label = 2;
                Object version = coordinator.getVersion(this);
                if (version == enumC1371a) {
                    return enumC1371a;
                }
                obj = version;
                th2 = th3;
            }
            if (i10 == 0) {
                We.l.b(obj);
                DataStoreImpl<T> dataStoreImpl = this.this$0;
                this.label = 1;
                obj = dataStoreImpl.readDataOrHandleCorruption(true, this);
                if (obj == enumC1371a) {
                    return enumC1371a;
                }
            } else {
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    th2 = (Throwable) this.L$0;
                    We.l.b(obj);
                    readException = new ReadException(th2, ((Number) obj).intValue());
                    return new j(readException, Boolean.TRUE);
                }
                We.l.b(obj);
            }
            readException = (State) obj;
            return new j(readException, Boolean.TRUE);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$4, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0004\u0012\u00020\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "", CellUtil.LOCKED, "LWe/j;", "Landroidx/datastore/core/State;", "<anonymous>", "(Z)LWe/j;"}, k = 3, mv = {1, 8, 0})
    @InterfaceC1448e(c = "androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$4", f = "DataStoreImpl.kt", l = {306, 309}, m = "invokeSuspend")
    public static final class AnonymousClass4 extends AbstractC1452i implements p<Boolean, InterfaceC1188e<? super j<? extends State<T>, ? extends Boolean>>, Object> {
        final /* synthetic */ int $cachedVersion;
        Object L$0;
        /* synthetic */ boolean Z$0;
        int label;
        final /* synthetic */ DataStoreImpl<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(DataStoreImpl<T> dataStoreImpl, int i10, InterfaceC1188e<? super AnonymousClass4> interfaceC1188e) {
            super(2, interfaceC1188e);
            this.this$0 = dataStoreImpl;
            this.$cachedVersion = i10;
        }

        @Override // cf.AbstractC1444a
        public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.this$0, this.$cachedVersion, interfaceC1188e);
            anonymousClass4.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass4;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // lf.p
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Object mo1invoke(Boolean bool, Object obj) {
            return invoke(bool.booleanValue(), (InterfaceC1188e) obj);
        }

        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:30:0x0006 */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v12 */
        /* JADX WARN: Type inference failed for: r1v13 */
        /* JADX WARN: Type inference failed for: r1v2, types: [boolean] */
        /* JADX WARN: Type inference failed for: r1v3 */
        /* JADX WARN: Type inference failed for: r1v4 */
        /* JADX WARN: Type inference failed for: r1v6 */
        /* JADX WARN: Type inference failed for: r1v9 */
        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            int iIntValue;
            Throwable th2;
            boolean z4;
            State readException;
            ?? r12;
            ?? r13;
            EnumC1371a enumC1371a = EnumC1371a.f11494a;
            ?? r14 = this.label;
            try {
            } catch (Throwable th3) {
                if (r14 == 0) {
                    iIntValue = this.$cachedVersion;
                    th2 = th3;
                    r13 = r14;
                    readException = new ReadException(th2, iIntValue);
                    r12 = r13;
                    return new j(readException, Boolean.valueOf((boolean) r12));
                }
                InterProcessCoordinator coordinator = this.this$0.getCoordinator();
                this.L$0 = th3;
                this.Z$0 = r14;
                this.label = 2;
                Object version = coordinator.getVersion(this);
                if (version == enumC1371a) {
                    return enumC1371a;
                }
                z4 = r14 == true ? 1 : 0;
                obj = version;
                th2 = th3;
            }
            if (r14 == 0) {
                We.l.b(obj);
                boolean z7 = this.Z$0;
                DataStoreImpl<T> dataStoreImpl = this.this$0;
                this.Z$0 = z7;
                this.label = 1;
                obj = dataStoreImpl.readDataOrHandleCorruption(z7, this);
                r14 = z7;
                if (obj == enumC1371a) {
                    return enumC1371a;
                }
            } else {
                if (r14 != 1) {
                    if (r14 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z4 = this.Z$0;
                    th2 = (Throwable) this.L$0;
                    We.l.b(obj);
                    iIntValue = ((Number) obj).intValue();
                    r13 = z4;
                    readException = new ReadException(th2, iIntValue);
                    r12 = r13;
                    return new j(readException, Boolean.valueOf((boolean) r12));
                }
                boolean z10 = this.Z$0;
                We.l.b(obj);
                r14 = z10;
            }
            readException = (State) obj;
            r12 = r14;
            return new j(readException, Boolean.valueOf((boolean) r12));
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public final Object invoke(boolean z4, InterfaceC1188e<? super j<? extends State<T>, Boolean>> interfaceC1188e) {
            return ((AnonymousClass4) create(Boolean.valueOf(z4), interfaceC1188e)).invokeSuspend(s.f9920a);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$1, reason: invalid class name and case insensitive filesystem */
    @InterfaceC1448e(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", l = {365, 366, 368, 369, 380, 384}, m = "readDataOrHandleCorruption")
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class C12371 extends AbstractC1446c {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ DataStoreImpl<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12371(DataStoreImpl<T> dataStoreImpl, InterfaceC1188e<? super C12371> interfaceC1188e) {
            super(interfaceC1188e);
            this.this$0 = dataStoreImpl;
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.readDataOrHandleCorruption(false, this);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "Landroidx/datastore/core/Data;", ExifInterface.GPS_DIRECTION_TRUE, CellUtil.LOCKED, ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @InterfaceC1448e(c = "androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$2", f = "DataStoreImpl.kt", l = {370, 371}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends AbstractC1452i implements p<Boolean, InterfaceC1188e<? super Data<T>>, Object> {
        final /* synthetic */ int $preLockVersion;
        Object L$0;
        /* synthetic */ boolean Z$0;
        int label;
        final /* synthetic */ DataStoreImpl<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(DataStoreImpl<T> dataStoreImpl, int i10, InterfaceC1188e<? super AnonymousClass2> interfaceC1188e) {
            super(2, interfaceC1188e);
            this.this$0 = dataStoreImpl;
            this.$preLockVersion = i10;
        }

        @Override // cf.AbstractC1444a
        public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, this.$preLockVersion, interfaceC1188e);
            anonymousClass2.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass2;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // lf.p
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Object mo1invoke(Boolean bool, Object obj) {
            return invoke(bool.booleanValue(), (InterfaceC1188e) obj);
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0058  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x005d  */
        @Override // cf.AbstractC1444a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            boolean z4;
            int iIntValue;
            Object obj2;
            EnumC1371a enumC1371a = EnumC1371a.f11494a;
            int i10 = this.label;
            if (i10 == 0) {
                We.l.b(obj);
                z4 = this.Z$0;
                DataStoreImpl<T> dataStoreImpl = this.this$0;
                this.Z$0 = z4;
                this.label = 1;
                obj = dataStoreImpl.readDataFromFileOrDefault(this);
                if (obj == enumC1371a) {
                    return enumC1371a;
                }
            } else {
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj2 = this.L$0;
                    We.l.b(obj);
                    iIntValue = ((Number) obj).intValue();
                    return new Data(obj2, obj2 != null ? obj2.hashCode() : 0, iIntValue);
                }
                z4 = this.Z$0;
                We.l.b(obj);
            }
            if (!z4) {
                Object obj3 = obj;
                iIntValue = this.$preLockVersion;
                obj2 = obj3;
                return new Data(obj2, obj2 != null ? obj2.hashCode() : 0, iIntValue);
            }
            InterProcessCoordinator coordinator = this.this$0.getCoordinator();
            this.L$0 = obj;
            this.label = 2;
            Object version = coordinator.getVersion(this);
            if (version == enumC1371a) {
                return enumC1371a;
            }
            Object obj4 = obj;
            obj = version;
            obj2 = obj4;
            iIntValue = ((Number) obj).intValue();
            return new Data(obj2, obj2 != null ? obj2.hashCode() : 0, iIntValue);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public final Object invoke(boolean z4, InterfaceC1188e<? super Data<T>> interfaceC1188e) {
            return ((AnonymousClass2) create(Boolean.valueOf(z4), interfaceC1188e)).invokeSuspend(s.f9920a);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$3, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "LWe/s;", "<anonymous>", "()V"}, k = 3, mv = {1, 8, 0})
    @InterfaceC1448e(c = "androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$3", f = "DataStoreImpl.kt", l = {387, 388, 390}, m = "invokeSuspend")
    public static final class C12383 extends AbstractC1452i implements lf.l<InterfaceC1188e<? super s>, Object> {
        final /* synthetic */ C<T> $newData;
        final /* synthetic */ A $version;
        Object L$0;
        int label;
        final /* synthetic */ DataStoreImpl<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12383(C<T> c6, DataStoreImpl<T> dataStoreImpl, A a10, InterfaceC1188e<? super C12383> interfaceC1188e) {
            super(1, interfaceC1188e);
            this.$newData = c6;
            this.this$0 = dataStoreImpl;
            this.$version = a10;
        }

        @Override // cf.AbstractC1444a
        public final InterfaceC1188e<s> create(InterfaceC1188e<?> interfaceC1188e) {
            return new C12383(this.$newData, this.this$0, this.$version, interfaceC1188e);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;)Ljava/lang/Object; */
        @Override // lf.l
        public final Object invoke(InterfaceC1188e<? super s> interfaceC1188e) {
            return ((C12383) create(interfaceC1188e)).invokeSuspend(s.f9920a);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            A a10;
            C<T> c6;
            A a11;
            EnumC1371a enumC1371a = EnumC1371a.f11494a;
            int i10 = this.label;
            try {
            } catch (CorruptionException unused) {
                A a12 = this.$version;
                DataStoreImpl<T> dataStoreImpl = this.this$0;
                T t10 = this.$newData.f23410a;
                this.L$0 = a12;
                this.label = 3;
                Object objWriteData$datastore_core_release = dataStoreImpl.writeData$datastore_core_release(t10, true, this);
                if (objWriteData$datastore_core_release == enumC1371a) {
                    return enumC1371a;
                }
                obj = (T) objWriteData$datastore_core_release;
                a10 = a12;
            }
            if (i10 == 0) {
                We.l.b(obj);
                c6 = this.$newData;
                DataStoreImpl<T> dataStoreImpl2 = this.this$0;
                this.L$0 = c6;
                this.label = 1;
                obj = (T) dataStoreImpl2.readDataFromFileOrDefault(this);
                if (obj == enumC1371a) {
                    return enumC1371a;
                }
            } else {
                if (i10 != 1) {
                    if (i10 == 2) {
                        a11 = (A) this.L$0;
                        We.l.b(obj);
                        a11.f23408a = ((Number) obj).intValue();
                        return s.f9920a;
                    }
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    a10 = (A) this.L$0;
                    We.l.b(obj);
                    a10.f23408a = ((Number) obj).intValue();
                    return s.f9920a;
                }
                c6 = (C) this.L$0;
                We.l.b(obj);
            }
            c6.f23410a = (T) obj;
            a11 = this.$version;
            InterProcessCoordinator coordinator = this.this$0.getCoordinator();
            this.L$0 = a11;
            this.label = 2;
            obj = (T) coordinator.getVersion(this);
            if (obj == enumC1371a) {
                return enumC1371a;
            }
            a11.f23408a = ((Number) obj).intValue();
            return s.f9920a;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.core.DataStoreImpl$readState$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "LEg/F;", "Landroidx/datastore/core/State;", "<anonymous>", "(LEg/F;)Landroidx/datastore/core/State;"}, k = 3, mv = {1, 8, 0})
    @InterfaceC1448e(c = "androidx.datastore.core.DataStoreImpl$readState$2", f = "DataStoreImpl.kt", l = {218, 226}, m = "invokeSuspend")
    public static final class C12392 extends AbstractC1452i implements p<F, InterfaceC1188e<? super State<T>>, Object> {
        final /* synthetic */ boolean $requireLock;
        int label;
        final /* synthetic */ DataStoreImpl<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12392(DataStoreImpl<T> dataStoreImpl, boolean z4, InterfaceC1188e<? super C12392> interfaceC1188e) {
            super(2, interfaceC1188e);
            this.this$0 = dataStoreImpl;
            this.$requireLock = z4;
        }

        @Override // cf.AbstractC1444a
        public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
            return new C12392(this.this$0, this.$requireLock, interfaceC1188e);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
        @Override // lf.p
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Object mo1invoke(F f10, InterfaceC1188e<? super State<T>> interfaceC1188e) {
            return ((C12392) create(f10, interfaceC1188e)).invokeSuspend(s.f9920a);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            EnumC1371a enumC1371a = EnumC1371a.f11494a;
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    We.l.b(obj);
                    if (((DataStoreImpl) this.this$0).inMemoryCache.getCurrentState() instanceof Final) {
                        return ((DataStoreImpl) this.this$0).inMemoryCache.getCurrentState();
                    }
                    DataStoreImpl<T> dataStoreImpl = this.this$0;
                    this.label = 1;
                    if (dataStoreImpl.readAndInitOrPropagateAndThrowFailure(this) == enumC1371a) {
                        return enumC1371a;
                    }
                } else {
                    if (i10 != 1) {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        We.l.b(obj);
                        return (State) obj;
                    }
                    We.l.b(obj);
                }
                DataStoreImpl<T> dataStoreImpl2 = this.this$0;
                boolean z4 = this.$requireLock;
                this.label = 2;
                obj = dataStoreImpl2.readDataAndUpdateCache(z4, this);
                if (obj == enumC1371a) {
                    return enumC1371a;
                }
                return (State) obj;
            } catch (Throwable th2) {
                return new ReadException(th2, -1);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.core.DataStoreImpl$transformAndWrite$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\u008a@"}, d2 = {"<anonymous>", ExifInterface.GPS_DIRECTION_TRUE}, k = 3, mv = {1, 8, 0}, xi = 48)
    @InterfaceC1448e(c = "androidx.datastore.core.DataStoreImpl$transformAndWrite$2", f = "DataStoreImpl.kt", l = {330, 331, 337}, m = "invokeSuspend")
    public static final class C12402 extends AbstractC1452i implements lf.l<InterfaceC1188e<? super T>, Object> {
        final /* synthetic */ InterfaceC1191h $callerContext;
        final /* synthetic */ p<T, InterfaceC1188e<? super T>, Object> $transform;
        Object L$0;
        int label;
        final /* synthetic */ DataStoreImpl<T> this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: lf.p<? super T, ? super af.e<? super T>, ? extends java.lang.Object> */
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C12402(DataStoreImpl<T> dataStoreImpl, InterfaceC1191h interfaceC1191h, p<? super T, ? super InterfaceC1188e<? super T>, ? extends Object> pVar, InterfaceC1188e<? super C12402> interfaceC1188e) {
            super(1, interfaceC1188e);
            this.this$0 = dataStoreImpl;
            this.$callerContext = interfaceC1191h;
            this.$transform = pVar;
        }

        @Override // cf.AbstractC1444a
        public final InterfaceC1188e<s> create(InterfaceC1188e<?> interfaceC1188e) {
            return new C12402(this.this$0, this.$callerContext, this.$transform, interfaceC1188e);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;)Ljava/lang/Object; */
        @Override // lf.l
        public final Object invoke(InterfaceC1188e<? super T> interfaceC1188e) {
            return ((C12402) create(interfaceC1188e)).invokeSuspend(s.f9920a);
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type af.e to androidx.datastore.core.DataStoreImpl$transformAndWrite$2 for r8v6 'this'  af.e
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // cf.AbstractC1444a
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                bf.a r0 = bf.EnumC1371a.f11494a
                int r1 = r8.label
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L29
                if (r1 == r4) goto L25
                if (r1 == r3) goto L1d
                if (r1 != r2) goto L15
                java.lang.Object r8 = r8.L$0
                We.l.b(r9)
                goto L6a
            L15:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L1d:
                java.lang.Object r1 = r8.L$0
                androidx.datastore.core.Data r1 = (androidx.datastore.core.Data) r1
                We.l.b(r9)
                goto L4f
            L25:
                We.l.b(r9)
                goto L37
            L29:
                We.l.b(r9)
                androidx.datastore.core.DataStoreImpl<T> r9 = r8.this$0
                r8.label = r4
                java.lang.Object r9 = androidx.datastore.core.DataStoreImpl.access$readDataOrHandleCorruption(r9, r4, r8)
                if (r9 != r0) goto L37
                return r0
            L37:
                r1 = r9
                androidx.datastore.core.Data r1 = (androidx.datastore.core.Data) r1
                af.h r9 = r8.$callerContext
                androidx.datastore.core.DataStoreImpl$transformAndWrite$2$newData$1 r5 = new androidx.datastore.core.DataStoreImpl$transformAndWrite$2$newData$1
                lf.p<T, af.e<? super T>, java.lang.Object> r6 = r8.$transform
                r7 = 0
                r5.<init>(r6, r1, r7)
                r8.L$0 = r1
                r8.label = r3
                java.lang.Object r9 = Eg.C0833f.e(r5, r9, r8)
                if (r9 != r0) goto L4f
                return r0
            L4f:
                r1.checkHashCode()
                java.lang.Object r1 = r1.getValue()
                boolean r1 = kotlin.jvm.internal.l.a(r1, r9)
                if (r1 != 0) goto L6b
                androidx.datastore.core.DataStoreImpl<T> r1 = r8.this$0
                r8.L$0 = r9
                r8.label = r2
                java.lang.Object r8 = r1.writeData$datastore_core_release(r9, r4, r8)
                if (r8 != r0) goto L69
                return r0
            L69:
                r8 = r9
            L6a:
                r9 = r8
            L6b:
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.DataStoreImpl.C12402.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.core.DataStoreImpl$updateData$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "LEg/F;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @InterfaceC1448e(c = "androidx.datastore.core.DataStoreImpl$updateData$2", f = "DataStoreImpl.kt", l = {169}, m = "invokeSuspend")
    public static final class C12412 extends AbstractC1452i implements p<F, InterfaceC1188e<? super T>, Object> {
        final /* synthetic */ p<T, InterfaceC1188e<? super T>, Object> $transform;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ DataStoreImpl<T> this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: lf.p<? super T, ? super af.e<? super T>, ? extends java.lang.Object> */
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C12412(DataStoreImpl<T> dataStoreImpl, p<? super T, ? super InterfaceC1188e<? super T>, ? extends Object> pVar, InterfaceC1188e<? super C12412> interfaceC1188e) {
            super(2, interfaceC1188e);
            this.this$0 = dataStoreImpl;
            this.$transform = pVar;
        }

        @Override // cf.AbstractC1444a
        public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
            C12412 c12412 = new C12412(this.this$0, this.$transform, interfaceC1188e);
            c12412.L$0 = obj;
            return c12412;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
        @Override // lf.p
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Object mo1invoke(F f10, InterfaceC1188e<? super T> interfaceC1188e) {
            return ((C12412) create(f10, interfaceC1188e)).invokeSuspend(s.f9920a);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            EnumC1371a enumC1371a = EnumC1371a.f11494a;
            int i10 = this.label;
            if (i10 == 0) {
                We.l.b(obj);
                F f10 = (F) this.L$0;
                r rVarA = v0.a();
                ((DataStoreImpl) this.this$0).writeActor.offer(new Message.Update(this.$transform, rVarA, ((DataStoreImpl) this.this$0).inMemoryCache.getCurrentState(), f10.getCoroutineContext()));
                this.label = 1;
                obj = rVarA.l(this);
                if (obj == enumC1371a) {
                    return enumC1371a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                We.l.b(obj);
            }
            return obj;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public DataStoreImpl(Storage<T> storage, List<? extends p<? super InitializerApi<T>, ? super InterfaceC1188e<? super s>, ? extends Object>> initTasksList, CorruptionHandler<T> corruptionHandler, F scope) {
        l.f(storage, "storage");
        l.f(initTasksList, "initTasksList");
        l.f(corruptionHandler, "corruptionHandler");
        l.f(scope, "scope");
        this.storage = storage;
        this.corruptionHandler = corruptionHandler;
        this.scope = scope;
        this.data = new y(new DataStoreImpl$data$1(this, null));
        this.collectorMutex = e.a();
        this.inMemoryCache = new DataStoreInMemoryCache<>();
        this.readAndInit = new InitDataStore(this, initTasksList);
        this.storageConnectionDelegate = Ag.a.w(new DataStoreImpl$storageConnectionDelegate$1(this));
        this.coordinator = Ag.a.w(new DataStoreImpl$coordinator$2(this));
        this.writeActor = new SimpleActor<>(scope, new DataStoreImpl$writeActor$1(this), DataStoreImpl$writeActor$2.INSTANCE, new DataStoreImpl$writeActor$3(this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object decrementCollector(InterfaceC1188e<? super s> interfaceC1188e) {
        AnonymousClass1 anonymousClass1;
        Ng.a aVar;
        if (interfaceC1188e instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) interfaceC1188e;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(this, interfaceC1188e);
            }
        }
        Object obj = anonymousClass1.result;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i11 = anonymousClass1.label;
        if (i11 == 0) {
            We.l.b(obj);
            aVar = this.collectorMutex;
            anonymousClass1.L$0 = this;
            anonymousClass1.L$1 = aVar;
            anonymousClass1.label = 1;
            if (aVar.b(anonymousClass1) == enumC1371a) {
                return enumC1371a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Ng.a aVar2 = (Ng.a) anonymousClass1.L$1;
            DataStoreImpl<T> dataStoreImpl = (DataStoreImpl) anonymousClass1.L$0;
            We.l.b(obj);
            aVar = aVar2;
            this = dataStoreImpl;
        }
        try {
            int i12 = this.collectorCounter - 1;
            this.collectorCounter = i12;
            if (i12 == 0) {
                p0 p0Var = this.collectorJob;
                if (p0Var != null) {
                    p0Var.a(null);
                }
                this.collectorJob = null;
            }
            s sVar = s.f9920a;
            aVar.c(null);
            return s.f9920a;
        } catch (Throwable th2) {
            aVar.c(null);
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <R> Object doWithWriteFileLock(boolean z4, lf.l<? super InterfaceC1188e<? super R>, ? extends Object> lVar, InterfaceC1188e<? super R> interfaceC1188e) {
        return z4 ? lVar.invoke(interfaceC1188e) : getCoordinator().lock(new AnonymousClass3(lVar, null), interfaceC1188e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterProcessCoordinator getCoordinator() {
        return (InterProcessCoordinator) this.coordinator.getValue();
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:16:0x0032 */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r8v11, types: [androidx.datastore.core.DataStoreImpl] */
    /* JADX WARN: Type inference failed for: r8v13, types: [Eg.q] */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object handleUpdate(Message.Update<T> update, InterfaceC1188e<? super s> interfaceC1188e) {
        C12321 c12321;
        InterfaceC0853q interfaceC0853q;
        InterfaceC0853q<T> ack;
        ?? r82;
        Object objTransformAndWrite;
        ?? r83;
        if (interfaceC1188e instanceof C12321) {
            c12321 = (C12321) interfaceC1188e;
            int i10 = c12321.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c12321.label = i10 - Integer.MIN_VALUE;
            } else {
                c12321 = new C12321(this, interfaceC1188e);
            }
        }
        Object objA = c12321.result;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i11 = c12321.label;
        boolean z4 = true;
        if (i11 != 0) {
            try {
                if (i11 == 1) {
                    interfaceC0853q = (InterfaceC0853q) c12321.L$0;
                } else if (i11 == 2) {
                    InterfaceC0853q<T> interfaceC0853q2 = (InterfaceC0853q) c12321.L$2;
                    DataStoreImpl dataStoreImpl = (DataStoreImpl) c12321.L$1;
                    Message.Update<T> update2 = (Message.Update) c12321.L$0;
                    We.l.b(objA);
                    ack = interfaceC0853q2;
                    boolean z7 = (DataStoreImpl<T>) dataStoreImpl;
                    update = update2;
                    r82 = z7;
                    p<T, InterfaceC1188e<? super T>, Object> transform = update.getTransform();
                    InterfaceC1191h callerContext = update.getCallerContext();
                    c12321.L$0 = ack;
                    c12321.L$1 = null;
                    c12321.L$2 = null;
                    c12321.label = 3;
                    objTransformAndWrite = r82.transformAndWrite(transform, callerContext, c12321);
                    if (objTransformAndWrite == enumC1371a) {
                        return enumC1371a;
                    }
                    InterfaceC0853q<T> interfaceC0853q3 = ack;
                    objA = objTransformAndWrite;
                    r83 = interfaceC0853q3;
                } else {
                    if (i11 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC0853q = (InterfaceC0853q) c12321.L$0;
                }
                We.l.b(objA);
                r83 = interfaceC0853q;
            } catch (Throwable th2) {
                th = th2;
                objA = We.l.a(th);
                r83 = this;
            }
        } else {
            We.l.b(objA);
            ack = update.getAck();
            try {
                State<T> currentState = this.inMemoryCache.getCurrentState();
                if (currentState instanceof Data) {
                    p<T, InterfaceC1188e<? super T>, Object> transform2 = update.getTransform();
                    InterfaceC1191h callerContext2 = update.getCallerContext();
                    c12321.L$0 = ack;
                    c12321.label = 1;
                    objTransformAndWrite = transformAndWrite(transform2, callerContext2, c12321);
                    if (objTransformAndWrite == enumC1371a) {
                        return enumC1371a;
                    }
                    InterfaceC0853q<T> interfaceC0853q32 = ack;
                    objA = objTransformAndWrite;
                    r83 = interfaceC0853q32;
                } else {
                    if (!(currentState instanceof ReadException)) {
                        z4 = currentState instanceof UnInitialized;
                    }
                    if (!z4) {
                        if (currentState instanceof Final) {
                            throw ((Final) currentState).getFinalException();
                        }
                        throw new h();
                    }
                    if (currentState != update.getLastState()) {
                        l.d(currentState, "null cannot be cast to non-null type androidx.datastore.core.ReadException<T of androidx.datastore.core.DataStoreImpl.handleUpdate$lambda$2>");
                        throw ((ReadException) currentState).getReadException();
                    }
                    c12321.L$0 = update;
                    c12321.L$1 = this;
                    c12321.L$2 = ack;
                    c12321.label = 2;
                    Object andInitOrPropagateAndThrowFailure = readAndInitOrPropagateAndThrowFailure(c12321);
                    this = this;
                    if (andInitOrPropagateAndThrowFailure == enumC1371a) {
                        return enumC1371a;
                    }
                    p<T, InterfaceC1188e<? super T>, Object> transform3 = update.getTransform();
                    InterfaceC1191h callerContext3 = update.getCallerContext();
                    c12321.L$0 = ack;
                    c12321.L$1 = null;
                    c12321.L$2 = null;
                    c12321.label = 3;
                    objTransformAndWrite = r82.transformAndWrite(transform3, callerContext3, c12321);
                    if (objTransformAndWrite == enumC1371a) {
                    }
                    InterfaceC0853q<T> interfaceC0853q322 = ack;
                    objA = objTransformAndWrite;
                    r83 = interfaceC0853q322;
                }
            } catch (Throwable th3) {
                th = th3;
                this = (DataStoreImpl<T>) ack;
                objA = We.l.a(th);
                r83 = this;
            }
        }
        Throwable thA = k.a(objA);
        if (thA == null) {
            r83.g(objA);
        } else {
            r83.f(thA);
        }
        return s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object incrementCollector(InterfaceC1188e<? super s> interfaceC1188e) {
        C12331 c12331;
        Ng.a aVar;
        if (interfaceC1188e instanceof C12331) {
            c12331 = (C12331) interfaceC1188e;
            int i10 = c12331.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c12331.label = i10 - Integer.MIN_VALUE;
            } else {
                c12331 = new C12331(this, interfaceC1188e);
            }
        }
        Object obj = c12331.result;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i11 = c12331.label;
        if (i11 == 0) {
            We.l.b(obj);
            aVar = this.collectorMutex;
            c12331.L$0 = this;
            c12331.L$1 = aVar;
            c12331.label = 1;
            if (aVar.b(c12331) == enumC1371a) {
                return enumC1371a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Ng.a aVar2 = (Ng.a) c12331.L$1;
            DataStoreImpl<T> dataStoreImpl = (DataStoreImpl) c12331.L$0;
            We.l.b(obj);
            aVar = aVar2;
            this = dataStoreImpl;
        }
        try {
            int i12 = this.collectorCounter + 1;
            this.collectorCounter = i12;
            if (i12 == 1) {
                this.collectorJob = C0833f.b(this.scope, null, new DataStoreImpl$incrementCollector$2$1(this, null), 3);
            }
            s sVar = s.f9920a;
            aVar.c(null);
            return s.f9920a;
        } catch (Throwable th2) {
            aVar.c(null);
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object readAndInitOrPropagateAndThrowFailure(InterfaceC1188e<? super s> interfaceC1188e) throws Throwable {
        C12341 c12341;
        int iIntValue;
        DataStoreImpl<T> dataStoreImpl;
        int i10;
        Throwable th2;
        if (interfaceC1188e instanceof C12341) {
            c12341 = (C12341) interfaceC1188e;
            int i11 = c12341.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c12341.label = i11 - Integer.MIN_VALUE;
            } else {
                c12341 = new C12341(this, interfaceC1188e);
            }
        }
        Object version = c12341.result;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i12 = c12341.label;
        try {
            if (i12 == 0) {
                We.l.b(version);
                InterProcessCoordinator coordinator = getCoordinator();
                c12341.L$0 = this;
                c12341.label = 1;
                version = coordinator.getVersion(c12341);
                if (version == enumC1371a) {
                    return enumC1371a;
                }
            } else {
                if (i12 != 1) {
                    if (i12 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i10 = c12341.I$0;
                    dataStoreImpl = (DataStoreImpl) c12341.L$0;
                    try {
                        We.l.b(version);
                        return s.f9920a;
                    } catch (Throwable th3) {
                        th2 = th3;
                        dataStoreImpl.inMemoryCache.tryUpdate(new ReadException(th2, i10));
                        throw th2;
                    }
                }
                this = (DataStoreImpl) c12341.L$0;
                We.l.b(version);
            }
            DataStoreImpl<T>.InitDataStore initDataStore = this.readAndInit;
            c12341.L$0 = this;
            c12341.I$0 = iIntValue;
            c12341.label = 2;
            if (initDataStore.runIfNeeded(c12341) == enumC1371a) {
                return enumC1371a;
            }
            return s.f9920a;
        } catch (Throwable th4) {
            dataStoreImpl = this;
            i10 = iIntValue;
            th2 = th4;
            dataStoreImpl.inMemoryCache.tryUpdate(new ReadException(th2, i10));
            throw th2;
        }
        iIntValue = ((Number) version).intValue();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r10v15, resolved type: B */
    /* JADX DEBUG: Multi-variable search result rejected for r9v5, resolved type: A */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object readDataAndUpdateCache(boolean z4, InterfaceC1188e<? super State<T>> interfaceC1188e) {
        C12351 c12351;
        DataStoreImpl<T> dataStoreImpl;
        State<T> state;
        DataStoreImpl<T> dataStoreImpl2;
        j jVar;
        if (interfaceC1188e instanceof C12351) {
            c12351 = (C12351) interfaceC1188e;
            int i10 = c12351.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c12351.label = i10 - Integer.MIN_VALUE;
            } else {
                c12351 = new C12351(this, interfaceC1188e);
            }
        }
        Object objTryLock = c12351.result;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i11 = c12351.label;
        if (i11 == 0) {
            We.l.b(objTryLock);
            State<T> currentState = this.inMemoryCache.getCurrentState();
            if (currentState instanceof UnInitialized) {
                throw new IllegalStateException(BUG_MESSAGE);
            }
            InterProcessCoordinator coordinator = getCoordinator();
            c12351.L$0 = this;
            c12351.L$1 = currentState;
            c12351.Z$0 = z4;
            c12351.label = 1;
            Object version = coordinator.getVersion(c12351);
            if (version == enumC1371a) {
                return enumC1371a;
            }
            dataStoreImpl = this;
            state = currentState;
            objTryLock = version;
        } else {
            if (i11 != 1) {
                if (i11 == 2) {
                    dataStoreImpl2 = (DataStoreImpl) c12351.L$0;
                    We.l.b(objTryLock);
                    jVar = (j) objTryLock;
                    State<T> state2 = (State) jVar.f9910a;
                    if (((Boolean) jVar.b).booleanValue()) {
                    }
                    return state2;
                }
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                dataStoreImpl2 = (DataStoreImpl) c12351.L$0;
                We.l.b(objTryLock);
                jVar = (j) objTryLock;
                State<T> state22 = (State) jVar.f9910a;
                if (((Boolean) jVar.b).booleanValue()) {
                    dataStoreImpl2.inMemoryCache.tryUpdate(state22);
                }
                return state22;
            }
            z4 = c12351.Z$0;
            state = (State) c12351.L$1;
            dataStoreImpl = (DataStoreImpl) c12351.L$0;
            We.l.b(objTryLock);
        }
        int iIntValue = ((Number) objTryLock).intValue();
        boolean z7 = state instanceof Data;
        int version2 = z7 ? state.getVersion() : -1;
        if (z7 && iIntValue == version2) {
            return state;
        }
        if (z4) {
            InterProcessCoordinator coordinator2 = dataStoreImpl.getCoordinator();
            C12363 c12363 = new C12363(dataStoreImpl, null);
            c12351.L$0 = dataStoreImpl;
            c12351.L$1 = null;
            c12351.label = 2;
            objTryLock = coordinator2.lock(c12363, c12351);
            if (objTryLock == enumC1371a) {
                return enumC1371a;
            }
            dataStoreImpl2 = dataStoreImpl;
            jVar = (j) objTryLock;
            State<T> state222 = (State) jVar.f9910a;
            if (((Boolean) jVar.b).booleanValue()) {
            }
            return state222;
        }
        InterProcessCoordinator coordinator3 = dataStoreImpl.getCoordinator();
        AnonymousClass4 anonymousClass4 = new AnonymousClass4(dataStoreImpl, version2, null);
        c12351.L$0 = dataStoreImpl;
        c12351.L$1 = null;
        c12351.label = 3;
        objTryLock = coordinator3.tryLock(anonymousClass4, c12351);
        if (objTryLock == enumC1371a) {
            return enumC1371a;
        }
        dataStoreImpl2 = dataStoreImpl;
        jVar = (j) objTryLock;
        State<T> state2222 = (State) jVar.f9910a;
        if (((Boolean) jVar.b).booleanValue()) {
        }
        return state2222;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object readDataFromFileOrDefault(InterfaceC1188e<? super T> interfaceC1188e) {
        return StorageConnectionKt.readData(getStorageConnection$datastore_core_release(), interfaceC1188e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a0 A[Catch: CorruptionException -> 0x0062, TryCatch #2 {CorruptionException -> 0x0062, blocks: (B:19:0x005d, B:54:0x00fc, B:24:0x006b, B:51:0x00df, B:32:0x0088, B:40:0x00a0, B:42:0x00a6, B:36:0x0091, B:48:0x00cd), top: B:78:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00bb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00fb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x013e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object readDataOrHandleCorruption(boolean z4, InterfaceC1188e<? super Data<T>> interfaceC1188e) throws CorruptionException {
        C12371 c12371;
        C c6;
        DataStoreImpl<T> dataStoreImpl;
        boolean z7;
        C c10;
        CorruptionException corruptionException;
        CorruptionException corruptionException2;
        C12383 c12383;
        A a10;
        C c11;
        Object version;
        DataStoreImpl<T> dataStoreImpl2;
        int i10;
        Object obj;
        if (interfaceC1188e instanceof C12371) {
            c12371 = (C12371) interfaceC1188e;
            int i11 = c12371.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c12371.label = i11 - Integer.MIN_VALUE;
            } else {
                c12371 = new C12371(this, interfaceC1188e);
            }
        }
        Object obj2 = (T) c12371.result;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        try {
        } catch (CorruptionException e) {
            e = e;
        }
        switch (c12371.label) {
            case 0:
                We.l.b(obj2);
                if (!z4) {
                    InterProcessCoordinator coordinator = getCoordinator();
                    c12371.L$0 = this;
                    c12371.Z$0 = z4;
                    c12371.label = 3;
                    obj2 = (T) coordinator.getVersion(c12371);
                    if (obj2 == enumC1371a) {
                        return enumC1371a;
                    }
                    int iIntValue = ((Number) obj2).intValue();
                    InterProcessCoordinator coordinator2 = this.getCoordinator();
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(this, iIntValue, null);
                    c12371.L$0 = this;
                    c12371.Z$0 = z4;
                    c12371.label = 4;
                    obj2 = (T) coordinator2.tryLock(anonymousClass2, c12371);
                    if (obj2 == enumC1371a) {
                        return enumC1371a;
                    }
                    return (Data) obj2;
                }
                c12371.L$0 = this;
                c12371.Z$0 = z4;
                c12371.label = 1;
                obj2 = (T) readDataFromFileOrDefault(c12371);
                if (obj2 == enumC1371a) {
                    return enumC1371a;
                }
                int iHashCode = obj2 == null ? obj2.hashCode() : 0;
                InterProcessCoordinator coordinator3 = this.getCoordinator();
                c12371.L$0 = this;
                c12371.L$1 = obj2;
                c12371.Z$0 = z4;
                c12371.I$0 = iHashCode;
                c12371.label = 2;
                version = coordinator3.getVersion(c12371);
                if (version != enumC1371a) {
                    return enumC1371a;
                }
                dataStoreImpl2 = this;
                i10 = iHashCode;
                obj = obj2;
                obj2 = (T) version;
                return new Data(obj, i10, ((Number) obj2).intValue());
            case 1:
                z4 = c12371.Z$0;
                this = (DataStoreImpl) c12371.L$0;
                We.l.b(obj2);
                if (obj2 == null) {
                }
                InterProcessCoordinator coordinator32 = this.getCoordinator();
                c12371.L$0 = this;
                c12371.L$1 = obj2;
                c12371.Z$0 = z4;
                c12371.I$0 = iHashCode;
                c12371.label = 2;
                version = coordinator32.getVersion(c12371);
                if (version != enumC1371a) {
                }
                break;
            case 2:
                i10 = c12371.I$0;
                z4 = c12371.Z$0;
                obj = c12371.L$1;
                dataStoreImpl2 = (DataStoreImpl) c12371.L$0;
                try {
                    We.l.b(obj2);
                    return new Data(obj, i10, ((Number) obj2).intValue());
                } catch (CorruptionException e2) {
                    e = e2;
                    this = dataStoreImpl2;
                    c6 = new C();
                    CorruptionHandler<T> corruptionHandler = this.corruptionHandler;
                    c12371.L$0 = this;
                    c12371.L$1 = e;
                    c12371.L$2 = c6;
                    c12371.L$3 = c6;
                    c12371.Z$0 = z4;
                    c12371.label = 5;
                    Object objHandleCorruption = corruptionHandler.handleCorruption(e, c12371);
                    if (objHandleCorruption == enumC1371a) {
                        return enumC1371a;
                    }
                    dataStoreImpl = this;
                    z7 = z4;
                    c10 = c6;
                    corruptionException = e;
                    obj2 = (T) objHandleCorruption;
                    c10.f23410a = (T) obj2;
                    A a11 = new A();
                    try {
                        c12383 = new C12383(c6, dataStoreImpl, a11, null);
                        c12371.L$0 = corruptionException;
                        c12371.L$1 = c6;
                        c12371.L$2 = a11;
                        c12371.L$3 = null;
                        c12371.label = 6;
                        if (dataStoreImpl.doWithWriteFileLock(z7, c12383, c12371) != enumC1371a) {
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        corruptionException2 = corruptionException;
                        M2.c(corruptionException2, th);
                        throw corruptionException2;
                    }
                }
                break;
            case 3:
                z4 = c12371.Z$0;
                this = (DataStoreImpl) c12371.L$0;
                We.l.b(obj2);
                int iIntValue2 = ((Number) obj2).intValue();
                InterProcessCoordinator coordinator22 = this.getCoordinator();
                AnonymousClass2 anonymousClass22 = new AnonymousClass2(this, iIntValue2, null);
                c12371.L$0 = this;
                c12371.Z$0 = z4;
                c12371.label = 4;
                obj2 = (T) coordinator22.tryLock(anonymousClass22, c12371);
                if (obj2 == enumC1371a) {
                }
                return (Data) obj2;
            case 4:
                boolean z10 = c12371.Z$0;
                We.l.b(obj2);
                return (Data) obj2;
            case 5:
                z7 = c12371.Z$0;
                c10 = (C) c12371.L$3;
                c6 = (C) c12371.L$2;
                corruptionException = (CorruptionException) c12371.L$1;
                dataStoreImpl = (DataStoreImpl) c12371.L$0;
                We.l.b(obj2);
                c10.f23410a = (T) obj2;
                A a112 = new A();
                c12383 = new C12383(c6, dataStoreImpl, a112, null);
                c12371.L$0 = corruptionException;
                c12371.L$1 = c6;
                c12371.L$2 = a112;
                c12371.L$3 = null;
                c12371.label = 6;
                if (dataStoreImpl.doWithWriteFileLock(z7, c12383, c12371) != enumC1371a) {
                    return enumC1371a;
                }
                a10 = a112;
                c11 = c6;
                T t10 = c11.f23410a;
                return new Data(t10, t10 != null ? t10.hashCode() : 0, a10.f23408a);
            case 6:
                a10 = (A) c12371.L$2;
                c11 = (C) c12371.L$1;
                corruptionException2 = (CorruptionException) c12371.L$0;
                try {
                    We.l.b(obj2);
                    T t102 = c11.f23410a;
                    return new Data(t102, t102 != null ? t102.hashCode() : 0, a10.f23408a);
                } catch (Throwable th3) {
                    th = th3;
                    M2.c(corruptionException2, th);
                    throw corruptionException2;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object readState(boolean z4, InterfaceC1188e<? super State<T>> interfaceC1188e) {
        return C0833f.e(new C12392(this, z4, null), this.scope.getCoroutineContext(), interfaceC1188e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object transformAndWrite(p<? super T, ? super InterfaceC1188e<? super T>, ? extends Object> pVar, InterfaceC1191h interfaceC1191h, InterfaceC1188e<? super T> interfaceC1188e) {
        return getCoordinator().lock(new C12402(this, interfaceC1191h, pVar, null), interfaceC1188e);
    }

    @Override // androidx.datastore.core.DataStore
    public InterfaceC0882e<T> getData() {
        return this.data;
    }

    public final StorageConnection<T> getStorageConnection$datastore_core_release() {
        return this.storageConnectionDelegate.getValue();
    }

    @Override // androidx.datastore.core.DataStore
    public Object updateData(p<? super T, ? super InterfaceC1188e<? super T>, ? extends Object> pVar, InterfaceC1188e<? super T> interfaceC1188e) {
        UpdatingDataContextElement updatingDataContextElement = (UpdatingDataContextElement) interfaceC1188e.getContext().get(UpdatingDataContextElement.Companion.Key.INSTANCE);
        if (updatingDataContextElement != null) {
            updatingDataContextElement.checkNotUpdating(this);
        }
        return C0833f.e(new C12412(this, pVar, null), new UpdatingDataContextElement(updatingDataContextElement, this), interfaceC1188e);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object writeData$datastore_core_release(T t10, boolean z4, InterfaceC1188e<? super Integer> interfaceC1188e) {
        DataStoreImpl$writeData$1 dataStoreImpl$writeData$1;
        A a10;
        if (interfaceC1188e instanceof DataStoreImpl$writeData$1) {
            dataStoreImpl$writeData$1 = (DataStoreImpl$writeData$1) interfaceC1188e;
            int i10 = dataStoreImpl$writeData$1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dataStoreImpl$writeData$1.label = i10 - Integer.MIN_VALUE;
            } else {
                dataStoreImpl$writeData$1 = new DataStoreImpl$writeData$1(this, interfaceC1188e);
            }
        }
        Object obj = dataStoreImpl$writeData$1.result;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i11 = dataStoreImpl$writeData$1.label;
        if (i11 == 0) {
            We.l.b(obj);
            A a11 = new A();
            StorageConnection<T> storageConnection$datastore_core_release = getStorageConnection$datastore_core_release();
            DataStoreImpl$writeData$2 dataStoreImpl$writeData$2 = new DataStoreImpl$writeData$2(a11, this, t10, z4, null);
            dataStoreImpl$writeData$1.L$0 = a11;
            dataStoreImpl$writeData$1.label = 1;
            if (storageConnection$datastore_core_release.writeScope(dataStoreImpl$writeData$2, dataStoreImpl$writeData$1) == enumC1371a) {
                return enumC1371a;
            }
            a10 = a11;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            a10 = (A) dataStoreImpl$writeData$1.L$0;
            We.l.b(obj);
        }
        return new Integer(a10.f23408a);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0023: CONSTRUCTOR 
      (r1v0 androidx.datastore.core.Storage)
      (wrap:java.util.List:?: TERNARY null = ((wrap:int:0x0000: ARITH (r5v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (wrap:java.util.List:0x0004: SGET  A[WRAPPED] (LINE:18) Xe.w.a Xe.w) : (r2v0 java.util.List))
      (wrap:androidx.datastore.core.CorruptionHandler:?: TERNARY null = ((wrap:int:0x0006: ARITH (r5v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (wrap:androidx.datastore.core.CorruptionHandler:0x000c: CONSTRUCTOR  A[MD:():void (m), WRAPPED] (LINE:19) call: androidx.datastore.core.handlers.NoOpCorruptionHandler.<init>():void type: CONSTRUCTOR) : (r3v0 androidx.datastore.core.CorruptionHandler))
      (wrap:Eg.F:?: TERNARY null = ((wrap:int:0x000f: ARITH (r5v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? (wrap:Eg.F:0x001f: INVOKE 
      (wrap:af.h:0x001b: INVOKE 
      (wrap:Eg.C:0x0013: INVOKE  STATIC call: androidx.datastore.core.Actual_jvmKt.ioDispatcher():Eg.C A[MD:():Eg.C (m), WRAPPED] (LINE:20))
      (wrap:Eg.D0:0x0017: INVOKE  STATIC call: Eg.E0.a():Eg.D0 A[MD:():Eg.D0 (m), WRAPPED])
     VIRTUAL call: af.a.plus(af.h):af.h A[MD:(af.h):af.h (m), WRAPPED] (LINE:20))
     STATIC call: Eg.G.a(af.h):Jg.c A[MD:(af.h):Jg.c (m), WRAPPED] (LINE:20)) : (r4v0 Eg.F))
     A[MD:(androidx.datastore.core.Storage<T>, java.util.List<? extends lf.p<? super androidx.datastore.core.InitializerApi<T>, ? super af.e<? super We.s>, ? extends java.lang.Object>>, androidx.datastore.core.CorruptionHandler<T>, Eg.F):void (m)] (LINE:21) call: androidx.datastore.core.DataStoreImpl.<init>(androidx.datastore.core.Storage, java.util.List, androidx.datastore.core.CorruptionHandler, Eg.F):void type: THIS */
    public /* synthetic */ DataStoreImpl(Storage storage, List list, CorruptionHandler corruptionHandler, F f10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(storage, (i10 & 2) != 0 ? w.f10168a : list, (i10 & 4) != 0 ? new NoOpCorruptionHandler() : corruptionHandler, (i10 & 8) != 0 ? G.a(Actual_jvmKt.ioDispatcher().plus(E0.a())) : f10);
    }
}
