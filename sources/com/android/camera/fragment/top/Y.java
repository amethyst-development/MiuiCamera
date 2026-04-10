package com.android.camera.fragment.top;

import A.C0628t2;
import A.b4;
import Xb.C1111a;
import android.text.TextUtils;
import android.view.View;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.constraintlayout.widget.Group;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.ui.WatermarkItemView;
import com.android.camera.watermark.CustomWatermarkActivity;
import com.xiaomi.camera.basic.Global;
import j6.C2802g;
import java.lang.ref.WeakReference;
import la.C2897b;
import s0.C3290b;
import w7.C3593b;
import ye.C3724b;

/* JADX INFO: loaded from: classes2.dex */
public final class Y implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f14897a;
    public final View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f14898c;
    public CheckBox d;
    public CheckBox e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CheckBox f14899f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public CheckBox f14900g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public FrameLayout f14901h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public FrameLayout f14902i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final View f14903j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Group f14904k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public FrameLayout f14905l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public FrameLayout f14906m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final FrameLayout f14907n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final TextView f14908o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final TextView f14909p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final TextView f14910q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final TextView f14911r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final TextView f14912s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final TextView f14913t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final WatermarkItemView f14914u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final WatermarkItemView f14915w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final WeakReference<FragmentTopMenu> f14916x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f14917y = true;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f14896V = true;

    public Y(FragmentTopMenu fragmentTopMenu, View view) {
        this.f14916x = new WeakReference<>(fragmentTopMenu);
        Log.d("WatermarkViewController", "initWatermarkView: ", new Object[0]);
        this.f14897a = view.findViewById(R.id.layout_watermark_switch_standard);
        this.b = view.findViewById(R.id.layout_watermark_switch_leica);
        this.f14898c = view.findViewById(R.id.layout_watermark_switch_westcoast);
        this.f14901h = (FrameLayout) view.findViewById(R.id.time_mark_layout);
        CheckBox checkBoxA = a(view);
        this.d = checkBoxA;
        this.f14901h.addView(checkBoxA);
        this.f14902i = (FrameLayout) view.findViewById(R.id.device_mark_layout);
        CheckBox checkBoxA2 = a(view);
        this.e = checkBoxA2;
        this.f14902i.addView(checkBoxA2);
        this.f14905l = (FrameLayout) view.findViewById(R.id.show_time_mark_layout);
        CheckBox checkBoxA3 = a(view);
        this.f14899f = checkBoxA3;
        this.f14905l.addView(checkBoxA3);
        this.f14906m = (FrameLayout) view.findViewById(R.id.show_location_mark_layout);
        this.f14907n = (FrameLayout) view.findViewById(R.id.show_description_layout);
        this.f14908o = (TextView) view.findViewById(R.id.show_description_text);
        if (C3290b.Z()) {
            this.f14907n.setVisibility(8);
        } else {
            this.f14907n.setVisibility(0);
        }
        TextView textView = this.f14908o;
        D5.b.a().b.getClass();
        textView.setText(ja.e.watermark_leica_unsupported_action_v2);
        CheckBox checkBoxA4 = a(view);
        this.f14900g = checkBoxA4;
        this.f14906m.addView(checkBoxA4);
        this.f14914u = (WatermarkItemView) view.findViewById(R.id.show_westcoast_item1);
        this.f14915w = (WatermarkItemView) view.findViewById(R.id.show_westcoast_item2);
        this.f14904k = (Group) view.findViewById(R.id.custom_mark_group);
        View viewFindViewById = view.findViewById(R.id.custom_mark_layout);
        this.f14903j = viewFindViewById;
        viewFindViewById.setVisibility(0);
        this.f14901h.setOnClickListener(this);
        this.f14902i.setOnClickListener(this);
        this.f14903j.setOnClickListener(this);
        this.f14905l.setOnClickListener(this);
        this.f14906m.setOnClickListener(this);
        this.f14914u.setOnClickListener(this);
        this.f14915w.setOnClickListener(this);
        this.f14911r = (TextView) view.findViewById(R.id.extra_custom_tick_title);
        ((TextView) view.findViewById(R.id.extra_custom_tick_text)).setText(com.android.camera.data.data.o.g());
        this.f14909p = (TextView) view.findViewById(R.id.extra_time_tick_text);
        this.f14910q = (TextView) view.findViewById(R.id.extra_device_tick_text);
        this.f14912s = (TextView) view.findViewById(R.id.show_time_tick_text);
        this.f14913t = (TextView) view.findViewById(R.id.show_location_tick_text);
        this.f14912s.setSelected(true);
        this.f14913t.setSelected(true);
        this.f14909p.setSelected(true);
        this.f14910q.setSelected(true);
        this.f14911r.setSelected(true);
        D5.b.a().b.getClass();
        this.f14905l.setVisibility(0);
        C2897b c2897b = D5.b.a().b;
        if (c2897b.b == null) {
            c2897b.b = new C3724b();
        }
        if (c2897b.b == null) {
            c2897b.b = new C3724b();
        }
        String str = c2897b.f23840a.b;
        if (TextUtils.isEmpty(str)) {
            int i10 = Ae.a.f918a;
            str = "XIAOMI";
        }
        String str2 = c2897b.f23840a.f23045c;
        str2 = TextUtils.isEmpty(str2) ? "PHONE" : str2;
        c2897b.b.getClass();
        String strA = C3724b.a(str, str2);
        c2897b.b.f30416a = 26;
        StringBuilder sbI = A.N.i("isDeviceCharsShort: ", strA, ", num=");
        sbI.append(strA.length());
        sbI.append(", maxDeviceNameChars=");
        sbI.append(c2897b.b.f30416a);
        Log.d("CloudWatermark", sbI.toString(), new Object[0]);
        C3724b c3724b = c2897b.b;
        c3724b.getClass();
        if (strA.length() <= c3724b.f30416a) {
            this.f14906m.setVisibility(0);
        } else {
            this.f14906m.setVisibility(8);
        }
    }

    public static CheckBox a(View view) {
        boolean z4 = C3593b.f29847h;
        CheckBox checkBox = C3593b.C0436b.f29857a.v1() ? new CheckBox(new ContextThemeWrapper(view.getContext(), R.style.h4j)) : new CheckBox(new ContextThemeWrapper(view.getContext(), R.style.h4k));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        if (C3290b.Z()) {
            checkBox.setScaleX(0.6f);
            checkBox.setScaleY(0.6f);
        } else {
            layoutParams.setMarginEnd(view.getResources().getDimensionPixelSize(R.dimen.dow));
        }
        layoutParams.gravity = 8388629;
        checkBox.setLayoutParams(layoutParams);
        checkBox.setClickable(false);
        checkBox.setImportantForAccessibility(2);
        return checkBox;
    }

    public final void b(String str, boolean z4) {
        e0.q qVarF;
        qVarF = Z.a.f();
        qVarF.f();
        switch (str) {
            case "watermark_off":
                qVarF.q("pref_camera_watermark_type_key", "watermark_off");
                qVarF.m("pref_time_watermark_key", false);
                qVarF.m("pref_dualcamera_watermark_key", false);
                qVarF.m("pref_cv_watermark_key", false);
                qVarF.m("pref_westcoast_watermark", false);
                break;
            case "watermark_westcoast":
                qVarF.q("pref_camera_watermark_type_key", "watermark_westcoast");
                qVarF.m("pref_cv_watermark_key", false);
                qVarF.m("pref_westcoast_watermark", true);
                break;
            case "watermark_leica":
                qVarF.q("pref_camera_watermark_type_key", "watermark_leica");
                qVarF.m("pref_cv_watermark_key", true);
                qVarF.m("pref_time_watermark_key", false);
                qVarF.m("pref_dualcamera_watermark_key", false);
                qVarF.m("pref_westcoast_watermark", false);
                break;
            case "pref_cv_watermark_location":
            case "pref_cv_watermark_time":
                qVarF.m(str, z4);
                qVarF.m("pref_cv_watermark_key", true);
                break;
            case "pref_time_watermark_key":
            case "pref_dualcamera_watermark_key":
                qVarF.m(str, z4);
                qVarF.m("pref_cv_watermark_key", false);
                qVarF.m(str, z4);
                break;
            case "watermark_regular":
                boolean zG = qVarF.g("pref_time_watermark_last_key", false);
                boolean zG2 = qVarF.g("pref_dualcamera_watermark_last_key", false);
                if (!zG && !zG2) {
                    zG = true;
                    zG2 = true;
                }
                qVarF.q("pref_camera_watermark_type_key", "watermark_regular");
                qVarF.m("pref_time_watermark_key", zG);
                qVarF.m("pref_dualcamera_watermark_key", zG2);
                qVarF.m("pref_cv_watermark_key", false);
                qVarF.m("pref_westcoast_watermark", false);
                break;
        }
        qVarF.b();
        e0.q qVarF2 = Z.a.f();
        qVarF2.f();
        qVarF2.q("pref_camera_watermark_type_last_key", Z.a.f().l("pref_camera_watermark_type_key", ""));
        if (com.android.camera.data.data.h.L0() && !com.android.camera.data.data.o.s0()) {
            qVarF2.m("pref_time_watermark_last_key", com.android.camera.data.data.h.Y0());
            qVarF2.m("pref_dualcamera_watermark_last_key", com.android.camera.data.data.h.m0());
        }
        qVarF2.b();
        this.f14901h.setContentDescription(Global.getContext().getString(this.d.isChecked() ? R.string.ex1 : R.string.ex0));
        this.f14902i.setContentDescription(Global.getContext().getString(this.e.isChecked() ? R.string.ewz : R.string.ewy));
        View view = this.f14903j;
        view.setContentDescription(view.isEnabled() ? Global.getContext().getString(R.string.ex2) : null);
        this.f14905l.setContentDescription(Global.getContext().getString(this.f14899f.isChecked() ? R.string.eqy : R.string.eqx));
        this.f14906m.setContentDescription(Global.getContext().getString(this.f14900g.isChecked() ? R.string.eqw : R.string.eqv));
        if (C0628t2.f402f.d) {
            if (str.equals("pref_time_watermark_key")) {
                FrameLayout frameLayout = this.f14901h;
                frameLayout.announceForAccessibility(frameLayout.getContentDescription());
            } else if (str.equals("pref_dualcamera_watermark_key")) {
                FrameLayout frameLayout2 = this.f14902i;
                frameLayout2.announceForAccessibility(frameLayout2.getContentDescription());
            }
        }
    }

    public final void c(boolean z4, boolean z7) {
        Log.i("WatermarkViewController", A.M.f("switchRegularWaterState: isTimeOn=", ", isDeviceOn=", z4, z7), new Object[0]);
        this.d.setChecked(z4);
        this.e.setChecked(z7);
        if (z4) {
            this.f14896V = true;
        } else {
            this.f14917y = true;
            this.f14896V = false;
        }
        if (!z7) {
            this.f14896V = true;
            this.f14917y = false;
            this.f14903j.setEnabled(false);
            this.f14911r.setTextColor(Global.getApplication().getColor(R.color.white_alpha_60));
            return;
        }
        this.f14917y = true;
        if (C2802g.e()) {
            this.f14903j.setEnabled(false);
            this.f14911r.setTextColor(Global.getApplication().getColor(R.color.white_alpha_60));
        } else {
            this.f14903j.setEnabled(true);
            this.f14911r.setTextColor(-1);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        LogU.i("WatermarkViewController", "watermark onclick");
        FragmentTopMenu fragmentTopMenu = this.f14916x.get();
        if (fragmentTopMenu != null && fragmentTopMenu.isEnableClick()) {
            int id2 = view.getId();
            if (id2 == R.id.time_mark_layout) {
                LogU.i("WatermarkViewController", "onClick watermark time");
                if (!this.f14917y) {
                    b4.c(fragmentTopMenu.getActivity(), R.string.gwy, false);
                    return;
                }
                boolean z4 = !this.d.isChecked();
                c(z4, this.e.isChecked());
                b("pref_time_watermark_key", z4);
                return;
            }
            if (id2 == R.id.device_mark_layout) {
                LogU.i("WatermarkViewController", "onClick watermark device");
                if (!this.f14896V) {
                    b4.c(fragmentTopMenu.getActivity(), R.string.gwy, false);
                    return;
                }
                boolean zIsChecked = this.d.isChecked();
                boolean z7 = !this.e.isChecked();
                c(zIsChecked, z7);
                b("pref_dualcamera_watermark_key", z7);
                return;
            }
            if (id2 == R.id.custom_mark_layout) {
                LogU.i("WatermarkViewController", "onClick watermark edit");
                C1111a.b(fragmentTopMenu.requireActivity(), CustomWatermarkActivity.class);
                return;
            }
            if (id2 == R.id.show_time_mark_layout) {
                LogU.i("WatermarkViewController", "onClick watermark show time");
                boolean z10 = !this.f14899f.isChecked();
                this.f14899f.setChecked(z10);
                b("pref_cv_watermark_time", z10);
                return;
            }
            if (id2 == R.id.show_location_mark_layout) {
                LogU.i("WatermarkViewController", "onClick watermark show location");
                boolean zIsChecked2 = this.f14900g.isChecked();
                boolean z11 = !zIsChecked2;
                boolean zC = N3.d.c();
                boolean zY = com.android.camera.data.data.o.Y();
                if (!zIsChecked2 && !zY) {
                    if (!zC) {
                        fragmentTopMenu.mi();
                        return;
                    } else {
                        q3.b.j().f(true);
                        com.android.camera.data.data.o.F0(true);
                    }
                }
                this.f14900g.setChecked(z11);
                b("pref_cv_watermark_location", z11);
                return;
            }
            if (id2 == R.id.show_westcoast_item1) {
                WatermarkItemView watermarkItemView = this.f14914u;
                if (!watermarkItemView.f16768f) {
                    watermarkItemView.setChecked(true);
                }
                this.f14915w.setChecked(false);
                e0.q qVarF = Z.a.f();
                qVarF.f();
                qVarF.m("pref_westcoast_watermark", true);
                qVarF.o(1, "pref_westcoast_watermark_figure");
                return;
            }
            if (id2 == R.id.show_westcoast_item2) {
                WatermarkItemView watermarkItemView2 = this.f14915w;
                if (!watermarkItemView2.f16768f) {
                    watermarkItemView2.setChecked(true);
                }
                this.f14914u.setChecked(false);
                e0.q qVarF2 = Z.a.f();
                qVarF2.f();
                qVarF2.m("pref_westcoast_watermark", true);
                qVarF2.o(2, "pref_westcoast_watermark_figure");
            }
        }
    }
}
