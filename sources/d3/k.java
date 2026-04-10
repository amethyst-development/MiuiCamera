package d3;

import P5.C0998h;
import android.os.SystemProperties;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import defpackage.C0491;
import e0.q;
import java.util.ArrayList;
import s0.C3290b;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f20656a = SystemProperties.getInt("camera.debug.skip_open_guide_state", -1);

    public static ArrayList a() {
        ArrayList arrayList = new ArrayList(4);
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.e.getClass();
        C0491 c0491 = c3593b.e;
        if (c0491.c3()) {
            arrayList.add(new j(R.drawable.desc_guide_animation_cvtype_image, R.string.f4z, R.string.f50));
        }
        if (c0491.a5()) {
            arrayList.add(new j(R.drawable.desc_guide_new_change_image, R.string.f51, R.string.f53));
        } else {
            arrayList.add(new j(R.drawable.desc_guide_new_change_image, R.string.f51, R.string.f52));
        }
        c3593b.W();
        if (!c3593b.D1() || c0491.x2()) {
            if (c0491.I6() && c0491.x2()) {
                arrayList.add(new j(c0491.c3() ? R.drawable.desc_tab_pro_photo_image : R.drawable.desc_tab_pro_photo_no_cv_image, R.string.ffi, R.string.f58));
            }
            if (c0491.A1() && c0491.x2()) {
                arrayList.add(new j(R.drawable.desc_tab_pro_rec_image, R.string.f56, R.string.f57));
            }
        } else {
            arrayList.add(new j(c0491.c3() ? R.drawable.desc_tab_pro_video_image : R.drawable.desc_tab_pro_video_no_cv_image, R.string.ffh, R.string.f59));
        }
        if (C0998h.z2(F3.f.T().P()) && !C3290b.Z()) {
            arrayList.add(new j(R.drawable.desc_guide_simple_image, R.string.f55, R.string.f54));
        }
        return arrayList;
    }

    public static int b() {
        return Z.a.f().i("pref_camera_global_guide_shown_key", -1);
    }

    @JacocoForceIgnore
    public static boolean c() {
        if (C3290b.U()) {
            return false;
        }
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (!c3593b.e.n2()) {
            return false;
        }
        c3593b.e.getClass();
        return b() < 0;
    }

    public static boolean d() {
        return Z.a.f().i("pref_camera_global_guide_shown_key", -1) == 2;
    }

    public static void e() {
        q qVarF = Z.a.f();
        qVarF.f();
        qVarF.o(0, "pref_camera_global_guide_shown_key");
        qVarF.b();
    }
}
