package A3;

import A.C0630u;
import S3.g;
import java.util.function.Consumer;
import w7.C3593b;

/* JADX INFO: renamed from: A3.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0672d implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f652a;
    public final /* synthetic */ Q0 b;

    public /* synthetic */ C0672d(Q0 q02, int i10) {
        this.f652a = i10;
        this.b = q02;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Q0 q02 = this.b;
        switch (this.f652a) {
            case 0:
                V3.c1 c1Var = (V3.c1) obj;
                q02.getClass();
                com.android.camera.data.data.v.g().getClass();
                M0.f.f().f5072a.stream().anyMatch(new M0.c(0));
                ((Boolean) g.a.f8386a.d(V3.V0.class).map(new C0630u(3)).orElse(Boolean.FALSE)).getClass();
                if (q02.v9() == 204) {
                    boolean z4 = C3593b.f29847h;
                    C3593b c3593b = C3593b.C0436b.f29857a;
                    c3593b.n0();
                    c1Var.alertSlideSwitchLayout(false, 222);
                    c3593b.n0();
                }
                break;
            case 1:
                q02.getClass();
                q02.s(((com.android.camera.module.J) obj).getModuleIndex(), false);
                break;
            default:
                V3.U0 u02 = (V3.U0) obj;
                q02.getClass();
                if (!((e0.f) Z.a.f().v(e0.f.class)).h(q02.v9())) {
                    u02.Ia(false);
                    break;
                } else if (q02.s9()) {
                    e0.q qVarF = Z.a.f();
                    u02.Ia(com.android.camera.data.data.o.d0(qVarF.B(qVarF.f21573r)));
                    break;
                }
                break;
        }
    }
}
