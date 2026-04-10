package com.xiaomi.onetrack.util;

import com.xiaomi.onetrack.util.t;

/* JADX INFO: loaded from: classes6.dex */
final class u implements t.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ boolean f20553a;

    public u(boolean z4) {
        this.f20553a = z4;
    }

    @Override // com.xiaomi.onetrack.util.t.a
    public boolean a(Object obj) {
        return this.f20553a ? t.a(obj) : t.b(obj);
    }
}
