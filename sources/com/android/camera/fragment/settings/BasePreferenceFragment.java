package com.android.camera.fragment.settings;

import A.V3;
import K4.u;
import N3.b;
import O3.a;
import Xb.C1113c;
import Xb.C1116f;
import Xe.m;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ArrayAdapter;
import androidx.annotation.NonNull;
import androidx.preference.CheckBoxPreference;
import androidx.preference.Preference;
import androidx.preference.PreferenceCategory;
import androidx.preference.PreferenceGroup;
import androidx.preference.PreferenceScreen;
import b0.W0;
import com.android.camera.data.data.h;
import com.android.camera.fragment.watermark.wmSettingV2.WmGalleryFragment;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.preferences.ImageViewCheckboxPreference;
import com.android.camera.ui.PreviewListPreference;
import com.android.camera.ui.ValuePreference;
import e0.q;
import f0.s0;
import j0.C2784a;
import j6.C2797b;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.l;
import miuix.appcompat.widget.Spinner;
import miuix.preference.CommentPreference;
import miuix.preference.DropDownPreference;
import miuix.preference.PreferenceFragment;
import miuix.preference.SingleChoicePreferenceCategory;
import u2.e;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BasePreferenceFragment extends PreferenceFragment implements Preference.OnPreferenceChangeListener, Preference.OnPreferenceClickListener, b {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static int f14552Z;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f14553V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public String f14554W;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f14555Y;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public a f14556u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public PreferenceScreen f14557w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public e f14558x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f14559y;

    public static String We(PreviewListPreference previewListPreference, SharedPreferences sharedPreferences) {
        String str = previewListPreference.f26232h;
        if (sharedPreferences == null) {
            return str;
        }
        if (str == null) {
            str = previewListPreference.f16491w;
        }
        String string = sharedPreferences.getString(previewListPreference.getKey(), str);
        ArrayAdapter arrayAdapter = previewListPreference.f26231g;
        if (C1113c.c(string, arrayAdapter instanceof DropDownPreference.f ? ((DropDownPreference.f) arrayAdapter).f26251g : DropDownPreference.f26229u)) {
            return string;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString(previewListPreference.getKey(), str);
        editorEdit.apply();
        return str;
    }

    public static W0 ke() {
        return ((C2784a.C0314a) Z.a.h()).b(!Z.a.f().K() ? 1 : 0);
    }

    @NonNull
    public final void Ac(@NonNull PreferenceCategory preferenceCategory, @NonNull String str, boolean z4, int i10, int i11, int i12) {
        ImageViewCheckboxPreference imageViewCheckboxPreference = new ImageViewCheckboxPreference(requireActivity(), i12);
        imageViewCheckboxPreference.setKey(str);
        imageViewCheckboxPreference.setTitle(i10);
        imageViewCheckboxPreference.setDefaultValue(Boolean.valueOf(z4));
        imageViewCheckboxPreference.setPersistent(false);
        preferenceCategory.addPreference(imageViewCheckboxPreference);
        if (i11 != -1) {
            imageViewCheckboxPreference.setSummary(i11);
        }
    }

    public final void Af(String str) {
        this.f14555Y = true;
        Intent intent = new Intent(getActivity(), (Class<?>) ValueListPreferenceActivity.class);
        intent.putExtra("from_where", f14552Z);
        intent.putExtra("target_tag", ValueListPreferenceFragment.class.getName());
        intent.putExtra("value_list_data", str);
        if (C1116f.n(getActivity().getIntent())) {
            C1116f.w(intent, true);
        }
        startActivity(intent);
    }

    public boolean Cf() {
        return !(this instanceof WmGalleryFragment);
    }

    public final void Eg(PreferenceGroup preferenceGroup, String str) {
        Preference preferenceFindPreference = preferenceGroup.findPreference(str);
        if (preferenceFindPreference instanceof CheckBoxPreference) {
            Zh(Boolean.FALSE, str);
            ((CheckBoxPreference) preferenceFindPreference).setChecked(false);
        }
    }

    public final PreferenceCategory Fb(int i10, String str) {
        PreferenceCategory preferenceCategory = new PreferenceCategory(getContext());
        if (i10 != -1) {
            preferenceCategory.setTitle(i10);
        }
        preferenceCategory.setKey(str);
        preferenceCategory.setOrderingAsAdded(true);
        return preferenceCategory;
    }

    public void Fh(PreferenceGroup preferenceGroup, SharedPreferences sharedPreferences) {
        int preferenceCount = preferenceGroup == null ? 0 : preferenceGroup.getPreferenceCount();
        for (int i10 = 0; i10 < preferenceCount; i10++) {
            Preference preference = preferenceGroup.getPreference(i10);
            if (preference instanceof PreviewListPreference) {
                PreviewListPreference previewListPreference = (PreviewListPreference) preference;
                previewListPreference.setValue(We(previewListPreference, sharedPreferences));
                preference.setPersistent(false);
            } else if (preference instanceof CheckBoxPreference) {
                CheckBoxPreference checkBoxPreference = (CheckBoxPreference) preference;
                String key = checkBoxPreference.getKey();
                boolean zIsChecked = checkBoxPreference.isChecked();
                checkBoxPreference.setChecked(h.i0(key) ? Z.a.a().g(key, zIsChecked) : h.a1(key) ? Z.a.i().g(key, zIsChecked) : Z.a.f().g(key, zIsChecked));
                preference.setPersistent(false);
            } else if (preference instanceof PreferenceGroup) {
                Fh((PreferenceGroup) preference, sharedPreferences);
            } else {
                Log.v("BasePreferenceFragment", "no need update preference for " + preference.getKey());
            }
        }
    }

    public final void Gd(PreferenceCategory preferenceCategory, String str, String str2, int i10, int i11, CharSequence[] charSequenceArr, CharSequence[] charSequenceArr2) {
        PreviewListPreference previewListPreference = new PreviewListPreference(requireActivity(), null);
        previewListPreference.setKey(str);
        previewListPreference.setDefaultValue(str2);
        previewListPreference.setTitle(i10);
        int i12 = -1;
        if (i11 != -1) {
            previewListPreference.setSummary(i11);
        }
        previewListPreference.f26235k = charSequenceArr;
        ArrayAdapter arrayAdapter = previewListPreference.f26231g;
        if (arrayAdapter instanceof DropDownPreference.f) {
            ((DropDownPreference.f) arrayAdapter).f27582a = charSequenceArr;
        } else {
            arrayAdapter.clear();
            arrayAdapter.addAll(charSequenceArr);
            previewListPreference.f26236l = previewListPreference.f26235k;
        }
        Spinner spinner = previewListPreference.f26234j;
        if (spinner != null) {
            String str3 = previewListPreference.f26232h;
            if (previewListPreference.f26236l != null) {
                int i13 = 0;
                while (true) {
                    CharSequence[] charSequenceArr3 = previewListPreference.f26236l;
                    if (i13 >= charSequenceArr3.length) {
                        break;
                    }
                    if (TextUtils.equals(charSequenceArr3[i13], str3)) {
                        i12 = i13;
                        break;
                    }
                    i13++;
                }
            }
            spinner.setSelection(i12);
        }
        previewListPreference.notifyChanged();
        ArrayAdapter arrayAdapter2 = previewListPreference.f26231g;
        if (arrayAdapter2 instanceof DropDownPreference.f) {
            ((DropDownPreference.f) arrayAdapter2).f26251g = charSequenceArr2;
            previewListPreference.f26230f.notifyDataSetChanged();
            previewListPreference.f26236l = charSequenceArr2;
        }
        previewListPreference.setPersistent(false);
        preferenceCategory.addPreference(previewListPreference);
    }

    public final SingleChoicePreferenceCategory Td(PreferenceGroup preferenceGroup, String str, CharSequence[] charSequenceArr, CharSequence[] charSequenceArr2, boolean z4) {
        SingleChoicePreferenceCategory singleChoicePreferenceCategory = new SingleChoicePreferenceCategory(requireContext(), null);
        preferenceGroup.addPreference(singleChoicePreferenceCategory);
        singleChoicePreferenceCategory.setKey(str);
        singleChoicePreferenceCategory.f26358h = z4;
        singleChoicePreferenceCategory.f26354a = charSequenceArr;
        singleChoicePreferenceCategory.b = charSequenceArr2;
        singleChoicePreferenceCategory.setPersistent(false);
        return singleChoicePreferenceCategory;
    }

    public final void Yf() {
        getActivity().setTitle(mf());
        PreferenceScreen preferenceScreen = getPreferenceScreen();
        if (preferenceScreen != null) {
            preferenceScreen.removeAll();
        } else {
            preferenceScreen = getPreferenceManager().createPreferenceScreen(getActivity());
            setPreferenceScreen(preferenceScreen);
        }
        this.f14557w = preferenceScreen;
        int i10 = f14552Z;
        e eVar = new e();
        eVar.f28672a = i10;
        eVar.b = Z.a.f().K();
        this.f14558x = eVar;
        wc();
        PreferenceScreen preferenceScreen2 = getPreferenceScreen();
        this.f14557w = preferenceScreen2;
        if (preferenceScreen2 == null) {
            Log.e("BasePreferenceFragment", "fail to init PreferenceGroup", new Object[0]);
            getActivity().finish();
        } else {
            yh();
            zh();
            Fh(this.f14557w, this.f14556u);
        }
    }

    public final CheckBoxPreference Zb(PreferenceGroup preferenceGroup, String str, boolean z4, int i10) {
        CheckBoxPreference checkBoxPreference = new CheckBoxPreference(requireActivity());
        checkBoxPreference.setKey(str);
        checkBoxPreference.setTitle(i10);
        checkBoxPreference.setDefaultValue(Boolean.valueOf(z4));
        checkBoxPreference.setPersistent(false);
        preferenceGroup.addPreference(checkBoxPreference);
        return checkBoxPreference;
    }

    public final void Zc(PreferenceCategory preferenceCategory, String str, int i10, int i11) {
        Preference preference = new Preference(requireActivity());
        preference.setKey(str);
        if (i10 != -1) {
            preference.setTitle(i10);
        }
        if (i11 != -1) {
            preference.setSummary(i11);
        }
        preference.setPersistent(false);
        preferenceCategory.addPreference(preference);
    }

    public void Zh(Object obj, String preferenceKey) {
        String str;
        if (!TextUtils.isEmpty(preferenceKey) && obj != null) {
            LogU.i("BasePreferenceFragment", "renewSharePreference: key=" + preferenceKey + ", newValue=" + obj);
        }
        if (obj instanceof String) {
            String str2 = (String) obj;
            if (h.i0(preferenceKey)) {
                W0 w0A = Z.a.a();
                w0A.f();
                w0A.q(preferenceKey, str2);
            } else if (h.a1(preferenceKey)) {
                s0 s0VarI = Z.a.i();
                s0VarI.f();
                s0VarI.q(preferenceKey, str2);
            } else {
                q qVarF = Z.a.f();
                qVarF.f();
                qVarF.q(preferenceKey, str2);
            }
        } else if (obj instanceof Boolean) {
            if (!"pref_camera_movie_solid_key".equals(preferenceKey)) {
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                if (h.i0(preferenceKey)) {
                    W0 w0A2 = Z.a.a();
                    w0A2.f();
                    w0A2.m(preferenceKey, zBooleanValue);
                } else if (h.a1(preferenceKey)) {
                    s0 s0VarI2 = Z.a.i();
                    s0VarI2.f();
                    s0VarI2.m(preferenceKey, zBooleanValue);
                } else {
                    q qVarF2 = Z.a.f();
                    qVarF2.f();
                    qVarF2.m(preferenceKey, zBooleanValue);
                }
            }
        } else if (obj instanceof Integer) {
            int iIntValue = ((Integer) obj).intValue();
            if (h.i0(preferenceKey)) {
                W0 w0A3 = Z.a.a();
                w0A3.f();
                w0A3.o(iIntValue, preferenceKey);
            } else if (h.a1(preferenceKey)) {
                s0 s0VarI3 = Z.a.i();
                s0VarI3.f();
                s0VarI3.o(iIntValue, preferenceKey);
            } else {
                q qVarF3 = Z.a.f();
                qVarF3.f();
                qVarF3.o(iIntValue, preferenceKey);
            }
        } else if (obj instanceof Long) {
            long jLongValue = ((Long) obj).longValue();
            if (h.i0(preferenceKey)) {
                W0 w0A4 = Z.a.a();
                w0A4.f();
                w0A4.p(jLongValue, preferenceKey);
            } else if (h.a1(preferenceKey)) {
                s0 s0VarI4 = Z.a.i();
                s0VarI4.f();
                s0VarI4.p(jLongValue, preferenceKey);
            } else {
                q qVarF4 = Z.a.f();
                qVarF4.f();
                qVarF4.p(jLongValue, preferenceKey);
            }
        } else {
            if (!(obj instanceof Float)) {
                throw new IllegalStateException("unhandled new value with type=".concat(obj == null ? "null" : obj.getClass().getName()));
            }
            float fFloatValue = ((Float) obj).floatValue();
            if (h.i0(preferenceKey)) {
                W0 w0A5 = Z.a.a();
                w0A5.f();
                w0A5.n(fFloatValue, preferenceKey);
            } else if (h.a1(preferenceKey)) {
                s0 s0VarI5 = Z.a.i();
                s0VarI5.f();
                s0VarI5.n(fFloatValue, preferenceKey);
            } else {
                q qVarF5 = Z.a.f();
                qVarF5.f();
                qVarF5.n(fFloatValue, preferenceKey);
            }
        }
        W0 w0A6 = Z.a.a();
        w0A6.f();
        w0A6.b();
        q qVarF6 = Z.a.f();
        qVarF6.f();
        qVarF6.b();
        if (Cf()) {
            LinkedHashMap linkedHashMap = u.f4247a;
            l.f(preferenceKey, "preferenceKey");
            if (preferenceKey.equals("pref_camera_movie_solid_key")) {
                q qVarF7 = Z.a.f();
                int iB = qVarF7.B(qVarF7.f21573r);
                str = iB != 164 ? iB != 180 ? "attr_movie_solid" : "attr_pro_mode_movie_solid" : "attr_cinemaster_mode_movie_solid";
            } else {
                Iterator it = m.A(u.f4247a, u.b, u.f4248c, u.d, u.f4249f, u.e).iterator();
                String str3 = null;
                while (it.hasNext()) {
                    K4.e eVar = (K4.e) ((Map) it.next()).get(preferenceKey);
                    str3 = eVar != null ? eVar.b : null;
                    if (str3 != null) {
                        break;
                    }
                }
                str = str3;
            }
            if (str != null) {
                G4.a.b(obj, str);
            }
        }
    }

    public final CheckBoxPreference ac(PreferenceGroup preferenceGroup, String str, boolean z4, int i10, int i11) {
        CheckBoxPreference checkBoxPreferenceZb = Zb(preferenceGroup, str, z4, i10);
        if (i11 != -1) {
            checkBoxPreferenceZb.setSummary(i11);
        }
        return checkBoxPreferenceZb;
    }

    public void ah(PreferenceGroup preferenceGroup, Preference.OnPreferenceChangeListener onPreferenceChangeListener) {
        int preferenceCount = preferenceGroup.getPreferenceCount();
        for (int i10 = 0; i10 < preferenceCount; i10++) {
            Preference preference = preferenceGroup.getPreference(i10);
            if (preference instanceof PreferenceGroup) {
                ah((PreferenceGroup) preference, onPreferenceChangeListener);
            } else {
                preference.setOnPreferenceChangeListener(onPreferenceChangeListener);
            }
        }
    }

    public final void ie(PreferenceCategory preferenceCategory, String str, int i10) {
        ValuePreference valuePreference = new ValuePreference(requireActivity());
        valuePreference.setKey(str);
        valuePreference.setTitle(i10);
        valuePreference.setPersistent(false);
        preferenceCategory.addPreference(valuePreference);
    }

    public final void jc(PreferenceGroup preferenceGroup, String str, boolean z4, int i10, String str2) {
        CheckBoxPreference checkBoxPreferenceZb = Zb(preferenceGroup, str, z4, i10);
        if (str2 != null) {
            checkBoxPreferenceZb.setSummary(str2);
        }
    }

    public abstract int mf();

    @Override // miuix.preference.PreferenceFragment, androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (C1116f.n(getActivity().getIntent())) {
            getActivity().setShowWhenLocked(true);
        }
        f14552Z = getActivity().getIntent().getIntExtra("from_where", 0);
        Yf();
    }

    @Override // androidx.preference.PreferenceFragmentCompat
    public final void onCreatePreferences(Bundle bundle, String str) {
        C2797b.e(getContext());
        synchronized (a.class) {
        }
        this.f14556u = a.f5967a;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.t1()) {
            V3.b(getActivity().getApplication(), false);
        }
    }

    @Override // androidx.preference.Preference.OnPreferenceChangeListener
    @JacocoForceIgnore
    public boolean onPreferenceChange(Preference preference, Object obj) {
        Zh(obj, preference.getKey());
        return true;
    }

    @Override // androidx.fragment.app.Fragment, N3.b
    public void onRequestPermissionsResult(int i10, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i10, strArr, iArr);
        this.f14559y = false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.t1()) {
            V3.b(getActivity().getApplication(), true);
        }
    }

    @Override // N3.b
    public final boolean r9() {
        return this.f14559y;
    }

    public final N3.a rf() {
        this.f14559y = true;
        return (N3.a) getActivity();
    }

    public final void sc(PreferenceCategory preferenceCategory, PreferenceScreen preferenceScreen, String str, String str2) {
        preferenceScreen.addPreference(preferenceCategory);
        CommentPreference commentPreference = new CommentPreference(requireActivity(), null);
        commentPreference.setKey(str);
        if (!TextUtils.equals(str2, commentPreference.f26224f)) {
            commentPreference.f26224f = str2;
            commentPreference.notifyChanged();
        }
        commentPreference.setPersistent(true);
        preferenceCategory.addPreference(commentPreference);
    }

    public final void sf(Class<?> cls, String str) {
        this.f14555Y = true;
        Intent intent = new Intent(getActivity(), cls);
        intent.putExtra("from_where", f14552Z);
        if (str != null) {
            intent.putExtra("target_tag", str);
        }
        if (C1116f.n(getActivity().getIntent())) {
            C1116f.w(intent, true);
        }
        getActivity().startActivity(intent);
    }

    public final void ud(PreferenceCategory preferenceCategory, String str, int i10, int i11, int i12, int i13) {
        Gd(preferenceCategory, str, getString(i10), i11, -1, requireActivity().getResources().getTextArray(i12), requireActivity().getResources().getTextArray(i13));
    }

    public abstract void wc();

    public abstract void yh();

    public void zh() {
    }
}
