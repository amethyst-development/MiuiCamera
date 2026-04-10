package id;

import A.W;
import Wb.f;
import android.os.Build;
import android.text.TextUtils;
import w7.C3593b;

/* JADX INFO: renamed from: id.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2770a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f22739a;
    public static final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f22740c;
    public static final String d;

    static {
        boolean z4 = false;
        boolean zC = f.c("mimoji.cloud.material.debug", false);
        f22739a = zC;
        String str = Build.VERSION.INCREMENTAL;
        boolean z7 = !TextUtils.isEmpty(str) && str.matches("\\d+.\\d+.\\d+(-internal)?");
        b = z7;
        if (!TextUtils.isEmpty(str) && str.endsWith("DEV")) {
            z4 = true;
        }
        f22740c = z4;
        String str2 = z4 ? "dev/" : "release/";
        if (zC || z7) {
            str2 = "debug/";
        }
        d = str2;
    }

    public static String a() {
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.E0()) {
            return W.h(new StringBuilder("https://cdn.cnbj1.fds.api.mi-img.com/cloud/mimoji4.0/"), d, "20211119113047595/");
        }
        return null;
    }
}
