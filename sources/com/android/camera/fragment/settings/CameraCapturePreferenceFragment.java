package com.android.camera.fragment.settings;

import A.H1;
import A.M;
import Ag.c;
import G4.a;
import N9.f;
import P5.C0996g;
import P5.C0998h;
import Xb.p;
import android.content.Context;
import android.content.Intent;
import android.hardware.camera2.CameraCharacteristics;
import android.text.TextUtils;
import android.util.Range;
import androidx.preference.CheckBoxPreference;
import androidx.preference.Preference;
import androidx.preference.PreferenceCategory;
import b0.F;
import com.android.camera.R;
import com.android.camera.data.data.h;
import com.android.camera.data.data.j;
import com.android.camera.data.data.o;
import com.android.camera.fragment.settings.capture.CaptureMethodFragment;
import com.android.camera.fragment.settings.capture.ProParamOfCaptureFragment;
import com.android.camera.fragment.settings.capture.SelfieSettingFragment;
import com.android.camera.fragment.settings.capture.SmartGuideFragment;
import com.android.camera.fragment.settings.common.AutoFallbackFragment;
import com.android.camera.fragment.watermark.wmSettingV2.WmGalleryFragment;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.module.P;
import com.android.camera.ui.ValuePreference;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import d6.C2215h;
import d6.J;
import d6.K;
import defpackage.C0491;
import j6.C2802g;
import java.util.ArrayList;
import kotlin.jvm.internal.l;
import miuix.appcompat.app.AlertDialog;
import n9.C3012E;
import s4.d;
import w2.C3580a;
import w7.C3593b;
import w7.C3594c;
import za.e;

/* JADX INFO: loaded from: classes2.dex */
public class CameraCapturePreferenceFragment extends CameraPreferenceFragment {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final /* synthetic */ int f14562f0 = 0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public AlertDialog f14563d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public e f14564e0;

    @Override // com.android.camera.fragment.settings.CameraPreferenceFragment, com.android.camera.fragment.settings.BasePreferenceFragment, androidx.preference.Preference.OnPreferenceChangeListener
    public final boolean onPreferenceChange(Preference preference, Object obj) {
        e eVar;
        String key = preference.getKey();
        if (TextUtils.isEmpty(key)) {
            return true;
        }
        LogU.i("CameraPreferenceFragment", "onPreferenceChange: key=" + key + ", newValue=" + obj);
        key.getClass();
        switch (key) {
            case "pref_scan_qrcode_key":
                if (Boolean.TRUE.equals(obj) && (eVar = this.f14564e0) != null) {
                    eVar.a();
                    break;
                }
                break;
            case "pref_camera_edge_wide_ldc_key":
                a.b(obj, "attr_wide_ldc");
                break;
            case "pref_camera_track_focus_key_capture":
                f.i(24, obj, Long.valueOf(System.currentTimeMillis()));
                break;
        }
        super.onPreferenceChange(preference, obj);
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.android.camera.fragment.settings.CameraPreferenceFragment
    public final boolean si(String str) {
        int i10;
        i10 = 3;
        str.getClass();
        switch (str) {
            case "pref_pro_params_of_capture_key":
                sf(PreferenceExtraActivity.class, ProParamOfCaptureFragment.class.getName());
                return true;
            case "pref_camera_main_back_default_focal":
            case "pref_camera_image_format_key":
            case "pref_metering_weight":
            case "pref_camera_jpegquality_key":
                Af(str);
                return true;
            case "pref_tips_guide":
                sf(PreferenceExtraActivity.class, SmartGuideFragment.class.getName());
                return true;
            case "pref_street_shot":
                a.b("on", "attr_snap_enable");
                if (C2802g.d()) {
                    AlertDialog alertDialogB = p.b(getActivity(), null, getActivity().getString(R.string.fni), getActivity().getString(R.string.frp), new d(this, i10), null, null, getActivity().getString(R.string.ffo), new H1(this, 24));
                    this.f14563d0 = alertDialogB;
                    alertDialogB.setCanceledOnTouchOutside(false);
                } else {
                    this.f14555Y = true;
                    Intent intent = new Intent();
                    intent.setAction("android.intent.action.MAIN");
                    intent.setClassName("com.android.settings", "com.android.settings.SubSettings");
                    intent.putExtra(":settings:show_fragment", "com.android.settings.AodAndLockScreenSettings");
                    intent.putExtra(":settings:fragment_args_key", "volume_down_launch_camera_or_take_photo");
                    intent.putExtra(":android:no_headers", true);
                    intent.putExtra(":settings:show_fragment_title", getString(R.string.gbc));
                    startActivity(intent);
                }
                return true;
            case "pref_camera_watermark_type_key":
                Log.d("CameraPreferenceFragment", "cameraSetting->startActivity->go to WmGalleryFragment", new Object[0]);
                sf(PreferenceExtraActivity.class, WmGalleryFragment.class.getName());
                return false;
            case "pref_capture_method":
                sf(PreferenceExtraActivity.class, CaptureMethodFragment.class.getName());
                return true;
            case "pref_photo_selfie_setting":
                sf(PreferenceExtraActivity.class, SelfieSettingFragment.class.getName());
                return true;
            case "pref_camera_auto_fallback":
                sf(PreferenceExtraActivity.class, AutoFallbackFragment.class.getName());
                return true;
            default:
                return false;
        }
    }

    @Override // com.android.camera.fragment.settings.CameraPreferenceFragment
    public final void ui(ValuePreference valuePreference) {
        if (!valuePreference.getKey().equals("pref_camera_watermark_type_key")) {
            super.ui(valuePreference);
            return;
        }
        Log.d("CameraPreferenceFragment", "updateValuePreference: key is " + valuePreference.getKey(), new Object[0]);
        C3012E c3012e = C3012E.f26691a;
        valuePreference.setText(C3012E.f() ? getString(R.string.gct) : getString(R.string.gcs));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v29, resolved type: int */
    /* JADX DEBUG: Multi-variable search result rejected for r3v84, resolved type: int */
    /* JADX DEBUG: Multi-variable search result rejected for r3v85, resolved type: int */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v28, types: [boolean, int] */
    @Override // com.android.camera.fragment.settings.CameraPreferenceFragment, com.android.camera.fragment.settings.BasePreferenceFragment
    public final void wc() {
        boolean z4;
        boolean zL;
        boolean z7;
        PreferenceCategory preferenceCategoryFb = Fb(-1, "category_photo_setting");
        this.f14557w.addPreference(preferenceCategoryFb);
        if (Z.a.f().O()) {
            ie(preferenceCategoryFb, "pref_camera_watermark_type_key", R.string.gi0);
        }
        ArrayList arrayListA = C3580a.a(this.f14558x);
        boolean zX3 = false;
        if (arrayListA.size() > 1) {
            Zc(preferenceCategoryFb, "pref_tips_guide", R.string.g5a, -1);
        } else if (arrayListA.size() == 1) {
            arrayListA.forEach(new P(3, this, preferenceCategoryFb));
            if (this.f14564e0 == null) {
                this.f14564e0 = new e((CheckBoxPreference) this.f14557w.findPreference("pref_scan_qrcode_key"));
            }
            CheckBoxPreference checkBoxPreference = this.f14564e0.f30674a;
            Context context = checkBoxPreference.getContext();
            l.e(context, "getContext(...)");
            if (!c.x(context, "com.xiaomi.scanner") && (!C3594c.f29867m || !C2802g.c())) {
                checkBoxPreference.setChecked(false);
            }
        }
        u2.e eVar = this.f14558x;
        eVar.getClass();
        C0996g c0996gO = F3.f.T().O(0);
        if (C0998h.q1(c0996gO)) {
            int i10 = eVar.f28672a;
            o.F(i10);
            h.A0(i10);
            String strH = j.h(i10);
            if (strH.equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE) || strH.equals("101")) {
            }
            if (C3594c.f29863i) {
                if (h.W(i10)) {
                    if (c0996gO.f7342n2 == null) {
                        J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f21086p0;
                        if (c0996gO.B0(j10.b())) {
                            if (((Integer) K.g(c0996gO.d, j10, K.f20871a)) != null) {
                                c0996gO.f7342n2 = new Range<>(Float.valueOf((r5.intValue() & 255) / 10.0f), Float.valueOf(((r5.intValue() >> 8) & 255) / 10.0f));
                            } else {
                                Log.d("CameraCapabilities", "getSupportAiShutterRange support is null", new Object[0]);
                                c0996gO.f7342n2 = null;
                            }
                        } else {
                            Log.d("CameraCapabilities", "XIAOMI_AISHUTTER_SUPPORTED_RANGE not defined", new Object[0]);
                            c0996gO.f7342n2 = null;
                        }
                    }
                    Range<Float> range = c0996gO.f7342n2;
                    float fJ = h.J(i10);
                    if (range != null) {
                        range.contains(Float.valueOf(fJ));
                    }
                } else {
                    h.J(i10);
                }
            }
            F f10 = (F) Z.a.a().v(F.class);
            if (!f10.isEmpty() && F.k(f10.getComponentValue(i10)) == 1) {
                h.k0(i10);
            }
            z4 = true;
        } else {
            z4 = false;
        }
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.e.W0() == 0 && z4) {
            ac(preferenceCategoryFb, "pref_camera_ai_shutter_key", false, R.string.ga_, R.string.ga9);
        }
        if (c3593b.d1(163) || c3593b.d1(171)) {
            ie(preferenceCategoryFb, "pref_camera_main_back_default_focal", R.string.fs6);
        }
        u2.e eVar2 = this.f14558x;
        eVar2.getClass();
        boolean z10 = C3593b.f29847h;
        C0491 c0491 = c3593b.e;
        if (c0491.b()) {
            int i11 = eVar2.f28672a;
            if (!h.y0(i11)) {
                if (h.h0() || c0491.J3()) {
                    if (Z.a.f().O() && (i11 == 163 || (c3593b.J0() && i11 == 175))) {
                        zL = j.L();
                        z7 = true;
                    }
                }
                zL = false;
                z7 = zL;
            }
            zL = true;
            z7 = zL;
        } else {
            zL = false;
            z7 = zL;
        }
        Log.i("SettingUiState", M.f("funcName:pref_camera_image_format_key  isNeed:", "  isMutexEnable:", z7, zL), new Object[0]);
        if (z7) {
            ie(preferenceCategoryFb, "pref_camera_image_format_key", R.string.ga4);
        }
        u2.e eVar3 = this.f14558x;
        eVar3.getClass();
        int i12 = eVar3.f28672a;
        if (!h.y0(i12) && i12 != 185 && i12 != 186 && i12 != 210) {
        }
        ie(preferenceCategoryFb, "pref_camera_jpegquality_key", R.string.g_p);
        if (C0998h.O1(F3.f.T().P()) && Z.a.f().O()) {
            ie(preferenceCategoryFb, "pref_metering_weight", R.string.fkl);
        }
        this.f14558x.getClass();
        ?? D52 = c3593b.e.d5();
        this.f14558x.getClass();
        int i13 = D52;
        if (C0998h.i2(F3.f.T().P())) {
            i13 = D52 + 1;
        }
        this.f14558x.getClass();
        int i14 = i13;
        if (C0998h.n2(F3.f.T().P())) {
            i14 = i13 + 1;
        }
        this.f14558x.getClass();
        int i15 = i14;
        if (u2.e.d()) {
            i15 = i14 + 1;
        }
        if (i15 > 1) {
            Zc(preferenceCategoryFb, "pref_photo_selfie_setting", R.string.glj, -1);
        } else {
            this.f14558x.getClass();
            if (c3593b.e.d5()) {
                Zb(preferenceCategoryFb, "pref_front_mirror_boolean_key", true, R.string.gdv);
            }
            this.f14558x.getClass();
            if (C0998h.i2(F3.f.T().P())) {
                ac(preferenceCategoryFb, "pref_beautify_makeup_male_switch", true, R.string.g5h, R.string.g5g);
            }
            this.f14558x.getClass();
            if (C0998h.n2(F3.f.T().P())) {
                ac(preferenceCategoryFb, "pref_beautify_nevus_wipe_switch", false, R.string.g5j, R.string.g5i);
            }
            this.f14558x.getClass();
            if (u2.e.d()) {
                ac(preferenceCategoryFb, "pref_ai_aperture_key", true, R.string.g59, R.string.g58);
            }
        }
        Zc(preferenceCategoryFb, "pref_capture_method", R.string.gb_, -1);
        this.f14558x.getClass();
        if (C0998h.V2(F3.f.T().O(F3.f.T().x()))) {
            ac(preferenceCategoryFb, "pref_camera_track_focus_key_capture", false, R.string.gbs, (c0491.I6() && c3593b.M0()) ? R.string.gda : R.string.gdb);
        }
        this.f14558x.getClass();
        boolean zS3 = C0998h.S3(F3.f.T().U());
        this.f14558x.getClass();
        boolean zU3 = C0998h.U3(F3.f.T().U());
        if (zS3 && zU3) {
            Zc(preferenceCategoryFb, "pref_camera_auto_fallback", R.string.gll, -1);
        } else if (zS3) {
            ac(preferenceCategoryFb, "pref_camera_near_range_fallback_key", true, R.string.gln, R.string.glm);
        } else if (zU3) {
            ac(preferenceCategoryFb, "pref_camera_tele_fallback_for_capture_key", Z.a.f().g("pref_camera_tele_fallback_key", true), R.string.glp, R.string.glo);
        }
        u2.e eVar4 = this.f14558x;
        eVar4.getClass();
        int i16 = eVar4.f28672a;
        if (h.y0(i16) || i16 != 186) {
        }
        if (!c0491.W1()) {
            if ((!(C3593b.f29850k == 2) || h.c1(i16)) && (C3593b.u() || c3593b.a1() || h.c1(i16))) {
                zX3 = eVar4.b ? c0491.x3() : c0491.H4();
            }
        }
        if (zX3) {
            ac(preferenceCategoryFb, "pref_camera_ultra_wide_ldc_key", true, R.string.g6u, R.string.g6s);
        } else {
            this.f14558x.getClass();
            if (C0998h.L1(F3.f.T().Y())) {
                ac(preferenceCategoryFb, "pref_camera_edge_wide_ldc_key", false, R.string.g6t, R.string.g6s);
            }
        }
        if (c0491.I6()) {
            Zc(preferenceCategoryFb, "pref_pro_params_of_capture_key", R.string.gf3, -1);
        }
        if (preferenceCategoryFb.getPreferenceCount() == 0) {
            this.f14557w.removePreference(preferenceCategoryFb);
        }
        PreferenceCategory preferenceCategoryFb2 = Fb(-1, "category_street_shot_setting");
        this.f14557w.addPreference(preferenceCategoryFb2);
        this.f14558x.getClass();
        c3593b.W();
        if (preferenceCategoryFb2.getPreferenceCount() == 0) {
            this.f14557w.removePreference(preferenceCategoryFb2);
        }
    }

    @Override // com.android.camera.fragment.settings.CameraPreferenceFragment, com.android.camera.fragment.settings.BasePreferenceFragment
    public final void yh() {
        super.yh();
        ValuePreference valuePreference = (ValuePreference) this.f14557w.findPreference("pref_camera_watermark_type_key");
        if (valuePreference != null) {
            valuePreference.setOnPreferenceClickListener(this);
        }
        Preference preferenceFindPreference = this.f14557w.findPreference("pref_tips_guide");
        if (preferenceFindPreference != null) {
            preferenceFindPreference.setOnPreferenceClickListener(this);
        }
        Preference preferenceFindPreference2 = this.f14557w.findPreference("pref_photo_selfie_setting");
        if (preferenceFindPreference2 != null) {
            preferenceFindPreference2.setOnPreferenceClickListener(this);
        }
        Preference preferenceFindPreference3 = this.f14557w.findPreference("pref_capture_method");
        if (preferenceFindPreference3 != null) {
            preferenceFindPreference3.setOnPreferenceClickListener(this);
        }
        Preference preferenceFindPreference4 = this.f14557w.findPreference("pref_street_shot");
        if (preferenceFindPreference4 != null) {
            preferenceFindPreference4.setOnPreferenceClickListener(this);
        }
        Preference preferenceFindPreference5 = this.f14557w.findPreference("pref_camera_auto_fallback");
        if (preferenceFindPreference5 != null) {
            preferenceFindPreference5.setOnPreferenceClickListener(this);
        }
        Preference preferenceFindPreference6 = this.f14557w.findPreference("pref_pro_params_of_capture_key");
        if (preferenceFindPreference6 != null) {
            preferenceFindPreference6.setOnPreferenceClickListener(this);
        }
    }
}
