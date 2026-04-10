package L3;

import A.N2;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import j6.C2797b;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f4715a = Wb.f.e("persist.camera.bugHunterType", -1);
    public static int b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f4716c = Wb.f.b("persist.camera.bugHunter.app.whitelist", "").trim();
    public static final int d = Wb.f.e("persist.camera.bugHunter.app.issueType", 17);

    public static void a(StringBuilder sb2, int i10, String str, String str2) {
        N2.j(sb2, i10, " ", str, " ");
        sb2.append(str2);
        sb2.append("\n");
    }

    public static a b(int i10) {
        if (i10 >= 1000000 && i10 <= 9999999) {
            return a.f4646C0;
        }
        if (i10 >= 100000000 && i10 <= 999999999) {
            return a.f4647D0;
        }
        a aVar = a.f4668a;
        Log.d("BugHunterManager", "undefine errorCode!", new Object[0]);
        return aVar;
    }

    @JacocoForceIgnore
    public static boolean c() {
        if (C2797b.f22992h || C2797b.f22994j) {
            LogK.i("BugHunterManager", "when auto test, stress test, mtbf test, bug hunter should be disable");
            return false;
        }
        int i10 = b;
        return i10 != 1 ? i10 == 2 : !l.k();
    }
}
