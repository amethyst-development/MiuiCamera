package com.android.camera.fragment.settings.common;

import A.C0624s3;
import A.N;
import A.N2;
import A.U3;
import A.Y;
import A.b4;
import A.c4;
import A3.G;
import H2.g;
import Tb.e;
import Xb.C1113c;
import Xb.C1116f;
import Xb.p;
import Y9.d;
import Z.a;
import a0.C1155a;
import android.app.Application;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.collection.SimpleArrayMap;
import androidx.fragment.app.FragmentActivity;
import androidx.preference.Preference;
import androidx.preference.PreferenceCategory;
import androidx.preference.PreferenceGroup;
import androidx.preference.PreferenceScreen;
import com.android.camera.R;
import com.android.camera.WebViewActivity;
import com.android.camera.data.data.h;
import com.android.camera.data.data.l;
import com.android.camera.fragment.settings.CameraPreferenceFragment;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.ui.PreviewListPreference;
import com.xiaomi.cam.watermark.b;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.upgrade.preference.DrawablePreference;
import com.xiaomi.microfilm.vlog.vv.s;
import d0.j;
import e0.q;
import f0.C2300b;
import g0.C2619b;
import io.reactivex.disposables.Disposable;
import j0.C2784a;
import j6.C2797b;
import j6.C2802g;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import miuix.appcompat.app.AlertDialog;
import n9.C3012E;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class OtherSettingFragments extends CameraPreferenceFragment {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final ArrayList f14599f0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public PreferenceCategory f14600d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final c4 f14601e0 = new c4();

    public class a implements DialogInterface.OnDismissListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            ArrayList arrayList = OtherSettingFragments.f14599f0;
            OtherSettingFragments.this.f14576b0 = null;
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        f14599f0 = arrayList;
        arrayList.add("pref_camera_first_use_hint_shown_key");
        arrayList.add("pref_camera_confirm_location_shown_key");
        arrayList.add("pref_camera_first_ai_scene_use_hint_shown_key");
        arrayList.add("pref_camera_first_portrait_use_hint_shown_key");
        arrayList.add("pref_document_use_hint_shown");
        arrayList.add("pref_lpl_selector_use_hint_shown");
        arrayList.add("pref_camera_recordlocation_key");
    }

    public static void vi(boolean z4) {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap(8);
        map2.put("pref_camera_first_use_permission_shown_key", Boolean.valueOf(Z.a.f().g("pref_camera_first_use_permission_shown_key", true)));
        if (z4) {
            for (String str : f14599f0) {
                if (Z.a.f().e(str)) {
                    map2.put(str, Boolean.valueOf(Z.a.f().g(str, false)));
                }
            }
        }
        boolean z7 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.e.n0() != null) {
            map2.put("camera_mode_list_new", Boolean.TRUE);
        }
        map.put("global", map2);
        HashMap map3 = new HashMap(1);
        map3.put("pref_camera_first_use_hint_shown_key", (Boolean) d.a().a(Boolean.valueOf(c3593b.j0()), "pref_camera_first_use_hint_shown_key"));
        map.put("direct", map3);
        q qVarF = Z.a.f();
        Integer numValueOf = qVarF.e("pref_camera_global_guide_shown_key") ? Integer.valueOf(qVarF.i("pref_camera_global_guide_shown_key", -1)) : null;
        Integer numValueOf2 = qVarF.e("pref_camera_global_guide_count_key") ? Integer.valueOf(qVarF.i("pref_camera_global_guide_count_key", 0)) : null;
        q qVarF2 = Z.a.f();
        int i10 = qVarF2.f21573r;
        qVarF2.f21567l.clear();
        qVarF2.f21563h = false;
        com.android.camera.data.data.a aVar = new com.android.camera.data.data.a();
        HashMap<String, Object> map4 = qVarF2.f8516f.f8519c;
        Iterator it = new ArrayList(map4.keySet()).iterator();
        while (it.hasNext()) {
            Object obj = map4.get((String) it.next());
            if (obj instanceof l) {
                ((l) obj).clear(aVar);
            }
        }
        qVarF2.f();
        qVarF2.c();
        qVarF2.o(Global.getAppCurrentVersion(), "pref_version_key");
        boolean z10 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (Ag.a.d == null) {
            Ag.a.r();
        }
        qVarF2.q("pref_device_name_key", Ag.a.d);
        qVarF2.o(q.E(), "pref_open_more_mode_type");
        qVarF2.b();
        ((C2784a.C0314a) Z.a.h()).c(0, i10).A();
        ((C2784a.C0314a) Z.a.h()).c(1, i10).A();
        j jVarG = Z.a.g();
        jVarG.f();
        jVarG.c();
        jVarG.b();
        jVarG.z();
        C2619b c2619bJ = Z.a.j();
        c2619bJ.f();
        c2619bJ.c();
        c2619bJ.b();
        Z.a.i().z();
        SparseArray<SimpleArrayMap> sparseArray = ((C1155a) a.C0155a.f10402a.f10400a.f22313a).f10662a;
        if (sparseArray != null) {
            sparseArray.clear();
        }
        d.a().clear();
        qVarF.f();
        HashMap map5 = (HashMap) map.get("global");
        if (map5 != null) {
            for (String str2 : map5.keySet()) {
                qVarF.m(str2, ((Boolean) map5.get(str2)).booleanValue());
            }
        }
        HashMap map6 = (HashMap) map.get("direct");
        if (map6 != null) {
            for (String str3 : map6.keySet()) {
                d.a().b(str3, (Boolean) map6.get(str3));
            }
        }
        if (numValueOf != null) {
            qVarF.o(numValueOf.intValue(), "pref_camera_global_guide_shown_key");
        }
        if (numValueOf2 != null) {
            qVarF.o(numValueOf2.intValue(), "pref_camera_global_guide_count_key");
        }
        qVarF.b();
        C2300b c2300b = (C2300b) Z.a.i().v(C2300b.class);
        if (c2300b != null) {
            c2300b.f21785j = "";
        }
        g.c.f3288a.f();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            File file = C3012E.f26697j.toFile();
            if (file.exists()) {
                Y.c(file);
            }
            C3012E c3012e = C3012E.f26691a;
            c3012e.l();
            b bVarA = c3012e.a();
            if (bVarA != null) {
                bVarA.a();
                d.b().b("pref_watermark_clear_mivi_data_key", Boolean.FALSE);
            }
            Log.d("OtherSettingFragments", "initWmManager cost = " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
        } catch (Throwable th2) {
            Log.w("OtherSettingFragments", "resetCloudWatermarkData t: ", th2);
        }
        int[] iArr = C0624s3.a().f389a;
        iArr[0] = -1;
        iArr[6] = -1;
        Z.a.g().f20610m = false;
    }

    @Override // com.android.camera.fragment.settings.CameraPreferenceFragment, com.android.camera.fragment.settings.BasePreferenceFragment
    public final void Fh(PreferenceGroup preferenceGroup, SharedPreferences sharedPreferences) {
        PreferenceCategory preferenceCategory;
        Preference preferenceFindPreference;
        if (C1116f.n(requireActivity().getIntent()) && (preferenceCategory = this.f14600d0) != null && (preferenceFindPreference = preferenceCategory.findPreference("pref_privacy")) != null) {
            preferenceFindPreference.setEnabled(!C2802g.e());
        }
        super.Fh(preferenceGroup, sharedPreferences);
    }

    @Override // com.android.camera.fragment.settings.CameraPreferenceFragment, com.android.camera.fragment.settings.BasePreferenceFragment
    public final int mf() {
        return R.string.ges;
    }

    @Override // com.android.camera.fragment.settings.CameraPreferenceFragment, androidx.preference.Preference.OnPreferenceClickListener
    public final boolean onPreferenceClick(@NonNull Preference preference) {
        byte[] bArrJ;
        int i10 = 3;
        String key = preference.getKey();
        if (TextUtils.isEmpty(key)) {
            return true;
        }
        LogU.i("OtherSettingFragments", "onPreferenceClick: key=" + key);
        key.getClass();
        switch (key) {
            case "pref_privacy":
                if (C2797b.f22983a && (bArrJ = C1113c.j(Global.getApplication(), "debug.info")) != null) {
                    String strReplace = new String(bArrJ).replace('\n', ' ');
                    Log.d("OtherSettingFragments", N2.g(" miuicamera apk : ", strReplace), new Object[0]);
                    b4.e(Global.getApplication(), strReplace, false);
                }
                FragmentActivity activity = getActivity();
                Locale locale = Locale.getDefault();
                String language = locale.getLanguage();
                String country = locale.getCountry();
                String strG = "https://privacy.mi.com/all/";
                if (!TextUtils.isEmpty(language) && !TextUtils.isEmpty(country)) {
                    strG = N.g("https://privacy.mi.com/all/", language, "_", country);
                }
                try {
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setData(Uri.parse(strG));
                    activity.startActivity(intent);
                    break;
                } catch (ActivityNotFoundException unused) {
                    Intent intent2 = new Intent();
                    intent2.setClass(activity, WebViewActivity.class);
                    intent2.putExtra("cta_url", strG);
                    activity.startActivity(intent2);
                }
                G4.a.b(null, "attr_privacy");
                return true;
            case "pref_upgrade":
                PreferenceScreen preferenceScreen = this.f14557w;
                c4 c4Var = this.f14601e0;
                c4Var.f275a = preferenceScreen;
                Disposable disposable = Tb.j.f8534a;
                Tb.j.a(Global.getApplication(), Tb.a.b, getChildFragmentManager(), "OtherSettingFragments", c4Var);
                G4.a.b(null, "attr_upgrade");
                return true;
            case "pref_restore":
                if (this.f14576b0 != null) {
                    return true;
                }
                G4.a.b(null, "attr_restore");
                AlertDialog alertDialogB = p.b(getContext(), getString(R.string.fdv), getString(R.string.fdu), getString(android.R.string.ok), new miuix.appcompat.internal.app.widget.a(this, i10), null, null, getString(android.R.string.cancel), new G(4));
                this.f14576b0 = alertDialogB;
                alertDialogB.setOnDismissListener(new a());
                return true;
            case "pref_auto_boot":
                if (C2802g.d()) {
                    AlertDialog alertDialogB2 = p.b(getActivity(), null, getActivity().getString(R.string.fni), getActivity().getString(R.string.frp), new s(this, 13), null, null, getActivity().getString(R.string.ffo), new U3(this, 22));
                    this.f14575a0 = alertDialogB2;
                    alertDialogB2.setCanceledOnTouchOutside(false);
                } else {
                    G4.a.b(null, "attr_auto_boot");
                    startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + getActivity().getPackageName())));
                    this.f14555Y = true;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // com.android.camera.fragment.settings.CameraPreferenceFragment, com.android.camera.fragment.settings.BasePreferenceFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (TextUtils.isEmpty(Z.a.f().l("pref_camera_antibanding_key", null))) {
            zh();
        }
    }

    @Override // com.android.camera.fragment.settings.CameraPreferenceFragment, miuix.preference.PreferenceFragment, androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        this.f14601e0.f275a = null;
    }

    @Override // com.android.camera.fragment.settings.CameraPreferenceFragment, com.android.camera.fragment.settings.BasePreferenceFragment
    public final void wc() {
        PreferenceCategory preferenceCategoryFb = Fb(-1, "category_other_setting");
        this.f14600d0 = preferenceCategoryFb;
        this.f14557w.addPreference(preferenceCategoryFb);
        if (!C3594c.f29867m) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.w();
            Zc(this.f14600d0, "pref_auto_boot", R.string.g5e, R.string.g5f);
        }
        boolean z7 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.H0()) {
            ac(this.f14600d0, "pref_camera_proximity_lock_key", true, R.string.gao, R.string.gan);
        }
        c3593b.v();
        ud(this.f14600d0, "pref_camera_antibanding_key", R.string.g5m, R.string.g5v, R.array.df, R.array.dg);
        if (c3593b.j0()) {
            Zc(this.f14600d0, "pref_privacy", R.string.geu, -1);
        }
        c3593b.w();
        c3593b.v();
        PreferenceCategory preferenceCategory = this.f14600d0;
        Disposable disposable = Tb.j.f8534a;
        Application context = Global.getApplication();
        kotlin.jvm.internal.l.f(context, "context");
        DrawablePreference drawablePreference = new DrawablePreference(context, null, 6, 0);
        drawablePreference.setKey("pref_upgrade");
        drawablePreference.setPersistent(false);
        drawablePreference.setTitle(context.getString(e.update_check));
        int i10 = e.update_check_title;
        String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        if (str == null) {
            str = "null";
        }
        drawablePreference.setSummary(context.getString(i10, str));
        Tb.j.d(context, drawablePreference);
        preferenceCategory.addPreference(drawablePreference);
        Zc(this.f14600d0, "pref_restore", R.string.fdv, -1);
    }

    @Override // com.android.camera.fragment.settings.CameraPreferenceFragment, com.android.camera.fragment.settings.BasePreferenceFragment
    public final void yh() {
        ah(this.f14557w, this);
        Preference preferenceFindPreference = this.f14557w.findPreference("pref_auto_boot");
        if (preferenceFindPreference != null) {
            preferenceFindPreference.setOnPreferenceClickListener(this);
        }
        Preference preferenceFindPreference2 = this.f14557w.findPreference("pref_privacy");
        if (preferenceFindPreference2 != null) {
            preferenceFindPreference2.setOnPreferenceClickListener(this);
        }
        Disposable disposable = Tb.j.f8534a;
        boolean zB = Tb.j.b(requireContext());
        Preference preferenceFindPreference3 = this.f14557w.findPreference("pref_upgrade");
        if (zB && preferenceFindPreference3 != null) {
            preferenceFindPreference3.setOnPreferenceClickListener(this);
        }
        Preference preferenceFindPreference4 = this.f14557w.findPreference("pref_restore");
        if (preferenceFindPreference4 != null) {
            preferenceFindPreference4.setOnPreferenceClickListener(this);
        }
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment
    public final void zh() {
        PreviewListPreference previewListPreference = (PreviewListPreference) this.f14557w.findPreference("pref_camera_antibanding_key");
        if (previewListPreference != null) {
            String strO = h.o();
            previewListPreference.setValue(strO);
            previewListPreference.setDefaultValue(strO);
        }
    }
}
