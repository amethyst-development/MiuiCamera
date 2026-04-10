package ae;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;

/* JADX INFO: renamed from: ae.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1181a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Application f10843a;

    @SuppressLint({"StaticFieldLeak"})
    public static Context b;

    public static Application a() {
        Application application = f10843a;
        if (application != null) {
            return application;
        }
        try {
            Application application2 = (Application) Class.forName("android.app.ActivityThread").getMethod("currentApplication", null).invoke(null, null);
            if (application2 != null) {
                f10843a = application2;
            }
        } catch (Exception e) {
            Cc.b.b(4, "ApplicationTool", "getApplication:" + e.getMessage());
        }
        return f10843a;
    }

    public static Context b() {
        Context context = b;
        if (context != null) {
            return context;
        }
        a();
        Application application = f10843a;
        if (application != null) {
            b = application.getApplicationContext();
        }
        return b;
    }
}
