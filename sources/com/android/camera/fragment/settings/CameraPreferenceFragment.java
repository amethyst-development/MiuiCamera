package com.android.camera.fragment.settings;

import A.C0535a3;
import A.N2;
import A.RunnableC0532a0;
import N3.c;
import Tb.j;
import Xb.p;
import Z.a;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.preference.CheckBoxPreference;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroup;
import com.android.camera.R;
import com.android.camera.data.data.h;
import com.android.camera.data.data.o;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.ui.PreviewListPreference;
import com.android.camera.ui.ValuePreference;
import com.google.android.material.search.k;
import com.xiaomi.camera.upgrade.fragment.UpdateDialogFragment;
import com.xiaomi.microfilm.vlog.vv.s;
import dc.RunnableC2236a;
import defpackage.C0479;
import defpackage.C0491;
import io.reactivex.disposables.Disposable;
import j6.C2802g;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import kotlin.jvm.internal.l;
import miuix.appcompat.app.AlertDialog;
import u2.f;
import u2.g;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class CameraPreferenceFragment extends BasePreferenceFragment implements c {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final ArrayList<String> f14574c0 = new ArrayList<>(Arrays.asList("pref_custom_shutter_button", "custom_shutter_sound_key", "pref_custom_watermark_time", "pref_watermark_punch_in_location_key", "pref_watermark_greeting_key", "pref_watermark_custom_text_key"));

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public AlertDialog f14575a0 = null;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public AlertDialog f14576b0;

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment
    public void Fh(PreferenceGroup preferenceGroup, SharedPreferences sharedPreferences) {
        if (preferenceGroup == null) {
            return;
        }
        int preferenceCount = preferenceGroup.getPreferenceCount();
        for (int i10 = 0; i10 < preferenceCount; i10++) {
            Preference preference = preferenceGroup.getPreference(i10);
            if (preference instanceof PreviewListPreference) {
                PreviewListPreference previewListPreference = (PreviewListPreference) preference;
                previewListPreference.setValue(BasePreferenceFragment.We(previewListPreference, sharedPreferences));
                preference.setPersistent(false);
            } else if (preference instanceof CheckBoxPreference) {
                CheckBoxPreference checkBoxPreference = (CheckBoxPreference) preference;
                ti(checkBoxPreference, checkBoxPreference.getKey(), checkBoxPreference.isChecked(), sharedPreferences);
            } else if (preference instanceof ValuePreference) {
                ui((ValuePreference) preference);
            } else if (preference instanceof PreferenceGroup) {
                Fh((PreferenceGroup) preference, sharedPreferences);
            } else {
                Log.v("CameraPreferenceFragment", "no need update preference for " + preference.getKey());
            }
        }
    }

    @Override // N3.c
    public void T(String str) {
        if (this.f14575a0 != null) {
            return;
        }
        if (C2802g.d()) {
            this.f14575a0 = p.b(getActivity(), null, getActivity().getString("pref_earphone_key".equals(str) ? R.string.f45 : R.string.frc), getActivity().getString(R.string.frp), new RunnableC0532a0(this, 28), null, null, getActivity().getString(R.string.ffo), new k(this, 18));
        } else {
            this.f14575a0 = p.b(getContext(), null, getString("pref_earphone_key".equals(str) ? R.string.f47 : R.string.fre), getString(R.string.frn), new RunnableC2236a(this, 8), null, null, getString(R.string.ffo), new s(this, 9));
        }
        this.f14575a0.setCanceledOnTouchOutside(false);
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment
    public final void ah(PreferenceGroup preferenceGroup, Preference.OnPreferenceChangeListener onPreferenceChangeListener) {
        int preferenceCount = preferenceGroup.getPreferenceCount();
        for (int i10 = 0; i10 < preferenceCount; i10++) {
            Preference preference = preferenceGroup.getPreference(i10);
            if (preference instanceof PreferenceGroup) {
                ah((PreferenceGroup) preference, onPreferenceChangeListener);
            } else {
                preference.setOnPreferenceChangeListener(onPreferenceChangeListener);
            }
            if (preference instanceof ValuePreference) {
                preference.setOnPreferenceClickListener(this);
            }
        }
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment
    public int mf() {
        return R.string.gb8;
    }

    public final void mi() {
        ((CheckBoxPreference) this.f14557w.findPreference("pref_camera_recordlocation_key")).setChecked(false);
        o.F0(false);
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment, miuix.preference.PreferenceFragment, androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        C0535a3.G(getContext());
        super.onCreate(bundle);
        if (C2802g.d()) {
            getActivity().setShowWhenLocked(true);
        }
        Intent intent = getActivity().getIntent();
        if (intent != null) {
            this.f14553V = intent.getBooleanExtra("is_need_highlight", false);
            this.f14554W = intent.getStringExtra("highlight_preference_key");
        }
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment, androidx.preference.Preference.OnPreferenceChangeListener
    public boolean onPreferenceChange(Preference preference, Object obj) {
        super.onPreferenceChange(preference, obj);
        return true;
    }

    public boolean onPreferenceClick(Preference preference) {
        String key = preference.getKey();
        if (TextUtils.isEmpty(key)) {
            return true;
        }
        LogU.i("CameraPreferenceFragment", "onPreferenceClick: key=" + key);
        return si(key);
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.f14553V) {
            tb(this.f14554W);
        }
    }

    @Override // miuix.preference.PreferenceFragment, androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        ri();
        Disposable disposable = j.f8534a;
        if (disposable != null) {
            disposable.dispose();
        }
        UpdateDialogFragment updateDialogFragment = j.b;
        if (updateDialogFragment != null) {
            LinkedList<UpdateDialogFragment.a> linkedList = updateDialogFragment.b;
            if (linkedList.size() > 0) {
                linkedList.clear();
            }
            updateDialogFragment.Ma();
        }
    }

    public void ri() {
        AlertDialog alertDialog = this.f14575a0;
        if (alertDialog != null) {
            alertDialog.dismiss();
            this.f14575a0 = null;
        }
    }

    public boolean si(String str) {
        return false;
    }

    public void ti(CheckBoxPreference checkBoxPreference, String str, boolean z4, SharedPreferences sharedPreferences) {
        if ("pref_camera_movie_solid_key".equals(str)) {
            String strD = h.D(this.f14558x.f28672a);
            boolean z7 = true;
            if ("pref_cinemaster_mode_movie_solid_key".equals(h.D(this.f14558x.f28672a))) {
                boolean z10 = C3593b.f29847h;
                C0491 c0491 = C3593b.C0436b.f29857a.e;
                c0491.getClass();
                z7 = true ^ (c0491 instanceof C0479);
            }
            checkBoxPreference.setChecked(a.f().g(strD, z7));
        } else {
            checkBoxPreference.setChecked(sharedPreferences.getBoolean(str, z4));
        }
        checkBoxPreference.setPersistent(false);
    }

    public void ui(ValuePreference valuePreference) {
        String key = valuePreference.getKey();
        Log.d("CameraPreferenceFragment", N2.g("updateValuePreference: key is ", key), new Object[0]);
        if (f14574c0.contains(key)) {
            return;
        }
        g gVarA = f.a(key);
        String str = gVarA.e;
        String entryValue = h.L(key, str);
        l.f(entryValue, "entryValue");
        String[] strArr = gVarA.f28674c;
        int iK = Xe.k.K(strArr, entryValue);
        String[] strArr2 = gVarA.b;
        valuePreference.setText(iK != -1 ? strArr2[iK] : strArr2[Xe.k.K(strArr, str)]);
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment
    public void wc() {
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment
    public void yh() {
        ah(this.f14557w, this);
    }
}
