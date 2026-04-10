package com.xiaomi.onetrack.c;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f20095a;
    private String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f20096c;
    private String d;
    private Map<String, String> e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f20097f;

    public m(long j10, String str, String str2, String str3, Map<String, String> map, long j11) {
        this.f20095a = j10;
        this.b = str;
        this.f20096c = str2;
        this.d = str3;
        this.e = map;
        this.f20097f = j11;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean a() {
        return (TextUtils.isEmpty(this.b) || TextUtils.isEmpty(this.f20096c) || TextUtils.isEmpty(this.d)) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public long b() {
        return this.f20095a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String c() {
        return this.b;
    }

    public String d() {
        return this.f20096c;
    }

    public String e() {
        return this.d;
    }

    public Map<String, String> f() {
        return this.e;
    }

    public long g() {
        return this.f20097f;
    }

    public String toString() {
        return "PSMessage{mId=" + this.f20095a + ", mProjectID='" + this.b + "', mTopic='" + this.f20096c + "', mData='" + this.d + "', mAttributes=" + this.e + ", mTimestamp=" + this.f20097f + '}';
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void a(long j10) {
        this.f20095a = j10;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void b(String str) {
        this.f20096c = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void c(String str) {
        this.d = str;
    }

    public void a(String str) {
        this.b = str;
    }

    public void b(long j10) {
        this.f20097f = this.f20097f;
    }

    public void a(Map<String, String> map) {
        this.e = map;
    }
}
