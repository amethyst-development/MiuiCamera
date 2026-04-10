package com.xiaomi.onetrack.util;

import android.text.TextUtils;
import android.util.LruCache;
import com.xiaomi.onetrack.util.m;

/* JADX INFO: loaded from: classes6.dex */
final class n extends LruCache<String, m.a> {
    public n(int i10) {
        super(i10);
    }

    /* JADX DEBUG: Method merged with bridge method: sizeOf(Ljava/lang/Object;Ljava/lang/Object;)I */
    @Override // android.util.LruCache
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int sizeOf(String str, m.a aVar) {
        if (aVar == null || TextUtils.isEmpty(aVar.f20446a)) {
            return 0;
        }
        return aVar.f20446a.length();
    }
}
