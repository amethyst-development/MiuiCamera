package D7;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public static Context b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SharedPreferences f1887a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f1888a;

        static {
            c cVar = new c();
            cVar.f1887a = c.b.getSharedPreferences("com.miui.camerainfra.cloudconfig", 0);
            f1888a = cVar;
        }
    }
}
