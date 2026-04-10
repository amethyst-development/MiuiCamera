package com.xiaomi.onetrack.util;

import A.N2;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes6.dex */
public class ac {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final String f20375A = "app_config_region";

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final String f20376B = "loc_token";

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final String f20377C = "loc_config";

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final String f20378D = "sdk_token_init_time";

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final String f20379E = "get_remote_monitor_config_ticket_";

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final String f20380F = "monitor_config_data";

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final String f20381G = "last_track_ot_monitor_event_time";

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static final String f20382H = "report_ot_failed_ticket_";

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private static final String f20383I = "check_request_token";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f20384a = "onetrack";
    private static final String b = "one_track_pref";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static SharedPreferences f20385c = null;
    private static SharedPreferences.Editor d = null;
    private static final String e = "last_upload_active_time";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f20386f = "last_collect_crash_time";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f20387g = "report_crash_ticket";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f20388h = "last_secret_key_time";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f20389i = "next_update_common_conf_time";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f20390j = "common_cloud_data";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f20391k = "common_config_hash";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f20392l = "secret_key_data";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f20393m = "region_rul";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f20394n = "pref_instance_id";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f20395o = "pref_instance_id_last_use_time";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f20396p = "network_access_enabled";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f20397q = "anonymous_enabled";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f20398r = "onetrack_first_open";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f20399s = "dau_last_time";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f20400t = "onetrack_user_id";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f20401u = "onetrack_user_type";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f20402v = "custom_id";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f20403w = "page_end";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f20404x = "last_app_version";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f20405y = "first_launch_time";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final String f20406z = "pref_custom_privacy_policy_";

    public static long A() {
        return b(f20378D, 0L);
    }

    public static long B() {
        return b(f20381G, 0L);
    }

    public static String C() {
        return c(f20383I, "");
    }

    private static void D() {
        if (d != null) {
            return;
        }
        synchronized (ac.class) {
            try {
                if (d == null) {
                    SharedPreferences sharedPreferences = com.xiaomi.onetrack.f.a.a().getSharedPreferences(b, 0);
                    f20385c = sharedPreferences;
                    d = sharedPreferences.edit();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void a(String str, float f10) {
        D();
        d.putFloat(str, f10).apply();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static long b(String str, long j10) {
        D();
        return f20385c.getLong(str, j10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static String c(String str, String str2) {
        D();
        return f20385c.getString(str, str2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void d(String str, String str2) {
        D();
        d.putString(str, str2).apply();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String e() {
        return c(f20393m, "");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static long f() {
        return b(f20388h, 0L);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static long g() {
        return b(f20389i, 0L);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String h() {
        return c(f20391k, "");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String i() {
        return c(f20390j, "");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String j() {
        return c(f20394n, "");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static long k() {
        return b(f20395o, 0L);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean l() {
        return b(f20396p, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean m() {
        return b(f20397q, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean n() {
        return b(f20398r, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static long o() {
        return b(f20399s, 0L);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String p() {
        return c(f20400t, "");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void q() {
        s(f20400t);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String r() {
        return c(f20401u, "");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void s(String str) {
        D();
        d.remove(str).apply();
    }

    public static long t() {
        return b(f20396p, 0L);
    }

    public static String u() {
        return c(f20403w, "");
    }

    public static String v() {
        return c(f20404x, "");
    }

    public static long w() {
        return b(f20405y, 0L);
    }

    public static String x() {
        return c(f20375A, "");
    }

    public static String y() {
        return c(f20376B, "");
    }

    public static String z() {
        return c(f20377C, "");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void e(long j10) {
        c(f20389i, j10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void f(long j10) {
        c(f20395o, j10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void g(long j10) {
        c(f20399s, j10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void h(String str) {
        d(f20403w, str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void i(String str) {
        d(f20404x, str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static boolean j(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        return b(N2.g(f20406z, str), true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void k(String str) {
        d(f20375A, str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void l(String str) {
        d(f20376B, str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void m(String str) {
        d(f20377C, str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static long n(String str) {
        return b(N2.g(f20379E, str), 0L);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static String o(String str) {
        return c(N2.g(f20380F, str), "");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static String p(String str) {
        return c(N2.g(f20382H, str), "");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void q(String str) {
        s(N2.g(f20382H, str));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void r(String str) {
        d(f20383I, str);
    }

    public static long a() {
        return b(e, 0L);
    }

    private static boolean b(String str, boolean z4) {
        D();
        return f20385c.getBoolean(str, z4);
    }

    private static void c(String str, long j10) {
        D();
        d.putLong(str, j10).apply();
    }

    public static String d() {
        return c(f20392l, "");
    }

    public static void e(String str) {
        d(f20394n, str);
        f(ae.a());
    }

    public static void f(String str) {
        d(f20400t, str);
    }

    public static void g(String str) {
        d(f20401u, str);
    }

    public static void h(long j10) {
        c(f20405y, j10);
    }

    public static void i(long j10) {
        c(f20378D, j10);
    }

    public static void s() {
        s(f20401u);
    }

    public static void a(long j10) {
        c(e, j10);
    }

    public static void d(long j10) {
        c(f20388h, j10);
    }

    public static void a(String str) {
        d(f20392l, str);
    }

    private static float b(String str, float f10) {
        D();
        return f20385c.getFloat(str, f10);
    }

    private static void c(String str, boolean z4) {
        D();
        d.putBoolean(str, z4).apply();
    }

    public static void d(String str) {
        d(f20390j, str);
    }

    public static void a(boolean z4) {
        c(f20396p, z4);
    }

    public static void a(Context context, String str) {
        d(f20402v, str);
    }

    public static void b(long j10) {
        c(f20386f, j10);
    }

    public static void c(long j10) {
        c(f20387g, j10);
    }

    public static String a(Context context) {
        return c(f20402v, "");
    }

    public static long b() {
        return b(f20386f, 0L);
    }

    public static long c() {
        return b(f20387g, 0L);
    }

    public static void a(String str, boolean z4) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        c(N2.g(f20406z, str), z4);
    }

    public static void b(String str) {
        d(f20393m, str);
    }

    public static void c(String str) {
        d(f20391k, str);
    }

    public static void b(boolean z4) {
        c(f20397q, z4);
    }

    public static void c(boolean z4) {
        c(f20398r, z4);
    }

    public static void j(long j10) {
        c(f20381G, j10);
    }

    public static void b(String str, String str2) {
        d(N2.g(f20382H, str), str2);
    }

    public static void a(String str, long j10) {
        c(N2.g(f20379E, str), j10);
    }

    public static void a(String str, String str2) {
        d(N2.g(f20380F, str), str2);
    }
}
