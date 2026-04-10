package com.android.camera.data.data.compat;

import android.text.TextUtils;
import com.android.camera.data.data.compat.common.ComponentThemeCompatBaseImpl;
import com.android.camera.log.Log;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public class ComponentThemeCompat {
    private static final ComponentThemeInterface IMPL = createImpl();
    private static final String TAG = "ComponentThemeCompat";

    private ComponentThemeCompat() {
    }

    private static ComponentThemeInterface createImpl() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        String str = C3593b.J() ? "lc.CompatThemeLC" : null;
        if (TextUtils.isEmpty(str)) {
            return new ComponentThemeCompatBaseImpl();
        }
        try {
            return (ComponentThemeInterface) Class.forName("com.android.camera.data.data.compat." + str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e) {
            Log.w(TAG, e);
            return null;
        }
    }

    public static final ComponentThemeInterface getImpl() {
        return IMPL;
    }
}
