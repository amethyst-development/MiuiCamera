package com.xiaomi.inceptionmediaprocess;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public class SystemUtil {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void Init(Context context, int i10) {
        Init(context, i10, context.getPackageName());
    }

    public static native void Init(Context context, int i10, String str);

    public static native void UnInit();
}
