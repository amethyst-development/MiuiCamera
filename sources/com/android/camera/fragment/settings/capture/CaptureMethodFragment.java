package com.android.camera.fragment.settings.capture;

import A.C0635v;
import Z.a;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.preference.Preference;
import androidx.preference.PreferenceCategory;
import com.android.camera.R;
import com.android.camera.fragment.settings.BasePreferenceFragment;
import com.android.camera.preferences.SuspendShutterButtonPreference;
import e0.d;
import e0.f;
import java.util.Optional;
import s0.C3290b;
import s0.C3299k;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class CaptureMethodFragment extends BasePreferenceFragment {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public SuspendShutterButtonPreference f14595a0;

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment
    public final int mf() {
        return R.string.gb_;
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        ImageView imageView;
        super.onPause();
        SuspendShutterButtonPreference suspendShutterButtonPreference = this.f14595a0;
        if (suspendShutterButtonPreference == null || (imageView = suspendShutterButtonPreference.f15858j) == null) {
            return;
        }
        imageView.setVisibility(0);
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment, androidx.preference.Preference.OnPreferenceChangeListener
    public final boolean onPreferenceChange(Preference preference, Object obj) {
        super.onPreferenceChange(preference, obj);
        if (preference.getKey().equals("pref_hand_gesture")) {
            ((d) a.f().v(d.class)).b = ((Boolean) obj).booleanValue();
            return true;
        }
        if (!preference.getKey().equals("pref_speech_shutter")) {
            return true;
        }
        ((f) a.f().v(f.class)).f21547c = ((Boolean) obj).booleanValue();
        return true;
    }

    @Override // androidx.preference.Preference.OnPreferenceClickListener
    public final boolean onPreferenceClick(@NonNull Preference preference) {
        return false;
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (this.f14553V) {
            tb(this.f14554W);
        }
        SuspendShutterButtonPreference suspendShutterButtonPreference = this.f14595a0;
        if (suspendShutterButtonPreference != null) {
            suspendShutterButtonPreference.i();
        }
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
        PreferenceCategory preferenceCategoryFb = Fb(-1, "category_photo_setting");
        this.f14557w.addPreference(preferenceCategoryFb);
        ac(preferenceCategoryFb, "pref_camera_tap_shoot_key", false, R.string.gbg, R.string.gbf);
        ac(preferenceCategoryFb, "pref_hand_gesture", C3299k.c(), R.string.fny, R.string.gdx);
        Optional map = a.f().t(f.class).map(new C0635v(13));
        Boolean bool = Boolean.FALSE;
        if (((Boolean) map.orElse(bool)).booleanValue()) {
            ac(preferenceCategoryFb, "pref_speech_shutter", false, R.string.fdf, R.string.gnh);
        }
        this.f14558x.getClass();
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.Y6()) {
            int i10 = C3290b.U() ? R.string.g_z : R.string.gbd;
            SuspendShutterButtonPreference suspendShutterButtonPreference = new SuspendShutterButtonPreference(requireActivity());
            suspendShutterButtonPreference.setKey("pref_suspend_shutter_button");
            suspendShutterButtonPreference.setTitle(R.string.gbe);
            suspendShutterButtonPreference.setDefaultValue(bool);
            suspendShutterButtonPreference.setPersistent(false);
            preferenceCategoryFb.addPreference(suspendShutterButtonPreference);
            if (i10 != -1) {
                suspendShutterButtonPreference.setSummary(i10);
            }
            this.f14595a0 = suspendShutterButtonPreference;
        }
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment
    public final void yh() {
        ah(this.f14557w, this);
    }
}
