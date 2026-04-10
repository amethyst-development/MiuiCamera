package Cc;

import android.util.Log;
import h.C2661c;
import h.C2663e;
import i.C2740q;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f1709a = 0;

    static {
        try {
            C2740q c2740q = C2663e.f22296a;
            c2740q.e("http://ns.google.com/photos/1.0/camera/", "GCamera");
            c2740q.e("http://ns.xiaomi.com/photos/1.0/camera/", "MiCamera");
        } catch (C2661c e) {
            Log.d("o", "Failed to register ns http://ns.google.com/photos/1.0/camera/: " + e);
        }
    }

    public static boolean a(int i10, int i11) {
        return (i10 & (1 << i11)) != 0;
    }
}
