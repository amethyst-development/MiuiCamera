package kg;

import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends kg.a {
    public final qg.i<i> b;

    public static final class a extends Lambda implements InterfaceC2906a<i> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC2906a<i> f23365a;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: lf.a<? extends kg.i> */
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC2906a<? extends i> interfaceC2906a) {
            super(0);
            this.f23365a = interfaceC2906a;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final i invoke() {
            i iVarInvoke = this.f23365a.invoke();
            return iVarInvoke instanceof kg.a ? ((kg.a) iVarInvoke).h() : iVarInvoke;
        }
    }

    public h(qg.l storageManager, InterfaceC2906a<? extends i> interfaceC2906a) {
        kotlin.jvm.internal.l.f(storageManager, "storageManager");
        this.b = storageManager.e(new a(interfaceC2906a));
    }

    @Override // kg.a
    public final i i() {
        return this.b.invoke();
    }
}
