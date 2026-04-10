package androidx.datastore.core;

import We.s;
import af.InterfaceC1188e;
import androidx.exifinterface.media.ExifInterface;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import lf.l;
import lf.p;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0003\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u0002H\u0001H\u008a@"}, d2 = {"<anonymous>", ExifInterface.GPS_DIRECTION_TRUE, "startingData"}, k = 3, mv = {1, 8, 0}, xi = 48)
@InterfaceC1448e(c = "androidx.datastore.core.DataMigrationInitializer$Companion$runMigrations$2", f = "DataMigrationInitializer.kt", l = {44, 46}, m = "invokeSuspend")
public final class DataMigrationInitializer$Companion$runMigrations$2<T> extends AbstractC1452i implements p<T, InterfaceC1188e<? super T>, Object> {
    final /* synthetic */ List<l<InterfaceC1188e<? super s>, Object>> $cleanUps;
    final /* synthetic */ List<DataMigration<T>> $migrations;
    /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.List<? extends androidx.datastore.core.DataMigration<T>> */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DataMigrationInitializer$Companion$runMigrations$2(List<? extends DataMigration<T>> list, List<l<InterfaceC1188e<? super s>, Object>> list2, InterfaceC1188e<? super DataMigrationInitializer$Companion$runMigrations$2> interfaceC1188e) {
        super(2, interfaceC1188e);
        this.$migrations = list;
        this.$cleanUps = list2;
    }

    @Override // cf.AbstractC1444a
    public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
        DataMigrationInitializer$Companion$runMigrations$2 dataMigrationInitializer$Companion$runMigrations$2 = new DataMigrationInitializer$Companion$runMigrations$2(this.$migrations, this.$cleanUps, interfaceC1188e);
        dataMigrationInitializer$Companion$runMigrations$2.L$0 = obj;
        return dataMigrationInitializer$Companion$runMigrations$2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    @Override // lf.p
    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final Object mo1invoke(T t10, InterfaceC1188e<? super T> interfaceC1188e) {
        return ((DataMigrationInitializer$Companion$runMigrations$2) create(t10, interfaceC1188e)).invokeSuspend(s.f9920a);
    }

    /* JADX DEBUG: Duplicate block (B:22:0x0088) to fix multi-entry loop: BACK_EDGE: B:22:0x0088 -> B:11:0x0044 */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008c A[RETURN] */
    @Override // cf.AbstractC1444a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        List<l<InterfaceC1188e<? super s>, Object>> list;
        Iterator<T> it;
        DataMigration dataMigration;
        Iterator<T> it2;
        Object obj2;
        Object obj3 = EnumC1371a.f11494a;
        int i10 = this.label;
        if (i10 == 0) {
            We.l.b(obj);
            obj = this.L$0;
            List<DataMigration<T>> list2 = this.$migrations;
            list = this.$cleanUps;
            it = list2.iterator();
        } else if (i10 == 1) {
            obj2 = this.L$3;
            DataMigration dataMigration2 = (DataMigration) this.L$2;
            it2 = (Iterator) this.L$1;
            List<l<InterfaceC1188e<? super s>, Object>> list3 = (List) this.L$0;
            We.l.b(obj);
            dataMigration = dataMigration2;
            list = list3;
            if (((Boolean) obj).booleanValue()) {
                obj = obj2;
                it = it2;
            } else {
                list.add(new DataMigrationInitializer$Companion$runMigrations$2$1$1(dataMigration, null));
                this.L$0 = list;
                this.L$1 = it2;
                this.L$2 = null;
                this.L$3 = null;
                this.label = 2;
                obj = dataMigration.migrate(obj2, this);
                if (obj == obj3) {
                    return obj3;
                }
                it = it2;
            }
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) this.L$1;
            list = (List) this.L$0;
            We.l.b(obj);
        }
        if (!it.hasNext()) {
            DataMigration dataMigration3 = (DataMigration) it.next();
            this.L$0 = list;
            this.L$1 = it;
            this.L$2 = dataMigration3;
            this.L$3 = obj;
            this.label = 1;
            Object objShouldMigrate = dataMigration3.shouldMigrate(obj, this);
            if (objShouldMigrate == obj3) {
                return obj3;
            }
            Iterator<T> it3 = it;
            obj2 = obj;
            obj = objShouldMigrate;
            dataMigration = dataMigration3;
            it2 = it3;
            if (((Boolean) obj).booleanValue()) {
            }
            if (!it.hasNext()) {
                return obj;
            }
        }
    }
}
