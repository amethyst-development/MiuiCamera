package ec;

import com.android.camera.jacoco.JacocoForceIgnore;
import w7.C3594c;

/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Integer f21670a;

    @JacocoForceIgnore
    public d() {
    }

    public static int a() {
        if (f21670a == null) {
            if (C3594c.b()) {
                f21670a = 1;
            } else if (C3594c.e()) {
                f21670a = 2;
            } else if (C3594c.f29867m) {
                f21670a = 3;
            } else {
                f21670a = 0;
            }
        }
        return f21670a.intValue();
    }
}
