package androidx.datastore.core;

import We.s;
import af.InterfaceC1188e;
import androidx.exifinterface.media.ExifInterface;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import kotlin.Metadata;
import lf.l;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "LWe/s;", "<anonymous>", "()V"}, k = 3, mv = {1, 8, 0})
@InterfaceC1448e(c = "androidx.datastore.core.DataMigrationInitializer$Companion$runMigrations$2$1$1", f = "DataMigrationInitializer.kt", l = {45}, m = "invokeSuspend")
public final class DataMigrationInitializer$Companion$runMigrations$2$1$1 extends AbstractC1452i implements l<InterfaceC1188e<? super s>, Object> {
    final /* synthetic */ DataMigration<T> $migration;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataMigrationInitializer$Companion$runMigrations$2$1$1(DataMigration<T> dataMigration, InterfaceC1188e<? super DataMigrationInitializer$Companion$runMigrations$2$1$1> interfaceC1188e) {
        super(1, interfaceC1188e);
        this.$migration = dataMigration;
    }

    @Override // cf.AbstractC1444a
    public final InterfaceC1188e<s> create(InterfaceC1188e<?> interfaceC1188e) {
        return new DataMigrationInitializer$Companion$runMigrations$2$1$1(this.$migration, interfaceC1188e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    @Override // lf.l
    public final Object invoke(InterfaceC1188e<? super s> interfaceC1188e) {
        return ((DataMigrationInitializer$Companion$runMigrations$2$1$1) create(interfaceC1188e)).invokeSuspend(s.f9920a);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type af.e to androidx.datastore.core.DataMigrationInitializer$Companion$runMigrations$2$1$1 for r3v4 'this'  af.e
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
            goto L23
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            We.l.b(r4)
            androidx.datastore.core.DataMigration<T> r4 = r3.$migration
            r3.label = r2
            java.lang.Object r3 = r4.cleanUp(r3)
            if (r3 != r0) goto L23
            return r0
        L23:
            We.s r3 = We.s.f9920a
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.DataMigrationInitializer$Companion$runMigrations$2$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
