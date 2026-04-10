package com.xiaomi.onetrack.c;

import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f20151a;
    private String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f20152c;
    private String d;
    private String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f20153f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte[] f20154g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f20155h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Map<String, String> f20156i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f20157j;

    public y(long j10, String str, String str2, String str3, String str4, String str5, byte[] bArr, Map<String, String> map, long j11, int i10) {
        this.f20151a = j10;
        this.e = str;
        this.f20153f = str2;
        this.b = str3;
        this.f20152c = str4;
        this.d = str5;
        this.f20154g = bArr;
        this.f20156i = map;
        this.f20157j = j11;
        this.f20155h = i10;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public long a() {
        return this.f20151a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String c() {
        return this.f20152c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String d() {
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String e() {
        return this.f20153f;
    }

    public byte[] f() {
        return this.f20154g;
    }

    public int g() {
        return this.f20155h;
    }

    public Map<String, String> h() {
        return this.f20156i;
    }

    public long i() {
        return this.f20157j;
    }

    public String j() {
        return this.d;
    }

    public String toString() {
        return "TransformDBData{mId=" + this.f20151a + ", mAppId='" + this.b + "', mPackageName='" + this.f20152c + "', mEventName='" + this.d + "', mProjectID='" + this.e + "', mTopic='" + this.f20153f + "', mData='" + this.f20154g + "', mPriority='" + this.f20155h + "', mAttributes=" + this.f20156i + ", mTimestamp=" + this.f20157j + '}';
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void a(long j10) {
        this.f20151a = j10;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void b(String str) {
        this.f20152c = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void c(String str) {
        this.e = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void d(String str) {
        this.f20153f = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void e(String str) {
        this.d = str;
    }

    public void a(String str) {
        this.b = str;
    }

    public void b(long j10) {
        this.f20157j = j10;
    }

    public void a(byte[] bArr) {
        this.f20154g = bArr;
    }

    public void a(int i10) {
        this.f20155h = i10;
    }

    public void a(Map<String, String> map) {
        this.f20156i = map;
    }
}
