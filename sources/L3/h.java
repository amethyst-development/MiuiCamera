package L3;

import A.C0593m1;
import android.os.Build;
import android.os.Environment;
import java.io.File;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f4724a;
    public static final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f4725c;
    public static final String d;
    public static final String e;

    static {
        boolean z4 = Wb.f.b("ro.product.marketname", "").contains(Build.DEVICE) && Wb.f.c("persist.camera.dfx.app.enable", true);
        f4724a = z4;
        b = Wb.f.e("persist.camera.dfx.app.tombstonefilenumber", 20);
        f4725c = Wb.f.e("persist.camera.dfx.app.issuetype", 1);
        d = Wb.f.b("persist.camera.dfx.app.blacklist", "41,64,67");
        String str = Environment.getExternalStorageDirectory().getPath() + "/MIUI/camtombstone/";
        e = str;
        if (z4) {
            File file = new File(str);
            if (file.exists()) {
                return;
            }
            file.mkdirs();
        }
    }

    public static synchronized void a(int i10) {
        File[] fileArrListFiles = new File(e).listFiles(new g());
        if (fileArrListFiles != null && fileArrListFiles.length > i10) {
            Arrays.sort(fileArrListFiles, Comparator.comparing(new C0593m1(6), Comparator.reverseOrder()));
            boolean z4 = true;
            while (i10 < fileArrListFiles.length) {
                z4 = z4 && fileArrListFiles[i10].delete();
                i10++;
            }
        }
    }
}
