package androidx.datastore.core;

import We.l;
import We.s;
import af.InterfaceC1188e;
import androidx.exifinterface.media.ExifInterface;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import kotlin.Metadata;
import lf.p;
import lf.q;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a \u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086@¢\u0006\u0004\b\u0002\u0010\u0003\u001a(\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0004\u001a\u00028\u0000H\u0086@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/datastore/core/StorageConnection;", "readData", "(Landroidx/datastore/core/StorageConnection;Laf/e;)Ljava/lang/Object;", "value", "LWe/s;", "writeData", "(Landroidx/datastore/core/StorageConnection;Ljava/lang/Object;Laf/e;)Ljava/lang/Object;", "datastore-core_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class StorageConnectionKt {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: androidx.datastore.core.StorageConnectionKt$readData$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/datastore/core/ReadScope;", "it", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @InterfaceC1448e(c = "androidx.datastore.core.StorageConnectionKt$readData$2", f = "StorageConnection.kt", l = {74}, m = "invokeSuspend")
    public static final class AnonymousClass2<T> extends AbstractC1452i implements q<ReadScope<T>, Boolean, InterfaceC1188e<? super T>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public AnonymousClass2(InterfaceC1188e<? super AnonymousClass2> interfaceC1188e) {
            super(3, interfaceC1188e);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final Object invoke(ReadScope<T> readScope, boolean z4, InterfaceC1188e<? super T> interfaceC1188e) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(interfaceC1188e);
            anonymousClass2.L$0 = readScope;
            return anonymousClass2.invokeSuspend(s.f9920a);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            EnumC1371a enumC1371a = EnumC1371a.f11494a;
            int i10 = this.label;
            if (i10 == 0) {
                l.b(obj);
                ReadScope readScope = (ReadScope) this.L$0;
                this.label = 1;
                obj = readScope.readData(this);
                if (obj == enumC1371a) {
                    return enumC1371a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l.b(obj);
            }
            return obj;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // lf.q
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Boolean bool, Object obj2) {
            return invoke((ReadScope) obj, bool.booleanValue(), (InterfaceC1188e) obj2);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: androidx.datastore.core.StorageConnectionKt$writeData$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/datastore/core/WriteScope;", "LWe/s;", "<anonymous>", "(Landroidx/datastore/core/WriteScope;)V"}, k = 3, mv = {1, 8, 0})
    @InterfaceC1448e(c = "androidx.datastore.core.StorageConnectionKt$writeData$2", f = "StorageConnection.kt", l = {77}, m = "invokeSuspend")
    public static final class C12452<T> extends AbstractC1452i implements p<WriteScope<T>, InterfaceC1188e<? super s>, Object> {
        final /* synthetic */ T $value;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12452(T t10, InterfaceC1188e<? super C12452> interfaceC1188e) {
            super(2, interfaceC1188e);
            this.$value = t10;
        }

        @Override // cf.AbstractC1444a
        public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
            C12452 c12452 = new C12452(this.$value, interfaceC1188e);
            c12452.L$0 = obj;
            return c12452;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
        @Override // lf.p
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Object mo1invoke(WriteScope<T> writeScope, InterfaceC1188e<? super s> interfaceC1188e) {
            return ((C12452) create(writeScope, interfaceC1188e)).invokeSuspend(s.f9920a);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            EnumC1371a enumC1371a = EnumC1371a.f11494a;
            int i10 = this.label;
            if (i10 == 0) {
                l.b(obj);
                WriteScope writeScope = (WriteScope) this.L$0;
                T t10 = this.$value;
                this.label = 1;
                if (writeScope.writeData(t10, this) == enumC1371a) {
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

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: af.e<? super T> */
    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> Object readData(StorageConnection<T> storageConnection, InterfaceC1188e<? super T> interfaceC1188e) {
        return storageConnection.readScope(new AnonymousClass2(null), interfaceC1188e);
    }

    public static final <T> Object writeData(StorageConnection<T> storageConnection, T t10, InterfaceC1188e<? super s> interfaceC1188e) {
        Object objWriteScope = storageConnection.writeScope(new C12452(t10, null), interfaceC1188e);
        return objWriteScope == EnumC1371a.f11494a ? objWriteScope : s.f9920a;
    }
}
