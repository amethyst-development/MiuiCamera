package com.xiaomi.onetrack.util;

import A.C0594m2;
import A.Q;
import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.xiaomi.onetrack.api.bd;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f20554a = "PermissionUtil";
    private static final String b = "android.permission.READ_PRIVILEGED_PHONE_STATE";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Set<String> f20555c;

    static {
        try {
            HashSet hashSet = new HashSet();
            f20555c = hashSet;
            hashSet.add("android");
            f20555c.add(bd.f19873a);
            f20555c.add("com.miui.cit");
            f20555c.add("com.xiaomi.finddevice");
            f20555c.add("com.miui.securitycenter");
            f20555c.add("com.android.settings");
            f20555c.add("com.android.vending");
            f20555c.add("com.google.android.gms");
            f20555c.add("com.xiaomi.factory.mmi");
            f20555c.add("com.miui.qr");
            f20555c.add("com.android.contacts");
            f20555c.add("com.qualcomm.qti.autoregistration");
            f20555c.add("com.miui.tsmclient");
            f20555c.add("com.miui.sekeytool");
            f20555c.add("com.android.updater");
            if (!"cn_chinamobile".equals(ad.a("ro.miui.cust_variant")) && !"cn_chinatelecom".equals(ad.a("ro.miui.cust_variant"))) {
                return;
            }
            f20555c.add("com.mobiletools.systemhelper");
            f20555c.add("com.miui.dmregservice");
        } catch (Exception e) {
            C0594m2.m(e, new StringBuilder("static initializer: "), f20554a);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean a(Context context) {
        return a() ? a(com.xiaomi.onetrack.f.a.e()) && a(context, b) : a(context, b);
    }

    public static boolean b(Context context) {
        return a(context, b);
    }

    private static boolean a() {
        try {
            if (s.b() && !s.k()) {
                return IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(ad.a("ro.miui.restrict_imei"));
            }
            return false;
        } catch (Exception e) {
            Q.h(e, new StringBuilder("isRestrictIMEI "), f20554a);
            return false;
        }
    }

    private static boolean a(String str) {
        Set<String> set;
        return (TextUtils.isEmpty(str) || (set = f20555c) == null || !set.contains(str)) ? false : true;
    }

    private static boolean a(Context context, String str) {
        return context.checkPermission(str, Process.myPid(), Process.myUid()) == 0;
    }
}
