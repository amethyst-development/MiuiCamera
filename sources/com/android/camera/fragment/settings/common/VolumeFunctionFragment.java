package com.android.camera.fragment.settings.common;

import G4.a;
import androidx.annotation.NonNull;
import androidx.preference.Preference;
import androidx.preference.PreferenceCategory;
import com.android.camera.R;
import com.android.camera.data.data.o;
import com.android.camera.fragment.settings.BasePreferenceFragment;
import com.android.camera.ui.PreviewListPreference;
import miuix.preference.SingleChoicePreference;
import miuix.preference.SingleChoicePreferenceCategory;
import u2.e;

/* JADX INFO: loaded from: classes2.dex */
public class VolumeFunctionFragment extends BasePreferenceFragment {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final CharSequence[] f14605c0 = {"timer", "zoom", "volume"};

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final CharSequence[] f14606d0 = {"shutter_burst", "shutter_record"};

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public PreferenceCategory f14607a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public SingleChoicePreferenceCategory f14608b0;

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment
    public final int mf() {
        return R.string.gcg;
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment, androidx.preference.Preference.OnPreferenceChangeListener
    public final boolean onPreferenceChange(Preference preference, Object obj) {
        String key = preference.getKey();
        SingleChoicePreference singleChoicePreference = (SingleChoicePreference) this.f14607a0.getPreference(0);
        if (key.equals("pref_camera_volume_function_shutter_category_shutter_key") && singleChoicePreference.isChecked()) {
            return false;
        }
        Zh(obj, preference.getKey());
        return true;
    }

    @Override // androidx.preference.Preference.OnPreferenceClickListener
    public final boolean onPreferenceClick(@NonNull Preference preference) {
        String key = preference.getKey();
        PreviewListPreference previewListPreference = (PreviewListPreference) this.f14607a0.findPreference("pref_camera_volume_function_shutter_category_long_press_key");
        if (key.equals("pref_camera_volume_function_shutter_category_shutter_key")) {
            this.f14558x.getClass();
            e.f("shutter");
            this.f14608b0.i(null);
            if (previewListPreference != null) {
                previewListPreference.setVisible(true);
                a.b(previewListPreference.f26232h, "attr_volume_camera_fuction");
            }
        } else if (key.equals("pref_camera_volume_function_not_shutter_category_key")) {
            e eVar = this.f14558x;
            String str = this.f14608b0.d;
            eVar.getClass();
            e.f(str);
            ((SingleChoicePreference) this.f14607a0.getPreference(0)).setChecked(false);
            if (previewListPreference != null && previewListPreference.isVisible()) {
                previewListPreference.setVisible(false);
            }
            a.b(this.f14608b0.d, "attr_volume_camera_fuction");
        }
        return true;
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        PreferenceCategory preferenceCategory = this.f14607a0;
        if (preferenceCategory == null || this.f14608b0 == null) {
            return;
        }
        SingleChoicePreference singleChoicePreference = (SingleChoicePreference) preferenceCategory.getPreference(0);
        this.f14558x.getClass();
        singleChoicePreference.setChecked("shutter".equals(o.y(false)));
        int[] iArr = {R.string.gcf, R.string.gch, -1};
        for (int i10 = 0; i10 < 3; i10++) {
            Preference preference = this.f14608b0.getPreference(i10);
            StringBuilder sb2 = new StringBuilder("pref_camera_volume_function_not_shutter_category_key_");
            CharSequence[] charSequenceArr = f14605c0;
            sb2.append((Object) charSequenceArr[i10]);
            preference.setKey(sb2.toString());
            preference.setPersistent(false);
            this.f14558x.getClass();
            if (charSequenceArr[i10].equals(o.y(false))) {
                this.f14608b0.i(preference);
            }
            int i11 = iArr[i10];
            if (i11 != -1) {
                preference.setSummary(i11);
            }
        }
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment
    public final void wc() {
        Preference preferenceFindPreference;
        PreferenceCategory preferenceCategoryFb = Fb(-1, "pref_camera_volume_function_shutter_category_key");
        this.f14607a0 = preferenceCategoryFb;
        this.f14557w.addPreference(preferenceCategoryFb);
        PreferenceCategory preferenceCategory = this.f14607a0;
        SingleChoicePreference singleChoicePreference = new SingleChoicePreference(requireActivity(), null);
        singleChoicePreference.setKey("pref_camera_volume_function_shutter_category_shutter_key");
        singleChoicePreference.setTitle(R.string.gc5);
        singleChoicePreference.setPersistent(false);
        preferenceCategory.addPreference(singleChoicePreference);
        Gd(this.f14607a0, "pref_camera_volume_function_shutter_category_long_press_key", getString(R.string.gca), R.string.gc2, R.string.gce, new CharSequence[]{getString(R.string.gc3), getString(R.string.gc4, 15)}, f14606d0);
        this.f14558x.getClass();
        if (!o.y(false).equals("shutter") && (preferenceFindPreference = this.f14607a0.findPreference("pref_camera_volume_function_shutter_category_long_press_key")) != null) {
            preferenceFindPreference.setVisible(false);
        }
        this.f14608b0 = Td(this.f14557w, "pref_camera_volume_function_not_shutter_category_key", new CharSequence[]{getString(R.string.gc6, 2), getString(R.string.gc8), getString(R.string.gc7)}, f14605c0, false);
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment
    public final void yh() {
        ah(this.f14557w, this);
        PreferenceCategory preferenceCategory = this.f14607a0;
        if (preferenceCategory != null) {
            preferenceCategory.setOnPreferenceClickListener(this);
            ((SingleChoicePreference) this.f14607a0.getPreference(0)).setOnPreferenceClickListener(this);
        }
        SingleChoicePreferenceCategory singleChoicePreferenceCategory = this.f14608b0;
        if (singleChoicePreferenceCategory != null) {
            singleChoicePreferenceCategory.setOnPreferenceClickListener(this);
        }
    }
}
