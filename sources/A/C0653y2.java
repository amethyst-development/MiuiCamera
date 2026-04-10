package A;

import android.database.sqlite.SQLiteDatabase;
import com.android.camera.CameraAppImpl;
import com.android.camera.db.greendao.InnerTaskDao;
import com.xiaomi.camera.basic.Global;
import io.reactivex.functions.Action;
import l0.C2862b;
import o0.C3073a;

/* JADX INFO: renamed from: A.y2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0653y2 implements Action {
    @Override // io.reactivex.functions.Action
    public final void run() {
        int i10 = CameraAppImpl.f12143f;
        C3073a c3073aA = C2862b.a();
        String strA = CameraAppImpl.a();
        c3073aA.getClass();
        if (strA.split("_")[0].equals(Global.getApplication().getPackageName())) {
            InnerTaskDao innerTaskDao = (InnerTaskDao) Wg.b.t().d;
            ((SQLiteDatabase) innerTaskDao.b.f4066a).execSQL(W.h(new StringBuilder("DELETE FROM '"), innerTaskDao.f22185a.b, "'"));
            hj.a<K, T> aVar = innerTaskDao.d;
            if (aVar != 0) {
                aVar.clear();
            }
        }
    }
}
