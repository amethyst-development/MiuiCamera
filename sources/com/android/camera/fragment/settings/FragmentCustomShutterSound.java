package com.android.camera.fragment.settings;

import A.C0624s3;
import V1.A;
import Xb.I;
import Y.b;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.preference.Preference;
import androidx.preference.PreferenceCategory;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import e0.q;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import miuix.preference.SingleChoicePreferenceCategory;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentCustomShutterSound extends BasePreferenceFragment {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final int[] f14577a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public SingleChoicePreferenceCategory f14578b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public PreferenceCategory f14579c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final List<b> f14580d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final CharSequence[] f14581e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final CharSequence[] f14582f0;

    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ LottieAnimationView f14583a;

        public a(LottieAnimationView lottieAnimationView) {
            this.f14583a = lottieAnimationView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            this.f14583a.setVisibility(8);
        }
    }

    public FragmentCustomShutterSound() {
        List<b> listB = b.b();
        this.f14580d0 = listB;
        int size = ((ArrayList) listB).size();
        int[] iArr = new int[size];
        this.f14577a0 = iArr;
        Arrays.fill(iArr, -1);
        this.f14581e0 = new CharSequence[size];
        this.f14582f0 = new CharSequence[size];
        int i10 = 0;
        for (b bVar : this.f14580d0) {
            this.f14581e0[i10] = Global.getContext().getString(bVar.f10228a);
            this.f14582f0[i10] = bVar.b;
            i10++;
        }
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment
    public final int mf() {
        return R.string.gdg;
    }

    @Override // androidx.preference.Preference.OnPreferenceClickListener
    public final boolean onPreferenceClick(@NonNull Preference preference) {
        View viewFindViewById;
        LottieAnimationView lottieAnimationView;
        int i10;
        if (getView() == null) {
            return false;
        }
        String str = this.f14578b0.d;
        for (int i11 = 0; i11 < this.f14582f0.length; i11++) {
            int i12 = this.f14577a0[i11];
            if (i12 == -1 || (viewFindViewById = getView().findViewById(i12)) == null || (lottieAnimationView = (LottieAnimationView) viewFindViewById.findViewById(R.id.animation_view)) == null) {
                return false;
            }
            lottieAnimationView.addAnimatorListener(new a(lottieAnimationView));
            if (this.f14582f0[i11].equals(str)) {
                q qVarF = Z.a.f();
                qVarF.f();
                qVarF.o(i11, "key_shutter_sound");
                qVarF.b();
                int[] iArr = C0624s3.a().f389a;
                iArr[0] = -1;
                iArr[6] = -1;
                C0624s3.a().j(0);
                G4.a.b(this.f14580d0.get(i11).b, "attr_edit_sound");
                Log.d("FragmentCustomShutterSound", "onPreferenceClick id: " + i11 + " value: " + str, new Object[0]);
                i10 = 0;
            } else {
                i10 = 8;
            }
            ViewGroup.LayoutParams layoutParams = lottieAnimationView.getLayoutParams();
            int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.d_p);
            layoutParams.width = dimensionPixelSize;
            layoutParams.height = dimensionPixelSize;
            lottieAnimationView.setLayoutParams(layoutParams);
            lottieAnimationView.setVisibility(i10);
            Context context = getContext();
            if (context == null || !I.c(context)) {
                lottieAnimationView.setAnimation(R.raw.extra_anim_custom_settings_shutter_sound_light);
            } else {
                lottieAnimationView.setAnimation(R.raw.extra_anim_custom_settings_shutter_sound_dark);
            }
            lottieAnimationView.playAnimation();
        }
        return true;
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (this.f14578b0 == null) {
            return;
        }
        for (int i10 = 0; i10 < this.f14582f0.length; i10++) {
            Preference preference = this.f14578b0.getPreference(i10);
            preference.setLayoutResource(R.layout.eff);
            int[] iArr = this.f14577a0;
            if (iArr[i10] == -1) {
                iArr[i10] = View.generateViewId();
            }
            preference.setViewId(this.f14577a0[i10]);
            preference.setKey("custom_shutter_sound_key_" + ((Object) this.f14582f0[i10]));
            preference.setPersistent(false);
            if (i10 == b.a()) {
                this.f14578b0.i(preference);
                Log.d("FragmentCustomShutterSound", "selected: id: " + i10 + " EntryValues: " + ((Object) this.f14582f0[i10]), new Object[0]);
            }
        }
        Log.d("FragmentCustomShutterSound", A.g(new StringBuilder("onResume: VIEW_IDS = "), this.f14577a0), new Object[0]);
        if (this.f14579c0.findPreference("pref_custom_sound_tips_key") == null && C3593b.C0436b.f29857a.e.c3()) {
            sc(this.f14579c0, this.f14557w, "pref_custom_sound_tips_key", getString(R.string.gdf));
        }
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment
    public final void wc() {
        this.f14578b0 = Td(this.f14557w, "custom_shutter_sound_key", this.f14581e0, this.f14582f0, true);
        this.f14579c0 = Fb(-1, "pref_custom_sound_tips_category_key");
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment
    public final void yh() {
        ah(this.f14557w, this);
        SingleChoicePreferenceCategory singleChoicePreferenceCategory = this.f14578b0;
        if (singleChoicePreferenceCategory != null) {
            singleChoicePreferenceCategory.setOnPreferenceClickListener(this);
        }
    }
}
