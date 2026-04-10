package Y;

import com.android.camera.jacoco.JacocoIgnore;
import java.util.ArrayList;
import java.util.List;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static ArrayList f10227c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10228a;
    public final String b;

    public b(int i10, String str) {
        this.f10228a = i10;
        this.b = str;
    }

    public static int a() {
        return Z.a.f().i("key_shutter_sound", c());
    }

    @JacocoIgnore(ignore = false, key = "!isSupportThemeCV", type = 0)
    public static List<b> b() {
        if (f10227c == null) {
            f10227c = new ArrayList();
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.c3()) {
                f10227c.add(new b(t9.c.custom_sound_leica_default_v2, "leica_default"));
                f10227c.add(new b(t9.c.custom_sound_leica_mechanical_v2, "leica_mechanical"));
                f10227c.add(new b(t9.c.custom_sound_leica_classical_v2, "leica_classical"));
                f10227c.add(new b(t9.c.custom_sound_leica_advanced_v2, "leica_advanced"));
            }
            f10227c.add(new b(t9.c.custom_sound_old_v2, "old"));
            f10227c.add(new b(t9.c.custom_sound_art_v2, "art"));
            f10227c.add(new b(t9.c.custom_sound_default_v2, "default"));
            f10227c.add(new b(t9.c.custom_sound_modern_v2, "modern"));
        }
        return f10227c;
    }

    public static int c() {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        int I10 = c3593b.e.I();
        if (!c3593b.e.c3() && I10 > 4) {
            I10 -= 4;
        }
        if (I10 < 0 || I10 >= ((ArrayList) b()).size()) {
            return 0;
        }
        return I10;
    }
}
