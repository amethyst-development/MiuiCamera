package o0;

import com.android.camera.db.greendao.InnerTaskDao;
import com.android.camera.log.Log;
import fj.AbstractC2614a;
import jj.d;
import jj.f;
import m0.C2939a;

/* JADX INFO: renamed from: o0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3073a extends Wg.b {
    public static C2939a B(String str) {
        InnerTaskDao innerTaskDao = (InnerTaskDao) Wg.b.t().d;
        innerTaskDao.getClass();
        d dVar = new d(innerTaskDao);
        fj.d dVar2 = InnerTaskDao.Properties.Path;
        dVar2.getClass();
        dVar.c(new f.b(dVar2, str), new f[0]);
        dVar.f23117f = 1;
        C2939a c2939a = (C2939a) dVar.a().a();
        Log.d("DbInnerTask", "getItemByMediaId: " + c2939a, new Object[0]);
        return c2939a;
    }

    @Override // Wg.b
    public final Object o(Object obj) {
        return (C2939a) obj;
    }

    @Override // Wg.b
    public final AbstractC2614a<C2939a, Long> s() {
        return (InnerTaskDao) Wg.b.t().d;
    }
}
