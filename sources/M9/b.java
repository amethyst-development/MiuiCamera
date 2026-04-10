package M9;

import A.b4;
import Ih.k;
import Xb.C1116f;
import android.content.Intent;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import defpackage.C0471;
import defpackage.C0491;
import miuix.appcompat.app.AppCompatActivity;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes4.dex */
public final class b {
    /* JADX WARN: Removed duplicated region for block: B:29:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007b  */
    @JacocoIgnore(ignore = false, key = "supportMultiWindow", type = 0)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(AppCompatActivity appCompatActivity) {
        Intent intent = appCompatActivity.getIntent();
        boolean z4 = C1116f.j(intent) || C1116f.t(intent) || C1116f.u(intent);
        boolean z7 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        C0491 c0491 = c3593b.e;
        c0491.getClass();
        if (!(c0491 instanceof C0471) && appCompatActivity.isInMultiWindowMode() && C1116f.n(intent) && !k.h(appCompatActivity.getApplicationContext())) {
            return true;
        }
        C0491 c04912 = c3593b.e;
        c04912.getClass();
        if (c04912 instanceof C0471) {
            if (!C3294f.q(C3294f.f28104j, C3294f.f28105k)) {
                int i10 = C3294f.f28104j;
                int i11 = C3294f.f28105k;
                if (i10 < i11) {
                    i11 = i10;
                    i10 = i11;
                }
                if (Math.abs((((double) i10) / ((double) i11)) - 1.125d) < 0.03d) {
                }
            } else if (z4 || k.h(appCompatActivity.getApplicationContext())) {
            }
        } else if (appCompatActivity.isInMultiWindowMode() && !C3294f.o(appCompatActivity.getApplicationContext())) {
            b4.c(appCompatActivity, f.multi_window_mode_not_supported, false);
            Log.d("DisplayUtil", "checkMultiWindowSupport call finish", new Object[0]);
            return false;
        }
        return true;
    }
}
