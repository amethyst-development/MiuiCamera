package androidx.core.os;

import We.s;
import kotlin.Metadata;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "run", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
public final class HandlerKt$postDelayed$runnable$1 implements Runnable {
    final /* synthetic */ InterfaceC2906a<s> $action;

    public HandlerKt$postDelayed$runnable$1(InterfaceC2906a<s> interfaceC2906a) {
        this.$action = interfaceC2906a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.$action.invoke();
    }
}
