package androidx.datastore.core;

import Eg.F;
import We.s;
import af.InterfaceC1188e;
import androidx.exifinterface.media.ExifInterface;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import kotlin.Metadata;
import lf.p;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "LEg/F;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@InterfaceC1448e(c = "androidx.datastore.core.DataStoreImpl$transformAndWrite$2$newData$1", f = "DataStoreImpl.kt", l = {331}, m = "invokeSuspend")
public final class DataStoreImpl$transformAndWrite$2$newData$1<T> extends AbstractC1452i implements p<F, InterfaceC1188e<? super T>, Object> {
    final /* synthetic */ Data<T> $curData;
    final /* synthetic */ p<T, InterfaceC1188e<? super T>, Object> $transform;
    int label;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: lf.p<? super T, ? super af.e<? super T>, ? extends java.lang.Object> */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DataStoreImpl$transformAndWrite$2$newData$1(p<? super T, ? super InterfaceC1188e<? super T>, ? extends Object> pVar, Data<T> data, InterfaceC1188e<? super DataStoreImpl$transformAndWrite$2$newData$1> interfaceC1188e) {
        super(2, interfaceC1188e);
        this.$transform = pVar;
        this.$curData = data;
    }

    @Override // cf.AbstractC1444a
    public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
        return new DataStoreImpl$transformAndWrite$2$newData$1(this.$transform, this.$curData, interfaceC1188e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    @Override // lf.p
    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final Object mo1invoke(F f10, InterfaceC1188e<? super T> interfaceC1188e) {
        return ((DataStoreImpl$transformAndWrite$2$newData$1) create(f10, interfaceC1188e)).invokeSuspend(s.f9920a);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to androidx.datastore.core.DataStoreImpl$transformAndWrite$2$newData$1<T> for r3v2 'this'  java.lang.Object
        	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
        	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
        	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    @Override // cf.AbstractC1444a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
        /*
            r3 = this;
            bf.a r0 = bf.EnumC1371a.f11494a
            int r1 = r3.label
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            We.l.b(r4)
            goto L29
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            We.l.b(r4)
            lf.p<T, af.e<? super T>, java.lang.Object> r4 = r3.$transform
            androidx.datastore.core.Data<T> r1 = r3.$curData
            java.lang.Object r1 = r1.getValue()
            r3.label = r2
            java.lang.Object r4 = r4.mo1invoke(r1, r3)
            if (r4 != r0) goto L29
            return r0
        L29:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.DataStoreImpl$transformAndWrite$2$newData$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
