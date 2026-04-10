package androidx.datastore.core;

import af.InterfaceC1188e;
import androidx.datastore.core.MultiProcessCoordinator;
import cf.AbstractC1446c;
import cf.InterfaceC1448e;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1448e(c = "androidx.datastore.core.MultiProcessCoordinator$Companion", f = "MultiProcessCoordinator.android.kt", l = {182}, m = "getExclusiveFileLockWithRetryIfDeadlock")
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public final class MultiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$1 extends AbstractC1446c {
    long J$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MultiProcessCoordinator.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$1(MultiProcessCoordinator.Companion companion, InterfaceC1188e<? super MultiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$1> interfaceC1188e) {
        super(interfaceC1188e);
        this.this$0 = companion;
    }

    @Override // cf.AbstractC1444a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getExclusiveFileLockWithRetryIfDeadlock(null, this);
    }
}
