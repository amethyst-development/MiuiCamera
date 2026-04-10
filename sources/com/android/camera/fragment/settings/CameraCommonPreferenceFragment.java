package com.android.camera.fragment.settings;

import A.C0594m2;
import A.C0644w3;
import A.I3;
import A.b4;
import A3.B2;
import A3.s2;
import H2.g;
import L2.k;
import N3.d;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.preference.CheckBoxPreference;
import androidx.preference.Preference;
import androidx.preference.PreferenceCategory;
import androidx.view.result.ActivityResultLauncher;
import androidx.view.result.contract.ActivityResultContracts;
import b3.C1345e;
import com.android.camera.ModeEditorActivity;
import com.android.camera.R;
import com.android.camera.data.data.o;
import com.android.camera.data.observeable.VMFeature;
import com.android.camera.fragment.settings.common.MoreModeFragment;
import com.android.camera.fragment.settings.common.OtherSettingFragments;
import com.android.camera.fragment.settings.common.ReferenceFragment;
import com.android.camera.fragment.settings.common.RetainCameraStatusFragment;
import com.android.camera.fragment.settings.common.TintColorFragment;
import com.android.camera.fragment.settings.common.VolumeFunctionFragment;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.shutterstyle.CustomShutterActivity;
import com.android.camera.storage.PriorityStorageBroadcastReceiver;
import com.android.camera.ui.ValuePreference;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.videocast.VideoCastService;
import defpackage.C0491;
import e0.q;
import i1.f;
import j6.C2796a;
import j6.C2802g;
import java.util.ArrayList;
import java.util.Iterator;
import l4.C;
import miuix.appcompat.app.AlertDialog;
import n9.C3009B;
import n9.C3012E;
import pb.b;
import s0.C3294f;
import u2.c;
import u2.e;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class CameraCommonPreferenceFragment extends CameraPreferenceFragment {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final /* synthetic */ int f14565i0 = 0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public a f14566d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public ValuePreference f14567e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public Preference f14568f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public AlertDialog f14569g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final ActivityResultLauncher<Intent> f14570h0 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new k(this, 13));

    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            Preference preferenceFindPreference;
            if ("com.xiaomi.camera.videocast.action.SERVICE_STATE_CHANGED".equals(intent == null ? null : intent.getAction()) && (preferenceFindPreference = CameraCommonPreferenceFragment.this.findPreference("pref_video_cast")) != null && CheckBoxPreference.class.isAssignableFrom(preferenceFindPreference.getClass())) {
                ((CheckBoxPreference) preferenceFindPreference).setChecked(VideoCastService.d(context));
            }
        }
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        if (this.f14566d0 != null) {
            getContext().unregisterReceiver(this.f14566d0);
            this.f14566d0 = null;
        }
    }

    @Override // com.android.camera.fragment.settings.CameraPreferenceFragment, com.android.camera.fragment.settings.BasePreferenceFragment, androidx.preference.Preference.OnPreferenceChangeListener
    public final boolean onPreferenceChange(Preference preference, Object obj) {
        String key = preference.getKey();
        if (TextUtils.isEmpty(key)) {
            return true;
        }
        LogU.i("CameraPreferenceFragment", "onPreferenceChange: key=" + key + ", newValue=" + obj);
        key.getClass();
        switch (key) {
            case "pref_video_cast":
                if (Boolean.TRUE.equals(obj)) {
                    if (b.d(getContext()) && b.b()) {
                        Context context = getContext();
                        String str = VideoCastService.f18592l;
                        Intent intent = new Intent(context, (Class<?>) VideoCastService.class);
                        intent.setAction("com.xiaomi.camera.videocast.action.START_ADVERTISING");
                        intent.putExtra("args", (Bundle) null);
                        context.startForegroundService(intent);
                    } else if (this.f14569g0 == null) {
                        AlertDialog.a aVar = new AlertDialog.a(getActivity());
                        aVar.H(R.string.gus);
                        aVar.n(C3594c.f29867m ? R.string.g27 : R.string.g28);
                        aVar.B(R.string.ffs, new u2.a());
                        aVar.w(new u2.b());
                        aVar.x(new c(this));
                        this.f14569g0 = aVar.L();
                    }
                    break;
                } else {
                    Context context2 = getContext();
                    String str2 = VideoCastService.f18592l;
                    Intent intent2 = new Intent(context2, (Class<?>) VideoCastService.class);
                    intent2.setAction("com.xiaomi.camera.videocast.action.STOP_ADVERTISING");
                    intent2.putExtra("args", (Bundle) null);
                    context2.startForegroundService(intent2);
                    break;
                }
                break;
            case "pref_priority_storage":
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i10 = PriorityStorageBroadcastReceiver.f15887a;
                Application application = Global.getApplication();
                application.getPackageManager().setComponentEnabledSetting(new ComponentName(application, (Class<?>) PriorityStorageBroadcastReceiver.class), zBooleanValue ? 1 : 2, 1);
                return true;
            case "pref_camera_recordlocation_key":
                Log.d("CameraPreferenceFragment", C0594m2.e(obj, "onPreferenceChange: KEY_RECORD_LOCATION "), new Object[0]);
                if (!((Boolean) obj).booleanValue()) {
                    q qVarF = Z.a.f();
                    qVarF.f();
                    qVarF.m("pref_cv_watermark_location", false);
                    qVarF.m("pref_leica100_watermark_location", false);
                    qVarF.b();
                    g gVar = g.c.f3288a;
                    ArrayList<String> arrayList = gVar.e;
                    if (arrayList != null) {
                        arrayList.clear();
                        gVar.e = null;
                    }
                    Iterator it = ((ArrayList) C3012E.f26691a.h()).iterator();
                    while (it.hasNext()) {
                        Iterator it2 = ((C3009B) it.next()).b.iterator();
                        while (it2.hasNext()) {
                            C1345e.a((com.xiaomi.cam.watermark.b) it2.next(), false);
                        }
                    }
                    break;
                } else {
                    if (!d.c()) {
                        FragmentActivity activity = getActivity();
                        if (activity == null || !C2802g.d()) {
                            N3.a aVarRf = rf();
                            if (aVarRf != null) {
                                d.m(aVarRf.G6(this), this);
                            }
                        } else {
                            this.f14555Y = true;
                            C2802g.b(activity).subscribe(new Qc.q(this, 10), new S1.c(1));
                            activity.setShowWhenLocked(false);
                        }
                        super.onPreferenceChange(preference, obj);
                        return false;
                    }
                    if (!q3.b.j().b) {
                        I3.a(requireActivity(), new f(this, 8));
                        return false;
                    }
                }
                break;
        }
        super.onPreferenceChange(preference, obj);
        return true;
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment, androidx.fragment.app.Fragment, N3.b
    public final void onRequestPermissionsResult(int i10, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i10, strArr, iArr);
        Log.d("CameraPreferenceFragment", C0644w3.i("onRequestPermissionsResult: requestCode = ", i10), new Object[0]);
        if (i10 == 101) {
            if (!d.i(strArr, iArr)) {
                if (d.o(getActivity(), i10)) {
                    LogU.i("CameraPreferenceFragment", "onRequestPermissionsResult: is location denied");
                    return;
                } else {
                    T("pref_camera_recordlocation_key");
                    return;
                }
            }
            LogU.i("CameraPreferenceFragment", "onRequestPermissionsResult: is location granted = true");
            if (!q3.b.j().b) {
                I3.a(requireActivity(), new B2(this, 26));
                return;
            }
            Preference preference = this.f14568f0;
            if (preference != null) {
                ((CheckBoxPreference) preference).setChecked(true);
                o.F0(true);
            }
        }
    }

    @Override // com.android.camera.fragment.settings.CameraPreferenceFragment, com.android.camera.fragment.settings.BasePreferenceFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (dc.b.a() && this.f14566d0 == null) {
            this.f14566d0 = new a();
            getContext().registerReceiver(this.f14566d0, new IntentFilter("com.xiaomi.camera.videocast.action.SERVICE_STATE_CHANGED"), C2796a.d());
        }
        CheckBoxPreference checkBoxPreference = (CheckBoxPreference) findPreference("pref_camerasound_key");
        if (checkBoxPreference != null) {
            checkBoxPreference.setChecked(Z.a.f().g("pref_camerasound_key", true));
        }
        ValuePreference valuePreference = this.f14567e0;
        if (valuePreference != null) {
            valuePreference.setText(Global.getContext().getString(((Y.b) ((ArrayList) Y.b.b()).get(Y.b.a())).f10228a));
        }
        vi((CheckBoxPreference) this.f14568f0);
        if (this.f14553V) {
            tb(this.f14554W);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.android.camera.fragment.settings.CameraPreferenceFragment
    public final boolean si(String str) {
        str.getClass();
        switch (str) {
            case "pref_custom_feature_layout":
                if (((VMFeature) Z.a.d().a(VMFeature.class)).inDownloadingOrWaiting()) {
                    b4.c(getContext(), R.string.fh1, false);
                    return false;
                }
                sf(ModeEditorActivity.class, null);
                G4.a.b(null, "attr_edit_mode_setting");
                return false;
            case "pref_custom_more_mode":
                sf(PreferenceExtraActivity.class, MoreModeFragment.class.getName());
                G4.a.b(null, "attr_more_mode");
                return false;
            case "pref_retain_camera_status_key":
                sf(PreferenceExtraActivity.class, RetainCameraStatusFragment.class.getName());
                return true;
            case "pref_camera_volume_function_key":
                sf(PreferenceExtraActivity.class, VolumeFunctionFragment.class.getName());
                G4.a.b("enter", "attr_volume_camera_fuction");
                return false;
            case "pref_tint_color":
                sf(PreferenceExtraActivity.class, TintColorFragment.class.getName());
                G4.a.b("enter", "attr_color");
                return false;
            case "pref_camera_referenceline_function_key":
                sf(PreferenceExtraActivity.class, ReferenceFragment.class.getName());
                G4.a.b("enter", "attr_reference_line");
                return false;
            case "pref_camera_smart_fov_key":
                G4.a.b(null, "attr_auto_cut");
                return true;
            case "pref_custom_shutter_button":
                sf(CustomShutterActivity.class, null);
                return false;
            case "pref_other_setting":
                sf(PreferenceExtraActivity.class, OtherSettingFragments.class.getName());
                return true;
            case "custom_shutter_sound_key":
                sf(PreferenceExtraActivity.class, FragmentCustomShutterSound.class.getName());
                G4.a.b("enter", "attr_edit_sound");
                return false;
            default:
                return false;
        }
    }

    @Override // com.android.camera.fragment.settings.CameraPreferenceFragment
    public final void ti(CheckBoxPreference checkBoxPreference, String str, boolean z4, SharedPreferences sharedPreferences) {
        super.ti(checkBoxPreference, str, z4, sharedPreferences);
        if ("pref_camera_recordlocation_key".equals(str)) {
            vi(checkBoxPreference);
        }
        if ("pref_video_cast".equals(str)) {
            checkBoxPreference.setChecked(VideoCastService.d(getContext()));
        }
    }

    public final void vi(CheckBoxPreference checkBoxPreference) {
        if (checkBoxPreference == null || this.f14556u == null) {
            return;
        }
        if (!q3.b.j().b) {
            checkBoxPreference.setChecked(false);
            return;
        }
        if (!d.c()) {
            checkBoxPreference.setChecked(false);
            o.F0(false);
        } else if (!Z.a.f().e("pref_camera_recordlocation_key") || Z.a.f().g("pref_camera_recordlocation_key", false)) {
            checkBoxPreference.setChecked(true);
            o.F0(true);
        }
    }

    @Override // com.android.camera.fragment.settings.CameraPreferenceFragment, com.android.camera.fragment.settings.BasePreferenceFragment
    public final void wc() {
        PreferenceCategory preferenceCategoryFb = Fb(-1, "category_common_setting_group1");
        this.f14557w.addPreference(preferenceCategoryFb);
        Zc(preferenceCategoryFb, "pref_camera_referenceline_function_key", R.string.gb0, -1);
        e eVar = this.f14558x;
        eVar.getClass();
        if (!Z.a.f().M()) {
            boolean z4 = eVar.b;
        }
        boolean z7 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        boolean zP2 = c3593b.e.P2();
        C0491 c0491 = c3593b.e;
        if (zP2) {
            if (c0491.u1()) {
                ac(preferenceCategoryFb, "pref_camera_auto_hibernation_key_v2", true, R.string.g61, R.string.g62).setSummary(String.format(getString(R.string.g62), 3));
            } else {
                ac(preferenceCategoryFb, "pref_camera_auto_hibernation_key", false, R.string.g5y, R.string.g60).setSummary(String.format(getString(c3593b.N1() ? R.string.g5z : R.string.fox), 3));
            }
        }
        Zc(preferenceCategoryFb, "pref_retain_camera_status_key", R.string.gff, R.string.gfe);
        PreferenceCategory preferenceCategoryFb2 = Fb(-1, "category_customization");
        this.f14557w.addPreference(preferenceCategoryFb2);
        this.f14558x.getClass();
        if (Z.a.f().O() && c0491.n2()) {
            Zc(preferenceCategoryFb2, "pref_custom_feature_layout", R.string.gdd, -1);
            if (!C3294f.z()) {
                Zc(preferenceCategoryFb2, "pref_custom_more_mode", R.string.gej, -1);
            }
        }
        if (MiThemeCompat.getImpl().getOperationCommon().supportCustomThemeColor()) {
            Zc(preferenceCategoryFb2, "pref_tint_color", R.string.gbm, -1);
        }
        ie(preferenceCategoryFb2, "custom_shutter_sound_key", R.string.gdg);
        if (!c3593b.y()) {
            ac(preferenceCategoryFb2, "pref_camerasound_key", true, R.string.gba, s2.p() ? R.string.gde : -1);
        }
        this.f14558x.getClass();
        Zc(preferenceCategoryFb2, "pref_camera_volume_function_key", R.string.gcg, -1);
        PreferenceCategory preferenceCategoryFb3 = Fb(-1, "category_common_setting_group2");
        this.f14557w.addPreference(preferenceCategoryFb3);
        c3593b.H();
        Zb(preferenceCategoryFb3, "pref_camera_recordlocation_key", false, R.string.gav);
        if (dc.b.a()) {
            ac(preferenceCategoryFb3, "pref_video_cast", false, R.string.ggh, R.string.ggg);
        }
        if (C.l()) {
            Zb(preferenceCategoryFb3, "pref_priority_storage", getResources().getBoolean(R.bool.b75), R.string.get);
        }
        Zc(preferenceCategoryFb3, "pref_other_setting", R.string.ges, -1);
        if (preferenceCategoryFb3.getPreferenceCount() == 0) {
            this.f14557w.removePreference(preferenceCategoryFb3);
        }
    }

    @Override // com.android.camera.fragment.settings.CameraPreferenceFragment, com.android.camera.fragment.settings.BasePreferenceFragment
    public final void yh() {
        super.yh();
        Preference preferenceFindPreference = this.f14557w.findPreference("pref_camera_referenceline_function_key");
        if (preferenceFindPreference != null) {
            preferenceFindPreference.setOnPreferenceClickListener(this);
        }
        Preference preferenceFindPreference2 = findPreference("pref_custom_feature_layout");
        if (preferenceFindPreference2 != null) {
            preferenceFindPreference2.setOnPreferenceClickListener(this);
        }
        Preference preferenceFindPreference3 = findPreference("pref_custom_more_mode");
        if (preferenceFindPreference3 != null) {
            preferenceFindPreference3.setOnPreferenceClickListener(this);
        }
        Preference preferenceFindPreference4 = findPreference("pref_tint_color");
        if (preferenceFindPreference4 != null) {
            preferenceFindPreference4.setOnPreferenceClickListener(this);
        }
        ValuePreference valuePreference = (ValuePreference) findPreference("custom_shutter_sound_key");
        this.f14567e0 = valuePreference;
        if (valuePreference != null) {
            valuePreference.setOnPreferenceClickListener(this);
            this.f14567e0.setText(Global.getContext().getString(((Y.b) ((ArrayList) Y.b.b()).get(Y.b.a())).f10228a));
        }
        Preference preferenceFindPreference5 = this.f14557w.findPreference("pref_camera_volume_function_key");
        if (preferenceFindPreference5 != null) {
            preferenceFindPreference5.setOnPreferenceClickListener(this);
        }
        Preference preferenceFindPreference6 = findPreference("pref_custom_shutter_button");
        if (preferenceFindPreference6 != null) {
            preferenceFindPreference6.setOnPreferenceClickListener(this);
        }
        Preference preferenceFindPreference7 = this.f14557w.findPreference("pref_retain_camera_status_key");
        if (preferenceFindPreference7 != null) {
            preferenceFindPreference7.setOnPreferenceClickListener(this);
        }
        Preference preferenceFindPreference8 = this.f14557w.findPreference("pref_other_setting");
        if (preferenceFindPreference8 != null) {
            preferenceFindPreference8.setOnPreferenceClickListener(this);
        }
        Preference preferenceFindPreference9 = this.f14557w.findPreference("pref_camera_recordlocation_key");
        this.f14568f0 = preferenceFindPreference9;
        if (preferenceFindPreference9 != null) {
            preferenceFindPreference9.setOnPreferenceChangeListener(this);
        }
        Preference preferenceFindPreference10 = this.f14557w.findPreference("pref_priority_storage");
        if (preferenceFindPreference10 != null) {
            preferenceFindPreference10.setOnPreferenceChangeListener(this);
        }
    }
}
