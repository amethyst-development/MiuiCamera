package X;

import com.xiaomi.camera.basic.Global;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f9968a;
    public static final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f9969c;
    public static final String d;
    public static final String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f9970f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f9971g;

    static {
        String str = Global.getApplication().getNoBackupFilesDir().getPath() + "/";
        f9968a = str;
        String strG = androidx.concurrent.futures.a.g(str, "vlogpro/");
        b = strG;
        String strG2 = androidx.concurrent.futures.a.g(str, "vv/");
        f9969c = strG2;
        d = androidx.concurrent.futures.a.g(strG, "workspace/");
        e = androidx.concurrent.futures.a.g(strG2, "workspace/");
        f9970f = androidx.concurrent.futures.a.g(strG, "template/");
        f9971g = androidx.concurrent.futures.a.g(strG2, "template/");
    }
}
