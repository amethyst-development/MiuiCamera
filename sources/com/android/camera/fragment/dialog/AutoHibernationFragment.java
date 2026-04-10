package com.android.camera.fragment.dialog;

import A.C0589l2;
import A.C0607p0;
import A.C0611q;
import A.C0617r1;
import A.C0630u;
import A.E0;
import A.N0;
import A.P1;
import A.S;
import A3.C0736w;
import A3.C0737w0;
import A3.H;
import A3.V;
import Qc.c;
import S3.g;
import V1.p;
import V1.v;
import V3.InterfaceC1066e;
import V3.InterfaceC1070g;
import V3.InterfaceC1072h;
import V3.L0;
import V3.Y;
import V3.c1;
import V3.i1;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.core.math.MathUtils;
import androidx.fragment.app.DialogFragment;
import b0.A0;
import com.android.camera.data.data.s;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.ui.AutoHibernationBatteryView;
import com.android.camera.ui.AutoHibernationView;
import h5.C2684a;
import h5.C2685b;
import j6.C2796a;
import j6.C2797b;
import java.text.DateFormatSymbols;
import java.util.Calendar;
import java.util.Optional;
import oa.C3103b;
import oa.C3105d;
import oa.C3106e;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class AutoHibernationFragment extends DialogFragment implements View.OnClickListener, DialogInterface.OnKeyListener, Y, InterfaceC1070g {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public String f13954V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public String f13955W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public FrameLayout f13957a;
    public AutoHibernationView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ImageView f13958c;
    public TextView d;
    public TextView e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextView f13959f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TextView f13960g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public TextView f13961h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public TextView f13962i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ImageView f13963j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String[] f13964k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String[] f13965l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f13966m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f13967n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Calendar f13968o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public a f13969p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ValueAnimator f13971r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ValueAnimator f13972s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public AutoHibernationBatteryView f13974u;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f13970q = "hh:mm";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f13973t = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f13975w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f13976x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f13977y = 0;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public int f13956Y = 169;

    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            int intExtra = intent.getIntExtra(com.xiaomi.onetrack.b.a.d, 0);
            int intExtra2 = intent.getIntExtra("scale", 100);
            int intExtra3 = intent.getIntExtra("status", -1);
            AutoHibernationBatteryView autoHibernationBatteryView = AutoHibernationFragment.this.f13974u;
            int iClamp = MathUtils.clamp((int) ((intExtra / intExtra2) * 100.0f), 0, 100);
            autoHibernationBatteryView.b = intExtra3 == 2 || intExtra3 == 5;
            autoHibernationBatteryView.f15919a = iClamp;
            autoHibernationBatteryView.f15920c = androidx.concurrent.futures.a.e(iClamp, "%");
            autoHibernationBatteryView.invalidate();
        }
    }

    @Override // V3.InterfaceC1070g
    public void E5(String str, String str2) {
        if (isResumed()) {
            tb(str, str2);
        }
    }

    @Override // V3.InterfaceC1070g
    public final void Gf() {
        ValueAnimator valueAnimator;
        if (isResumed() && (valueAnimator = this.f13971r) != null && valueAnimator.isRunning()) {
            this.f13971r.cancel();
        }
    }

    @Override // V3.InterfaceC1070g
    public final void I2(int i10, @StringRes int i11) {
        TextView textView = this.f13960g;
        if (textView != null) {
            if (i10 != 0) {
                textView.setVisibility(8);
            } else {
                textView.setText(i11);
                this.f13960g.setVisibility(0);
            }
        }
    }

    public final void Ma() {
        InterfaceC1072h.impl().ifPresent(new P1(this, 9));
        c1.impl().ifPresent(new C0736w(this, 11));
        Optional.ofNullable(getActivity()).map(new C0611q(12)).map(new H(8)).ifPresent(new C0617r1(26));
    }

    @Override // V3.InterfaceC1070g
    @JacocoIgnore(ignore = false, key = "supportProMode", type = 0)
    public final void V4() {
        if (isResumed()) {
            long j10 = Long.parseLong(((A0) Z.a.a().v(A0.class)).getComponentValue(167)) / 1000000;
            C2684a c2684a = this.b.f15934a;
            if (c2684a != null) {
                c2684a.b(j10, 0.0f, true);
            }
        }
    }

    @Override // V3.InterfaceC1070g
    public final void dd() {
        C2684a c2684a;
        if (isResumed()) {
            ValueAnimator valueAnimator = this.f13971r;
            if (valueAnimator != null && !valueAnimator.isRunning()) {
                this.f13971r.start();
            }
            AutoHibernationView autoHibernationView = this.b;
            if (autoHibernationView == null || (c2684a = autoHibernationView.f15934a) == null) {
                return;
            }
            c2684a.d = 0.0f;
            c2684a.e = true;
            c2684a.invalidateSelf();
        }
    }

    @Override // V3.InterfaceC1070g
    public final void ee() {
        Log.d("AutoHibernation", "dismissAutoHibernation", new Object[0]);
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.f4()) {
            L0.impl().ifPresent(new p(2));
        }
        dismissAllowingStateLoss();
    }

    public void hb(String str, String str2) {
        int i10 = this.f13956Y;
        if (i10 != 162 && i10 != 164) {
            if (i10 == 169) {
                if (!TextUtils.isEmpty(str)) {
                    this.d.setText(str);
                }
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                this.e.setText(str2);
                return;
            }
            if (i10 != 180 && i10 != 187 && i10 != 191 && i10 != 214 && i10 != 227) {
                return;
            }
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f13961h.setText(str);
    }

    @Override // V3.InterfaceC1070g
    public void hc(int i10) {
        int i11;
        if (isResumed()) {
            int i12 = CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
            int i13 = i10 >= 0 ? i10 % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY : (i10 % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY) + CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
            int i14 = this.f13975w;
            if (i14 == i13) {
                return;
            }
            boolean z4 = i14 != -1;
            int i15 = i13 - i14;
            if (i15 < 0) {
                i15 += CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
            }
            if (i15 > 180) {
                i15 -= 360;
            }
            boolean z7 = i15 <= 0;
            this.f13975w = i13;
            if (i13 == 0 && this.f13976x == 0) {
                return;
            }
            this.f13977y = (360 - i13) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
            Log.d("AutoHibernation", "setOrientation " + this.f13975w + ", " + C3294f.f(getActivity()), new Object[0]);
            if (!z4) {
                int i16 = this.f13977y;
                this.f13976x = i16;
                this.f13957a.setRotation(i16);
                return;
            }
            ValueAnimator valueAnimator = this.f13972s;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            int i17 = this.f13976x;
            if (z7) {
                i11 = i17 != 360 ? i17 : 0;
                int i18 = this.f13977y;
                if (i18 != 0) {
                    i12 = i18;
                }
            } else {
                if (i17 == 0) {
                    i17 = 360;
                }
                int i19 = this.f13977y;
                i12 = i19 != 360 ? i19 : 0;
                i11 = i17;
            }
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i11, i12);
            this.f13972s = valueAnimatorOfInt;
            valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
            this.f13972s.removeAllUpdateListeners();
            this.f13972s.addUpdateListener(new X1.b(this, 0));
            this.f13972s.start();
        }
    }

    @Override // V3.InterfaceC1070g
    public final void of(String str, String str2) {
        this.f13954V = str;
        this.f13955W = str2;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        Optional map = Optional.ofNullable(getDialog()).map(new C0737w0(10));
        super.onActivityCreated(bundle);
        map.ifPresent(new c(7));
        if (C3294f.r()) {
            map.ifPresent(new v(4));
        } else {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.w();
        }
    }

    @Override // V3.Y
    public final boolean onBackEvent(int i10) {
        if (i10 == 5 && !this.f13973t) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.f4()) {
                L0.impl().ifPresent(new p(2));
            }
            this.f13973t = true;
            Ma();
            dismissAllowingStateLoss();
        }
        return false;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(@NonNull DialogInterface dialogInterface) {
        super.onCancel(dialogInterface);
        Ma();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view.getId() == C3105d.auto_hibernation_cover) {
            onBackEvent(5);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    @NonNull
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Optional.of(dialogOnCreateDialog).map(new C0737w0(10)).ifPresent(new i1(3));
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.w();
        View viewInflate = layoutInflater.inflate(C3106e.fragment_dialog_auto_hibernation, viewGroup, false);
        viewInflate.findViewById(C3105d.auto_hibernation_cover).setOnClickListener(this);
        this.f13957a = (FrameLayout) viewInflate.findViewById(C3105d.auto_hibernation_content);
        this.b = (AutoHibernationView) viewInflate.findViewById(C3105d.auto_hibernation_recording_view);
        this.f13958c = (ImageView) viewInflate.findViewById(C3105d.auto_hibernation_red_indicator);
        this.d = (TextView) viewInflate.findViewById(C3105d.auto_hibernation_fastmotion_first_time_text);
        this.e = (TextView) viewInflate.findViewById(C3105d.auto_hibernation_fastmotion_second_time_text);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(C3105d.auto_hibernation_others_time_content);
        this.f13960g = (TextView) viewInflate.findViewById(C3105d.auto_hibernation_top_hint);
        this.f13961h = (TextView) viewInflate.findViewById(C3105d.auto_hibernation_others_time_first_text);
        this.f13962i = (TextView) viewInflate.findViewById(C3105d.auto_hibernation_others_time_second_text);
        this.f13963j = (ImageView) viewInflate.findViewById(C3105d.auto_hibernation_others_time_infinity_image);
        Typeface typefaceCreate = Typeface.create("miclock-mono", 0);
        this.f13961h.setTypeface(typefaceCreate);
        this.f13962i.setTypeface(typefaceCreate);
        this.d.setTypeface(typefaceCreate);
        this.e.setTypeface(typefaceCreate);
        this.f13961h.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        this.f13961h.setMarqueeRepeatLimit(-1);
        ImageView imageView = (ImageView) viewInflate.findViewById(C3105d.auto_hibernation_others_time_image);
        this.f13959f = (TextView) viewInflate.findViewById(C3105d.auto_hibernation_system_time_text);
        this.f13974u = (AutoHibernationBatteryView) viewInflate.findViewById(C3105d.auto_hibernation_battery_view);
        View viewFindViewById = viewInflate.findViewById(C3105d.auto_hibernation_layout);
        int i10 = C3294f.f28101g;
        int i11 = C3294f.f28100f;
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        if (layoutParams.width != i10 || layoutParams.height != i11) {
            layoutParams.width = i10;
            layoutParams.height = i11;
        }
        DateFormatSymbols dateFormatSymbols = new DateFormatSymbols();
        this.f13964k = dateFormatSymbols.getWeekdays();
        this.f13965l = dateFormatSymbols.getShortWeekdays();
        String[] amPmStrings = dateFormatSymbols.getAmPmStrings();
        this.f13966m = amPmStrings[0];
        this.f13967n = amPmStrings[1];
        this.f13968o = Calendar.getInstance();
        if (getContext() != null) {
            this.f13970q = DateFormat.is24HourFormat(getContext()) ? "kk:mm" : "hh:mm";
            ViewGroup.LayoutParams layoutParams2 = this.f13957a.getLayoutParams();
            ViewGroup.LayoutParams layoutParams3 = this.b.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f13959f.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f13974u.getLayoutParams();
            if (this.f13956Y == 169) {
                Resources resources = getContext().getResources();
                int i12 = C3103b.auto_hibernation_content_fastmotion_width;
                layoutParams2.width = resources.getDimensionPixelSize(i12);
                layoutParams2.height = getContext().getResources().getDimensionPixelSize(i12);
                layoutParams3.width = getContext().getResources().getDimensionPixelSize(i12);
                layoutParams3.height = getContext().getResources().getDimensionPixelSize(i12);
                this.d.setVisibility(0);
                this.e.setVisibility(0);
                linearLayout.setVisibility(4);
                marginLayoutParams.topMargin = getContext().getResources().getDimensionPixelSize(C3103b.auto_hibernation_fastmotion_system_time_text_margin_top);
                marginLayoutParams2.topMargin = getContext().getResources().getDimensionPixelSize(C3103b.auto_hibernation_fastmotion_battery_view_margin_top);
                this.f13959f.setTextSize(0, getContext().getResources().getDimension(C3103b.auto_hibernation_fastmotion_system_time_text_size));
            } else {
                Resources resources2 = getContext().getResources();
                int i13 = C3103b.auto_hibernation_content_others_width;
                layoutParams2.width = resources2.getDimensionPixelSize(i13);
                layoutParams2.height = getContext().getResources().getDimensionPixelSize(i13);
                layoutParams3.width = getContext().getResources().getDimensionPixelSize(i13);
                layoutParams3.height = getContext().getResources().getDimensionPixelSize(i13);
                this.d.setVisibility(4);
                this.e.setVisibility(4);
                linearLayout.setVisibility(0);
                marginLayoutParams.topMargin = getContext().getResources().getDimensionPixelSize(C3103b.auto_hibernation_others_system_time_text_margin_top);
                marginLayoutParams2.topMargin = getContext().getResources().getDimensionPixelSize(C3103b.auto_hibernation_others_battery_view_margin_top);
                this.f13959f.setTextSize(0, getContext().getResources().getDimension(C3103b.auto_hibernation_others_system_time_text_size));
                int i14 = this.f13956Y;
                if (i14 == 180 || i14 == 162 || i14 == 187 || i14 == 164 || i14 == 227 || i14 == 214 || i14 == 191) {
                    this.f13961h.setVisibility(0);
                    imageView.setVisibility(8);
                    this.f13962i.setVisibility(8);
                    this.f13963j.setVisibility(8);
                } else if (i14 == 163 || i14 == 167) {
                    this.f13961h.setVisibility(0);
                    this.f13961h.setMaxWidth(getContext().getResources().getDimensionPixelSize(C3103b.auto_hibernation_others_time_text_max_size));
                    imageView.setVisibility(0);
                    this.f13962i.setVisibility(8);
                    this.f13963j.setVisibility(8);
                    if (s.d() == 2147483640) {
                        this.f13963j.setVisibility(0);
                    } else {
                        this.f13962i.setVisibility(0);
                    }
                }
            }
        }
        this.f13957a.setRotation(360 - this.f13975w);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f13971r = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(1000L);
        this.f13971r.addUpdateListener(new X1.a(this, 0));
        this.f13971r.setRepeatMode(1);
        this.f13971r.setRepeatCount(-1);
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        InterfaceC1072h.impl().ifPresent(new N0(this, 13));
        unRegisterProtocol();
        super.onDestroyView();
        requireContext().unregisterReceiver(this.f13969p);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    @JacocoForceIgnore
    public final boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        if (i10 != 25 && i10 != 24) {
            return false;
        }
        if (keyEvent.getAction() == 1) {
            onBackEvent(5);
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        ValueAnimator valueAnimator = this.f13971r;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.f13971r.cancel();
            this.f13971r = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        int i10;
        super.onResume();
        if (getDialog() != null) {
            getDialog().setOnKeyListener(this);
        }
        if (this.b != null && ((i10 = this.f13956Y) == 169 || i10 == 187)) {
            float fH = Z.a.i().h("camera_snap_paint_second_time_angle", 360.0f);
            Log.i("AutoHibernation", S.e(fH, "timeAngle "), new Object[0]);
            int iIntValue = this.f13956Y == 169 ? 10000 : ((Integer) InterfaceC1066e.impl().map(new C0607p0(15)).orElse(0)).intValue();
            if (iIntValue > 0) {
                float f10 = iIntValue;
                if (fH > ((iIntValue - 200) / f10) * 360.0f) {
                    long j10 = iIntValue;
                    C2684a c2684a = this.b.f15934a;
                    if (c2684a != null) {
                        c2684a.b(j10, 0.0f, false);
                    }
                } else {
                    AutoHibernationView autoHibernationView = this.b;
                    boolean zG = Z.a.i().g("camera_snap_paint_second_clockwise", false);
                    C2684a c2684a2 = autoHibernationView.f15934a;
                    if (c2684a2 != null) {
                        c2684a2.e = zG;
                        c2684a2.d = fH;
                        c2684a2.f22334o = false;
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fH / 360.0f, 1.0f);
                        c2684a2.f22327h = valueAnimatorOfFloat;
                        valueAnimatorOfFloat.setDuration((long) (((360.0f - fH) / 360.0f) * f10));
                        c2684a2.f22327h.setInterpolator(new LinearInterpolator());
                        c2684a2.f22327h.addUpdateListener(new X1.a(c2684a2, 1));
                        c2684a2.f22327h.addListener(new C2685b(c2684a2, iIntValue));
                        c2684a2.f22327h.start();
                    }
                }
            }
        }
        int i11 = this.f13956Y;
        if (i11 == 163 || i11 == 167) {
            tb(String.valueOf(((Integer) T3.a.impl().map(new C0630u(13)).orElse(-1)).intValue()), s.d() + "");
        }
        if (this.f13956Y == 167) {
            long jCurrentTimeMillis = System.currentTimeMillis() - ((Long) Optional.ofNullable(getActivity()).map(new C0611q(12)).map(new H(8)).map(new V(6)).orElse(-1L)).longValue();
            A0 a02 = (A0) Z.a.a().v(A0.class);
            if (a02 != null && a02.m(167)) {
                long j11 = Long.parseLong(a02.getComponentValue(167)) / 1000000;
                if (jCurrentTimeMillis < j11) {
                    long j12 = j11 - jCurrentTimeMillis;
                    if (j12 > 200) {
                        float f11 = jCurrentTimeMillis / j11;
                        C2684a c2684a3 = this.b.f15934a;
                        if (c2684a3 != null) {
                            c2684a3.b(j12, f11, true);
                        }
                        StringBuilder sbC = C0589l2.c(j11, "etValue ", " diff ");
                        sbC.append(jCurrentTimeMillis);
                        Log.i("AutoHibernation", sbC.toString(), new Object[0]);
                    }
                }
            }
        }
        vb();
        hb(this.f13954V, this.f13955W);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        InterfaceC1072h.impl().ifPresent(new E0(this, 5));
        this.f13969p = new a();
        requireContext().registerReceiver(this.f13969p, new IntentFilter("android.intent.action.BATTERY_CHANGED"), C2796a.d());
    }

    @Override // S3.a
    public final void registerProtocol() {
        g.a.f8386a.a(InterfaceC1070g.class, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void tb(String str, String str2) {
        int i10 = this.f13956Y;
        if (i10 == 167) {
            this.f13961h.setText(str);
            this.f13961h.setSelected(true);
            this.f13962i.setText(str2);
            this.f13962i.setVisibility(8);
            this.f13963j.setVisibility(8);
            if (s.d() == 2147483640) {
                this.f13963j.setVisibility(0);
            } else {
                this.f13962i.setVisibility(0);
            }
        } else if (i10 == 169) {
            this.d.setText(str);
            this.e.setText(str2);
        } else if (i10 == 180 || i10 == 187 || i10 == 191 || i10 == 214 || i10 == 227) {
            this.f13961h.setText(str);
        } else {
            switch (i10) {
            }
        }
        vb();
    }

    @Override // S3.a
    public final void unRegisterProtocol() {
        g.a.f8386a.b(InterfaceC1070g.class, this);
    }

    public final void vb() {
        String string;
        Calendar calendar = this.f13968o;
        if (calendar != null) {
            calendar.setTimeInMillis(System.currentTimeMillis());
            try {
                int i10 = this.f13968o.get(7);
                string = C2797b.b() ? this.f13965l[i10] : this.f13964k[i10];
            } catch (Exception unused) {
                string = "";
            }
            if (C2797b.b()) {
                StringBuilder sbG = androidx.constraintlayout.core.a.g(string);
                sbG.append(this.f13968o.get(9) == 0 ? this.f13966m : this.f13967n);
                string = sbG.toString();
            }
            StringBuilder sbG2 = androidx.constraintlayout.core.a.g(string);
            sbG2.append((Object) DateFormat.format(this.f13970q, this.f13968o));
            this.f13959f.setText(sbG2.toString());
        }
    }
}
