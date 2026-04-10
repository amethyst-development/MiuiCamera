package com.android.camera.fragment.settings;

import A.C0576j;
import Ec.a;
import V3.Z;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.preference.CheckBoxPreference;
import androidx.preference.Preference;
import androidx.preference.PreferenceCategory;
import androidx.preference.PreferenceGroup;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.android.camera.ui.ValuePreference;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.xiaomi.camera.basic.Global;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class CameraHandleFragment extends CameraPreferenceFragment {
    @Override // com.android.camera.fragment.settings.CameraPreferenceFragment, com.android.camera.fragment.settings.BasePreferenceFragment
    public final void Fh(PreferenceGroup preferenceGroup, SharedPreferences sharedPreferences) {
        int preferenceCount = preferenceGroup == null ? 0 : preferenceGroup.getPreferenceCount();
        for (int i10 = 0; i10 < preferenceCount; i10++) {
            Preference preference = preferenceGroup.getPreference(i10);
            if (preference instanceof CheckBoxPreference) {
                CheckBoxPreference checkBoxPreference = (CheckBoxPreference) preference;
                checkBoxPreference.setChecked(sharedPreferences.getBoolean(checkBoxPreference.getKey(), checkBoxPreference.isChecked()));
                preference.setPersistent(false);
            } else if (preference instanceof PreferenceGroup) {
                Fh((PreferenceGroup) preference, sharedPreferences);
            } else if (preference instanceof ValuePreference) {
                ui((ValuePreference) preference);
            } else {
                Log.v("CameraHandleFragment", "no need update preference for " + preference.getKey());
            }
        }
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment
    public final void Zh(Object obj, String str) {
        super.Zh(obj, str);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.E();
    }

    @Override // com.android.camera.fragment.settings.CameraPreferenceFragment, com.android.camera.fragment.settings.BasePreferenceFragment
    public final int mf() {
        return R.string.gsr;
    }

    @Override // com.android.camera.fragment.settings.CameraPreferenceFragment, com.android.camera.fragment.settings.BasePreferenceFragment, miuix.preference.PreferenceFragment, androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Intent intent = getActivity().getIntent();
        if (intent != null) {
            this.f14553V = intent.getBooleanExtra("is_need_highlight", false);
            this.f14554W = intent.getStringExtra("highlight_preference_key");
        }
        super.onCreate(bundle);
    }

    @Override // com.android.camera.fragment.settings.CameraPreferenceFragment, com.android.camera.fragment.settings.BasePreferenceFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (this.f14553V) {
            tb(this.f14554W);
        }
    }

    @Override // com.android.camera.fragment.settings.CameraPreferenceFragment
    public final boolean si(String str) {
        str.getClass();
        switch (str) {
            case "pref_camera_handle_wheel":
            case "pref_camera_handle_button":
            case "pref_camera_handle_ring":
            case "pref_camera_handle_snap":
            case "pref_camera_handle_zoom":
                Af(str);
                return true;
            default:
                return false;
        }
    }

    @Override // com.android.camera.fragment.settings.CameraPreferenceFragment, com.android.camera.fragment.settings.BasePreferenceFragment
    public final void wc() {
        String str;
        boolean zBooleanValue;
        Log.d("CameraHandleFragment", "addCurrentPreferences: ", new Object[0]);
        boolean zSupportHandleRing = MiThemeCompat.getImpl().getOperationCommon().supportHandleRing();
        if (zSupportHandleRing) {
            sc(Fb(-1, "pref_value_list_tips_category_key"), this.f14557w, "pref_value_list_tips_key", Global.getContext().getString(R.string.g9f));
        }
        PreferenceCategory preferenceCategoryFb = Fb(-1, "pref_camera_handle");
        preferenceCategoryFb.setSingleLineTitle(false);
        this.f14557w.addPreference(preferenceCategoryFb);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.D();
        ie(preferenceCategoryFb, "pref_camera_handle_snap", R.string.f5k);
        if (Z.impl().isPresent()) {
            zBooleanValue = ((Boolean) Z.impl().map(new C0576j(27)).orElse(Boolean.FALSE)).booleanValue();
        } else {
            try {
                str = (String) a.d(a.f(Class.forName("miui.util.IMiCharge"), "getInstance", null, new Object[0]), "getTypeCCommonInfo", new Class[]{String.class}, "getHandleColor");
                Log.d("CameraHandleFragment", "getMiChargeValue: methodName: getTypeCCommonInfo, nodeName: getHandleColor, value: " + str, new Object[0]);
            } catch (ClassNotFoundException e) {
                Log.w("CameraHandleFragment", "getMiChargeValue: " + e, new Object[0]);
                str = "";
            }
            zBooleanValue = (str == null || str.isEmpty()) ? false : true;
        }
        if (zBooleanValue) {
            ie(preferenceCategoryFb, "pref_camera_handle_zoom", R.string.g9d);
            ie(preferenceCategoryFb, "pref_camera_handle_wheel", R.string.g9c);
        }
        ie(preferenceCategoryFb, "pref_camera_handle_button", R.string.g9b);
        if (!zSupportHandleRing) {
            PreferenceCategory preferenceCategoryFb2 = Fb(-1, "pref_camera_handle_desc");
            this.f14557w.addPreference(preferenceCategoryFb2);
            sc(preferenceCategoryFb2, this.f14557w, "pref_camera_handle_tips", getString(zBooleanValue ? R.string.g9e : R.string.ge_));
        } else {
            sc(Fb(-1, "pref_value_list_tips_category_key"), this.f14557w, "pref_value_list_tips_key", Global.getContext().getString(R.string.g9g));
            PreferenceCategory preferenceCategoryFb3 = Fb(-1, "pref_camera_handle_ring");
            preferenceCategoryFb3.setSingleLineTitle(false);
            this.f14557w.addPreference(preferenceCategoryFb3);
            ie(preferenceCategoryFb3, "pref_camera_handle_ring", R.string.g9g);
        }
    }

    @Override // com.android.camera.fragment.settings.CameraPreferenceFragment, com.android.camera.fragment.settings.BasePreferenceFragment
    public final void yh() {
        ah(this.f14557w, this);
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment
    public final void zh() {
    }
}
