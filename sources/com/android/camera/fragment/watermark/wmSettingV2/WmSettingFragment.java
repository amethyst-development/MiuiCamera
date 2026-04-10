package com.android.camera.fragment.watermark.wmSettingV2;

import A.C0574i2;
import A.C0580j3;
import A.C0594m2;
import A.C0644w3;
import A.I3;
import A.N1;
import A.O1;
import A.RunnableC0578j1;
import A.Z;
import A.b4;
import A3.C2;
import H2.g;
import I2.A;
import I2.C;
import I2.E;
import I2.F;
import I2.G;
import I2.InterfaceC0884a;
import I2.n;
import I2.o;
import I2.p;
import I2.q;
import I2.r;
import I2.s;
import I2.w;
import K2.m;
import L2.e;
import N3.d;
import S3.g;
import V3.v1;
import Xb.C1111a;
import Xb.C1116f;
import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.location.Location;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.preference.CheckBoxPreference;
import androidx.preference.Preference;
import androidx.preference.PreferenceCategory;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.result.ActivityResultLauncher;
import androidx.view.result.contract.ActivityResultContracts;
import b3.C1344d;
import b3.C1345e;
import com.android.camera.R;
import com.android.camera.data.data.h;
import com.android.camera.fragment.settings.CameraPreferenceFragment;
import com.android.camera.fragment.watermark.wmSettingV2.WmSettingFragment;
import com.android.camera.fragment.watermark.wmSettingV2.custom.WmCustomTextActivity;
import com.android.camera.fragment.watermark.wmSettingV2.preference.WmBackgroundPreference;
import com.android.camera.fragment.watermark.wmSettingV2.preference.WmBorderLocationPreference;
import com.android.camera.fragment.watermark.wmSettingV2.preference.WmIconPreference;
import com.android.camera.fragment.watermark.wmSettingV2.preference.WmLayoutTypePreference;
import com.android.camera.fragment.watermark.wmSettingV2.preference.WmProviderPreference;
import com.android.camera.fragment.watermark.wmSettingV2.preference.WmReminderPreference;
import com.android.camera.fragment.watermark.wmSettingV2.preference.WmScaledSliderPreference;
import com.android.camera.fragment.watermark.wmSettingV2.preference.WmSignaturePreference;
import com.android.camera.fragment.watermark.wmSettingV2.preference.WmTransparencySliderPreference;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.ui.PreviewListPreference;
import com.android.camera.ui.ValuePreference;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.basic.Global;
import f0.C2300b;
import j6.C2802g;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BiConsumer;
import kotlin.jvm.internal.l;
import ma.C2972a;
import miuix.appcompat.app.AlertDialog;
import miuix.preference.TextPreference;
import miuix.visual.check.VisualCheckBox;
import miuix.visual.check.VisualCheckGroup;
import n9.C3012E;
import n9.I;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class WmSettingFragment extends CameraPreferenceFragment implements v1, F2.a {

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public static final /* synthetic */ int f15131B0 = 0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public PreferenceCategory f15133d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public PreferenceCategory f15134e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public PreferenceCategory f15135f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public PreferenceCategory f15136g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public WmIconPreference f15137h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public WmSignaturePreference f15138i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public AlertDialog f15139j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public boolean f15140k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public boolean f15141l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public InterfaceC0884a f15142m0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public boolean f15146q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f15147r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public String f15148s0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public G f15150u0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public String f15143n0 = "";

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public String f15144o0 = "";

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final com.xiaomi.cam.watermark.b f15145p0 = C3012E.f26691a.a();

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public final Handler f15149t0 = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public int f15151v0 = -1;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public int f15152w0 = -1;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public final ActivityResultLauncher<Intent> f15153x0 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new C0580j3(this, 1));

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final ActivityResultLauncher<Intent> f15154y0 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new p(this, 0));

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final ActivityResultLauncher<Intent> f15155z0 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new N1(this));

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public final ActivityResultLauncher<Intent> f15132A0 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new q(this));

    public class a implements m.a {
        public a() {
        }

        @Override // K2.m.a
        public final void a(Uri uri) {
            WmSettingFragment wmSettingFragment = WmSettingFragment.this;
            WmIconPreference wmIconPreference = wmSettingFragment.f15137h0;
            wmIconPreference.getClass();
            VisualCheckBox visualCheckBoxH = wmIconPreference.h(uri);
            VisualCheckGroup visualCheckGroup = wmIconPreference.f15229c;
            if (visualCheckGroup == null) {
                l.n("watermarkIconContainer");
                throw null;
            }
            int childCount = visualCheckGroup.getChildCount() - 1;
            VisualCheckGroup visualCheckGroup2 = wmIconPreference.f15229c;
            if (visualCheckGroup2 == null) {
                l.n("watermarkIconContainer");
                throw null;
            }
            visualCheckGroup2.addView(visualCheckBoxH, childCount);
            VisualCheckGroup visualCheckGroup3 = wmIconPreference.f15229c;
            if (visualCheckGroup3 == null) {
                l.n("watermarkIconContainer");
                throw null;
            }
            visualCheckGroup3.getViewTreeObserver().addOnGlobalLayoutListener(new e(wmIconPreference));
            visualCheckBoxH.setChecked(true);
            G4.a.h("image_save", wmSettingFragment.f15145p0.l().f28812c.a());
        }
    }

    public class b implements m.a {
        public b() {
        }

        @Override // K2.m.a
        public final void a(Uri uri) {
            WmSettingFragment wmSettingFragment = WmSettingFragment.this;
            wmSettingFragment.f15138i0.i(uri);
            G4.a.h("signature_photo_save", wmSettingFragment.f15145p0.l().f28812c.a());
        }
    }

    public static void vi(WmSettingFragment wmSettingFragment, int i10, TimeUnit timeUnit) {
        wmSettingFragment.getClass();
        boolean zEquals = timeUnit.equals(TimeUnit.SECONDS);
        com.xiaomi.cam.watermark.b bVar = wmSettingFragment.f15145p0;
        if (zEquals) {
            if (wmSettingFragment.f15151v0 != i10) {
                bVar.a0(System.currentTimeMillis());
                wmSettingFragment.f15142m0.T4(false);
                return;
            }
            return;
        }
        if (!timeUnit.equals(TimeUnit.MINUTES) || wmSettingFragment.f15152w0 == i10) {
            return;
        }
        bVar.a0(System.currentTimeMillis());
        wmSettingFragment.f15142m0.T4(false);
    }

    public final void Ai(String str) {
        PreviewListPreference previewListPreference = (PreviewListPreference) findPreference(str);
        String str2 = previewListPreference.f26232h;
        previewListPreference.setValue("");
        previewListPreference.setValue(str2);
    }

    public final void Bi(int i10, String str) {
        Log.d("WmSettingFragment", "addressValue:" + str + ", addressType:" + i10, new Object[0]);
        ValuePreference valuePreference = (ValuePreference) findPreference("pref_watermark_punch_in_location_key");
        com.xiaomi.cam.watermark.b bVar = this.f15145p0;
        boolean zEquals = bVar.f18248f.m().equals("location_off");
        if (valuePreference != null) {
            valuePreference.setText((str.isEmpty() || zEquals) ? yi(R.string.gcr) : str);
            if (str.isEmpty() || zEquals) {
                bVar.h(false);
            } else if (i10 >= 1) {
                bVar.P(Global.getApplication(), i10, str);
            }
            this.f15142m0.T4(false);
        }
        C2300b c2300b = (C2300b) Z.a.i().v(C2300b.class);
        if (c2300b != null) {
            c2300b.f21785j = str;
        }
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment
    public final boolean Cf() {
        return false;
    }

    public final void Ci(String str) {
        C1344d.a aVarA = C1344d.a();
        this.f15145p0.T(aVarA.f11348a, 200, str, "1/1000", aVarA.b);
        C3593b c3593b = C3593b.C0436b.f29857a;
        String strP = c3593b.p();
        String strQ = c3593b.q();
        com.xiaomi.cam.watermark.b bVar = this.f15145p0;
        bVar.Y(strP, strQ);
        bVar.X(System.currentTimeMillis(), str);
    }

    public final void Di() {
        FragmentActivity activity = getActivity();
        if (activity != null && C2802g.d()) {
            this.f14555Y = true;
            C2802g.b(activity).subscribe(new C0574i2(this, 1), new w());
            activity.setShowWhenLocked(false);
        } else {
            N3.a aVarRf = rf();
            if (aVarRf != null) {
                d.m(aVarRf.G6(this), this);
            }
        }
    }

    public final void Ei() {
        com.xiaomi.cam.watermark.b bVar = this.f15145p0;
        if (bVar.o().equals("location_address_list")) {
            int iJ = bVar.f18248f.j();
            Log.d("WmSettingFragment", C0644w3.i("updateTagAddressData->addressType:", iJ), new Object[0]);
            String strD = C1345e.d(iJ, true);
            if (!this.f15146q0) {
                Bi(-1, "");
            } else {
                Log.d("WmSettingFragment", "updateTagAddressData->address:".concat(strD), new Object[0]);
                Bi(iJ, strD);
            }
        }
    }

    @Override // com.android.camera.fragment.settings.CameraPreferenceFragment, N3.c
    public final void T(String str) {
        if (this.f15139j0 != null) {
            return;
        }
        if (C2802g.d()) {
            this.f15139j0 = Xb.p.b(getActivity(), null, yi(R.string.frc), yi(R.string.frp), new I2.m(this, 0), null, null, yi(R.string.ffo), new n(this, 0));
        } else {
            this.f15139j0 = Xb.p.b(getContext(), null, yi(R.string.fre), yi(R.string.frn), new o(this, 0), null, null, yi(R.string.ffo), new C2(this, 3));
        }
        this.f15139j0.setCanceledOnTouchOutside(false);
    }

    @Override // F2.a
    public final void Z6() {
        String str;
        Application context = Global.getApplication();
        l.f(context, "context");
        this.f15146q0 = d.c() && q3.b.h(context) && com.android.camera.data.data.o.Y();
        Log.d("WmSettingFragment", "onPunchInLocationChanged->isAllowShowLocation->" + this.f15146q0, new Object[0]);
        if (this.f15146q0) {
            if (this.f15145p0.o().equals("location_address_list")) {
                Ei();
                return;
            }
            Location locationB = q3.b.j().f27599a.b();
            if (locationB == null) {
                Log.d("WmSettingFragment", "updateLocationData->currentLocation is null!", new Object[0]);
            }
            this.f15143n0 = C2972a.d(locationB);
            l.f(Global.getApplication(), "context");
            if (locationB == null) {
                Log.w("LocationUtil", "getNormalLocationAddress->location is null!", new Object[0]);
                str = "";
            } else {
                str = g.c.f3288a.f3280a;
                l.e(str, "getLocationAddress(...)");
                Log.d("LocationUtil", "getNormalLocationAddress: address is ".concat(str), new Object[0]);
            }
            this.f15144o0 = str;
            if (this.f15143n0 == null) {
                Log.d("WmSettingFragment", "updateLocationData->locationLatlng or locationAddress is null!", new Object[0]);
                return;
            }
            Log.d("WmSettingFragment", "updateLocationData->Latlng:" + this.f15143n0 + ", address:" + this.f15144o0, new Object[0]);
            if (this.f15146q0) {
                this.f15145p0.Q(Global.getApplication(), this.f15143n0, this.f15144o0);
            } else {
                this.f15145p0.h(false);
            }
            if (this.f15145p0.y()) {
                this.f15145p0.f18248f.o().forEach(new BiConsumer() { // from class: I2.z
                    @Override // java.util.function.BiConsumer
                    public final void accept(Object obj, Object obj2) {
                        String str2 = (String) obj;
                        String str3 = (String) obj2;
                        int i10 = WmSettingFragment.f15131B0;
                        WmSettingFragment wmSettingFragment = this.f3691a;
                        wmSettingFragment.getClass();
                        String strSubstring = str2.substring(str2.lastIndexOf(95) + 1);
                        boolean z4 = wmSettingFragment.f15146q0;
                        com.xiaomi.cam.watermark.b bVar = wmSettingFragment.f15145p0;
                        if (z4 && (str3.equals("location_latlng") || str3.equals("location_address"))) {
                            bVar.U(Global.getApplication(), strSubstring, wmSettingFragment.f15143n0, wmSettingFragment.f15144o0);
                            return;
                        }
                        if (wmSettingFragment.f15146q0) {
                            return;
                        }
                        if (str3.equals("off") || str3.equals("location_latlng") || str3.equals("location_address")) {
                            bVar.i(strSubstring, false);
                        }
                    }
                });
            }
            InterfaceC0884a interfaceC0884a = this.f15142m0;
            if (interfaceC0884a != null) {
                interfaceC0884a.T4(false);
            }
        }
    }

    @Override // V3.v1
    public final void dh(String str) {
        com.xiaomi.cam.watermark.b bVar = this.f15145p0;
        if (str == null) {
            ValuePreference valuePreference = (ValuePreference) findPreference("pref_watermark_custom_text_key");
            if (valuePreference == null) {
                return;
            }
            String strC = bVar.f18248f.c();
            bVar.M(requireContext(), strC);
            valuePreference.setText(strC);
        } else {
            bVar.S(requireContext(), str, bVar.f18248f.n(str));
        }
        this.f15142m0.T4(true);
    }

    @Override // com.android.camera.fragment.settings.CameraPreferenceFragment, com.android.camera.fragment.settings.BasePreferenceFragment
    public final int mf() {
        return R.string.ghy;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: android.content.Context */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public final void onAttach(@NonNull Context context) {
        super.onAttach(context);
        Log.d("WmSettingFragment", "onAttach", new Object[0]);
        if (!(context instanceof InterfaceC0884a)) {
            throw new ClassCastException(context + " must implement OnWmSettingPreviewListener");
        }
        this.f15142m0 = (InterfaceC0884a) context;
        G g2 = new G(this, 0);
        this.f15150u0 = g2;
        this.f15149t0.post(g2);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        unRegisterProtocol();
        PreferenceCategory preferenceCategory = this.f15134e0;
        if (preferenceCategory != null) {
            preferenceCategory.removeAll();
            this.f15134e0 = null;
        }
        PreferenceCategory preferenceCategory2 = this.f15135f0;
        if (preferenceCategory2 != null) {
            preferenceCategory2.removeAll();
            this.f15135f0 = null;
        }
        PreferenceCategory preferenceCategory3 = this.f15136g0;
        if (preferenceCategory3 != null) {
            preferenceCategory3.removeAll();
            this.f15136g0 = null;
        }
        this.f15141l0 = false;
        this.f15142m0 = null;
        G g2 = this.f15150u0;
        if (g2 != null) {
            this.f15149t0.removeCallbacks(g2);
            this.f15150u0 = null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0087  */
    @Override // com.android.camera.fragment.settings.CameraPreferenceFragment, com.android.camera.fragment.settings.BasePreferenceFragment, androidx.preference.Preference.OnPreferenceChangeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onPreferenceChange(Preference preference, Object obj) {
        boolean z4;
        com.xiaomi.cam.watermark.b bVar;
        String key = preference.getKey();
        LogU.i("WmSettingFragment", "onPreferenceChange: key=" + key + ", newValue=" + obj);
        if (TextUtils.isEmpty(key)) {
            return true;
        }
        z4 = obj instanceof String;
        bVar = this.f15145p0;
        if (z4 && obj.equals(SessionDescription.SUPPORTED_SDP_VERSION)) {
            if (!bVar.E()) {
                Ai(key);
                b4.c(getContext(), R.string.gjz, false);
                return false;
            }
        } else if ((obj instanceof Boolean) && !((Boolean) obj).booleanValue() && !bVar.E()) {
            b4.c(getContext(), R.string.gjz, false);
            return false;
        }
        key.getClass();
        switch (key) {
            case "pref_dynamic_background_key":
                if (obj instanceof Boolean) {
                    G4.a.h(((Boolean) obj).booleanValue() ? "live_background_on" : "live_background_off", bVar.l().f28812c.a());
                    break;
                }
                break;
            case "pref_watermark_position_key":
                if (z4) {
                    String str = (String) obj;
                    str.getClass();
                    switch (str) {
                        case "0":
                            bVar.h(false);
                            bVar.R("location_off");
                            G4.a.h("location_off", bVar.l().f28812c.a());
                            break;
                        case "1":
                            this.f15147r0 = 1;
                            G4.a.h("location_latitude_longitude", bVar.l().f28812c.a());
                            if (!d.c()) {
                                Di();
                                Ai(key);
                                return false;
                            }
                            if (!q3.b.h(requireContext())) {
                                I3.a(requireActivity(), new O1(this, 7));
                                Ai(key);
                                return false;
                            }
                            if (!Eh.a.d()) {
                                b4.c(getContext(), R.string.giv, false);
                            }
                            com.android.camera.data.data.o.F0(true);
                            Context context = requireContext();
                            l.f(context, "context");
                            this.f15146q0 = d.c() && q3.b.h(context) && com.android.camera.data.data.o.Y();
                            bVar.R("location_latlng");
                            xi();
                            bVar.Q(Global.getApplication(), this.f15143n0, this.f15144o0);
                            break;
                            break;
                        case "2":
                            this.f15147r0 = 2;
                            G4.a.h("location_poi", bVar.l().f28812c.a());
                            if (!d.c()) {
                                Di();
                                Ai(key);
                                return false;
                            }
                            if (!q3.b.h(requireContext())) {
                                I3.a(requireActivity(), new I2.l(this, 1));
                                Ai(key);
                                return false;
                            }
                            if (!Eh.a.d()) {
                                b4.c(getContext(), R.string.giv, false);
                            }
                            com.android.camera.data.data.o.F0(true);
                            Context context2 = requireContext();
                            l.f(context2, "context");
                            this.f15146q0 = d.c() && q3.b.h(context2) && com.android.camera.data.data.o.Y();
                            bVar.R("location_address");
                            xi();
                            bVar.Q(Global.getApplication(), this.f15143n0, this.f15144o0);
                            break;
                            break;
                        default:
                            Log.d("WmSettingFragment", C0594m2.e(obj, "onPreferenceChange: KEY_WATERMARK_POSITION error value: "), new Object[0]);
                            break;
                    }
                }
                break;
            case "pref_watermark_mix_text_1_key":
                this.f15148s0 = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
                if (z4) {
                    String str2 = (String) obj;
                    str2.getClass();
                    switch (str2) {
                        case "0":
                            bVar.i(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, false);
                            bVar.W(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, "off");
                            G4.a.h("customization_options1_off", bVar.l().f28812c.a());
                            Ci(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
                            break;
                        case "1":
                            bVar.i(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, true);
                            bVar.W(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, "time");
                            G4.a.h("customization_options1_time", bVar.l().f28812c.a());
                            Ci(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
                            break;
                        case "2":
                            this.f15147r0 = 4;
                            if (!d.c()) {
                                Di();
                                Ai(key);
                                return false;
                            }
                            if (!q3.b.h(requireContext())) {
                                I3.a(requireActivity(), new n(this, 1));
                                Ai(key);
                                return false;
                            }
                            if (!Eh.a.d()) {
                                b4.c(getContext(), R.string.giv, false);
                            }
                            com.android.camera.data.data.o.F0(true);
                            Context context3 = requireContext();
                            l.f(context3, "context");
                            this.f15146q0 = d.c() && q3.b.h(context3) && com.android.camera.data.data.o.Y();
                            xi();
                            bVar.W(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, "location_latlng");
                            bVar.V(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, "location_latlng");
                            bVar.U(Global.getApplication(), IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, this.f15143n0, this.f15144o0);
                            G4.a.h("customization_options1_latitude_longitude", bVar.l().f28812c.a());
                            Ci(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
                            break;
                            break;
                        case "4":
                            bVar.i(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, true);
                            bVar.W(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, "exif");
                            G4.a.h("customization_options1_lens_parameter", bVar.l().f28812c.a());
                            Ci(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
                            break;
                        default:
                            Ci(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
                            break;
                    }
                }
                break;
            case "pref_watermark_mix_text_2_key":
                this.f15148s0 = ExifInterface.GPS_MEASUREMENT_2D;
                if (z4) {
                    String str3 = (String) obj;
                    str3.getClass();
                    switch (str3) {
                        case "0":
                            bVar.i(ExifInterface.GPS_MEASUREMENT_2D, false);
                            bVar.W(ExifInterface.GPS_MEASUREMENT_2D, "off");
                            G4.a.h("customization_options2_off", bVar.l().f28812c.a());
                            Ci(ExifInterface.GPS_MEASUREMENT_2D);
                            break;
                        case "1":
                            bVar.i(ExifInterface.GPS_MEASUREMENT_2D, true);
                            bVar.W(ExifInterface.GPS_MEASUREMENT_2D, "time");
                            G4.a.h("customization_options2_time", bVar.l().f28812c.a());
                            Ci(ExifInterface.GPS_MEASUREMENT_2D);
                            break;
                        case "2":
                            this.f15147r0 = 4;
                            if (!d.c()) {
                                Di();
                                Ai(key);
                                return false;
                            }
                            if (!q3.b.h(requireContext())) {
                                I3.a(requireActivity(), new o(this, 1));
                                Ai(key);
                                return false;
                            }
                            if (!Eh.a.d()) {
                                b4.c(getContext(), R.string.giv, false);
                            }
                            com.android.camera.data.data.o.F0(true);
                            Context context4 = requireContext();
                            l.f(context4, "context");
                            this.f15146q0 = d.c() && q3.b.h(context4) && com.android.camera.data.data.o.Y();
                            xi();
                            bVar.W(ExifInterface.GPS_MEASUREMENT_2D, "location_latlng");
                            bVar.V(ExifInterface.GPS_MEASUREMENT_2D, "location_latlng");
                            bVar.U(Global.getApplication(), ExifInterface.GPS_MEASUREMENT_2D, this.f15143n0, this.f15144o0);
                            G4.a.h("customization_options2_latitude_longitude", bVar.l().f28812c.a());
                            Ci(ExifInterface.GPS_MEASUREMENT_2D);
                            break;
                            break;
                        case "4":
                            bVar.i(ExifInterface.GPS_MEASUREMENT_2D, true);
                            bVar.W(ExifInterface.GPS_MEASUREMENT_2D, "exif");
                            G4.a.h("customization_options2_lens_parameter", bVar.l().f28812c.a());
                            Ci(ExifInterface.GPS_MEASUREMENT_2D);
                            break;
                        default:
                            Ci(ExifInterface.GPS_MEASUREMENT_2D);
                            break;
                    }
                }
                break;
            case "pref_photo_parameter_key":
                if (obj instanceof Boolean) {
                    Boolean bool = (Boolean) obj;
                    bVar.g(bool.booleanValue());
                    G4.a.h(bool.booleanValue() ? "lens_parameters_on" : "lens_parameters_off", bVar.l().f28812c.a());
                    break;
                }
                break;
            case "pref_watermark_latlng_switch_key":
                this.f15147r0 = 3;
                if (obj instanceof Boolean) {
                    if (!((Boolean) obj).booleanValue()) {
                        bVar.h(false);
                        G4.a.h("latitude_longitude_off", bVar.l().f28812c.a());
                        bVar.R("location_off");
                    } else {
                        if (!d.c()) {
                            Di();
                            ((CheckBoxPreference) findPreference(key)).setChecked(false);
                            return false;
                        }
                        if (!q3.b.h(requireContext())) {
                            I3.a(requireActivity(), new I2.m(this, 1));
                            ((CheckBoxPreference) findPreference(key)).setChecked(false);
                            return false;
                        }
                        if (!Eh.a.d()) {
                            b4.c(getContext(), R.string.giv, false);
                        }
                        G4.a.h("latitude_longitude_on", bVar.l().f28812c.a());
                        com.android.camera.data.data.o.F0(true);
                        Context context5 = requireContext();
                        l.f(context5, "context");
                        this.f15146q0 = d.c() && q3.b.h(context5) && com.android.camera.data.data.o.Y();
                        bVar.R("location_latlng_switch");
                        xi();
                        bVar.Q(Global.getApplication(), this.f15143n0, this.f15144o0);
                    }
                    break;
                }
                break;
            case "pref_time_watermark_key":
                if (obj instanceof Boolean) {
                    Boolean bool2 = (Boolean) obj;
                    bVar.k(bool2.booleanValue());
                    G4.a.h(bool2.booleanValue() ? "time_on" : "time_off", bVar.l().f28812c.a());
                    break;
                }
                break;
            case "pref_dualcamera_watermark_key":
                if (obj instanceof Boolean) {
                    Boolean bool3 = (Boolean) obj;
                    bVar.j(bool3.booleanValue());
                    G4.a.h(bool3.booleanValue() ? "device_on" : "device_off", bVar.l().f28812c.a());
                    break;
                }
                break;
        }
        this.f15142m0.T4(true);
        super.onPreferenceChange(preference, obj);
        return true;
    }

    @Override // com.android.camera.fragment.settings.CameraPreferenceFragment, androidx.preference.Preference.OnPreferenceClickListener
    public final boolean onPreferenceClick(@NonNull Preference preference) {
        String key = preference.getKey();
        LogU.i("WmSettingFragment", "onPreferenceClick: key=" + key);
        key.getClass();
        if (key.equals("pref_watermark_custom_text_key")) {
            C1111a.b(requireActivity(), WmCustomTextActivity.class);
        } else if (key.equals("pref_watermark_punch_in_location_key")) {
            if (!d.c()) {
                Di();
                return false;
            }
            if (!q3.b.j().b) {
                I3.a(requireActivity(), new I2.l(this, 0));
            } else if (!this.f15140k0) {
                g gVar = g.c.f3288a;
                if (gVar.e == null) {
                    gVar.e = new ArrayList<>(16);
                }
                final ArrayList<String> arrayList = gVar.e;
                boolean zIsEmpty = arrayList.isEmpty();
                com.xiaomi.cam.watermark.b bVar = this.f15145p0;
                if (zIsEmpty) {
                    Bi(-1, "");
                    b4.c(getContext(), this.f15141l0 ? R.string.gkj : R.string.f03, false);
                    Bi(-1, C1345e.d(bVar.f18248f.j(), true));
                    this.f15141l0 = true;
                } else {
                    final int iJ = bVar.f18248f.j();
                    if (bVar.f18248f.m().equals("location_off")) {
                        iJ = 0;
                    } else {
                        String strD = C1345e.d(iJ, true);
                        C2300b c2300b = (C2300b) Z.a.i().v(C2300b.class);
                        if (c2300b != null) {
                            c2300b.f21785j = strD;
                        }
                        for (int i10 = 0; i10 < arrayList.size(); i10++) {
                            if (strD.equals(arrayList.get(i10))) {
                                iJ = i10 + 1;
                            }
                        }
                    }
                    Log.d("WmSettingFragment", C0644w3.i("showLocationDialog: init selectPos -> ", iJ), new Object[0]);
                    String[] strArr = new String[arrayList.size() + 1];
                    System.arraycopy(arrayList.toArray(new String[0]), 0, strArr, 1, arrayList.size());
                    strArr[0] = yi(R.string.gcr);
                    AlertDialog.a aVar = new AlertDialog.a(getActivity());
                    aVar.H(R.string.f01);
                    final AtomicInteger atomicInteger = new AtomicInteger();
                    atomicInteger.set(-1);
                    aVar.G(strArr, iJ, new r(atomicInteger, 0));
                    aVar.s(R.string.gm_, new s());
                    aVar.B(R.string.fg5, new DialogInterface.OnClickListener() { // from class: I2.t
                        /* JADX WARN: Removed duplicated region for block: B:27:0x00c1  */
                        @Override // android.content.DialogInterface.OnClickListener
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final void onClick(DialogInterface dialogInterface, int i11) {
                            String strM;
                            int i12 = WmSettingFragment.f15131B0;
                            WmSettingFragment wmSettingFragment = this.f3684a;
                            wmSettingFragment.getClass();
                            StringBuilder sb2 = new StringBuilder("showLocationDialog: mSelectedTag -> ");
                            AtomicInteger atomicInteger2 = atomicInteger;
                            sb2.append(atomicInteger2);
                            sb2.append(", finalSelectPos -> ");
                            int i13 = iJ;
                            sb2.append(i13);
                            Log.d("WmSettingFragment", sb2.toString(), new Object[0]);
                            int i14 = atomicInteger2.get();
                            ArrayList arrayList2 = arrayList;
                            com.xiaomi.cam.watermark.b bVar2 = wmSettingFragment.f15145p0;
                            if (i14 > 0 && atomicInteger2.get() - 1 < arrayList2.size()) {
                                strM = (String) arrayList2.get(atomicInteger2.get() - 1);
                                bVar2.R("location_address_list");
                                G4.a.h("poi_on", bVar2.l().f28812c.a());
                            } else if (atomicInteger2.get() > 0 && i13 != 0 && atomicInteger2.get() - 1 < arrayList2.size()) {
                                strM = (String) arrayList2.get(i13 - 1);
                                bVar2.R("location_address_list");
                            } else if (atomicInteger2.get() < 0) {
                                strM = com.android.camera.data.data.v.m();
                            } else {
                                ValuePreference valuePreference = (ValuePreference) wmSettingFragment.findPreference("pref_watermark_punch_in_location_key");
                                if (valuePreference == null) {
                                    bVar2.R("location_off");
                                    G4.a.h("poi_off", bVar2.l().f28812c.a());
                                    strM = "";
                                } else {
                                    TextPreference.a aVar2 = valuePreference.f26381g;
                                    if (!(aVar2 != null ? aVar2.a() : valuePreference.f26380f).equals(wmSettingFragment.yi(R.string.gcr)) && !bVar2.E()) {
                                        strM = com.android.camera.data.data.v.m();
                                        b4.c(wmSettingFragment.getContext(), R.string.gjz, false);
                                    }
                                }
                            }
                            wmSettingFragment.f15142m0.T4(true);
                            Log.d("WmSettingFragment", "showLocationDialog: selectLocation > " + strM, new Object[0]);
                            if (atomicInteger2.get() >= 0) {
                                i13 = atomicInteger2.get();
                            }
                            wmSettingFragment.Bi(i13, strM);
                        }
                    });
                    aVar.x(new DialogInterface.OnDismissListener() { // from class: I2.u
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            this.f3686a.f15140k0 = false;
                        }
                    });
                    aVar.A(new DialogInterface.OnShowListener() { // from class: I2.v
                        @Override // android.content.DialogInterface.OnShowListener
                        public final void onShow(DialogInterface dialogInterface) {
                            this.f3687a.f15140k0 = true;
                        }
                    });
                    aVar.L();
                }
            }
            com.android.camera.data.data.o.F0(true);
        }
        return false;
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment, androidx.fragment.app.Fragment, N3.b
    public final void onRequestPermissionsResult(int i10, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i10, strArr, iArr);
        Log.d("WmSettingFragment", C0644w3.i("onRequestPermissionsResult: requestCode = ", i10), new Object[0]);
        if (i10 == 101) {
            if (!d.i(strArr, iArr)) {
                if (d.o(getActivity(), i10)) {
                    LogU.i("WmSettingFragment", "onRequestPermissionsResult: is location denied");
                    return;
                } else {
                    T("pref_cv_watermark_location");
                    return;
                }
            }
            LogU.i("WmSettingFragment", "onRequestPermissionsResult: is location granted = true");
            if (!q3.b.j().b) {
                I3.a(requireActivity(), new Z(this, 4));
                return;
            }
            com.android.camera.data.data.o.F0(true);
            q3.b.j().f(true);
            Context context = requireContext();
            l.f(context, "context");
            this.f15146q0 = d.c() && q3.b.h(context) && com.android.camera.data.data.o.Y();
            zi();
            com.xiaomi.cam.watermark.b bVarA = C3012E.f26691a.a();
            if (bVarA != null ? bVarA.l().f28812c.f30045k.contains("preview") : false) {
                g.c.f3288a.d();
            }
        }
    }

    @Override // com.android.camera.fragment.settings.CameraPreferenceFragment, com.android.camera.fragment.settings.BasePreferenceFragment, androidx.fragment.app.Fragment
    @SuppressLint({"ClassSimpleName"})
    public final void onResume() {
        super.onResume();
        int i10 = 0;
        Log.d("WmSettingFragment", "onResume", new Object[0]);
        registerProtocol();
        if (h.V0()) {
            g gVar = g.c.f3288a;
            gVar.e(getClass().getSimpleName(), this);
            gVar.d();
        }
        Context context = requireContext();
        l.f(context, "context");
        this.f15146q0 = d.c() && q3.b.h(context) && com.android.camera.data.data.o.Y();
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.xiaomi.cam.watermark.b bVar = this.f15145p0;
        bVar.a0(jCurrentTimeMillis);
        Log.d("WmSettingFragment", "initPreferenceState-> current wmId:" + bVar.z() + ", wmName:" + bVar.G(), new Object[0]);
        PreviewListPreference previewListPreference = (PreviewListPreference) findPreference("pref_watermark_position_key");
        I i11 = bVar.f18248f;
        if (previewListPreference != null) {
            String strM = i11.m();
            if (strM == null) {
                strM = bVar.o();
            }
            if (!this.f15146q0) {
                previewListPreference.setValue(SessionDescription.SUPPORTED_SDP_VERSION);
                bVar.h(false);
            } else if (strM.equals("location_latlng")) {
                previewListPreference.setValue(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
            } else if (strM.equals("location_address")) {
                previewListPreference.setValue(ExifInterface.GPS_MEASUREMENT_2D);
            } else {
                previewListPreference.setValue(SessionDescription.SUPPORTED_SDP_VERSION);
            }
        }
        CheckBoxPreference checkBoxPreference = (CheckBoxPreference) findPreference("pref_watermark_latlng_switch_key");
        if (checkBoxPreference != null) {
            if (this.f15146q0) {
                checkBoxPreference.setChecked(i11.m().equals("location_latlng_switch"));
            } else {
                checkBoxPreference.setChecked(false);
                bVar.h(false);
            }
        }
        Ei();
        CheckBoxPreference checkBoxPreference2 = (CheckBoxPreference) findPreference("pref_time_watermark_key");
        if (checkBoxPreference2 != null) {
            checkBoxPreference2.setChecked(i11.q().booleanValue());
        }
        CheckBoxPreference checkBoxPreference3 = (CheckBoxPreference) findPreference("pref_dualcamera_watermark_key");
        if (checkBoxPreference3 != null) {
            checkBoxPreference3.setChecked(i11.p().booleanValue());
        }
        CheckBoxPreference checkBoxPreference4 = (CheckBoxPreference) findPreference("pref_photo_parameter_key");
        if (checkBoxPreference4 != null) {
            checkBoxPreference4.setChecked(i11.f().booleanValue());
        }
        i11.o().forEach(new C(this, i10));
        PreviewListPreference previewListPreference2 = (PreviewListPreference) findPreference("pref_watermark_mix_text_1_key");
        if (previewListPreference2 != null) {
            previewListPreference2.f26242r = new A(this, i10);
        }
        PreviewListPreference previewListPreference3 = (PreviewListPreference) findPreference("pref_watermark_mix_text_2_key");
        if (previewListPreference3 != null) {
            previewListPreference3.f26242r = new AdapterView.OnItemClickListener() { // from class: I2.B
                @Override // android.widget.AdapterView.OnItemClickListener
                public final void onItemClick(AdapterView adapterView, View view, int i12, long j10) {
                    WmSettingFragment wmSettingFragment = this.f3651a;
                    if (i12 != 3) {
                        int i13 = WmSettingFragment.f15131B0;
                        wmSettingFragment.getClass();
                        return;
                    }
                    com.xiaomi.cam.watermark.b bVar2 = wmSettingFragment.f15145p0;
                    bVar2.i(ExifInterface.GPS_MEASUREMENT_2D, true);
                    bVar2.W(ExifInterface.GPS_MEASUREMENT_2D, "custom_text");
                    bVar2.S(wmSettingFragment.requireContext(), ExifInterface.GPS_MEASUREMENT_2D, bVar2.f18248f.n(ExifInterface.GPS_MEASUREMENT_2D));
                    Intent intent = new Intent(wmSettingFragment.requireActivity(), (Class<?>) WmCustomTextActivity.class);
                    intent.putExtra("mixId", ExifInterface.GPS_MEASUREMENT_2D);
                    if (C1116f.n(wmSettingFragment.requireActivity().getIntent())) {
                        C1116f.w(intent, true);
                    }
                    wmSettingFragment.requireActivity().startActivity(intent);
                    G4.a.h("customization_options2_customize", bVar2.l().f28812c.a());
                }
            };
        }
        this.f15142m0.T4(false);
    }

    @Override // androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        if (getActivity() == null || this.f15145p0.z().equals(C3012E.f26691a.a().z())) {
            return;
        }
        getActivity().finish();
    }

    @Override // miuix.preference.PreferenceFragment, androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public final void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (!C3594c.f29867m) {
            RecyclerView listView = getListView();
            listView.getViewTreeObserver().addOnGlobalLayoutListener(new E(listView, listView.getRootView().findViewById(R.id.gradient_transition_view)));
            return;
        }
        RecyclerView listView2 = getListView();
        View viewFindViewById = listView2.getRootView().findViewById(R.id.gradient_transition_view);
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) listView2.getLayoutManager();
        if (linearLayoutManager == null) {
            return;
        }
        listView2.addOnScrollListener(new F(linearLayoutManager, viewFindViewById));
        listView2.post(new RunnableC0578j1(2, linearLayoutManager, viewFindViewById));
    }

    @Override // S3.a
    public final void registerProtocol() {
        g.a.f8386a.a(v1.class, this);
    }

    @Override // com.android.camera.fragment.settings.CameraPreferenceFragment
    public final void ri() {
        AlertDialog alertDialog = this.f15139j0;
        if (alertDialog != null) {
            alertDialog.dismiss();
            this.f15139j0 = null;
        }
    }

    @Override // S3.a
    public final void unRegisterProtocol() {
        g.a.f8386a.b(v1.class, this);
        g.c.f3288a.g(getClass().getSimpleName());
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x007a  */
    @Override // com.android.camera.fragment.settings.CameraPreferenceFragment, com.android.camera.fragment.settings.BasePreferenceFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void wc() {
        Object obj;
        PreferenceCategory preferenceCategoryFb = Fb(-1, "category_watermark_style_provider");
        this.f15133d0 = preferenceCategoryFb;
        this.f14557w.addPreference(preferenceCategoryFb);
        FragmentActivity context = requireActivity();
        l.f(context, "context");
        WmProviderPreference wmProviderPreference = new WmProviderPreference(context, null, 14);
        wmProviderPreference.b = false;
        this.f15133d0.addPreference(wmProviderPreference);
        PreferenceCategory preferenceCategoryFb2 = Fb(-1, "category_watermark_style_edit_layout");
        this.f15134e0 = preferenceCategoryFb2;
        this.f14557w.addPreference(preferenceCategoryFb2);
        com.xiaomi.cam.watermark.b bVar = this.f15145p0;
        if (bVar != null) {
            xc.e eVar = bVar.l().b;
            if (!(eVar.d.f30396a.isEmpty() ? false : eVar.d.f30396a.containsKey("orientation_horizontal"))) {
                xc.e eVar2 = bVar.l().b;
                if (eVar2.d.f30396a.isEmpty() ? false : eVar2.d.f30396a.containsKey("orientation_vertical")) {
                    Context context2 = Global.getContext();
                    l.f(context2, "context");
                    WmLayoutTypePreference wmLayoutTypePreference = new WmLayoutTypePreference(context2, null, 14);
                    this.f15134e0.addPreference(wmLayoutTypePreference);
                    InterfaceC0884a listener = this.f15142m0;
                    l.f(listener, "listener");
                    wmLayoutTypePreference.f15244k = listener;
                }
                xc.e eVar3 = bVar.l().b;
                if (eVar3.d.f30396a.isEmpty() ? false : eVar3.d.f30396a.containsKey("orientation_border")) {
                    Context context3 = Global.getContext();
                    l.f(context3, "context");
                    WmBorderLocationPreference wmBorderLocationPreference = new WmBorderLocationPreference(context3, null, 14);
                    this.f15134e0.addPreference(wmBorderLocationPreference);
                    InterfaceC0884a listener2 = this.f15142m0;
                    l.f(listener2, "listener");
                    wmBorderLocationPreference.f15226f = listener2;
                }
                if (!bVar.l().q().isEmpty()) {
                    Context context4 = Global.getContext();
                    l.f(context4, "context");
                    WmBackgroundPreference wmBackgroundPreference = new WmBackgroundPreference(context4, null, 14);
                    this.f15134e0.addPreference(wmBackgroundPreference);
                    InterfaceC0884a onWmSettingPreviewListener = this.f15142m0;
                    l.f(onWmSettingPreviewListener, "onWmSettingPreviewListener");
                    wmBackgroundPreference.f15221c = onWmSettingPreviewListener;
                }
                if (!bVar.l().i().isEmpty()) {
                    WmSignaturePreference wmSignaturePreference = new WmSignaturePreference(Global.getContext(), requireActivity());
                    this.f15138i0 = wmSignaturePreference;
                    this.f15134e0.addPreference(wmSignaturePreference);
                    WmSignaturePreference wmSignaturePreference2 = this.f15138i0;
                    wmSignaturePreference2.getClass();
                    wmSignaturePreference2.f15258i = this;
                    WmSignaturePreference wmSignaturePreference3 = this.f15138i0;
                    InterfaceC0884a listener3 = this.f15142m0;
                    wmSignaturePreference3.getClass();
                    l.f(listener3, "listener");
                    wmSignaturePreference3.f15259j = listener3;
                }
                if (!bVar.l().g().isEmpty()) {
                    WmIconPreference wmIconPreference = new WmIconPreference(Global.getContext(), requireActivity());
                    this.f15137h0 = wmIconPreference;
                    this.f15134e0.addPreference(wmIconPreference);
                    WmIconPreference wmIconPreference2 = this.f15137h0;
                    wmIconPreference2.getClass();
                    wmIconPreference2.f15233i = this;
                    WmIconPreference wmIconPreference3 = this.f15137h0;
                    InterfaceC0884a listener4 = this.f15142m0;
                    wmIconPreference3.getClass();
                    l.f(listener4, "listener");
                    wmIconPreference3.f15234j = listener4;
                }
                if (!bVar.l().d().isEmpty()) {
                    Context context5 = Global.getContext();
                    l.f(context5, "context");
                    WmTransparencySliderPreference wmTransparencySliderPreference = new WmTransparencySliderPreference(context5, null, 14);
                    this.f15134e0.addPreference(wmTransparencySliderPreference);
                    InterfaceC0884a onWmSettingPreviewListener2 = this.f15142m0;
                    l.f(onWmSettingPreviewListener2, "onWmSettingPreviewListener");
                    wmTransparencySliderPreference.b = onWmSettingPreviewListener2;
                }
                if (!bVar.l().r().isEmpty()) {
                    Context context6 = Global.getContext();
                    l.f(context6, "context");
                    WmScaledSliderPreference wmScaledSliderPreference = new WmScaledSliderPreference(context6, null, 14);
                    this.f15134e0.addPreference(wmScaledSliderPreference);
                    InterfaceC0884a onWmSettingPreviewListener3 = this.f15142m0;
                    l.f(onWmSettingPreviewListener3, "onWmSettingPreviewListener");
                    wmScaledSliderPreference.b = onWmSettingPreviewListener3;
                }
            }
        }
        PreferenceCategory preferenceCategoryFb3 = Fb(-1, "category_watermark_style_edit_content");
        this.f15135f0 = preferenceCategoryFb3;
        this.f14557w.addPreference(preferenceCategoryFb3);
        if (bVar != null) {
            if (!bVar.l().j().isEmpty()) {
                ie(this.f15135f0, "pref_watermark_custom_text_key", R.string.gie);
                dh(null);
            }
            if (bVar.B() && bVar.o().equals("location_address_list")) {
                PreferenceCategory preferenceCategory = this.f15135f0;
                ValuePreference valuePreference = new ValuePreference(requireActivity());
                valuePreference.setKey("pref_watermark_punch_in_location_key");
                valuePreference.setTitle(R.string.gi3);
                valuePreference.setPersistent(false);
                valuePreference.f16764i = true;
                preferenceCategory.addPreference(valuePreference);
            }
            if (bVar.C(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) {
                ud(this.f15135f0, "pref_watermark_mix_text_1_key", R.string.giy, R.string.giw, R.array.eg, R.array.e7);
                findPreference("pref_watermark_mix_text_1_key").setTitle(getString(R.string.giw, 1));
            }
            if (bVar.C(ExifInterface.GPS_MEASUREMENT_2D)) {
                ud(this.f15135f0, "pref_watermark_mix_text_2_key", R.string.giy, R.string.gix, R.array.eh, R.array.e8);
                findPreference("pref_watermark_mix_text_2_key").setTitle(getString(R.string.gix, 2));
            }
            if (!bVar.B() || bVar.o().equals("location_address_list") || bVar.o().equals("location_latlng_switch") || bVar.o().equals("location_address_switch")) {
                obj = "location_latlng_switch";
            } else {
                obj = "location_latlng_switch";
                ud(this.f15135f0, "pref_watermark_position_key", R.string.gjb, R.string.gji, R.array.ei, R.array.ej);
            }
            if (bVar.B() && bVar.o().equals(obj)) {
                Zb(this.f15135f0, "pref_watermark_latlng_switch_key", false, R.string.gin);
            }
            if (bVar.A()) {
                Zb(this.f15135f0, "pref_photo_parameter_key", false, R.string.gja);
            }
            if (bVar.F()) {
                Zb(this.f15135f0, "pref_time_watermark_key", false, R.string.gk3);
            }
            if (bVar.D()) {
                Zb(this.f15135f0, "pref_dualcamera_watermark_key", true, R.string.gj8);
            }
            if (!bVar.l().b.f30059a.f30392a.isEmpty()) {
                ac(this.f15135f0, "pref_dynamic_background_key", false, R.string.gii, R.string.gih);
            }
        }
        PreferenceCategory preferenceCategoryFb4 = Fb(-1, "category_watermark_style_edit_tips");
        this.f15136g0 = preferenceCategoryFb4;
        this.f14557w.addPreference(preferenceCategoryFb4);
        FragmentActivity context7 = requireActivity();
        l.f(context7, "context");
        WmReminderPreference wmReminderPreference = new WmReminderPreference(context7, null, 14);
        wmReminderPreference.b = false;
        this.f15136g0.addPreference(wmReminderPreference);
    }

    public final void wi() {
        ValuePreference valuePreference = (ValuePreference) this.f15134e0.findPreference("pref_watermark_punch_in_location_key");
        if (valuePreference != null) {
            valuePreference.setText(yi(R.string.gcr));
        }
    }

    public final void xi() {
        Location locationB = q3.b.j().f27599a.b();
        if (locationB == null) {
            Log.d("WmSettingFragment", "getLocationData->currentLocation is null!", new Object[0]);
            return;
        }
        this.f15143n0 = C2972a.d(locationB);
        Application context = Global.getApplication();
        l.f(context, "context");
        String str = g.c.f3288a.f3280a;
        l.e(str, "getLocationAddress(...)");
        Log.d("LocationUtil", "getNormalLocationAddress: address is ".concat(str), new Object[0]);
        this.f15144o0 = str;
        Log.d("WmSettingFragment", "getLocationData->Latlng:" + this.f15143n0 + ", address:" + this.f15144o0, new Object[0]);
    }

    @Override // com.android.camera.fragment.settings.CameraPreferenceFragment, com.android.camera.fragment.settings.BasePreferenceFragment
    public final void yh() {
        ah(this.f14557w, this);
    }

    public final String yi(@StringRes int i10) {
        return !isAdded() ? "" : getString(i10);
    }

    public final void zi() {
        int i10 = this.f15147r0;
        com.xiaomi.cam.watermark.b bVar = this.f15145p0;
        if (i10 == 1) {
            bVar.R("location_latlng");
        } else if (i10 == 2) {
            bVar.R("location_address");
        } else if (i10 == 3) {
            bVar.R("location_latlng_switch");
        }
        if (bVar.y()) {
            if (this.f15147r0 == 4) {
                bVar.V(this.f15148s0, "location_latlng");
            }
            bVar.f18248f.o().forEach(new BiConsumer() { // from class: I2.x
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    String str = (String) obj;
                    String str2 = (String) obj2;
                    int i11 = WmSettingFragment.f15131B0;
                    WmSettingFragment wmSettingFragment = this.f3688a;
                    wmSettingFragment.getClass();
                    String strSubstring = str.substring(str.lastIndexOf(95) + 1);
                    com.xiaomi.cam.watermark.b bVar2 = wmSettingFragment.f15145p0;
                    bVar2.W(strSubstring, str2);
                    if (str2.equals("location_latlng")) {
                        bVar2.V(strSubstring, "location_latlng");
                    } else if (str2.equals("location_address")) {
                        bVar2.V(strSubstring, "location_address");
                    }
                }
            });
        }
        this.f15142m0.T4(true);
    }
}
