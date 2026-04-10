package androidx.datastore.core;

import Eg.F;
import Hg.InterfaceC0882e;
import Hg.InterfaceC0883f;
import Ig.i;
import Ig.k;
import We.l;
import We.s;
import af.InterfaceC1188e;
import androidx.datastore.core.DataStoreImpl;
import androidx.exifinterface.media.ExifInterface;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import kotlin.Metadata;
import lf.p;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "LEg/F;", "LWe/s;", "<anonymous>", "(LEg/F;)V"}, k = 3, mv = {1, 8, 0})
@InterfaceC1448e(c = "androidx.datastore.core.DataStoreImpl$incrementCollector$2$1", f = "DataStoreImpl.kt", l = {134, 135}, m = "invokeSuspend")
public final class DataStoreImpl$incrementCollector$2$1 extends AbstractC1452i implements p<F, InterfaceC1188e<? super s>, Object> {
    int label;
    final /* synthetic */ DataStoreImpl<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$incrementCollector$2$1(DataStoreImpl<T> dataStoreImpl, InterfaceC1188e<? super DataStoreImpl$incrementCollector$2$1> interfaceC1188e) {
        super(2, interfaceC1188e);
        this.this$0 = dataStoreImpl;
    }

    @Override // cf.AbstractC1444a
    public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
        return new DataStoreImpl$incrementCollector$2$1(this.this$0, interfaceC1188e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    @Override // lf.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo1invoke(F f10, InterfaceC1188e<? super s> interfaceC1188e) {
        return ((DataStoreImpl$incrementCollector$2$1) create(f10, interfaceC1188e)).invokeSuspend(s.f9920a);
    }

    @Override // cf.AbstractC1444a
    public final Object invokeSuspend(Object obj) {
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i10 = this.label;
        if (i10 == 0) {
            l.b(obj);
            DataStoreImpl.InitDataStore initDataStore = ((DataStoreImpl) this.this$0).readAndInit;
            this.label = 1;
            if (initDataStore.awaitComplete(this) == enumC1371a) {
                return enumC1371a;
            }
        } else {
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l.b(obj);
                return s.f9920a;
            }
            l.b(obj);
        }
        InterfaceC0882e<s> updateNotifications = this.this$0.getCoordinator().getUpdateNotifications();
        Gg.a aVar = Gg.a.b;
        InterfaceC0882e interfaceC0882eA = updateNotifications instanceof k ? k.a.a((k) updateNotifications, null, 0, aVar, 1) : new i(updateNotifications, null, 0, aVar, 2);
        final DataStoreImpl<T> dataStoreImpl = this.this$0;
        InterfaceC0883f interfaceC0883f = new InterfaceC0883f() { // from class: androidx.datastore.core.DataStoreImpl$incrementCollector$2$1.1
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // Hg.InterfaceC0883f
            public /* bridge */ /* synthetic */ Object emit(Object obj2, InterfaceC1188e interfaceC1188e) {
                return emit((s) obj2, (InterfaceC1188e<? super s>) interfaceC1188e);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public final Object emit(s sVar, InterfaceC1188e<? super s> interfaceC1188e) {
                if (((DataStoreImpl) dataStoreImpl).inMemoryCache.getCurrentState() instanceof Final) {
                    return s.f9920a;
                }
                Object dataAndUpdateCache = dataStoreImpl.readDataAndUpdateCache(true, interfaceC1188e);
                return dataAndUpdateCache == EnumC1371a.f11494a ? dataAndUpdateCache : s.f9920a;
            }
        };
        this.label = 2;
        if (interfaceC0882eA.collect(interfaceC0883f, this) == enumC1371a) {
            return enumC1371a;
        }
        return s.f9920a;
    }
}
