package y;

import android.util.Log;
import java.util.HashSet;

/* JADX INFO: renamed from: y.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3648c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3647b f30210a = new C3647b();

    public static void a() {
        f30210a.getClass();
    }

    public static void b(String str) {
        f30210a.getClass();
        HashSet hashSet = C3647b.f30209a;
        if (hashSet.contains(str)) {
            return;
        }
        Log.w("LOTTIE", str, null);
        hashSet.add(str);
    }
}
