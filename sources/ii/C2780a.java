package ii;

import android.os.Build;
import com.market.sdk.utils.Constants$Properties;
import miuix.core.util.SystemProperties;

/* JADX INFO: renamed from: ii.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2780a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f22798a = SystemProperties.get(Constants$Properties.RO_PRODUCT_MOD_DEVICE, "").contains("_global");
    public static final boolean b = SystemProperties.get("ro.build.characteristics").contains("tablet");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f22799c = SystemProperties.get("ro.build.characteristics").contains("automotive");
    public static final boolean d = SystemProperties.get("ro.build.characteristics").contains("watch");
    public static final boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final boolean f22800f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f22801g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final boolean f22802h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final boolean f22803i;

    static {
        SystemProperties.getInt("ro.debuggable", 0);
        if (Build.VERSION.SDK_INT > 33) {
            int i10 = SystemProperties.getInt("persist.sys.multi_display_type", 1);
            if (i10 > 1) {
                int i11 = i10 & 15;
                f22800f = i11 == 3;
                f22801g = i11 == 4;
                f22802h = i11 == 5;
                f22803i = i11 == 6;
            } else {
                f22800f = SystemProperties.getInt("persist.sys.muiltdisplay_type", 0) == 2;
                f22801g = false;
                f22802h = false;
                f22803i = false;
            }
        } else {
            f22800f = SystemProperties.getInt("persist.sys.muiltdisplay_type", 0) == 2;
            f22801g = false;
            f22802h = false;
            f22803i = false;
        }
        e = f22800f || f22802h || f22801g;
    }
}
