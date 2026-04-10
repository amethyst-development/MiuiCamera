package com.android.camera.fragment.settings.camcorder;

import A.N;
import A.N3;
import A.O;
import A.W2;
import A3.n2;
import D.a;
import F3.f;
import H1.d;
import N3.c;
import P5.C0996g;
import P5.C0998h;
import Xb.p;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.VideoView;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.preference.CheckBoxPreference;
import androidx.preference.Preference;
import androidx.preference.PreferenceCategory;
import b0.C1336z0;
import c0.C1409a;
import c0.C1411c;
import com.android.camera.R;
import com.android.camera.data.data.j;
import com.android.camera.data.data.o;
import com.android.camera.data.data.v;
import com.android.camera.fragment.settings.BasePreferenceFragment;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.module.video.C1562d;
import com.android.camera.preferences.EffectComparison3DPreference;
import com.android.camera.preferences.EffectComparisonPreference;
import com.xiaomi.camera.basic.Global;
import defpackage.C0491;
import defpackage.C0527;
import e0.C2250a;
import e0.q;
import gd.h;
import gd.i;
import j4.C2792a;
import j6.C2802g;
import miuix.appcompat.app.AlertDialog;
import u2.e;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class SoundSettingFragment extends BasePreferenceFragment implements c {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final /* synthetic */ int f14588g0 = 0;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public EffectComparisonPreference f14589a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public AudioManager f14590b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public C1562d f14591c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final d f14592d0 = new d(this, 19);

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public AlertDialog f14593e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public Preference f14594f0;

    @Override // N3.c
    public final void T(String str) {
        if (this.f14593e0 != null) {
            return;
        }
        if (C2802g.d()) {
            if ("pref_earphone_key".equals(str)) {
                this.f14593e0 = p.b(getActivity(), null, getString(R.string.f45), getString(R.string.frp), new h(this, 7), null, null, getString(R.string.ffo), new h(this, 7));
            }
        } else if ("pref_earphone_key".equals(str)) {
            this.f14593e0 = p.b(getContext(), null, getString(R.string.f47), getString(R.string.frn), new i(this, 8), null, null, getString(R.string.ffo), new W2(this, 29));
        }
        this.f14593e0.setCanceledOnTouchOutside(false);
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment
    public final int mf() {
        return R.string.gen;
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public final void mi() {
        Eg(this.f14557w, "pref_intelligent_noise_reduction_key");
        Eg(this.f14557w, "pref_ai_audio_3d");
        Eg(this.f14557w, "pref_ai_audio_new");
        Eg(this.f14557w, "pref_ai_audio_focus");
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment, miuix.preference.PreferenceFragment, androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f14589a0 = (EffectComparisonPreference) this.f14557w.findPreference("pref_intelligent_noise_reduction_key");
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        if (a.b()) {
            Log.d("SoundSettingFragment", "onCreate:SupportAiAudioNew", new Object[0]);
            if (this.f14557w == null) {
                return;
            }
            e eVar = this.f14558x;
            eVar.getClass();
            ((C2250a) Z.a.f().v(C2250a.class)).isSwitchOn(eVar.f28672a);
            int i10 = this.f14558x.f28672a;
            if (j.B(i10)) {
                Log.d("PreferenceSettings", "changedUIState:isAiAudioNewEnabled: " + j.B(i10), new Object[0]);
            } else {
                C1336z0 c1336z0 = (C1336z0) Z.a.a().v(C1336z0.class);
                if (com.android.camera.data.data.h.A0(i10) || ((i10 == 180 || i10 == 164) && c1336z0 != null && TextUtils.equals(c1336z0.getComponentValue(i10), "macro"))) {
                    StringBuilder sbJ = N.j("PreferenceSettings", "changedUIState:isMacroModeEnabled: " + com.android.camera.data.data.h.A0(i10), new Object[0], "changedUIState:isSuperEISEnabled: ");
                    sbJ.append(v.P(i10));
                    Log.d("PreferenceSettings", sbJ.toString(), new Object[0]);
                } else {
                    c3593b.e.getClass();
                }
            }
            AudioManager audioManager = (AudioManager) getContext().getSystemService("audio");
            Log.d("SoundSettingFragment", O.b("changedUIState:audio status changed -> enable = ", audioManager.getMode() == 3 || audioManager.getMode() == 2), new Object[0]);
        }
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        C1562d c1562d;
        super.onPause();
        EffectComparisonPreference effectComparisonPreference = this.f14589a0;
        if (effectComparisonPreference != null) {
            effectComparisonPreference.getClass();
            Log.d("EffectComparisonPreference", "onPause", new Object[0]);
            VideoView videoView = effectComparisonPreference.f15838g;
            if (videoView != null) {
                videoView.seekTo(0);
                effectComparisonPreference.f15838g.stopPlayback();
            }
            VideoView videoView2 = effectComparisonPreference.f15839h;
            if (videoView2 != null) {
                videoView2.seekTo(0);
                effectComparisonPreference.f15839h.stopPlayback();
            }
            View view = effectComparisonPreference.f15841j;
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = effectComparisonPreference.f15843l;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            View view3 = effectComparisonPreference.f15840i;
            if (view3 != null) {
                view3.setVisibility(0);
            }
            View view4 = effectComparisonPreference.f15842k;
            if (view4 != null) {
                view4.setVisibility(0);
            }
            effectComparisonPreference.f15844m = false;
            effectComparisonPreference.f15845n = false;
        }
        AudioManager audioManager = this.f14590b0;
        if (audioManager == null || (c1562d = this.f14591c0) == null) {
            return;
        }
        audioManager.unregisterAudioDeviceCallback(c1562d);
        this.f14591c0.f15757a = null;
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment, androidx.preference.Preference.OnPreferenceChangeListener
    public final boolean onPreferenceChange(Preference preference, Object obj) {
        String key = preference.getKey();
        if (TextUtils.isEmpty(key)) {
            return true;
        }
        LogU.i("SoundSettingFragment", "onPreferenceChange: key=" + key + ", newValue=" + obj);
        key.getClass();
        switch (key) {
            case "pref_ai_audio_3d":
                Eg(this.f14557w, "pref_ai_audio_focus");
                Eg(this.f14557w, "pref_ai_audio_new");
                Eg(this.f14557w, "pref_earphone_key");
                break;
            case "pref_intelligent_noise_reduction_key":
                Eg(this.f14557w, "pref_earphone_key");
                break;
            case "pref_earphone_key":
                if (((Boolean) obj).booleanValue() && Build.VERSION.SDK_INT >= 32 && !N3.d.a()) {
                    FragmentActivity activity = getActivity();
                    if (activity == null || !C2802g.d()) {
                        N3.a aVarRf = rf();
                        if (aVarRf != null) {
                            N3.d.l(aVarRf.G6(this), this);
                        }
                    } else {
                        C2802g.b(activity).subscribe(new n2(this, 9), new F0.e(1));
                        activity.setShowWhenLocked(false);
                    }
                    Zh(obj, preference.getKey());
                    return false;
                }
                mi();
                break;
                break;
            case "pref_ai_audio_focus":
                if (this.f14558x.c().f92a) {
                    ((C1411c) Z.a.a().v(C1411c.class)).n(false);
                    ((C1411c) BasePreferenceFragment.ke().v(C1411c.class)).n(false);
                }
                if (this.f14558x.a().f92a) {
                    ((C1409a) Z.a.a().v(C1409a.class)).r(false);
                    ((C1409a) BasePreferenceFragment.ke().v(C1409a.class)).r(false);
                }
                Eg(this.f14557w, "pref_ai_audio_3d");
                Eg(this.f14557w, "pref_earphone_key");
                break;
            case "pref_ai_audio_new":
                Eg(this.f14557w, "pref_ai_audio_3d");
                Eg(this.f14557w, "pref_earphone_key");
                break;
        }
        getActivity().getApplicationContext();
        q qVarF = Z.a.f();
        qVarF.B(qVarF.f21573r);
        Z.a.f().g("pref_earphone_key", false);
        N3.a();
        Zh(obj, preference.getKey());
        return true;
    }

    @Override // androidx.preference.Preference.OnPreferenceClickListener
    public final boolean onPreferenceClick(Preference preference) {
        return false;
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment, androidx.fragment.app.Fragment, N3.b
    public final void onRequestPermissionsResult(int i10, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i10, strArr, iArr);
        if (i10 == 103) {
            if (!N3.d.h(strArr, iArr)) {
                if (N3.d.o(getActivity(), i10)) {
                    LogU.i("SoundSettingFragment", "onRequestPermissionsResult: is bluetooth denied");
                    return;
                } else {
                    T("pref_earphone_key");
                    return;
                }
            }
            LogU.i("SoundSettingFragment", "onRequestPermissionsResult: is bluetooth granted = true");
            Preference preference = this.f14594f0;
            if (preference != null) {
                ((CheckBoxPreference) preference).setChecked(true);
                o.D0(true);
                mi();
            }
        }
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        EffectComparisonPreference effectComparisonPreference = this.f14589a0;
        if (effectComparisonPreference != null) {
            Log.d("EffectComparisonPreference", "onResume", new Object[0]);
            if (effectComparisonPreference.f15838g != null && effectComparisonPreference.f15839h != null) {
                effectComparisonPreference.j();
                effectComparisonPreference.f15840i.setVisibility(0);
                effectComparisonPreference.f15842k.setVisibility(0);
            }
        }
        if (this.f14590b0 == null) {
            this.f14590b0 = (AudioManager) Global.getApplication().getSystemService("audio");
        }
        if (this.f14591c0 == null) {
            this.f14591c0 = new C1562d();
        }
        this.f14590b0.registerAudioDeviceCallback(this.f14591c0, null);
        this.f14591c0.f15757a = this.f14592d0;
        CheckBoxPreference checkBoxPreference = (CheckBoxPreference) this.f14594f0;
        if (checkBoxPreference == null || this.f14556u == null) {
            return;
        }
        checkBoxPreference.setEnabled(true);
        if (!N3.d.a()) {
            checkBoxPreference.setChecked(false);
            o.D0(false);
        } else if (!Z.a.f().e("pref_earphone_key") || Z.a.f().g("pref_earphone_key", false)) {
            checkBoxPreference.setChecked(true);
            o.D0(true);
            mi();
        }
    }

    public final void ri() {
        AlertDialog alertDialog = this.f14593e0;
        if (alertDialog != null) {
            alertDialog.dismiss();
            this.f14593e0 = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0051  */
    @Override // com.android.camera.fragment.settings.BasePreferenceFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void wc() {
        int i10;
        this.f14558x.getClass();
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        boolean z7 = true;
        if (!C2792a.e()) {
            if (C2792a.f22940c == null) {
                C2792a.f22940c = Boolean.valueOf("audio_camera_ns_support=true".equals(C2792a.a().getParameters("audio_camera_ns_support")));
            }
            if (!C2792a.f22940c.booleanValue()) {
                z7 = false;
            }
        }
        if (!z7) {
            this.f14558x.getClass();
            c3593b.getClass();
            if (C2792a.e() || a.b()) {
                PreferenceCategory preferenceCategoryFb = Fb(-1, "category_noise_reduction_setting");
                preferenceCategoryFb.setSingleLineTitle(false);
                this.f14557w.addPreference(preferenceCategoryFb);
                EffectComparisonPreference effectComparisonPreference = new EffectComparisonPreference(getActivity(), null);
                c3593b.getClass();
                if (a.b()) {
                    c3593b.a0();
                    i10 = R.string.ger;
                } else {
                    i10 = C2792a.e() ? R.string.geq : R.string.gfr;
                }
                effectComparisonPreference.setKey("pref_intelligent_noise_reduction_key");
                effectComparisonPreference.setTitle(R.string.ge1);
                effectComparisonPreference.setSummary(i10);
                effectComparisonPreference.setDefaultValue(Boolean.FALSE);
                effectComparisonPreference.setPersistent(false);
                preferenceCategoryFb.addPreference(effectComparisonPreference);
            }
        }
        this.f14558x.getClass();
        c3593b.getClass();
        if (a.b()) {
            PreferenceCategory preferenceCategoryFb2 = Fb(-1, "pref_category_ai_audio_3d_effect_comparation");
            preferenceCategoryFb2.setSingleLineTitle(false);
            this.f14557w.addPreference(preferenceCategoryFb2);
            EffectComparison3DPreference effectComparison3DPreference = new EffectComparison3DPreference(getActivity());
            c3593b.getClass();
            boolean zD0 = C3593b.d0();
            int i11 = zD0 ? R.string.gau : R.string.gar;
            c3593b.a0();
            effectComparison3DPreference.setKey("pref_ai_audio_3d");
            effectComparison3DPreference.setTitle(i11);
            effectComparison3DPreference.setSummary(R.string.g5_);
            effectComparison3DPreference.setDefaultValue(Boolean.valueOf(zD0));
            effectComparison3DPreference.setPersistent(false);
            preferenceCategoryFb2.addPreference(effectComparison3DPreference);
        }
        this.f14558x.getClass();
        c3593b.getClass();
        boolean zD = C2792a.d();
        this.f14558x.getClass();
        c3593b.h0();
        this.f14558x.getClass();
        c3593b.getClass();
        boolean zB0 = C2792a.e() ? false : c3593b.b0();
        this.f14558x.getClass();
        c3593b.getClass();
        boolean zE0 = C2792a.e() ? false : c3593b.e0();
        if (zD) {
            ac(this.f14557w, "pref_karaoke_key", false, R.string.ge8, R.string.ge9);
        }
        if (zB0) {
            this.f14558x.getClass();
            int iB = e.b("pref_ai_audio_focus");
            C0491 c0491 = c3593b.e;
            int i12 = c0491.h5() ? R.string.fg_ : R.string.fga;
            if (c3593b.b0()) {
                c0491.getClass();
                boolean z10 = c0491 instanceof C0527;
            }
            C0996g c0996gY = f.T().Y();
            if (!C0998h.k3(c0996gY) && C0998h.g3(c0996gY)) {
                i12 = R.string.fgb;
            }
            jc(this.f14557w, "pref_ai_audio_focus", false, R.string.fg9, getResources().getString(i12, Integer.valueOf(iB & 255)));
        }
        if (zE0) {
            ac(this.f14557w, "pref_ai_audio_new", false, R.string.fgc, R.string.fgd);
        }
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment
    public final void yh() {
        Preference preferenceFindPreference;
        ah(this.f14557w, this);
        Preference preferenceFindPreference2 = this.f14557w.findPreference("pref_intelligent_noise_reduction_key");
        if (preferenceFindPreference2 != null) {
            preferenceFindPreference2.setOnPreferenceClickListener(this);
        }
        Preference preferenceFindPreference3 = this.f14557w.findPreference("pref_karaoke_key");
        if (preferenceFindPreference3 != null) {
            preferenceFindPreference3.setOnPreferenceClickListener(this);
        }
        Preference preferenceFindPreference4 = this.f14557w.findPreference("pref_earphone_key");
        this.f14594f0 = preferenceFindPreference4;
        if (preferenceFindPreference4 != null) {
            preferenceFindPreference4.setOnPreferenceChangeListener(this);
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (!a.b() || (preferenceFindPreference = this.f14557w.findPreference("pref_ai_audio_3d")) == null) {
            return;
        }
        preferenceFindPreference.setOnPreferenceClickListener(this);
    }
}
