package w2;

import F3.f;
import P5.C0996g;
import P5.C0998h;
import android.hardware.camera2.CameraCharacteristics;
import com.android.camera.R;
import d6.C2215h;
import d6.J;
import d6.K;
import defpackage.C0491;
import j6.C2801f;
import java.util.ArrayList;
import u2.e;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: renamed from: w2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3580a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29821a;
    public final Boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f29822c;
    public final int d;

    public C3580a(String str, Boolean bool, int i10, int i11) {
        this.f29821a = str;
        this.b = bool;
        this.f29822c = i10;
        this.d = i11;
    }

    public static ArrayList a(e eVar) {
        boolean zBooleanValue;
        ArrayList arrayList = new ArrayList();
        eVar.getClass();
        if (e.e()) {
            arrayList.add(new C3580a("pref_camera_asd_night_key", Boolean.TRUE, R.string.gg5, !C0998h.X0(f.T().P()) ? R.string.gg4 : R.string.gg3));
        }
        if (C0998h.K1(f.T().U())) {
            Boolean bool = Boolean.TRUE;
            C0996g c0996gU = f.T().U();
            if (c0996gU != null) {
                if (c0996gU.f7391t5 == null) {
                    J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f20970S3;
                    if (c0996gU.B0(j10.b())) {
                        Integer num = (Integer) K.g(c0996gU.d, j10, K.f20871a);
                        c0996gU.f7391t5 = Boolean.valueOf((num == null || (num.intValue() & 2) == 0) ? false : true);
                    } else {
                        c0996gU.f7391t5 = Boolean.FALSE;
                    }
                }
                zBooleanValue = c0996gU.f7391t5.booleanValue();
            } else {
                zBooleanValue = false;
            }
            arrayList.add(new C3580a("pref_camera_depth_expand_key", bool, R.string.gdn, zBooleanValue ? R.string.gdm : R.string.gdl));
        }
        if (C0998h.O2(f.T().P())) {
            arrayList.add(new C3580a("pref_camera_super_moon_key", Boolean.TRUE, R.string.fyr, R.string.gg2));
        }
        if (C0998h.I2(f.T().P()) && !D9.a.b()) {
            arrayList.add(new C3580a("pref_camera_sdsr_key", Boolean.valueOf(C2801f.a()), R.string.gfv, R.string.gfu));
        }
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.G0()) {
            arrayList.add(new C3580a("pref_camera_ocr_enabled", Boolean.TRUE, R.string.gsg, R.string.goa));
        }
        if (Z.a.f().O() && c3593b.e.M2() && c3593b.l0() && !c3593b.G0()) {
            arrayList.add(new C3580a("pref_camera_ai_detect_doc", Boolean.TRUE, R.string.gbn, R.string.glk));
        }
        c3593b.e.getClass();
        Boolean bool2 = Boolean.TRUE;
        arrayList.add(new C3580a("pref_scan_qrcode_key", bool2, R.string.gft, R.string.gfs));
        c3593b.I();
        C0491 c0491 = c3593b.e;
        if (c0491.a3()) {
            arrayList.add(new C3580a("pref_camera_crop_preferred_key", bool2, R.string.g6i, R.string.g6h));
        }
        if (c0491.u6()) {
            arrayList.add(new C3580a("pref_camera_lying_tip_switch_key", Boolean.FALSE, R.string.g_v, C3594c.f29859c ? R.string.g2m : c3593b.l0() ? R.string.g_t : R.string.foy));
        }
        return arrayList;
    }
}
