package com.xiaomi.onetrack.f;

import android.content.Context;

/* JADX INFO: loaded from: classes6.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f20236a = "OneTrackApp";
    private static i b;

    private i(Context context) {
        com.xiaomi.onetrack.util.j.a(new j(this, context.getApplicationContext()));
    }

    public static void a(Context context) {
        if (b == null) {
            b = new i(context);
        }
    }
}
