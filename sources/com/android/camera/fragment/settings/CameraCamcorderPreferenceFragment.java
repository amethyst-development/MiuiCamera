package com.android.camera.fragment.settings;

import A.M;
import E2.q;
import Ib.g;
import Ib.i;
import N3.d;
import N9.f;
import P5.C0996g;
import P5.C0998h;
import Z.a;
import android.content.SharedPreferences;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.preference.CheckBoxPreference;
import androidx.preference.Preference;
import androidx.preference.PreferenceCategory;
import b0.C1297f0;
import b0.C1302i;
import b0.b1;
import c0.C1409a;
import c0.C1410b;
import c0.C1411c;
import com.android.camera.R;
import com.android.camera.data.data.c;
import com.android.camera.data.data.h;
import com.android.camera.data.data.j;
import com.android.camera.data.data.o;
import com.android.camera.data.data.v;
import com.android.camera.fragment.settings.camcorder.ProParamsOfCamcorderFragment;
import com.android.camera.fragment.settings.camcorder.SoundSettingFragment;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import defpackage.C0491;
import j4.C2792a;
import j6.C2802g;
import java.util.LinkedHashMap;
import java.util.Locale;
import u2.e;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class CameraCamcorderPreferenceFragment extends CameraPreferenceFragment {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final /* synthetic */ int f14560e0 = 0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public Preference f14561d0;

    @Override // com.android.camera.fragment.settings.CameraPreferenceFragment, com.android.camera.fragment.settings.BasePreferenceFragment, androidx.preference.Preference.OnPreferenceChangeListener
    public final boolean onPreferenceChange(Preference preference, Object obj) {
        String key = preference.getKey();
        if (TextUtils.isEmpty(key)) {
            return true;
        }
        LogU.i("CameraPreferenceFragment", "onPreferenceChange: key=" + key + ", newValue=" + obj);
        key.getClass();
        switch (key) {
            case "pref_true_colour_video_mode_setting_key":
                if (((Boolean) obj).booleanValue()) {
                    vi(key);
                    this.f14558x.getClass();
                    boolean z4 = C3593b.f29847h;
                    C3593b c3593b = C3593b.C0436b.f29857a;
                    c3593b.getClass();
                    if (C2792a.e() ? false : c3593b.b0()) {
                        Zh(Boolean.FALSE, "pref_ai_audio_focus");
                    }
                } else {
                    ((C1411c) a.a().v(C1411c.class)).n(false);
                    ((C1411c) BasePreferenceFragment.ke().v(C1411c.class)).n(false);
                }
                G4.a.b(obj, "attr_video_true_colour");
                return true;
            case "pref_camera_dynamic_frame_rate_key":
                f.i(26, obj, Long.valueOf(System.currentTimeMillis()));
                break;
            case "pref_earphone_key":
                if (((Boolean) obj).booleanValue() && Build.VERSION.SDK_INT >= 32 && !d.a()) {
                    FragmentActivity activity = getActivity();
                    if (activity == null || !C2802g.d()) {
                        N3.a aVarRf = rf();
                        if (aVarRf != null) {
                            d.l(aVarRf.G6(this), this);
                        }
                    } else {
                        this.f14555Y = true;
                        C2802g.b(activity).subscribe(new q(this, 8), new F0.d(2));
                        activity.setShowWhenLocked(false);
                    }
                    super.onPreferenceChange(preference, obj);
                    return false;
                }
                break;
            case "pref_camera_video_cclock":
                if (((Boolean) obj).booleanValue()) {
                    vi(key);
                } else {
                    ((C1302i) a.a().v(C1302i.class)).l(false);
                    ((C1302i) BasePreferenceFragment.ke().v(C1302i.class)).l(false);
                }
                G4.a.b(obj, "attr_cinelook");
                return true;
            case "pref_camera_movie_solid_key":
                a.f().m(h.D(this.f14558x.f28672a), ((Boolean) obj).booleanValue());
                break;
            case "pref_hdr10plus_video_mode_key":
            case "pref_hdr10_video_mode_key":
                if (((Boolean) obj).booleanValue()) {
                    vi(key);
                    this.f14558x.getClass();
                    boolean z7 = C3593b.f29847h;
                    C3593b c3593b2 = C3593b.C0436b.f29857a;
                    c3593b2.getClass();
                    if (C2792a.e() ? false : c3593b2.b0()) {
                        Zh(Boolean.FALSE, "pref_ai_audio_focus");
                    }
                    e0.q qVarF = a.f();
                    qVarF.f();
                    if (c3593b2.e.Z4()) {
                        qVarF.m("pref_camera_peak_video_key", false);
                    }
                    qVarF.m("pref_camera_exposure_feedback_video_key", false);
                    boolean zX1 = C0998h.X1(F3.f.T().Y());
                    if (zX1) {
                        qVarF.m("pref_camera_pro_video_histogram_video_key", false);
                    }
                    if ((c3593b2.E1() || c3593b2.D1()) && zX1) {
                        qVarF.m("pref_camera_pro_video_waveform_graph", false);
                    }
                    qVarF.b();
                } else {
                    ((C1409a) a.a().v(C1409a.class)).r(false);
                    ((C1409a) BasePreferenceFragment.ke().v(C1409a.class)).r(false);
                }
                G4.a.b(obj, key.equals("pref_hdr10plus_video_mode_key") ? "attr_video_hdr10_plus" : "attr_video_hdr10");
                return true;
            case "pref_hlg_video_mode_key":
                if (((Boolean) obj).booleanValue()) {
                    vi(key);
                } else {
                    ((C1410b) a.a().v(C1410b.class)).l(false);
                    ((C1410b) BasePreferenceFragment.ke().v(C1410b.class)).l(false);
                }
                G4.a.b(obj, "attr_video_hlg");
                return true;
            case "pref_camera_track_focus_key_video":
                f.i(25, obj, Long.valueOf(System.currentTimeMillis()));
                if (((Boolean) obj).booleanValue()) {
                    vi(key);
                    return true;
                }
                break;
        }
        super.onPreferenceChange(preference, obj);
        return true;
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment, androidx.fragment.app.Fragment, N3.b
    public final void onRequestPermissionsResult(int i10, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i10, strArr, iArr);
        if (i10 == 103) {
            if (!d.h(strArr, iArr)) {
                if (d.o(getActivity(), i10)) {
                    LogU.i("CameraPreferenceFragment", "onRequestPermissionsResult: is bluetooth denied");
                    return;
                } else {
                    T("pref_earphone_key");
                    return;
                }
            }
            LogU.i("CameraPreferenceFragment", "onRequestPermissionsResult: is bluetooth granted = true");
            Preference preference = this.f14561d0;
            if (preference != null) {
                ((CheckBoxPreference) preference).setChecked(true);
                o.D0(true);
            }
        }
    }

    @Override // com.android.camera.fragment.settings.CameraPreferenceFragment, com.android.camera.fragment.settings.BasePreferenceFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        CheckBoxPreference checkBoxPreference = (CheckBoxPreference) this.f14561d0;
        if (checkBoxPreference != null && this.f14556u != null) {
            checkBoxPreference.setEnabled(true);
            if (!d.a()) {
                checkBoxPreference.setChecked(false);
                o.D0(false);
            } else if (a.f().g("pref_earphone_key", false)) {
                checkBoxPreference.setChecked(true);
            }
        }
        if (this.f14553V) {
            tb(this.f14554W);
        }
    }

    @Override // com.android.camera.fragment.settings.CameraPreferenceFragment
    public final boolean si(String str) {
        str.getClass();
        switch (str) {
            case "pref_pro_params_of_camcorder_key":
                sf(PreferenceExtraActivity.class, ProParamsOfCamcorderFragment.class.getName());
                return true;
            case "pref_sound_setting_key":
                sf(PreferenceExtraActivity.class, SoundSettingFragment.class.getName());
                i iVar = new i();
                iVar.f3746a = "key_common";
                g gVar = new g();
                gVar.f3742a = new LinkedHashMap();
                gVar.b = new LinkedHashMap();
                gVar.e = new LinkedHashMap();
                iVar.b = gVar;
                iVar.c(1, "attr_sound_setting_click");
                iVar.b(new A4.a(1));
                iVar.d();
                return true;
            case "pref_video_encoder_key":
                Af(str);
                return true;
            default:
                return false;
        }
    }

    @Override // com.android.camera.fragment.settings.CameraPreferenceFragment
    public final void ti(CheckBoxPreference checkBoxPreference, String str, boolean z4, SharedPreferences sharedPreferences) {
        super.ti(checkBoxPreference, str, z4, sharedPreferences);
        boolean z7 = true;
        if ("pref_hdr10_video_mode_key".equals(str)) {
            checkBoxPreference.setChecked(((C1409a) a.a().v(C1409a.class)).k(1));
        }
        if ("pref_hdr10plus_video_mode_key".equals(str)) {
            if (!a.a().g("pref_hdr10plus_video_mode_key", false) && !a.a().g("pref_hdr10_video_mode_key", false)) {
                z7 = false;
            }
            checkBoxPreference.setChecked(z7);
        }
        if ("pref_hlg_video_mode_key".equals(str)) {
            checkBoxPreference.setChecked(a.a().g("pref_hlg_video_mode_key", false));
        }
        if ("pref_true_colour_video_mode_setting_key".equals(str)) {
            C1411c c1411c = (C1411c) a.a().v(C1411c.class);
            checkBoxPreference.setChecked(c1411c.getComponentValue(c1411c.b).equals(c.VALUE_ON));
        }
        if ("pref_camera_video_cclock".equals(str)) {
            C1302i c1302i = (C1302i) a.a().v(C1302i.class);
            checkBoxPreference.setChecked(c1302i.getComponentValue(c1302i.f11291f).equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE));
        }
        if ("pref_camera_track_focus_key_video".equals(str)) {
            checkBoxPreference.setChecked(o.l0(162));
        }
    }

    public final void vi(String str) {
        CheckBoxPreference checkBoxPreference;
        boolean zEquals = str.equals("pref_hlg_video_mode_key");
        boolean z4 = str.equals("pref_hdr10_video_mode_key") || str.equals("pref_hdr10plus_video_mode_key");
        boolean zEquals2 = str.equals("pref_true_colour_video_mode_setting_key");
        boolean zEquals3 = str.equals("pref_camera_video_cclock");
        boolean zEquals4 = str.equals("pref_camera_track_focus_key_video");
        ((C1410b) a.a().v(C1410b.class)).l(zEquals);
        ((C1410b) BasePreferenceFragment.ke().v(C1410b.class)).l(zEquals);
        CheckBoxPreference checkBoxPreference2 = (CheckBoxPreference) this.f14557w.findPreference("pref_hlg_video_mode_key");
        if (checkBoxPreference2 != null) {
            checkBoxPreference2.setChecked(zEquals);
        }
        ((C1409a) a.a().v(C1409a.class)).r(z4);
        ((C1409a) BasePreferenceFragment.ke().v(C1409a.class)).r(z4);
        CheckBoxPreference checkBoxPreference3 = (CheckBoxPreference) this.f14557w.findPreference("pref_hdr10plus_video_mode_key");
        if (checkBoxPreference3 != null) {
            checkBoxPreference3.setChecked(z4);
        }
        ((C1411c) a.a().v(C1411c.class)).n(zEquals2);
        ((C1411c) BasePreferenceFragment.ke().v(C1411c.class)).n(zEquals2);
        CheckBoxPreference checkBoxPreference4 = (CheckBoxPreference) this.f14557w.findPreference("pref_true_colour_video_mode_setting_key");
        if (checkBoxPreference4 != null) {
            checkBoxPreference4.setChecked(zEquals2);
        }
        if (!zEquals4) {
            ((C1302i) a.a().v(C1302i.class)).l(zEquals3);
            ((C1302i) BasePreferenceFragment.ke().v(C1302i.class)).l(zEquals3);
            CheckBoxPreference checkBoxPreference5 = (CheckBoxPreference) this.f14557w.findPreference("pref_camera_video_cclock");
            if (checkBoxPreference5 != null) {
                checkBoxPreference5.setChecked(zEquals3);
            }
        }
        if (zEquals3 || (checkBoxPreference = (CheckBoxPreference) this.f14557w.findPreference("pref_camera_track_focus_key_video")) == null) {
            return;
        }
        Zh(Boolean.valueOf(zEquals4), "pref_camera_track_focus_key_video");
        checkBoxPreference.setChecked(zEquals4);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v108, resolved type: int */
    /* JADX DEBUG: Multi-variable search result rejected for r4v109, resolved type: int */
    /* JADX DEBUG: Multi-variable search result rejected for r4v6, resolved type: int */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e2  */
    /* JADX WARN: Type inference failed for: r4v4, types: [boolean, int] */
    @Override // com.android.camera.fragment.settings.CameraPreferenceFragment, com.android.camera.fragment.settings.BasePreferenceFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void wc() {
        boolean z4;
        int i10;
        boolean z7;
        boolean z10;
        PreferenceCategory preferenceCategoryFb = Fb(-1, "category_video_setting");
        this.f14557w.addPreference(preferenceCategoryFb);
        e eVar = this.f14558x;
        eVar.getClass();
        int codecCount = MediaCodecList.getCodecCount();
        int i11 = 0;
        while (true) {
            if (i11 >= codecCount) {
                z4 = false;
                break;
            }
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i11);
            if (codecInfoAt.isEncoder() && codecInfoAt.getName().toLowerCase(Locale.ENGLISH).contains("hevc")) {
                z4 = true;
                break;
            }
            i11++;
        }
        if (z4) {
            C1409a c1409a = (C1409a) a.a().v(C1409a.class);
            if (!c1409a.k(1) && !c1409a.k(2) && !((C1410b) a.a().v(C1410b.class)).i() && !((C1411c) a.a().v(C1411c.class)).j()) {
                j.f0(eVar.f28672a);
            }
        }
        if (z4) {
            ie(preferenceCategoryFb, "pref_video_encoder_key", R.string.ggp);
        }
        this.f14558x.getClass();
        boolean z11 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        ?? D10 = C2792a.d();
        this.f14558x.getClass();
        c3593b.getClass();
        if (!C2792a.e()) {
            if (C2792a.f22940c == null) {
                C2792a.f22940c = Boolean.valueOf("audio_camera_ns_support=true".equals(C2792a.a().getParameters("audio_camera_ns_support")));
            }
            if (!C2792a.f22940c.booleanValue()) {
                this.f14558x.getClass();
                c3593b.getClass();
                if (C2792a.e()) {
                    i10 = D10 + 2;
                } else {
                    i10 = D10;
                    if (D.a.b()) {
                    }
                }
            }
        }
        this.f14558x.getClass();
        c3593b.h0();
        this.f14558x.getClass();
        c3593b.getClass();
        int i12 = i10;
        if (D.a.b()) {
            i12 = i10 + 2;
        }
        if (i12 > 1) {
            this.f14558x.getClass();
            if (c3593b.e.u4()) {
                Zc(preferenceCategoryFb, "pref_sound_setting_key", R.string.gen, -1);
            }
        } else {
            this.f14558x.getClass();
            c3593b.getClass();
            if (C2792a.d()) {
                ac(preferenceCategoryFb, "pref_karaoke_key", false, R.string.ge8, R.string.ge9);
            }
            this.f14558x.getClass();
            c3593b.h0();
        }
        this.f14558x.getClass();
        if (C0998h.V2(F3.f.T().O(F3.f.T().x()))) {
            this.f14558x.getClass();
            int iB = e.b("pref_camera_track_focus_key_video");
            int i13 = (c3593b.E1() && c3593b.M0()) ? R.string.ghu : R.string.ght;
            C0996g c0996gY = F3.f.T().Y();
            if (!C0998h.k3(c0996gY) && C0998h.g3(c0996gY)) {
                i13 = R.string.ghv;
            }
            jc(preferenceCategoryFb, "pref_camera_track_focus_key_video", false, R.string.gbs, getResources().getString(i13, b1.c(iB >> 8), Integer.valueOf(iB & 255)));
        }
        e eVar2 = this.f14558x;
        eVar2.getClass();
        if (a.f().M() || eVar2.f28672a == 0) {
            z7 = false;
        } else {
            C1410b c1410b = (C1410b) a.a().v(C1410b.class);
            if (c1410b.f11604a && c1410b.d && !c1410b.f11605c) {
                boolean z12 = c1410b.b;
            }
            synchronized (c1410b) {
                if (c1410b.d && !c1410b.f11605c) {
                    if (c1410b.b) {
                    }
                }
            }
            if (C0998h.G3(F3.f.T().O(F3.f.T().a0() ? F3.f.T().m() : F3.f.T().x())) && (!c3593b.e.h5() || Wb.f.c("persist.camera.settings.hlg", false))) {
                z7 = true;
            }
        }
        if (z7) {
            ac(preferenceCategoryFb, "pref_hlg_video_mode_key", false, R.string.gvf, R.string.ge0);
        }
        if (this.f14558x.a().f92a) {
            ac(preferenceCategoryFb, "pref_hdr10plus_video_mode_key", false, R.string.gve, c3593b.e.Z4() ? R.string.gdz : R.string.gdy);
        }
        if (this.f14558x.c().f92a) {
            this.f14558x.getClass();
            jc(preferenceCategoryFb, "pref_true_colour_video_mode_setting_key", false, R.string.gg7, getResources().getString(R.string.gdq, Integer.valueOf(e.b("pref_true_colour_video_mode_setting_key") & 255)));
        }
        C0996g c0996gY2 = F3.f.T().Y();
        if (C0998h.s3(c0996gY2) && 10 == C0998h.i0(c0996gY2)) {
            this.f14558x.getClass();
            jc(preferenceCategoryFb, "pref_camera_video_cclock", false, R.string.f7i, getResources().getString(R.string.gdc, Integer.valueOf(e.b("pref_camera_video_cclock") & 255)));
        }
        this.f14558x.getClass();
        if (C0998h.U3(F3.f.T().U())) {
            ac(preferenceCategoryFb, "pref_camera_tele_fallback_for_video_key", a.f().g("pref_camera_tele_fallback_key", true), R.string.glp, R.string.glo);
        }
        if (c3593b.E1() || c3593b.D1()) {
            Zc(preferenceCategoryFb, "pref_pro_params_of_camcorder_key", R.string.gf2, -1);
        }
        this.f14558x.getClass();
        a.f().getClass();
        C0996g c0996gP = F3.f.T().P();
        if (c0996gP == null) {
            c0996gP = F3.f.T().Y();
        }
        if (C0998h.q0(c0996gP) || C0998h.s0(c0996gP)) {
            ac(preferenceCategoryFb, "pref_camera_dynamic_frame_rate_key", true, R.string.g6r, R.string.g6q);
        }
        e eVar3 = this.f14558x;
        eVar3.getClass();
        boolean zM = a.f().M();
        int i14 = eVar3.f28672a;
        if (h.x0(i14)) {
            zM = true;
        }
        if (i14 != 180 && i14 != 164 && i14 != 162 && i14 != 214) {
            zM = true;
        }
        if (!c3593b.e.M4()) {
            z10 = false;
        } else if (h.v0() || h.t0() || h.u0() || h.b1() || j.H() || v.O(i14)) {
            z10 = true;
            zM = true;
        } else {
            String componentValue = ((C1297f0) a.a().v(C1297f0.class)).getComponentValue(i14);
            boolean zEquals = "3001".equals(componentValue);
            boolean zEquals2 = "3001,24".equals(componentValue);
            boolean z13 = j.z(i14);
            if (zEquals || zEquals2 || z13) {
                zM = true;
            }
            z10 = true;
        }
        Log.i("SettingUiState", M.f("funcName:pref_camera_video_tag_key  isNeed:", "  isMutexEnable:", z10, zM), new Object[0]);
        if (z10) {
            ac(preferenceCategoryFb, "pref_camera_video_tag_key", true, R.string.gc0, R.string.gc1);
        }
        e eVar4 = this.f14558x;
        eVar4.getClass();
        C0491 c0491 = c3593b.e;
        if ((!c0491.l3() || c0491.m3() || c0491.n3() || j.f0(eVar4.f28672a)) ? false : true) {
            String string = getString(R.string.ghe);
            String[] stringArray = getResources().getStringArray(R.array.eb);
            String[] stringArray2 = getResources().getStringArray(R.array.ed);
            int[] intArray = getResources().getIntArray(R.array.ec);
            String[] strArr = new String[stringArray.length];
            for (int i15 = 0; i15 < stringArray.length; i15++) {
                if (i15 == 0) {
                    strArr[i15] = String.format(stringArray[i15], Float.valueOf(0.06f));
                } else if (i15 == 1) {
                    strArr[i15] = String.format(stringArray[i15], Float.valueOf(0.12f));
                } else if (i15 != 2) {
                    strArr[i15] = String.format(stringArray[i15], Integer.valueOf(intArray[i15 - 3]));
                } else {
                    strArr[i15] = String.format(stringArray[i15], Float.valueOf(0.3f));
                }
            }
            Gd(preferenceCategoryFb, "pref_video_time_lapse_frame_interval_key", string, R.string.ghs, -1, strArr, stringArray2);
        }
        if (preferenceCategoryFb.getPreferenceCount() == 0) {
            this.f14557w.removePreference(preferenceCategoryFb);
        }
    }

    @Override // com.android.camera.fragment.settings.CameraPreferenceFragment, com.android.camera.fragment.settings.BasePreferenceFragment
    public final void yh() {
        super.yh();
        Preference preferenceFindPreference = this.f14557w.findPreference("pref_sound_setting_key");
        if (preferenceFindPreference != null) {
            preferenceFindPreference.setOnPreferenceClickListener(this);
        }
        Preference preferenceFindPreference2 = this.f14557w.findPreference("pref_earphone_key");
        this.f14561d0 = preferenceFindPreference2;
        if (preferenceFindPreference2 != null) {
            preferenceFindPreference2.setOnPreferenceChangeListener(this);
        }
        Preference preferenceFindPreference3 = this.f14557w.findPreference("pref_pro_params_of_camcorder_key");
        if (preferenceFindPreference3 != null) {
            preferenceFindPreference3.setOnPreferenceClickListener(this);
        }
    }
}
