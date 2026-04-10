package f;

import m7.C2964d;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static C2964d f21746a;
    public static g b;

    public static g a() {
        if (b == null) {
            synchronized (g.class) {
                try {
                    if (b == null) {
                        f21746a = Ag.c.h(new Ae.b());
                        b = new g();
                    }
                } finally {
                }
            }
        }
        return b;
    }
}
