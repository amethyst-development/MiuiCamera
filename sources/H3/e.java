package H3;

import A.C0644w3;
import com.android.camera.log.Log;
import e0.q;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends g {
    @Override // H3.b
    public final boolean a() {
        return true;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // H3.b
    public final Integer c() {
        q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        int i10 = 101;
        if (iB != 163 && iB == 171) {
            i10 = 102;
        }
        Log.d("ShotTypeHandler", C0644w3.i("mtk mivi2 shotType: ", i10), new Object[0]);
        return Integer.valueOf(i10);
    }
}
