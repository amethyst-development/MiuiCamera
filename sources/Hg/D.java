package Hg;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import cf.AbstractC1446c;
import cf.InterfaceC1448e;

/* JADX INFO: loaded from: classes6.dex */
@InterfaceC1448e(c = "kotlinx.coroutines.flow.SubscribedFlowCollector", f = "Share.kt", l = {418, TypedValues.CycleType.TYPE_CUSTOM_WAVE_SHAPE}, m = "onSubscription")
public final class D extends AbstractC1446c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public E f3570a;
    public Ig.o b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f3571c;
    public final /* synthetic */ E<Object> d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(E e, AbstractC1446c abstractC1446c) {
        super(abstractC1446c);
        this.d = e;
    }

    @Override // cf.AbstractC1444a
    public final Object invokeSuspend(Object obj) {
        this.f3571c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.a(this);
    }
}
