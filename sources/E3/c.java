package E3;

import A.C0636v0;
import A3.s2;
import P5.C0996g;
import S3.g;
import V3.InterfaceC1065d0;
import V3.V0;
import Xb.C1113c;
import android.content.Intent;
import android.os.Process;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.core.util.Pair;
import androidx.exifinterface.media.ExifInterface;
import b0.A0;
import b0.B0;
import b0.C1284B;
import b0.C1285C;
import b0.C1290c;
import b0.C1291c0;
import b0.C1292d;
import b0.C1295e0;
import b0.C1309l0;
import b0.C1311m0;
import b0.C1335z;
import b0.D;
import b0.E0;
import b0.F;
import b0.F0;
import b0.G;
import b0.I;
import b0.K;
import b0.L;
import b0.O;
import b0.P;
import b0.U0;
import b0.W0;
import b0.Y;
import com.android.camera.R;
import com.android.camera.data.data.m;
import com.android.camera.data.data.o;
import com.android.camera.data.data.v;
import com.android.camera.data.data.w;
import com.android.camera.features.mode.capture.t;
import com.android.camera.features.mode.capture.u;
import com.android.camera.log.Log;
import com.android.camera.module.J;
import com.android.camera.module.loader.base.StartControl;
import com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceItem;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.google.mlkit.common.MlKitException;
import com.xiaomi.camera.basic.Global;
import defpackage.C0489;
import defpackage.C0491;
import e0.q;
import f0.C2289B;
import f0.C2290C;
import f0.C2300b;
import f0.C2319v;
import f0.X;
import f0.d0;
import f0.h0;
import f0.s0;
import j0.C2784a;
import j6.C2797b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;
import k0.C2825a;
import w7.C3593b;
import w7.C3594c;
import y2.e;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends a<J, J> {
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2132c;
    public final StartControl d;
    public final Intent e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f2133f;

    public c(StartControl startControl, Intent intent, boolean z4) {
        super(startControl.getTargetMode());
        this.d = startControl;
        this.f2132c = startControl.getLastMode();
        this.b = startControl.getResetType();
        this.e = intent;
        this.f2133f = z4;
    }

    public static void c(D d, T9.a aVar) {
        d.f11180a = false;
        d.F(aVar, d.getKey(163));
        d.F(aVar, d.getKey(224));
        d.F(aVar, d.getKey(225));
        d.F(aVar, d.getKey(162));
        d.F(aVar, d.getKey(171));
        d.F(aVar, "pref_camera_fun_ar_photo_flashmode_key");
        d.F(aVar, "pref_camera_fun_ar_video_flashmode_key");
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.p3()) {
            d.F(aVar, D.t(173));
            d.F(aVar, D.t(MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR));
            d.F(aVar, D.t(183));
            d.F(aVar, D.t(190));
            d.F(aVar, D.t(162));
            d.F(aVar, D.t(175));
        }
        if (C3594c.c()) {
            d.F(aVar, com.android.camera.data.data.c.getKey4ExternalScreen("pref_camera_flashmode_key_163"));
            d.F(aVar, com.android.camera.data.data.c.getKey4ExternalScreen("pref_camera_flashmode_key_162"));
            d.F(aVar, com.android.camera.data.data.c.getKey4ExternalScreen("pref_camera_flashmode_key_171"));
            d.F(aVar, com.android.camera.data.data.c.getKey4ExternalScreen("pref_camera_flashmode_key_205"));
            d.F(aVar, com.android.camera.data.data.c.getKey4ExternalScreen("pref_camera_flashmode_key_224"));
            d.F(aVar, com.android.camera.data.data.c.getKey4ExternalScreen("pref_camera_flashmode_key_228"));
        }
    }

    public static void d(W0 w02, T9.a aVar) {
        ((C1292d) w02.v(C1292d.class)).getClass();
        aVar.r("pref_ai_audio_new");
        if (!o.m0(162)) {
            ((C1291c0) w02.v(C1291c0.class)).getClass();
            aVar.r("pref_camera_track_focus_key_video");
        }
        aVar.r("pref_direction_audio_cinematic");
    }

    public final void a(T9.a aVar) {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        for (String str : Wb.a.f9859a.keySet()) {
            aVar.r(str);
            aVar.r(str + "female");
            aVar.r(C0636v0.f(162, str));
            aVar.r(C0636v0.f(163, str));
            aVar.r(C0636v0.f(171, str));
            if (c3593b.n1()) {
                aVar.r(C0636v0.f(MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, str));
            }
            if (c3593b.e.v3()) {
                aVar.r(C0636v0.f(173, str));
            }
            C3593b c3593b2 = C3593b.C0436b.f29857a;
            if (c3593b2.C0() || c3593b2.D0() || c3593b2.B0()) {
                aVar.r(C0636v0.f(183, str));
            } else {
                aVar.r(C0636v0.f(161, str));
            }
        }
        for (String str2 : X.b.f9960r) {
            aVar.r(str2);
            aVar.r(C0636v0.f(163, str2));
            aVar.r(C0636v0.f(171, str2));
            int i10 = this.f2130a;
            aVar.r(C0636v0.h(i10, str2, "sub_makeup"));
            aVar.r(C0636v0.h(i10, str2, "sub_filter"));
        }
        C3593b c3593b3 = C3593b.C0436b.f29857a;
        aVar.r(c3593b3.g0() ? C0636v0.g("pref_photo_item_beauty_switch", com.android.camera.data.data.h.d1("female")) : C0636v0.f(163, "pref_photo_item_beauty_switch"));
        aVar.r(C0636v0.f(171, "pref_photo_item_beauty_switch"));
        if (c3593b.e.v3()) {
            aVar.r(C0636v0.f(173, "pref_photo_item_beauty_switch"));
        }
        if (c3593b.n1()) {
            aVar.r(C0636v0.f(MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, "pref_photo_item_beauty_switch"));
        }
        aVar.r(C0636v0.f(162, "pref_video_item_beauty_switch"));
        if (c3593b3.C0() || c3593b3.D0() || c3593b3.B0()) {
            aVar.r(C0636v0.f(183, "pref_video_item_beauty_switch"));
        }
        Iterator<String> it = com.android.camera.data.data.h.a("pref_none_beauty_key").iterator();
        while (it.hasNext()) {
            aVar.r(it.next());
        }
        Iterator<String> it2 = com.android.camera.data.data.h.a("pref_ai_beauty_key").iterator();
        while (it2.hasNext()) {
            aVar.r(it2.next());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:120:0x02c2, code lost:
    
        if (r11 != 32) goto L121;
     */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x058c  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x05a3  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x05ba  */
    @Override // io.reactivex.functions.Function
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object apply(@NonNull Object obj) throws Exception {
        J j10;
        Object obj2;
        String str;
        int i10;
        int i11;
        boolean z4;
        Object obj3;
        com.android.camera.data.data.c cVar;
        int i12;
        H0.f fVarWa;
        i iVar = (i) obj;
        L3.l.g().m("A2:switch_camera_prepare");
        if (!iVar.b()) {
            return new l(234, null);
        }
        if (!N3.d.b()) {
            return new l(229, null);
        }
        if (iVar.get() != null && ((J) iVar.get()).getModuleState().isDeparted()) {
            return new l(225, (J) iVar.get());
        }
        J j11 = (J) iVar.get();
        q qVarF = Z.a.f();
        s0 s0VarI = Z.a.i();
        W0 w0A = Z.a.a();
        int iZ = qVarF.z();
        W0 w0B = ((C2784a.C0314a) Z.a.h()).b(iZ == 0 ? 1 : 0);
        w0B.f();
        int iF = qVarF.F();
        boolean z7 = iF == 1 && !v.V();
        int i13 = this.f2132c;
        int i14 = this.f2130a;
        if (i14 == i13 && (i14 == 183 || i14 == 190)) {
            z7 = false;
        }
        StringBuilder sb2 = new StringBuilder("reconfigureData needResetForFrontZoom:");
        sb2.append(z7);
        sb2.append(" lastCameraId:");
        sb2.append(iF);
        sb2.append(" currentCameraId:");
        sb2.append(iZ);
        sb2.append(" mResetType:");
        int i15 = this.b;
        androidx.concurrent.futures.a.h(sb2, i15, " mLastMode:", i13, " mTargetMode:");
        sb2.append(i14);
        Log.d("FunctionCameraPrepare", sb2.toString(), new Object[0]);
        if (i15 == 8 || ((i13 != 0 && i13 != i14) || z7)) {
            v.j0();
        }
        w0A.f();
        w0A.r("pref_camera_exposure_key");
        ((C2290C) Z.a.i().v(C2290C.class)).reset(i14);
        V0 v02 = (V0) g.a.f8386a.c(V0.class);
        if (v02 != null && (fVarWa = v02.Wa(null)) != null && i13 == 204 && i14 == 204 && fVarWa.a()) {
            str = "FunctionCameraPrepare";
            obj2 = C2290C.class;
            j10 = j11;
        } else {
            D d = (D) w0A.v(D.class);
            F f10 = (F) w0A.v(F.class);
            j10 = j11;
            String persistValue = d.getPersistValue(i13);
            obj2 = C2290C.class;
            String persistValue2 = d.getPersistValue(i14);
            if (persistValue2.matches("^[0-9]+$")) {
                str = "FunctionCameraPrepare";
            } else {
                str = "FunctionCameraPrepare";
                w0A.r(d.getKey(i14));
            }
            if (i15 != 64 && ((i15 != 16 && i15 != 128) || iF != iZ)) {
                if (persistValue2.equals(ExifInterface.GPS_MEASUREMENT_2D) || persistValue2.equals("107")) {
                    w0A.r(d.getKey(i14));
                    w0A.r(f10.getKey(i14));
                }
                if (persistValue.equals(ExifInterface.GPS_MEASUREMENT_2D) || persistValue.equals("107")) {
                    w0A.r(d.getKey(i13));
                    w0A.r(f10.getKey(i13));
                }
                if (i13 == 179 && i14 == 209) {
                    w0A.r(d.getKey(i13));
                    w0A.r(f10.getKey(i13));
                }
            }
        }
        if (i14 == 162) {
            boolean z10 = C3593b.f29847h;
            C3593b.C0436b.f29857a.C();
        }
        qVarF.f();
        if (TextUtils.equals("", qVarF.l("pref_custom_watermark_time", ""))) {
            qVarF.r("pref_custom_watermark_time");
        }
        if (i14 == 167) {
            String strL = w0A.l("pref_qc_camera_iso_key", SessionDescription.SUPPORTED_SDP_VERSION);
            boolean z11 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            if (!C1113c.c(strL, Global.getApplication().getResources().getStringArray((c3593b.E1() || c3593b.e.E6()) ? R.array.dv : R.array.du))) {
                w0A.r("pref_qc_camera_iso_key");
            }
        }
        boolean z12 = C3593b.f29847h;
        C3593b c3593b2 = C3593b.C0436b.f29857a;
        if (!c3593b2.e.X6()) {
            w0A.r("pref_camera_from_super_nigtht_video_module");
        }
        if (!c3593b2.E1()) {
            w0A.r("pref_camera_from_pro_video_module");
        }
        if (!C2797b.f23006v) {
            qVarF.r("pref_camera_facedetection_key");
            qVarF.r("pref_camera_portrait_with_facebeauty_key");
            qVarF.r("pref_camera_facedetection_auto_hidden_key");
            qVarF.r("pref_camera_video_show_faceview");
            qVarF.r("pref_camera_dual_enable_key");
            qVarF.r("pref_camera_dual_sat_enable_key");
            qVarF.r("pref_camera_mfnr_sat_enable_key");
            qVarF.r("pref_camera_sr_enable_key");
            qVarF.r("pref_camera_parallel_process_enable_key");
            qVarF.r("pref_camera_quick_shot_anim_enable_key");
            qVarF.r("pref_camera_video_sat_enable_key");
            qVarF.r("pref_camera_touch_focus_delay_key");
            qVarF.r("pref_camera_quick_shot_enable_key");
            qVarF.r("pref_video_capture_repeating");
            qVarF.r("pref_video_dump_ndd");
        }
        String strL2 = qVarF.l("pref_camera_antibanding_key", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
        kotlin.jvm.internal.l.f(strL2, "<this>");
        Pattern patternCompile = Pattern.compile("^[0-9]+$");
        kotlin.jvm.internal.l.e(patternCompile, "compile(...)");
        if (!patternCompile.matcher(strL2).matches()) {
            qVarF.r("pref_camera_antibanding_key");
        }
        C0491 c0491 = c3593b2.e;
        if ((i15 == 8 || i15 == 2) && c0491.d4()) {
            w0A.r("pref_camera_pixel_lens");
        }
        if (i15 != 2) {
            if (i15 != 4) {
                if (i15 == 8 || i15 == 16) {
                    if (i14 == 166 || i14 == 167) {
                        i12 = 0;
                        qVarF.X(i12);
                    } else {
                        if (i14 == 171) {
                            C0491 c04912 = c3593b2.e;
                            c04912.getClass();
                            if (c04912.U4()) {
                            }
                            qVarF.X(i12);
                        }
                        i12 = iZ;
                        qVarF.X(i12);
                    }
                }
                i10 = i14;
                i11 = iZ;
                z4 = false;
            }
            qVarF.p(0L, "open_camera_fail_key");
            C1295e0 c1295e0 = (C1295e0) w0A.v(C1295e0.class);
            C2289B c2289b = (C2289B) s0VarI.v(C2289B.class);
            c2289b.k(1);
            C2289B.a aVar = c2289b.b;
            synchronized (aVar) {
                aVar.f21749a.clear();
            }
            c2289b.i();
            if (c1295e0 != null) {
                if (!com.android.camera.data.data.c.VALUE_OFF.equals(c1295e0.getComponentValue(163))) {
                    w0A.q(c1295e0.getKey(163), com.android.camera.data.data.c.VALUE_OFF);
                }
                if (!com.android.camera.data.data.c.VALUE_OFF.equals(c1295e0.getComponentValue(161))) {
                    w0A.q(c1295e0.getKey(161), com.android.camera.data.data.c.VALUE_OFF);
                }
                if (!com.android.camera.data.data.c.VALUE_OFF.equals(c1295e0.getComponentValue(172))) {
                    w0A.q(c1295e0.getKey(172), com.android.camera.data.data.c.VALUE_OFF);
                }
                if (!com.android.camera.data.data.c.VALUE_OFF.equals(c1295e0.getComponentValue(162))) {
                    w0A.q(c1295e0.getKey(162), com.android.camera.data.data.c.VALUE_OFF);
                }
                if (!c0491.c5() && !com.android.camera.data.data.c.VALUE_OFF.equals(c1295e0.getComponentValue(173))) {
                    w0A.q(c1295e0.getKey(173), com.android.camera.data.data.c.VALUE_OFF);
                }
                if (!com.android.camera.data.data.c.VALUE_OFF.equals(c1295e0.getComponentValue(175))) {
                    w0A.q(c1295e0.getKey(175), com.android.camera.data.data.c.VALUE_OFF);
                }
            }
            C2300b c2300b = (C2300b) s0VarI.v(C2300b.class);
            if (c2300b != null) {
                c2300b.k(false);
            }
            C2319v c2319v = (C2319v) s0VarI.v(C2319v.class);
            if (c2319v != null) {
                c2319v.f21977a = false;
                c2319v.b = false;
            }
            ((Y) w0A.v(Y.class)).getClass();
            w0A.r("key_new_slow_motion");
            d0 d0Var = (d0) Z.a.i().v(d0.class);
            d0Var.f21802g0.clear();
            d0Var.f21804h0.clear();
            int iMyPid = Process.myPid();
            if (iMyPid != qVarF.i("pref_last_camera_process_id", -1)) {
                qVarF.o(iMyPid, "pref_last_camera_process_id");
            }
            i11 = iZ;
            b(w0A, w0A, w0B, w0B, qVarF, qVarF);
            Z.a.g().z();
            h0 h0Var = (h0) s0VarI.v(h0.class);
            h0Var.setComponentValue(162, com.android.camera.data.data.c.VALUE_OFF);
            h0Var.setComponentValue(214, com.android.camera.data.data.c.VALUE_OFF);
            h0Var.setComponentValue(227, com.android.camera.data.data.c.VALUE_OFF);
            if (c3593b2.C0() || c3593b2.D0() || c3593b2.B0()) {
                d0.j jVarG = Z.a.g();
                jVarG.f();
                jVarG.r("pref_live_music_path_key");
                jVarG.r("pref_live_music_hint_key");
                jVarG.r("pref_live_speed_key");
                jVarG.b();
            }
            if (i14 == 180 && c3593b2.E1()) {
                qVarF.r("pref_camera_pro_video_log_format");
                qVarF.r("pref_camera_pro_video_log_format_cinemaster");
            }
            if (c3593b2.O0()) {
                qVarF.r("pref_gallery_mode");
            }
            e.a.f30231a.Je();
            i10 = i14;
            z4 = true;
        } else {
            i10 = i14;
            i11 = iZ;
            int iMyPid2 = Process.myPid();
            if (iMyPid2 != qVarF.i("pref_last_camera_process_id", -1)) {
                qVarF.o(iMyPid2, "pref_last_camera_process_id");
                b(w0A, w0A, w0B, w0B, qVarF, qVarF);
            } else {
                if (qVarF.H() && !this.f2133f) {
                    b(w0A, w0A, w0B, w0B, qVarF, qVarF);
                }
                z4 = false;
            }
            z4 = true;
        }
        w0A.b();
        qVarF.b();
        int i16 = i11;
        if (z4) {
            C0996g c0996gO = F3.f.T().O(C2825a.b(i16, i10, true));
            if (c0996gO != null) {
                ((C2784a.C0314a) Z.a.h()).d(this.f2130a, i16, c0996gO, qVarF.f21573r, this.b, C3593b.J());
                InterfaceC1065d0.impl().ifPresent(new b(this, 0));
            } else {
                Log.w(str, "reInitComponent CameraCapabilities is null", new Object[0]);
            }
            String[] strArr = s0VarI.f21948o;
            Intent intent = this.e;
            if (strArr != null) {
                intent.removeExtra("foreground_input");
                s0VarI.f21948o = null;
                t tVar = new t();
                u uVar = (u) BaseWorkspaceItem.createOfficialItem("Global", u.class, tVar.getWorkspaceDir(), true, SessionDescription.SUPPORTED_SDP_VERSION, "Agent", Global.getApplication(), this.f2130a, false, strArr);
                for (com.android.camera.data.data.c cVar2 : uVar.getComponentDataList(i10)) {
                    String valueFromParametersMatchStart = uVar.getValueFromParametersMatchStart(cVar2.getKey(i10));
                    if (valueFromParametersMatchStart != null) {
                        if (cVar2 instanceof com.android.camera.data.data.f) {
                            obj3 = obj2;
                            obj2 = obj3;
                        } else {
                            String str2 = cVar2.TAG;
                            str2.getClass();
                            if (str2.equals("ComponentManuallyEV")) {
                                B0 b02 = (B0) Z.a.a().v(B0.class);
                                boolean zI = Z.a.f().I();
                                if (zI) {
                                    b02.getClass();
                                    if (B0.l(i10)) {
                                        obj3 = obj2;
                                        cVar = b02;
                                        if (cVar != null) {
                                            cVar.setComponentValue(i10, valueFromParametersMatchStart);
                                        }
                                        obj2 = obj3;
                                    } else {
                                        if (zI) {
                                            boolean z13 = C3593b.f29847h;
                                            if (C3593b.C0436b.f29857a.e.b6()) {
                                                b02.getClass();
                                                if (B0.k(i10)) {
                                                }
                                                if (cVar != null) {
                                                }
                                                obj2 = obj3;
                                            }
                                        }
                                        obj3 = obj2;
                                        C2290C c2290c = (C2290C) Z.a.i().v(obj3);
                                        boolean z14 = c2290c.f21750f;
                                        cVar = c2290c;
                                        if (!z14) {
                                            cVar = null;
                                        }
                                        if (cVar != null) {
                                        }
                                        obj2 = obj3;
                                    }
                                }
                            } else {
                                if (str2.equals("ComponentConfigTrackFocus")) {
                                    ((e0.j) Z.a.f().v(e0.j.class)).k(i10, true);
                                    com.android.camera.data.data.h.q1(i10, valueFromParametersMatchStart.equals(com.android.camera.data.data.c.VALUE_ON));
                                } else {
                                    cVar2.setComponentValue(i10, valueFromParametersMatchStart);
                                }
                                obj3 = obj2;
                                obj2 = obj3;
                            }
                        }
                    }
                }
                d0 d0Var2 = (d0) Z.a.i().v(d0.class);
                ArrayList arrayList = ((X) Z.a.i().v(X.class)).f12815a;
                if ((arrayList == null || arrayList.isEmpty()) && d0Var2.f21811l) {
                    w wVar = new w(R.drawable.ic_shine_off, R.string.fij, "pref_beautify_skin_smooth_ratio_key");
                    arrayList = new ArrayList(1);
                    arrayList.add(wVar);
                }
                if (arrayList != null) {
                    W0 w0A2 = Z.a.a();
                    w0A2.f();
                    Iterator it = arrayList.iterator();
                    boolean z15 = false;
                    while (it.hasNext()) {
                        String str3 = ((w) it.next()).f12825c;
                        String valueFromParameters = uVar.getValueFromParameters(str3);
                        if (valueFromParameters != null) {
                            int iIntValue = Integer.valueOf(valueFromParameters).intValue();
                            if (iIntValue != 0) {
                                z15 = true;
                            }
                            w0A2.o(iIntValue, com.android.camera.data.data.h.v1(str3));
                        }
                    }
                    w0A2.b();
                    if (z15) {
                        com.android.camera.data.data.j.n0(false);
                        com.android.camera.data.data.j.C0(true);
                        com.android.camera.data.data.j.A0(i10, true);
                    }
                }
                tVar.onDataChanged(i10);
                j10.getZoomManager().V2(2);
                s0VarI.f21947n = new Pair<>(Integer.valueOf(i16), Integer.valueOf(i10));
            } else {
                intent.removeExtra("foreground_input");
                s0VarI.f21947n = null;
                s0VarI.f21944k = null;
            }
        }
        Pair<Integer, Integer> pair = s0VarI.f21947n;
        if (pair != null && (pair.first.intValue() != i16 || pair.second.intValue() != i10)) {
            s0VarI.f21947n = null;
            s0VarI.f21944k = null;
            s0VarI.f21946m = null;
        }
        L3.l.g().c("A2:switch_camera_prepare");
        return iVar;
    }

    public final void b(W0 w02, T9.a aVar, W0 w03, W0 w04, q qVar, T9.a aVar2) {
        c((D) w02.v(D.class), aVar);
        c((D) w03.v(D.class), w04);
        ((F) w02.v(F.class)).s(aVar);
        ((F) w03.v(F.class)).s(w04);
        if (!Z.a.f().g("pref_retain_filter_key", false)) {
            C1284B c1284b = (C1284B) w02.v(C1284B.class);
            c1284b.getClass();
            Iterator<Integer> it = C1284B.e.iterator();
            while (it.hasNext()) {
                aVar.r(c1284b.getKey(it.next().intValue()));
            }
            C1284B c1284b2 = (C1284B) w03.v(C1284B.class);
            c1284b2.getClass();
            Iterator<Integer> it2 = C1284B.e.iterator();
            while (it2.hasNext()) {
                w04.r(c1284b2.getKey(it2.next().intValue()));
            }
            ((C1285C) w02.v(C1285C.class)).k(aVar);
            ((C1285C) w03.v(C1285C.class)).k(w04);
            b0.J j10 = (b0.J) w02.v(b0.J.class);
            j10.getClass();
            Iterator<Integer> it3 = b0.J.b.iterator();
            while (it3.hasNext()) {
                aVar.r(j10.getKey(it3.next().intValue()));
            }
            b0.J j11 = (b0.J) w03.v(b0.J.class);
            j11.getClass();
            Iterator<Integer> it4 = b0.J.b.iterator();
            while (it4.hasNext()) {
                w04.r(j11.getKey(it4.next().intValue()));
            }
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.e.getClass();
        }
        d(w02, aVar);
        d(w02, w04);
        C0491 c0491 = C3593b.C0436b.f29857a.e;
        c0491.getClass();
        if (c0491 instanceof C0489) {
            ((L) w02.v(L.class)).getClass();
            aVar.r("pref_motion_capture_status");
        }
        m.a();
        boolean zG = Z.a.f().g("pref_retain_beauty_key", true);
        int i10 = this.f2130a;
        if (!zG) {
            a(aVar);
            a(w04);
            aVar.q("pref_skin_color_type_key", SessionDescription.SUPPORTED_SDP_VERSION);
            w04.q("pref_skin_color_type_key", SessionDescription.SUPPORTED_SDP_VERSION);
            Iterator<Map.Entry<String, ?>> it5 = w02.k().getAll().entrySet().iterator();
            while (it5.hasNext()) {
                String key = it5.next().getKey();
                if (key.startsWith("pref_beauty_switch")) {
                    aVar.r(key);
                }
            }
            Iterator<Map.Entry<String, ?>> it6 = w03.k().getAll().entrySet().iterator();
            while (it6.hasNext()) {
                String key2 = it6.next().getKey();
                if (key2.startsWith("pref_beauty_switch")) {
                    w04.r(key2);
                }
            }
            I i11 = (I) w02.v(I.class);
            i11.getClass();
            Iterator<Integer> it7 = I.f11213a.iterator();
            while (it7.hasNext()) {
                aVar.r(i11.getKey(it7.next().intValue()));
            }
            I i12 = (I) w03.v(I.class);
            i12.getClass();
            Iterator<Integer> it8 = I.f11213a.iterator();
            while (it8.hasNext()) {
                w04.r(i12.getKey(it8.next().intValue()));
            }
            P p10 = (P) w02.v(P.class);
            aVar.r(p10.getKey(i10));
            w04.r(p10.getKey(i10));
        }
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.e.M2() && !Z.a.f().g("pref_retain_ai_scene_key", true)) {
            ((C1290c) w02.v(C1290c.class)).h(i10, aVar);
            ((C1290c) w03.v(C1290c.class)).h(i10, w04);
        }
        if (s2.p()) {
            boolean z7 = C3593b.f29847h;
            if (!Z.a.f().g("pref_retain_live_shot", !c3593b.e.Z1())) {
                ((G) w02.v(G.class)).g(aVar, null);
                ((G) w03.v(G.class)).g(w04, null);
            }
        }
        if (m.k() && (!Z.a.f().g("pref_retain_portrait_zoom_key", true) || !Z.a.f().g("pref_rset_portrait_zoom_key", false))) {
            Log.d("FunctionCameraPrepare", "resetConfigurations resetPortraitZoom", new Object[0]);
            aVar.m("pref_ultra_wide_bokeh_enabled", false);
            w04.m("pref_ultra_wide_bokeh_enabled", false);
            aVar.r(((C1309l0) w02.v(C1309l0.class)).getKey(171));
            w04.r(((C1309l0) w03.v(C1309l0.class)).getKey(171));
            aVar2.m("pref_rset_portrait_zoom_key", true);
        }
        if (c3593b.e.b6()) {
            if (!Z.a.f().g("pref_retain_manually_ev_key", false)) {
                B0 b02 = (B0) w02.v(B0.class);
                b02.removeRetainPreference(163, aVar);
                b02.removeRetainPreference(162, aVar);
                B0 b03 = (B0) w03.v(B0.class);
                b03.removeRetainPreference(163, w04);
                b03.removeRetainPreference(162, w04);
            }
            ((B0) w02.v(B0.class)).removeRetainPreference(227, aVar);
            ((B0) w03.v(B0.class)).removeRetainPreference(227, w04);
        }
        if (!Z.a.f().g("pred_retain_pro_params_key", true)) {
            Object[] objArr = {167, 180, 169};
            ArrayList arrayList = new ArrayList(3);
            for (int i13 = 0; i13 < 3; i13++) {
                Object obj = objArr[i13];
                Objects.requireNonNull(obj);
                arrayList.add(obj);
            }
            List listUnmodifiableList = Collections.unmodifiableList(arrayList);
            Object[] objArr2 = {B0.class, A0.class, F0.class, U0.class, E0.class, K.class};
            ArrayList arrayList2 = new ArrayList(6);
            for (int i14 = 0; i14 < 6; i14++) {
                Object obj2 = objArr2[i14];
                Objects.requireNonNull(obj2);
                arrayList2.add(obj2);
            }
            List<Class> listUnmodifiableList2 = Collections.unmodifiableList(arrayList2);
            Iterator it9 = listUnmodifiableList.iterator();
            while (it9.hasNext()) {
                int iIntValue = ((Integer) it9.next()).intValue();
                for (Class cls : listUnmodifiableList2) {
                    ((com.android.camera.data.data.c) w02.v(cls)).removeRetainPreference(iIntValue, aVar);
                    ((com.android.camera.data.data.c) w03.v(cls)).removeRetainPreference(iIntValue, w04);
                }
                if (((C1311m0) Z.a.a().v(C1311m0.class)).f21857d0) {
                    ((C1311m0) w02.v(C1311m0.class)).removeRetainPreference(iIntValue, aVar);
                    ((C1311m0) w03.v(C1311m0.class)).removeRetainPreference(iIntValue, w04);
                }
            }
        }
        C3593b c3593b2 = C3593b.C0436b.f29857a;
        c3593b2.W();
        aVar.r("pref_slow_motion_menu");
        w04.r("pref_slow_motion_menu");
        c3593b2.z();
        ((C1335z) w02.v(C1335z.class)).getClass();
        aVar.r("pref_camera_e_s_p_key");
        ((C1335z) w03.v(C1335z.class)).getClass();
        w04.r("pref_camera_e_s_p_key");
        O o10 = (O) w02.v(O.class);
        o10.g(aVar);
        o10.g(w04);
        c3593b2.h1();
        w04.b();
        if (qVar.g("pref_retain_camera_asd_night_key", true)) {
            return;
        }
        aVar2.r("pref_super_night_force_disabled");
    }
}
