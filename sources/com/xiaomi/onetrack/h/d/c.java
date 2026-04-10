package com.xiaomi.onetrack.h.d;

import android.text.TextUtils;
import com.xiaomi.onetrack.util.ae;

/* JADX INFO: loaded from: classes6.dex */
final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f20317a;
    final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f20318c;
    final /* synthetic */ int d;
    final /* synthetic */ String e;

    public c(String str, String str2, String str3, int i10, String str4) {
        this.f20317a = str;
        this.b = str2;
        this.f20318c = str3;
        this.d = i10;
        this.e = str4;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.xiaomi.onetrack.h.b.b.a().a(this.f20317a, ae.a(0), this.b, this.f20318c, this.d);
        if (a.f20298g.equals(this.b) || !(TextUtils.isEmpty(this.f20318c) || a.f20303l.equals(this.f20318c))) {
            com.xiaomi.onetrack.h.b.b.a().a(this.f20317a, ae.a(0), this.e, this.d);
        }
    }
}
