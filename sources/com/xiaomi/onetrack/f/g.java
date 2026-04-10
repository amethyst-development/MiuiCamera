package com.xiaomi.onetrack.f;

import com.xiaomi.onetrack.c.n;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
final class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f20228a;
    final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f20229c;
    final /* synthetic */ String d;
    final /* synthetic */ String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ String f20230f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ Map f20231g;

    public g(String str, String str2, String str3, String str4, String str5, String str6, Map map) {
        this.f20228a = str;
        this.b = str2;
        this.f20229c = str3;
        this.d = str4;
        this.e = str5;
        this.f20230f = str6;
        this.f20231g = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        n.a().a(this.e, this.f20230f, com.xiaomi.onetrack.e.b.a(this.f20228a, this.b, this.f20229c, this.d), this.f20231g, false);
    }
}
