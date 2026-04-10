package u2;

import A.K3;
import P5.C0996g;
import P5.C0998h;
import b0.b1;
import c0.C1409a;
import c0.C1411c;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import d6.C2215h;
import java.util.ArrayList;
import java.util.Optional;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f28672a;
    public boolean b;

    public static int b(String str) {
        C0996g c0996gY;
        ArrayList arrayList;
        int i10;
        c0996gY = F3.f.T().Y();
        arrayList = null;
        i10 = 30;
        switch (str) {
            case "pref_true_colour_video_mode_setting_key":
            case "pref_true_colour_video_mode_menu_key":
            case "pref_true_colour_pro_video_mode_menu_key":
                if (c0996gY != null) {
                    arrayList = new ArrayList();
                    if (c0996gY.B0(C2215h.f21033f4.b())) {
                        Integer[] numArrJ = c0996gY.j();
                        if (numArrJ.length % 3 != 0) {
                            Log.e("CameraCapabilities", "getSupportVideoHdrQualities: support.length % 3 != 0", new Object[0]);
                        } else {
                            for (int i11 = 0; i11 < numArrJ.length; i11 += 3) {
                                if (numArrJ[i11].intValue() == 3) {
                                    arrayList.add(Integer.valueOf(b1.g(numArrJ[i11 + 1].intValue(), numArrJ[i11 + 2].intValue())));
                                }
                            }
                        }
                    } else {
                        Log.w("CameraCapabilities", "getSupportVideoHdrQualities: AVAILABLE_CONFIGURATIONS is not defined", new Object[0]);
                    }
                }
                i10 = 60;
                break;
            case "pref_camera_video_cclock":
                if (c0996gY != null) {
                    if (c0996gY.f7377r6 == null) {
                        c0996gY.f7377r6 = c0996gY.G0(C2215h.f21117u2);
                    }
                    arrayList = c0996gY.f7377r6;
                    break;
                }
                break;
            case "pref_ai_audio_focus":
            case "pref_camera_track_focus_key_video":
                if (c0996gY != null) {
                    if (c0996gY.f7083D3 == null) {
                        c0996gY.f7083D3 = c0996gY.G0(C2215h.f21050i4);
                    }
                    arrayList = c0996gY.f7083D3;
                    break;
                }
                break;
            default:
                Log.e("PreferenceSettings", "getMaxSupportQuality: Invalid preferece: ".concat(str), new Object[0]);
                break;
        }
        return ((Integer) Optional.ofNullable(arrayList).flatMap(new d(0)).orElse(Integer.valueOf(i10 | 2048))).intValue();
    }

    public static boolean d() {
        return C0998h.o1(F3.f.T().O(F3.f.T().m()));
    }

    public static boolean e() {
        C0996g c0996gP = F3.f.T().P();
        if (c0996gP == null) {
            c0996gP = F3.f.T().O(F3.f.T().x());
        }
        if (C0998h.W1(c0996gP) || !C0998h.b1(c0996gP)) {
            return false;
        }
        return (!C0998h.a1(c0996gP) || C0998h.c1(c0996gP)) && C3593b.C0436b.f29857a.e.C4();
    }

    public static void f(String str) {
        if (str.equals("shutter")) {
            Z.a.f().q("pref_camera_volume_function_shutter_category_key", str);
            Z.a.f().q("pref_camera_volume_function_not_shutter_category_key", "mutex");
        } else {
            Z.a.f().q("pref_camera_volume_function_not_shutter_category_key", str);
            Z.a.f().q("pref_camera_volume_function_shutter_category_key", "mutex");
        }
    }

    @JacocoIgnore(ignore = false, key = "isVideoHdr10OrPlusModeSupported", type = 2)
    public final K3 a() {
        K3 k32 = new K3();
        if (Z.a.f().M() || this.f28672a == 0) {
            k32.b = true;
        }
        C1409a c1409a = (C1409a) Z.a.a().v(C1409a.class);
        if (c1409a.b && !((!c1409a.n(1) && !c1409a.n(2)) || c1409a.f11603f || c1409a.f11602c)) {
            return k32;
        }
        int i10 = 0;
        if (!C0998h.E3(F3.f.T().O(F3.f.T().a0() ? F3.f.T().m() : F3.f.T().x()))) {
            k32.f92a = false;
            return k32;
        }
        synchronized (c1409a) {
            int i11 = 0;
            while (true) {
                if (i11 >= c1409a.d.size()) {
                    break;
                }
                int iKeyAt = c1409a.d.keyAt(i11);
                if (!c1409a.m(iKeyAt) && c1409a.d.valueAt(i11)) {
                    i10 = iKeyAt;
                    break;
                }
                i11++;
            }
        }
        if (i10 == 0 || c1409a.m(i10)) {
            k32.b = true;
        }
        return k32;
    }

    @JacocoIgnore(ignore = false, key = "isTrueColourVideoSupported", type = 0)
    public final K3 c() {
        boolean z4;
        K3 k32 = new K3();
        boolean z7 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (!c3593b.e.h5()) {
            k32.f92a = false;
            return k32;
        }
        c3593b.Q();
        if (Z.a.f().M() || this.f28672a == 0) {
            k32.b = true;
        }
        C1411c c1411c = (C1411c) Z.a.a().v(C1411c.class);
        if (c1411c.f11606a && c1411c.e && !c1411c.d && !c1411c.f11607c) {
            return k32;
        }
        synchronized (c1411c) {
            z4 = (!c1411c.e || c1411c.d || c1411c.f11607c) ? true : c1411c.f11608f;
        }
        if (z4) {
            k32.b = true;
        }
        return k32;
    }
}
