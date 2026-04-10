package com.android.camera.fragment.settings;

import A.N2;
import androidx.annotation.NonNull;
import androidx.preference.Preference;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import miuix.preference.SingleChoicePreferenceCategory;
import u2.f;
import u2.g;
import u2.h;

/* JADX INFO: loaded from: classes2.dex */
public class CameraHandleRingFragment extends CameraPreferenceFragment {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public g f14572d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public SingleChoicePreferenceCategory f14573e0;

    @Override // com.android.camera.fragment.settings.CameraPreferenceFragment, com.android.camera.fragment.settings.BasePreferenceFragment
    public final int mf() {
        return R.string.f6x;
    }

    @Override // com.android.camera.fragment.settings.CameraPreferenceFragment, androidx.preference.Preference.OnPreferenceClickListener
    public final boolean onPreferenceClick(@NonNull Preference preference) {
        Zh(this.f14573e0.d, this.f14572d0.f28673a);
        h hVar = this.f14572d0.f28678i;
        if (hVar == null) {
            return true;
        }
        hVar.a((SingleChoicePreferenceCategory) preference);
        return true;
    }

    @Override // com.android.camera.fragment.settings.CameraPreferenceFragment, com.android.camera.fragment.settings.BasePreferenceFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        g gVar;
        super.onResume();
        if (this.f14573e0 == null || (gVar = this.f14572d0) == null) {
            return;
        }
        Log.d("CameraHandleRingFragment", N2.g("onResume: ", gVar.f28673a), new Object[0]);
        g gVar2 = this.f14572d0;
        String strL = com.android.camera.data.data.h.L(gVar2.f28673a, gVar2.e);
        for (int i10 = 0; i10 < this.f14572d0.b.length; i10++) {
            Preference preference = this.f14573e0.getPreference(i10);
            preference.setKey("pref_camera_handle_ring_" + this.f14572d0.f28674c[i10]);
            if (this.f14572d0.f28674c[i10].equals(strL)) {
                this.f14573e0.i(preference);
            }
        }
    }

    @Override // com.android.camera.fragment.settings.CameraPreferenceFragment, com.android.camera.fragment.settings.BasePreferenceFragment
    public final void wc() {
        sc(Fb(-1, "pref_value_list_tips_category_key"), this.f14557w, "pref_value_list_tips_key", Global.getContext().getString(R.string.g9g));
        g gVarA = f.a("pref_camera_handle_ring");
        this.f14572d0 = gVarA;
        this.f14573e0 = Td(this.f14557w, gVarA.f28673a, gVarA.b, gVarA.f28674c, gVarA.f28675f);
    }

    @Override // com.android.camera.fragment.settings.CameraPreferenceFragment, com.android.camera.fragment.settings.BasePreferenceFragment
    public final void yh() {
        ah(this.f14557w, this);
        SingleChoicePreferenceCategory singleChoicePreferenceCategory = this.f14573e0;
        if (singleChoicePreferenceCategory != null) {
            singleChoicePreferenceCategory.setOnPreferenceClickListener(this);
        }
    }
}
