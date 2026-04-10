package E3;

import A.O;
import A3.C0671c2;
import Xb.C1116f;
import android.content.Intent;
import androidx.annotation.NonNull;
import com.android.camera.log.Log;
import com.android.camera.module.J;
import e0.p;
import e0.q;
import f0.u0;
import f0.v0;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends a<J, J> {
    public final Intent b;

    public d(int i10, Intent intent) {
        super(i10);
        this.b = intent;
    }

    @Override // io.reactivex.functions.Function
    public final Object apply(@NonNull Object obj) throws Exception {
        i iVar = (i) obj;
        L3.l.g().m("A5:switch_data_setup");
        if (!iVar.b()) {
            return iVar;
        }
        if (((J) iVar.get()).getModuleState().isDeparted()) {
            return new l(225, (J) iVar.get());
        }
        if (!((J) iVar.get()).getModuleState().isCreated()) {
            return iVar;
        }
        q qVarF = Z.a.f();
        qVarF.f();
        qVarF.f21567l.put(qVarF.G(), Boolean.FALSE);
        qVarF.p(System.currentTimeMillis(), qVarF.G());
        int iA = qVarF.A(qVarF.B(qVarF.f21573r));
        qVarF.f21566k = iA;
        qVarF.q("pref_camera_id_key", String.valueOf(iA));
        Log.d("DataItemGlobal", O.c(new StringBuilder("reInit: mLastCameraId = "), qVarF.f21566k, iA, ", currentCameraId = "), new Object[0]);
        ((p) qVarF.v(p.class)).y(qVarF);
        qVarF.b();
        u0 u0Var = (u0) Z.a.i().v(u0.class);
        if (u0Var != null && u0Var.b == null) {
            int iF = C1116f.f(this.b);
            int i10 = this.f2130a;
            v0 v0VarB = v0.b(i10);
            v0VarB.e = C0671c2.l(i10, iF);
            v0VarB.d = C0671c2.o(i10);
            C0671c2.q(i10);
            u0Var.c(v0VarB);
        }
        L3.l.g().c("A5:switch_data_setup");
        return iVar;
    }
}
