package com.xiaomi.onetrack.f;

import com.xiaomi.onetrack.c.n;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
final class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f20232a;
    final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f20233c;
    final /* synthetic */ String d;
    final /* synthetic */ String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ String f20234f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ Map f20235g;

    public h(String str, String str2, String str3, String str4, String str5, String str6, Map map) {
        this.f20232a = str;
        this.b = str2;
        this.f20233c = str3;
        this.d = str4;
        this.e = str5;
        this.f20234f = str6;
        this.f20235g = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        n.a().a(this.e, this.f20234f, com.xiaomi.onetrack.e.b.b(this.f20232a, this.b, this.f20233c, this.d), this.f20235g, true);
    }
}
