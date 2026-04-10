package com.xiaomi.mi_connect_sdk.api;

import android.content.Context;

/* JADX INFO: loaded from: classes6.dex */
public class MiConnect {
    private static final String TAG = "MiConnect";

    public static void delApp(MiApp miApp, int i10) {
        ((InnerMiApp) miApp).destroy(i10);
    }

    public static MiApp newApp(Context context, MiAppCallback miAppCallback, int i10) {
        return new DefaultMiApp(context, miAppCallback, i10);
    }
}
