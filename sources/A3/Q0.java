package A3;

import A.C0534a2;
import A.C0535a3;
import A.C0542c0;
import A.C0548d1;
import A.C0558f1;
import A.C0561g;
import A.C0563g1;
import A.C0576j;
import A.C0579j2;
import A.C0581k;
import A.C0586l;
import A.C0587l0;
import A.C0593m1;
import A.C0594m2;
import A.C0597n0;
import A.C0598n1;
import A.C0607p0;
import A.C0611q;
import A.C0617r1;
import A.C0620s;
import A.C0622s1;
import A.C0627t1;
import A.C0644w3;
import A.N3;
import A.RunnableC0541c;
import A.RunnableC0621s0;
import A.b4;
import Ge.a;
import P5.AbstractC0984a;
import P5.C0996g;
import P5.C0998h;
import P5.C1033z;
import S0.i;
import S3.g;
import V3.InterfaceC1058a;
import V3.InterfaceC1060b;
import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.InterfaceC1068f;
import V3.InterfaceC1071g0;
import V3.InterfaceC1078k;
import V3.InterfaceC1082m;
import V3.InterfaceC1086o;
import V3.InterfaceC1087o0;
import V3.InterfaceC1092r0;
import V3.InterfaceC1094s0;
import V3.InterfaceC1097u;
import V3.InterfaceC1098u0;
import V3.InterfaceC1101w;
import V3.InterfaceC1105y;
import V3.InterfaceC1107z;
import V3.InterfaceC1108z0;
import V9.a;
import Xb.C1116f;
import a4.InterfaceC1160a;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Size;
import android.util.SparseBooleanArray;
import android.view.MotionEvent;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.ItemTouchHelper;
import b0.C1284B;
import b0.C1289b0;
import b0.C1290c;
import b0.C1291c0;
import b0.C1292d;
import b0.C1293d0;
import b0.C1295e0;
import b0.C1297f0;
import b0.C1300h;
import b0.C1301h0;
import b0.C1302i;
import b0.C1305j0;
import b0.C1309l0;
import b0.C1311m0;
import b0.C1329w;
import b0.C1331x;
import b0.C1333y;
import b0.C1335z;
import b0.C1336z0;
import c0.C1409a;
import c0.C1410b;
import c0.C1411c;
import c5.C1426a;
import com.android.camera.ActivityBase;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.ThermalDetector;
import com.android.camera.data.data.runing.ComponentRunningTiltValue;
import com.android.camera.display.manager.CamLayoutManagerImpl;
import com.android.camera.effect.EffectController;
import com.android.camera.features.mode.capture.CaptureModule;
import com.android.camera.fragment.film.FilmItem;
import com.android.camera.fragment.music.LiveMusicActivity;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.android.camera.guide.DualScreenManager;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.module.Camera2Module;
import com.android.camera.module.FakerModule;
import com.android.camera.module.VideoBase;
import com.android.camera.module.VideoModule;
import com.android.camera.module.loader.base.StartControl;
import com.android.camera2.compat.theme.custom.cv.widget.MiuiWidgetUtil;
import com.arcsoft.camera.wideselfie.ArcWideSelfieDef;
import com.faceunity.core.camera.FUCameraConstants;
import com.faceunity.toolbox.media.FUMediaConstants;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.mlkit.common.MlKitException;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.fenshen.FenShenCam;
import com.xiaomi.microfilm.vlog.vv.FragmentVVPreview;
import com.xiaomi.microfilm.vlog.vv.FragmentVVPreviewItem;
import com.xiaomi.microfilm.vlog.vv.VVItem;
import com.xiaomi.microfilm.vlog.vv.VVWorkspaceActivity;
import com.xiaomi.microfilm.vlogpro.vp.FragmentVlogProPreview;
import com.xiaomi.microfilm.vlogpro.vp.VPItem;
import com.xiaomi.mimoji.common.bean.AvatarItem;
import com.xiaomi.onetrack.util.ab;
import d0.C2188a;
import d0.C2189b;
import d6.C2215h;
import defpackage.C0491;
import f0.C2288A;
import f0.C2291D;
import f0.C2292E;
import f0.C2295H;
import f0.C2297J;
import f0.C2299a;
import f0.C2300b;
import f0.C2301c;
import f0.C2302d;
import f0.C2304f;
import f0.C2308j;
import f0.C2309k;
import f0.C2310l;
import f0.C2311m;
import f0.C2312n;
import f0.C2313o;
import f0.C2314p;
import f0.C2319v;
import g0.C2618a;
import j0.C2784a;
import j4.C2792a;
import j6.C2799d;
import j6.C2802g;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;
import k0.C2825a;
import ka.C2844b;
import kb.InterfaceC2845a;
import miuix.appcompat.app.AlertDialog;
import n9.C3012E;
import org.apache.poi.hssf.record.UnknownRecord;
import s0.C3290b;
import s0.C3294f;
import s0.C3299k;
import vb.C3503b;
import w7.C3593b;
import w7.C3594c;
import x3.C3618d;

/* JADX INFO: loaded from: classes2.dex */
public final class Q0 implements V3.B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ActivityBase f565a;
    public int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f566c;
    public boolean d;

    public static void Aa(String str, boolean z4) {
        V3.e1 e1VarA = V3.e1.a();
        if (e1VarA != null) {
            e1VarA.setTipsState(str, z4);
        }
    }

    public static void Ac(boolean z4) {
        X3.e eVarA;
        Log.d("ConfigChangeImpl", A.O.b("updateComponentFilter: close = ", z4), new Object[0]);
        f0.s0 s0VarI = Z.a.i();
        b0.W0 w0A = Z.a.a();
        f0.L l8 = (f0.L) s0VarI.v(f0.L.class);
        C1284B c1284b = (C1284B) w0A.v(C1284B.class);
        e0.q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        if ((l8.isEmpty() || l8.j(iB) == z4) && (c1284b.isEmpty() || c1284b.j(iB) == z4)) {
            return;
        }
        l8.l(iB, z4);
        c1284b.l(iB, z4);
        com.android.camera.fragment.beauty.F.c(true);
        if (z4 && (eVarA = X3.e.a()) != null && n9()) {
            eVarA.A6();
        }
    }

    public static void Cb() {
        int i10 = 1;
        int i11 = 10;
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.Q3()) {
            V3.j1.impl().ifPresent(new A.G(i11));
            V3.B.impl().ifPresent(new A.H(8));
            Optional<U> map = InterfaceC1065d0.impl().map(new C0714o0(i10));
            Boolean bool = Boolean.FALSE;
            boolean zBooleanValue = ((Boolean) map.orElse(bool)).booleanValue();
            boolean zBooleanValue2 = ((Boolean) InterfaceC1065d0.impl().map(new A.J(1)).orElse(bool)).booleanValue();
            if (zBooleanValue) {
                InterfaceC1065d0.impl().ifPresent(new C0587l0(10));
            }
            if (zBooleanValue2) {
                InterfaceC1065d0.impl().ifPresent(new A.r(9));
            }
        }
    }

    public static void Fb(String str) {
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_common_tips";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.a(new Lb.a("mic_audio_tips", str));
        iVar.d();
    }

    @JacocoIgnore(ignore = false, key = "isSupportCvLens", type = 2)
    public static void G() {
        com.android.camera.data.data.v.p0(SessionDescription.SUPPORTED_SDP_VERSION);
        InterfaceC1086o.impl().ifPresent(new com.android.camera.features.mode.capture.i(27));
        V3.L.impl().ifPresent(new A.r(5));
    }

    public static void Gd(boolean z4) {
        X3.e eVarA;
        Log.d("ConfigChangeImpl", A.O.b("updateComponentPortraitStyleFilter: close = ", z4), new Object[0]);
        b0.Q q10 = (b0.Q) Z.a.a().v(b0.Q.class);
        e0.q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        if (q10.isEmpty()) {
            return;
        }
        if (q10.b == null) {
            q10.b = new SparseBooleanArray();
        }
        if (q10.b.get(iB) == z4) {
            return;
        }
        q10.j(iB, z4);
        if (z4 && (eVarA = X3.e.a()) != null && n9()) {
            eVarA.A6();
        }
    }

    public static void H9(int i10) {
        V3.c1 c1VarA;
        b0.F f10 = (b0.F) Z.a.a().v(b0.F.class);
        if (f10.isEmpty() || (c1VarA = V3.c1.a()) == null) {
            return;
        }
        String componentValue = f10.getComponentValue(i10);
        if ("on".equals(componentValue) || "normal".equals(componentValue)) {
            c1VarA.alertHDR(0, false, false);
        } else if (c1VarA.isHDRShowing()) {
            c1VarA.alertHDR(8, false, false);
        }
    }

    public static boolean K8() {
        Optional map = Z.a.f().t(e0.p.class).map(new C0581k(2));
        Boolean bool = Boolean.FALSE;
        if (((Boolean) map.orElse(bool)).booleanValue()) {
            return ((Boolean) InterfaceC1065d0.impl().map(new C0586l(3)).orElse(bool)).booleanValue();
        }
        return true;
    }

    @JacocoIgnore(ignore = false, key = "isSupportCvType", type = 0)
    public static void Ld(boolean z4) {
        e0.q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        C1329w c1329w = (C1329w) Z.a.a().v(C1329w.class);
        boolean z7 = C3593b.f29847h;
        if (!C3593b.C0436b.f29857a.e.c3() || c1329w.isEmpty() || c1329w.j(iB) == z4) {
            return;
        }
        if (z4 && IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(c1329w.getComponentValue(FragmentTopAlert.FRAGMENT_INFO))) {
            V3.e1.impl().ifPresent(new A.G(6));
        }
        c1329w.k(iB, z4);
    }

    public static void Ma(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(String.valueOf(173), str);
        String strValueOf = String.valueOf(174);
        if ("".equals(str2)) {
            str2 = String.valueOf(30);
        }
        bundle.putString(strValueOf, str2);
        V3.e1.impl().ifPresent(new A.W1(bundle, 1));
    }

    public static boolean S() {
        e0.q qVar = ((C2784a.C0314a) Z.a.h()).b;
        if (qVar.B(qVar.f21573r) != 169) {
            return false;
        }
        f0.s0 s0VarI = Z.a.i();
        qVar.Y(162);
        s0VarI.m("pref_video_speed_fast_key", false);
        return true;
    }

    public static void Td(boolean z4) {
        e0.q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        b0.V v2 = (b0.V) Z.a.a().v(b0.V.class);
        if (v2.isEmpty()) {
            return;
        }
        SparseBooleanArray sparseBooleanArray = v2.f11235a;
        if ((sparseBooleanArray == null ? false : sparseBooleanArray.get(iB)) == z4) {
            return;
        }
        v2.m(iB, z4);
    }

    public static void Zb(String str, boolean z4) {
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_common";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.c(str, "attr_feature_name");
        iVar.c(Eg.V.c(z4), "attr_value");
        iVar.d();
    }

    public static void Zc(String str, boolean z4) {
        b0.D d = (b0.D) Z.a.a().v(b0.D.class);
        e0.q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        if (d.isEmpty() || d.f11180a == z4) {
            return;
        }
        if (z4 && d.getComponentValue(iB).equals(ExifInterface.GPS_MEASUREMENT_2D) && "d".equals(str)) {
            return;
        }
        d.f11180a = z4;
        V3.e1.impl().ifPresent(new A.H(7));
    }

    public static void ac(String str, boolean z4) {
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_common";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.c(Eg.V.c(z4), str);
        iVar.b(new A4.a(1));
        iVar.d();
    }

    public static void fa() {
        Z.a.i().n(-1.0f, "pref_video_bokeh_adjust_key");
        Z.a.i().o(0, "pref_video_bokeh_color_retention_mode_key");
        com.android.camera.data.data.h.s1(false);
    }

    public static void i8(InterfaceC1086o interfaceC1086o) {
        interfaceC1086o.ib(34, false, false, new Object[0]);
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.G0() && com.android.camera.data.data.o.S()) {
            a.c.f9012i.b(false);
        }
    }

    public static void jc(String str) {
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_video";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.c(Eg.V.p(str), "attr_video_quality");
        iVar.d();
    }

    @JacocoForceIgnore
    public static boolean n9() {
        return ((Boolean) InterfaceC1065d0.impl().map(new H(0)).orElse(Boolean.FALSE)).booleanValue();
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoFilter", type = 2)
    public static void na() {
        com.android.camera.data.data.h.p1(P0.d.f6479w);
    }

    public static boolean r9(com.android.camera.module.J j10) {
        if (j10 instanceof VideoBase) {
            return j10.isRecording();
        }
        return false;
    }

    public static void sc(boolean z4) {
        e0.q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        C1290c c1290c = (C1290c) Z.a.a().v(C1290c.class);
        if (c1290c.isEmpty()) {
            return;
        }
        if (c1290c.f11260a == null) {
            c1290c.f11260a = new SparseBooleanArray();
        }
        if (c1290c.f11260a.get(iB) == z4) {
            return;
        }
        c1290c.j(iB, z4);
        V3.e1.impl().ifPresent(new C0534a2(4));
    }

    public static void v2() {
        boolean z4 = Z.a.g().f20609l;
        boolean z7 = !z4;
        LogU.i("ConfigChangeImpl", "configFriendMode: " + z7);
        Optional<V3.U> optionalImpl = V3.U.impl();
        if (!z4 && optionalImpl.isPresent()) {
            optionalImpl.ifPresent(new A.B(8));
            return;
        }
        if (z4 && optionalImpl.isPresent()) {
            optionalImpl.get().tryStopFriendProcess();
            Ib.i iVar = new Ib.i();
            iVar.f3746a = "key_multi_link_click";
            Ib.g gVar = new Ib.g();
            gVar.f3742a = new LinkedHashMap();
            gVar.b = new LinkedHashMap();
            gVar.e = new LinkedHashMap();
            iVar.b = gVar;
            iVar.a(new Nb.a("click_menu_exit", "master", null));
            iVar.d();
            return;
        }
        InterfaceC1065d0.impl().ifPresent(new X(z7, 0));
        if (z4) {
            return;
        }
        Ib.i iVar2 = new Ib.i();
        iVar2.f3746a = "key_multi_link_click";
        Ib.g gVar2 = new Ib.g();
        gVar2.f3742a = new LinkedHashMap();
        gVar2.b = new LinkedHashMap();
        gVar2.e = new LinkedHashMap();
        iVar2.b = gVar2;
        iVar2.c("click_remote_control", "attr_feature_name");
        iVar2.d();
    }

    public static void wc(boolean z4) {
        X3.e eVarA;
        e0.q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        b0.N n5 = (b0.N) Z.a.a().v(b0.N.class);
        if (n5.g(iB) == z4) {
            return;
        }
        n5.h(iB, z4);
        if (z4 && (eVarA = X3.e.a()) != null && n9()) {
            eVarA.A6();
        }
        V3.F0 f0A = V3.F0.a();
        if (f0A != null) {
            f0A.gf(UnknownRecord.PHONETICPR_00EF, true);
        }
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isSupportCvType", type = 0)
    public final void A4(String str) {
        int iV9 = v9();
        C1329w c1329w = (C1329w) Z.a.a().v(C1329w.class);
        String componentValue = c1329w.getComponentValue(iV9);
        if (str != null && !str.equals(componentValue)) {
            c1329w.setComponentValue(iV9, str);
        }
        h8().ifPresent(new C0672d(this, 1));
    }

    @Override // V3.B
    public final void A8(boolean z4) {
        if (s9()) {
            boolean z7 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3593b.d0()) {
                int iV9 = v9();
                if (iV9 == 162 || iV9 == 180 || iV9 == 164 || iV9 == 227) {
                    V3.c1.impl().ifPresent(new C0722r0(z4, 1));
                    Fb("mic_jam_tip");
                }
            }
        }
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public final void Ad() {
        V3.c1 c1VarA;
        com.android.camera.module.J jOrElse = h8().orElse(null);
        if (jOrElse == null || (c1VarA = V3.c1.a()) == null) {
            return;
        }
        int i10 = (!com.android.camera.data.data.v.q(v9()) || r9(jOrElse)) ? -1 : R.string.gge;
        c1VarA.alertAiAudioSingleBGHint(i10 != -1 ? 0 : 8, i10);
        Log.d("ConfigChangeImpl", "reCheckAiAudioSingle:alertAiAudioSingleBGHint", new Object[0]);
    }

    @Override // V3.B
    public final void Ah(boolean z4) {
        Optional<com.android.camera.module.J> optionalH8 = h8();
        if (s9()) {
            int moduleIndex = optionalH8.get().getModuleIndex();
            if (moduleIndex != 167 && moduleIndex != 180 && moduleIndex != 164) {
                if (!com.android.camera.module.L.g()) {
                    return;
                }
                boolean z7 = C3593b.f29847h;
                if (!C3593b.C0436b.f29857a.r0()) {
                    return;
                }
            }
            if (((C1311m0) Z.a.a().v(C1311m0.class)).f21857d0 || moduleIndex == 164 || moduleIndex == 225) {
                boolean z10 = C3593b.f29847h;
                C3593b.C0436b.f29857a.getClass();
                if (C3593b.G() && !C3294f.u() && moduleIndex != 164) {
                    V3.e1.impl().ifPresent(new C0563g1(12));
                    return;
                }
                boolean zBooleanValue = ((Boolean) V3.e1.impl().map(new C0593m1(0)).orElse(Boolean.FALSE)).booleanValue();
                V3.c1 c1VarA = V3.c1.a();
                if (c1VarA == null || zBooleanValue) {
                    return;
                }
                if (com.android.camera.module.L.m(moduleIndex) ? ed() : G8()) {
                    c1VarA.alertParameterResetTip(z4, 0, R.string.gl9);
                } else {
                    c1VarA.alertParameterResetTip(z4, 8, R.string.gl9);
                }
            }
        }
    }

    @JacocoIgnore(ignore = false, key = "supportVideoSAT", type = 0)
    public final void B(C1297f0 c1297f0, int i10, String str, String str2) {
        if (com.android.camera.data.data.h.u1(i10, str) && com.android.camera.data.data.h.u1(i10, str2)) {
            h8().ifPresent(new C0692i(c1297f0, str, str2, i10, 1));
        } else {
            C0996g c0996gS = Z.a.f().K() ? F3.f.T().S() : F3.f.T().Y();
            float fJ = com.android.camera.data.data.h.J(i10);
            float fL4 = M5.g.L4(b0.b1.e(c1297f0.getComponentValue(i10)), c0996gS);
            if (fJ < 1.0f) {
                if (!c1297f0.v(Z.a.f().K() ? F3.f.T().p() : F3.f.T().A(), str2)) {
                    com.android.camera.data.data.v.j0();
                }
            } else if (c0996gS != null && fJ > fL4) {
                boolean z4 = C3593b.f29847h;
                C3593b c3593b = C3593b.C0436b.f29857a;
                boolean z7 = c3593b.e.N4() && !c1297f0.v(F3.f.T().j(), str2);
                c3593b.V0();
                if (z7) {
                    com.android.camera.data.data.v.j0();
                }
            }
        }
        if ((i10 == 180 || i10 == 164) && !c1297f0.v(F3.f.T().f2680a.f2662a, str2)) {
            Log.d("ConfigChangeImpl", A.Q.e("not support: ", str2, ", switch to wide"), new Object[0]);
            com.android.camera.data.data.v.a(i10);
            ((C1336z0) Z.a.a().v(C1336z0.class)).setComponentValue(i10, "wide");
        }
    }

    @Override // V3.B
    public final void B1(int i10, String str) {
        e0.q qVar;
        SparseBooleanArray sparseBooleanArray;
        V3.c1 c1VarA;
        String strN;
        f0.T t10;
        boolean z4;
        boolean z7;
        f0.T t11;
        boolean z10;
        boolean z11;
        boolean z12;
        int i11;
        if (m9()) {
            switch (i10) {
                case 149:
                    Gc(str);
                    return;
                case 173:
                    LogU.i("ConfigChangeImpl", "configVideoSubQuality: " + str);
                    C1297f0 c1297f0 = (C1297f0) Z.a.a().v(C1297f0.class);
                    C1301h0 c1301h0 = c1297f0.e;
                    e0.q qVar2 = ((C2784a.C0314a) Z.a.h()).b;
                    int iB = qVar2.B(qVar2.f21573r);
                    String strK = c1297f0.f11284f.f11287a.k(iB);
                    int iF = b0.b1.f(str, strK);
                    if (M9.a.c(iB, str, strK)) {
                        qVar = qVar2;
                        com.android.camera.data.data.h.q1(iB, false);
                    } else {
                        qVar = qVar2;
                    }
                    String preferComponentValue = c1297f0.getPreferComponentValue(iB);
                    c1301h0.setComponentValue(iB, str);
                    if ("8".equals(str)) {
                        if ("120".equals(strK)) {
                            if (com.android.camera.data.data.v.x(iB)) {
                                b0.U u10 = (b0.U) Z.a.a().v(b0.U.class);
                                z4 = false;
                                com.android.camera.data.data.v.m0(iB, false);
                                u10.setComponentValue(iB, u10.j(iB));
                            } else {
                                z4 = false;
                                com.android.camera.data.data.v.m0(iB, false);
                            }
                            com.android.camera.data.data.v.u0(iB, z4);
                            com.android.camera.data.data.o.z0(iB, z4);
                            K9();
                        }
                        boolean z13 = C3593b.f29847h;
                        C3593b c3593b = C3593b.C0436b.f29857a;
                        if (!c3593b.N() && (t10 = (f0.T) Z.a.i().v(f0.Y.class)) != null && t10.isSwitchOn(iB)) {
                            t10.h(iB);
                        }
                        com.android.camera.data.data.v.v0(iB, false);
                        tb();
                        com.android.camera.data.data.h.r1(0);
                        fa();
                        if (!c3593b.e.q1() && ((com.android.camera.module.L.l() || com.android.camera.module.L.g()) && com.android.camera.data.data.h.C0())) {
                            e0.q qVarF = Z.a.f();
                            qVarF.f();
                            qVarF.m(com.android.camera.data.data.h.D(iB), false);
                            qVarF.b();
                        }
                    } else if (str.equals("3001")) {
                        if (s9() && (c1VarA = V3.c1.a()) != null) {
                            e0.q qVar3 = ((C2784a.C0314a) Z.a.h()).b;
                            int iB2 = qVar3.B(qVar3.f21573r);
                            if (S()) {
                                iB2 = qVar3.B(qVar3.f21573r);
                            }
                            boolean z14 = C3593b.f29847h;
                            C3593b c3593b2 = C3593b.C0436b.f29857a;
                            if (!c3593b2.e.L5()) {
                                com.android.camera.data.data.v.m0(iB2, false);
                            }
                            if (C0998h.i(h8().get().getCameraManager().getCapabilities()) == F3.f.T().F()) {
                                if (com.android.camera.data.data.h.J(iB2) >= 1.0f || C0998h.t0(F3.f.T().O(F3.f.T().A()))) {
                                    c3593b2.U0();
                                    float fD = Wb.g.d();
                                    c3593b2.V0();
                                    int iJ = F3.f.T().j();
                                    if (com.android.camera.data.data.h.J(iB2) >= fD && iJ != -1 && !C0998h.t0(F3.f.T().O(iJ))) {
                                        com.android.camera.data.data.v.j0();
                                    }
                                } else {
                                    com.android.camera.data.data.v.j0();
                                }
                            } else if (!C0998h.t0(h8().get().getCameraManager().getCapabilities())) {
                                com.android.camera.data.data.v.j0();
                                if (iB2 == 180 || iB2 == 164) {
                                    ((C1336z0) Z.a.a().v(C1336z0.class)).setComponentValue(iB2, "wide");
                                }
                            }
                            tb();
                            fa();
                            na();
                            com.android.camera.data.data.h.r1(0);
                            com.android.camera.data.data.v.k0(iB2, false);
                            com.android.camera.data.data.v.v0(iB2, false);
                            ((f0.Y) Z.a.i().v(f0.Y.class)).h(iB2);
                            com.android.camera.data.data.o.z0(iB2, false);
                            K9();
                            com.android.camera.data.data.v.u0(iB2, false);
                            c3593b2.Q();
                            c1VarA.alertVideoUltraClear(0, R.string.gbt);
                        }
                    } else if (str.equals("6")) {
                        if (com.android.camera.data.data.h.A0(iB) && !C1297f0.r(C2825a.g())) {
                            ((f0.Y) Z.a.i().v(f0.Y.class)).h(iB);
                        }
                        com.android.camera.data.data.o.z0(iB, false);
                        K9();
                        if (!C3593b.C0436b.f29857a.e.I4() || (com.android.camera.data.data.h.p0(iB, null) && com.android.camera.data.data.h.e1() && ((sparseBooleanArray = c1297f0.b) == null || !sparseBooleanArray.get(iF)))) {
                            tb();
                            fa();
                        }
                    } else if (str.equals("5")) {
                        com.android.camera.data.data.o.z0(iB, false);
                        K9();
                        com.android.camera.data.data.v.v0(iB, false);
                    }
                    E9(iB, str, strK, true);
                    if (com.android.camera.data.data.v.F(iB)) {
                        ((f0.S) Z.a.i().v(f0.S.class)).getClass();
                        boolean zI = f0.S.i(str);
                        ((f0.S) Z.a.i().v(f0.S.class)).getClass();
                        boolean zEquals = strK.equals("");
                        if (!zI || !zEquals) {
                            com.android.camera.data.data.v.q0(iB);
                        }
                    }
                    C1411c c1411c = (C1411c) Z.a.a().v(C1411c.class);
                    if (c1411c.getComponentValue(c1411c.b).equals(com.android.camera.data.data.c.VALUE_ON) && (str.equals("8") || str.equals("6"))) {
                        Optional map = h8().map(new C0581k(1)).map(new H0(4));
                        if (map.isPresent()) {
                            ((C1411c) Z.a.a().v(C1411c.class)).m(iB, qVar.z(), (C0996g) map.get());
                        }
                    }
                    String strK2 = c1297f0.k(iB);
                    if (strK2.equals("")) {
                        strN = c1297f0.n(iB);
                    } else {
                        strN = c1297f0.n(iB) + ab.b + strK2;
                    }
                    B(c1297f0, iB, preferComponentValue, strN);
                    s(iB, false);
                    return;
                case 174:
                    LogU.i("ConfigChangeImpl", "configVideoSubFps: " + str);
                    final C1297f0 c1297f02 = (C1297f0) Z.a.a().v(C1297f0.class);
                    C1301h0 c1301h02 = c1297f02.e;
                    e0.q qVar4 = ((C2784a.C0314a) Z.a.h()).b;
                    final int iB3 = qVar4.B(qVar4.f21573r);
                    String strL = c1301h02.f11288a.l(iB3);
                    c1297f02.setComponentValue(iB3, strL);
                    if (M9.a.c(iB3, strL, str)) {
                        z7 = false;
                        com.android.camera.data.data.h.q1(iB3, false);
                    } else {
                        z7 = false;
                    }
                    E9(iB3, strL, str, z7);
                    String preferComponentValue2 = c1297f02.getPreferComponentValue(iB3);
                    c1297f02.f11284f.setComponentValue(iB3, str);
                    if (iB3 == 180 && com.android.camera.data.data.o.X(iB3)) {
                        w2();
                    }
                    if (iB3 == 227) {
                        V3.L.impl().ifPresent(new A.F(10));
                    }
                    c1301h02.getComponentValue(iB3);
                    if ("120".equals(str) && "8".equals(strL)) {
                        b0.U u11 = (b0.U) Z.a.a().v(b0.U.class);
                        String componentValue = u11.getComponentValue(iB3);
                        if (com.android.camera.data.data.v.x(iB3)) {
                            z10 = false;
                            com.android.camera.data.data.v.m0(iB3, false);
                            u11.setComponentValue(iB3, u11.j(iB3));
                        } else {
                            z10 = false;
                            if ("2.39x1_new".equals(componentValue)) {
                                u11.setComponentValue(iB3, u11.getDefaultValue(iB3));
                            } else {
                                com.android.camera.data.data.v.m0(iB3, false);
                            }
                        }
                        com.android.camera.data.data.v.u0(iB3, z10);
                        if (com.android.camera.module.L.l() || com.android.camera.module.L.g()) {
                            e0.q qVarF2 = Z.a.f();
                            qVarF2.f();
                            qVarF2.m(com.android.camera.data.data.h.D(iB3), z10);
                            qVarF2.b();
                        }
                        f0.T t12 = (f0.T) Z.a.i().v(f0.Y.class);
                        if (t12 != null && t12.isSwitchOn(iB3)) {
                            t12.h(iB3);
                        }
                        com.android.camera.data.data.o.z0(iB3, false);
                        K9();
                    }
                    final int iF2 = b0.b1.f(strL, str);
                    h8().ifPresent(new Consumer(iB3, c1297f02, iF2) { // from class: A3.Z

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ int f630a;
                        public final /* synthetic */ int b;

                        {
                            this.b = iF2;
                        }

                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            ArrayList arrayList;
                            com.android.camera.module.J j10 = (com.android.camera.module.J) obj;
                            int i12 = this.f630a;
                            if (com.android.camera.data.data.o.X(i12)) {
                                C0996g capabilities = j10.getCameraManager().getCapabilities();
                                boolean zF2 = C0998h.f2(capabilities);
                                int i13 = this.b;
                                if (zF2) {
                                    if (capabilities == null) {
                                        arrayList = null;
                                    } else {
                                        if (capabilities.f7067B3 == null) {
                                            capabilities.f7067B3 = capabilities.G0(C2215h.f21111t2);
                                        }
                                        arrayList = capabilities.f7067B3;
                                    }
                                    if (arrayList.contains(Integer.valueOf(i13))) {
                                        return;
                                    }
                                } else if (i13 == 2078) {
                                    return;
                                }
                                com.android.camera.data.data.o.z0(i12, false);
                            }
                        }
                    });
                    if (!"".equals(str)) {
                        if (Z.a.f().K() || C3290b.Y()) {
                            Z.a.a().t(b0.D.class).ifPresent(new C0587l0(3));
                        }
                        SparseBooleanArray sparseBooleanArray2 = c1297f02.b;
                        if (sparseBooleanArray2 == null || !sparseBooleanArray2.get(iF2)) {
                            com.android.camera.data.data.v.v0(iB3, false);
                            tb();
                            com.android.camera.data.data.h.r1(0);
                            fa();
                            boolean z15 = C3593b.f29847h;
                            if (!C3593b.C0436b.f29857a.N() && (t11 = (f0.T) Z.a.i().v(f0.Y.class)) != null && t11.isSwitchOn(iB3)) {
                                t11.h(iB3);
                            }
                        }
                    }
                    if (com.android.camera.data.data.v.F(iB3)) {
                        ((f0.S) Z.a.i().v(f0.S.class)).getClass();
                        boolean zI2 = f0.S.i(strL);
                        ((f0.S) Z.a.i().v(f0.S.class)).getClass();
                        boolean zEquals2 = str.equals("");
                        if (!zI2 || !zEquals2) {
                            com.android.camera.data.data.v.q0(iB3);
                        }
                    }
                    B(c1297f02, iB3, preferComponentValue2, c1297f02.getPersistValue(iB3));
                    s(iB3, false);
                    return;
                case 184:
                    LogU.i("ConfigChangeImpl", "configWaterSwitch: " + str);
                    d0.h hVar = (d0.h) Z.a.g().v(d0.h.class);
                    e0.q qVar5 = ((C2784a.C0314a) Z.a.h()).b;
                    hVar.setComponentValue(qVar5.B(qVar5.f21573r), str);
                    qVar5.f();
                    boolean zEquals3 = str.equals(com.xiaomi.onetrack.util.a.f20365i);
                    C3012E c3012e = C3012E.f26691a;
                    C3012E.b(zEquals3);
                    if (zEquals3) {
                        boolean z16 = C3593b.f29847h;
                        if (C3593b.C0436b.f29857a.e.Y1()) {
                            com.android.camera.data.data.j.r0(false);
                            V3.e1 e1VarA = V3.e1.a();
                            if (e1VarA != null) {
                                e1VarA.updateConfigItem(206);
                            }
                            V3.j1.impl().ifPresent(new A.r(11));
                            b0.W0 w0B = ((C2784a.C0314a) Z.a.h()).b(Z.a.f().z() == 0 ? 1 : 0);
                            w0B.f();
                            ((b0.G) Z.a.a().v(b0.G.class)).g(w0B, com.android.camera.data.data.c.VALUE_OFF);
                            w0B.b();
                        }
                    }
                    if (zEquals3 && com.android.camera.data.data.h.j0()) {
                        A.P.i("pref_camera_crop_preferred_key", false);
                    }
                    G4.a.e("attr_watermark", Boolean.valueOf(zEquals3), "click", "panel_menu");
                    String strZ = com.android.camera.data.data.o.z();
                    boolean zR = com.android.camera.data.data.v.R();
                    if (zEquals3) {
                        if ("watermark_off".equals(strZ)) {
                            boolean z17 = C3593b.f29847h;
                            C3593b.C0436b.f29857a.getClass();
                            qVar5.q("pref_camera_watermark_type_key", "watermark_regular");
                            qVar5.b();
                        } else if (zR) {
                            boolean z18 = C3593b.f29847h;
                            C3593b.C0436b.f29857a.e.getClass();
                            boolean z172 = C3593b.f29847h;
                            C3593b.C0436b.f29857a.getClass();
                            qVar5.q("pref_camera_watermark_type_key", "watermark_regular");
                            qVar5.b();
                        }
                    }
                    if (!zEquals3 || (!"watermark_leica".equals(strZ) && !"watermark_film".equals(strZ))) {
                        C2844b.a.f23291a.a();
                    }
                    if (s9() && h8().get().getCameraManager().i0()) {
                        S3.b.impl().ifPresent(new V3.i1(8));
                        return;
                    }
                    return;
                case 185:
                    LogU.i("ConfigChangeImpl", "configReferenceLineType: " + str);
                    if (s9()) {
                        C2189b c2189b = (C2189b) Z.a.g().v(C2189b.class);
                        e0.q qVarF3 = Z.a.f();
                        c2189b.setComponentValue(qVarF3.B(qVarF3.f21573r), str);
                        e0.q qVarF4 = Z.a.f();
                        qVarF4.q("pref_camera_referenceline_type_key", str);
                        qVarF4.b();
                        if (h8().get().getCameraManager().i0()) {
                            V3.U.impl().ifPresent(new C0707m(str, 0));
                            G4.a.f("attr_reference_line_type", Z.a.f().l("pref_camera_referenceline_type_key", "off"), null, "none");
                            V3.P0 p02 = (V3.P0) g.a.f8386a.c(V3.P0.class);
                            if (p02 != null) {
                                if (!com.android.camera.data.data.o.K()) {
                                    p02.F5();
                                    return;
                                }
                                com.android.camera.data.data.o.x0(false);
                                p02.F5();
                                com.android.camera.data.data.o.x0(true);
                                p02.F5();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                case 187:
                    d0.g gVar = (d0.g) Z.a.g().v(d0.g.class);
                    e0.q qVar6 = ((C2784a.C0314a) Z.a.h()).b;
                    int iB4 = qVar6.B(qVar6.f21573r);
                    LogU.i("ConfigChangeImpl", "configLiveVideoQuality: " + str);
                    jc(str);
                    gVar.setComponentValue(160, str);
                    s(iB4, false);
                    if (((Boolean) InterfaceC1065d0.impl().map(new C0611q(1)).orElse(Boolean.FALSE)).booleanValue()) {
                        InterfaceC1065d0.impl().ifPresent(new A.r(2));
                        return;
                    }
                    return;
                case 188:
                    LogU.i("ConfigChangeImpl", "configBeautyMode: " + str);
                    Optional<com.android.camera.module.J> optionalH8 = h8();
                    if (s9()) {
                        optionalH8.get().getModuleIndex();
                        ((C1300h) Z.a.a().v(C1300h.class)).i(str);
                        f0.d0 d0Var = (f0.d0) Z.a.i().v(f0.d0.class);
                        if (C0998h.R3(d0Var.f21801g)) {
                            String str2 = str.equals("female") ? "FrontClassicalCapture" : "FrontTextureCapture";
                            String str3 = d0Var.g("FrontClassicalCapture") ? "FrontClassicalCapture" : d0Var.g("FrontTextureCapture") ? "FrontTextureCapture" : null;
                            boolean zIsEmpty = TextUtils.isEmpty(str3);
                            boolean z19 = C3593b.f29847h;
                            if (C3593b.C0436b.f29857a.e1() && zIsEmpty) {
                                d0Var.Q(str2);
                            } else {
                                d0Var.K(str3, str2);
                            }
                        }
                        boolean z20 = C3593b.f29847h;
                        C3593b c3593b3 = C3593b.C0436b.f29857a;
                        if ((c3593b3.f1() || c3593b3.e1()) && n9()) {
                            InterfaceC1078k.impl().ifPresent(new C0563g1(14));
                        }
                        if (c3593b3.e1()) {
                            V3.e1.impl().ifPresent(new A.P0(11));
                        }
                        com.android.camera.fragment.beauty.F.b(false);
                        InterfaceC1086o interfaceC1086oA = InterfaceC1086o.a();
                        if (interfaceC1086oA != null) {
                            interfaceC1086oA.Bc();
                            return;
                        }
                        return;
                    }
                    return;
                case 190:
                    ((C1329w) Z.a.a().v(C1329w.class)).setComponentValue(160, str);
                    e0.q qVarF5 = Z.a.f();
                    s(qVarF5.B(qVarF5.f21573r), false);
                    return;
                case 204:
                    b0.W0 w0A = Z.a.a();
                    b0.Y y10 = (b0.Y) w0A.v(b0.Y.class);
                    if (y10.getItems().size() <= 1) {
                        return;
                    }
                    LogU.i("ConfigChangeImpl", "configFPS960: " + str);
                    if ("slow_motion_480".equals(str) || "slow_motion_960".equals(str) || "slow_motion_960_direct".equals(str) || "slow_motion_1920".equals(str) || "slow_motion_3840".equals(str)) {
                        Aa("960fps_desc", true);
                    }
                    y10.setComponentValue(172, str);
                    s(172, false);
                    b0.Z z21 = (b0.Z) w0A.v(b0.Z.class);
                    String componentValue2 = y10.getComponentValue(172);
                    String componentValue3 = z21.getComponentValue(172);
                    if ("slow_motion_3840".equals(componentValue2) && componentValue3.equals("5")) {
                        G4.a.e("attr_slow_motion_3840", Boolean.TRUE, "click", "panel_menu");
                        return;
                    }
                    return;
                case 208:
                    C1297f0 c1297f03 = (C1297f0) Z.a.a().v(C1297f0.class);
                    e0.q qVar7 = ((C2784a.C0314a) Z.a.h()).b;
                    int iB5 = qVar7.B(qVar7.f21573r);
                    if (M9.a.c(iB5, b0.b1.b(str), b0.b1.a(str))) {
                        com.android.camera.data.data.h.q1(iB5, false);
                    }
                    String preferComponentValue3 = c1297f03.getPreferComponentValue(iB5);
                    c1297f03.setComponentValue(iB5, str);
                    LogU.i("ConfigChangeImpl", "configVideoQuality: " + str);
                    jc(str);
                    if (iB5 == 214 && com.android.camera.data.data.m.i(null) && "8,24".equals(str)) {
                        Aa("super_night_video_4k_desc", true);
                        G4.a.f("4K_video_24fps", null, null, "none");
                        z11 = false;
                    } else {
                        z11 = false;
                        Aa("super_night_video_4k_desc", false);
                    }
                    B(c1297f03, iB5, preferComponentValue3, str);
                    s(iB5, z11);
                    return;
                case 210:
                    P4(str, false);
                    return;
                case 213:
                    b0.W0 w0A2 = Z.a.a();
                    b0.Z z22 = (b0.Z) w0A2.v(b0.Z.class);
                    e0.q qVar8 = ((C2784a.C0314a) Z.a.h()).b;
                    int iB6 = qVar8.B(qVar8.f21573r);
                    String componentValue4 = ((b0.Y) w0A2.v(b0.Y.class)).getComponentValue(iB6);
                    LogU.i("ConfigChangeImpl", "configSlowQuality: " + str);
                    Ib.i iVar = new Ib.i();
                    iVar.f3746a = "key_slow_motion_mode";
                    Ib.g gVar2 = new Ib.g();
                    gVar2.f3742a = new LinkedHashMap();
                    gVar2.b = new LinkedHashMap();
                    gVar2.e = new LinkedHashMap();
                    iVar.b = gVar2;
                    iVar.a(new L4.a(componentValue4, str));
                    iVar.d();
                    z22.setComponentValue(iB6, str);
                    s(iB6, false);
                    return;
                case 221:
                    LogU.i("ConfigChangeImpl", "configDocumentModeValue: " + str);
                    ((C1333y) Z.a.a().v(C1333y.class)).setComponentValue(186, str);
                    return;
                case 222:
                    LogU.i("ConfigChangeImpl", "configDualVideo: " + str);
                    com.android.camera.data.data.v.g().k(str.equals("MERGED") ? 1 : 2);
                    InterfaceC1064d.a().d7();
                    return;
                case 226:
                    Ta(str);
                    return;
                case 228:
                    if (s9() && (h8().get() instanceof Camera2Module)) {
                        LogU.i("ConfigChangeImpl", "configTilt: " + str);
                        ((ComponentRunningTiltValue) Z.a.i().v(ComponentRunningTiltValue.class)).setComponentValue(160, str);
                        G4.a.f("tiltshift", str, null, "none");
                        ((Camera2Module) h8().get()).onTiltShiftSwitched(true);
                        EffectController.q().E(5);
                        InterfaceC1086o interfaceC1086oA2 = InterfaceC1086o.a();
                        if (interfaceC1086oA2 == null || !com.android.camera.data.data.v.e0()) {
                            return;
                        }
                        i8(interfaceC1086oA2);
                        return;
                    }
                    return;
                case 232:
                    LogU.i("ConfigChangeImpl", "configDepthExpand: " + str);
                    boolean zEquals4 = "expand".equals(str);
                    V3.c1.impl().ifPresent(new C0676e(zEquals4, 0));
                    C1331x c1331x = (C1331x) Z.a.a().v(C1331x.class);
                    c1331x.setComponentValue(160, str);
                    v1(16, zEquals4 && c1331x.f11326a);
                    G4.a.e("attr_extended_depth", zEquals4 ? "depth_fusion" : "shallow_depth", "click", "icon");
                    return;
                case 248:
                    LogU.i("ConfigChangeImpl", "configTimerBurstSwitch: " + str);
                    if (s9()) {
                        d0.d dVar = (d0.d) Z.a.g().v(d0.d.class);
                        e0.q qVarF6 = Z.a.f();
                        int iB7 = qVarF6.B(qVarF6.f21573r);
                        dVar.setComponentValue(iB7, str);
                        boolean zEquals5 = str.equals(com.android.camera.data.data.c.VALUE_ON);
                        Z.a.i().m("pref_camera_timer_burst", zEquals5);
                        h8().ifPresent(new Y(zEquals5, 2));
                        G4.a.f("attr_timer_burst", Boolean.valueOf(zEquals5), null, "none");
                        if (zEquals5) {
                            Hf(3);
                            L6(3);
                            if (com.android.camera.data.data.j.X()) {
                                int[] iArr = Z.a.i().f21951r;
                                this.b = iArr;
                                if (iArr != null) {
                                    Ie("j");
                                    z12 = false;
                                } else {
                                    z12 = false;
                                    Ld(false);
                                }
                                com.android.camera.data.data.j.B0();
                                V3.e1.impl().ifPresent(new C0617r1(11));
                                s(iB7, z12);
                            }
                        }
                        if (iB7 == 163) {
                            h8().ifPresent(new C0727t(11));
                        }
                        V3.j1.impl().ifPresent(new C0548d1(zEquals5, 2));
                        V3.j1.impl().ifPresent(new M0(zEquals5, 0));
                        V3.e1.impl().ifPresent(new C0558f1(14));
                        return;
                    }
                    return;
                case ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION /* 250 */:
                    LogU.i("ConfigChangeImpl", "configSuperMoon: " + str);
                    if (this.f565a == null || !s9()) {
                        return;
                    }
                    V3.c1.impl().ifPresent(new C0696j(com.android.camera.data.data.c.VALUE_ON.equals(str), 0));
                    f0.j0 j0Var = (f0.j0) Z.a.i().v(f0.j0.class);
                    if (j0Var == null) {
                        return;
                    }
                    j0Var.setComponentValue(160, str);
                    boolean zIsSwitchOn = j0Var.isSwitchOn(160);
                    InterfaceC1086o.impl().ifPresent(new C0700k(zIsSwitchOn, 0));
                    InterfaceC1087o0.impl().ifPresent(new C0704l(zIsSwitchOn, 0));
                    h8().ifPresent(new C0668c(1));
                    G4.a.e("auto_super_moon", Eg.V.c(zIsSwitchOn), "click", "icon");
                    return;
                case 264:
                    qe(str);
                    return;
                case FUCameraConstants.FRONT_CAMERA_ORIENTATION /* 270 */:
                    i11 = 0;
                    boolean zK = com.android.camera.data.data.j.K();
                    boolean z23 = true ^ zK;
                    Log.d("ConfigChangeImpl", A.O.b("configFastMotionVideo: targetValue=", z23), new Object[0]);
                    com.android.camera.data.data.j.p0(z23);
                    int iV9 = v9();
                    if (!zK) {
                        com.android.camera.data.data.v.v0(iV9, false);
                        tb();
                        T(iV9);
                        com.android.camera.data.data.v.w0(false);
                        com.android.camera.data.data.v.x0(iV9, false);
                        com.android.camera.data.data.j.x0(false);
                    }
                    int i12 = !zK ? 169 : 162;
                    Z.a.f().Y(i12);
                    s(i12, false);
                    Zb("time_lapse", z23);
                    break;
                case 271:
                    i11 = 0;
                    break;
                case 514:
                    LogU.i("ConfigChangeImpl", "configMimojiModeValue: " + str);
                    boolean z24 = C3593b.f29847h;
                    if (C3593b.C0436b.f29857a.E0()) {
                        ((Tc.v) Z.a.d().a(Tc.v.class)).f8617r = str;
                        V3.e1.impl().ifPresent(new A.C(1));
                        V3.c1.impl().ifPresent(new C0684g(0));
                        ActivityBase activityBase = this.f565a;
                        e0.q qVarF7 = Z.a.f();
                        ((Camera) activityBase).ac(StartControl.create(qVarF7.B(qVarF7.f21573r)).setResetType(64).setNeedBlurAnimation(true));
                        ((C2309k) Z.a.i().v(C2309k.class)).setComponentValue(184, str);
                        Yc.b.impl().ifPresent(new C0688h(str, 0));
                        x5(0);
                        return;
                    }
                    return;
                case 521:
                    D0(str);
                    return;
                case 2851:
                    Fa();
                    return;
                case 3392:
                    Vg(1, str);
                    return;
                default:
                    return;
            }
            InterfaceC1086o.impl().ifPresent(new C0746z0(str, i11));
            Optional<com.android.camera.module.J> optionalH82 = h8();
            if (s9()) {
                optionalH82.ifPresent(new C0668c(11));
            }
        }
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isSupportCvLens", type = 2)
    public final void Bg(String str) {
        V3.B bA;
        Optional<com.android.camera.module.J> optionalH8 = h8();
        if (s9()) {
            int moduleIndex = optionalH8.get().getModuleIndex();
            String strE = com.android.camera.data.data.v.e();
            com.android.camera.data.data.v.p0(str);
            if (com.android.camera.data.data.m.f()) {
                String str2 = C1426a.f11683a;
                String strE2 = com.android.camera.data.data.v.e();
                G4.a.f("attr_beauty_lens_id", kotlin.jvm.internal.l.a(strE2, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE) ? "swirly_bokeh" : kotlin.jvm.internal.l.a(strE2, ExifInterface.GPS_MEASUREMENT_2D) ? "soft_focus" : "none", "click", "none");
            } else {
                G4.a.f("attr_cv_lens", str.equals("1000") ? "none" : str, "click", "none");
            }
            if ((!strE.equals(SessionDescription.SUPPORTED_SDP_VERSION) || !str.equals("1000") || (strE.equals("1000") && str.equals(SessionDescription.SUPPORTED_SDP_VERSION))) && (bA = V3.B.a()) != null) {
                bA.qc();
            }
            if (!com.android.camera.data.data.m.g() && com.android.camera.data.data.h.H0()) {
                Q5(3);
            }
            if ((strE.equals(SessionDescription.SUPPORTED_SDP_VERSION) && !str.equals("1000")) || (strE.equals("1000") && !str.equals(SessionDescription.SUPPORTED_SDP_VERSION))) {
                C3593b.C0436b.f29857a.e.getClass();
                if (com.android.camera.data.data.m.a() <= 2) {
                    ((f0.L) Z.a.i().v(f0.L.class)).reset(moduleIndex);
                    ((C2292E) Z.a.i().v(C2292E.class)).reset(moduleIndex);
                }
                com.android.camera.data.data.v.m0(v9(), false);
                V3.e1.impl().ifPresent(new C0727t(8));
                V3.j1.impl().ifPresent(new C0587l0(25));
            }
            s(v9(), false);
            if (com.android.camera.data.data.m.a() > 2) {
                optionalH8.get().getUserEventMgr().updatePreferenceInWorkThread(48, 149);
            }
            if (com.android.camera.data.data.m.g() && "5".equals(str)) {
                b0.U u10 = (b0.U) Z.a.a().v(b0.U.class);
                e0.q qVarF = Z.a.f();
                if (u10.getComponentValue(qVarF.B(qVarF.f21573r)).equals("2.39x1")) {
                    return;
                }
                String string = Global.getContext().getString(R.string.gqn);
                V3.c1 c1VarA = V3.c1.a();
                if (TextUtils.isEmpty(string) || c1VarA == null) {
                    return;
                }
                c1VarA.alertTopBarOperationTip("cvlens", 0, string);
            }
        }
    }

    @Override // V3.B
    public final boolean C(MotionEvent motionEvent) {
        if (E8() || K8()) {
            return false;
        }
        return ((Boolean) V3.D0.impl().map(new C0689h0(motionEvent, 0)).orElse(Boolean.FALSE)).booleanValue();
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "getVideoDurationUnlimitedMask", type = 2)
    public final void C7() {
        if (((Integer) h8().map(new C0611q(0)).orElse(160)).intValue() != 162 || !TextUtils.equals(((C1297f0) Z.a.a().v(C1297f0.class)).getComponentValue(162), "8,60") || (C0998h.h0(F3.f.T().P()) & 65536) == 0 || ((Boolean) V3.e1.impl().map(new C0593m1(0)).orElse(Boolean.TRUE)).booleanValue()) {
            return;
        }
        V3.c1.impl().ifPresent(new A.K0(this, 1));
    }

    @Override // V3.B
    public final void C8() {
        if (this.f565a == null) {
            return;
        }
        V3.c1.impl().ifPresent(new C0713o(this, 1));
    }

    public final void C9(int i10) {
        ((b0.N) Z.a.a().v(b0.N.class)).h(i10, false);
        V3.c1 c1VarA = V3.c1.a();
        if (com.android.camera.data.data.v.r(i10)) {
            com.android.camera.data.data.v.k0(i10, false);
            InterfaceC1086o.a().Bc();
            if (c1VarA != null) {
                c1VarA.hideSwitchTip();
            }
        }
        if (com.android.camera.data.data.v.P(i10)) {
            com.android.camera.data.data.v.j0();
            com.android.camera.data.data.v.v0(i10, false);
            InterfaceC1086o.a().Bc();
            V3.e1.impl().ifPresent(new C0587l0(9));
            if (c1VarA != null) {
                c1VarA.hideSwitchTip();
            }
            V3.e1.impl().ifPresent(new A.B(13));
        }
        if (s9() && (!((f0.d0) Z.a.i().v(f0.d0.class)).f21819r || !com.android.camera.data.data.j.H())) {
            ud(true);
            V3.e1.impl().ifPresent(new A.r(8));
            if (c1VarA != null) {
                c1VarA.hideSwitchTip();
            }
        }
        f0.T t10 = (f0.T) Z.a.i().v(f0.Y.class);
        if (t10.isSwitchOn(i10) && i10 != 180) {
            com.android.camera.data.data.v.j0();
            t10.h(i10);
            if (c1VarA != null) {
                c1VarA.alertMacroModeHint(8, t10.g());
            }
            V3.e1.impl().ifPresent(new A.C(7));
        }
        com.android.camera.data.data.j.h0(i10);
        com.android.camera.data.data.o.z0(i10, false);
        V3.e1.impl().ifPresent(new C0727t(17));
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0014  */
    @Override // V3.B
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Cc(float f10) {
        float f11;
        int i10 = com.android.camera.module.video.D.b;
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        if (f10 != 16.0f) {
            if (f10 >= 2.5f && f10 < 16.0f) {
                f11 = 1.5f / f10;
            } else if (f10 >= 0.95f && f10 < 2.5f) {
                f11 = (5.0f / (f10 * 12.0f)) + 0.43333334f;
            } else if (f10 != -1.0f) {
                f10 = 0.0f;
            }
            f10 = f11 * 100.0f;
        }
        Z.a.i().o((f10 == 0.0f || f10 == -1.0f) ? 0 : 6, "pref_video_bokeh_color_retention_mode_key");
        Z.a.i().n(f10, "pref_video_bokeh_adjust_key");
        V3.F0 f0A = V3.F0.a();
        if (f0A != null) {
            f0A.gf(243, false);
        }
    }

    @Override // V3.B
    public final void Cg() {
        if (s9()) {
            InterfaceC1065d0.impl().ifPresent(new A.A(7));
        }
    }

    @Override // V3.B
    public final void D0(String str) {
        Optional<com.android.camera.module.J> optionalH8 = h8();
        int iV9 = v9();
        boolean z4 = false;
        if (!optionalH8.isPresent() || !optionalH8.get().getModuleState().w() || iV9 == 0) {
            Log.w("ConfigChangeImpl", "ignore configNewMacroMode", new Object[0]);
            return;
        }
        boolean zEquals = Objects.equals(str, com.android.camera.data.data.c.VALUE_ON);
        LogU.i("ConfigChangeImpl", "configNewMacroMode: " + str);
        V3.c1 c1VarA = V3.c1.a();
        com.android.camera.data.data.v.v0(iV9, false);
        if (com.android.camera.data.data.v.C(v9())) {
            com.android.camera.data.data.v.o0(v9(), false);
        }
        C0996g capabilities = h8().get().getCameraManager().getCapabilities();
        if (com.android.camera.data.data.j.d0(iV9, capabilities)) {
            ud(true);
        }
        if (zEquals && (iV9 == 162 || iV9 == 169)) {
            tb();
            com.android.camera.data.data.h.r1(0);
            fa();
        }
        if (com.android.camera.data.data.j.X()) {
            com.android.camera.data.data.j.B0();
        }
        com.android.camera.data.data.o.z0(iV9, false);
        K9();
        Ld(false);
        h8();
        if (iV9 == 162) {
            boolean z7 = C3593b.f29847h;
            C3593b.C0436b.f29857a.C();
        }
        b0.L l8 = (b0.L) Z.a.a().v(b0.L.class);
        if (l8.isSwitchOn(iV9)) {
            l8.setComponentValue(iV9, com.android.camera.data.data.c.VALUE_OFF);
            V3.e1.impl().ifPresent(new A.P0(9));
        }
        com.android.camera.data.data.v.j0();
        Aa("macro", true);
        b0.W0 w0A = Z.a.a();
        b0.F f10 = (b0.F) w0A.v(b0.F.class);
        b0.D d = (b0.D) w0A.v(b0.D.class);
        f0.Y y10 = (f0.Y) Z.a.i().v(f0.Y.class);
        if (zEquals) {
            y10.setComponentValue(iV9, str);
            if (C0998h.V0(capabilities) && iV9 != 162) {
                fc("m", 194, 2849);
                Z.a.i().f21951r = this.b;
            }
            com.android.camera.data.data.o.B0(iV9, false);
            com.android.camera.data.data.v.w0(false);
            if (com.android.camera.data.data.v.F(v9())) {
                com.android.camera.data.data.v.q0(v9());
            }
        } else {
            if (C0998h.V0(capabilities) && iV9 != 162) {
                this.b = Z.a.i().f21951r;
                Ie("m");
                if (d.C(iV9, f10.getComponentValue(iV9))) {
                    V3.e1.impl().ifPresent(new A.A(14));
                }
            }
            com.android.camera.data.data.o.B0(iV9, true);
            y10.setComponentValue(iV9, str);
        }
        V3.e1.impl().ifPresent(new A.B(15));
        if (!TextUtils.isEmpty(str)) {
            str = str.toLowerCase(Locale.getDefault());
        }
        G4.a.e("attr_switch_macro", str, "click", "panel_menu");
        s(iV9, false);
        if (C0998h.V0(capabilities) && iV9 == 163) {
            d.C(iV9, f10.getComponentValue(iV9));
        }
        InterfaceC1086o interfaceC1086oA = InterfaceC1086o.a();
        if (zEquals) {
            if (interfaceC1086oA != null) {
                interfaceC1086oA.q9();
                interfaceC1086oA.Lg();
            }
            a4.d.impl().ifPresent(new A.F(29));
        } else {
            boolean zBooleanValue = ((Boolean) InterfaceC1065d0.impl().map(new C0(0)).orElse(Boolean.FALSE)).booleanValue();
            V3.j1 j1VarA = V3.j1.a();
            if (j1VarA != null && j1VarA.isShowing()) {
                z4 = true;
            }
            if (interfaceC1086oA != null && !zBooleanValue) {
                interfaceC1086oA.W5();
            }
            if (!zBooleanValue && !z4) {
                if (!com.android.camera.data.data.h.c1(iV9)) {
                    if (iV9 == 172) {
                        C3593b.C0436b.f29857a.z0();
                    }
                    a4.d.impl().ifPresent(new A.G(27));
                }
                if (c1VarA != null) {
                    c1VarA.clearZoomAlertStatus();
                }
            }
        }
        boolean z10 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x009a  */
    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "supportAIWatermark", type = 0)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D5(boolean z4) {
        int iV9;
        boolean z7;
        V3.c1 c1VarA;
        if (s9() && (iV9 = v9()) != 188) {
            C2300b c2300b = (C2300b) Z.a.i().v(C2300b.class);
            boolean z10 = false;
            if (iV9 == 205) {
                c2300b.l(true);
                H.m mVarJ = c2300b.j();
                boolean z11 = iV9 == 205;
                if (mVarJ != null) {
                    int i10 = mVarJ.b;
                    if (i10 != 0 && i10 != 1 && i10 != 2 && i10 != 3 && i10 != 4) {
                        z10 = true;
                    }
                } else {
                    z10 = z11;
                }
                if (z10) {
                    InterfaceC1060b interfaceC1060bA = InterfaceC1060b.a();
                    if (interfaceC1060bA != null) {
                        interfaceC1060bA.Za();
                    }
                    Uh(true);
                    Yh();
                } else {
                    InterfaceC1058a interfaceC1058aA = InterfaceC1058a.a();
                    if (interfaceC1058aA != null) {
                        interfaceC1058aA.Xc(mVarJ);
                    }
                }
                U0(3);
                return;
            }
            boolean zH = c2300b.h(iV9);
            if (!(c2300b.f21783h == 188)) {
                Z.a.i().v(C2300b.class);
                z7 = (TextUtils.equals("4x3", ((b0.U) Z.a.a().v(b0.U.class)).getComponentValue(iV9)) && !com.android.camera.data.data.h.A0(iV9) && iV9 == 163) ? false : true;
            }
            if (zH && z7) {
                Uh(false);
                c2300b.l(false);
                return;
            }
            if (zH && (c1VarA = V3.c1.a()) != null) {
                c1VarA.alertSwitchTip("ai_watermark", 0, R.string.ezw);
            }
            if (z4) {
                return;
            }
            boolean z12 = c2300b.e;
            if (zH && z12) {
                InterfaceC1060b interfaceC1060bA2 = InterfaceC1060b.a();
                if (interfaceC1060bA2 != null) {
                    interfaceC1060bA2.Za();
                }
                Uh(true);
            }
        }
    }

    @Override // V3.B
    public final void D7() {
        if (m9()) {
            Optional<com.android.camera.module.J> optionalH8 = h8();
            if (s9() && optionalH8.get().getModuleState().isCreated()) {
                f0.s0 s0VarI = Z.a.i();
                int[] iArr = b0.Z0.f11251a;
                for (int i10 = 0; i10 < 3; i10++) {
                    int i11 = iArr[i10];
                    if (i11 != 209) {
                        if (i11 == 228) {
                            boolean z4 = C3593b.f29847h;
                            if (C3593b.C0436b.f29857a.e.E4()) {
                                m(i11, 2);
                            }
                        } else if (s0VarI.g(b0.Z0.b(i11), false)) {
                            m(i11, 2);
                        }
                    }
                }
            }
        }
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isSupportedBeautyLens", type = 2)
    public final void D9(String str) {
        V3.B bA;
        Optional<com.android.camera.module.J> optionalH8 = h8();
        if (s9()) {
            String strC = com.android.camera.data.data.v.c();
            ((C2310l) Z.a.i().v(C2310l.class)).setComponentValue(171, str);
            G4.a.f("attr_beauty_lens_id", str, "click", "none");
            if ((strC.equals("4") || str.equals("4")) && (bA = V3.B.a()) != null) {
                bA.qc();
            }
            if (strC.equals("4")) {
                x0(3);
                com.android.camera.data.data.h.n1(0, "pref_beautify_skin_smooth_ratio_key");
                ((f0.L) Z.a.i().v(f0.L.class)).reset(optionalH8.get().getModuleIndex());
                optionalH8.get().getUserEventMgr().updatePreferenceInWorkThread(13, 2, 48, 92, 149);
            } else {
                optionalH8.get().getUserEventMgr().updatePreferenceInWorkThread(48, 92, 149);
            }
            String string = Global.getContext().getString(R.string.gqn);
            if ("12".equals(str)) {
                b0.U u10 = (b0.U) Z.a.a().v(b0.U.class);
                e0.q qVarF = Z.a.f();
                if (!u10.getComponentValue(qVarF.B(qVarF.f21573r)).equals("2.39x1")) {
                    V3.c1.impl().filter(new C0701k0(string, 0)).ifPresent(new C0705l0(string, 0));
                    return;
                }
            }
            V3.c1.impl().ifPresent(new C0708m0(string, 0));
        }
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isSupportHandGesture", type = 0)
    public final void Da() {
        V3.c1 c1VarA = V3.c1.a();
        if (c1VarA != null && com.android.camera.data.data.o.L() && ((e0.d) Z.a.f().v(e0.d.class)).b) {
            c1VarA.alertRecommendDescTip("hand_gesture_desc", 0, R.string.fnx);
            ((e0.d) Z.a.f().v(e0.d.class)).b = false;
        }
    }

    public final void Db() {
        if (s9()) {
            Optional optionalD = g.a.f8386a.d(kb.b.class);
            boolean zP = C0671c2.p();
            boolean z4 = !zP;
            if (!zP && C0671c2.j().isEmpty()) {
                optionalD.ifPresent(new A.B(11));
                return;
            }
            Y9.d.b().b("pref_privacy_watermark_enabled", Boolean.valueOf(z4));
            optionalD.ifPresent(new X(z4, 1));
            V3.e1.impl().ifPresent(new C0684g(8));
            G4.a.e("attr_privacy_watermark_mode", Boolean.valueOf(C0671c2.p()), "click", "panel_menu");
        }
    }

    @Override // V3.B
    public final void E1(final String str) {
        h8().ifPresent(new Consumer() { // from class: A3.n
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                com.android.camera.module.J j10 = (com.android.camera.module.J) obj;
                Q0 q02 = this.f774a;
                q02.getClass();
                ((CaptureModule) j10).getUserEventMgr().updatePreferenceInWorkThread(142);
                b0.W w5 = (b0.W) Z.a.a().v(b0.W.class);
                if (w5 == null || !w5.f11241c) {
                    return;
                }
                String str2 = str;
                if (!"on".equals(str2) || j10.getZoomManager().l0() < w5.f11242f) {
                    q02.Q0("r");
                } else {
                    com.android.camera.data.data.j.q0(j10.getModuleIndex(), SessionDescription.SUPPORTED_SDP_VERSION);
                    q02.fc("r", 193);
                }
                V3.c1.impl().ifPresent(new C0724s(str2, 0));
                V3.e1.impl().ifPresent(new A.G0(2));
            }
        });
    }

    @JacocoIgnore(ignore = false, key = "isSupportUltraWideBokeh", type = 0)
    public final void E6(int i10) {
        V3.c1 c1VarA = V3.c1.a();
        if (c1VarA == null || this.f565a == null || !s9()) {
            return;
        }
        b0.W0 w0A = Z.a.a();
        boolean zG = w0A.g("pref_ultra_wide_bokeh_enabled", false);
        if (i10 != 1) {
            if (i10 != 3) {
                return;
            }
            LogU.i("ConfigChangeImpl", "configSwitchUltraWideBokeh: MUTEX false");
            w0A.f();
            w0A.m("pref_ultra_wide_bokeh_enabled", false);
            w0A.b();
            c1VarA.alertSwitchTip("ultra_wide_bokeh", 0, R.string.gtp);
            if (com.android.camera.data.data.v.D()) {
                return;
            }
            V3.e1.impl().ifPresent(new C0587l0(8));
            s(v9(), false);
            return;
        }
        StringBuilder sb2 = new StringBuilder("configSwitchUltraWideBokeh: ");
        boolean z4 = !zG;
        sb2.append(z4);
        LogU.i("ConfigChangeImpl", sb2.toString());
        G4.a.d("M_portrait_", "attr_whole_body", Boolean.valueOf(z4));
        if (zG) {
            w0A.f();
            w0A.m("pref_ultra_wide_bokeh_enabled", false);
            w0A.b();
            c1VarA.alertSwitchTip("ultra_wide_bokeh", 0, R.string.gtp);
        } else {
            Aa("ultra_wide_bokeh", true);
            w0A.f();
            w0A.m("pref_ultra_wide_bokeh_enabled", true);
            w0A.b();
            c1VarA.alertSwitchTip("ultra_wide_bokeh", 8, R.string.gtq);
        }
        if (com.android.camera.data.data.v.D()) {
            G();
        }
        V3.e1.impl().ifPresent(new A.G0(6));
        s(v9(), false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00d5, code lost:
    
        if (r1 == false) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean E8() {
        int i10 = 0;
        Optional<com.android.camera.module.J> optionalH8 = h8();
        int i11 = 1;
        if (!optionalH8.isPresent()) {
            return true;
        }
        int moduleIndex = optionalH8.get().getModuleIndex();
        if (moduleIndex != 162) {
            if (moduleIndex != 163 && moduleIndex != 167) {
                if (moduleIndex != 179 && moduleIndex != 217 && moduleIndex != 219 && moduleIndex != 224 && moduleIndex != 226 && moduleIndex != 229 && moduleIndex != 254 && moduleIndex != 189) {
                    if (moduleIndex == 190) {
                        Optional map = g.a.f8386a.d(Rc.i.class).map(new C0737w0(i10));
                        Boolean bool = Boolean.FALSE;
                        boolean zBooleanValue = ((Boolean) map.orElse(bool)).booleanValue();
                        boolean zBooleanValue2 = ((Boolean) Rc.h.impl().map(new C0737w0(11)).orElse(bool)).booleanValue();
                        boolean zBooleanValue3 = ((Boolean) Rc.j.impl().map(new C0665b0(i11)).orElse(bool)).booleanValue();
                        if (!zBooleanValue) {
                            if (!zBooleanValue2) {
                            }
                        }
                    } else if (moduleIndex == 203) {
                        if (((Tc.v) Z.a.d().a(Tc.v.class)).c()) {
                            return true;
                        }
                    } else if (moduleIndex == 204) {
                        boolean z4 = C3593b.f29847h;
                        if (C3593b.C0436b.f29857a.e.Q3()) {
                            return true;
                        }
                    } else if (moduleIndex != 207 && moduleIndex != 208 && moduleIndex != 212 && moduleIndex != 213) {
                        switch (moduleIndex) {
                        }
                    }
                }
                return true;
            }
            if (((s4.e) Z.a.g().v(s4.e.class)).b()) {
                return true;
            }
        } else {
            if (Z.a.f().T()) {
                return true;
            }
            Optional optionalD = g.a.f8386a.d(S3.i.class);
            if (optionalD.isPresent()) {
                ((S3.i) optionalD.get()).t9();
                return true;
            }
        }
        Optional<U> map2 = InterfaceC1087o0.impl().map(new C0561g(2));
        Boolean bool2 = Boolean.FALSE;
        if (((Boolean) map2.orElse(bool2)).booleanValue() || ((Boolean) InterfaceC1160a.impl().map(new H0(26)).orElse(bool2)).booleanValue()) {
            return true;
        }
        return Z3.a.i() || Z3.a.b() || Z3.a.k();
    }

    public final void E9(int i10, String str, String str2, boolean z4) {
        Optional<com.android.camera.module.J> optionalH8 = h8();
        if (optionalH8.isPresent()) {
            C0996g capabilities = optionalH8.get().getCameraManager().getCapabilities();
            if (com.android.camera.data.data.j.d0(i10, capabilities)) {
                if (z4) {
                    str2 = b0.b1.a(((C1297f0) Z.a.a().v(C1297f0.class)).o(i10, "", true));
                }
                if (C1297f0.s(str, str2, capabilities)) {
                    ud(true);
                    Ma(str, str2);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F1(int i10) {
        if (s9()) {
            int iIntValue = ((Integer) h8().map(new C0611q(0)).orElse(160)).intValue();
            boolean zU = com.android.camera.data.data.o.U(iIntValue);
            if (1 == i10) {
                zU = !zU;
                if (iIntValue == 164) {
                    Z.a.f().m("pref_camera_exposure_feedback_video_key", zU);
                    G4.a.d(iIntValue != 167 ? "M_manual_" : "M_proVideo_", "exposure_feedback", Boolean.valueOf(zU));
                } else {
                    if (iIntValue == 167) {
                        Z.a.f().m("pref_camera_exposure_feedback_photo_key", zU);
                    } else if (iIntValue == 180) {
                    }
                    G4.a.d(iIntValue != 167 ? "M_manual_" : "M_proVideo_", "exposure_feedback", Boolean.valueOf(zU));
                }
            }
            LogU.i("ConfigChangeImpl", "configExposureFeedbackSwitch: " + zU);
            EffectController effectControllerQ = EffectController.q();
            effectControllerQ.f12941j = zU;
            effectControllerQ.E(7);
            h8().map(new U(0)).map(new V(0)).ifPresent(new W(zU, 0));
        }
    }

    @Override // V3.B
    public final void Fa() {
        int iV9 = v9();
        boolean zF = com.android.camera.data.data.v.F(iV9);
        V1.A.i("configLofic: ", "ConfigChangeImpl", zF);
        if (zF) {
            C1297f0 c1297f0 = (C1297f0) Z.a.a().v(C1297f0.class);
            tb();
            fa();
            String persistValue = c1297f0.getPersistValue(iV9);
            String strB = b0.b1.b(persistValue);
            String strK = c1297f0.f11284f.f11287a.k(iV9);
            f0.S s9 = (f0.S) Z.a.i().v(f0.S.class);
            if (!TextUtils.isEmpty(strB)) {
                persistValue = strB;
            }
            s9.getClass();
            boolean zI = f0.S.i(persistValue);
            ((f0.S) Z.a.i().v(f0.S.class)).getClass();
            boolean zEquals = strK.equals("");
            if (!zI || !zEquals) {
                c1297f0.reset(iV9);
            }
            f0.T t10 = (f0.T) Z.a.i().v(f0.Y.class);
            if (t10.isSwitchOn(iV9)) {
                t10.h(iV9);
                c1297f0.reset(iV9);
            }
            com.android.camera.data.data.v.u0(iV9, false);
            if (com.android.camera.data.data.v.C(iV9)) {
                com.android.camera.data.data.v.o0(iV9, false);
            }
            com.android.camera.data.data.v.w0(false);
            com.android.camera.data.data.v.j0();
        }
        V3.L.impl().ifPresent(new A.B(4));
        s(iV9, false);
    }

    @Override // V3.B
    public final void Fd(boolean... zArr) {
        int i10 = 3;
        boolean z4 = zArr.length > 0;
        V3.c1 c1VarA = V3.c1.a();
        if (c1VarA == null || this.f565a == null) {
            return;
        }
        Optional<com.android.camera.module.J> optionalH8 = h8();
        if (s9() && optionalH8.get().getModuleIndex() == 169) {
            boolean z7 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            if (c3593b.q0() || c3593b.r0()) {
                Optional<U> map = V3.e1.impl().map(new C0593m1(0));
                Boolean bool = Boolean.FALSE;
                if (((Boolean) map.orElse(bool)).booleanValue()) {
                    return;
                }
                C2297J c2297j = (C2297J) Z.a.i().v(C2297J.class);
                C2295H c2295h = (C2295H) Z.a.i().v(C2295H.class);
                boolean z10 = (c2297j.getComponentValue(160).equals(c2297j.getDefaultValue(160)) && c2295h.getComponentValue(160).equals(SessionDescription.SUPPORTED_SDP_VERSION)) ? false : true;
                Optional<V3.R0> optionalImpl = V3.R0.impl();
                boolean zBooleanValue = z4 ? zArr[0] : ((Boolean) InterfaceC1065d0.impl().map(new C0576j(i10)).orElse(bool)).booleanValue();
                boolean zBooleanValue2 = z4 ? zArr[0] : ((Boolean) InterfaceC1065d0.impl().map(new C0581k(i10)).orElse(bool)).booleanValue();
                boolean z11 = optionalImpl.isPresent() && !optionalImpl.get().isRecording();
                boolean zBooleanValue3 = ((Boolean) V3.j1.impl().map(new C0586l(4)).orElse(bool)).booleanValue();
                if (!z10 || zBooleanValue || zBooleanValue2 || !z11 || zBooleanValue3) {
                    c1VarA.alertFastmotionIndicator(8, "", "", "", true);
                } else {
                    c1VarA.alertFastmotionIndicator(0, c2297j.getValueDisplayStringNotFromResource(160), !c2295h.getComponentValue(160).equals(SessionDescription.SUPPORTED_SDP_VERSION) ? c2295h.getComponentValue(160) : "", !c2295h.getComponentValue(160).equals(SessionDescription.SUPPORTED_SDP_VERSION) ? this.f565a.getResources().getQuantityString(R.plurals.ep7, 10, "") : this.f565a.getString(R.string.g8q), true);
                }
            }
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportFeatureLiveVVMode", type = 0)
    public final void G3() {
        if (V3.E0.a().e1("vlog2")) {
            LogU.i("ConfigChangeImpl", "configIntoWorkspace");
            FragmentVVPreview fragmentVVPreview = (FragmentVVPreview) this.f565a.getSupportFragmentManager().findFragmentByTag(String.valueOf(65532));
            if (fragmentVVPreview != null && fragmentVVPreview.isVisible()) {
                ((FragmentVVPreviewItem) fragmentVVPreview.f18882c.getItem(fragmentVVPreview.b.getCurrentItem())).t();
            }
            Intent intent = new Intent(this.f565a, (Class<?>) VVWorkspaceActivity.class);
            C1116f.w(intent, C1116f.n(this.f565a.getIntent()));
            this.f565a.startActivity(intent);
            this.f565a.yh(M9.c.d);
        }
    }

    public final void G6(int i10) {
        boolean zJ0;
        if (s9()) {
            if (i10 == 2) {
                zJ0 = com.android.camera.data.data.o.j0();
            } else if (i10 != 4) {
                zJ0 = !com.android.camera.data.data.o.j0();
                ((e0.h) Z.a.f().v(e0.h.class)).h(zJ0);
                G4.a.e("attr_tap_shoot", Boolean.valueOf(zJ0), "click", "none");
            } else {
                ((e0.h) Z.a.f().v(e0.h.class)).h(false);
                zJ0 = false;
            }
            V1.A.i("configTapShootSwitch: ", "ConfigChangeImpl", zJ0);
        }
    }

    @Override // V3.B
    public final boolean G8() {
        Optional<com.android.camera.module.J> optionalH8 = h8();
        if (!s9()) {
            return false;
        }
        int moduleIndex = optionalH8.get().getModuleIndex();
        b0.W0 w0A = Z.a.a();
        return ((b0.U0) w0A.v(b0.U0.class)).isModified(moduleIndex) || ((b0.A0) w0A.v(b0.A0.class)).isModified(moduleIndex) || ((C1311m0) w0A.v(C1311m0.class)).isModified(moduleIndex) || ((b0.D0) w0A.v(b0.D0.class)).isModified(moduleIndex) || ((b0.F0) w0A.v(b0.F0.class)).isModified(moduleIndex) || ((b0.E0) w0A.v(b0.E0.class)).isModified(moduleIndex) || ((b0.B0) w0A.v(b0.B0.class)).isModified(moduleIndex);
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isSupportCloneMode", type = 0)
    public final void Gb(String str, boolean z4) {
        LogU.i("ConfigChangeImpl", "configClone: mode=" + str + ", enter=" + z4);
        if (!z4) {
            V3.A.impl().ifPresent(new A.r(1));
            n(210);
            return;
        }
        V3.A a10 = V3.A.a();
        if (a10 == null) {
            return;
        }
        g.a.f8386a.d(InterfaceC1107z.class).ifPresent(new C0587l0(1));
        n(185);
        a10.H7(str, false);
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isSupportMotionCaptureTip", type = 0)
    public final void Gc(String str) {
        int iV9 = v9();
        b0.L l8 = (b0.L) Z.a.a().v(b0.L.class);
        if (!l8.getComponentValue(iV9).equals(str)) {
            G4.a.e("attr_predictive_shutter", !l8.isSwitchOn(iV9) ? TtmlNode.TEXT_EMPHASIS_AUTO : "off", "click", "top_bar");
        }
        String str2 = com.android.camera.data.data.c.VALUE_ON;
        if (!Objects.equals(str, com.android.camera.data.data.c.VALUE_ON)) {
            str2 = com.android.camera.data.data.c.VALUE_OFF;
        }
        l8.setComponentValue(iV9, str2);
        h8().ifPresent(new A.P0(8));
        V3.e1.impl().ifPresent(new A.A(13));
        if (l8.isSwitchOn(iV9)) {
            if (com.android.camera.data.data.h.A0(iV9)) {
                ((f0.T) Z.a.i().v(f0.Y.class)).h(iV9);
                s(iV9, false);
            }
            C2311m c2311m = (C2311m) Z.a.i().v(C2311m.class);
            if (c2311m != null && c2311m.isSwitchOn(iV9)) {
                V3.B.impl().ifPresent(new A.B(14));
            }
            b0.D d = (b0.D) Z.a.a().v(b0.D.class);
            if (iV9 != 167 && d != null && d.D(iV9)) {
                V3.e1.impl().ifPresent(new C0684g(12));
                h8().ifPresent(new C0534a2(9));
            }
            if (com.android.camera.data.data.j.X()) {
                com.android.camera.data.data.j.B0();
                Ld(false);
                s(iV9, false);
            }
        }
    }

    public final void H4() {
        int iV9 = v9();
        b0.F f10 = (b0.F) Z.a.a().v(b0.F.class);
        String strG = f10.g(iV9);
        LogU.i("ConfigChangeImpl", "configHdr: " + strG);
        f10.setComponentValue(iV9, strG);
        if (y7()) {
            return;
        }
        if (((b0.D) Z.a.a().v(b0.D.class)).C(iV9, strG)) {
            V3.e1.impl().ifPresent(new C0587l0(6));
        }
        if ((this.f565a instanceof Camera) && (strG.equals("normal") || strG.equals(TtmlNode.TEXT_EMPHASIS_AUTO))) {
            N9.f.g(163L);
        }
        h8().ifPresent(new C0673d0(strG, 0));
        h8().ifPresent(new C0617r1(4));
        int i10 = 0;
        h8().ifPresent(new C0677e0(strG, iV9, i10));
        h8().ifPresent(new C0681f0(i10, this, strG));
        H9(iV9);
        V3.e1.impl().ifPresent(new C0622s1(5));
        if (com.android.camera.data.data.o.M() && iV9 == 175 && ((b0.F) Z.a.a().v(b0.F.class)).f11205f) {
            s(iV9, true);
        }
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isSupportLiveShot", type = 0)
    public final void Hf(int i10) {
        V3.c1 c1VarA;
        int i11 = 8;
        int i12 = 1;
        if (m9() && s9()) {
            com.android.camera.module.J j10 = h8().get();
            if (j10.getCameraManager().i0() && j10.getModuleIndex() == 163 && s2.p() && (c1VarA = V3.c1.a()) != null) {
                CaptureModule captureModule = (CaptureModule) j10;
                if (i10 == 1) {
                    boolean zL = com.android.camera.data.data.j.L();
                    boolean z4 = !zL;
                    com.android.camera.data.data.j.r0(z4);
                    LogU.i("ConfigChangeImpl", "configLiveShotSwitch: " + z4);
                    G4.a.f("liveshot_topmenu_click", Boolean.valueOf(z4), "click", "top_bar");
                    if (C0998h.k2(captureModule.getCameraManager().getCapabilities())) {
                        captureModule.updatePreferenceInWorkThread(94);
                    }
                    if (zL) {
                        c1VarA.alertLiveShotHint(8, R.string.f72);
                    } else {
                        U0(3);
                        if (C3593b.C0436b.f29857a.e.Y1()) {
                            C3012E c3012e = C3012E.f26691a;
                            C3012E.b(false);
                            V3.j1.impl().ifPresent(new A.H(6));
                            S3.b.impl().ifPresent(new V3.i1(i11));
                        }
                        if (com.android.camera.data.data.j.X()) {
                            Log.d("ConfigChangeImpl", "Ignore #startLiveShot in ultra pixel photography mode", new Object[0]);
                            if (com.android.camera.data.data.j.X()) {
                                com.android.camera.data.data.j.B0();
                                Ld(false);
                                s(j10.getModuleIndex(), false);
                            }
                        } else {
                            if (!com.android.camera.data.data.j.T() || C0998h.v3(captureModule.getCameraManager().getCapabilities())) {
                                c1VarA.alertLiveShotHint(0, R.string.f73);
                            } else {
                                P4(((b0.U) Z.a.a().v(b0.U.class)).getDefaultValue(163), false);
                            }
                            Aa("live_shot", true);
                        }
                    }
                    V3.j1.impl().ifPresent(new C0587l0(25));
                } else if ((i10 == 3 || i10 == 4) && s2.p()) {
                    LogU.i("ConfigChangeImpl", "configLiveShotSwitch: MUTEX false");
                    com.android.camera.data.data.j.r0(false);
                }
                C3593b.C0436b.f29857a.getClass();
                if (C3593b.x0()) {
                    s(j10.getModuleIndex(), false);
                } else {
                    captureModule.getUserEventMgr().updatePreferenceInWorkThread(49);
                }
                V3.e1.impl().ifPresent(new C0684g(i12));
            }
        }
    }

    @Override // V3.B
    public final void I8() {
        if (V3.c1.a() == null || this.f565a == null) {
            return;
        }
        h8().ifPresent(new C0680f(1));
    }

    @Override // V3.B
    public final void Ie(String str) {
        int[] iArr = this.b;
        if (iArr == null) {
            return;
        }
        int[] iArr2 = new int[iArr.length];
        int i10 = 0;
        while (true) {
            int[] iArr3 = this.b;
            if (i10 >= iArr3.length) {
                this.b = null;
                h8().ifPresent(new C0713o(iArr2, 0));
                return;
            }
            int i11 = iArr3[i10];
            if (i11 == 190) {
                Ld(false);
            } else if (i11 == 196) {
                Ac(false);
                iArr2[i10] = 2;
            } else if (i11 == 201) {
                sc(false);
                iArr2[i10] = 36;
            } else if (i11 == 206) {
                v1(1, false);
                if (str != "j") {
                    iArr2[i10] = 49;
                } else {
                    iArr2[i10] = 50;
                }
            } else if (i11 == 212) {
                f0.d0 d0Var = (f0.d0) Z.a.i().v(f0.d0.class);
                if (!d0Var.isEmpty() && d0Var.f21810k0) {
                    d0Var.f21810k0 = false;
                }
                iArr2[i10] = 2;
            } else if (i11 == 237) {
                Td(false);
                iArr2[i10] = 44;
            } else if (i11 == 239) {
                wc(false);
                iArr2[i10] = 13;
            } else if (i11 == 267) {
                Gd(false);
                iArr2[i10] = 145;
            } else if (i11 == 2849) {
                iArr2[i10] = 149;
            } else if (i11 == 193) {
                Zc(null, false);
                iArr2[i10] = 10;
            } else {
                if (i11 != 194) {
                    throw new RuntimeException("unknown mutex element");
                }
                ud(false);
                iArr2[i10] = 11;
            }
            i10++;
        }
    }

    @Override // V3.B
    public final void J0() {
        V3.c1.impl().ifPresent(new C0742y(0));
    }

    @Override // V3.B
    public final void J5() {
        if (s9()) {
            LogU.i("ConfigChangeImpl", "showOrHideAudioGain: ");
            InterfaceC1065d0.impl().ifPresent(new A.C(5));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0139  */
    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isSupportVideoMasterFilter", type = 2)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void J8(int i10) {
        int i11 = 0;
        int iU = com.android.camera.data.data.h.U();
        com.android.camera.data.data.h.r1(i10);
        Optional<Rc.a> optionalImpl = Rc.a.impl();
        if (optionalImpl.isPresent()) {
            optionalImpl.get().sg();
            return;
        }
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.e.d7() && P0.f.f(String.valueOf(i10))) {
            HashMap map = S0.i.b;
            if ((i10 & 255) != 0) {
                String strValueOf = String.valueOf(i10);
                if (i.b.f8351a.f8350a.add(strValueOf)) {
                    Bg.l.u(CameraSchedulers.sCameraWorkScheduler, new S0.a(i11, strValueOf, C0998h.t(F3.f.T().P()).floatValue() < 3.001f ? "/mnt/vendor/persist/camera/" : "/data/vendor/camera/", C0542c0.k(new StringBuilder(), FUMediaConstants.IMAGE_FORMAT_PNG, Integer.parseInt(strValueOf) & 4095)));
                }
            }
        }
        e0.q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        int i12 = P0.f.f(String.valueOf(i10)) ? i10 & 4095 : i10 & 255;
        Optional<com.android.camera.module.J> optionalH8 = h8();
        if (optionalH8.isPresent() && optionalH8.get().getModuleState().w()) {
            if (i12 != 0) {
                C9(iB);
                if (iB == 162) {
                    c3593b.C();
                }
            }
            V3.e1 e1VarA = V3.e1.a();
            if (e1VarA != null) {
                e1VarA.updateConfigItem(ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_R4G4B4);
            }
            if ((com.android.camera.data.data.h.p0(iB, null) || ((i12 != 0 && iU != 0) || iU == i12)) && i12 != 200) {
                if (i12 != 200 && i12 != 0 && (iU == 200 || iU == 0)) {
                    C0996g capabilities = optionalH8.get().getCameraManager().getCapabilities();
                    if (capabilities != null) {
                        if (capabilities.f7122I3 == null) {
                            if (capabilities.f7059A3 == null) {
                                capabilities.f7059A3 = capabilities.G0(C2215h.f21106s2);
                            }
                            ArrayList arrayList = capabilities.f7059A3;
                            if (arrayList != null) {
                                capabilities.f7122I3 = Boolean.valueOf(arrayList.contains(Integer.valueOf(b0.b1.g(1280, 30))));
                            } else {
                                capabilities.f7122I3 = Boolean.FALSE;
                            }
                        }
                        if (capabilities.f7122I3.booleanValue()) {
                        }
                    }
                    s(iB, false);
                } else if (i12 == 0 && c3593b.e.I4()) {
                    s(iB, false);
                }
            }
            EffectController.q().O(0);
            LogU.i("ConfigChangeImpl", "setMasterFilter: filterId = " + i12);
            StringBuilder sb2 = new StringBuilder("onFilterChanged: category = 0, newIndex = ");
            int i13 = P0.d.f6467j;
            sb2.append(i12 & 65535);
            LogU.i("ConfigChangeImpl", sb2.toString());
            optionalH8.get().getUserEventMgr().onShineChanged(196);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004d  */
    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void K7() {
        V3.c1 c1VarA;
        int i10;
        com.android.camera.module.J jOrElse = h8().orElse(null);
        if (jOrElse == null || (c1VarA = V3.c1.a()) == null) {
            return;
        }
        C2301c c2301c = (C2301c) Z.a.i().v(C2301c.class);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (D.a.b()) {
            Log.d("ConfigChangeImpl", "reCheckAiAudio:SupportAiAudioNew ", new Object[0]);
            i10 = (!com.android.camera.data.data.j.B(v9()) || r9(jOrElse)) ? -1 : R.string.gas;
        } else {
            String componentValue = c2301c.getComponentValue(v9());
            componentValue.getClass();
            char c6 = !componentValue.equals("3d record") ? !componentValue.equals("audio zoom") ? (char) 1 : (char) 2 : (char) 3;
            if (c6 == 2) {
                i10 = O9.f.pref_camera_rec_type_audio_zoom;
            } else if (c6 == 3) {
                i10 = O9.f.pref_camera_rec_type_3d_record;
            }
        }
        c1VarA.alertAiAudioBGHint(i10 == -1 ? 8 : 0, i10);
    }

    @JacocoIgnore(ignore = false, key = "isSupportedVideoLogFormat", type = 2)
    public final void K9() {
        if (s9()) {
            LogU.i("ConfigChangeImpl", "removeLogLutPanel");
            InterfaceC1065d0.impl().ifPresent(new C0668c(3));
        }
    }

    @Override // V3.B
    public final void Kf() {
        if (s9()) {
            V3.c1 c1VarA = V3.c1.a();
            C0996g c0996gP = F3.f.T().P();
            com.android.camera.module.J jOrElse = h8().orElse(null);
            boolean zR9 = jOrElse != null ? r9(jOrElse) : false;
            V3.e1 e1VarA = V3.e1.a();
            if (c1VarA == null || e1VarA == null || e1VarA.isExtraMenuShowing()) {
                return;
            }
            if (com.android.camera.data.data.j.H() && !zR9 && !com.android.camera.data.data.v.K()) {
                c1VarA.alertVideoUltraClear(0, R.string.guv);
                return;
            }
            if (C3593b.C0436b.f29857a.e.h5() && com.android.camera.data.data.h.b1() && !zR9 && !com.android.camera.data.data.v.K() && !C3290b.Y()) {
                c1VarA.alertVideoUltraClear(0, R.string.gwe);
                return;
            }
            if (C0998h.G3(c0996gP) && com.android.camera.data.data.h.u0()) {
                c1VarA.alertVideoUltraClear(0, R.string.gvf);
                return;
            }
            if (C0998h.D3(c0996gP) && com.android.camera.data.data.h.v0()) {
                c1VarA.alertVideoUltraClear(0, R.string.gvd);
            } else if (C0998h.F3(c0996gP) && com.android.camera.data.data.h.t0()) {
                c1VarA.alertVideoUltraClear(0, R.string.gve);
            }
        }
    }

    @Override // V3.B
    public final void Kh() {
        if (m9() && ((Boolean) h8().map(new C0581k(0)).map(new C0586l(0)).orElse(Boolean.FALSE)).booleanValue()) {
            int iIntValue = ((Integer) h8().map(new C0611q(0)).orElse(160)).intValue();
            if ((iIntValue == 180 || iIntValue == 164 || iIntValue == 167) && com.android.camera.data.data.h.t0()) {
                V3.c1.impl().ifPresent(new A.B(10));
            }
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportIDCardMode", type = 0)
    public final void L2() {
        LogU.i("ConfigChangeImpl", "configIDCard");
        V3.c1.impl().ifPresent(new A.G0(4));
        Z.a.i().f21950q = v9();
        G4.a.f("goto_id_card", null, null, "none");
        com.android.camera.data.data.v.s0(1.0f, v9());
        n(182);
    }

    public final void L4() {
        Optional<com.android.camera.module.J> optionalH8 = h8();
        if (!optionalH8.isPresent() || !optionalH8.get().getModuleState().w()) {
            LogU.i("ConfigChangeImpl", "current Module is null!");
            return;
        }
        boolean zJ = com.android.camera.data.data.v.J(Global.getApplication());
        StringBuilder sb2 = new StringBuilder("configPanoramaDirection: ");
        sb2.append(!zJ);
        LogU.i("ConfigChangeImpl", sb2.toString());
        V3.H0.impl().ifPresent(new C0558f1(7));
        InterfaceC1086o.impl().ifPresent(new Vc.a(10));
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L6(int i10) {
        V3.c1 c1VarA;
        InterfaceC1086o interfaceC1086oA;
        if (s9()) {
            com.android.camera.module.J j10 = h8().get();
            if (!(j10 instanceof Camera2Module) || (c1VarA = V3.c1.a()) == null || C3290b.Z()) {
                return;
            }
            ComponentRunningTiltValue componentRunningTiltValue = (ComponentRunningTiltValue) Z.a.i().v(ComponentRunningTiltValue.class);
            boolean zIsSwitchOn = componentRunningTiltValue.isSwitchOn(160);
            boolean z4 = false;
            if (i10 != 1) {
                if (i10 == 3) {
                    LogU.i("ConfigChangeImpl", "configTiltSwitch: MUTEX false");
                    if (!zIsSwitchOn) {
                        return;
                    }
                    componentRunningTiltValue.toSwitch(160, false);
                    zIsSwitchOn = false;
                }
                boolean z7 = C3593b.f29847h;
                if (C3593b.C0436b.f29857a.O0() && z4) {
                    InterfaceC1065d0.impl().ifPresent(new J(zIsSwitchOn ? 1 : 3, componentRunningTiltValue));
                }
                c1VarA.alertSlideSwitchLayout(zIsSwitchOn, 228);
                Camera2Module camera2Module = (Camera2Module) j10;
                camera2Module.onTiltShiftSwitched(zIsSwitchOn);
                EffectController.q().E(5);
                interfaceC1086oA = InterfaceC1086o.a();
                if (interfaceC1086oA != null && com.android.camera.data.data.v.e0()) {
                    i8(interfaceC1086oA);
                }
                camera2Module.getAiSceneManager().h();
            }
            if (zIsSwitchOn) {
                G4.a.f("tiltshift", Boolean.FALSE, null, "none");
                componentRunningTiltValue.toSwitch(160, false);
                int iV9 = v9();
                if (com.android.camera.data.data.o.m0(iV9) && !((C1291c0) Z.a.a().v(C1291c0.class)).g()) {
                    com.android.camera.data.data.h.q1(iV9, true);
                }
                zIsSwitchOn = false;
            } else {
                G4.a.f("tiltshift", componentRunningTiltValue.getComponentValue(160), null, "none");
                componentRunningTiltValue.toSwitch(160, true);
                U0(3);
                com.android.camera.data.data.h.q1(v9(), false);
                zIsSwitchOn = true;
            }
            V1.A.i("configTiltSwitch: ", "ConfigChangeImpl", zIsSwitchOn);
            z4 = true;
            boolean z72 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.O0()) {
                InterfaceC1065d0.impl().ifPresent(new J(zIsSwitchOn ? 1 : 3, componentRunningTiltValue));
            }
            c1VarA.alertSlideSwitchLayout(zIsSwitchOn, 228);
            Camera2Module camera2Module2 = (Camera2Module) j10;
            camera2Module2.onTiltShiftSwitched(zIsSwitchOn);
            EffectController.q().E(5);
            interfaceC1086oA = InterfaceC1086o.a();
            if (interfaceC1086oA != null) {
                i8(interfaceC1086oA);
            }
            camera2Module2.getAiSceneManager().h();
        }
    }

    @Override // V3.B
    public final boolean Le(final float f10) {
        if (!com.android.camera.data.data.h.B0() || E8() || K8()) {
            return false;
        }
        return ((Boolean) V3.D0.impl().map(new Function() { // from class: A3.y0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                V3.D0 d02 = (V3.D0) obj;
                boolean zKf = d02.kf();
                boolean zIsExpanded = d02.isExpanded();
                boolean z4 = f10 < 0.0f;
                if (zKf && z4) {
                    LogU.i("ConfigChangeImpl", "showOrHideMoreModePopup from scroll, expand");
                    return Boolean.valueOf(d02.c8());
                }
                if (!zIsExpanded || z4) {
                    return Boolean.FALSE;
                }
                LogU.i("ConfigChangeImpl", "showOrHideMoreModePopup from scroll, shrink");
                return Boolean.valueOf(d02.Sf(true));
            }
        }).orElse(Boolean.FALSE)).booleanValue();
    }

    @Override // V3.B
    public final void Lf(boolean z4) {
        int i10 = 1;
        LogU.i("ConfigChangeImpl", z4 ? "show cinemaster popup" : "hide cinemaster popup");
        if (z4) {
            V3.j1.impl().ifPresent(new C0680f(0));
            boolean z7 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.i4() && com.android.camera.data.data.h.t0() && !Z.a.f().M()) {
                ((C1410b) Z.a.a().v(C1410b.class)).l(false);
            }
            InterfaceC1097u.impl().ifPresent(new C0558f1(i10));
            h8().ifPresent(new C0563g1(i10));
        } else {
            h8().ifPresent(new A.A(3));
        }
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_multi_link_click";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.a(new Nb.c("attr_multi_link_home", "M_cinemaster_"));
        iVar.d();
    }

    @Override // V3.B
    public final void M5() {
        V3.c1.impl().ifPresent(new r(0, this, V3.e1.a()));
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isSupportVolumeOverhighTip", type = 0)
    public final void M6(float[] fArr) {
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.O4() && s9() && !C2792a.g() && fArr.length >= 2 && com.android.camera.data.data.h.P0(v9(), Z3.a.h())) {
            Log.d("ConfigChangeImpl", "onVolumeValue: left = " + fArr[0] + ", right = " + fArr[1], new Object[0]);
            Bg.l.u(CameraSchedulers.sMainThreadScheduler, new RunnableC0621s0(this, 1));
        }
    }

    @Override // V3.B
    public final void Mb() {
        if (com.android.camera.data.data.o.j0()) {
            G6(2);
        }
    }

    @Override // V3.B
    public final void N7() {
        V3.c1 c1VarA = V3.c1.a();
        if (c1VarA != null) {
            Aa("host_name", false);
            if (v9() != 226) {
                c1VarA.alertFriendDisplayDeviceNameTip("host_name", 4, null, false);
            }
        }
    }

    @Override // V3.B
    public final void Nh(final String str, final String str2, final boolean z4) {
        LogU.i("ConfigChangeImpl", "configFlash: " + str2);
        final int iV9 = v9();
        b0.D d = (b0.D) Z.a.a().v(b0.D.class);
        if (str2 != null && !str2.equals(Integer.valueOf(iV9))) {
            d.setComponentValue(iV9, str2);
        }
        V3.c1 c1VarA = V3.c1.a();
        if (c1VarA != null && z4) {
            c1VarA.alertHDR(8, false, false);
        }
        h8().ifPresent(new Consumer() { // from class: A3.T
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                com.android.camera.module.J j10 = (com.android.camera.module.J) obj;
                Q0 q02 = this.f577a;
                q02.getClass();
                int i10 = iV9;
                boolean z7 = z4;
                String str3 = str;
                String str4 = str2;
                if (i10 != 162) {
                    if (z7) {
                        j10.getUserEventMgr().updatePreferenceInWorkThread(11, 149);
                        if (com.android.camera.data.data.o.M() && i10 == 175 && ((b0.F) Z.a.a().v(b0.F.class)).f11205f) {
                            q02.s(i10, true);
                        }
                    }
                    if (i10 == 163 && ((IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(str3) || IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(str4)) && C0998h.k2(j10.getCameraManager().getCapabilities()))) {
                        j10.getUserEventMgr().updatePreferenceInWorkThread(10, 94);
                    } else {
                        j10.getUserEventMgr().updatePreferenceInWorkThread(10);
                    }
                    boolean z10 = C3593b.f29847h;
                    if (C3593b.C0436b.f29857a.e.W0() == 4 && ((Boolean) Z.a.a().t(b0.L.class).map(new C0733v(i10, 0)).orElse(Boolean.FALSE)).booleanValue() && (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(str4) || ExifInterface.GPS_MEASUREMENT_2D.equals(str4) || ExifInterface.GPS_MEASUREMENT_3D.equals(str4))) {
                        V3.B.impl().ifPresent(new A.E(4));
                    }
                } else if (z7) {
                    q02.s(i10, false);
                } else {
                    j10.getUserEventMgr().updatePreferenceInWorkThread(10);
                    if (("104".equals(str3) || "104".equals(str4)) && !Z3.a.h()) {
                        q02.s(i10, false);
                    }
                }
                V3.e1.impl().ifPresent(new A.F(6));
            }
        });
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isSupportAmbientLighting", type = 2)
    public final void O0() {
        V3.c1 c1VarA = V3.c1.a();
        if (c1VarA == null || this.f565a == null || !s9()) {
            return;
        }
        h8().ifPresent(new C0622s1(2));
        if (v9() != 163) {
            return;
        }
        if (!Z.a.i().g("pref_ambient_light_desc_tip_enable", false)) {
            c1VarA.alertAmbientLightTip(false);
        } else {
            c1VarA.alertAmbientLightTip(true);
            com.android.camera.data.data.v.l0(false);
        }
    }

    @Override // V3.B
    public final void O1(int i10, int i11) {
        LogU.i("ConfigChangeImpl", "configRotationChange: show=" + i10 + ", degree=" + i11);
        V3.c1 c1VarA = V3.c1.a();
        InterfaceC1086o interfaceC1086oA = InterfaceC1086o.a();
        if (i11 != 0 && i11 != 90) {
            if (i11 == 180) {
                if (c1VarA != null) {
                    c1VarA.updateLyingDirectHint(false, false);
                }
                if (interfaceC1086oA != null) {
                    interfaceC1086oA.updateLyingDirectHint(i10 == 1, false);
                    return;
                }
                return;
            }
            if (i11 != 270) {
                return;
            }
        }
        if (interfaceC1086oA != null) {
            interfaceC1086oA.updateLyingDirectHint(false, false);
        }
        if (c1VarA != null) {
            c1VarA.updateLyingDirectHint(i10 == 1, false);
        }
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isSupportSmartCompositon", type = 2)
    public final void O3(String str) {
        int moduleIndex = h8().isPresent() ? h8().get().getModuleIndex() : 163;
        C2299a c2299a = (C2299a) Z.a.i().v(C2299a.class);
        com.android.camera.data.data.d componentDataItem = c2299a.getComponentDataItem(moduleIndex, str);
        if (componentDataItem == null) {
            return;
        }
        String str2 = c2299a.f21778c;
        boolean zEquals = TextUtils.equals(str2, componentDataItem.b);
        StringBuilder sbI = A.N.i("[configAISmartComposition]lastPictureRatio:", str2, ",componentDataItem.mAspectRatio:");
        sbI.append(componentDataItem.b);
        Log.d("ConfigChangeImpl", sbI.toString(), new Object[0]);
        if (zEquals) {
            y2.g.impl().ifPresent(new C3503b(1));
        } else {
            s(moduleIndex, false);
        }
        c2299a.f21778c = componentDataItem.b;
        G4.a.e("attr_ai_stencil", str, "click", "icon");
    }

    @Override // V3.B
    public final AlertDialog O7(Context context) {
        return Xb.p.b(context, null, com.android.camera.module.L.m(com.android.camera.module.L.f15593a) ? Global.getApplication().getString(R.string.fdt) : Global.getApplication().getString(R.string.fdl), Global.getApplication().getString(R.string.gl8), new F(this, 0), null, null, Global.getApplication().getString(android.R.string.cancel), new G(0));
    }

    public final void P4(String str, boolean z4) {
        int moduleIndex;
        String defaultValue;
        String str2;
        boolean z7;
        boolean z10;
        C2311m c2311m;
        int i10 = 15;
        int i11 = 12;
        if (!m9() || !s9()) {
            Log.e("ConfigChangeImpl", "configRatio:ignore ", new Object[0]);
            return;
        }
        com.android.camera.module.J j10 = h8().get();
        if (!j10.getCameraManager().i0()) {
            Log.e("ConfigChangeImpl", "configRatio:frame unAvailable ", new Object[0]);
            return;
        }
        moduleIndex = j10.getModuleIndex();
        b0.U u10 = (b0.U) Z.a.a().v(b0.U.class);
        if (z4) {
            defaultValue = u10.getDefaultValue(moduleIndex);
        } else {
            C2312n c2312n = (C2312n) Z.a.i().v(C2312n.class);
            boolean zIsSwitchOn = c2312n.isSwitchOn(moduleIndex);
            if (!"16x9".equals(str) && zIsSwitchOn) {
                c2312n.g(moduleIndex, false);
                V3.e1.impl().ifPresent(new A.E(9));
            }
            defaultValue = str;
        }
        if (com.android.camera.data.data.v.x(moduleIndex)) {
            if (!z4 && !TextUtils.equals(defaultValue, "2.39x1")) {
                com.android.camera.data.data.v.m0(moduleIndex, false);
            }
            z7 = true;
            str2 = "16x9";
        } else {
            str2 = defaultValue;
            z7 = z4;
        }
        if (str2.equals("2.39x1")) {
            com.android.camera.data.data.v.B();
        }
        switch (str2) {
            case "1x1":
                if (moduleIndex == 163 && !C0998h.v3(F3.f.T().P())) {
                    Hf(3);
                    break;
                }
            case "10x15.80":
            case "10x16.38":
            case "21.35x9":
            case "3x2":
            case "9x8":
            case "15x9":
            case "16x9":
            case "18x9":
            case "19x9":
            case "20x9":
            case "21x9":
            case "16x10":
            case "full_3x2":
            case "19.5x9":
            case "2.39x1":
            case "20.5x9":
                z10 = true;
                break;
            default:
                z10 = false;
                break;
        }
        boolean z11 = z10;
        if (z10) {
            ((C2300b) Z.a.i().v(C2300b.class)).l(false);
        }
        if (z11 && com.android.camera.data.data.j.X() && new int[]{209}[0] == 209) {
            int[] iArr = Z.a.i().f21951r;
            this.b = iArr;
            if (iArr != null) {
                Ie("j");
            }
            com.android.camera.data.data.j.B0();
        }
        if (!z7) {
            LogU.i("ConfigChangeImpl", "configRatio: ".concat(str2));
            u10.setComponentValue(moduleIndex, str2);
        }
        if (com.android.camera.data.data.v.D() && !com.android.camera.data.data.m.f() && !com.android.camera.data.data.m.g() && !str2.equals("4x3")) {
            G();
        }
        if (moduleIndex == 167) {
            InterfaceC1065d0.impl().ifPresent(new A.F(i10));
        }
        if (str2.equals("2.39x1") || "2.39x1_new".equals(str2)) {
            com.android.camera.data.data.v.v0(moduleIndex, false);
            boolean z12 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            if (!c3593b.e.L5()) {
                com.android.camera.data.data.j.y0(moduleIndex);
            }
            c3593b.Q();
            com.android.camera.data.data.v.m0(moduleIndex, true);
        }
        G4.a.f("attr_picture_ration", str2, null, "panel_menu");
        if (moduleIndex == 227) {
            Z.a.i().m("pref_cinematic_intell_dolly_in_anime", false);
        }
        if (!str2.equals("4x3") && (c2311m = (C2311m) Z.a.i().v(C2311m.class)) != null && c2311m.isSwitchOn(j10.getModuleIndex())) {
            V3.B.impl().ifPresent(new A.G(i11));
        }
        boolean z13 = C3593b.f29847h;
        C3593b.C0436b.f29857a.b1(h8().get().getCameraManager().G0());
        com.android.camera.data.data.o.R(moduleIndex);
        Z.a.f().Y(moduleIndex);
        s(moduleIndex, false);
    }

    @JacocoIgnore(ignore = false, key = "isSupportSpeechShutter", type = 0)
    public final void P5(int i10) {
        boolean zD0;
        if (((f0.g0) Z.a.i().v(f0.g0.class)).f21842a && s9()) {
            int moduleIndex = h8().get().getModuleIndex();
            if (i10 == 2) {
                zD0 = com.android.camera.data.data.o.d0(moduleIndex);
            } else if (i10 != 4) {
                zD0 = !com.android.camera.data.data.o.d0(moduleIndex);
                ((e0.f) Z.a.f().v(e0.f.class)).toSwitch(moduleIndex, zD0);
                ((e0.f) Z.a.f().v(e0.f.class)).f21547c = zD0;
                Aa("speech_shutter_desc", zD0);
            } else {
                ((e0.f) Z.a.f().v(e0.f.class)).toSwitch(moduleIndex, false);
                zD0 = false;
            }
            V1.A.i("configSpeechShutterSwitch: ", "ConfigChangeImpl", zD0);
            boolean z4 = moduleIndex != 210 ? zD0 : false;
            InterfaceC1064d interfaceC1064dA = InterfaceC1064d.a();
            if (interfaceC1064dA != null) {
                interfaceC1064dA.Y8(z4, true);
            }
            V3.U0 u02 = (V3.U0) g.a.f8386a.c(V3.U0.class);
            if (u02 != null) {
                u02.Ia(z4);
            }
        }
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isSupportGradienter", type = 0)
    public final void P6() {
        if (com.android.camera.data.data.o.K()) {
            S6(2);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportManualPictureStyle", type = 0)
    public final void Pa() {
        if (s9()) {
            LogU.i("ConfigChangeImpl", "showOrHideManualPictureStyleNew");
            G4.a.c(167, "attr_custom_picturestyle_new", "none");
            V3.D0.impl().ifPresent(new C0563g1(10));
            InterfaceC1065d0.impl().ifPresent(new C0717p0(196, 0));
        }
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isSupportRecommendLandscapeTips", type = 0)
    public final void Pb() {
        V3.c1 c1VarA = V3.c1.a();
        if (c1VarA != null) {
            c1VarA.alertRecommendDescTip("recommend_landscape_desc", 0, R.string.gkl);
        }
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isSupportAiAudioTrack", type = 0)
    public final void Pc() {
        int i10 = 0;
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.h5()) {
            V3.c1.impl().ifPresent(new C0745z(this, i10));
            return;
        }
        String strK = ((C1297f0) Z.a.a().v(C1297f0.class)).k(((Integer) h8().map(new C0611q(i10)).orElse(160)).intValue());
        final int i11 = (strK == null || strK.isEmpty()) ? 60 : Integer.parseInt(strK);
        V3.c1.impl().ifPresent(new Consumer() { // from class: A3.A
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((V3.c1) obj).alertRecommendDescTip("audio_track_desc", 0, this.f435a.f565a.getString(R.string.f1c, new Object[]{Integer.valueOf(i11)}), com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
            }
        });
    }

    @Override // V3.B
    public final void Q0(String str) {
        if (((b0.D) Z.a.a().v(b0.D.class)).f11180a) {
            Zc(str, false);
            h8().ifPresent(new C0558f1(2));
        }
    }

    @Override // V3.B
    public final void Q1(String str) {
        LogU.i("ConfigChangeImpl", "configHdr: " + str);
        int iV9 = v9();
        b0.F f10 = (b0.F) Z.a.a().v(b0.F.class);
        if (str != null && !str.equals(Integer.valueOf(iV9))) {
            f10.setComponentValue(iV9, str);
        }
        if (y7()) {
            return;
        }
        if ((this.f565a instanceof Camera) && (str.equals("normal") || str.equals(TtmlNode.TEXT_EMPHASIS_AUTO))) {
            N9.f.g(163L);
        }
        h8().ifPresent(new N0(str, 0));
        h8().ifPresent(new A.B(16));
        int i10 = 0;
        h8().ifPresent(new O0(str, iV9, i10));
        h8().ifPresent(new P0(i10, this, str));
        H9(iV9);
        V3.e1.impl().ifPresent(new C0534a2(11));
        if (com.android.camera.data.data.o.M() && iV9 == 175 && f10.f11205f) {
            s(iV9, true);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportPortraitRepair", type = 2)
    public final void Q5(int i10) {
        if (this.f565a == null || !s9()) {
            return;
        }
        boolean zH0 = com.android.camera.data.data.h.H0();
        e0.q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        b0.O o10 = (b0.O) Z.a.a().v(b0.O.class);
        if (i10 == 1) {
            if (zH0) {
                o10.getClass();
                o10.setComponentValue(iB, com.android.camera.data.data.c.VALUE_OFF);
            } else {
                Aa("portrait_repair", true);
                o10.toSwitch(iB, true);
            }
            if (com.android.camera.data.data.v.D() && !com.android.camera.data.data.m.g() && com.android.camera.data.data.v.e().equals(ExifInterface.GPS_MEASUREMENT_2D)) {
                G();
            }
            V3.e1.impl().ifPresent(new C0622s1(1));
            s(v9(), false);
        } else if (i10 == 3) {
            if (com.android.camera.data.data.v.D() && com.android.camera.data.data.v.e().equals(ExifInterface.GPS_MEASUREMENT_2D)) {
                o10.getClass();
                o10.setComponentValue(iB, com.android.camera.data.data.c.VALUE_OFF);
            }
            V3.e1.impl().ifPresent(new C0680f(2));
        }
        V3.c1.impl().ifPresent(new C0558f1(3));
        h8().ifPresent(new C0563g1(3));
    }

    @Override // V3.B
    public final void Qf(b0.E0 e02, final String str, String str2) {
        StringBuilder sb2;
        float f10;
        Optional<com.android.camera.module.J> optionalH8 = h8();
        if (s9()) {
            final int moduleIndex = optionalH8.get().getModuleIndex();
            optionalH8.ifPresent(new Consumer() { // from class: A3.L
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    com.android.camera.module.J j10 = (com.android.camera.module.J) obj;
                    if (j10.getCameraManager().r() != null) {
                        j10.getCameraManager().r().s0(!str.equals(SessionDescription.SUPPORTED_SDP_VERSION));
                    }
                    boolean z4 = ((C1289b0) Z.a.a().v(C1289b0.class)).h() && com.android.camera.data.data.o.b0(moduleIndex);
                    P5.G gN = j10.getCameraManager().N();
                    gN.c().ifPresent(new A.K(gN, z4, 1));
                }
            });
            V3.H.impl().ifPresent(new C0558f1(6));
            InterfaceC1082m.impl().ifPresent(new C0563g1(5));
            qc();
            a6();
            Ah(false);
            InterfaceC1098u0.impl().get().K2(e02, str2, e02.getComponentValue(moduleIndex));
            V0();
            InterfaceC1087o0.impl().ifPresent(new M(str, 0));
            C2311m c2311m = (C2311m) Z.a.i().v(C2311m.class);
            boolean zIsSwitchOn = c2311m.isSwitchOn(moduleIndex);
            if (!str.equals(SessionDescription.SUPPORTED_SDP_VERSION) && zIsSwitchOn) {
                c2311m.setComponentValue(moduleIndex, com.android.camera.data.data.c.VALUE_OFF);
                Wb.g.g(Float.parseFloat(((C1309l0) Z.a.a().v(C1309l0.class)).getComponentValue(moduleIndex)), moduleIndex);
                com.android.camera.data.data.j.z0(String.valueOf(-1.0f));
                V3.n1.impl().ifPresent(new A.A(6));
                V3.e1.impl().ifPresent(new A.B(7));
                s(moduleIndex, false);
            }
            if (C3593b.C0436b.f29857a.e.A() == 1) {
                C2308j c2308j = (C2308j) Z.a.i().v(C2308j.class);
                if (TextUtils.equals(str, SessionDescription.SUPPORTED_SDP_VERSION)) {
                    sb2 = new StringBuilder();
                    f10 = c2308j.f21869k;
                } else {
                    sb2 = new StringBuilder();
                    f10 = c2308j.f21867j;
                }
                W3.a.impl().ifPresent(new N(C0594m2.g(sb2, "", f10), 0));
            }
        }
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isSupportSuperEISPro", type = 0)
    public final void Qg() {
        V3.c1 c1VarA = V3.c1.a();
        if (c1VarA == null || this.f565a == null || !h8().isPresent()) {
            return;
        }
        C2291D c2291d = (C2291D) Z.a.i().v(C2291D.class);
        String componentValue = c2291d.getComponentValue(h8().get().getModuleIndex());
        String str = c2291d.f21751a;
        if (componentValue.equals("off")) {
            if (str.equals("normal")) {
                c1VarA.alertSwitchTip("super_eis", 8, R.string.gof);
                return;
            } else {
                if (str.equals("pro")) {
                    c1VarA.alertSwitchTip("super_eis", 8, R.string.goh);
                    return;
                }
                return;
            }
        }
        if (componentValue.equals("normal")) {
            c1VarA.alertSwitchTip("super_eis", 0, R.string.goe);
        } else if (componentValue.equals("pro")) {
            c1VarA.alertSwitchTip("super_eis", 0, R.string.gog);
        }
    }

    @Override // V3.B
    public final void R0(String str) {
        Optional<com.android.camera.module.J> optionalH8 = h8();
        if (!optionalH8.isPresent() || !optionalH8.get().getModuleState().w()) {
            LogU.i("ConfigChangeImpl", "current Module is null!");
            return;
        }
        int iV9 = v9();
        e0.q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        if (iB == 227) {
            ((C2313o) Z.a.i().v(C2313o.class)).setComponentValue(iB, str);
        }
        if (str.equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) {
            T(iV9);
            b0.U u10 = (b0.U) Z.a.a().v(b0.U.class);
            String componentValue = u10.getComponentValue(iV9);
            if ("2.39x1".equals(componentValue) || "2.39x1_new".equals(componentValue)) {
                u10.setComponentValue(iV9, u10.getDefaultValue(iV9));
            }
            com.android.camera.data.data.j.y0(iV9);
            com.android.camera.data.data.j.h0(iV9);
            optionalH8.ifPresent(new A.G0(8));
        }
        if (!str.equals(SessionDescription.SUPPORTED_SDP_VERSION)) {
            Cc(0.0f);
        }
        if (str.equals(ExifInterface.GPS_MEASUREMENT_2D)) {
            String[] strArrSplit = ((C2314p) Z.a.i().v(C2314p.class)).getComponentValue(iV9).split(":");
            com.android.camera.data.data.v.s0(Float.parseFloat(strArrSplit[0]), iV9);
            com.android.camera.data.data.h.m1(Float.parseFloat(strArrSplit[0]));
        } else {
            com.android.camera.data.data.v.j0();
        }
        s(iV9, false);
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isSupportCvType", type = 0)
    public final void R2() {
        Optional<com.android.camera.module.J> optionalH8 = h8();
        if (optionalH8.isPresent()) {
            C1329w c1329w = (C1329w) Z.a.a().v(C1329w.class);
            if (c1329w.isEmpty()) {
                return;
            }
            if (!c1329w.j(optionalH8.get().getModuleIndex())) {
                com.android.camera.data.data.d dVarH = c1329w.h();
                V3.c1.impl().ifPresent(new C0719q(dVarH != null ? dVarH.f12799k : -1, 0));
            } else {
                String disableReasonString = c1329w.getDisableReasonString(Global.getApplication());
                if (disableReasonString != null) {
                    V3.c1.impl().ifPresent(new C0716p(disableReasonString, 0));
                }
            }
        }
    }

    @Override // V3.B
    public final void R3() {
        final int iV9 = v9();
        Optional map = Z.a.i().t(f0.n0.class).map(new Function() { // from class: A3.a0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Boolean.valueOf(((f0.n0) obj).isSwitchOn(iV9));
            }
        });
        Boolean bool = Boolean.FALSE;
        boolean zBooleanValue = ((Boolean) map.orElse(bool)).booleanValue();
        boolean zBooleanValue2 = ((Boolean) InterfaceC1065d0.impl().map(new C0665b0(0)).orElse(bool)).booleanValue();
        if (zBooleanValue || zBooleanValue2) {
            V3.c1.impl().ifPresent(new A.B(9));
        }
    }

    @Override // V3.B
    public final void R8() {
        if (s9()) {
            LogU.i("ConfigChangeImpl", "showAmbilightPanel: ");
            InterfaceC1065d0.impl().ifPresent(new A.A(12));
            G4.a.e("attr_template", Boolean.TRUE, "click", "icon");
        }
    }

    @Override // V3.B
    @JacocoForceIgnore
    public final void Rg(int i10) {
        int iK = com.android.camera.data.data.h.K();
        Log.d("ConfigChangeImpl", C0644w3.i("persistFilter: filterId = ", i10), new Object[0]);
        com.android.camera.data.data.h.p1(i10);
        e0.q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        if (iK != i10) {
            if (i10 == 0 || iK == 0) {
                if (iB == 180 || iB == 164) {
                    com.android.camera.data.data.j.h0(iB);
                    com.android.camera.data.data.o.z0(iB, false);
                    s(iB, false);
                }
                if (iB == 169) {
                    boolean z4 = C3593b.f29847h;
                    C3593b c3593b = C3593b.C0436b.f29857a;
                    if (c3593b.q0() || c3593b.r0()) {
                        f0.T t10 = (f0.T) Z.a.i().v(f0.Y.class);
                        if (t10.isSwitchOn(169)) {
                            com.android.camera.data.data.v.j0();
                            t10.h(169);
                        }
                        s(iB, false);
                        a4.d.impl().ifPresent(new A.F(29));
                    }
                }
            }
            if (((f0.d0) Z.a.i().v(f0.d0.class)).f21788V && !TextUtils.equals(SessionDescription.SUPPORTED_SDP_VERSION, ((b0.P) Z.a.a().v(b0.P.class)).getComponentValue(iB))) {
                List<Integer> list = C1284B.e;
                f0.L l8 = (f0.L) Z.a.a().v(C1284B.class);
                List<com.android.camera.data.data.d> items = l8.getItems();
                int i11 = l8.f11252a;
                f0.d0 d0Var = (f0.d0) Z.a.i().v(f0.d0.class);
                com.android.camera.fragment.beauty.B b = new com.android.camera.fragment.beauty.B("19", d0Var.f21800f0, d0Var, false);
                if (!TextUtils.equals(SessionDescription.SUPPORTED_SDP_VERSION, ((b0.P) Z.a.a().v(b0.P.class)).getComponentValue(iB))) {
                    if (b.f13534h == null) {
                        b.q();
                    }
                    b.r(b.f13534h);
                }
                l8.g(i11, items);
                Log.d("ConfigChangeImpl", "persistFilter: filterId = " + i10, new Object[0]);
                com.android.camera.data.data.h.p1(i10);
            }
            if (!C3290b.U()) {
                a6();
                Ah(false);
            }
            V3.H.impl().ifPresent(new C0617r1(9));
        }
        LogU.i("ConfigChangeImpl", "setFilter: filterId = " + i10);
        EffectController.q().O(0);
        StringBuilder sb2 = new StringBuilder("onFilterChanged: category = ");
        int i12 = P0.d.f6467j;
        sb2.append(i10 >> 16);
        sb2.append(", newIndex = ");
        sb2.append(i10 & 65535);
        LogU.i("ConfigChangeImpl", sb2.toString());
        com.android.camera.fragment.beauty.F.c(false);
    }

    @Override // V3.B
    public final void S1() {
        com.android.camera.module.J jOrElse;
        V3.c1 c1VarA = V3.c1.a();
        if (c1VarA == null || (jOrElse = h8().orElse(null)) == null) {
            return;
        }
        if ((jOrElse.getModuleIndex() == 163 || jOrElse.getModuleIndex() == 162 || jOrElse.getModuleIndex() == 172 || jOrElse.getModuleIndex() == 186 || jOrElse.getModuleIndex() == 205 || jOrElse.getModuleIndex() == 169) && !((Boolean) V3.e1.impl().map(new C0593m1(0)).orElse(Boolean.FALSE)).booleanValue() && com.android.camera.data.data.h.A0(jOrElse.getModuleIndex())) {
            c1VarA.alertMacroModeHint(0, ((f0.T) Z.a.i().v(f0.Y.class)).g());
            if (!C0998h.V0(jOrElse.getCameraManager().getCapabilities()) || ((b0.F) Z.a.a().v(b0.F.class)).getComponentValue(v9()).equals("off")) {
                return;
            }
            ud(true);
            jOrElse.getUserEventMgr().updatePreferenceInWorkThread(11);
        }
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isSupportTimestop", type = 0)
    public final void S4() {
        V3.A a10 = V3.A.a();
        if (a10 == null) {
            return;
        }
        g.a.f8386a.d(InterfaceC1107z.class).ifPresent(new C0587l0(1));
        a10.H7("TIMEFREEZE", false);
        n(213);
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isSupportGradienter", type = 0)
    public final void S6(int i10) {
        boolean zK;
        if (i10 == 2) {
            zK = com.android.camera.data.data.o.K();
        } else if (i10 != 4) {
            zK = !com.android.camera.data.data.o.K();
            com.android.camera.data.data.o.x0(zK);
        } else {
            zK = false;
            com.android.camera.data.data.o.x0(false);
        }
        V1.A.i("configGradienterSwitch: ", "ConfigChangeImpl", zK);
        if (1 == i10) {
            V3.U.impl().ifPresent(new B0(String.valueOf(zK), 0));
            G4.a.f("gradient", Boolean.valueOf(zK), null, "none");
        }
        if (s9()) {
            h8().get().getUserEventMgr().onGradienterSwitched(zK);
            V3.P0 p02 = (V3.P0) g.a.f8386a.c(V3.P0.class);
            if (p02 != null) {
                p02.F5();
            }
        }
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isSupportPortraitRepair", type = 2)
    public final void S7() {
        Optional<V3.c1> optionalImpl = V3.c1.impl();
        if (optionalImpl.isPresent() && s9()) {
            if (com.android.camera.data.data.h.H0()) {
                optionalImpl.get().alertSwitchTip("portrait_repair", 0, R.string.g54);
            } else {
                optionalImpl.get().alertSwitchTip("portrait_repair", 8, R.string.gtp);
            }
        }
    }

    @Override // V3.B
    public final void Sh(Bundle bundle) {
        if (bundle == null || this.f565a == null) {
            return;
        }
        V3.c1.impl().ifPresent(new C0730u(this, bundle, 0));
    }

    public final void T(int i10) {
        h8().map(new C0586l(5)).filter(new J0(i10, 0)).ifPresent(new E(this, 1));
    }

    @Override // V3.B
    @JacocoForceIgnore
    public final void T2() {
        V3.c1 c1VarA = V3.c1.a();
        if (c1VarA == null || this.f565a == null || !s9()) {
            return;
        }
        int iV9 = v9();
        if (iV9 == 183 || iV9 == 190 || iV9 == 161) {
            c1VarA.alertSwitchTip("live_duration", 0, 1, Global.getApplication().getResources().getQuantityString(O9.d.pref_live_duration_prompt, 2, Integer.valueOf(Integer.parseInt(((C2188a) Z.a.g().v(C2188a.class)).getComponentValue(iV9)) / 1000)), com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
        }
    }

    public final void T4(int i10) {
        boolean zK0;
        if (i10 == 2) {
            zK0 = com.android.camera.data.data.h.K0();
        } else if (i10 != 4) {
            zK0 = !com.android.camera.data.data.h.K0();
            com.android.camera.data.data.h.o1(zK0);
        } else {
            zK0 = false;
            com.android.camera.data.data.h.o1(false);
        }
        LogU.i("ConfigChangeImpl", "configCenterMarkSwitch: " + zK0);
        if (s9()) {
            if (1 == i10) {
                G4.a.f("safety_line", Boolean.valueOf(zK0), null, "none");
            }
            V3.P0 p02 = (V3.P0) g.a.f8386a.c(V3.P0.class);
            if (p02 != null) {
                p02.d4();
            }
        }
    }

    public final void T6(int i10, boolean z4) {
        if (s9()) {
            int iV9 = v9();
            boolean zK0 = com.android.camera.data.data.o.k0(iV9);
            boolean zM0 = com.android.camera.data.data.o.m0(iV9);
            if (i10 == 1) {
                if (zK0) {
                    boolean z7 = C3593b.f29847h;
                    if (C3593b.C0436b.f29857a.b0() && (iV9 == 162 || iV9 == 180)) {
                        if (zM0 && !com.android.camera.data.data.o.A(iV9)) {
                            com.android.camera.data.data.h.q1(iV9, false);
                        }
                        LogU.i("ConfigChangeImpl", "configTrackFocusUI: " + zM0);
                        ((e0.j) Z.a.f().v(e0.j.class)).k(iV9, false);
                    } else {
                        com.android.camera.data.data.h.q1(iV9, false);
                        LogU.i("ConfigChangeImpl", "configTrackFocus: false");
                    }
                } else {
                    W7(iV9, 1);
                    ((e0.j) Z.a.f().v(e0.j.class)).k(iV9, false);
                }
                G4.a.f("attr_track_focus", Boolean.valueOf(!zK0), null, "none");
            } else if (i10 == 3) {
                LogU.i("ConfigChangeImpl", "configTrackFocus: MUTEX false");
                if (!zK0) {
                    return;
                } else {
                    com.android.camera.data.data.o.B0(iV9, false);
                }
            } else if (i10 == 5) {
                if (!zK0 && z4) {
                    W7(iV9, 5);
                } else if (zK0 && !zM0) {
                    com.android.camera.data.data.h.q1(iV9, false);
                }
            }
            s(iV9, false);
        }
    }

    @Override // V3.B
    public final void Ta(String str) {
        LogU.i("ConfigChangeImpl", "configTimerSwitch: " + str);
        f0.l0 l0Var = (f0.l0) Z.a.i().v(f0.l0.class);
        InterfaceC1065d0.impl().ifPresent(new K0(SessionDescription.SUPPORTED_SDP_VERSION.equals(str) && !V3.U.impl().isPresent(), l0Var, 0));
        G4.a.f("attr_timer_changed", str, null, "none");
        l0Var.setComponentValue(160, str);
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "supportTimerBurst", type = 0)
    public final void U0(int i10) {
        d0.d dVar = (d0.d) Z.a.g().v(d0.d.class);
        e0.q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        boolean zEquals = dVar.getComponentValue(iB).equals(com.android.camera.data.data.c.VALUE_ON);
        if (i10 == 3 && zEquals) {
            LogU.i("ConfigChangeImpl", "configTimerBurst: MUTEX false");
            s4.e eVar = (s4.e) Z.a.g().v(s4.e.class);
            dVar.setComponentValue(iB, com.android.camera.data.data.c.VALUE_OFF);
            V3.j1.impl().ifPresent(new A.A(4));
            V3.j1.impl().ifPresent(new C0587l0(2));
            eVar.getClass();
            Z.a.i().m("pref_camera_timer_burst", false);
            eVar.f28225a.f28223a = com.android.camera.data.data.s.d();
            com.android.camera.data.data.s.i(3);
            com.android.camera.data.data.s.h(5);
            V3.j1.impl().ifPresent(new A.B(5));
            V3.c1.impl().ifPresent(new A.r(4));
        }
        LogU.i("ConfigChangeImpl", "configTimerBurst: " + zEquals);
        V3.e1.impl().ifPresent(new A.C(3));
    }

    @JacocoIgnore(ignore = false, key = "isSupportSuperViewfinderForStreet", type = 2)
    public final void U7() {
        h8().ifPresent(new A.A(9));
    }

    @Override // V3.B
    public final void U9() {
        if (m9() && ((Boolean) h8().map(new C0581k(0)).map(new C0586l(0)).orElse(Boolean.FALSE)).booleanValue()) {
            int iIntValue = ((Integer) h8().map(new C0611q(0)).orElse(160)).intValue();
            if (iIntValue == 167 || iIntValue == 175) {
                if (com.android.camera.data.data.j.y() || com.android.camera.data.data.j.x()) {
                    V3.c1.impl().ifPresent(new C0684g(6));
                }
            }
        }
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "supportAIWatermark", type = 0)
    public final void Uh(boolean z4) {
        InterfaceC1058a interfaceC1058aA = InterfaceC1058a.a();
        if (interfaceC1058aA != null) {
            if (z4) {
                findBestWatermarkItem(88);
            } else {
                interfaceC1058aA.k6(4);
            }
        }
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isLowbatteryCutoff", type = 0)
    public final void V(int i10) {
        if (m9() && s9()) {
            h8().ifPresent(new C0717p0(i10, 1));
            return;
        }
        Log.w("ConfigChangeImpl", "onLowBatteryNotification isAlive=" + m9() + ",moduleExist=" + s9(), new Object[0]);
    }

    @Override // V3.B
    public final void V0() {
        h8().ifPresent(new D(this, 0));
    }

    public final void V2() {
        h8().ifPresent(new C0587l0(7));
        V3.c1.impl().ifPresent(new A.r(6));
        LogU.i("ConfigChangeImpl", "configIntoVlogProWorkspace");
        Intent intent = new Intent();
        intent.setClassName("com.android.camera", "com.xiaomi.milive.ui.LiveWorkspaceActivity");
        intent.putExtra("data", "vp");
        C1116f.w(intent, C1116f.n(this.f565a.getIntent()));
        this.f565a.startActivity(intent);
        this.f565a.yh(M9.c.d);
        T4.a.b("first_page_enter_draft");
    }

    @Override // V3.B
    public final void Vg(final int i10, final String str) {
        InterfaceC1098u0.impl().ifPresent(new Consumer() { // from class: A3.L0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((InterfaceC1098u0) obj).Pe(i10, null, str);
            }
        });
    }

    @JacocoIgnore(ignore = false, key = "isSupportMotionDetectionEnable", type = 2)
    public final void W3() {
        boolean zM = com.android.camera.data.data.j.M(v9());
        boolean z4 = !zM;
        ((b0.M) Z.a.a().v(b0.M.class)).toSwitch(v9(), z4);
        V3.c1 c1VarA = V3.c1.a();
        V3.S0 s02 = (V3.S0) g.a.f8386a.c(V3.S0.class);
        V3.e1.impl().ifPresent(new A.H(5));
        s02.a8(z4);
        c1VarA.alertSwitchTip("motion_detection", !zM ? 0 : 8, R.string.gek);
        Log.d("ConfigChangeImpl", "setMotionDetectionState:    " + z4, new Object[0]);
        e0.q qVarF = Z.a.f();
        G4.a.e("attr_motion_detection", Boolean.valueOf(com.android.camera.data.data.j.M(qVarF.B(qVarF.f21573r))), "click", "none");
    }

    @Override // V3.B
    public final void W6() {
        V3.c1 c1VarA = V3.c1.a();
        if (c1VarA == null || !s9() || ((Boolean) V3.e1.impl().map(new C0593m1(0)).orElse(Boolean.FALSE)).booleanValue() || !s4.e.d(v9())) {
            return;
        }
        d0.d dVar = (d0.d) Z.a.g().v(d0.d.class);
        e0.q qVarF = Z.a.f();
        if (dVar.getComponentValue(qVarF.B(qVarF.f21573r)).equals(com.android.camera.data.data.c.VALUE_ON)) {
            c1VarA.alertTimerBurstHint(0, R.string.gpx);
        }
    }

    public final void W7(int i10, int i11) {
        int iV9 = v9();
        L6(3);
        if (com.android.camera.data.data.h.A0(iV9)) {
            ((f0.T) Z.a.i().v(f0.Y.class)).h(iV9);
        }
        if (com.android.camera.data.data.v.P(i10)) {
            com.android.camera.data.data.v.j0();
            com.android.camera.data.data.v.v0(i10, false);
        }
        if (com.android.camera.data.data.v.C(v9())) {
            com.android.camera.data.data.v.o0(v9(), false);
        }
        b0.W0 w0A = Z.a.a();
        int iE = b0.b1.e(((C1297f0) w0A.v(C1297f0.class)).getComponentValue(i10));
        if (i10 == 162 || (i10 == 180 && !com.android.camera.data.data.v.A())) {
            if (((C1411c) w0A.v(C1411c.class)).isSwitchOn(i10) || ((C1291c0) w0A.v(C1291c0.class)).h(iE)) {
                if (i11 == 5) {
                    Aa("audio_track_desc", true);
                } else {
                    Aa("track_focus_desc", true);
                }
            } else if (((C1409a) w0A.v(C1409a.class)).k(2)) {
                if (i11 == 5) {
                    Aa("audio_track_desc", true);
                } else {
                    Aa("track_focus_desc", true);
                }
            }
        }
        T(iV9);
        if (iV9 == 162) {
            tb();
            fa();
        }
        com.android.camera.data.data.h.q1(i10, true);
        LogU.i("ConfigChangeImpl", "configTrackFocus: true");
    }

    @Override // V3.B
    public final void X1(String str) {
        LogU.i("ConfigChangeImpl", "configMeter: " + str);
        int iV9 = v9();
        b0.K k10 = (b0.K) Z.a.a().v(b0.K.class);
        if (str != null && !str.equals(Integer.valueOf(iV9))) {
            k10.setComponentValue(iV9, str);
            InterfaceC1087o0.impl().ifPresent(new A.G(13));
            V0();
        }
        a6();
        Ah(false);
        h8().ifPresent(new A.E0(k10, 1));
    }

    @Override // V3.B
    public final boolean X7() {
        return h8().isPresent() && h8().get().getCameraManager().i0();
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "supportAiEnhancedVideo", type = 2)
    public final void X8() {
        com.android.camera.module.J jOrElse = h8().orElse(null);
        if (jOrElse == null || !com.android.camera.data.data.v.r(v9()) || r9(jOrElse)) {
            return;
        }
        V3.c1.impl().ifPresent(new A.F(7));
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isCinemasterSupported", type = 0)
    public final void Xe() {
        if (Z3.a.i()) {
            return;
        }
        V3.e1.impl().ifPresent(new A.P0(3));
        s(v9(), false);
    }

    @Override // V3.B
    public final void Yg(int i10, int i11, int i12) {
        com.android.camera.data.data.v.n0(i10);
        Optional<com.android.camera.module.J> optionalH8 = h8();
        if (optionalH8.isPresent() && optionalH8.get().getModuleState().w()) {
            LogU.i("ConfigChangeImpl", "setFlare: flare = " + i10);
            if (com.android.camera.data.data.v.A()) {
                if (com.android.camera.data.data.o.X(v9())) {
                    com.android.camera.data.data.o.z0(v9(), false);
                }
                ((b0.E0) Z.a.a().v(b0.E0.class)).reset(v9());
                com.android.camera.data.data.v.a(v9());
            } else {
                Cc(0.0f);
            }
            optionalH8.get().getUserEventMgr().onShineChanged(231);
            int moduleIndex = optionalH8.get().getModuleIndex();
            if ((i11 == 0 || i12 == 0) && i11 != i12 && moduleIndex == 180) {
                s(moduleIndex, false);
            }
        }
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "supportAIWatermark", type = 0)
    public final void Yh() {
        if (s9()) {
            h8().get().getUserEventMgr().updatePreferenceInWorkThread(73);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public final void Z() {
        int i10 = 1;
        if (!s9() || C2792a.g()) {
            return;
        }
        int moduleIndex = h8().get().getModuleIndex();
        Aa("ai_audio_single", true);
        Aa("ai_aduio_single_desc", true);
        V3.c1 c1VarA = V3.c1.a();
        if (c1VarA == null) {
            return;
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        boolean zQ = com.android.camera.data.data.v.q(moduleIndex);
        Log.d("ConfigChangeImpl", A.O.b("configAiAudioSingle -> enable = ", zQ), new Object[0]);
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_common";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        boolean z7 = !zQ;
        iVar.c(Eg.V.c(z7), "attr_ai_audio_single");
        iVar.b(new A4.a(i10));
        iVar.d();
        C2302d c2302d = (C2302d) Z.a.i().v(C2302d.class);
        c2302d.getClass();
        if (moduleIndex == 162) {
            c2302d.setComponentValue(moduleIndex, !zQ ? com.android.camera.data.data.c.VALUE_ON : com.android.camera.data.data.c.VALUE_OFF);
        }
        Log.d("ConfigChangeImpl", A.O.b("configAiAudioSingle:setAiAudioSingleEnabled: ", z7), new Object[0]);
        boolean zQ2 = com.android.camera.data.data.v.q(moduleIndex);
        c1VarA.setShow(true);
        c1VarA.alertAiAudioSingleBGHint(zQ2 ? 0 : 8, R.string.gge);
        V3.e1.impl().ifPresent(new A.G0(7));
    }

    public final void Z5(int i10) {
        boolean z4 = com.android.camera.data.data.j.X() || Z.a.i().B();
        boolean z7 = !z4;
        String strM = ((C1293d0) Z.a.a().v(C1293d0.class)).m();
        if (z4) {
            strM = com.android.camera.data.data.c.VALUE_OFF;
        }
        h7(i10, strM, z7);
    }

    public final void Z6() {
        h8().ifPresent(new C0684g(5));
    }

    public final void a1() {
        LogU.i("ConfigChangeImpl", "configBack");
        if (s9()) {
            int iV9 = v9();
            if (iV9 == 164) {
                if (Z3.a.b() || Z3.a.i()) {
                    return;
                }
                h8().ifPresent(new C0622s1(4));
                return;
            }
            if (iV9 == 179) {
                LogU.i("ConfigChangeImpl", "configVVBack");
                Y3.g gVarA = Y3.g.a();
                if (gVarA != null) {
                    gVarA.o();
                    return;
                }
                return;
            }
            if (iV9 == 185) {
                LogU.i("ConfigChangeImpl", "configCloneModeBack");
                V3.A a10 = V3.A.a();
                if (a10 != null) {
                    Ib.i iVar = new Ib.i();
                    iVar.f3746a = "key_clone";
                    Ib.g gVar = new Ib.g();
                    gVar.f3742a = new LinkedHashMap();
                    gVar.b = new LinkedHashMap();
                    gVar.e = new LinkedHashMap();
                    iVar.b = gVar;
                    iVar.c("value_clone_click_back", "attr_operate_state");
                    iVar.d();
                    a10.vc(true);
                    return;
                }
                return;
            }
            if (iV9 == 189) {
                V3.F fA = V3.F.a();
                if (fA != null) {
                    fA.onBackPressed();
                    return;
                }
                return;
            }
            if (iV9 == 204) {
                Cb();
                return;
            }
            if (iV9 == 217) {
                LogU.i("ConfigChangeImpl", "configTimeBackflowBack");
                V3.S sA = V3.S.a();
                if (sA != null) {
                    sA.o();
                    return;
                }
                return;
            }
            if (iV9 == 219) {
                LogU.i("ConfigChangeImpl", "configVlogProBack");
                V3.s1.impl().ifPresent(new A.C(8));
                return;
            }
            if (iV9 == 182) {
                g.a.f8386a.d(InterfaceC2845a.class).ifPresent(new A.H(9));
                return;
            }
            if (iV9 == 183) {
                Cb();
                return;
            }
            if (iV9 == 207 || iV9 == 208) {
                c1(null, false);
                return;
            }
            if (iV9 == 212) {
                LogU.i("ConfigChangeImpl", "configFilmDreamBack");
                V3.O oA = V3.O.a();
                if (oA != null) {
                    oA.o();
                    return;
                }
                return;
            }
            if (iV9 == 213) {
                c1(null, false);
                return;
            }
            switch (iV9) {
                case 224:
                case 225:
                    InterfaceC1108z0.impl().ifPresent(new V1.p(0));
                    break;
                case 226:
                    h8().ifPresent(new C0742y(3));
                    break;
            }
        }
    }

    @Override // V3.B
    public final void a6() {
        Optional<com.android.camera.module.J> optionalH8 = h8();
        if (s9()) {
            int moduleIndex = optionalH8.get().getModuleIndex();
            if (moduleIndex == 167 || moduleIndex == 225) {
                ((C2618a) Z.a.j().v(C2618a.class)).a(moduleIndex);
                InterfaceC1094s0.impl().ifPresent(new C0727t(9));
                InterfaceC1082m.impl().ifPresent(new C0742y(6));
            }
        }
    }

    @Override // V3.B
    public final void a7() {
        V3.c1 c1VarA = V3.c1.a();
        if (c1VarA != null && s9() && !((Boolean) V3.e1.impl().map(new C0593m1(0)).orElse(Boolean.FALSE)).booleanValue() && v9() == 162 && com.android.camera.data.data.h.p0(162, null)) {
            List<com.android.camera.data.data.d> list = ((f0.d0) Z.a.i().v(f0.d0.class)).f21814m0;
            if (list == null || list.size() <= 1) {
                c1VarA.alertSwitchTip("video_beautify", 0, R.string.gud);
            } else {
                c1VarA.alertSwitchTip("video_beautify", 0, R.string.gue);
            }
        }
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isSupportUltraWideBokeh", type = 0)
    public final void b1() {
        V3.c1 c1VarA = V3.c1.a();
        if (c1VarA == null || this.f565a == null || !s9()) {
            return;
        }
        if (Z.a.a().g("pref_ultra_wide_bokeh_enabled", false)) {
            c1VarA.alertSwitchTip("ultra_wide_bokeh", 0, R.string.gtq);
        } else {
            c1VarA.alertSwitchTip("ultra_wide_bokeh", 8, R.string.gtp);
        }
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "needShowKaleidoscope", type = 0)
    public final void b3(String str) {
        InterfaceC1071g0 interfaceC1071g0 = (InterfaceC1071g0) g.a.f8386a.c(InterfaceC1071g0.class);
        if (interfaceC1071g0 != null) {
            interfaceC1071g0.onKaleidoscopeChanged(str);
        }
        com.android.camera.fragment.beauty.F.c(false);
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isSupportedCclock", type = 2)
    public final void b4() {
        Optional<com.android.camera.module.J> optionalH8 = h8();
        if (!optionalH8.isPresent() || !optionalH8.get().getModuleState().w()) {
            LogU.i("ConfigChangeImpl", "current Module is null!");
            return;
        }
        int iV9 = v9();
        boolean zG = com.android.camera.data.data.j.G(iV9);
        boolean z4 = !zG;
        C1302i c1302i = (C1302i) Z.a.a().v(C1302i.class);
        int iH = ((C1302i) Z.a.a().v(C1302i.class)).h();
        if ((iH & 4) == 4) {
            V3.c1.impl().ifPresent(new C0563g1(9));
        } else {
            if (iH == 0) {
                ((C1302i) Z.a.a().v(C1302i.class)).toSwitch(iV9, z4);
                c1302i.f11293h = false;
                if (!zG) {
                    C1297f0 c1297f0 = (C1297f0) Z.a.a().v(C1297f0.class);
                    V3.e1.impl().ifPresent(new C0727t(1));
                    f0.d0 d0Var = (f0.d0) Z.a.i().v(f0.d0.class);
                    if (!d0Var.f21819r) {
                        boolean zI = d0Var.I(iV9, optionalH8.get().getCameraManager().x0());
                        tb();
                        if (zI) {
                            c1297f0.reset(iV9);
                        }
                    }
                    fa();
                    String persistValue = c1297f0.getPersistValue(iV9);
                    ArrayList arrayList = c1302i.f11292g;
                    if (arrayList != null && !arrayList.isEmpty()) {
                        String strK = c1297f0.f11284f.f11287a.k(iV9);
                        String strB = b0.b1.b(persistValue);
                        if (!TextUtils.isEmpty(strB)) {
                            persistValue = strB;
                        }
                        if (!c1302i.f11292g.contains(Integer.valueOf(b0.b1.f(persistValue, strK)))) {
                            c1297f0.reset(iV9);
                        }
                    } else if (persistValue.equals("8,60") || persistValue.equals("8,120") || persistValue.equals("3001")) {
                        c1297f0.reset(iV9);
                    }
                    f0.T t10 = (f0.T) Z.a.i().v(f0.Y.class);
                    if (t10.isSwitchOn(iV9)) {
                        t10.h(iV9);
                        c1297f0.reset(iV9);
                    }
                    if (com.android.camera.data.data.v.P(iV9)) {
                        com.android.camera.data.data.v.v0(iV9, false);
                        InterfaceC1086o.impl().ifPresent(new Vc.a(10));
                        V3.c1.impl().ifPresent(new C0742y(1));
                        V3.e1.impl().ifPresent(new C0622s1(3));
                        c1297f0.reset(iV9);
                    }
                    com.android.camera.data.data.v.u0(iV9, false);
                    if (com.android.camera.data.data.v.C(iV9)) {
                        com.android.camera.data.data.v.o0(iV9, false);
                    }
                    ((C1336z0) Z.a.a().v(C1336z0.class)).setComponentValue(iV9, "wide");
                    com.android.camera.data.data.o.z0(iV9, false);
                }
                if (iV9 == 227) {
                    Z.a.i().m("pref_cinematic_intell_dolly_in_anime", false);
                }
                V3.L.impl().ifPresent(new C0680f(4));
                g.a.f8386a.d(InterfaceC1101w.class).ifPresent(new C0558f1(5));
                V3.e1.impl().ifPresent(new C0563g1(4));
                s(iV9, false);
                return;
            }
            if (iH == 1) {
                V3.c1.impl().ifPresent(new A.A(11));
            } else if (iH == 2) {
                V3.c1.impl().ifPresent(new A.P0(6));
            } else if (iH == 8) {
                V3.c1.impl().ifPresent(new A.C(6));
            }
        }
        c1302i.f11293h = true;
    }

    @Override // V3.B
    public final void bd(int i10, boolean z4) {
        if (!z4) {
            e0.q qVarF = Z.a.f();
            if (qVarF.B(qVarF.f21573r) != 229) {
                return;
            }
            V3.H.impl().ifPresent(new D0(i10, 0));
            return;
        }
        e0.q qVarF2 = Z.a.f();
        if (qVarF2.B(qVarF2.f21573r) == 229) {
            return;
        }
        h8().ifPresent(new C0668c(12));
        InterfaceC1065d0.impl().ifPresent(new A.G0(10));
        G4.a.f("attr_street_style", "special", "click", "top_bar");
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public final void be(int i10, final boolean z4) {
        int i11;
        int i12 = 10;
        int i13 = 13;
        Log.d("ConfigChangeImpl", "reConfigAiAudio: E", new Object[0]);
        final boolean zG = C2792a.g();
        final boolean z7 = i10 == 180 || i10 == 164;
        C1292d c1292d = (C1292d) Z.a.a().v(C1292d.class);
        C2302d c2302d = (C2302d) Z.a.i().v(C2302d.class);
        final boolean zB = com.android.camera.data.data.j.B(i10);
        boolean zJ = c1292d.j(i10);
        final boolean zIsSwitchOn = c2302d.isSwitchOn(i10);
        if (i10 != 162) {
            if (i10 == 164 || i10 == 180) {
                boolean z10 = C3593b.f29847h;
                C3593b c3593b = C3593b.C0436b.f29857a;
                c3593b.c0();
                i11 = c3593b.M0() ? O9.f.dir_audio_type_audio_track : O9.f.pref_camera_rec_type_audio_zoom;
            } else {
                i11 = i10 != 227 ? -1 : O9.f.dir_audio_type_audio_track;
            }
        } else if (Z.a.f().K()) {
            i11 = O9.f.pref_video_ai_audio_single;
        } else {
            boolean z11 = C3593b.f29847h;
            i11 = C3593b.C0436b.f29857a.b0() ? O9.f.dir_audio_type_audio_track : O9.f.pref_camera_rec_type_audio_zoom;
        }
        final int i14 = i11;
        V3.c1.impl().ifPresent(new Consumer() { // from class: A3.E0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                V3.c1 c1Var = (V3.c1) obj;
                Q0 q02 = this.f456a;
                q02.getClass();
                if (zG && ((z7 && zB) || zIsSwitchOn)) {
                    c1Var.alertAiAudioMutexToastIfNeed(i14);
                }
                if (z4) {
                    c1Var.alertUpdateValue(0, 0, null);
                    q02.A8(false);
                }
            }
        });
        c1292d.f11269j = zG;
        boolean z12 = com.android.camera.data.data.o.k0(i10) && !com.android.camera.data.data.o.l0(i10);
        if (zG) {
            if (z4) {
                if (zJ) {
                    a4.b.impl().ifPresent(new P.a(i13));
                    InterfaceC1160a.impl().ifPresent(new A.P0(i12));
                }
                C3593b.C0436b.f29857a.a0();
            } else {
                c1292d.reset(i10);
                c2302d.reset(i10);
                this.f565a.getApplicationContext();
                N3.c(i10, false);
            }
            InterfaceC1065d0.impl().ifPresent(new A.A(15));
            if (z12) {
                Bg.l.u(CameraSchedulers.sMainThreadScheduler, new F0(0));
            }
        } else {
            if (z4) {
                if (zJ) {
                    InterfaceC1160a.impl().ifPresent(new A.P0(i12));
                    Bg.l.u(CameraSchedulers.sMainThreadScheduler, new G0(0));
                }
                C3593b.C0436b.f29857a.a0();
            }
            InterfaceC1065d0.impl().ifPresent(new C0742y(7));
        }
        if (!z4) {
            InterfaceC1086o.impl().ifPresent(new C0622s1(i12));
            if (((Boolean) InterfaceC1065d0.impl().map(new C0627t1(1)).orElse(Boolean.FALSE)).booleanValue()) {
                V3.j1.impl().ifPresent(new C0558f1(i13));
            }
        }
        V3.e1.impl().ifPresent(new C0563g1(i13));
        Log.d("ConfigChangeImpl", "reConfigAiAudio: X", new Object[0]);
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isSupportedPeakingMF", type = 0)
    public final void bf() {
        if (m9()) {
            Optional<com.android.camera.module.J> optionalH8 = h8();
            if (s9() && optionalH8.get().getModuleState().isCreated()) {
                int moduleIndex = optionalH8.get().getModuleIndex();
                if ((moduleIndex == 180 || moduleIndex == 164 || moduleIndex == 167) && com.android.camera.data.data.o.W(moduleIndex)) {
                    Log.d("ConfigChangeImpl", "reCheckFocusPeakConfig: configFocusPeakSwitch", new Object[0]);
                    f8(2);
                }
            }
        }
    }

    @Override // V3.B
    public final void bi() {
        if (m9()) {
            Optional<com.android.camera.module.J> optionalH8 = h8();
            if (s9() && optionalH8.get().getModuleState().isCreated()) {
                int moduleIndex = optionalH8.get().getModuleIndex();
                if ((moduleIndex == 180 || moduleIndex == 164 || moduleIndex == 167) && com.android.camera.data.data.o.U(moduleIndex)) {
                    Log.d("ConfigChangeImpl", "reCheckExposureFeedbackConfig: configExposureFeedbackSwitch", new Object[0]);
                    F1(2);
                }
            }
        }
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isSupportFilmMode", type = 1)
    public final void c1(FilmItem filmItem, boolean z4) {
        int iV9 = v9();
        if (filmItem == null) {
            V1.A.i("configFilm: start=", "ConfigChangeImpl", z4);
        } else {
            StringBuilder sbH = A.P.h("configFilm: start=", ", filmItem.id=", z4);
            sbH.append(filmItem.f15870id);
            LogU.i("ConfigChangeImpl", sbH.toString());
        }
        if (!z4) {
            if (s9()) {
                if (iV9 == 189 || iV9 == 217 || iV9 == 207 || iV9 == 208 || iV9 == 212 || iV9 == 213) {
                    V3.c1 c1VarA = V3.c1.a();
                    if (c1VarA != null && iV9 == 208) {
                        c1VarA.setAlertAnim(false);
                        c1VarA.alertAiDetectTipHint(8, R.string.fl3, -1L);
                    }
                    n(211);
                    return;
                }
                return;
            }
            return;
        }
        Z.a.g().y(filmItem);
        if (filmItem != null) {
            String str = filmItem.f15870id;
            str.getClass();
            switch (str) {
                case "video_a":
                    n(189);
                    return;
                case "video_b":
                    n(MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD);
                    return;
                case "video_c":
                    W1.c.f9761a = FenShenCam.Mode.TIMEFREEZE;
                    V3.B.impl().ifPresent(new C0680f(9));
                    return;
                case "video_d":
                    n(208);
                    return;
                case "video_e":
                    ((com.android.camera.data.observeable.a) Z.a.d().a(com.android.camera.data.observeable.a.class)).getClass();
                    throw null;
                case "video_f":
                    ((com.android.camera.data.observeable.b) Z.a.d().a(com.android.camera.data.observeable.b.class)).getClass();
                    throw null;
                default:
                    return;
            }
        }
    }

    @Override // V3.B
    public final void c9() {
        if (s9()) {
            int iV9 = v9();
            if (iV9 == 183 || iV9 == 190) {
                if (Z3.a.j()) {
                    a4.d.impl().ifPresent(new Zc.c(28));
                }
            } else if (iV9 == 219) {
                V3.s1 s1VarA = V3.s1.a();
                if (s1VarA != null) {
                    s1VarA.F8(false);
                }
            } else if (iV9 == 229) {
                V3.n1.impl().ifPresent(new A.G(5));
            }
            V3.c1 c1VarA = V3.c1.a();
            if (c1VarA != null) {
                c1VarA.alertUpdateValue(0, 0, null);
            }
        }
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isSupportedVideoLogFormat", type = 2)
    public final void cc() {
        if (s9()) {
            LogU.i("ConfigChangeImpl", "showLogLut");
            InterfaceC1065d0.impl().ifPresent(new C0668c(10));
        }
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isRemoteOnlineSupported", type = 0)
    public final void ce() {
        V3.c1 c1VarA = V3.c1.a();
        if (c1VarA == null) {
            return;
        }
        c1VarA.alertCastVideoHint(0, R.string.guu);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d1() {
        String str;
        InterfaceC1105y interfaceC1105yA = InterfaceC1105y.a();
        if (interfaceC1105yA != null) {
            interfaceC1105yA.onCloneGuideClicked();
        }
        if (s9()) {
            LogU.i("ConfigChangeImpl", "configCloneUseGuide");
            int iV9 = v9();
            if (iV9 != 185) {
                str = "value_m_film_user_guide";
                if (iV9 == 189) {
                    InterfaceC1065d0.impl().ifPresent(new C0742y(5));
                } else if (iV9 == 207) {
                    InterfaceC1065d0.impl().ifPresent(new C0680f(7));
                } else if (iV9 != 213) {
                    str = null;
                } else {
                    InterfaceC1065d0.impl().ifPresent(new C0622s1(7));
                }
            } else {
                InterfaceC1065d0.impl().ifPresent(new C0727t(6));
                if (W1.c.f9761a == FenShenCam.Mode.PHOTO) {
                    str = "value_clone_click_photo_guide";
                } else if (W1.c.f9761a == FenShenCam.Mode.VIDEO) {
                    str = "value_clone_click_video_guide";
                } else if (W1.c.f9761a == FenShenCam.Mode.MCOPY) {
                    str = "value_clone_click_freeze_frame_guide";
                }
            }
            G4.a.f("attr_user_guide", str, "click", "none");
        }
    }

    @Override // V3.B
    public final void dg() {
        ActivityBase activityBase = this.f565a;
        if (activityBase != null) {
            MiuiWidgetUtil.setWidgetIntentInfo(activityBase.getIntent());
        }
    }

    @Override // V3.B
    public final void di() {
        V3.e1 e1VarA;
        V3.c1 c1VarA;
        Optional<com.android.camera.module.J> optionalH8 = h8();
        if (s9()) {
            int moduleIndex = optionalH8.get().getModuleIndex();
            if (moduleIndex == 162 || moduleIndex == 169 || moduleIndex == 180 || moduleIndex == 164) {
                int iH0 = C0998h.h0(F3.f.T().P());
                if ((!(((iH0 & 2) == 0 && (com.android.camera.data.data.h.t0() || com.android.camera.data.data.h.u0())) ? com.android.camera.data.data.j.e0(moduleIndex) : false) && !com.android.camera.data.data.m.o(moduleIndex, iH0)) || (e1VarA = V3.e1.a()) == null || e1VarA.isExtraMenuShowing() || (c1VarA = V3.c1.a()) == null || !Z.a.f().g("pref_camcorder_tip_4khdr10p_max_video_duration_shown", true)) {
                    return;
                }
                A.P.i("pref_camcorder_tip_4khdr10p_max_video_duration_shown", false);
                c1VarA.alertRecommendDescTip("4khdr10p_desc", 0, this.f565a.getString(R.string.f4t, new Object[]{6}));
            }
        }
    }

    @Override // V3.B
    public final boolean ed() {
        Optional<com.android.camera.module.J> optionalH8 = h8();
        if (!s9() || !optionalH8.isPresent()) {
            return false;
        }
        int moduleIndex = optionalH8.get().getModuleIndex();
        b0.W0 w0A = Z.a.a();
        return ((C1289b0) w0A.v(C1289b0.class)).isModified(moduleIndex) || ((C1284B) w0A.v(C1284B.class)).isModified(moduleIndex) || ((C1309l0) w0A.v(C1309l0.class)).isModified(moduleIndex) || ((C1305j0) Z.a.a().v(C1305j0.class)).isModified(moduleIndex) || ((b0.B0) w0A.v(b0.B0.class)).isModified(moduleIndex) || ((b0.Q) w0A.v(b0.Q.class)).isModified(moduleIndex) || ((b0.S) w0A.v(b0.S.class)).isModified(moduleIndex);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00aa  */
    @Override // V3.B
    @JacocoForceIgnore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f0(int i10) {
        String str;
        if (!m9()) {
            Log.w("ConfigChangeImpl", "onThermalNotification isAlive false", new Object[0]);
            return true;
        }
        Optional<com.android.camera.module.J> optionalH8 = h8();
        if (!s9()) {
            Log.w("ConfigChangeImpl", "onThermalNotification current module is null", new Object[0]);
            return true;
        }
        com.android.camera.module.J j10 = optionalH8.get();
        if (!j10.getCameraManager().i0() || j10.isSelectingCapturedResult()) {
            Log.w("ConfigChangeImpl", "onThermalNotification current module has not ready", new Object[0]);
            return true;
        }
        j10.getCameraManager().J0(i10);
        ThermalDetector thermalDetector = ThermalDetector.b.f12739a;
        if (thermalDetector.f12734c == 1) {
            Log.w("ConfigChangeImpl", "thermalConstrained", new Object[0]);
            j10.thermalConstrained();
        }
        b0.D d = (b0.D) Z.a.a().v(b0.D.class);
        if (d.isEmpty() || !d.b) {
            Log.w("ConfigChangeImpl", "onThermalNotification don't support hardware flash", new Object[0]);
            return false;
        }
        j10.getUserEventMgr().updatePreferenceInWorkThread(66);
        if (com.android.camera.data.data.h.t1(thermalDetector.f12734c)) {
            Log.w("ConfigChangeImpl", "thermalCloseFlash", new Object[0]);
            String componentValue = d.getComponentValue(j10.getModuleIndex());
            if (Z.a.f().K()) {
                boolean z4 = C3593b.f29847h;
                C3593b.C0436b.f29857a.s0();
            }
            str = !SessionDescription.SUPPORTED_SDP_VERSION.equals(componentValue) ? SessionDescription.SUPPORTED_SDP_VERSION : "";
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        int moduleIndex = j10.getModuleIndex();
        Log.d("ModuleUtil", "updateFlashModeAndRefreshUI flashMode = ".concat(str), new Object[0]);
        if (!TextUtils.isEmpty(str)) {
            com.android.camera.data.data.j.q0(moduleIndex, str);
        }
        boolean z7 = (!((b0.D) Z.a.a().v(b0.D.class)).e && SessionDescription.SUPPORTED_SDP_VERSION.equals(str)) || "104".equals(str);
        if (i10 != 1 && z7) {
            if (Z.a.f().K()) {
                b4.c(Global.getContext(), R.string.fay, false);
            } else {
                b4.c(Global.getContext(), C3594c.f29859c ? R.string.g2l : R.string.far, false);
            }
        }
        if (!j10.isDoingAction() || SessionDescription.SUPPORTED_SDP_VERSION.equals(str) || "104".equals(str)) {
            j10.getUserEventMgr().updatePreferenceInWorkThread(10);
        } else {
            j10.getUserEventMgr().updatePreferenceTrampoline(10);
        }
        Bg.l.u(CameraSchedulers.sMainThreadScheduler, new A.I0(6));
        return false;
    }

    @Override // V3.B
    public final void f2() {
        int moduleIndex;
        V3.c1 c1VarA;
        Optional<com.android.camera.module.J> optionalH8 = h8();
        if (s9() && (moduleIndex = optionalH8.get().getModuleIndex()) == 214 && (C0998h.h0(F3.f.T().P()) & 8) == 0 && moduleIndex == 214 && com.android.camera.data.data.m.i(null)) {
            String componentValue = ((C1297f0) Z.a.a().v(C1297f0.class)).getComponentValue(moduleIndex);
            if (TextUtils.isEmpty(componentValue) || !componentValue.startsWith("8,24") || (c1VarA = V3.c1.a()) == null || ((Boolean) V3.e1.impl().map(new C0593m1(0)).orElse(Boolean.FALSE)).booleanValue()) {
                return;
            }
            c1VarA.alertRecommendDescTip("super_night_video_4k_desc", 0, this.f565a.getString(R.string.f4u, new Object[]{5}));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0039  */
    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isSupportedPeakingMF", type = 0)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f8(int i10) {
        if (s9()) {
            int iV9 = v9();
            boolean zW = com.android.camera.data.data.o.W(iV9);
            if (1 == i10) {
                zW = !zW;
                if (iV9 == 164) {
                    Z.a.f().m("pref_camera_peak_video_key", zW);
                    G4.a.d(iV9 != 167 ? "M_manual_" : "M_proVideo_", "manual_focus_peak", Boolean.valueOf(zW));
                } else {
                    if (iV9 == 167) {
                        Z.a.f().m("pref_camera_peak_photo_key", zW);
                    } else if (iV9 == 180) {
                    }
                    G4.a.d(iV9 != 167 ? "M_manual_" : "M_proVideo_", "manual_focus_peak", Boolean.valueOf(zW));
                }
            }
            int iQ = C0535a3.q(com.android.camera.data.data.j.k());
            if (4 == iQ || 3 == iQ) {
                zW = false;
            }
            EffectController effectControllerQ = EffectController.q();
            effectControllerQ.f12940i = zW;
            effectControllerQ.E(4);
            LogU.i("ConfigChangeImpl", "configFocusPeakSwitch: switchOn = " + zW + " finalSwitchOn = " + zW + " focusMode = " + iQ);
            h8().map(new U(0)).map(new V(0)).ifPresent(new C0685g0(zW, 0));
        }
    }

    @Override // V3.B
    public final void fb(String str) {
        Optional<com.android.camera.module.J> optionalH8 = h8();
        if (optionalH8.isPresent()) {
            com.android.camera.module.J j10 = optionalH8.get();
            C1411c c1411c = (C1411c) Z.a.a().v(C1411c.class);
            if (c1411c.isSupportMode(j10.getModuleIndex()) && c1411c.e) {
                boolean zEquals = str.equals(com.android.camera.data.data.c.VALUE_ON);
                if (zEquals) {
                    ((e0.j) Z.a.f().v(e0.j.class)).k(v9(), false);
                    ((C1302i) Z.a.a().v(C1302i.class)).toSwitch(v9(), false);
                }
                c1411c.n(zEquals);
                s(j10.getModuleIndex(), false);
            }
        }
    }

    @Override // V3.B
    public final void fc(String str, int... iArr) {
        int[] iArr2 = new int[iArr.length];
        this.b = iArr;
        for (int i10 = 0; i10 < iArr.length; i10++) {
            switch (iArr[i10]) {
                case 190:
                    Ld(true);
                    break;
                case 193:
                    Zc(str, true);
                    iArr2[i10] = 10;
                    break;
                case 194:
                    b0.F f10 = (b0.F) Z.a.a().v(b0.F.class);
                    if (!f10.getComponentValue(v9()).equals("off") || !f10.p(v9())) {
                        ud(true);
                    }
                    iArr2[i10] = 11;
                    break;
                case 196:
                    Ac(true);
                    iArr2[i10] = 2;
                    break;
                case 201:
                    sc(true);
                    iArr2[i10] = 36;
                    break;
                case 206:
                    v1(1, true);
                    iArr2[i10] = 49;
                    if (s9()) {
                        com.android.camera.module.J j10 = h8().get();
                        if (j10.getModuleIndex() == 163) {
                            CaptureModule captureModule = (CaptureModule) j10;
                            if (j10.getCameraManager() != null && j10.getCameraManager().r() != null) {
                                Surface surface = captureModule.getLiveShotManager().f4323j;
                                j10.getCameraManager().r().j1();
                            }
                            if (Looper.myLooper() == Looper.getMainLooper()) {
                                Bg.l.u(CameraSchedulers.sSDKScheduler, new F(captureModule, 1));
                            } else {
                                captureModule.getLiveShotManager().v(false);
                            }
                        }
                    }
                    break;
                case 212:
                    f0.d0 d0Var = (f0.d0) Z.a.i().v(f0.d0.class);
                    if (!d0Var.isEmpty() && !d0Var.f21810k0) {
                        d0Var.f21810k0 = true;
                    }
                    iArr2[i10] = 2;
                    break;
                case 227:
                    iArr2[i10] = 74;
                    break;
                case 237:
                    Td(true);
                    iArr2[i10] = 44;
                    break;
                case UnknownRecord.PHONETICPR_00EF /* 239 */:
                    wc(true);
                    iArr2[i10] = 13;
                    break;
                case 246:
                    e0.q qVarF = Z.a.f();
                    if (!((b0.N) Z.a.a().v(b0.N.class)).g(qVarF.B(qVarF.f21573r))) {
                        X3.e.impl().ifPresent(new D(this, 1));
                        ((C2304f) Z.a.i().v(C2304f.class)).setComponentValue(com.android.camera.module.L.f15593a, "pref_ambient_lighting_none");
                        com.android.camera.fragment.beauty.F.a(true);
                    }
                    iArr2[i10] = 99;
                    break;
                case 267:
                    Gd(true);
                    iArr2[i10] = 145;
                    break;
                case 2849:
                    iArr2[i10] = 149;
                    break;
                default:
                    throw new RuntimeException("unknown mutex element");
            }
        }
        h8().ifPresent(new A.H0(iArr2, 1));
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "supportAIWatermark", type = 0)
    public final void findBestWatermarkItem(int i10) {
        if (s9()) {
            h8().ifPresent(new I(i10, 0));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x004b  */
    @Override // V3.B
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g2(int i10) {
        b0.D d = (b0.D) Z.a.a().v(b0.D.class);
        d.E(i10);
        if (i10 == 167) {
            b0.W0 w0A = Z.a.a();
            b0.F0 f02 = (b0.F0) w0A.v(b0.F0.class);
            b0.A0 a02 = (b0.A0) w0A.v(b0.A0.class);
            f02.h(i10, f02.getComponentValue(i10));
            a02.o(i10, a02.getComponentValue(i10));
            if (f02.e && a02.e) {
                boolean z4 = C3593b.f29847h;
                if (!C3593b.C0436b.f29857a.e.h7()) {
                }
            } else {
                boolean z7 = C3593b.f29847h;
                if (C3593b.C0436b.f29857a.e.h7() || Long.parseLong(a02.getComponentValue(i10)) >= 166700000) {
                    String persistValue = d.getPersistValue(i10);
                    String str = SessionDescription.SUPPORTED_SDP_VERSION;
                    if (!SessionDescription.SUPPORTED_SDP_VERSION.equals(persistValue) && !ExifInterface.GPS_MEASUREMENT_2D.equals(persistValue)) {
                        if (!ExifInterface.GPS_MEASUREMENT_3D.equals(persistValue) && !IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(persistValue)) {
                            str = null;
                        }
                        if (str != null) {
                            d.setComponentValue(i10, str);
                        }
                    }
                }
            }
        }
        V3.e1.impl().ifPresent(new C0727t(3));
    }

    @Override // V3.B
    public final void g5(int i10) {
        boolean zE;
        if (i10 == 2) {
            zE = com.android.camera.data.data.o.E();
        } else if (i10 != 4) {
            zE = !com.android.camera.data.data.o.E();
            com.android.camera.data.data.o.w0(zE);
        } else {
            zE = false;
            com.android.camera.data.data.o.w0(false);
        }
        LogU.i("ConfigChangeImpl", "configCenterMarkSwitch: " + zE);
        if (s9()) {
            if (1 == i10) {
                V3.U.impl().ifPresent(new C0707m(String.valueOf(zE), 1));
                G4.a.f("center_mark", Boolean.valueOf(zE), null, "none");
            }
            V3.P0 p02 = (V3.P0) g.a.f8386a.c(V3.P0.class);
            if (p02 != null) {
                p02.s3();
            }
        }
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public final void gb() {
        if (s9()) {
            V3.e1 e1VarA = V3.e1.a();
            if (V3.c1.a() == null || e1VarA == null || !e1VarA.getTipsState("ai_aduio_new_desc")) {
                return;
            }
            Aa("ai_aduio_new_desc", false);
            com.android.camera.data.data.j.B(v9());
        }
    }

    @Override // V3.B
    public final void gi() {
        if (com.android.camera.data.data.o.E()) {
            g5(2);
        }
    }

    @JacocoIgnore(ignore = false, key = "supportAiEnhancedVideo", type = 2)
    public final void h0() {
        if (s9()) {
            int iV9 = v9();
            boolean zR = com.android.camera.data.data.v.r(iV9);
            StringBuilder sb2 = new StringBuilder("configAiEnhancedVideo: ");
            sb2.append(!zR);
            LogU.i("ConfigChangeImpl", sb2.toString());
            V3.e1 e1VarA = V3.e1.a();
            if (zR) {
                com.android.camera.data.data.v.k0(iV9, false);
                e1VarA.updateConfigItem(175);
                ac("attr_video_ai", false);
            } else {
                com.android.camera.data.data.v.k0(iV9, true);
                e1VarA.updateConfigItem(175);
                ac("attr_video_ai", true);
                S();
                tb();
                fa();
                com.android.camera.data.data.h.r1(0);
                com.android.camera.data.data.v.v0(iV9, false);
                com.android.camera.data.data.j.y0(iV9);
                com.android.camera.data.data.j.h0(iV9);
                na();
                T(iV9);
            }
            if (iV9 == 204) {
                Z.a.f().Y(162);
            }
            s(162, false);
            InterfaceC1086o.a().Bc();
        }
    }

    @Override // V3.B
    public final void h3() {
        InterfaceC1065d0.impl().ifPresent(new C0563g1(11));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r24v0, resolved type: A3.Q0 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0217 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x023b  */
    /* JADX WARN: Type inference failed for: r1v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v63 */
    /* JADX WARN: Type inference failed for: r1v86 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h7(int i10, String str, boolean z4) {
        V3.c1 c1Var;
        boolean z7;
        ?? r12;
        boolean z10;
        V3.c1 c1Var2;
        Object obj;
        byte b;
        byte b4;
        String str2;
        int i11 = 1;
        V3.c1 c1VarA = V3.c1.a();
        if (c1VarA == null || this.f565a == null || str == null) {
            return;
        }
        Optional<com.android.camera.module.J> optionalH8 = h8();
        if (s9() && optionalH8.get().getModuleState().w()) {
            int iV9 = v9();
            if (iV9 == 0) {
                Log.w("ConfigChangeImpl", "ignore configSwitchUltraPixel", new Object[0]);
                return;
            }
            V3.j1.impl().ifPresent(new C0579j2(iV9, i11));
            boolean zX = com.android.camera.data.data.j.X();
            C1293d0 c1293d0 = (C1293d0) Z.a.a().v(C1293d0.class);
            C0996g capabilities = optionalH8.get().getCameraManager().getCapabilities();
            boolean zN9 = n9();
            if (i10 != 1) {
                if (i10 == 3 && zX) {
                    LogU.i("ConfigChangeImpl", "configSwitchUltraPixel: MUTEX false");
                    int[] iArr = Z.a.i().f21951r;
                    this.b = iArr;
                    if (iArr != null) {
                        Ie("j");
                    } else {
                        Ld(false);
                    }
                    V3.e1.impl().ifPresent(new A.P0(5));
                    com.android.camera.data.data.j.B0();
                    f0.v0 v0Var = ((f0.u0) Z.a.i().v(f0.u0.class)).f21976a;
                    if ((v0Var == null ? 0 : v0Var.e) == 3) {
                        n(iV9);
                    } else {
                        this.f565a.jc(iV9);
                    }
                    c1VarA.alertSwitchTip("ultra_pixel", 8, c1293d0.b);
                }
                c1Var2 = c1VarA;
                z10 = zN9;
            } else {
                LogU.i("ConfigChangeImpl", "configSwitchUltraPixel: " + z4);
                V3.j1.impl().ifPresent(new A.H(6));
                if (com.android.camera.data.data.h.c1(iV9)) {
                    ((C1295e0) Z.a.a().v(C1295e0.class)).setComponentValue(iV9, com.android.camera.data.data.c.VALUE_OFF);
                    InterfaceC1086o interfaceC1086oA = InterfaceC1086o.a();
                    interfaceC1086oA.Bc();
                    interfaceC1086oA.Lg();
                }
                if (z4) {
                    switch (str.hashCode()) {
                        case -1881634979:
                            obj = "REARx1";
                            b = !str.equals(obj) ? (byte) -1 : (byte) 0;
                            break;
                        case -1881634978:
                            if (!str.equals("REARx2")) {
                                obj = "REARx1";
                            } else {
                                obj = "REARx1";
                                b = 1;
                            }
                            break;
                        case -1881634977:
                            if (!str.equals("REARx3")) {
                                obj = "REARx1";
                            } else {
                                b4 = 2;
                                b = b4;
                                obj = "REARx1";
                            }
                            break;
                        case -1881634976:
                        case -1881634974:
                        default:
                            obj = "REARx1";
                            break;
                        case -1881634975:
                            if (!str.equals("REARx5")) {
                                obj = "REARx1";
                            } else {
                                obj = "REARx1";
                                b = 3;
                            }
                            break;
                        case -1881634973:
                            if (!str.equals("REARx7")) {
                                obj = "REARx1";
                            } else {
                                b4 = 4;
                                b = b4;
                                obj = "REARx1";
                            }
                            break;
                    }
                    switch (b) {
                        case 0:
                        case 3:
                            c1Var = c1VarA;
                            int[] iArr2 = {190};
                            b0.V v2 = (b0.V) Z.a.a().v(b0.V.class);
                            Objects.requireNonNull(v2);
                            boolean zL = v2.l(iV9);
                            if (C0998h.h1(capabilities) || ((zL && C0998h.C3(capabilities)) || "REARx7".equals(str))) {
                                ((b0.V) Z.a.a().v(b0.V.class)).setComponentValue(160, "JPEG");
                            }
                            fc("j", iArr2);
                            if (iV9 == 175) {
                                String str3 = C1426a.f11683a;
                                switch (str.hashCode()) {
                                    case -1881634979:
                                        str2 = !str.equals(obj) ? null : "64MP";
                                        break;
                                    case -1881634978:
                                        if (str.equals("REARx2")) {
                                            str2 = "48MP";
                                            break;
                                        }
                                        break;
                                    case -1881634977:
                                        if (str.equals("REARx3")) {
                                            str2 = "108MP";
                                            break;
                                        }
                                        break;
                                    case -1881634975:
                                        if (str.equals("REARx5")) {
                                            str2 = "50MP";
                                            break;
                                        }
                                        break;
                                    case -1881634973:
                                        if (str.equals("REARx7")) {
                                            str2 = "200MP";
                                            break;
                                        }
                                        break;
                                }
                                if (str2 == null) {
                                    str2 = "off";
                                }
                                G4.a.e("attr_ultra_pixel", str2, "click", "top_bar");
                            }
                            break;
                        case 1:
                            c1Var = c1VarA;
                            int[] iArr3 = {194, 2849, UnknownRecord.PHONETICPR_00EF, 201, 206, 190};
                            b0.V v10 = (b0.V) Z.a.a().v(b0.V.class);
                            Objects.requireNonNull(v10);
                            boolean zL2 = v10.l(iV9);
                            if (C0998h.h1(capabilities) || (zL2 && C0998h.C3(capabilities))) {
                                ((b0.V) Z.a.a().v(b0.V.class)).setComponentValue(160, "JPEG");
                            }
                            fc("j", iArr3);
                            break;
                        case 2:
                            c1Var = c1VarA;
                            if (!C3593b.C0436b.f29857a.e.k3()) {
                                List<Integer> list = C1284B.e;
                                ((f0.L) Z.a.a().v(C1284B.class)).reset(iV9);
                            }
                            int[] iArr22 = {190};
                            b0.V v22 = (b0.V) Z.a.a().v(b0.V.class);
                            Objects.requireNonNull(v22);
                            boolean zL3 = v22.l(iV9);
                            if (C0998h.h1(capabilities)) {
                                ((b0.V) Z.a.a().v(b0.V.class)).setComponentValue(160, "JPEG");
                                fc("j", iArr22);
                                if (iV9 == 175) {
                                }
                            }
                            break;
                        case 4:
                            b0.V v11 = (b0.V) Z.a.a().v(b0.V.class);
                            if (v11 == null || v11.getComponentValue(iV9).equals("JPEG")) {
                                c1Var = c1VarA;
                            } else {
                                c1Var = c1VarA;
                                c1293d0.f11272c = Global.getContext().getString(R.string.g48);
                            }
                            if (!C3593b.C0436b.f29857a.e.k3()) {
                            }
                            int[] iArr222 = {190};
                            b0.V v222 = (b0.V) Z.a.a().v(b0.V.class);
                            Objects.requireNonNull(v222);
                            boolean zL32 = v222.l(iV9);
                            if (C0998h.h1(capabilities)) {
                            }
                            break;
                        default:
                            c1Var = c1VarA;
                            break;
                    }
                    Z.a.i().f21951r = this.b;
                    ((C1293d0) Z.a.a().v(C1293d0.class)).D(str);
                    U0(3);
                    C1311m0 c1311m0 = (C1311m0) Z.a.a().v(C1311m0.class);
                    if (iV9 == 167 && c1311m0.f21876n0) {
                        String str4 = c1311m0.getDefaultValue(iV9) + "";
                        c1311m0.setComponentValue(iV9, str4);
                        c1311m0.I(iV9, str4);
                    }
                    f0.T t10 = (f0.T) Z.a.i().v(f0.Y.class);
                    if (t10.isSwitchOn(iV9)) {
                        t10.h(iV9);
                    }
                    if (iV9 == 163) {
                        C3593b.C0436b.f29857a.z();
                    }
                    r12 = 0;
                } else {
                    c1Var = c1VarA;
                    int[] iArr4 = Z.a.i().f21951r;
                    this.b = iArr4;
                    if (iArr4 != null) {
                        Ie("j");
                        z7 = false;
                    } else {
                        z7 = false;
                        Ld(false);
                    }
                    com.android.camera.data.data.j.B0();
                    r12 = z7;
                }
                z10 = zN9;
                X3.e.impl().ifPresent(new C0697j0(z10, r12));
                V3.e1.impl().ifPresent(new C0668c(8));
                com.android.camera.data.data.v.a(iV9);
                s(iV9, r12);
                if (z4) {
                    Aa("ultra_pixel", true);
                    if (com.android.camera.data.data.j.y()) {
                        Aa("200m_pixel_mode_capture_desc", true);
                    }
                    c1Var2 = c1Var;
                } else {
                    c1Var2 = c1Var;
                    c1Var2.alertSwitchTip("ultra_pixel", 8, c1293d0.b);
                }
                if (iV9 == 167) {
                    StringBuilder sb2 = new StringBuilder(16);
                    sb2.append(String.valueOf(z4));
                    sb2.append(str);
                    G4.a.d("M_manual_", "supreme_pixel", sb2.toString());
                }
            }
            InterfaceC1086o interfaceC1086oA2 = InterfaceC1086o.a();
            X3.e.a();
            if (z4) {
                if (!"REARx2".equals(str) || interfaceC1086oA2 == null) {
                    return;
                }
                interfaceC1086oA2.q9();
                i8(interfaceC1086oA2);
                return;
            }
            if (interfaceC1086oA2 != null && !z10) {
                interfaceC1086oA2.W5();
            }
            if (z10) {
                return;
            }
            if (iV9 != 167) {
                a4.d.impl().ifPresent(new A.G(27));
            }
            c1Var2.clearZoomAlertStatus();
        }
    }

    public final Optional<com.android.camera.module.J> h8() {
        return Optional.ofNullable(this.f565a).map(new A.J(2));
    }

    public final void hb() {
        ActivityBase activityBase = this.f565a;
        if (activityBase == null || !s9()) {
            return;
        }
        LogU.i("ConfigChangeImpl", "config showSetting");
        activityBase.getIntent().removeExtra("android.intent.extras.CAMERA_FACING");
        activityBase.Z6();
    }

    @JacocoIgnore(ignore = false, key = "isSupportPresentationDisplay", type = 0)
    public final void i1() {
        V3.L0 l0A;
        Activity activity;
        if (s9()) {
            boolean zI = com.android.camera.data.data.j.I();
            boolean z4 = !zI;
            com.android.camera.data.data.j.o0(z4);
            V3.e1 e1VarA = V3.e1.a();
            if (e1VarA != null) {
                e1VarA.updateConfigItem(181);
            }
            G4.a.f("attr_espdisplay", Boolean.valueOf(z4), null, "none");
            boolean z7 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.f4() && (l0A = V3.L0.a()) != null) {
                if (zI) {
                    l0A.cancel();
                } else {
                    l0A.L5(1);
                }
                DualScreenManager dualScreenManagerA = DualScreenManager.e.a();
                if (C3299k.c()) {
                    Log.d("DualScreenManager", A.O.b("switchEspDisplay : ", z4), new Object[0]);
                    if (zI) {
                        WeakReference<Activity> weakReferenceB = u9.a.b();
                        if (weakReferenceB != null && (activity = weakReferenceB.get()) != null && (activity instanceof Camera) && DualScreenManager.d(activity) && DualScreenManager.e()) {
                            dualScreenManagerA.g(C2799d.a(), true);
                        }
                    } else {
                        DualScreenManager.j(C2799d.a(), true);
                    }
                }
            }
            h8().ifPresent(new C0668c(9));
            k8(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0075 A[PHI: r7
      0x0075: PHI (r7v3 boolean) = (r7v1 boolean), (r7v4 boolean), (r7v1 boolean), (r7v1 boolean) binds: [B:45:0x0080, B:39:0x0074, B:35:0x006a, B:31:0x0061] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // V3.B
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i7(int i10) {
        if (m9() && !((Boolean) h8().map(new C0669c0(i10, 0)).orElse(Boolean.FALSE)).booleanValue()) {
            int[] iArr = b0.Z0.f11251a;
            for (int i11 = 0; i11 < 3; i11++) {
                if (iArr[i11] == i10) {
                    f0.s0 s0VarI = Z.a.i();
                    boolean z4 = false;
                    int i12 = 176;
                    for (int i13 = 0; i13 < 3; i13++) {
                        int i14 = iArr[i13];
                        if (i14 != i10 && ((i10 != 209 || i14 != 229) && (i10 != 229 || i14 != 209))) {
                            if (i14 != 206) {
                                if (i14 == 209) {
                                    if (com.android.camera.data.data.j.X()) {
                                        z4 = true;
                                        i12 = i14;
                                    }
                                } else if (i14 != 229) {
                                    if (i14 != 254) {
                                        if (s0VarI.g(b0.Z0.b(i14), false)) {
                                            i12 = i14;
                                        }
                                    }
                                } else if (com.android.camera.data.data.o.K()) {
                                    if (i10 == 206) {
                                        i12 = 176;
                                    }
                                }
                            } else if (s2.p()) {
                                if (i10 != 209 && i10 != 229) {
                                }
                            }
                        }
                    }
                    if (!z4) {
                        if (i12 != 176) {
                            m(i12, 3);
                        }
                        m(i10, 1);
                        return;
                    } else {
                        m(i10, 1);
                        if (i12 != 176) {
                            m(i12, 3);
                            return;
                        }
                        return;
                    }
                }
            }
            m(i10, 1);
        }
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isSupportSpeechShutter", type = 0)
    public final void id() {
        V3.c1 c1VarA = V3.c1.a();
        if (c1VarA != null) {
            h8().ifPresent(new C0736w(c1VarA, 0));
        }
    }

    @Override // V3.B
    public final void jg() {
        Size videoSize;
        V3.c1 c1VarA;
        Optional<com.android.camera.module.J> optionalH8 = h8();
        if (s9()) {
            int moduleIndex = optionalH8.get().getModuleIndex();
            if ((moduleIndex != 162 && moduleIndex != 169 && moduleIndex != 180 && moduleIndex != 164) || Z3.a.h() || (videoSize = ((VideoModule) optionalH8.get()).getVideoSize()) == null || ((Boolean) V3.e1.impl().map(new C0593m1(0)).orElse(Boolean.FALSE)).booleanValue() || (c1VarA = V3.c1.a()) == null) {
                return;
            }
            boolean z4 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            if (c3593b.e.e5()) {
                int width = videoSize.getWidth();
                int height = videoSize.getHeight();
                int iH0 = C0998h.h0(F3.f.T().P());
                if (width < 7680 || height < 4320) {
                    if (com.android.camera.data.data.j.z(moduleIndex)) {
                        if (((iH0 & 32) == 0) && Z.a.f().g("pref_camcorder_tip_4k_120fps_max_video_duration_shown", true)) {
                            e0.q qVarF = Z.a.f();
                            qVarF.f();
                            qVarF.m("pref_camcorder_tip_4k_120fps_max_video_duration_shown", false);
                            qVarF.b();
                            c1VarA.alertRecommendDescTip("4k120fps_desc", 0, Global.getApplication().getString(R.string.f4t, new Object[]{6}));
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (!com.android.camera.data.data.o.X(moduleIndex) && !C0998h.i1()) {
                    c1VarA.alertVideoUltraClear(0, R.string.gwf);
                }
                if (((iH0 & 1) != 0 ? false : c3593b.e.K2()) && Z.a.f().g("pref_camcorder_tip_8k_max_video_duration_shown", true)) {
                    e0.q qVarF2 = Z.a.f();
                    qVarF2.f();
                    qVarF2.m("pref_camcorder_tip_8k_max_video_duration_shown", false);
                    qVarF2.b();
                    c1VarA.alertRecommendDescTip("8k_desc", 0, Global.getApplication().getString(R.string.f4s, new Object[]{6}));
                }
            }
        }
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isSupportFeatureLiveVVMode", type = 0)
    public final void k2(VVItem vVItem, boolean z4, boolean z7) {
        com.android.camera.data.observeable.d dVar = (com.android.camera.data.observeable.d) Z.a.d().a(com.android.camera.data.observeable.d.class);
        dVar.rollbackData();
        dVar.b = null;
        V1.A.i("configLiveVV ", "ConfigChangeImpl", z4);
        if (z4) {
            Y3.e eVar = (Y3.e) g.a.f8386a.c(Y3.e.class);
            if (eVar == null) {
                return;
            }
            eVar.hide();
            Z.a.g().y(vVItem);
            n(179);
            return;
        }
        if (z7) {
            InterfaceC1065d0.impl().ifPresent(new C0684g(11));
            V3.e1.impl().ifPresent(new C0727t(8));
        } else {
            Y3.g gVarA = Y3.g.a();
            if (gVarA != null) {
                gVarA.y();
            }
        }
        ActivityBase activityBase = this.f565a;
        if (activityBase != null && !activityBase.f11991m) {
            n(209);
        } else {
            Log.d("ConfigChangeImpl", "configLiveVV exit background", new Object[0]);
            Z.a.f().Y(209);
        }
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isSupportPresentationDisplay", type = 0)
    public final void k8(boolean z4) {
        com.android.camera.module.J jOrElse;
        V3.c1 c1VarA = V3.c1.a();
        if (c1VarA == null || this.f565a == null || (jOrElse = h8().orElse(null)) == null) {
            return;
        }
        boolean zI = com.android.camera.data.data.j.I();
        boolean z7 = false;
        if (z4) {
            int i10 = zI ? R.string.gt0 : R.string.gsz;
            ActivityBase activityBase = this.f565a;
            c1VarA.alertTopBarOperationTip("esp_display", 0, activityBase.getString(i10, new Object[]{activityBase.getString(C3299k.c() ? R.string.g6z : R.string.gsw)}));
        }
        boolean zBooleanValue = ((Boolean) V3.e1.impl().map(new C0593m1(0)).orElse(Boolean.FALSE)).booleanValue();
        if (((C1335z) Z.a.a().v(C1335z.class)).f11328a != 1) {
            c1VarA.alertESPFeatureTip(false);
            return;
        }
        if (!r9(jOrElse) && !zBooleanValue) {
            z7 = true;
        }
        c1VarA.alertESPFeatureTip(z7);
    }

    @Override // V3.B
    public final void l6(boolean z4, boolean z7) {
        Optional<com.android.camera.module.J> optionalH8 = h8();
        if (s9()) {
            int moduleIndex = optionalH8.get().getModuleIndex();
            if (moduleIndex == 162 || moduleIndex == 180 || moduleIndex == 164 || moduleIndex == 190 || moduleIndex == 227) {
                if (moduleIndex == 162) {
                    if (z7) {
                        V3.c1.impl().ifPresent(new A.r(10));
                    }
                    if (com.android.camera.data.data.h.g1()) {
                        C9(moduleIndex);
                        if (z4) {
                            Aa("video_beautify", true);
                        }
                    } else {
                        com.android.camera.data.data.o.B0(moduleIndex, true);
                    }
                    ((C1297f0) Z.a.a().v(C1297f0.class)).w(moduleIndex, Z.a.f().z(), Z.a.f().f21573r, F3.f.T().P());
                }
                ((Camera) this.f565a).ac(StartControl.create(moduleIndex).setViewConfigType((((f0.d0) Z.a.i().v(f0.d0.class)).f21817p || !z4) ? 3 : 2).setResetType(64).setNeedBlurAnimation(true));
            }
        }
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isSupportFilmMode", type = 0)
    public final void l8() {
        V3.c1 c1VarA = V3.c1.a();
        if (c1VarA == null || this.f565a == null) {
            return;
        }
        Optional<com.android.camera.module.J> optionalH8 = h8();
        if (s9()) {
            int moduleIndex = optionalH8.get().getModuleIndex();
            if (moduleIndex == 208 || moduleIndex == 212 || moduleIndex == 207) {
                if ((moduleIndex != 212 || ((com.android.camera.data.observeable.a) Z.a.d().a(com.android.camera.data.observeable.a.class)).getCurrentState() == 0) && !((Boolean) V3.e1.impl().map(new C0593m1(0)).orElse(Boolean.FALSE)).booleanValue()) {
                    c1VarA.setAlertAnim(false);
                    c1VarA.alertAiDetectTipHint(0, moduleIndex == 207 ? R.string.fky : R.string.fl3, -1L);
                }
            }
        }
    }

    @Override // V3.B
    public final void lh(List<com.android.camera.data.data.d> list, int i10, String str) {
        boolean z4;
        int i11 = 0;
        if (s9()) {
            int iV9 = v9();
            LogU.i("ConfigChangeImpl", "showOrHideShine");
            boolean zP0 = com.android.camera.data.data.h.p0(iV9, null);
            f0.d0 d0Var = (f0.d0) Z.a.i().v(f0.d0.class);
            d0Var.M(list, i10, str);
            if (iV9 != 162) {
                if (iV9 == 204) {
                    S();
                    z4 = true;
                }
                InterfaceC1065d0.impl().ifPresent(new C0617r1(3));
            }
            z4 = false;
            S3.j.impl().ifPresent(new C0587l0(4));
            String str2 = d0Var.e;
            if (!d0Var.f21817p || TextUtils.isEmpty(str2)) {
                boolean z7 = d0Var.f21806i0;
                Optional<com.android.camera.module.J> optionalH8 = h8();
                if (!optionalH8.isPresent()) {
                    return;
                }
                boolean zX2 = C0998h.X2(optionalH8.get().getCameraManager().getCapabilities());
                Aa("video_beautify", true);
                if (!z7 && zX2) {
                    if (zP0) {
                        z4 = true;
                    } else {
                        C9(iV9);
                    }
                }
                if (!z7 && zX2) {
                    boolean z10 = C3593b.f29847h;
                    C3593b.C0436b.f29857a.C();
                    com.android.camera.data.data.j.A0(162, !zP0);
                    com.android.camera.fragment.beauty.F.b(true);
                    if (z4) {
                        na();
                        h8().ifPresent(new P(this, i11));
                        InterfaceC1092r0 interfaceC1092r0A = InterfaceC1092r0.a();
                        if (interfaceC1092r0A != null) {
                            interfaceC1092r0A.E();
                        }
                        com.android.camera.fragment.beauty.F.b(false);
                        com.android.camera.fragment.beauty.F.c(false);
                    }
                    if (!z4 || iV9 == 162) {
                        l6(true, false);
                    } else {
                        n(162);
                    }
                }
            }
            InterfaceC1065d0.impl().ifPresent(new C0617r1(3));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x020a  */
    @SuppressLint({"SwitchIntDef"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(int i10, int i11) {
        V3.c1 c1VarA;
        V3.e1 e1VarA;
        V3.e1 e1VarA2;
        boolean z4;
        CamLayoutManagerImpl camLayoutManagerImpl;
        com.android.camera.module.J jOrElse;
        int i12 = 10;
        k3.l lVar = k3.l.f23221j;
        String str = com.android.camera.data.data.c.VALUE_ON;
        int i13 = 7;
        int i14 = 0;
        int i15 = 1;
        switch (i10) {
            case 145:
                Lf(true);
                break;
            case 146:
                Pa();
                break;
            case 147:
                v2();
                break;
            case 150:
                U7();
                break;
            case 151:
                V2();
                break;
            case 161:
                x5(0);
                break;
            case 162:
                x2();
                break;
            case 163:
                Db();
                break;
            case 164:
                h8().ifPresent(new C0739x(this, i14));
                break;
            case 166:
                L2();
                break;
            case 167:
                v4();
                break;
            case 168:
                Z6();
                break;
            case 169:
                L4();
                break;
            case 170:
                U0(i11);
                break;
            case 172:
                G3();
                break;
            case 175:
                h0();
                break;
            case 178:
            case 2848:
                pf();
                break;
            case 179:
                d1();
                break;
            case 180:
                if (s9()) {
                    LogU.i("ConfigChangeImpl", "showOrHideManualPictureStyle");
                    InterfaceC1065d0.impl().ifPresent(new C0684g(i13));
                    break;
                }
                break;
            case 181:
                i1();
                break;
            case 182:
                Z();
                break;
            case 183:
                g5(i11);
                break;
            case 186:
                h8().ifPresent(new C0668c(6));
                break;
            case 189:
                W3();
                h8().ifPresent(new C0684g(9));
                break;
            case 191:
                n3();
                break;
            case 194:
                H4();
                break;
            case 195:
                T4(i11);
                break;
            case 196:
            case 212:
            case UnknownRecord.PHONETICPR_00EF /* 239 */:
                InterfaceC1065d0.impl().ifPresent(new A.E(7));
                f0.d0 d0Var = (f0.d0) Z.a.i().v(f0.d0.class);
                lh(d0Var.f21814m0, d0Var.f21807j, d0Var.f21795c);
                break;
            case 199:
                f8(i11);
                break;
            case 200:
                G6(i11);
                break;
            case 201:
                x0(i11);
                break;
            case MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR /* 205 */:
                Q5(i11);
                break;
            case 206:
                Hf(i11);
                break;
            case MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD /* 207 */:
                E6(i11);
                break;
            case 209:
                Z5(i11);
                break;
            case 211:
                if (s9()) {
                    int iV9 = v9();
                    boolean zH0 = com.android.camera.data.data.v.h0(iV9);
                    StringBuilder sb2 = new StringBuilder("configVideoPrompter: ");
                    boolean z7 = !zH0;
                    sb2.append(z7);
                    LogU.i("ConfigChangeImpl", sb2.toString());
                    G4.a.a("video_prompter", null, Boolean.valueOf(z7));
                    com.android.camera.data.data.v.x0(iV9, z7);
                    V3.e1.impl().ifPresent(new C0534a2(i13));
                    if (!zH0) {
                        com.android.camera.data.data.o.O(iV9);
                        V3.j1.impl().ifPresent(new A.E(8));
                    }
                    InterfaceC1065d0.impl().ifPresent(new C0696j(zH0, i15));
                    if (!zH0 && com.android.camera.data.data.j.S() && iV9 == 172) {
                        com.android.camera.data.data.j.x0(false);
                        Z.a.f().Y(162);
                        s(162, false);
                        break;
                    }
                }
                break;
            case 215:
                b4();
                break;
            case 217:
                a1();
                break;
            case 218:
                if (s9() && (c1VarA = V3.c1.a()) != null && (e1VarA = V3.e1.a()) != null) {
                    Aa("super_eis", true);
                    int iV92 = v9();
                    boolean zP = com.android.camera.data.data.v.P(iV92);
                    StringBuilder sb3 = new StringBuilder("configSuperEIS: ");
                    boolean z10 = !zP;
                    sb3.append(z10);
                    LogU.i("ConfigChangeImpl", sb3.toString());
                    com.android.camera.data.data.v.j0();
                    if (zP) {
                        com.android.camera.data.data.v.v0(iV92, false);
                        e1VarA.updateConfigItem(218);
                        com.android.camera.data.data.o.B0(iV92, true);
                    } else {
                        com.android.camera.data.data.v.v0(iV92, true);
                        e1VarA.updateConfigItem(218);
                        com.android.camera.data.data.o.B0(iV92, false);
                        if (com.android.camera.data.data.v.C(iV92)) {
                            com.android.camera.data.data.v.o0(iV92, false);
                        }
                        S();
                        tb();
                        fa();
                        na();
                        com.android.camera.data.data.h.r1(0);
                        f0.T t10 = (f0.T) Z.a.i().v(f0.Y.class);
                        if (t10.isSwitchOn(iV92)) {
                            t10.h(iV92);
                        }
                        com.android.camera.data.data.v.k0(iV92, false);
                        T(iV92);
                        if (com.android.camera.data.data.v.x(iV92)) {
                            b0.U u10 = (b0.U) Z.a.a().v(b0.U.class);
                            com.android.camera.data.data.v.m0(iV92, false);
                            u10.setComponentValue(iV92, u10.j(iV92));
                        }
                        com.android.camera.data.data.v.w0(false);
                        com.android.camera.data.data.j.p0(false);
                        com.android.camera.data.data.j.x0(false);
                        C3593b.C0436b.f29857a.Q();
                    }
                    G4.a.e("attr_super_eis_pro", Boolean.valueOf(z10), "click", "panel_menu");
                    if (iV92 == 204 || iV92 == 162) {
                        Z.a.f().Y(162);
                    } else {
                        com.android.camera.data.data.o.O(iV92);
                        com.android.camera.data.data.o.R(iV92);
                    }
                    s(162, false);
                    InterfaceC1086o interfaceC1086oA = InterfaceC1086o.a();
                    if (zP) {
                        c1VarA.alertSwitchTip("super_eis", 8, R.string.gof);
                    }
                    interfaceC1086oA.Bc();
                }
                break;
            case 220:
                if (s9() && (e1VarA2 = V3.e1.a()) != null) {
                    int iV93 = v9();
                    boolean zO = com.android.camera.data.data.v.O(iV93);
                    StringBuilder sb4 = new StringBuilder("configVideoSubtitle: ");
                    boolean z11 = !zO;
                    sb4.append(z11);
                    LogU.i("ConfigChangeImpl", sb4.toString());
                    Ib.i iVar = new Ib.i();
                    iVar.f3746a = "key_common";
                    Ib.g gVar = new Ib.g();
                    gVar.f3742a = new LinkedHashMap();
                    gVar.b = new LinkedHashMap();
                    gVar.e = new LinkedHashMap();
                    iVar.b = gVar;
                    iVar.c(Eg.V.c(z11), "attr_video_subtitle");
                    iVar.b(new A4.a(i15));
                    iVar.d();
                    if (zO) {
                        com.android.camera.data.data.v.u0(iV93, false);
                        e1VarA2.updateConfigItem(220);
                    } else {
                        com.android.camera.data.data.v.u0(iV93, true);
                        e1VarA2.updateConfigItem(220);
                        if (iV93 != 214) {
                            com.android.camera.data.data.j.h0(iV93);
                            com.android.camera.data.data.j.y0(162);
                            S();
                            T(iV93);
                        }
                    }
                    if (iV93 == 204) {
                        Z.a.f().Y(162);
                    }
                    e0.q qVarF = Z.a.f();
                    s(qVarF.B(qVarF.f21573r), false);
                    InterfaceC1086o interfaceC1086oA2 = InterfaceC1086o.a();
                    if (com.android.camera.data.data.v.O(iV93)) {
                        V3.X0.impl().ifPresent(new C0563g1(6));
                    }
                    interfaceC1086oA2.Bc();
                }
                break;
            case 223:
                e0.q qVarF2 = Z.a.f();
                qVarF2.f();
                if (!com.android.camera.data.data.h.L0()) {
                    D5.b.a().getClass();
                    if (!D5.b.b() && !qVarF2.g("pref_time_watermark_last_key", false) && !qVarF2.g("pref_dualcamera_watermark_last_key", false) && qVarF2.l("pref_camera_watermark_type_last_key", "").isEmpty()) {
                        qVarF2.m("pref_cv_watermark_key", false);
                        qVarF2.m("pref_cv_watermark_time", true);
                        qVarF2.m("pref_cv_watermark_location", true);
                    }
                }
                boolean zY0 = com.android.camera.data.data.h.Y0();
                boolean z12 = true ^ zY0;
                if (!zY0 || qVarF2.g("pref_dualcamera_watermark_key", false)) {
                    qVarF2.q("pref_camera_watermark_type_key", "watermark_regular");
                    qVarF2.q("pref_camera_watermark_type_last_key", "watermark_regular");
                } else {
                    Log.d("ConfigChangeImpl", "configWatermarkSwitch: KEY_TIME_WATERMARK and KEY_DEVICE_WATERMARK is all turned off", new Object[0]);
                    qVarF2.q("pref_camera_watermark_type_key", "watermark_off");
                    qVarF2.q("pref_camera_watermark_type_last_key", "watermark_off");
                }
                qVarF2.m("pref_time_watermark_key", z12);
                qVarF2.m("pref_time_watermark_last_key", z12);
                qVarF2.m("pref_cv_watermark_key", false);
                qVarF2.b();
                Log.d("ConfigChangeImpl", "configWatermarkSwitch: KEY_WATERMARK_TYPE: " + qVarF2.l("pref_camera_watermark_type_key", "") + " KEY_WATERMARK_LAST_TYPE: " + qVarF2.l("pref_camera_watermark_type_last_key", "") + " KEY_TIME_WATERMARK: " + qVarF2.g("pref_time_watermark_key", false) + " KEY_DEVICE_WATERMARK: " + qVarF2.g("pref_dualcamera_watermark_key", false) + " KEY_TIME_WATERMARK_LAST: " + qVarF2.g("pref_time_watermark_last_key", false) + " KEY_DEVICE_WATERMARK_LAST: " + qVarF2.g("pref_dualcamera_watermark_last_key", false), new Object[0]);
                break;
            case 224:
                hb();
                break;
            case 227:
                if (s9()) {
                    int iV94 = v9();
                    C2319v c2319v = (C2319v) Z.a.i().v(C2319v.class);
                    if (iV94 != 163) {
                        c2319v.getClass();
                        z4 = false;
                    } else {
                        z4 = c2319v.f21977a;
                    }
                    StringBuilder sb5 = new StringBuilder("configColorEnhance: ");
                    sb5.append(!z4);
                    LogU.i("ConfigChangeImpl", sb5.toString());
                    V3.c1 c1VarA2 = V3.c1.a();
                    if (i11 == 1) {
                        if (z4) {
                            c2319v.f21977a = false;
                            c2319v.b = false;
                            c1VarA2.alertProColourHint(8, R.string.gkc);
                            Ib.i iVar2 = new Ib.i();
                            iVar2.f3746a = "pro_color";
                            Ib.g gVar2 = new Ib.g();
                            gVar2.f3742a = new LinkedHashMap();
                            gVar2.b = new LinkedHashMap();
                            gVar2.e = new LinkedHashMap();
                            iVar2.b = gVar2;
                            iVar2.c("value_pro_color_close", "attr_operate_state");
                            iVar2.d();
                        } else {
                            c2319v.f21977a = true;
                            c2319v.b = true;
                            c1VarA2.alertProColourHint(0, R.string.gkc);
                            Ib.i iVar3 = new Ib.i();
                            iVar3.f3746a = "pro_color";
                            Ib.g gVar3 = new Ib.g();
                            gVar3.f3742a = new LinkedHashMap();
                            gVar3.b = new LinkedHashMap();
                            gVar3.e = new LinkedHashMap();
                            iVar3.b = gVar3;
                            iVar3.c("value_pro_color_open", "attr_operate_state");
                            iVar3.d();
                        }
                    }
                    V3.e1.impl().ifPresent(new A.E(5));
                    h8().get().getUserEventMgr().updatePreferenceInWorkThread(74);
                    break;
                }
                break;
            case 228:
                L6(i11);
                break;
            case 229:
                S6(i11);
                break;
            case UnknownRecord.BITMAP_00E9 /* 233 */:
                if (this.f565a != null) {
                    com.android.camera.data.data.s.f(!Z.a.g().f20613p);
                    this.f565a.Si().f18264g.g(k3.l.f23222k);
                }
                G4.a.e("split_screen_exchange", C3290b.V() ? "down" : com.xiaomi.onetrack.h.d.a.f20301j, "click", "none");
                break;
            case 234:
                ActivityBase activityBase = this.f565a;
                if (activityBase != null && (camLayoutManagerImpl = activityBase.Si().f18264g) != null) {
                    Z.a.g().f20610m = !Z.a.g().f20610m;
                    camLayoutManagerImpl.g(lVar);
                    break;
                }
                break;
            case 235:
                g.a.f8386a.d(V3.r.class).ifPresent(new C0727t(4));
                break;
            case 236:
                if (this.f565a != null) {
                    Z.a.g().f20612o = !Z.a.g().f20612o;
                    this.f565a.Si().f18264g.g(k3.l.f23215a);
                }
                break;
            case 237:
                h8().ifPresent(new C0720q0(this, i11, i14));
                break;
            case 238:
                if (this.f565a != null && C3290b.P()) {
                    Z.a.g().f20611n = !Z.a.g().f20611n;
                    this.f565a.Si().f18264g.g(lVar);
                    G4.a.e("watch_shot_exchange", "notebook", "click", "none");
                    break;
                }
                break;
            case PsExtractor.VIDEO_STREAM_MASK /* 240 */:
                if (s9()) {
                    boolean zWb = InterfaceC1065d0.impl().get().Wb(7, 208);
                    V1.A.i("showOrHideStreetFocus: ", "ConfigChangeImpl", !zWb);
                    if (!zWb) {
                        InterfaceC1065d0.impl().ifPresent(new A.G(8));
                        V3.j1.impl().filter(new C3.C(3)).ifPresent(new A.H(4));
                        W3.a.impl().ifPresent(new A.G(i13));
                        G4.a.e("attr_focus_distance", "enter", "click", "icon");
                    } else {
                        InterfaceC1065d0.impl().ifPresent(new C0668c(5));
                    }
                    break;
                }
                break;
            case 241:
                if (s9()) {
                    boolean zWb2 = InterfaceC1065d0.impl().get().Wb(7, -2);
                    V1.A.i("showOrHideStreetWorkspace: ", "ConfigChangeImpl", !zWb2);
                    if (!zWb2) {
                        G4.a.c(225, "attr_custom_street", "none");
                        InterfaceC1065d0.impl().ifPresent(new C0680f(5));
                        if (v9() == 225) {
                            V3.j1.impl().filter(new C3.C(3)).ifPresent(new C0563g1(i13));
                            InterfaceC1086o interfaceC1086oA3 = InterfaceC1086o.a();
                            if (interfaceC1086oA3 != null) {
                                interfaceC1086oA3.q9();
                                interfaceC1086oA3.Lg();
                            }
                        }
                        W3.a.impl().ifPresent(new A.G(i13));
                        ((f0.p0) Z.a.i().v(f0.p0.class)).b = 32;
                    } else {
                        InterfaceC1065d0.impl().ifPresent(new A.P0(4));
                        InterfaceC1086o.impl().ifPresent(new A.A(8));
                    }
                    break;
                }
                break;
            case 249:
                d0.d dVar = (d0.d) Z.a.g().v(d0.d.class);
                e0.q qVarF3 = Z.a.f();
                int iB = qVarF3.B(qVarF3.f21573r);
                boolean zEquals = dVar.getComponentValue(iB).equals(com.android.camera.data.data.c.VALUE_ON);
                boolean z13 = !zEquals;
                Z.a.i().m("pref_camera_timer_burst", z13);
                h8().ifPresent(new C0722r0(zEquals, 0));
                if (zEquals) {
                    str = com.android.camera.data.data.c.VALUE_OFF;
                }
                dVar.setComponentValue(iB, str);
                G4.a.f("attr_timer_burst", Boolean.valueOf(z13), null, "none");
                if (iB == 163) {
                    h8().ifPresent(new C0617r1(8));
                }
                V3.j1.impl().ifPresent(new C0587l0(25));
                V3.j1.impl().ifPresent(new C0725s0(z13, 0));
                V3.j1.impl().ifPresent(new C0676e(z13, i15));
                V3.e1.impl().ifPresent(new C0622s1(8));
                break;
            case 251:
                if (m9() && s9()) {
                    com.android.camera.module.J j10 = h8().get();
                    if (j10.getCameraManager().i0()) {
                        int moduleIndex = j10.getModuleIndex();
                        boolean z14 = !com.android.camera.data.data.v.x(moduleIndex);
                        LogU.i("ConfigChangeImpl", "configCinematicAspectRatio: " + z14);
                        com.android.camera.data.data.v.m0(moduleIndex, z14);
                        if (moduleIndex == 171 || moduleIndex == 163 || moduleIndex == 173) {
                            G4.a.f("attr_picture_ration_movie", Boolean.valueOf(z14), null, "none");
                            P4(null, true);
                        } else {
                            G4.a.f("attr_video_ratio_movie", Boolean.valueOf(z14), null, "none");
                            com.android.camera.data.data.v.v0(moduleIndex, false);
                            boolean z15 = C3593b.f29847h;
                            if (!C3593b.C0436b.f29857a.e.L5()) {
                                com.android.camera.data.data.j.y0(moduleIndex);
                            }
                            com.android.camera.data.data.j.h0(moduleIndex);
                            s(moduleIndex, false);
                        }
                        break;
                    }
                }
                break;
            case 252:
                if (s9() && com.android.camera.data.data.o.C0()) {
                    if (h8().isPresent()) {
                        boolean zL = com.android.camera.data.data.o.L();
                        if (!zL) {
                            Aa("hand_gesture_desc", true);
                        }
                        boolean z16 = !zL;
                        e0.q qVarF4 = Z.a.f();
                        ((e0.d) Z.a.f().v(e0.d.class)).toSwitch(qVarF4.B(qVarF4.f21573r), z16);
                        ((e0.d) Z.a.f().v(e0.d.class)).b = z16;
                        G4.a.e("attr_palm_shutter", Boolean.valueOf(z16), "click", "none");
                        h8().ifPresent(new O(zL, i14));
                        LogU.i("ConfigChangeImpl", "configSwitchHandGesture: " + z16);
                    }
                    V3.e1.impl().ifPresent(new A.G0(3));
                    break;
                }
                break;
            case 254:
                boolean zB = Z.a.i().B();
                Z.a.i().F(!zB);
                V3.e1.impl().ifPresent(new C0617r1(i15));
                h7(1, zB ? "REARx5" : "REARx7", true);
                break;
            case 255:
                Optional<com.android.camera.module.J> optionalH8 = h8();
                if (!optionalH8.isPresent() || !optionalH8.get().getModuleState().w() || v9() == 0) {
                    Log.w("ConfigChangeImpl", "ignore configMacroMode", new Object[0]);
                    break;
                } else {
                    boolean zA0 = com.android.camera.data.data.h.A0(v9());
                    StringBuilder sb6 = new StringBuilder("configMacroMode: ");
                    sb6.append(!zA0);
                    LogU.i("ConfigChangeImpl", sb6.toString());
                    V3.c1 c1VarA3 = V3.c1.a();
                    if (com.android.camera.data.data.v.F(v9())) {
                        com.android.camera.data.data.v.q0(v9());
                    }
                    com.android.camera.data.data.v.v0(v9(), false);
                    if (com.android.camera.data.data.v.C(v9())) {
                        com.android.camera.data.data.v.o0(v9(), false);
                    }
                    C0996g capabilities = h8().get().getCameraManager().getCapabilities();
                    if (com.android.camera.data.data.j.d0(v9(), capabilities)) {
                        ud(true);
                    }
                    if (!zA0 && (v9() == 162 || v9() == 169)) {
                        tb();
                        com.android.camera.data.data.h.r1(0);
                        fa();
                    }
                    int iV95 = v9();
                    h8();
                    if (iV95 == 162) {
                        boolean z17 = C3593b.f29847h;
                        C3593b.C0436b.f29857a.C();
                    }
                    com.android.camera.data.data.v.j0();
                    Aa("macro", true);
                    b0.W0 w0A = Z.a.a();
                    b0.F f10 = (b0.F) w0A.v(b0.F.class);
                    b0.D d = (b0.D) w0A.v(b0.D.class);
                    f0.T t11 = (f0.T) Z.a.i().v(f0.Y.class);
                    if (zA0) {
                        if (C0998h.V0(capabilities) && v9() != 162) {
                            this.b = Z.a.i().f21951r;
                            Ie("m");
                            if (d.C(v9(), f10.getComponentValue(v9()))) {
                                V3.e1.impl().ifPresent(new C0534a2(3));
                            }
                        }
                        t11.h(v9());
                    } else {
                        t11.setComponentValue(v9(), com.android.camera.data.data.c.VALUE_ON);
                        if (C0998h.V0(capabilities) && v9() != 162) {
                            fc("m", 194, 2849);
                            Z.a.i().f21951r = this.b;
                        }
                    }
                    V3.e1.impl().ifPresent(new A.F(9));
                    int iV96 = v9();
                    s(iV96, false);
                    if (C0998h.V0(capabilities) && iV96 == 163) {
                        d.C(iV96, f10.getComponentValue(iV96));
                    }
                    InterfaceC1086o interfaceC1086oA4 = InterfaceC1086o.a();
                    if (!zA0) {
                        if (interfaceC1086oA4 != null) {
                            interfaceC1086oA4.q9();
                            interfaceC1086oA4.Lg();
                        }
                        a4.d.impl().ifPresent(new A.F(29));
                        W3.a.impl().ifPresent(new A.G(i13));
                        break;
                    } else {
                        boolean zBooleanValue = ((Boolean) InterfaceC1065d0.impl().map(new C0598n1(i15)).orElse(Boolean.FALSE)).booleanValue();
                        V3.j1 j1VarA = V3.j1.a();
                        if (j1VarA != null && j1VarA.isShowing()) {
                            i14 = 1;
                        }
                        if (interfaceC1086oA4 != null && !zBooleanValue) {
                            interfaceC1086oA4.W5();
                        }
                        if (!zBooleanValue && i14 == 0) {
                            if (!com.android.camera.data.data.h.c1(v9())) {
                                if (v9() == 172) {
                                    C3593b.C0436b.f29857a.z0();
                                }
                                a4.d.impl().ifPresent(new A.G(27));
                            }
                            if (c1VarA3 != null) {
                                c1VarA3.clearZoomAlertStatus();
                            }
                            break;
                        }
                    }
                }
                break;
            case 258:
                F1(i11);
                break;
            case ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_B5G5R5T /* 260 */:
                if (s9()) {
                    int iV97 = v9();
                    boolean zX = com.android.camera.data.data.o.X(iV97);
                    StringBuilder sb7 = new StringBuilder("configVideoLogSwitch: ");
                    boolean z18 = true ^ zX;
                    sb7.append(z18);
                    LogU.i("ConfigChangeImpl", sb7.toString());
                    com.android.camera.data.data.o.z0(iV97, z18);
                    G4.a.d("M_proVideo_", "log", Boolean.valueOf(zX));
                    V3.e1.impl().ifPresent(new A.G0(5));
                    if (!zX && (jOrElse = h8().orElse(null)) != null) {
                        com.android.camera.data.data.v.a(iV97);
                        na();
                        com.android.camera.data.data.h.r1(0);
                        if (!C0998h.i3(jOrElse.getCameraManager().getCapabilities())) {
                            ((C1336z0) Z.a.a().v(C1336z0.class)).setComponentValue(iV97, "wide");
                        }
                        f0.T t12 = (f0.T) Z.a.i().v(f0.Y.class);
                        if (t12.isSwitchOn(iV97)) {
                            t12.h(iV97);
                        }
                        ((f0.n0) Z.a.i().v(f0.n0.class)).j(0);
                        com.android.camera.data.data.v.n0(Integer.parseInt("-1"));
                        boolean z19 = C3593b.f29847h;
                        C3593b.C0436b.f29857a.Q();
                        Cc(0.0f);
                    }
                    s(iV97, false);
                    break;
                }
                break;
            case ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_R5G5B5 /* 262 */:
                P5(i11);
                break;
            case 269:
                boolean zS = com.android.camera.data.data.j.S();
                boolean z20 = !zS;
                int iV98 = v9();
                Log.d("ConfigChangeImpl", A.O.b("configMenuSlowMotionVideo: targetValue=", z20), new Object[0]);
                com.android.camera.data.data.j.x0(z20);
                if (!zS) {
                    com.android.camera.data.data.v.w0(false);
                    com.android.camera.data.data.v.v0(iV98, false);
                    T(iV98);
                    tb();
                    com.android.camera.data.data.h.r1(0);
                    com.android.camera.data.data.v.x0(iV98, false);
                    com.android.camera.data.data.j.p0(false);
                    V3.e1.impl().ifPresent(new C0558f1(i12));
                    if (com.android.camera.data.data.v.x(iV98)) {
                        b0.U u11 = (b0.U) Z.a.a().v(b0.U.class);
                        com.android.camera.data.data.v.m0(iV98, false);
                        u11.setComponentValue(iV98, u11.j(iV98));
                    }
                }
                int i16 = !zS ? 172 : 162;
                Z.a.f().Y(i16);
                s(i16, false);
                Zb("slow_motion", z20);
                break;
            case 512:
                h8().ifPresent(new A.P0(i13));
                break;
            case 513:
                LogU.i("ConfigChangeImpl", "configMultiCamReselect: ");
                h8().ifPresent(new A.F(12));
                break;
            case 515:
                h8().ifPresent(new A.G(9));
                break;
            case ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB24_R6G6B6 /* 517 */:
                boolean z21 = !com.android.camera.data.data.v.K();
                LogU.i("ConfigChangeImpl", "configProVideoRecordingSimple " + z21);
                Z.a.i().m("pref_pro_video_recording_simple", z21);
                V3.c1.impl().ifPresent(new Y(z21, 0));
                InterfaceC1065d0.impl().ifPresent(new C0620s(z21, i15));
                G4.a.e("attr_disp", Boolean.valueOf(z21), "click", "none");
                break;
            case 518:
                int iV99 = v9();
                boolean zV = com.android.camera.data.data.o.V(iV99);
                boolean z22 = !zV;
                if (iV99 == 164) {
                    Z.a.f().m("pref_camera_pro_video_histogram_video_key", z22);
                } else if (iV99 == 167) {
                    Z.a.f().m("pref_camera_pro_video_histogram_photo_key", z22);
                } else if (iV99 == 180) {
                }
                V3.c1.impl().ifPresent(new C0558f1(8));
                h8().ifPresent(new W(zV, 1));
                G4.a.f("attr_histogram", Boolean.valueOf(z22), null, "none");
                break;
            case 519:
                boolean zT = com.android.camera.data.data.o.T();
                boolean z23 = !zT;
                Z.a.f().m("pref_audio_map_key", z23);
                V3.c1.impl().ifPresent(new A.F(13));
                Log.d("ConfigChangeImpl", "isAudioMapOn : " + zT, new Object[0]);
                G4.a.f("attr_audio_map", Boolean.valueOf(z23), null, "none");
                h8().ifPresent(new C0700k(zT, i15));
                break;
            case 520:
                T6(i11, false);
                break;
            case 523:
                h8().ifPresent(new C0558f1(11));
                break;
            case 524:
                h8().ifPresent(new C0742y(4));
                break;
            case 525:
                h8().ifPresent(new C0534a2(6));
                break;
            case 526:
                h8().ifPresent(new C0693i0(this, 0));
                break;
            case 528:
                if (s9()) {
                    if (Z3.a.h() || C2792a.g()) {
                        J5();
                    } else {
                        LogU.i("ConfigChangeImpl", "showDirectionAudioPanel");
                        V3.D0.impl().ifPresent(new C0563g1(i12));
                        InterfaceC1065d0.impl().ifPresent(new C0717p0(200, i14));
                    }
                    break;
                }
                break;
            case 530:
                if (s9()) {
                    int iV910 = v9();
                    if (com.android.camera.data.data.v.C(iV910)) {
                        com.android.camera.data.data.v.o0(iV910, false);
                        LogU.i("ConfigChangeImpl", "configCloseFocus: false");
                    } else {
                        com.android.camera.data.data.v.o0(iV910, true);
                        if (com.android.camera.data.data.h.A0(iV910)) {
                            ((f0.T) Z.a.i().v(f0.Y.class)).h(iV910);
                        }
                        if (com.android.camera.data.data.v.P(iV910)) {
                            com.android.camera.data.data.v.j0();
                            com.android.camera.data.data.v.v0(iV910, false);
                        }
                        com.android.camera.data.data.h.q1(iV910, false);
                        fa();
                        e0.q qVarF5 = Z.a.f();
                        qVarF5.f();
                        qVarF5.m("pref_camera_crop_preferred_key", false);
                        qVarF5.b();
                        LogU.i("ConfigChangeImpl", "configCloseFocus: true");
                    }
                    com.android.camera.data.data.v.j0();
                    V3.e1.impl().ifPresent(new C0617r1(i13));
                    s(162, false);
                    G4.a.f("attr_near_object_focus", Boolean.valueOf(com.android.camera.data.data.v.C(iV910)), null, "none");
                    break;
                }
                break;
            case 2850:
                if (h8().isPresent()) {
                    boolean z24 = C3593b.f29847h;
                    C3593b.C0436b.f29857a.Q();
                    break;
                }
                break;
            case 3393:
                int iV911 = v9();
                boolean zT2 = com.android.camera.data.data.v.T();
                boolean z25 = !zT2;
                Log.d("ConfigChangeImpl", A.O.b("configSuperNightVideo: targetValue=", z25), new Object[0]);
                G4.a.e("attr_super_night", Boolean.valueOf(z25), "click", "panel_menu");
                com.android.camera.data.data.v.w0(z25);
                if (!zT2) {
                    if (com.android.camera.data.data.v.F(v9())) {
                        com.android.camera.data.data.v.q0(v9());
                    }
                    com.android.camera.data.data.v.v0(iV911, false);
                    f0.T t13 = (f0.T) Z.a.i().v(f0.Y.class);
                    if (t13.isSwitchOn(iV911)) {
                        t13.h(iV911);
                    }
                    tb();
                    com.android.camera.data.data.h.r1(0);
                    fa();
                    T(iV911);
                    com.android.camera.data.data.j.p0(false);
                    com.android.camera.data.data.j.x0(false);
                    boolean z26 = C3593b.f29847h;
                    C3593b.C0436b.f29857a.Q();
                }
                com.android.camera.data.data.v.j0();
                com.android.camera.data.data.o.R(iV911);
                com.android.camera.data.data.o.O(iV911);
                Z.a.f().Y(162);
                s(iV911, false);
                break;
        }
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isSupportFeatureVlogProMode", type = 0)
    public final void m2(VPItem vPItem, boolean z4, boolean z7) {
        com.android.camera.data.observeable.e eVar = (com.android.camera.data.observeable.e) Z.a.d().a(com.android.camera.data.observeable.e.class);
        eVar.rollbackData();
        eVar.b = null;
        V1.A.i("configVlogPro ", "ConfigChangeImpl", z4);
        if (z4) {
            g.a.f8386a.d(V3.o1.class).ifPresent(new C0684g(3));
            Z.a.g().y(vPItem);
            n(219);
            return;
        }
        if (z7) {
            LogU.i("ConfigChangeImpl", "resetVlogPro");
            V3.e1.impl().ifPresent(new C0727t(8));
        } else {
            V3.s1.impl().ifPresent(new C0727t(2));
        }
        ActivityBase activityBase = this.f565a;
        if (activityBase == null || activityBase.f11991m) {
            Log.d("ConfigChangeImpl", "configVlogPro exit background", new Object[0]);
            Z.a.f().Y(220);
        } else {
            com.android.camera.data.data.v.j0();
            n(220);
        }
    }

    public final boolean m9() {
        return this.f565a != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006f  */
    @Override // V3.B
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean mc(@NonNull MotionEvent motionEvent, float f10) {
        if (!E8()) {
            Optional<com.android.camera.module.J> optionalH8 = h8();
            if (!(!optionalH8.isPresent() ? true : optionalH8.get() instanceof FakerModule)) {
                if (C3290b.U()) {
                    Optional<U> map = InterfaceC1065d0.impl().map(new V(1));
                    Boolean bool = Boolean.FALSE;
                    boolean z4 = !(((Boolean) map.orElse(bool)).booleanValue() || ((Boolean) a4.b.impl().map(new C0611q(14)).orElse(bool)).booleanValue()) || motionEvent.getRawX() >= ((float) C3290b.p(1).left);
                    if (z4) {
                        boolean zBooleanValue = ((Boolean) V3.j1.impl().map(new C0598n1(0)).orElse(Boolean.FALSE)).booleanValue();
                        boolean z7 = f10 > 0.0f;
                        if (zBooleanValue && !z7) {
                            V3.j1.impl().ifPresent(new C0680f(8));
                            return true;
                        }
                        if (!zBooleanValue && z7) {
                            InterfaceC1065d0.impl().ifPresent(new C0684g(27));
                            G4.a.f("menu_more", null, "slide", "none");
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void n(int i10) {
        Z.a.f().Y(i10);
        ActivityBase activityBase = this.f565a;
        if (activityBase == null) {
            Log.d("ConfigChangeImpl", C0644w3.i("ignore changeMode ", i10), new Object[0]);
        } else {
            ((Camera) activityBase).ac(StartControl.create(i10).setViewConfigType(2).setNeedBlurAnimation(true));
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportFeatureVlogProMode", type = 0)
    public final void n3() {
        String str;
        if (!V3.E0.a().e1("vlogpro")) {
            boolean z4 = C3593b.f29847h;
            if (!C3593b.C0436b.f29857a.e.Q3()) {
                return;
            }
        }
        h8().ifPresent(new C0587l0(5));
        LogU.i("ConfigChangeImpl", "configIntoVlogProWorkspace");
        FragmentVlogProPreview fragmentVlogProPreview = (FragmentVlogProPreview) this.f565a.getSupportFragmentManager().findFragmentByTag(String.valueOf(-13));
        if (fragmentVlogProPreview == null || !fragmentVlogProPreview.isVisible()) {
            str = "";
        } else {
            fragmentVlogProPreview.t();
            str = fragmentVlogProPreview.f19054k.f19133a;
        }
        String str2 = str;
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_vlog2_click";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.a(new Ob.a("click_workspace_into", str2, null, null, null, null));
        iVar.d();
        Intent intent = new Intent();
        intent.setClassName("com.android.camera", "com.xiaomi.microfilm.vlogpro.vp.VPWorkspaceActivity");
        intent.putExtra("data", "vp");
        C1116f.w(intent, C1116f.n(this.f565a.getIntent()));
        this.f565a.startActivity(intent);
        this.f565a.yh(M9.c.d);
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isSupportSmartCompositon", type = 2)
    public final void n4(com.android.camera.data.data.d dVar) {
        Object obj;
        if (dVar == null) {
            return;
        }
        int moduleIndex = h8().isPresent() ? h8().get().getModuleIndex() : 163;
        C2299a c2299a = (C2299a) Z.a.i().v(C2299a.class);
        String componentValue = c2299a.getComponentValue(moduleIndex);
        if (TextUtils.equals(dVar.f12804p, componentValue)) {
            return;
        }
        if (TextUtils.equals("off", componentValue)) {
            c2299a.f21778c = ((b0.U) Z.a.a().v(b0.U.class)).getComponentValue(moduleIndex);
        }
        if (!TextUtils.equals(dVar.f12804p, "ai")) {
            y2.f.impl().ifPresent(new A.A(5));
            V3.c1.impl().ifPresent(new A.B(6));
        }
        String str = c2299a.f21778c;
        c2299a.setComponentValue(moduleIndex, dVar.f12804p);
        Log.d("ConfigChangeImpl", "[configSmartComposition]lastPictureRatio:" + str + ",componentDataItem.mAspectRatio:" + dVar.b, new Object[0]);
        boolean z4 = (TextUtils.equals(dVar.f12804p, "ai") || TextUtils.equals(str, dVar.b)) ? false : true;
        String str2 = dVar.f12804p;
        str2.getClass();
        if (str2.equals("ai") || str2.equals("off")) {
            y2.g.impl().ifPresent(new C2288A(11));
        } else {
            y2.g.impl().ifPresent(new C3503b(1));
        }
        if (z4) {
            s(moduleIndex, false);
        } else {
            h8().ifPresent(new A.C(4));
            y2.g.impl().ifPresent(new C0534a2(2));
        }
        if (!TextUtils.equals("ai", dVar.f12804p)) {
            c2299a.f21778c = dVar.b;
        }
        String str3 = dVar.f12804p;
        str3.getClass();
        String str4 = "attr_ai_composition";
        if (str3.equals("ai")) {
            obj = Boolean.TRUE;
        } else if (str3.equals("off")) {
            obj = Boolean.FALSE;
        } else {
            str4 = "attr_creative_composition";
            obj = str3;
        }
        G4.a.e(str4, obj, "click", "icon");
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isSupportSuperEIS", type = 0)
    public final void n8() {
        V3.c1 c1VarA = V3.c1.a();
        if (c1VarA == null || this.f565a == null) {
            return;
        }
        Optional<com.android.camera.module.J> optionalH8 = h8();
        if (optionalH8.isPresent() && com.android.camera.data.data.v.P(optionalH8.get().getModuleIndex())) {
            c1VarA.alertSwitchTip("super_eis", 0, R.string.goe);
        }
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isSupportExtraBeautyPanel", type = 2)
    public final void nf(String str) {
        com.android.camera.data.data.j.w0(str);
        h8().ifPresent(new A.F(14));
    }

    @Override // V3.B
    public final void nh() {
        e0.q qVarF = Z.a.f();
        if (com.android.camera.data.data.o.d0(qVarF.B(qVarF.f21573r))) {
            P5(2);
        }
    }

    @Override // V3.B
    public final void ni(boolean z4) {
        if (z4) {
            e0.q qVarF = Z.a.f();
            C9(qVarF.B(qVarF.f21573r));
            h8().map(new C0611q(0)).ifPresent(new C0534a2(5));
        }
        f0.d0 d0Var = (f0.d0) Z.a.i().v(f0.d0.class);
        com.android.camera.data.data.h.s1(z4);
        l6(false, false);
        d0Var.L(4, "8");
        V3.e1.impl().ifPresent(new A.E(6));
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isSupportPixelModeCustomSize", type = 2)
    public final void oe(String str) {
        h7(1, str, !com.android.camera.data.data.c.VALUE_OFF.equals(str));
    }

    @Override // V3.B
    public final void p8() {
        h8().ifPresent(new E(this, 0));
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public final void pf() {
        boolean z4;
        C1336z0 c1336z0;
        int i10 = 5;
        Optional<com.android.camera.module.J> optionalH8 = h8();
        if (!s9() || C2792a.g()) {
            return;
        }
        int moduleIndex = optionalH8.get().getModuleIndex();
        boolean z7 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.e.getClass();
        if (com.android.camera.data.data.h.A0(moduleIndex)) {
            ((f0.Y) Z.a.i().v(f0.Y.class)).h(moduleIndex);
            z4 = true;
        } else {
            z4 = false;
        }
        if (com.android.camera.data.data.v.P(moduleIndex)) {
            com.android.camera.data.data.v.v0(moduleIndex, false);
            z4 = true;
        }
        if (com.android.camera.data.data.v.C(v9())) {
            com.android.camera.data.data.v.o0(v9(), false);
            z4 = true;
        }
        if ((moduleIndex == 180 || moduleIndex == 164) && (c1336z0 = (C1336z0) Z.a.a().v(C1336z0.class)) != null && TextUtils.equals(c1336z0.getComponentValue(moduleIndex), "macro")) {
            c1336z0.setComponentValue(moduleIndex, "wide");
            z4 = true;
        }
        boolean zIsSwitchOn = ((C1292d) Z.a.a().v(C1292d.class)).isSwitchOn(moduleIndex);
        boolean z10 = !zIsSwitchOn;
        com.android.camera.data.data.j.i0(moduleIndex, z10);
        Log.d("ConfigChangeImpl", "configAiAudio:setAiAudioNewEnabled: " + z10, new Object[0]);
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_common";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.a(new H4.a(z10, moduleIndex));
        iVar.d();
        InterfaceC1086o.impl().ifPresent(new A.E(3));
        V3.e1.impl().ifPresent(new A.F(i10));
        if (c3593b.b0() && ((C1291c0) Z.a.a().v(C1291c0.class)).isSupportMode(moduleIndex)) {
            T6(5, (moduleIndex == 180 && com.android.camera.data.data.o.A(moduleIndex)) || (moduleIndex == 162 && !zIsSwitchOn));
        }
        if (z4) {
            Aa("ai_audio", true);
            n(moduleIndex);
        }
        h8().ifPresent(new A.G(4));
    }

    @Override // V3.B
    public final void q3() {
        if (com.android.camera.data.data.v.e0()) {
            V3.c1.impl().ifPresent(new A.P0(2));
        }
    }

    @Override // V3.B
    public final void q5() {
        V3.c1 c1VarA = V3.c1.a();
        if (c1VarA == null || this.f565a == null || !h8().isPresent() || Z.a.i().g("pref_module_ultra_pixel_tip", false) || !com.android.camera.data.data.j.X()) {
            return;
        }
        C1293d0 c1293d0 = (C1293d0) Z.a.a().v(C1293d0.class);
        Z.a.i().m("pref_module_ultra_pixel_tip", true);
        c1VarA.alertSwitchTip("ultra_pixel", 0, c1293d0.f11271a);
    }

    @Override // V3.B
    public final void qa(String str, boolean z4) {
        if (((f0.d0) Z.a.i().v(f0.d0.class)).f21794b0) {
            if (!z4) {
                com.android.camera.data.data.j.k0(-1);
                ((f0.d0) Z.a.i().v(f0.d0.class)).Q(str);
                InterfaceC1092r0 interfaceC1092r0A = InterfaceC1092r0.a();
                if (interfaceC1092r0A != null) {
                    interfaceC1092r0A.xe(true);
                }
                InterfaceC1092r0.impl().ifPresent(new A.F(11));
            }
            com.android.camera.data.data.j.l0(z4);
            com.android.camera.fragment.beauty.F.d();
            int iD = com.android.camera.data.data.j.d();
            if (!z4 || iD == -1) {
                return;
            }
            yg(iD, true);
        }
    }

    @Override // V3.B
    public final void qb() {
        if (s9() && com.android.camera.data.data.v.O(v9()) && !r9(h8().get())) {
            V3.c1.impl().ifPresent(new A.C(2));
        }
    }

    @Override // V3.B
    public final void qc() {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        if (!C3593b.G() || C3294f.u()) {
            Optional<com.android.camera.module.J> optionalH8 = h8();
            if (s9()) {
                boolean zG = Z.a.f().g("pref_camera_manual_description_tip", false);
                int moduleIndex = optionalH8.get().getModuleIndex();
                if (moduleIndex != 167 && moduleIndex != 180 && moduleIndex != 169 && moduleIndex != 227 && moduleIndex != 225) {
                    zG = false;
                }
                if (moduleIndex == 169 && !c3593b.q0() && !c3593b.r0()) {
                    zG = false;
                }
                if (com.android.camera.data.data.v.u()) {
                    zG = true;
                }
                boolean z7 = zG & (!r9(optionalH8.get()));
                boolean zBooleanValue = ((Boolean) V3.e1.impl().map(new C0593m1(0)).orElse(Boolean.FALSE)).booleanValue();
                V3.c1 c1VarA = V3.c1.a();
                if (c1VarA != null) {
                    c1VarA.alertParameterDescriptionTip((z7 && (zBooleanValue ^ true)) ? 0 : 8);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00ce  */
    @Override // V3.B
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void qd(String str) {
        if (s9() && V3.c1.a() != null) {
            int iV9 = v9();
            C2291D c2291d = (C2291D) Z.a.i().v(C2291D.class);
            if (str != null) {
                c2291d.setComponentValue(iV9, str);
            }
            Aa("super_eis_pro", true);
            String componentValue = c2291d.getComponentValue(iV9);
            LogU.i("ConfigChangeImpl", "configSuperEISPro: " + componentValue);
            com.android.camera.data.data.v.j0();
            V3.e1.impl().ifPresent(new C0558f1(12));
            if (!componentValue.equals("off")) {
                com.android.camera.data.data.h.q1(iV9, false);
                if (com.android.camera.data.data.v.C(iV9)) {
                    com.android.camera.data.data.v.o0(iV9, false);
                }
                S();
                tb();
                fa();
                na();
                com.android.camera.data.data.h.r1(0);
                f0.T t10 = (f0.T) Z.a.i().v(f0.Y.class);
                if (t10.isSwitchOn(iV9)) {
                    t10.h(iV9);
                }
                com.android.camera.data.data.v.k0(iV9, false);
                T(iV9);
                com.android.camera.data.data.j.y0(iV9);
                com.android.camera.data.data.j.h0(iV9);
                if (com.android.camera.data.data.v.x(iV9)) {
                    b0.U u10 = (b0.U) Z.a.a().v(b0.U.class);
                    com.android.camera.data.data.v.m0(iV9, false);
                    u10.setComponentValue(iV9, u10.j(iV9));
                } else {
                    com.android.camera.data.data.v.m0(iV9, false);
                }
                com.android.camera.data.data.v.w0(false);
                com.android.camera.data.data.j.p0(false);
                com.android.camera.data.data.j.x0(false);
            }
            if (iV9 == 204 || iV9 == 162) {
                Z.a.f().Y(162);
            } else {
                com.android.camera.data.data.o.O(iV9);
                if (iV9 == 172) {
                }
            }
            s(162, false);
            InterfaceC1086o.a().Bc();
        }
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isSupportCarPanningCapture", type = 2)
    public final void qe(String str) {
        int iV9 = v9();
        C2311m c2311m = (C2311m) Z.a.i().v(C2311m.class);
        String str2 = com.android.camera.data.data.c.VALUE_ON;
        boolean zEquals = Objects.equals(str, com.android.camera.data.data.c.VALUE_ON);
        c2311m.getClass();
        if (!zEquals) {
            str2 = com.android.camera.data.data.c.VALUE_OFF;
        }
        c2311m.setComponentValue(iV9, str2);
        V3.e1.impl().ifPresent(new C0668c(0));
        h8().ifPresent(new A.C(9));
        if (c2311m.isSwitchOn(iV9)) {
            b0.L l8 = (b0.L) Z.a.a().v(b0.L.class);
            l8.getClass();
            l8.setComponentValue(iV9, com.android.camera.data.data.c.VALUE_OFF);
            V3.e1.impl().ifPresent(new C0617r1(10));
            com.android.camera.data.data.j.z0("-1.0");
            V3.n1.impl().ifPresent(new C0684g(13));
            V3.e1.impl().ifPresent(new C0727t(10));
            V3.B.impl().ifPresent(new C0534a2(10));
            ((b0.Q) Z.a.a().v(b0.Q.class)).setComponentValue(iV9, String.valueOf(P0.d.f6466Y));
            ((b0.B0) Z.a.a().v(b0.B0.class)).reset(iV9);
            S3.g gVar = g.a.f8386a;
            gVar.d(V3.I.class).ifPresent(new C0742y(8));
            V3.N0.impl().ifPresent(new V1.x(3));
            V3.W0 w02 = (V3.W0) gVar.c(V3.W0.class);
            if (w02 != null) {
                w02.th();
            } else {
                b0.W0 w0A = Z.a.a();
                C1289b0 c1289b0 = (C1289b0) w0A.v(C1289b0.class);
                c1289b0.reset(iV9);
                b0.E0 e02 = (b0.E0) w0A.v(b0.E0.class);
                String componentValue = e02.getComponentValue(iV9);
                e02.reset(iV9);
                Qf(e02, c1289b0.getComponentValue(iV9), componentValue);
            }
            InterfaceC1082m.impl().ifPresent(new A.E(10));
        } else {
            Wb.g.g(Float.parseFloat(((C1309l0) Z.a.a().v(C1309l0.class)).getComponentValue(iV9)), iV9);
            com.android.camera.data.data.j.z0(String.valueOf(-1.0f));
            V3.n1.impl().ifPresent(new A.P0(1));
            V3.e1.impl().ifPresent(new C0742y(2));
        }
        s(iV9, false);
        if (((b0.D) Z.a.a().v(b0.D.class)).B(iV9, c2311m.isSwitchOn(iV9))) {
            V3.e1.impl().ifPresent(new A.A(10));
        }
        G4.a.e("attr_car_pan", c2311m.isSwitchOn(iV9) ? "car_pan_on" : "car_pan_off", "click", "top_bar");
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isSupportedColorEnhance", type = 2)
    public final void r6() {
        boolean z4;
        V3.c1 c1VarA;
        if (C0998h.t3(F3.f.T().P()) && Z.a.f().O() && s9()) {
            C2319v c2319v = (C2319v) Z.a.i().v(C2319v.class);
            if (v9() != 163) {
                c2319v.getClass();
                z4 = false;
            } else {
                z4 = c2319v.f21977a;
            }
            if (!z4 || (c1VarA = V3.c1.a()) == null) {
                return;
            }
            c1VarA.alertProColourHint(0, R.string.gkc);
        }
    }

    @Override // S3.a
    public final void registerProtocol() {
        g.a.f8386a.a(V3.B.class, this);
    }

    public final void s(int i10, boolean z4) {
        ActivityBase activityBase = this.f565a;
        if (activityBase != null) {
            ((Camera) activityBase).ac(StartControl.create(i10).setViewConfigType(2).setResetType(z4 ? 2 : 64).setNeedBlurAnimation(true));
        } else {
            Log.d("ConfigChangeImpl", C0644w3.i("ignore changeModeWithoutConfigureData ", i10), new Object[0]);
        }
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isTopTextureBeautyMode", type = 0)
    public final void s4(boolean z4) {
        boolean z7 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.f1() && s9() && v9() == 163 && Z.a.f().K()) {
            V3.c1.impl().ifPresent(new C0548d1(z4, 1));
        }
    }

    public final boolean s9() {
        return h8().isPresent();
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isSupportLiveShot", type = 0)
    public final void t2() {
        V3.c1 c1VarA;
        Optional<com.android.camera.module.J> optionalH8 = h8();
        if (s9() && optionalH8.get().getModuleIndex() == 163 && s2.p() && (c1VarA = V3.c1.a()) != null && com.android.camera.data.data.j.L()) {
            c1VarA.alertLiveShotHint(0, R.string.f73);
        }
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "supportXiaomiAmbilight", type = 0)
    public final void t5() {
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.N1() && s9() && v9() == 187) {
            g.a.f8386a.d(InterfaceC1068f.class).ifPresent(new A.F(8));
        }
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isSupportMiLiveModule", type = 0)
    public final void t8() {
        e0.q qVarF = Z.a.f();
        if (qVarF.B(qVarF.f21573r) == 183) {
            T4.a.b("mi_live_click_music");
        }
        if (this.f565a == null) {
            return;
        }
        if (C2802g.d()) {
            C2802g.b(this.f565a).subscribe(new Q(this, 0), new S(0));
        } else {
            vb();
        }
    }

    public final void tb() {
        f0.d0 d0Var = (f0.d0) Z.a.i().v(f0.d0.class);
        if (d0Var.f21813m) {
            com.android.camera.data.data.h.n1(0, "pref_old_beautify_level_key_capture");
            return;
        }
        if (!d0Var.f21811l) {
            if (com.android.camera.module.L.g() && d0Var.f21809k) {
                na();
                return;
            }
            return;
        }
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (!c3593b.e.l4()) {
            com.android.camera.data.data.h.n1(0, "pref_beautify_skin_smooth_ratio_key");
        }
        e0.q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        com.android.camera.data.data.j.A0(iB, false);
        d0Var.N(iB, false);
        C0491 c0491 = c3593b.e;
        if (c0491.l4()) {
            com.android.camera.data.data.j.D0(false);
        }
        if (c0491.J4()) {
            com.android.camera.data.data.h.s1(false);
        }
        if (d0Var.f21809k) {
            na();
            Cc(0.0f);
        }
        com.android.camera.fragment.beauty.F.b(false);
        V3.F0 f0A = V3.F0.a();
        if (f0A != null) {
            f0A.gf(243, false);
        }
        com.android.camera.fragment.beauty.F.c(false);
        InterfaceC1092r0 interfaceC1092r0A = InterfaceC1092r0.a();
        if (interfaceC1092r0A != null) {
            interfaceC1092r0A.E();
        }
    }

    @Override // V3.B
    public final void ua() {
        Optional<com.android.camera.module.J> optionalH8 = h8();
        if (optionalH8.isPresent()) {
            int moduleIndex = optionalH8.get().getModuleIndex();
            boolean zI = ((f0.d0) Z.a.i().v(f0.d0.class)).I(moduleIndex, optionalH8.get().getCameraManager().x0());
            if (zI) {
                C9(moduleIndex);
                com.android.camera.data.data.h.q1(moduleIndex, false);
            }
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.C();
            com.android.camera.fragment.beauty.F.b(true);
            if (!zI) {
                na();
                if (!C0998h.b3(optionalH8.get().getCameraManager().getCapabilities())) {
                    Cc(0.0f);
                }
                InterfaceC1092r0 interfaceC1092r0A = InterfaceC1092r0.a();
                if (interfaceC1092r0A != null) {
                    interfaceC1092r0A.E();
                }
                com.android.camera.fragment.beauty.F.b(false);
                com.android.camera.fragment.beauty.F.c(false);
            }
            if (zI) {
                l6(true, false);
            } else if (moduleIndex == 162 || moduleIndex == 190) {
                l6(true, false);
            } else {
                n(162);
            }
        }
    }

    public final void ud(boolean z4) {
        b0.F f10 = (b0.F) Z.a.a().v(b0.F.class);
        if (f10.isEmpty() || f10.p(v9()) == z4) {
            return;
        }
        h8().ifPresent(new K(z4, f10, 0));
        f10.t(v9(), z4);
    }

    @Override // S3.a
    public final void unRegisterProtocol() {
        this.f565a = null;
        g.a.f8386a.b(V3.B.class, this);
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isSupportLiveShot", type = 0)
    public final void v1(final int i10, final boolean z4) {
        if (s2.p()) {
            h8().ifPresent(new Consumer() { // from class: A3.A0
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    com.android.camera.module.J j10 = (com.android.camera.module.J) obj;
                    if (j10.getModuleIndex() != 163) {
                        return;
                    }
                    b0.G g2 = (b0.G) Z.a.a().v(b0.G.class);
                    Objects.requireNonNull(g2);
                    if (g2.i(i10, z4)) {
                        V3.e1.impl().ifPresent(new C0680f(3));
                        V3.j1.impl().ifPresent(new C0558f1(4));
                        if (j10.getCameraManager().i0()) {
                            j10.getUserEventMgr().updatePreferenceInWorkThread(49);
                        }
                    }
                }
            });
        }
    }

    @JacocoIgnore(ignore = false, key = "supportNearRangeMode", type = 2)
    public final void v4() {
        h8().ifPresent(new C0668c(7));
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isFoldingPhone", type = 0)
    public final void v5() {
        com.android.camera.module.J j10 = this.f565a.Si().f18266i;
        if (j10 != null) {
            j10.getUserEventMgr().onFlatSelfieOnFolded();
        }
        Bg.l.u(CameraSchedulers.sCameraWorkScheduler, new RunnableC0541c(2));
    }

    public final int v9() {
        return ((Integer) h8().map(new C0611q(0)).orElse(160)).intValue();
    }

    @Override // V3.B
    public final void va(String str) {
        if (s9()) {
            int iV9 = v9();
            C0996g c0996g = (C0996g) h8().map(new C0597n0(3)).orElse(null);
            if ((iV9 == 162 || iV9 == 164) && C0998h.g3(c0996g) && !"off".equals(str)) {
                C1297f0 c1297f0 = (C1297f0) Z.a.a().v(C1297f0.class);
                String strL = c1297f0.e.f11288a.l(iV9);
                String strK = c1297f0.f11284f.f11287a.k(iV9);
                boolean zS = C1297f0.s(strL, strK, c0996g);
                int iX = F3.f.T().x();
                boolean zS2 = iX != c0996g.e ? C1297f0.s(strL, strK, F3.f.T().O(iX)) : zS;
                if (zS && zS2) {
                    Ma(strL, strK);
                }
            }
        }
    }

    public final void vb() {
        Intent intent = new Intent();
        C3290b.b();
        intent.setClass(this.f565a, LiveMusicActivity.class);
        C1116f.w(intent, C1116f.n(this.f565a.getIntent()));
        this.f565a.startActivity(intent);
        this.f565a.yh(M9.c.f5198i);
    }

    @Override // V3.B
    public final void vf(String str) {
        int iV9 = v9();
        b0.V v2 = (b0.V) Z.a.a().v(b0.V.class);
        if (str != null && !str.equals(Integer.valueOf(iV9))) {
            v2.setComponentValue(iV9, str);
        }
        V3.j1.impl().ifPresent(new A.H(6));
        h8().ifPresent(new C0692i(this, str, v2, iV9, 0));
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isSupportDualVideoCameraChoose", type = 0)
    public final void vh() {
        if (s9()) {
            V3.c1.impl().ifPresent(new C0672d(this, 0));
        }
    }

    @Override // V3.B
    public final void w2() {
        String str;
        a.j jVar;
        if (s9()) {
            int iV9 = v9();
            if (com.android.camera.data.data.o.X(iV9)) {
                f0.n0 n0Var = (f0.n0) Z.a.i().v(f0.n0.class);
                com.android.camera.ui.lut.a aVarH = n0Var.h(iV9);
                int iG = n0Var.g();
                int size = aVarH.getList().size();
                if (iG < 0 || iG >= size) {
                    Log.d("ConfigChangeImpl", A.B2.e(iG, size, "setProVideoLogLut index is ", ", but mVideoLogLutWorkSpace is "), new Object[0]);
                    return;
                }
                if (s9()) {
                    com.android.camera.module.J j10 = h8().get();
                    String str2 = null;
                    if (iG != this.f566c) {
                        this.f566c = iG;
                        a.f fVar = Ge.a.d;
                        if (iG == 0) {
                            this.d = false;
                            C0996g c0996g = (C0996g) h8().map(new C0607p0(4)).orElse(null);
                            jVar = (C0998h.w3(c0996g) && 10 == C0998h.i0(c0996g)) ? new a.j(fVar, Ge.a.f3100g) : a.j.f3102c;
                        } else if (this.d) {
                            jVar = null;
                        } else {
                            this.d = true;
                            jVar = new a.j(fVar, Ge.a.f3098c);
                        }
                        if (jVar != null && j10 != null) {
                            j10.updateColorSpace(jVar);
                        }
                    }
                    if (iG == 0) {
                        EffectController.q().N(null, null);
                        EffectController.q().L(P0.d.f6479w);
                        return;
                    }
                    int i10 = com.android.camera.ui.lut.a.f16945a;
                    if (iG >= size - i10) {
                        EffectController.q().L(P0.d.b(1, ((P0.d) com.android.camera.ui.lut.a.e().get((i10 - size) + iG)).e));
                        return;
                    }
                    com.android.camera.ui.lut.b bVarD = aVarH.d(iG);
                    if (bVarD == null || bVarD.d == null) {
                        str = null;
                    } else {
                        str2 = bVarD.b + File.separator;
                        str = bVarD.d.f16951f;
                    }
                    EffectController.q().N(str2, str);
                }
            }
        }
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isSupportMimoji4", type = 0)
    public final void w8() {
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.E0() && s9()) {
            Tc.v vVar = (Tc.v) Z.a.d().a(Tc.v.class);
            AvatarItem avatarItem = (AvatarItem) vVar.a(1);
            if ((v9() == 184 || v9() == 203) && vVar.g()) {
                if (avatarItem == null || avatarItem.e()) {
                    V3.c1.impl().ifPresent(new C0617r1(2));
                }
            }
        }
    }

    public final void x0(int i10) {
        if (s9()) {
            com.android.camera.module.J j10 = h8().get();
            int moduleIndex = j10.getModuleIndex();
            boolean zG = com.android.camera.data.data.h.g(moduleIndex);
            V3.e1 e1VarA = V3.e1.a();
            if (i10 == 1) {
                StringBuilder sb2 = new StringBuilder("configAiSceneSwitch: ");
                sb2.append(!zG);
                LogU.i("ConfigChangeImpl", sb2.toString());
                if (zG) {
                    V3.c1.impl().ifPresent(new A.H(3));
                    com.android.camera.data.data.j.j0(moduleIndex, false);
                    e1VarA.setAiSceneImageLevel(0);
                    if (EffectController.q().g() >= 1) {
                        G4.a.f("aiCC", Boolean.FALSE, null, "none");
                    } else {
                        G4.a.f("aiScene", Boolean.FALSE, null, "none");
                    }
                } else {
                    com.android.camera.data.data.j.j0(moduleIndex, true);
                    if (EffectController.q().g() >= 1) {
                        G4.a.f("aiCC", Boolean.TRUE, null, "none");
                    } else {
                        G4.a.f("aiScene", Boolean.TRUE, null, "none");
                    }
                }
                InterfaceC1086o interfaceC1086oA = InterfaceC1086o.a();
                if (interfaceC1086oA != null && zG) {
                    interfaceC1086oA.ib(33, false, false, new Object[0]);
                    interfaceC1086oA.ib(32, false, false, new Object[0]);
                    boolean z4 = C3593b.f29847h;
                    if (C3593b.C0436b.f29857a.G0() && com.android.camera.data.data.o.S()) {
                        a.c.f9011h.b(false);
                    }
                }
                if (com.android.camera.data.data.v.D()) {
                    G();
                }
                if (com.android.camera.data.data.v.u()) {
                    ((C2310l) Z.a.i().v(C2310l.class)).setComponentValue(171, "4");
                    j10.getUserEventMgr().updatePreferenceTrampoline(48, 92, 149);
                    InterfaceC1086o interfaceC1086oA2 = InterfaceC1086o.a();
                    if (interfaceC1086oA2 != null) {
                        interfaceC1086oA2.W5();
                    }
                    V3.L.impl().ifPresent(new C0668c(4));
                    V3.B bA = V3.B.a();
                    if (bA != null) {
                        bA.qc();
                    }
                }
                e1VarA.updateConfigItem(201);
            } else if (i10 == 3) {
                LogU.i("ConfigChangeImpl", "configAiSceneSwitch: MUTEX false");
                com.android.camera.data.data.j.j0(moduleIndex, false);
                e1VarA.updateConfigItem(201);
            }
            j10.getUserEventMgr().updatePreferenceTrampoline(36);
            AbstractC0984a abstractC0984aR = j10.getCameraManager().r();
            if (abstractC0984aR != null) {
                abstractC0984aR.q0();
            }
            if (i10 == 1 && com.android.camera.data.data.j.X()) {
                Z5(3);
            }
        }
    }

    @JacocoIgnore(ignore = false, key = "supportGifVideoSegment", type = 0)
    public final void x2() {
        if (s9()) {
            boolean z4 = !((Tc.v) Z.a.d().a(Tc.v.class)).f();
            LogU.i("ConfigChangeImpl", "configGif: " + z4);
            h8().ifPresent(new Y(z4, 1));
            V3.e1 e1VarA = V3.e1.a();
            if (e1VarA != null) {
                e1VarA.updateConfigItem(162);
            }
            V3.j1 j1VarA = V3.j1.a();
            if (j1VarA != null && j1VarA.isShowing()) {
                j1VarA.dismiss(4, 6);
            }
            if (h8().isPresent()) {
                n(203);
            }
        }
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isSupportMimoji", type = 0)
    public final boolean x5(int i10) {
        Log.d("ConfigChangeImpl", C0644w3.i("showMimojiPanel: ", i10), new Object[0]);
        boolean zBooleanValue = ((Boolean) InterfaceC1065d0.impl().map(new H0(0)).orElse(Boolean.FALSE)).booleanValue();
        if (i10 != 0) {
            zBooleanValue = !zBooleanValue;
        }
        if (!zBooleanValue) {
            return true;
        }
        if (!InterfaceC1065d0.impl().isPresent()) {
            return false;
        }
        ((Tc.v) Z.a.d().a(Tc.v.class)).f8605f = i10;
        if (i10 != 0) {
            String str = "key_mimoji_show_avatar_list";
            if (i10 != 1) {
                if (i10 == 2) {
                    str = "key_mimoji_show_background_list";
                } else if (i10 == 3) {
                    str = "key_mimoji_show_timbre_list";
                } else if (i10 == 4) {
                    str = "key_mimoji_show_filter_list";
                }
            }
            Ib.i iVar = new Ib.i();
            iVar.f3746a = "key_mimoji_click";
            Ib.g gVar = new Ib.g();
            gVar.f3742a = new LinkedHashMap();
            gVar.b = new LinkedHashMap();
            gVar.e = new LinkedHashMap();
            iVar.b = gVar;
            iVar.c(str, "attr_operate_state");
            iVar.d();
        }
        InterfaceC1065d0.impl().ifPresent(new I0(i10, 0));
        return true;
    }

    @Override // V3.B
    public final void x8(int i10) {
        if (s9()) {
            s(i10, false);
        }
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isSupportDocumentMode", type = 0)
    public final void x9() {
        int i10 = 2;
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.l0() && s9() && v9() == 186) {
            V3.c1.impl().ifPresent(new A.H(2));
            h8().ifPresent(new C0668c(i10));
        }
    }

    public final boolean y7() {
        int i10 = 1;
        int i11 = 2;
        int i12 = 0;
        if (!s9()) {
            return false;
        }
        int iV9 = v9();
        C0996g c0996g = (C0996g) h8().map(new C0597n0(4)).orElse(null);
        if (iV9 != 162 && iV9 != 164) {
            com.android.camera.data.data.o.O(iV9);
            com.android.camera.data.data.o.R(iV9);
            return false;
        }
        Aa("hdr", true);
        b0.F f10 = (b0.F) Z.a.a().v(b0.F.class);
        if ("off".equals(f10.getComponentValue(iV9))) {
            com.android.camera.data.data.o.B0(iV9, true);
            ac("attr_video_hdr", false);
        } else {
            ac("attr_video_hdr", true);
            LogU.i("ConfigChangeImpl", "video Hdr mutex");
            if (com.android.camera.data.data.j.K()) {
                com.android.camera.data.data.j.p0(false);
                iV9 = 162;
            }
            com.android.camera.data.data.v.k0(iV9, false);
            com.android.camera.data.data.h.q1(162, false);
            S();
            fa();
            tb();
            com.android.camera.data.data.h.r1(0);
            com.android.camera.data.data.v.v0(iV9, false);
            com.android.camera.data.data.v.u0(iV9, false);
            com.android.camera.data.data.o.R(iV9);
            f0.T t10 = (f0.T) Z.a.i().v(f0.Y.class);
            if (t10.isSwitchOn(iV9)) {
                t10.h(iV9);
            }
            Optional<com.android.camera.module.J> optionalH8 = h8();
            if (((Boolean) optionalH8.map(new C0581k(i10)).map(new C0593m1(2)).orElse(Boolean.FALSE)).booleanValue()) {
                float fM = com.android.camera.data.data.h.m(iV9, 0);
                float fFloatValue = ((Float) optionalH8.map(new C0598n1(i11)).map(new C0714o0(i12)).orElse(Float.valueOf(fM))).floatValue();
                float f11 = ((f0.e0) Z.a.i().v(f0.e0.class)).f21830g;
                if (fM > fFloatValue || fFloatValue > f11) {
                    com.android.camera.data.data.v.s0(fM, iV9);
                    com.android.camera.data.data.h.m1(fM);
                }
            } else if (!C0998h.f3(c0996g)) {
                float fFloatValue2 = ((Float) optionalH8.map(new C0598n1(i11)).map(new C0714o0(i12)).orElse(Float.valueOf(1.0f))).floatValue();
                float f12 = Wb.g.f9889a;
                C0996g c0996gO = F3.f.T().O(F3.f.T().x());
                float fMin = Math.min(c0996gO == null ? 1.0f : c0996gO.y(), 6.0f);
                if (1.0f > fFloatValue2 || fFloatValue2 > fMin) {
                    com.android.camera.data.data.v.s0(1.0f, iV9);
                    com.android.camera.data.data.h.m1(1.0f);
                }
            }
        }
        com.android.camera.data.data.o.R(iV9);
        V3.e1.impl().ifPresent(new C0727t(i12));
        Z.a.f().Y(iV9);
        s(iV9, false);
        C2308j c2308j = (C2308j) Z.a.i().v(C2308j.class);
        if (c2308j.C() && iV9 == 162 && !"off".equals(f10.getComponentValue(iV9))) {
            c2308j.setComponentValue(iV9, Float.toString(c2308j.f21869k));
            c2308j.I(iV9, Float.toString(c2308j.f21869k));
        }
        return true;
    }

    @Override // V3.B
    public final void y8() {
        ((e0.p) Z.a.f().v(e0.p.class)).x(true);
    }

    @Override // V3.B
    @SuppressLint({"WrongConstant"})
    public final void yg(int i10, boolean z4) {
        if (s9()) {
            f0.d0 d0Var = (f0.d0) Z.a.i().v(f0.d0.class);
            d0Var.getClass();
            d0Var.Q(C3290b.Z() ? i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? "FrontFoldedCapture" : "FrontFoldedYouthDefault" : "FrontFoldedMetrosexualDefault" : "FrontFoldedProtogenicDefault" : "FrontFoldedMoisteningDefault" : i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? "FrontCapture" : "FrontYouthDefault" : "FrontMetrosexualDefault" : "FrontProtogenicDefault" : "FrontMoisteningDefault");
            InterfaceC1078k.impl().ifPresent(new C0684g(2));
            com.android.camera.module.J j10 = h8().get();
            if (!(j10 instanceof Camera2Module)) {
                Log.e("ConfigChangeImpl", C0644w3.i("update face beauty anim fail , scene is ", i10), new Object[0]);
                return;
            }
            Camera2Module camera2Module = (Camera2Module) j10;
            C3618d c3618d = camera2Module.mFaceAnim;
            if (c3618d == null) {
                c3618d = new C3618d(camera2Module, true);
            }
            if (z4) {
                e0.q qVarF = Z.a.f();
                qVarF.f();
                qVarF.m("face_beauty_anim_played", false);
                qVarF.b();
                c3618d.init();
            }
            if (c3618d.m()) {
                WeakReference<Camera2Module> weakReference = c3618d.f29998a;
                P5.G gN = weakReference.get().getCameraManager().N();
                gN.f6521a.f6721o3 = i10;
                gN.c().ifPresent(new C1033z(gN, 0));
                weakReference.get().getUserEventMgr().updatePreferenceInWorkThread(new int[0]);
            }
            Ib.i iVar = new Ib.i();
            iVar.f3746a = "key_beauty_click";
            Ib.g gVar = new Ib.g();
            gVar.f3742a = new LinkedHashMap();
            gVar.b = new LinkedHashMap();
            gVar.e = new LinkedHashMap();
            iVar.b = gVar;
            iVar.c("attr_ai_beauty_set", "attr_feature_name");
            iVar.c(Eg.V.a(i10), "attr_value");
            iVar.d();
        }
    }

    @Override // V3.B
    @JacocoIgnore(ignore = false, key = "isSupportSpeechShutter", type = 0)
    public final void zd() {
        g.a.f8386a.d(V3.U0.class).ifPresent(new C0672d(this, 2));
    }
}
