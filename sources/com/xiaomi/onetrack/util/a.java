package com.xiaomi.onetrack.util;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f20360a = "onetrack_active";
    public static final String b = "onetrack_bug_report";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f20361c = "";
    public static final String d = "region";
    public static final String e = "area";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f20362f = "EU";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f20363g = "pub_gzipencrypt";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f20364h = "pub_sid";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f20365i = "true";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f20366j = "miui-analytics";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f20367k = "onetrack_active";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f20368l = "6417a1813b3388817cd5b7c34303539534286cb3";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f20369m = "001";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Set<String> f20370n = new HashSet(Arrays.asList("AT", "BE", "BG", "HR", "CY", "CZ", "DK", "EE", "FI", "FR", "DE", "EL", "GR", "HU", "IS", "IE", "IT", "LV", "LI", "LT", "LU", "MT", "NL", "NO", "PL", "PT", "RO", "SK", "SI", "ES", "SE", "UK", "GB"));

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Set<String> f20371o = new HashSet(Arrays.asList("CN", "RU", "CU", "IR", "KP", "SD", "SY", "TR"));

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f20372p = "Constants";

    public static String a() {
        try {
            String strL = s.l();
            JSONObject jSONObject = new JSONObject();
            if (!TextUtils.isEmpty(strL)) {
                jSONObject.put("region", strL);
                if (f20370n.contains(strL.toUpperCase())) {
                    jSONObject.put(e, f20362f);
                }
            }
            return jSONObject.toString();
        } catch (Exception e2) {
            r.a(f20372p, "getDefaultAttributes exception:" + e2.getMessage());
            return "";
        }
    }

    public static Map<String, String> b() {
        HashMap map = new HashMap();
        try {
            String strL = s.l();
            if (!TextUtils.isEmpty(strL)) {
                map.put("region", strL);
                if (f20370n.contains(strL.toUpperCase())) {
                    map.put(e, f20362f);
                }
            }
        } catch (Exception e2) {
            r.a(f20372p, "getDefaultAttributes exception:" + e2.getMessage());
        }
        return map;
    }
}
