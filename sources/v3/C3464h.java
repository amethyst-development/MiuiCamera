package v3;

import P5.C0996g;
import P5.C0998h;
import com.android.camera.jacoco.JacocoIgnore;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: renamed from: v3.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3464h {
    @JacocoIgnore(ignore = false, key = "isSupportedQcfa", type = 2)
    public static boolean a(C0996g c0996g, boolean z4, boolean z7) {
        if (!C0998h.u3(c0996g)) {
            return false;
        }
        if (com.android.camera.data.data.m.j()) {
            return true;
        }
        if (!z4) {
            return false;
        }
        if (C3594c.f29863i) {
            return com.android.camera.data.data.j.X();
        }
        if (z7) {
            return true;
        }
        return com.android.camera.data.data.j.X() && C3593b.C0436b.f29857a.e.c7();
    }

    public static boolean b(int i10) {
        return i10 == 0 || i10 == 5 || i10 == 8 || i10 == 16 || i10 == -9 || i10 == -11 || i10 == -5 || i10 == 101 || i10 == 19;
    }
}
