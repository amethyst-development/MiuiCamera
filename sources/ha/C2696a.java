package ha;

import com.android.camera.log.Log;
import he.C2702a;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: ha.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C2696a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference<C2702a> f22393a = new AtomicReference<>(null);

    public static C2702a.EnumC0309a a(String str) {
        try {
            return C2702a.EnumC0309a.valueOf(str.toUpperCase(Locale.ENGLISH));
        } catch (IllegalArgumentException e) {
            Log.w("DocumentProcessWrapper", "getEnhanceType: " + e.getMessage(), new Object[0]);
            return C2702a.EnumC0309a.f22484a;
        }
    }

    public static C2702a.c b(int i10) {
        return i10 != 0 ? i10 != 180 ? i10 != 270 ? C2702a.c.b : C2702a.c.d : C2702a.c.f22488c : C2702a.c.f22487a;
    }

    public final boolean c() {
        return this.f22393a.get() != null;
    }
}
