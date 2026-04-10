package E7;

import A.C0535a3;
import Ag.c;
import Ag.d;
import P9.B;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import bc.f;
import com.miui.camerainfra.cloudconfig.data.http.bean.Condition;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.l;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(Context context, String packageName, List conditionList) throws PackageManager.NameNotFoundException {
        F7.a cVar;
        l.f(packageName, "packageName");
        l.f(conditionList, "conditionList");
        Iterator it = conditionList.iterator();
        while (true) {
            boolean z4 = true;
            while (it.hasNext()) {
                Condition condition = (Condition) it.next();
                if (l.a(condition.f18071a, "appVersion")) {
                    String versionName = (Build.VERSION.SDK_INT >= 33 ? context.getPackageManager().getPackageInfo(packageName, PackageManager.PackageInfoFlags.of(IjkMediaMeta.AV_CH_TOP_BACK_RIGHT)) : context.getPackageManager().getPackageInfo(packageName, 0)).versionName;
                    if (z4) {
                        l.e(versionName, "versionName");
                        String operate = condition.f18072c;
                        l.f(operate, "operate");
                        switch (operate.hashCode()) {
                            case -1112834937:
                                cVar = !operate.equals("LESS_THAN") ? new c() : new Ec.a();
                                break;
                            case -151710482:
                                if (operate.equals("LESS_EQUAL")) {
                                    cVar = new f();
                                    break;
                                }
                                break;
                            case 64897:
                                if (operate.equals("ALL")) {
                                    cVar = new c();
                                    break;
                                }
                                break;
                            case 58392175:
                                if (operate.equals("GREATER_EQUAL")) {
                                    cVar = new Bg.l();
                                    break;
                                }
                                break;
                            case 972152550:
                                if (operate.equals("GREATER_THAN")) {
                                    cVar = new C0535a3();
                                    break;
                                }
                                break;
                            case 1457464104:
                                if (operate.equals("NOT_CONTAIN")) {
                                    cVar = new B(1);
                                    break;
                                }
                                break;
                            case 1669509300:
                                if (operate.equals("CONTAIN")) {
                                    cVar = new d();
                                    break;
                                }
                                break;
                        }
                        if (cVar.e(versionName, condition.b)) {
                            break;
                        }
                    }
                    z4 = false;
                }
            }
            return z4;
        }
    }
}
