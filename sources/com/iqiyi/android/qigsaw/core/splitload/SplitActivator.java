package com.iqiyi.android.qigsaw.core.splitload;

import android.app.Application;
import android.content.Context;
import com.iqiyi.android.qigsaw.core.extension.AABExtension;
import com.iqiyi.android.qigsaw.core.extension.AABExtensionException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class SplitActivator {
    private static final Map<String, Application> sSplitApplicationMap = new HashMap();
    private final AABExtension aabExtension = AABExtension.getInstance();
    private final Context appContext;

    public SplitActivator(Context context) {
        this.appContext = context;
    }

    private boolean debuggable() {
        try {
            return (this.appContext.getApplicationInfo().flags & 2) != 0;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public void activate(ClassLoader classLoader, String str) throws SplitLoadException {
        try {
            Application applicationCreateApplication = this.aabExtension.createApplication(classLoader, str);
            if (applicationCreateApplication != null) {
                sSplitApplicationMap.put(str, applicationCreateApplication);
            }
            this.aabExtension.activeApplication(applicationCreateApplication, this.appContext);
            try {
                this.aabExtension.activateSplitProviders(classLoader, str);
                if (applicationCreateApplication != null) {
                    try {
                        HiddenApiReflection.findMethod((Class<?>) Application.class, "onCreate", (Class<?>[]) new Class[0]).invoke(applicationCreateApplication, null);
                    } catch (Throwable th2) {
                        if (!debuggable()) {
                            throw new SplitLoadException(-24, th2);
                        }
                        throw new RuntimeException(th2);
                    }
                }
            } catch (AABExtensionException e) {
                throw new SplitLoadException(-25, e);
            }
        } catch (Throwable th3) {
            if (debuggable() && !(th3 instanceof AABExtensionException)) {
                throw new RuntimeException(th3);
            }
            throw new SplitLoadException(-24, th3);
        }
    }
}
