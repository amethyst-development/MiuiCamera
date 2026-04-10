package androidx.datastore.core;

import We.l;
import We.s;
import af.InterfaceC1188e;
import androidx.exifinterface.media.ExifInterface;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import lf.p;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/datastore/core/WriteScope;", "LWe/s;", "<anonymous>", "(Landroidx/datastore/core/WriteScope;)V"}, k = 3, mv = {1, 8, 0})
@InterfaceC1448e(c = "androidx.datastore.core.DataStoreImpl$writeData$2", f = "DataStoreImpl.kt", l = {352, 353}, m = "invokeSuspend")
public final class DataStoreImpl$writeData$2<T> extends AbstractC1452i implements p<WriteScope<T>, InterfaceC1188e<? super s>, Object> {
    final /* synthetic */ T $newData;
    final /* synthetic */ A $newVersion;
    final /* synthetic */ boolean $updateCache;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ DataStoreImpl<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$writeData$2(A a10, DataStoreImpl<T> dataStoreImpl, T t10, boolean z4, InterfaceC1188e<? super DataStoreImpl$writeData$2> interfaceC1188e) {
        super(2, interfaceC1188e);
        this.$newVersion = a10;
        this.this$0 = dataStoreImpl;
        this.$newData = t10;
        this.$updateCache = z4;
    }

    @Override // cf.AbstractC1444a
    public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
        DataStoreImpl$writeData$2 dataStoreImpl$writeData$2 = new DataStoreImpl$writeData$2(this.$newVersion, this.this$0, this.$newData, this.$updateCache, interfaceC1188e);
        dataStoreImpl$writeData$2.L$0 = obj;
        return dataStoreImpl$writeData$2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    @Override // lf.p
    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final Object mo1invoke(WriteScope<T> writeScope, InterfaceC1188e<? super s> interfaceC1188e) {
        return ((DataStoreImpl$writeData$2) create(writeScope, interfaceC1188e)).invokeSuspend(s.f9920a);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    @Override // cf.AbstractC1444a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        A a10;
        WriteScope writeScope;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i10 = this.label;
        if (i10 == 0) {
            l.b(obj);
            WriteScope writeScope2 = (WriteScope) this.L$0;
            a10 = this.$newVersion;
            InterProcessCoordinator coordinator = this.this$0.getCoordinator();
            this.L$0 = writeScope2;
            this.L$1 = a10;
            this.label = 1;
            Object objIncrementAndGetVersion = coordinator.incrementAndGetVersion(this);
            if (objIncrementAndGetVersion == enumC1371a) {
                return enumC1371a;
            }
            writeScope = writeScope2;
            obj = objIncrementAndGetVersion;
        } else {
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l.b(obj);
                if (this.$updateCache) {
                    DataStoreInMemoryCache dataStoreInMemoryCache = ((DataStoreImpl) this.this$0).inMemoryCache;
                    T t10 = this.$newData;
                    dataStoreInMemoryCache.tryUpdate(new Data(t10, t10 != null ? t10.hashCode() : 0, this.$newVersion.f23408a));
                }
                return s.f9920a;
            }
            a10 = (A) this.L$1;
            writeScope = (WriteScope) this.L$0;
            l.b(obj);
        }
        a10.f23408a = ((Number) obj).intValue();
        T t11 = this.$newData;
        this.L$0 = null;
        this.L$1 = null;
        this.label = 2;
        if (writeScope.writeData(t11, this) == enumC1371a) {
            return enumC1371a;
        }
        if (this.$updateCache) {
        }
        return s.f9920a;
    }
}
