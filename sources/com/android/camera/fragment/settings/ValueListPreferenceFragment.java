package com.android.camera.fragment.settings;

import A3.C0739x;
import N9.f;
import V3.Z;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.preference.Preference;
import androidx.preference.PreferenceCategory;
import androidx.preference.PreferenceScreen;
import com.android.camera.R;
import com.android.camera.log.Log;
import f0.C2288A;
import java.util.Objects;
import miuix.preference.SingleChoicePreferenceCategory;
import u2.g;
import u2.h;

/* JADX INFO: loaded from: classes2.dex */
public class ValueListPreferenceFragment extends BasePreferenceFragment {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final /* synthetic */ int f14584d0 = 0;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public g f14585a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public SingleChoicePreferenceCategory f14586b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public PreferenceCategory f14587c0;

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment
    public final int mf() {
        Log.d("ValueListPreferenceFragment", "getFragmentTitle, title id is " + this.f14585a0.f28676g, new Object[0]);
        return this.f14585a0.f28676g;
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        Z.impl().ifPresent(new C2288A(8));
    }

    @Override // androidx.preference.Preference.OnPreferenceClickListener
    public final boolean onPreferenceClick(@NonNull Preference preference) {
        Zh(this.f14586b0.d, this.f14585a0.f28673a);
        h hVar = this.f14585a0.f28678i;
        if (hVar != null) {
            hVar.a((SingleChoicePreferenceCategory) preference);
        }
        String key = preference.getKey();
        key.getClass();
        if (!key.equals("pref_camera_image_format_key")) {
            return true;
        }
        f.i(27, Boolean.valueOf(TextUtils.equals(getString(R.string.ge3), this.f14586b0.d)), Long.valueOf(System.currentTimeMillis()));
        return true;
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (this.f14586b0 == null) {
            return;
        }
        String str = this.f14585a0.f28673a;
        Log.d("ValueListPreferenceFragment", "onResume: ".concat(str), new Object[0]);
        switch (str) {
            case "pref_camera_handle_wheel":
            case "pref_camera_handle_button":
            case "pref_camera_handle_ring":
            case "pref_camera_handle_snap":
            case "pref_camera_handle_zoom":
                Z.impl().ifPresent(new C0739x(this, 26));
                break;
        }
        g gVar = this.f14585a0;
        String strL = com.android.camera.data.data.h.L(gVar.f28673a, gVar.e);
        int i10 = 0;
        while (true) {
            g gVar2 = this.f14585a0;
            if (i10 >= gVar2.b.length) {
                if (gVar2.d != null) {
                    for (int i11 = 0; i11 < this.f14585a0.d.length; i11++) {
                        Preference preference = this.f14586b0.getPreference(i11);
                        String str2 = this.f14585a0.d[i11];
                        if (!TextUtils.isEmpty(str2)) {
                            preference.setSummary(str2);
                        }
                    }
                }
                if (this.f14585a0.f28677h == null || this.f14587c0.findPreference("pref_value_list_tips_key") != null) {
                    return;
                }
                sc(this.f14587c0, this.f14557w, "pref_value_list_tips_key", this.f14585a0.f28677h);
                return;
            }
            Preference preference2 = this.f14586b0.getPreference(i10);
            preference2.setKey("pref_camera_image_format_key_" + this.f14585a0.f28674c[i10]);
            preference2.setPersistent(false);
            if (this.f14585a0.f28674c[i10].equals(strL)) {
                this.f14586b0.i(preference2);
            }
            i10++;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void setArguments(@Nullable Bundle bundle) {
        super.setArguments(bundle);
        String string = bundle.getString("value_list_data");
        Objects.requireNonNull(string);
        this.f14585a0 = u2.f.a(string);
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment
    public final void wc() {
        PreferenceScreen preferenceScreen = this.f14557w;
        g gVar = this.f14585a0;
        this.f14586b0 = Td(preferenceScreen, gVar.f28673a, gVar.b, gVar.f28674c, gVar.f28675f);
        this.f14587c0 = Fb(-1, "pref_value_list_tips_category_key");
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment
    public final void yh() {
        ah(this.f14557w, this);
        SingleChoicePreferenceCategory singleChoicePreferenceCategory = this.f14586b0;
        if (singleChoicePreferenceCategory != null) {
            singleChoicePreferenceCategory.setOnPreferenceClickListener(this);
        }
    }
}
