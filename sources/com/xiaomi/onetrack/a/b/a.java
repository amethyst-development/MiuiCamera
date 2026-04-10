package com.xiaomi.onetrack.a.b;

import android.text.TextUtils;
import com.xiaomi.onetrack.util.r;

/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f19705a = 0;
    public static final int b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f19706c = 2;
    private static final String d = "AdMonitor";
    private int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f19707f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f19708g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f19709h = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f19710i = "";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f19711j = "";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f19712k = 0;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String a() {
        return this.f19711j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int b() {
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String c() {
        return this.f19707f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public long d() {
        return this.f19708g;
    }

    public String e() {
        return this.f19709h;
    }

    public String f() {
        return this.f19710i;
    }

    public int g() {
        return this.f19712k;
    }

    public boolean h() {
        try {
            if (TextUtils.isEmpty(this.f19707f) || TextUtils.isEmpty(this.f19709h)) {
                return false;
            }
            return !TextUtils.isEmpty(this.f19710i);
        } catch (Exception e) {
            r.a(d, "check AdMonitor isValid error:" + e.getMessage());
            return false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void a(String str) {
        this.f19711j = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void b(String str) {
        this.f19707f = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void c(String str) {
        this.f19709h = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void d(String str) {
        this.f19710i = str;
    }

    public void a(int i10) {
        this.e = i10;
    }

    public void b(int i10) {
        this.f19712k = i10;
    }

    public void a(long j10) {
        this.f19708g = j10;
    }
}
