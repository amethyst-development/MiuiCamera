package bf;

import We.l;
import af.InterfaceC1188e;
import af.InterfaceC1191h;
import cf.AbstractC1446c;
import kotlin.jvm.internal.H;
import lf.p;

/* JADX INFO: renamed from: bf.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1373c extends AbstractC1446c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11498a;
    public final /* synthetic */ p b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1188e f11499c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1373c(InterfaceC1188e interfaceC1188e, InterfaceC1191h interfaceC1191h, p pVar, InterfaceC1188e interfaceC1188e2) {
        super(interfaceC1188e, interfaceC1191h);
        this.b = pVar;
        this.f11499c = interfaceC1188e2;
    }

    @Override // cf.AbstractC1444a
    public final Object invokeSuspend(Object obj) {
        int i10 = this.f11498a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.f11498a = 2;
            l.b(obj);
            return obj;
        }
        this.f11498a = 1;
        l.b(obj);
        p pVar = this.b;
        kotlin.jvm.internal.l.d(pVar, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
        H.d(2, pVar);
        return pVar.mo1invoke(this.f11499c, this);
    }
}
