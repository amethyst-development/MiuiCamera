package w7;

import Wb.f;
import android.os.Build;
import android.text.TextUtils;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.market.sdk.utils.Constants$Properties;
import fa.EnumC2584a;
import java.util.Locale;

/* JADX INFO: renamed from: w7.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3594c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f29858a = Build.DEVICE;
    public static final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f29859c;
    public static final boolean d;
    public static final boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f29860f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f29861g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f29862h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final boolean f29863i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final boolean f29864j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final boolean f29865k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final boolean f29866l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final boolean f29867m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String f29868n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f29869o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final boolean f29870p;

    static {
        b = f.e("ro.debuggable", 0) == 1;
        f29859c = f.a("ro.build.characteristics").contains("tablet");
        String str = Build.VERSION.INCREMENTAL;
        d = "user".equals(Build.TYPE) && (!TextUtils.isEmpty(str) && str.matches("^((V|OS)\\d{1,})(\\.\\d{1,})*(\\.([A-Z]{4,}))$"));
        e = "cm".equals(f.a("ro.cust.test"));
        f29860f = f.b(Constants$Properties.RO_MIUI_BUILD_REGION, "cn");
        f29861g = f.b("ro.soc.model", SessionDescription.SUPPORTED_SDP_VERSION);
        f29862h = f.b("ro.product.marketname", Build.MODEL);
        f29863i = "mediatek".equals(h());
        f29864j = "qcom".equals(h());
        f29865k = "franklin".equals(h());
        f29866l = f.b("ro.soc.manufacturer", "").matches("Spreadtrum");
        f29867m = f.b(Constants$Properties.RO_PRODUCT_MOD_DEVICE, "").contains("_global");
        f29868n = f.a("ro.boot.hwc");
        f29869o = f.e("persist.sys.multi_display_type", 1) & 255;
        f29870p = f.e("persist.sys.muiltdisplay_type", 0) == 2;
    }

    public static EnumC2584a a() {
        int i10 = f29869o;
        EnumC2584a enumC2584a = EnumC2584a.f22138a;
        switch (i10) {
            case 1:
                return enumC2584a;
            case 2:
                return EnumC2584a.b;
            case 3:
                return EnumC2584a.f22139c;
            case 4:
                return EnumC2584a.d;
            case 5:
                return EnumC2584a.e;
            case 6:
                return EnumC2584a.f22140f;
            default:
                return enumC2584a;
        }
    }

    public static boolean b() {
        return "cn".equalsIgnoreCase(f29860f);
    }

    public static boolean c() {
        return a() == EnumC2584a.d;
    }

    public static boolean d() {
        return a() == EnumC2584a.f22139c || a() == EnumC2584a.e || f29870p;
    }

    public static boolean e() {
        return "in".equalsIgnoreCase(f29860f);
    }

    @Deprecated
    public static boolean f() {
        String str = f29868n;
        if ("india".equalsIgnoreCase(str) || "in".equalsIgnoreCase(str)) {
            return true;
        }
        return !TextUtils.isEmpty(str) && str.toLowerCase(Locale.ENGLISH).startsWith("india_");
    }

    public static boolean g() {
        String strB = f.b("ro.boot.hwlevel", "");
        String strB2 = f.b("ro.miui.customized.region", "");
        if ("mx_telcel".equals(strB2) || "mx_at".equals(strB2) || "lm_cr".equals(strB2)) {
            strB = "1.0";
        }
        return "MP".equals(strB) || "1.0".equals(strB) || "MP1".equals(strB) || TextUtils.isEmpty(strB);
    }

    public static String h() {
        String str = Build.HARDWARE;
        return str.matches("qcom") ? "qcom" : str.matches("mt[0-9]*") ? "mediatek" : (str.matches("O1_asic") || str.matches("franklin_asic")) ? "franklin" : "qcom";
    }
}
