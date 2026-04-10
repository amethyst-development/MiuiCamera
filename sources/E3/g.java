package E3;

import Z.a;
import a0.C1155a;
import androidx.annotation.NonNull;
import com.android.camera.module.J;
import e0.p;
import e0.q;
import f0.s0;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends a<J, J> {
    @Override // io.reactivex.functions.Function
    public final Object apply(@NonNull Object obj) throws Exception {
        i iVar = (i) obj;
        if (iVar.b()) {
            q qVarF = Z.a.f();
            s0 s0VarI = Z.a.i();
            C1155a c1155a = (C1155a) a.C0155a.f10402a.f10400a.f22313a;
            int i10 = this.f2130a;
            int iC = qVarF.C(i10, p.r(i10), qVarF.z(), com.android.camera.data.data.h.o0());
            c1155a.b(c1155a.a(iC, p.r(iC & 255), s0VarI), iC, s0VarI);
            ((J) iVar.get()).init();
        }
        return iVar;
    }
}
