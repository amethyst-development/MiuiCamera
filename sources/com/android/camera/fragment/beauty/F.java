package com.android.camera.fragment.beauty;

import S3.g;
import V3.F0;
import com.android.camera.jacoco.JacocoIgnore;
import org.apache.poi.hssf.record.UnknownRecord;

/* JADX INFO: loaded from: classes2.dex */
public final class F {
    @JacocoIgnore(ignore = false, key = "isSupportAmbientLighting", type = 2)
    public static void a(boolean z4) {
        F0 f0A = F0.a();
        if (f0A != null) {
            f0A.ja(z4);
            f0A.gf(246, false);
        }
    }

    public static void b(boolean z4) {
        F0 f0A = F0.a();
        if (f0A != null) {
            f0A.gf(UnknownRecord.PHONETICPR_00EF, z4);
        }
    }

    public static void c(boolean z4) {
        F0 f0A = F0.a();
        if (f0A != null) {
            f0A.gf(196, z4);
        }
    }

    public static void d() {
        g.a.f8386a.d(F0.class).ifPresent(new Qc.c(15));
    }
}
