package com.android.camera.fragment.settings.common;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.preference.Preference;
import androidx.preference.PreferenceCategory;
import com.android.camera.R;
import com.android.camera.fragment.settings.BasePreferenceFragment;
import com.android.camera.log.LogU;
import com.android.camera.preferences.ReferenceTypePreference;
import com.xiaomi.camera.basic.Global;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class ReferenceFragment extends BasePreferenceFragment {
    @Override // com.android.camera.fragment.settings.BasePreferenceFragment
    public final int mf() {
        return R.string.gb0;
    }

    @Override // androidx.preference.Preference.OnPreferenceClickListener
    public final boolean onPreferenceClick(@NonNull Preference preference) {
        String key = preference.getKey();
        if (TextUtils.isEmpty(key)) {
            return true;
        }
        LogU.i("ReferenceLineFragment", "onPreferenceClick: key=" + key);
        return false;
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment
    public final void wc() {
        PreferenceCategory preferenceCategoryFb = Fb(-1, "pref_camera_referenceline_function_key");
        this.f14557w.addPreference(preferenceCategoryFb);
        ReferenceTypePreference referenceTypePreference = new ReferenceTypePreference(Global.getApplication(), null);
        referenceTypePreference.setKey("pref_reference_type");
        referenceTypePreference.setPersistent(false);
        preferenceCategoryFb.addPreference(referenceTypePreference);
        Zb(preferenceCategoryFb, "pref_camera_center_mark_key", false, R.string.f7t);
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.A3()) {
            Zb(preferenceCategoryFb, "pref_camera_gradienter_key", false, R.string.g9a);
        }
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment
    public final void yh() {
        ah(this.f14557w, this);
    }
}
