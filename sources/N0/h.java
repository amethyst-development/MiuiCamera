package N0;

import android.graphics.Rect;

/* JADX INFO: loaded from: classes.dex */
public final class h {
    public static final a d = new a();
    public static h e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f5590a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Rect f5591c;

    public static final class a {
        public final synchronized h a() {
            try {
                if (h.e == null) {
                    h hVar = new h();
                    hVar.b = true;
                    h.e = hVar;
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return h.e;
        }
    }
}
