package Tc;

import A.B2;
import A.W;
import A3.H2;
import android.annotation.SuppressLint;
import android.text.TextUtils;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.iqiyi.android.qigsaw.core.common.FileUtil;
import com.iqiyi.android.qigsaw.core.common.SplitConstants;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import org.apache.poi.openxml4j.opc.ContentTypes;
import org.apache.xmlbeans.impl.common.NameUtil;
import w7.C3593b;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"RestrictedApi"})
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f8588a;
    public static final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f8589c;
    public static final String d;
    public static final String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f8590f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f8591g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f8592h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f8593i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f8594j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f8595k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f8596l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f8597m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String f8598n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f8599o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final HashMap<String, Integer> f8600p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final HashMap<String, Integer> f8601q;

    static {
        String strH = W.h(new StringBuilder(), X.g.f9968a, "mimoji/");
        f8588a = strH;
        String strG = androidx.concurrent.futures.a.g(strH, "template/");
        b = strG;
        StringBuilder sbI = H2.i(strG, "material");
        String str = File.separator;
        sbI.append(str);
        f8589c = sbI.toString();
        d = androidx.concurrent.futures.a.g(strH, "gifres/");
        e = androidx.concurrent.futures.a.g(strH, "gifres/fonts/");
        f8590f = androidx.concurrent.futures.a.g(strH, "data/");
        String strG2 = B2.g(strH, "video", str);
        f8591g = strG2;
        f8592h = androidx.concurrent.futures.a.g(strG2, "mimoji_normal.mp4");
        f8593i = androidx.concurrent.futures.a.g(strG2, "mimoji_deal.mp4");
        f8594j = androidx.concurrent.futures.a.g(strG, "temp_create/");
        String strG3 = B2.g(strH, ContentTypes.EXTENSION_GIF, str);
        f8595k = strG3;
        f8596l = androidx.concurrent.futures.a.g(strG3, "gif_normal.mp4");
        String strG4 = B2.g(strH, "emoticon", str);
        f8597m = strG4;
        f8598n = B2.g(strG4, ContentTypes.EXTENSION_GIF, str);
        f8599o = B2.g(strG4, ContentTypes.EXTENSION_JPG_2, str);
        f8600p = new HashMap<>();
        f8601q = new HashMap<>();
    }

    public static boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        File file = new File(str);
        return file.exists() && !file.isDirectory() && Xb.t.f(file) > 10;
    }

    public static String b(String str, String str2) {
        String str3 = new SimpleDateFormat("MMddHHmmssSSS", Locale.ENGLISH).format(new Date(System.currentTimeMillis()));
        if (TextUtils.isEmpty(str2)) {
            return str + NameUtil.USCORE + str3;
        }
        return str + NameUtil.USCORE + str3 + NameUtil.PERIOD + str2;
    }

    public static String c() {
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.E0()) {
            return W.h(new StringBuilder(), f8590f, "pta_kit");
        }
        return null;
    }

    public static int d(int i10) {
        switch (i10) {
            case 3:
                return R.string.fu6;
            case 4:
                return R.string.fu7;
            case 5:
                return R.string.fuw;
            case 6:
                return 0;
            case 7:
                return R.string.fu8;
            case 8:
                return R.string.fu9;
            default:
                return -1;
        }
    }

    public static boolean e() {
        File file = new File(new File(c()), "pta_core.bin");
        File file2 = new File(c() + SplitConstants.DOT_ZIP);
        if (!file2.exists()) {
            return file.exists();
        }
        Log.d("MIMOJI_MimojiHelper", "delete zipMaterialFile: ", new Object[0]);
        FileUtil.deleteDir(file2);
        return false;
    }

    @JacocoIgnore(ignore = false, key = "isSupportMimoji3", type = 0)
    public static String f(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        str.getClass();
        switch (str) {
            case "human_x10":
                return "Clowns";
            case "human_x11":
                return "Chinese Princess";
            case "human_x12":
                return "Eyeglass Man";
            case "human_x13":
                return "Purple haired girl";
            case "human_x14":
                return "Fisherman's Hat Girl";
            case "human_x1":
                return "Bow Tie Girl";
            case "human_x2":
                return "Punk Girl";
            case "human_x3":
                return "Sportsman";
            case "human_x4":
                return "Sunglasses Man";
            case "human_x5":
                return "Astronauts";
            case "human_x6":
                return "Racer";
            case "human_x7":
                return "Witch";
            case "human_x8":
                return "Winter Girl";
            case "human_x9":
                return "Dog man";
            default:
                return str;
        }
    }
}
