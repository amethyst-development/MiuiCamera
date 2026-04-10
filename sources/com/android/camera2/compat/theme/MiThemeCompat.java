package com.android.camera2.compat.theme;

import android.content.Context;
import android.text.TextUtils;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.common.MiThemeCompatBaseImpl;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class MiThemeCompat {
    private static final MiThemeInterface IMPL = createImpl();
    private static final String TAG = "MiThemeCompat";

    private MiThemeCompat() {
    }

    public static void create(Context context) {
        IMPL.create(context);
    }

    private static MiThemeInterface createImpl() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        if (TextUtils.isEmpty(null)) {
            return new MiThemeCompatBaseImpl();
        }
        try {
            return (MiThemeInterface) Class.forName("com.android.camera2.compat.theme.custom.null").newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e) {
            Log.w(TAG, e);
            return null;
        }
    }

    public static void destroy() {
        IMPL.destroy();
    }

    public static final MiThemeInterface getImpl() {
        return IMPL;
    }
}
