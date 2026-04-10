package com.xiaomi.onetrack.util.oaid.helpers;

import A.N2;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.xiaomi.onetrack.util.ad;
import com.xiaomi.onetrack.util.p;
import com.xiaomi.onetrack.util.r;

/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static String f20471a = "b";

    public enum a {
        asus("ASUS"),
        huawei("HUAWEI"),
        lenovo("LENOVO"),
        motolora("MOTOLORA"),
        meizu("MEIZU"),
        oppo("OPPO"),
        samsung("SAMSUNG"),
        numbia("NUBIA"),
        vivo("VIVO"),
        xiaomi("XIAOMI"),
        redmi("REDMI"),
        blackshark("BLACKSHARK"),
        oneplus("ONEPLUS"),
        zte("ZTE"),
        freemeos("FERRMEOS"),
        ssui("SSUI"),
        honor("HONOR");


        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public final String f20487r;

        a(String str) {
            this.f20487r = str;
        }

        public static a b(String str) {
            for (a aVar : values()) {
                if (aVar.f20487r.equals(str)) {
                    return aVar;
                }
            }
            return null;
        }
    }

    private static String c() {
        return Build.MANUFACTURER.toUpperCase();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String a(Context context) {
        try {
            return a(context, c());
        } catch (Exception e) {
            r.a(f20471a, e.getMessage());
            return "";
        }
    }

    public boolean b() {
        String strA = ad.a("ro.ssui.product");
        return (TextUtils.isEmpty(strA) || strA.equalsIgnoreCase("unknown")) ? false : true;
    }

    public String a(Context context, String str) throws Exception {
        a aVarB = a.b(str);
        if (a()) {
            aVarB = a.freemeos;
        }
        if (b()) {
            aVarB = a.ssui;
        }
        if (aVarB != null) {
            switch (c.f20488a[aVarB.ordinal()]) {
                case 1:
                    return new com.xiaomi.onetrack.util.oaid.helpers.a().a(context);
                case 2:
                    return new d().a(context);
                case 3:
                case 4:
                    return new f().a(context);
                case 5:
                    return new g().a(context);
                case 6:
                    return new k().a(context);
                case 7:
                    return new l().a(context);
                case 8:
                    return new i().a(context);
                case 9:
                    return new m().a(context);
                case 10:
                case 11:
                case 12:
                    return p.a(context);
                case 13:
                    return new j().a(context);
                case 14:
                case 15:
                case 16:
                    return new n().a(context);
                case 17:
                    return new e().a(context);
                default:
                    return "";
            }
        }
        throw new Exception(N2.g("undefined oaid method of manufacturer ", str));
    }

    public boolean a() {
        String strA = ad.a("ro.build.freeme.label");
        return !TextUtils.isEmpty(strA) && strA.equalsIgnoreCase("FREEMEOS");
    }
}
