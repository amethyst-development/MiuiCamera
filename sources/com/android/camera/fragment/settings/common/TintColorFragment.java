package com.android.camera.fragment.settings.common;

import Z.a;
import android.app.Application;
import android.os.Bundle;
import androidx.preference.Preference;
import androidx.preference.PreferenceCategory;
import com.android.camera.R;
import com.android.camera.fragment.settings.BasePreferenceFragment;
import com.android.camera.log.Log;
import com.android.camera.preferences.tintcolor.TintColorPreviewPreference;
import com.android.camera.preferences.tintcolor.TintColorSelectorPreference;
import com.xiaomi.camera.basic.Global;
import e0.q;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \u001a2\u00020\u00012\u00020\u0002:\u0001\u001aB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\r\u001a\u00020\nH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\nH\u0016J\b\u0010\u0015\u001a\u00020\nH\u0016J\u0018\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0019H\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/android/camera/fragment/settings/common/TintColorFragment;", "Lcom/android/camera/fragment/settings/BasePreferenceFragment;", "Lcom/android/camera/preferences/tintcolor/TintColorUpdater;", "<init>", "()V", "previewPreference", "Lcom/android/camera/preferences/tintcolor/TintColorPreviewPreference;", "selectorPreference", "Lcom/android/camera/preferences/tintcolor/TintColorSelectorPreference;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onPreferenceClick", "", "preference", "Landroidx/preference/Preference;", "getFragmentTitle", "", "registerPreferenceListener", "addCurrentPreferences", "updateTintColor", "tintColor", "colorStr", "", "Companion", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TintColorFragment extends BasePreferenceFragment {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public TintColorPreviewPreference f14603a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public TintColorSelectorPreference f14604b0;

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment
    public final int mf() {
        return R.string.gbm;
    }

    public final void mi(int i10, String colorStr) {
        l.f(colorStr, "colorStr");
        TintColorPreviewPreference tintColorPreviewPreference = this.f14603a0;
        if (tintColorPreviewPreference != null) {
            tintColorPreviewPreference.f15860c = i10;
            tintColorPreviewPreference.h(i10);
        }
        q qVarF = a.f();
        qVarF.f();
        qVarF.o(i10, "pref_tint_color");
        qVarF.b();
        Log.d("TintColorFragment", "tintColor = " + i10 + " colorStr = " + colorStr, new Object[0]);
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment, miuix.preference.PreferenceFragment, androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public final void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f14603a0 = (TintColorPreviewPreference) this.f14557w.findPreference("pref_tint_color_preview");
        this.f14604b0 = (TintColorSelectorPreference) this.f14557w.findPreference("pref_tint_color_selector");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        TintColorSelectorPreference tintColorSelectorPreference = this.f14604b0;
        if (tintColorSelectorPreference != null) {
            tintColorSelectorPreference.d = null;
        }
    }

    @Override // androidx.preference.Preference.OnPreferenceClickListener
    public final boolean onPreferenceClick(Preference preference) {
        l.f(preference, "preference");
        return false;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.android.camera.fragment.settings.BasePreferenceFragment
    public final void wc() {
        PreferenceCategory preferenceCategoryFb = Fb(-1, "category_tint_color_preview");
        this.f14557w.addPreference(preferenceCategoryFb);
        Application application = Global.getApplication();
        l.e(application, "getApplication(...)");
        TintColorPreviewPreference tintColorPreviewPreference = new TintColorPreviewPreference(application, null, 14);
        tintColorPreviewPreference.setKey("pref_tint_color_preview");
        tintColorPreviewPreference.setPersistent(false);
        tintColorPreviewPreference.setTitle(getString(R.string.fen));
        preferenceCategoryFb.addPreference(tintColorPreviewPreference);
        PreferenceCategory preferenceCategoryFb2 = Fb(-1, "category_tint_color_selector");
        this.f14557w.addPreference(preferenceCategoryFb2);
        Application application2 = Global.getApplication();
        l.e(application2, "getApplication(...)");
        TintColorSelectorPreference tintColorSelectorPreference = new TintColorSelectorPreference(application2, null, 14);
        tintColorSelectorPreference.setKey("pref_tint_color_selector");
        tintColorSelectorPreference.setPersistent(false);
        tintColorSelectorPreference.setTitle(getString(R.string.fen));
        tintColorSelectorPreference.d = this;
        preferenceCategoryFb2.addPreference(tintColorSelectorPreference);
        sc(Fb(-1, "category_tint_color_comment"), this.f14557w, "pref_tint_color_comment", getString(R.string.gk5));
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment
    public final void yh() {
    }
}
