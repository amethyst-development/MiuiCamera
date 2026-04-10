package androidx.view;

import af.InterfaceC1188e;
import cf.AbstractC1446c;
import cf.InterfaceC1448e;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1448e(c = "androidx.lifecycle.CoroutineLiveData", f = "CoroutineLiveData.kt", l = {228, 229}, m = "emitSource$lifecycle_livedata_release")
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public final class CoroutineLiveData$emitSource$1 extends AbstractC1446c {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CoroutineLiveData<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineLiveData$emitSource$1(CoroutineLiveData<T> coroutineLiveData, InterfaceC1188e<? super CoroutineLiveData$emitSource$1> interfaceC1188e) {
        super(interfaceC1188e);
        this.this$0 = coroutineLiveData;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type af.e to androidx.lifecycle.CoroutineLiveData$emitSource$1 for r1v2 'this'  af.e
        	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
        	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
        	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    @Override // cf.AbstractC1444a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
        /*
            r1 = this;
            r1.result = r2
            int r2 = r1.label
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.label = r2
            androidx.lifecycle.CoroutineLiveData<T> r2 = r1.this$0
            r0 = 0
            java.lang.Object r1 = r2.emitSource$lifecycle_livedata_release(r0, r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.view.CoroutineLiveData$emitSource$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
