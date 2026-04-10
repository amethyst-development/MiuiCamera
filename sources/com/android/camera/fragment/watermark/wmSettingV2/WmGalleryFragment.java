package com.android.camera.fragment.watermark.wmSettingV2;

import A.N;
import A.O;
import A.P;
import F2.a;
import H2.g;
import I2.k;
import L9.r;
import N3.d;
import V3.j1;
import Xb.C1116f;
import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.location.Location;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.preference.CheckBoxPreference;
import androidx.preference.Preference;
import androidx.preference.PreferenceCategory;
import b0.G;
import b0.W0;
import b3.C1345e;
import com.android.camera.R;
import com.android.camera.data.data.c;
import com.android.camera.data.data.h;
import com.android.camera.data.data.j;
import com.android.camera.data.data.o;
import com.android.camera.fragment.settings.BasePreferenceFragment;
import com.android.camera.fragment.settings.CameraPreferenceFragment;
import com.android.camera.fragment.watermark.wmSettingV1.view.WatermarkItemCheckBox;
import com.android.camera.fragment.watermark.wmSettingV2.WmGalleryPreference;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.xiaomi.camera.basic.Global;
import j0.C2784a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.BiConsumer;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import ma.C2972a;
import miuix.appcompat.app.AppCompatActivity;
import n9.C3009B;
import n9.C3012E;
import n9.I;
import q3.b;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\b\u0018\u0000 )2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001)B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u0012\u0010\u0013\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0012H\u0017J\b\u0010\u0017\u001a\u00020\u0012H\u0016J\b\u0010\u0018\u001a\u00020\u0012H\u0016J\b\u0010\u0019\u001a\u00020\u0012H\u0016J\b\u0010\u001a\u001a\u00020\u0012H\u0016J\u0010\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0018\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0016J\b\u0010#\u001a\u00020\fH\u0014J\b\u0010$\u001a\u00020\u0012H\u0002J\b\u0010%\u001a\u00020\u0012H\u0016J\b\u0010&\u001a\u00020\u0012H\u0002J\b\u0010'\u001a\u00020\u0012H\u0002J\b\u0010(\u001a\u00020\u0012H\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000e¨\u0006*"}, d2 = {"Lcom/android/camera/fragment/watermark/wmSettingV2/WmGalleryFragment;", "Lcom/android/camera/fragment/settings/CameraPreferenceFragment;", "Lcom/android/camera/fragment/watermark/wmSettingV1/WatermarkStateListener;", "Lcom/android/camera/fragment/watermark/wmSettingV2/WmGalleryPreference$WmItemClickListener;", "<init>", "()V", "mWatermarkSwitchCategory", "Landroidx/preference/PreferenceCategory;", "mWatermarkTypeCategory", "mWatermarkType", "Lcom/android/camera/fragment/watermark/wmSettingV2/WmGalleryPreference;", "isFirstResume", "", "curAllowShowLocationState", "Ljava/lang/Boolean;", "getFragmentTitle", "", "registerPreferenceListener", "", "onCreate", "bundle", "Landroid/os/Bundle;", "onResume", "onPause", "onDestroy", "addCurrentPreferences", "onStart", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onPreferenceChange", "preference", "Landroidx/preference/Preference;", "newValue", "", "handleTrackSettingClick", "releasePunchIn", "onClick", "reInitLocationManager", "goToWatermarkSettingActivity", "onPunchInLocationChanged", "Companion", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WmGalleryFragment extends CameraPreferenceFragment implements a {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final /* synthetic */ int f15097i0 = 0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public PreferenceCategory f15098d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public PreferenceCategory f15099e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public WmGalleryPreference f15100f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f15101g0 = true;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public Boolean f15102h0;

    @Override // F2.a
    public final void Z6() {
        final String str;
        final WmGalleryPreference wmGalleryPreference;
        Application application = Global.getApplication();
        l.e(application, "getApplication(...)");
        boolean z4 = d.c() && b.h(application) && o.Y();
        Log.d("WmGalleryFragment", O.b("onPunchInLocationChanged->isAllowShowLocation->", z4), new Object[0]);
        Location locationB = b.j().f27599a.b();
        if (locationB == null) {
            Log.d("WmGalleryFragment", "updateLocationData->currentLocation is null!", new Object[0]);
        }
        final String strD = C2972a.d(locationB);
        l.e(Global.getApplication(), "getApplication(...)");
        if (locationB == null) {
            Log.w("LocationUtil", "getNormalLocationAddress->location is null!", new Object[0]);
            str = "";
        } else {
            String str2 = g.c.f3288a.f3280a;
            l.e(str2, "getLocationAddress(...)");
            Log.d("LocationUtil", "getNormalLocationAddress: address is ".concat(str2), new Object[0]);
            str = str2;
        }
        if (strD == null) {
            Log.d("WmGalleryFragment", "updateLocationData->locationLatlng or locationAddress is null!", new Object[0]);
            return;
        }
        Log.d("WmGalleryFragment", N.g("updateLocationData->latlng:", strD, ", address:", str), new Object[0]);
        if (!z4 || (wmGalleryPreference = this.f15100f0) == null) {
            return;
        }
        Iterator it = ((ArrayList) C3012E.f26691a.h()).iterator();
        while (it.hasNext()) {
            for (final com.xiaomi.cam.watermark.b bVar : ((C3009B) it.next()).b) {
                boolean zEquals = bVar.o().equals("location_address_list");
                Context context = wmGalleryPreference.f15108c;
                I i10 = bVar.f18248f;
                if (zEquals) {
                    int iJ = i10.j();
                    if (iJ >= 1) {
                        bVar.P(context, iJ, C1345e.d(iJ, true));
                    }
                } else if (!strD.equals(wmGalleryPreference.f15104W) || !str.equals(wmGalleryPreference.f15105Y)) {
                    bVar.Q(context, strD, str);
                    if (bVar.y()) {
                        i10.o().forEach(new BiConsumer() { // from class: I2.i
                            @Override // java.util.function.BiConsumer
                            public final void accept(Object obj, Object obj2) {
                                String str3 = (String) obj;
                                String str4 = (String) obj2;
                                WmGalleryPreference wmGalleryPreference2 = wmGalleryPreference;
                                wmGalleryPreference2.getClass();
                                String strSubstring = str3.substring(str3.lastIndexOf(95) + 1);
                                com.xiaomi.cam.watermark.b bVar2 = bVar;
                                bVar2.W(strSubstring, str4);
                                if (str4.equals("location_latlng")) {
                                    bVar2.V(strSubstring, "location_latlng");
                                } else if (str4.equals("location_address")) {
                                    bVar2.V(strSubstring, "location_address");
                                }
                                bVar2.U(wmGalleryPreference2.f15108c, strSubstring, strD, str);
                            }
                        });
                    }
                }
                View view = (View) wmGalleryPreference.f15118o.get(bVar.z());
                if (view == null) {
                    return;
                }
                ImageView imageView = (ImageView) view.findViewById(R.id.watermark_style_item_image);
                if (imageView != null) {
                    imageView.setImageBitmap(bVar.t(context));
                }
            }
        }
        wmGalleryPreference.f15104W = strD;
        wmGalleryPreference.f15105Y = str;
    }

    @Override // com.android.camera.fragment.settings.CameraPreferenceFragment, com.android.camera.fragment.settings.BasePreferenceFragment
    public final int mf() {
        return R.string.ffk;
    }

    @Override // miuix.preference.PreferenceFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        WmGalleryPreference wmGalleryPreference;
        l.f(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        Log.d("WmGalleryFragment", "onConfigurationChanged", new Object[0]);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (!C3594c.f29859c || (wmGalleryPreference = this.f15100f0) == null) {
            return;
        }
        LinearLayout linearLayout = (LinearLayout) wmGalleryPreference.e.itemView;
        wmGalleryPreference.f15107a = linearLayout;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
        }
        wmGalleryPreference.f15117n.clear();
        wmGalleryPreference.f15118o.clear();
        LinearLayout linearLayout2 = wmGalleryPreference.f15107a;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(4);
            Context context = wmGalleryPreference.f15108c;
            if (context instanceof AppCompatActivity) {
                ((AppCompatActivity) context).b.getActionBar().hide();
            }
        }
        wmGalleryPreference.j();
    }

    @Override // com.android.camera.fragment.settings.CameraPreferenceFragment, com.android.camera.fragment.settings.BasePreferenceFragment, miuix.preference.PreferenceFragment, androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Log.d("WmGalleryFragment", "onCreate", new Object[0]);
        if (BasePreferenceFragment.f14552Z == 0) {
            C1116f c1116f = new C1116f();
            if (isAdded()) {
                boolean zA = c1116f.a(requireActivity());
                b bVarJ = b.j();
                bVarJ.b = b.h(getContext());
                bVarJ.f27600c = zA;
                bVarJ.d = true;
                bVarJ.i();
            }
        }
        j1.A9();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        Log.d("WmGalleryFragment", "onDestroy", new Object[0]);
        WmGalleryPreference wmGalleryPreference = this.f15100f0;
        if (wmGalleryPreference != null) {
            wmGalleryPreference.k();
        }
        g gVar = g.c.f3288a;
        gVar.g("WmGalleryFragment");
        if (!Ti.b.o()) {
            gVar.f();
        }
        PreferenceCategory preferenceCategory = this.f15098d0;
        if (preferenceCategory != null) {
            preferenceCategory.removeAll();
        }
        this.f15098d0 = null;
        PreferenceCategory preferenceCategory2 = this.f15099e0;
        if (preferenceCategory2 != null) {
            preferenceCategory2.removeAll();
        }
        this.f15099e0 = null;
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        k kVar;
        super.onPause();
        Log.d("WmGalleryFragment", "onPause", new Object[0]);
        WmGalleryPreference wmGalleryPreference = this.f15100f0;
        if (wmGalleryPreference == null || (kVar = wmGalleryPreference.f15126x) == null) {
            return;
        }
        wmGalleryPreference.f15122s.removeCallbacks(kVar);
        wmGalleryPreference.f15126x = null;
    }

    @Override // com.android.camera.fragment.settings.CameraPreferenceFragment, com.android.camera.fragment.settings.BasePreferenceFragment, androidx.preference.Preference.OnPreferenceChangeListener
    public final boolean onPreferenceChange(Preference preference, Object newValue) {
        LinearLayout linearLayout;
        l.f(preference, "preference");
        l.f(newValue, "newValue");
        String key = preference.getKey();
        LogU.i("WmGalleryFragment", "onPreferenceChange: key=" + key + ", newValue=" + newValue);
        if (TextUtils.isEmpty(key)) {
            return true;
        }
        if (l.a(key, "pref_watermark_switch_key")) {
            Boolean bool = (Boolean) newValue;
            if (bool.booleanValue()) {
                C3012E c3012e = C3012E.f26691a;
                C3012E.b(true);
                boolean z4 = C3593b.f29847h;
                if (C3593b.C0436b.f29857a.e.Y1()) {
                    j.r0(false);
                    W0 w0B = ((C2784a.C0314a) Z.a.h()).b(Z.a.f().z() == 0 ? 1 : 0);
                    w0B.f();
                    G g2 = (G) Z.a.a().v(G.class);
                    if (g2 != null) {
                        g2.g(w0B, c.VALUE_OFF);
                        w0B.b();
                    }
                }
                if (h.j0()) {
                    P.i("pref_camera_crop_preferred_key", false);
                }
                WmGalleryPreference wmGalleryPreference = this.f15100f0;
                if (wmGalleryPreference != null && (linearLayout = wmGalleryPreference.f15107a) != null) {
                    linearLayout.setAlpha(1.0f);
                    List<C3009B> listH = c3012e.h();
                    if (listH != null) {
                        ArrayList arrayList = (ArrayList) listH;
                        if (!arrayList.isEmpty()) {
                            for (int i10 = 0; i10 < wmGalleryPreference.f15107a.getChildCount(); i10++) {
                                View childAt = wmGalleryPreference.f15107a.getChildAt(i10);
                                if (childAt != null) {
                                    LinearLayout linearLayout2 = (LinearLayout) childAt.findViewById(R.id.watermark_items_container);
                                    TextView textView = (TextView) childAt.findViewById(R.id.watermark_group_name);
                                    if (linearLayout2 != null && textView != null) {
                                        boolean z7 = true;
                                        for (int i11 = 0; i11 < linearLayout2.getChildCount(); i11++) {
                                            View childAt2 = linearLayout2.getChildAt(i11);
                                            com.xiaomi.cam.watermark.b bVar = (com.xiaomi.cam.watermark.b) ((C3009B) arrayList.get(i10)).b.get(i11);
                                            if (childAt2 != null && bVar != null) {
                                                if (r.d(bVar)) {
                                                    childAt2.setAlpha(1.0f);
                                                    z7 = false;
                                                } else if (wmGalleryPreference.f15106Z) {
                                                    childAt2.setAlpha(0.4f);
                                                } else {
                                                    childAt2.setAlpha(0.3f);
                                                }
                                            }
                                        }
                                        if (!z7) {
                                            textView.setAlpha(1.0f);
                                        } else if (wmGalleryPreference.f15106Z) {
                                            textView.setAlpha(0.4f);
                                        } else {
                                            textView.setAlpha(0.3f);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                C3012E c3012e2 = C3012E.f26691a;
                C3012E.b(false);
                WmGalleryPreference wmGalleryPreference2 = this.f15100f0;
                if (wmGalleryPreference2 != null) {
                    wmGalleryPreference2.i();
                }
            }
            G4.a.b(bool.booleanValue() ? "on" : "off", "attr_watermark");
        } else {
            super.onPreferenceChange(preference, newValue);
        }
        return true;
    }

    @Override // com.android.camera.fragment.settings.CameraPreferenceFragment, com.android.camera.fragment.settings.BasePreferenceFragment, androidx.fragment.app.Fragment
    @SuppressLint({"ClassSimpleName"})
    public final void onResume() {
        WmGalleryPreference wmGalleryPreference;
        View view;
        super.onResume();
        Log.d("WmGalleryFragment", "onResume", new Object[0]);
        WmGalleryPreference wmGalleryPreference2 = this.f15100f0;
        if (wmGalleryPreference2 != null) {
            wmGalleryPreference2.d = this;
        }
        if (h.V0()) {
            g gVar = g.c.f3288a;
            gVar.e("WmGalleryFragment", this);
            gVar.d();
        }
        Context contextRequireContext = requireContext();
        l.e(contextRequireContext, "requireContext(...)");
        boolean z4 = d.c() && b.h(contextRequireContext) && o.Y();
        if (!this.f15101g0 && !l.a(this.f15102h0, Boolean.valueOf(z4))) {
            WmGalleryPreference wmGalleryPreference3 = this.f15100f0;
            if (wmGalleryPreference3 != null) {
                List<C3009B> listH = C3012E.f26691a.h();
                if (!z4) {
                    wmGalleryPreference3.f15104W = "";
                    wmGalleryPreference3.f15105Y = "";
                }
                Iterator it = ((ArrayList) listH).iterator();
                loop0: while (it.hasNext()) {
                    for (com.xiaomi.cam.watermark.b bVar : ((C3009B) it.next()).b) {
                        C1345e.a(bVar, z4);
                        View view2 = (View) wmGalleryPreference3.f15118o.get(bVar.z());
                        if (view2 == null) {
                            break loop0;
                        }
                        ImageView imageView = (ImageView) view2.findViewById(R.id.watermark_style_item_image);
                        if (imageView != null) {
                            imageView.setImageBitmap(bVar.t(wmGalleryPreference3.f15108c));
                        }
                    }
                }
            }
            this.f15102h0 = Boolean.valueOf(z4);
        }
        if (!this.f15101g0 && (wmGalleryPreference = this.f15100f0) != null) {
            C3012E c3012e = C3012E.f26691a;
            if (c3012e.a() != null && (view = (View) wmGalleryPreference.f15118o.get(c3012e.a().z())) != null) {
                WatermarkItemCheckBox watermarkItemCheckBox = wmGalleryPreference.f15111h;
                if (watermarkItemCheckBox != null) {
                    watermarkItemCheckBox.setChecked(false);
                    ((View) wmGalleryPreference.f15111h.getParent()).setContentDescription(wmGalleryPreference.getContext().getString(R.string.gww, wmGalleryPreference.f15112i, Integer.valueOf(wmGalleryPreference.f15114k)));
                }
                ImageView imageView2 = wmGalleryPreference.f15116m;
                if (imageView2 != null) {
                    imageView2.setVisibility(4);
                }
                WatermarkItemCheckBox watermarkItemCheckBox2 = (WatermarkItemCheckBox) view.findViewById(R.id.watermark_style_item_cb);
                watermarkItemCheckBox2.setChecked(true);
                ImageView imageView3 = (ImageView) view.findViewById(R.id.watermark_select_edit_iv);
                imageView3.setVisibility(0);
                wmGalleryPreference.f15115l = (ImageView) view.findViewById(R.id.watermark_style_item_image);
                Bitmap bitmapT = c3012e.a().t(wmGalleryPreference.f15108c);
                ImageView imageView4 = wmGalleryPreference.f15115l;
                if (imageView4 != null) {
                    imageView4.setImageBitmap(bitmapT);
                }
                wmGalleryPreference.f15111h = watermarkItemCheckBox2;
                wmGalleryPreference.f15116m = imageView3;
            }
        }
        WmGalleryPreference wmGalleryPreference4 = this.f15100f0;
        if (wmGalleryPreference4 != null) {
            k kVar = new k(wmGalleryPreference4);
            wmGalleryPreference4.f15126x = kVar;
            wmGalleryPreference4.f15122s.post(kVar);
        }
        this.f15101g0 = false;
    }

    @Override // androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        CheckBoxPreference checkBoxPreference = (CheckBoxPreference) findPreference("pref_watermark_switch_key");
        C3012E c3012e = C3012E.f26691a;
        Log.d("WmGalleryFragment", O.b("getEnableWatermark: ", C3012E.f()), new Object[0]);
        if (checkBoxPreference != null) {
            checkBoxPreference.setChecked(C3012E.f());
        }
    }

    @Override // com.android.camera.fragment.settings.CameraPreferenceFragment, com.android.camera.fragment.settings.BasePreferenceFragment
    public final void wc() {
        PreferenceCategory preferenceCategoryFb = Fb(-1, "category_watermark_switch");
        this.f15098d0 = preferenceCategoryFb;
        this.f14557w.addPreference(preferenceCategoryFb);
        Zb(this.f15098d0, "pref_watermark_switch_key", false, R.string.ghz).setVisible(false);
        PreferenceCategory preferenceCategoryFb2 = Fb(-1, "category_watermark_type");
        this.f15099e0 = preferenceCategoryFb2;
        this.f14557w.addPreference(preferenceCategoryFb2);
        WmGalleryPreference wmGalleryPreference = new WmGalleryPreference(requireContext(), null);
        this.f15100f0 = wmGalleryPreference;
        wmGalleryPreference.setEnabled(false);
        PreferenceCategory preferenceCategory = this.f15099e0;
        if (preferenceCategory != null) {
            WmGalleryPreference wmGalleryPreference2 = this.f15100f0;
            l.c(wmGalleryPreference2);
            preferenceCategory.addPreference(wmGalleryPreference2);
        }
    }

    @Override // com.android.camera.fragment.settings.CameraPreferenceFragment, com.android.camera.fragment.settings.BasePreferenceFragment
    public final void yh() {
        ah(this.f14557w, this);
    }
}
