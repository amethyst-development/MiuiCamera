package androidx.datastore.core;

import Ng.e;
import We.s;
import af.InterfaceC1188e;
import androidx.datastore.core.DataStoreImpl;
import androidx.exifinterface.media.ExifInterface;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C;
import kotlin.jvm.internal.z;
import lf.l;
import lf.p;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\u008a@"}, d2 = {"<anonymous>", "Landroidx/datastore/core/Data;", ExifInterface.GPS_DIRECTION_TRUE}, k = 3, mv = {1, 8, 0}, xi = 48)
@InterfaceC1448e(c = "androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$initData$1", f = "DataStoreImpl.kt", l = {437, 458, 546, 468}, m = "invokeSuspend")
public final class DataStoreImpl$InitDataStore$doRun$initData$1<T> extends AbstractC1452i implements l<InterfaceC1188e<? super Data<T>>, Object> {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ DataStoreImpl<T> this$0;
    final /* synthetic */ DataStoreImpl<T>.InitDataStore this$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$InitDataStore$doRun$initData$1(DataStoreImpl<T> dataStoreImpl, DataStoreImpl<T>.InitDataStore initDataStore, InterfaceC1188e<? super DataStoreImpl$InitDataStore$doRun$initData$1> interfaceC1188e) {
        super(1, interfaceC1188e);
        this.this$0 = dataStoreImpl;
        this.this$1 = initDataStore;
    }

    @Override // cf.AbstractC1444a
    public final InterfaceC1188e<s> create(InterfaceC1188e<?> interfaceC1188e) {
        return new DataStoreImpl$InitDataStore$doRun$initData$1(this.this$0, this.this$1, interfaceC1188e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    @Override // lf.l
    public final Object invoke(InterfaceC1188e<? super Data<T>> interfaceC1188e) {
        return ((DataStoreImpl$InitDataStore$doRun$initData$1) create(interfaceC1188e)).invokeSuspend(s.f9920a);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x010c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x010d  */
    @Override // cf.AbstractC1444a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws CorruptionException {
        Ng.a aVarA;
        z zVar;
        C c6;
        C c10;
        z zVar2;
        Ng.a aVar;
        Iterator<T> it;
        Ng.a aVar2;
        z zVar3;
        C c11;
        DataStoreImpl$InitDataStore$doRun$initData$1$api$1 dataStoreImpl$InitDataStore$doRun$initData$1$api$1;
        C c12;
        Object version;
        int i10;
        Object obj2;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i11 = this.label;
        if (i11 == 0) {
            We.l.b(obj);
            aVarA = e.a();
            zVar = new z();
            c6 = new C();
            DataStoreImpl<T> dataStoreImpl = this.this$0;
            this.L$0 = aVarA;
            this.L$1 = zVar;
            this.L$2 = c6;
            this.L$3 = c6;
            this.label = 1;
            obj = dataStoreImpl.readDataOrHandleCorruption(true, this);
            if (obj == enumC1371a) {
                return enumC1371a;
            }
            c10 = c6;
        } else if (i11 == 1) {
            c6 = (C) this.L$3;
            c10 = (C) this.L$2;
            zVar = (z) this.L$1;
            aVarA = (Ng.a) this.L$0;
            We.l.b(obj);
        } else {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i10 = this.I$0;
                    obj2 = this.L$0;
                    We.l.b(obj);
                    return new Data(obj2, i10, ((Number) obj).intValue());
                }
                aVar = (Ng.a) this.L$2;
                c12 = (C) this.L$1;
                zVar2 = (z) this.L$0;
                We.l.b(obj);
                try {
                    zVar2.f23421a = true;
                    s sVar = s.f9920a;
                    aVar.c(null);
                    T t10 = c12.f23410a;
                    int iHashCode = t10 == null ? t10.hashCode() : 0;
                    InterProcessCoordinator coordinator = this.this$0.getCoordinator();
                    this.L$0 = t10;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.I$0 = iHashCode;
                    this.label = 4;
                    version = coordinator.getVersion(this);
                    if (version != enumC1371a) {
                        return enumC1371a;
                    }
                    i10 = iHashCode;
                    obj = version;
                    obj2 = t10;
                    return new Data(obj2, i10, ((Number) obj).intValue());
                } catch (Throwable th2) {
                    aVar.c(null);
                    throw th2;
                }
            }
            it = (Iterator) this.L$4;
            dataStoreImpl$InitDataStore$doRun$initData$1$api$1 = (DataStoreImpl$InitDataStore$doRun$initData$1$api$1) this.L$3;
            c11 = (C) this.L$2;
            zVar3 = (z) this.L$1;
            aVar2 = (Ng.a) this.L$0;
            We.l.b(obj);
            while (it.hasNext()) {
                p pVar = (p) it.next();
                this.L$0 = aVar2;
                this.L$1 = zVar3;
                this.L$2 = c11;
                this.L$3 = dataStoreImpl$InitDataStore$doRun$initData$1$api$1;
                this.L$4 = it;
                this.label = 2;
                if (pVar.mo1invoke(dataStoreImpl$InitDataStore$doRun$initData$1$api$1, this) == enumC1371a) {
                    return enumC1371a;
                }
            }
            c10 = c11;
            zVar2 = zVar3;
            aVar = aVar2;
            ((DataStoreImpl.InitDataStore) this.this$1).initTasks = null;
            this.L$0 = zVar2;
            this.L$1 = c10;
            this.L$2 = aVar;
            this.L$3 = null;
            this.L$4 = null;
            this.label = 3;
            if (aVar.b(this) == enumC1371a) {
                return enumC1371a;
            }
            c12 = c10;
            zVar2.f23421a = true;
            s sVar2 = s.f9920a;
            aVar.c(null);
            T t102 = c12.f23410a;
            if (t102 == null) {
            }
            InterProcessCoordinator coordinator2 = this.this$0.getCoordinator();
            this.L$0 = t102;
            this.L$1 = null;
            this.L$2 = null;
            this.I$0 = iHashCode;
            this.label = 4;
            version = coordinator2.getVersion(this);
            if (version != enumC1371a) {
            }
        }
        c6.f23410a = (T) ((Data) obj).getValue();
        DataStoreImpl$InitDataStore$doRun$initData$1$api$1 dataStoreImpl$InitDataStore$doRun$initData$1$api$12 = new DataStoreImpl$InitDataStore$doRun$initData$1$api$1(aVarA, zVar, c10, this.this$0);
        List list = ((DataStoreImpl.InitDataStore) this.this$1).initTasks;
        if (list != null) {
            it = list.iterator();
            aVar2 = aVarA;
            zVar3 = zVar;
            c11 = c10;
            dataStoreImpl$InitDataStore$doRun$initData$1$api$1 = dataStoreImpl$InitDataStore$doRun$initData$1$api$12;
            while (it.hasNext()) {
            }
            c10 = c11;
            zVar2 = zVar3;
            aVar = aVar2;
            ((DataStoreImpl.InitDataStore) this.this$1).initTasks = null;
            this.L$0 = zVar2;
            this.L$1 = c10;
            this.L$2 = aVar;
            this.L$3 = null;
            this.L$4 = null;
            this.label = 3;
            if (aVar.b(this) == enumC1371a) {
            }
        } else {
            zVar2 = zVar;
            aVar = aVarA;
            ((DataStoreImpl.InitDataStore) this.this$1).initTasks = null;
            this.L$0 = zVar2;
            this.L$1 = c10;
            this.L$2 = aVar;
            this.L$3 = null;
            this.L$4 = null;
            this.label = 3;
            if (aVar.b(this) == enumC1371a) {
            }
        }
    }
}
