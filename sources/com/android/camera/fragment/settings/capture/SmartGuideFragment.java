package com.android.camera.fragment.settings.capture;

import A.S;
import Ag.c;
import Ib.g;
import Ib.i;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.preference.CheckBoxPreference;
import androidx.preference.Preference;
import androidx.preference.PreferenceCategory;
import com.android.camera.R;
import com.android.camera.data.data.o;
import com.android.camera.fragment.settings.BasePreferenceFragment;
import com.android.camera.log.Log;
import j6.C2802g;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.l;
import n9.C3012E;
import w2.C3580a;
import w7.C3593b;
import w7.C3594c;
import za.e;

/* JADX INFO: loaded from: classes2.dex */
public class SmartGuideFragment extends BasePreferenceFragment {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final /* synthetic */ int f14596b0 = 0;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public e f14597a0;

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment
    public final int mf() {
        return R.string.g5a;
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment, androidx.preference.Preference.OnPreferenceChangeListener
    public final boolean onPreferenceChange(Preference preference, Object obj) {
        e eVar;
        String key = preference.getKey();
        Log.d("SmartGuideFragment", "onPreferenceChange: key=" + key + ", newValue=" + obj, new Object[0]);
        key.getClass();
        switch (key) {
            case "pref_scan_qrcode_key":
                if (Boolean.TRUE.equals(obj) && (eVar = this.f14597a0) != null) {
                    eVar.a();
                    break;
                }
                break;
            case "pref_camera_crop_preferred_key":
                Boolean bool = Boolean.TRUE;
                if (bool.equals(obj)) {
                    boolean z4 = C3593b.f29847h;
                    if (C3593b.C0436b.f29857a.J0()) {
                        Zh(requireContext().getString(R.string.ge2), "pref_camera_image_format_key");
                    }
                }
                if (bool.equals(obj)) {
                    C3012E c3012e = C3012E.f26691a;
                    C3012E.b(false);
                    break;
                }
                break;
            case "pref_camera_ocr_enabled":
                i iVar = new i();
                iVar.f3746a = "key_common";
                g gVar = new g();
                gVar.f3742a = new LinkedHashMap();
                gVar.b = new LinkedHashMap();
                gVar.e = new LinkedHashMap();
                iVar.b = gVar;
                iVar.c("attr_ocr", "attr_feature_name");
                iVar.c(Boolean.valueOf(o.S()), "attr_value");
                S.l(iVar, "attr_trigger_mode", "click", "attr_menu_place", "setting");
                break;
        }
        Zh(obj, preference.getKey());
        return true;
    }

    @Override // androidx.preference.Preference.OnPreferenceClickListener
    public final boolean onPreferenceClick(@NonNull Preference preference) {
        return false;
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        int preferenceCount = this.f14557w.getPreferenceCount();
        for (int i10 = 0; i10 < preferenceCount; i10++) {
            this.f14557w.getPreference(i10).setOnPreferenceClickListener(this);
        }
        if (this.f14597a0 == null) {
            this.f14597a0 = new e((CheckBoxPreference) this.f14557w.findPreference("pref_scan_qrcode_key"));
        }
        CheckBoxPreference checkBoxPreference = this.f14597a0.f30674a;
        Context context = checkBoxPreference.getContext();
        l.e(context, "getContext(...)");
        if (c.x(context, "com.xiaomi.scanner")) {
            return;
        }
        if (C3594c.f29867m && C2802g.c()) {
            return;
        }
        checkBoxPreference.setChecked(false);
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment
    public final void wc() {
        PreferenceCategory preferenceCategoryFb = Fb(-1, "category_smart_guide");
        this.f14557w.addPreference(preferenceCategoryFb);
        C3580a.a(this.f14558x).forEach(new com.android.camera2.compat.theme.custom.mm.cinemaster.l(5, this, preferenceCategoryFb));
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment
    public final void yh() {
        ah(this.f14557w, this);
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment
    public final void zh() {
    }
}
