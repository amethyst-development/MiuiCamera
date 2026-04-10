package com.android.camera2.compat.theme.custom.mm.top;

import A.B2;
import A.C0586l;
import A.C0607p0;
import A.C0628t2;
import A.C0635v;
import A.H2;
import A.RunnableC0556f;
import A.W1;
import A.Y1;
import A3.C0665b0;
import A3.C0684g;
import A3.C0726s1;
import A3.C0739x;
import L0.EnumC0933z;
import M0.f;
import P5.C0990d;
import S3.g;
import V3.InterfaceC1065d0;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.view.GravityCompat;
import b0.C1293d0;
import b0.C1297f0;
import b0.C1299g0;
import b0.C1300h;
import b0.C1301h0;
import b0.C1302i;
import b0.C1305j0;
import b0.C1329w;
import com.android.camera.R;
import com.android.camera.fragment.top.C1527n;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.arcsoft.camera.wideselfie.ArcWideSelfieDef;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.mlkit.common.MlKitException;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.onetrack.util.ab;
import f0.C2291D;
import f0.C2302d;
import f0.C2311m;
import f0.C2318u;
import j0.C2784a;
import java.util.LinkedHashMap;
import java.util.Optional;
import org.apache.poi.hssf.record.UnknownRecord;
import r2.g;
import s0.C3290b;
import s0.C3294f;
import s0.C3299k;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class TopBarUtils {
    public static final String TAG = "TopBarUtils";

    @JacocoForceIgnore
    private TopBarUtils() {
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public static g.a getAiAudioSingleItemBuilder() {
        g.a aVar = new g.a();
        aVar.b = GravityCompat.START;
        aVar.f27827a = 182;
        aVar.f27828c = new C1632s(0);
        aVar.e = new ViewOnClickListenerC1634t(0);
        return aVar;
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiAudioTrack", type = 0)
    public static g.a getAiAudioTrackItemBuilder() {
        g.a aVar = new g.a();
        aVar.b = GravityCompat.START;
        aVar.f27827a = 2848;
        aVar.f27828c = new L1.a(3);
        aVar.e = new L1.b(1);
        return aVar;
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public static g.a getAiAudioZoomItemBuilder() {
        g.a aVar = new g.a();
        aVar.b = GravityCompat.START;
        aVar.f27827a = 178;
        aVar.f27828c = new C1644y(0);
        aVar.e = new c1.h(1);
        return aVar;
    }

    @JacocoForceIgnore
    public static g.a getAiDetectItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 242;
        aVar.b = GravityCompat.START;
        aVar.f27828c = new I(0);
        aVar.e = new com.android.camera2.compat.theme.custom.mm.cinemaster.k(1);
        return aVar;
    }

    public static g.a getAiSceneItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 201;
        aVar.b = GravityCompat.START;
        aVar.f27828c = new D(2);
        aVar.e = new Ya.d(4);
        return aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static g.a getBackItemBuilder() {
        int i10;
        g.a aVar = new g.a();
        aVar.f27827a = 217;
        if (C3294f.z()) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            i10 = C3593b.T() ? GravityCompat.START : GravityCompat.END;
        }
        aVar.b = i10;
        aVar.f27828c = new V1.i(2);
        aVar.e = new V1.j(4);
        return aVar;
    }

    public static int getBackgroundResourceId(int i10) {
        return ((Integer) T3.a.impl().map(new C0586l(7)).map(new C0665b0(17)).orElse(Integer.valueOf(i10))).intValue();
    }

    @JacocoIgnore(ignore = false, key = "isTopConfigTextureBeautyMode", type = 0)
    public static g.a getBeautyModeItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 188;
        aVar.b = GravityCompat.END;
        aVar.f27828c = new B(0);
        aVar.e = new W1.l(2);
        return aVar;
    }

    @JacocoIgnore(ignore = false, key = "isSupportCarPanningCapture", type = 2)
    public static g.a getCarPanningItemBuilder() {
        final C2311m c2311m = (C2311m) Z.a.i().v(C2311m.class);
        g.a aVar = new g.a();
        aVar.f27827a = 264;
        aVar.b = GravityCompat.START;
        aVar.e = new J2.a(c2311m, 3);
        aVar.f27828c = new g.c() { // from class: com.android.camera2.compat.theme.custom.mm.top.L
            @Override // r2.g.c
            public final r2.h updateResource(int i10) {
                return TopBarUtils.lambda$getCarPanningItemBuilder$49(c2311m, i10);
            }
        };
        return aVar;
    }

    @JacocoIgnore(ignore = false, key = "isSupportedCclock", type = 2)
    public static g.a getCclockExtraItemBuilder() {
        final C1302i c1302i = (C1302i) Z.a.a().v(C1302i.class);
        g.a aVar = new g.a();
        aVar.f27827a = 215;
        aVar.b = GravityCompat.END;
        aVar.f27828c = new g.c() { // from class: com.android.camera2.compat.theme.custom.mm.top.V
            @Override // r2.g.c
            public final r2.h updateResource(int i10) {
                return TopBarUtils.lambda$getCclockExtraItemBuilder$66(c1302i, i10);
            }
        };
        aVar.e = new N2.a(c1302i, 2);
        return aVar;
    }

    public static g.a getCineMasterItemBuilder(int i10) {
        int i11 = i10 == 164 ? GravityCompat.START : GravityCompat.END;
        g.a aVar = new g.a();
        aVar.f27827a = 145;
        aVar.b = i11;
        aVar.f27828c = new C1646z(0);
        aVar.e = new com.android.camera2.compat.theme.custom.mm.cinemaster.j(1);
        return aVar;
    }

    public static g.a getCinematicAspectRatioItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 251;
        aVar.f27828c = new E(1);
        aVar.e = new F(1);
        return aVar;
    }

    public static g.a getCloseItemBuilder(int i10) {
        int i11 = i10 == 164 ? GravityCompat.START : GravityCompat.END;
        g.a aVar = new g.a();
        aVar.f27827a = 217;
        aVar.b = i11;
        aVar.f27828c = new C1642x(0);
        aVar.e = new c1.g(2);
        return aVar;
    }

    @JacocoIgnore(ignore = false, key = "isCloseFocusSupport", type = 2)
    public static g.a getCloseObjectFocusItemBuilder() {
        g.a aVar = new g.a();
        aVar.b = GravityCompat.START;
        aVar.f27827a = 530;
        aVar.f27828c = new C1632s(2);
        aVar.e = new Ya.d(3);
        return aVar;
    }

    @JacocoIgnore(ignore = false, key = "isSupportCvType", type = 0)
    public static g.a getCvTypeItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 190;
        aVar.b = GravityCompat.END;
        aVar.f27828c = new G(0);
        aVar.e = new com.android.camera.features.mode.capture.z(1);
        return aVar;
    }

    @JacocoIgnore(ignore = false, key = "isSupportDollyZoom", type = 0)
    public static g.a getDollyZoomUseGuideItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 179;
        aVar.b = GravityCompat.START;
        aVar.f27828c = new C1640w(0);
        aVar.e = new com.android.camera.features.mode.capture.y(1);
        return aVar;
    }

    public static g.a getEisItemBuilder() {
        g.a aVar = new g.a();
        aVar.b = GravityCompat.START;
        aVar.f27827a = 160;
        aVar.f27828c = new Y(0);
        aVar.e = new O(1);
        return aVar;
    }

    public static g.a getEquipTopItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 265;
        aVar.b = GravityCompat.END;
        aVar.e = new H1.e(5);
        aVar.f27828c = new C1632s(3);
        return aVar;
    }

    @JacocoIgnore(ignore = false, key = "isSupportPresentationDisplay", type = 0)
    private static String getEspDisplayContentDescriptString() {
        StringBuilder sb2 = new StringBuilder();
        Context context = Global.getContext();
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        sb2.append(context.getString(C3594c.d() ? R.string.fiy : R.string.g6z));
        sb2.append(", ");
        sb2.append(Global.getContext().getString(com.android.camera.data.data.j.I() ? R.string.et8 : R.string.eqs));
        return sb2.toString();
    }

    @JacocoIgnore(ignore = false, key = "isSupportPresentationDisplay", type = 0)
    public static g.a getEspDisplayItemBuilder() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        final int i10 = (C3594c.c() || C3299k.c()) ? R.drawable.ic_config_esp_display_mode_flip : R.drawable.ic_config_esp_display_mode;
        final int i11 = (C3594c.c() || C3299k.c()) ? 0 : R.drawable.ic_extra_top_item_bg;
        g.a aVar = new g.a();
        aVar.b = GravityCompat.START;
        aVar.f27827a = 181;
        aVar.f27828c = new g.c() { // from class: com.android.camera2.compat.theme.custom.mm.top.U
            @Override // r2.g.c
            public final r2.h updateResource(int i12) {
                return TopBarUtils.lambda$getEspDisplayItemBuilder$25(i10, i11, i12);
            }
        };
        aVar.e = new V1.j(3);
        return aVar;
    }

    @JacocoIgnore(ignore = false, key = "isSupportSplitInner", type = 0)
    private static int getExtraTopBarGravity() {
        if (!C3290b.N()) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (!C3594c.c()) {
                return GravityCompat.START;
            }
        }
        return 2722;
    }

    public static g.a getFlashItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 193;
        aVar.b = GravityCompat.START;
        aVar.f27828c = new C1646z(3);
        aVar.e = new com.android.camera2.compat.theme.custom.mm.cinemaster.j(3);
        return aVar;
    }

    @JacocoForceIgnore
    public static g.a getFlipItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 236;
        aVar.b = GravityCompat.START;
        aVar.f27828c = new L1.a(1);
        aVar.e = new O1.w(2);
        return aVar;
    }

    @JacocoIgnore(ignore = false, key = "isFlipPhone", type = 0)
    public static g.a getFlipSwitchItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = UnknownRecord.BITMAP_00E9;
        aVar.b = GravityCompat.START;
        aVar.f27828c = new C1646z(1);
        aVar.e = new com.android.camera2.compat.theme.custom.mm.cinemaster.j(2);
        return aVar;
    }

    @JacocoIgnore(ignore = false, key = "isSupportGalleryMode", type = 0)
    private static String getGalleryContentDescriptString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Global.getContext().getString(R.string.fnq));
        sb2.append(", ");
        sb2.append(Global.getContext().getString(Z.a.g().f20610m ? R.string.et8 : R.string.eqs));
        return sb2.toString();
    }

    public static g.a getGalleryItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 234;
        aVar.b = GravityCompat.START;
        aVar.f27828c = new C1640w(1);
        aVar.e = new com.android.camera.features.mode.capture.y(2);
        return aVar;
    }

    public static g.a getHDRItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 194;
        aVar.b = GravityCompat.END;
        aVar.f27828c = new E(2);
        aVar.e = new F(2);
        return aVar;
    }

    @JacocoIgnore(ignore = false, key = "isSupportHandGesture", type = 0)
    public static g.a getHandGestureItemBuilder() {
        g.a aVar = new g.a();
        aVar.b = GravityCompat.START;
        aVar.f27827a = 252;
        aVar.f27828c = new A(1);
        aVar.e = new com.android.camera.features.mode.capture.y(3);
        return aVar;
    }

    @Deprecated
    public static g.a getInvalidItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 176;
        aVar.f27828c = new Q(0);
        return aVar;
    }

    @JacocoIgnore(ignore = false, key = "isSupportLiveShot", type = 0)
    public static g.a getLiveShotItemBuilder(final boolean z4) {
        g.a aVar = new g.a();
        aVar.f27827a = 206;
        aVar.b = GravityCompat.END;
        aVar.f27828c = new g.c() { // from class: com.android.camera2.compat.theme.custom.mm.top.C
            @Override // r2.g.c
            public final r2.h updateResource(int i10) {
                return TopBarUtils.lambda$getLiveShotItemBuilder$53(z4, i10);
            }
        };
        aVar.e = new View.OnClickListener() { // from class: com.android.camera2.compat.theme.custom.mm.top.H
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TopBarUtils.lambda$getLiveShotItemBuilder$56(z4, view);
            }
        };
        return aVar;
    }

    @JacocoIgnore(ignore = false, key = "isSupportMicroFilm", type = 0)
    public static g.a getLiveVideoQualityItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 187;
        boolean z4 = C3593b.f29847h;
        aVar.b = C3593b.C0436b.f29857a.e.Q3() ? 17 : GravityCompat.END;
        aVar.f27828c = new D(1);
        aVar.e = new O(0);
        return aVar;
    }

    @JacocoIgnore(ignore = false, key = "isSuperMacro", type = 0)
    public static g.a getMacroModeItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 255;
        aVar.b = GravityCompat.START;
        aVar.f27828c = new C1632s(1);
        aVar.e = new ViewOnClickListenerC1634t(1);
        return aVar;
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoMasterFilter", type = 2)
    public static g.a getMasterFilterItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_R4G4B4;
        aVar.f27828c = new W(0);
        aVar.e = new X(0);
        return aVar;
    }

    public static g.a getMenuIndicatorItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 197;
        aVar.b = 17;
        aVar.f27828c = new C1636u(0);
        aVar.e = new P1.c(2);
        return aVar;
    }

    @JacocoIgnore(ignore = false, key = "isSupportMotionCaptureTip", type = 0)
    public static g.a getMotionCaptureBuilder() {
        final b0.L l8 = (b0.L) Z.a.a().v(b0.L.class);
        g.a aVar = new g.a();
        aVar.f27827a = 149;
        aVar.b = GravityCompat.START;
        aVar.e = new F1.k(l8, 4);
        aVar.f27828c = new g.c() { // from class: com.android.camera2.compat.theme.custom.mm.top.J
            @Override // r2.g.c
            public final r2.h updateResource(int i10) {
                return TopBarUtils.lambda$getMotionCaptureBuilder$41(l8, i10);
            }
        };
        return aVar;
    }

    @JacocoIgnore(ignore = false, key = "isSupportMotionDetectionEnable", type = 2)
    public static g.a getMotionDetectionItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 189;
        aVar.b = GravityCompat.START;
        aVar.f27828c = new I(1);
        aVar.e = new com.android.camera2.compat.theme.custom.mm.cinemaster.k(2);
        return aVar;
    }

    @JacocoForceIgnore
    public static g.a getMultiCamReselectItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 513;
        aVar.f27828c = new C1646z(2);
        aVar.e = new com.android.camera2.compat.theme.custom.mm.cinemaster.k(3);
        return aVar;
    }

    private static int getParameterDescriptionStringId(int i10) {
        return i10 != 169 ? i10 != 171 ? i10 != 180 ? i10 != 187 ? i10 != 225 ? i10 != 227 ? R.string.g2y : R.string.f_c : R.string.gnp : R.string.f0l : R.string.g2z : R.string.f23 : R.string.f4y;
    }

    public static g.a getParameterDescriptionTip() {
        g.a aVar = new g.a();
        aVar.f27827a = 164;
        aVar.b = getExtraTopBarGravity();
        aVar.f27828c = new C1636u(2);
        aVar.e = new P1.c(6);
        return aVar;
    }

    @JacocoIgnore(ignore = false, key = "isSupportSplitInner", type = 0)
    public static g.a getParameterResetTip() {
        g.a aVar = new g.a();
        aVar.b = getExtraTopBarGravity();
        aVar.f27827a = 148;
        aVar.f27828c = new L1.a(2);
        aVar.e = new P1.c(3);
        return aVar;
    }

    @JacocoIgnore(ignore = false, key = "isSupportPortraitRepair", type = 2)
    public static g.a getPortraitRepairItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR;
        aVar.b = GravityCompat.START;
        aVar.f27828c = new C1629q(0);
        aVar.e = new K1.b(2);
        return aVar;
    }

    public static g.a getRawItemBuilder() {
        final b0.V v2 = (b0.V) Z.a.a().v(b0.V.class);
        g.a aVar = new g.a();
        aVar.f27827a = 237;
        aVar.b = GravityCompat.END;
        aVar.f27828c = new g.c() { // from class: com.android.camera2.compat.theme.custom.mm.top.P
            @Override // r2.g.c
            public final r2.h updateResource(int i10) {
                return TopBarUtils.lambda$getRawItemBuilder$100(v2, i10);
            }
        };
        aVar.e = new H1.f(v2, 3);
        return aVar;
    }

    @NonNull
    private static String getShineContentDescriptString() {
        return Global.getContext().getString(((f0.d0) Z.a.i().v(f0.d0.class)).f21805i != 5 ? O9.f.accessibility_beauty_function_panel_on : O9.f.accessibility_filter_open_panel);
    }

    @JacocoForceIgnore
    public static g.a getShineItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 212;
        aVar.f27828c = new V1.i(1);
        aVar.e = new V1.j(2);
        return aVar;
    }

    public static g.a getSlowQualityItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 213;
        aVar.b = GravityCompat.END;
        aVar.f27828c = new r(0);
        aVar.e = new C1.b(4);
        return aVar;
    }

    public static g.a getSplitLineTip() {
        g.a aVar = new g.a();
        aVar.f27827a = 268;
        aVar.b = GravityCompat.START;
        aVar.f27832i = false;
        aVar.f27828c = new g.c() { // from class: com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.1
            @Override // r2.g.c
            public r2.h updateResource(int i10) {
                r2.h hVar = new r2.h();
                hVar.f27833a = R.drawable.ic_config_top_split;
                hVar.d = 0;
                hVar.e = 0;
                hVar.f27835f = 0;
                hVar.f27836g = null;
                hVar.f27837h = false;
                hVar.f27838i = true;
                hVar.f27839j = 0;
                hVar.f27840k = null;
                hVar.f27841l = false;
                hVar.f27842m = true;
                hVar.f27843n = true;
                hVar.b = new int[2];
                hVar.f27834c = new String[2];
                return hVar;
            }
        };
        return aVar;
    }

    @JacocoIgnore(ignore = false, key = "isSupportSuperEISOnly", type = 0)
    public static g.a getSuperEisItemBuilder() {
        g.a aVar = new g.a();
        aVar.b = GravityCompat.START;
        aVar.f27827a = 218;
        aVar.f27828c = new G(1);
        aVar.e = new com.android.camera.features.mode.capture.z(2);
        return aVar;
    }

    @JacocoIgnore(ignore = false, key = "isSupportSuperEISPro", type = 0)
    public static g.a getSuperEisProItemBuilder() {
        g.a aVar = new g.a();
        aVar.b = GravityCompat.START;
        aVar.f27827a = 165;
        aVar.f27828c = new A(0);
        aVar.e = new com.android.camera.features.mode.street.a(2);
        return aVar;
    }

    public static g.a getSwitchGalleryPreviewItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 238;
        aVar.b = GravityCompat.START;
        aVar.f27828c = new C1636u(1);
        aVar.e = new P1.c(5);
        return aVar;
    }

    @JacocoIgnore(ignore = false, key = "supportTimerBurst", type = 0)
    public static g.a getTimerBurstBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 170;
        aVar.b = GravityCompat.END;
        aVar.f27828c = new C1629q(1);
        aVar.e = new C1.b(5);
        return aVar;
    }

    public static g.a getTimerItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 226;
        aVar.b = GravityCompat.END;
        aVar.f27828c = new C1644y(1);
        aVar.e = new c1.h(2);
        return aVar;
    }

    @JacocoIgnore(ignore = false, key = "isSupportPixelModeCustomSize", type = 2)
    public static g.a getUltraPixelCustomSizeItemBuilder() {
        g.a aVar = new g.a();
        aVar.b = GravityCompat.END;
        aVar.f27827a = 254;
        aVar.f27828c = new V1.k(1);
        aVar.e = new H1.e(4);
        return aVar;
    }

    public static g.a getUltraPixelItemBuilder() {
        g.a aVar = new g.a();
        aVar.b = GravityCompat.END;
        aVar.f27827a = 209;
        aVar.f27828c = new C1642x(1);
        aVar.e = new c1.g(3);
        return aVar;
    }

    @JacocoIgnore(ignore = false, key = "isSupportUltraWideBokeh", type = 0)
    public static g.a getUltraWideBokehItemBuilder() {
        g.a aVar = new g.a();
        aVar.b = GravityCompat.START;
        aVar.f27827a = MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD;
        aVar.f27828c = new E(0);
        aVar.e = new F(0);
        return aVar;
    }

    @JacocoForceIgnore
    private static int getUseGuideContentDescriptionId(int i10) {
        if (i10 == 164) {
            return R.string.f9x;
        }
        if (i10 == 185) {
            return R.string.er7;
        }
        if (i10 == 187) {
            return R.string.f0l;
        }
        if (i10 == 204) {
            return R.string.fhn;
        }
        if (i10 == 207) {
            return R.string.glx;
        }
        if (i10 != 213) {
            return -1;
        }
        return R.string.gpl;
    }

    public static g.a getUseGuideItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 164;
        aVar.b = GravityCompat.START;
        aVar.f27828c = new G(2);
        aVar.e = new com.android.camera.features.mode.capture.z(3);
        return aVar;
    }

    @JacocoForceIgnore
    public static g.a getVVWorkspaceItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 172;
        aVar.b = GravityCompat.END;
        aVar.f27828c = new D(0);
        aVar.e = new Ya.d(2);
        return aVar;
    }

    @JacocoIgnore(ignore = false, key = "isSupportedVideoLogFormat", type = 2)
    public static g.a getVideoLogItemBuilder() {
        g.a aVar = new g.a();
        aVar.b = GravityCompat.END;
        aVar.f27827a = ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_B5G5R5T;
        aVar.f27828c = new r(1);
        aVar.e = new C1.b(6);
        return aVar;
    }

    public static g.a getVideoQualityBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 208;
        aVar.b = GravityCompat.END;
        aVar.f27828c = new C1636u(3);
        aVar.e = new P1.c(7);
        return aVar;
    }

    @JacocoIgnore(ignore = false, key = "isSupportSuperViewfinderForStreet", type = 2)
    public static g.a getViewfinderBuilder() {
        final C1305j0 c1305j0 = (C1305j0) Z.a.a().v(C1305j0.class);
        g.a aVar = new g.a();
        aVar.f27827a = 150;
        aVar.b = GravityCompat.END;
        aVar.e = new P1.c(4);
        aVar.f27828c = new g.c() { // from class: com.android.camera2.compat.theme.custom.mm.top.K
            @Override // r2.g.c
            public final r2.h updateResource(int i10) {
                return TopBarUtils.lambda$getViewfinderBuilder$36(c1305j0, i10);
            }
        };
        return aVar;
    }

    @JacocoIgnore(ignore = false, key = "isSupportSplitInner", type = 0)
    private static boolean isChangeManuallyParameters(int i10) {
        Optional<V3.B> optionalImpl = V3.B.impl();
        if (!optionalImpl.isPresent()) {
            return false;
        }
        V3.B b = optionalImpl.get();
        return com.android.camera.module.L.m(i10) ? b.ed() : b.G8();
    }

    @JacocoForceIgnore
    private static boolean isConfigMultiCamRelelect() {
        V3.V0 v02 = (V3.V0) g.a.f8386a.c(V3.V0.class);
        com.android.camera.data.data.v.g().getClass();
        return v02 != null && v02.Wa(null) != null && M0.f.f().f5072a.stream().noneMatch(new C0990d(1)) && v02.Wa(null).b();
    }

    private static boolean isHdrActivated(int i10) {
        String componentValue = ((b0.F) Z.a.a().v(b0.F.class)).getComponentValue(i10);
        Optional<U> map = V3.f1.impl().map(new C0607p0(22));
        Boolean bool = Boolean.FALSE;
        return "on".equals(componentValue) || ("normal".equals(componentValue) && ((Boolean) V3.f1.impl().map(new C0635v(19)).orElse(bool)).booleanValue()) || (TtmlNode.TEXT_EMPHASIS_AUTO.equals(componentValue) && ((Boolean) map.orElse(bool)).booleanValue());
    }

    private static boolean isIsNeedHideEspButton() {
        boolean zBooleanValue = ((Boolean) Rc.j.impl().map(new C0665b0(1)).orElse(Boolean.FALSE)).booleanValue();
        int i10 = Z.a.f().i("pref_video_recorder_switch_state", 0);
        return Z3.a.d() || Z3.a.i() || Z3.a.k() || zBooleanValue || d3.k.c() || !(i10 == 0 || (i10 & 1) == 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r2.h lambda$getAiAudioSingleItemBuilder$98(int i10) {
        C2302d c2302d = (C2302d) Z.a.i().v(C2302d.class);
        int[] iArr = new int[2];
        String[] strArr = new String[2];
        int i11 = com.android.camera.data.data.v.q(i10) ? 0 : 8;
        c2302d.getClass();
        int i12 = O9.f.pref_video_ai_audio_single;
        r2.h hVar = new r2.h();
        hVar.f27833a = R.drawable.ic_vector_config_ai_audio_single_on_mm;
        hVar.d = 0;
        hVar.e = 0;
        hVar.f27835f = i12;
        hVar.f27836g = null;
        hVar.f27837h = false;
        hVar.f27838i = true;
        hVar.f27839j = i11;
        hVar.f27840k = null;
        hVar.f27841l = false;
        hVar.f27842m = true;
        hVar.f27843n = true;
        hVar.b = iArr;
        hVar.f27834c = strArr;
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getAiAudioSingleItemBuilder$99(View view) {
        V3.B bA = V3.B.a();
        if (bA != null) {
            bA.i7(182);
        }
        V3.c1 c1VarA = V3.c1.a();
        if (c1VarA != null) {
            c1VarA.alertTopBarOperationTip("ai_audio_single", 0, R.string.gqi);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r2.h lambda$getAiAudioTrackItemBuilder$87(int i10) {
        int[] iArr = new int[2];
        String[] strArr = new String[2];
        int i11 = com.android.camera.data.data.o.A(i10) ? 0 : 8;
        r2.h hVar = new r2.h();
        hVar.f27833a = R.drawable.ic_vector_config_ai_audio_new_on_mm;
        hVar.d = 0;
        hVar.e = 0;
        hVar.f27835f = R.string.fg9;
        hVar.f27836g = null;
        hVar.f27837h = false;
        hVar.f27838i = true;
        hVar.f27839j = i11;
        hVar.f27840k = null;
        hVar.f27841l = false;
        hVar.f27842m = true;
        hVar.f27843n = true;
        hVar.b = iArr;
        hVar.f27834c = strArr;
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getAiAudioTrackItemBuilder$89(V3.e1 e1Var) {
        e1Var.updateConfigItem(2848);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getAiAudioTrackItemBuilder$91(View view) {
        V3.B.impl().ifPresent(new a2.e(24));
        V3.e1.impl().ifPresent(new C1527n(12));
        V3.c1.impl().ifPresent(new Zc.c(19));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r2.h lambda$getAiAudioZoomItemBuilder$82(int i10) {
        int[] iArr = new int[2];
        String[] strArr = new String[2];
        int i11 = com.android.camera.data.data.o.A(i10) ? 0 : 8;
        r2.h hVar = new r2.h();
        hVar.f27833a = R.drawable.dir_audio_type_zoom_shadow;
        hVar.d = 0;
        hVar.e = 0;
        hVar.f27835f = R.string.gas;
        hVar.f27836g = null;
        hVar.f27837h = false;
        hVar.f27838i = true;
        hVar.f27839j = i11;
        hVar.f27840k = null;
        hVar.f27841l = false;
        hVar.f27842m = true;
        hVar.f27843n = true;
        hVar.b = iArr;
        hVar.f27834c = strArr;
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getAiAudioZoomItemBuilder$84(V3.e1 e1Var) {
        e1Var.updateConfigItem(178);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getAiAudioZoomItemBuilder$86(View view) {
        V3.B.impl().ifPresent(new C1638v(0));
        V3.e1.impl().ifPresent(new V1.p(23));
        V3.c1.impl().ifPresent(new com.android.camera.features.mode.capture.p(19));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r2.h lambda$getAiDetectItemBuilder$130(int i10) {
        c4.j jVar = c4.i.f11670a;
        int iD0 = jVar.d0();
        int backgroundResourceId = getBackgroundResourceId(jVar.d0());
        r2.h hVar = new r2.h();
        hVar.f27833a = iD0;
        hVar.d = backgroundResourceId;
        hVar.e = 0;
        hVar.f27835f = R.string.gdw;
        hVar.f27836g = null;
        hVar.f27837h = false;
        hVar.f27838i = true;
        hVar.f27839j = 0;
        hVar.f27840k = null;
        hVar.f27841l = false;
        hVar.f27842m = true;
        hVar.f27843n = true;
        hVar.b = new int[2];
        hVar.f27834c = new String[2];
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$getAiDetectItemBuilder$131(View view) {
        com.android.camera.features.mode.capture.A.b();
        G4.a.f("ai_detect_changed", null, null, "none");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r2.h lambda$getAiSceneItemBuilder$19(int i10) {
        Optional<V3.e1> optionalImpl = V3.e1.impl();
        int currentAiResId = optionalImpl.isPresent() ? optionalImpl.get().getCurrentAiResId() : R.drawable.ic_new_ai_scene_off_mm;
        int[] iArr = new int[2];
        String[] strArr = new String[2];
        int i11 = com.android.camera.data.data.h.g(i10) ? 0 : 8;
        int i12 = com.android.camera.data.data.h.g(i10) ? R.string.eq3 : R.string.eq2;
        r2.h hVar = new r2.h();
        hVar.f27833a = currentAiResId;
        hVar.d = 0;
        hVar.e = 0;
        hVar.f27835f = i12;
        hVar.f27836g = null;
        hVar.f27837h = false;
        hVar.f27838i = true;
        hVar.f27839j = i11;
        hVar.f27840k = null;
        hVar.f27841l = false;
        hVar.f27842m = true;
        hVar.f27843n = true;
        hVar.b = iArr;
        hVar.f27834c = strArr;
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getAiSceneItemBuilder$20(View view) {
        V3.B bA = V3.B.a();
        if (bA != null) {
            bA.i7(201);
        }
        V3.c1 c1VarA = V3.c1.a();
        if (c1VarA != null) {
            c1VarA.alertTopBarOperationTip("ai", 0, R.string.gqk);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r2.h lambda$getBackItemBuilder$21(int i10) {
        c4.j jVar = c4.i.f11670a;
        int iQ = jVar.Q();
        int backgroundResourceId = getBackgroundResourceId(jVar.Q());
        r2.h hVar = new r2.h();
        hVar.f27833a = iQ;
        hVar.d = backgroundResourceId;
        hVar.e = 0;
        hVar.f27835f = R.string.ftg;
        hVar.f27836g = null;
        hVar.f27837h = false;
        hVar.f27838i = true;
        hVar.f27839j = 0;
        hVar.f27840k = null;
        hVar.f27841l = false;
        hVar.f27842m = true;
        hVar.f27843n = true;
        hVar.b = new int[2];
        hVar.f27834c = new String[2];
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getBackItemBuilder$22(View view) {
        V3.B bA = V3.B.a();
        if (bA != null) {
            bA.i7(217);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$getBackgroundResourceId$141(Boolean bool) {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r2.h lambda$getBeautyModeItemBuilder$50(int i10) {
        C1300h c1300h = (C1300h) ((C2784a.C0314a) Z.a.h()).a().v(C1300h.class);
        if (c1300h.isEmpty()) {
            return null;
        }
        int[] iArr = new int[2];
        String[] strArr = new String[2];
        com.android.camera.data.data.d dVarH = c1300h.h();
        int i11 = dVarH != null ? dVarH.f12793c : -1;
        com.android.camera.data.data.d dVarH2 = c1300h.h();
        int backgroundResourceId = getBackgroundResourceId(dVarH2 != null ? dVarH2.e : -1);
        com.android.camera.data.data.d dVarH3 = c1300h.h();
        int i12 = dVarH3 != null ? dVarH3.f12799k : -1;
        r2.h hVar = new r2.h();
        hVar.f27833a = i11;
        hVar.d = backgroundResourceId;
        hVar.e = 0;
        hVar.f27835f = i12;
        hVar.f27836g = null;
        hVar.f27837h = false;
        hVar.f27838i = false;
        hVar.f27839j = 0;
        hVar.f27840k = null;
        hVar.f27841l = false;
        hVar.f27842m = true;
        hVar.f27843n = true;
        hVar.b = iArr;
        hVar.f27834c = strArr;
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getBeautyModeItemBuilder$52(View view) {
        V3.e1.impl().ifPresent(new C0739x(view, 15));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getCarPanningItemBuilder$46(C2311m c2311m, V3.B b) {
        b.qe(c2311m.getComponentValue(c2311m.getCurrentMode()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$getCarPanningItemBuilder$47(C2311m c2311m, V3.c1 c1Var) {
        String componentValue = c2311m.getComponentValue(c2311m.getCurrentMode());
        componentValue.getClass();
        c1Var.alertTopBarOperationTip("car_panning_capture", 0, !componentValue.equals(com.android.camera.data.data.c.VALUE_ON) ? !componentValue.equals(com.android.camera.data.data.c.VALUE_OFF) ? null : c2311m.d : c2311m.f21900c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$getCarPanningItemBuilder$48(C2311m c2311m, View view) {
        if (C0628t2.f402f.d && view != null) {
            view.postDelayed(new N(view, 0), 400L);
        }
        c2311m.setComponentValue(c2311m.getCurrentMode(), !c2311m.isSwitchOn(c2311m.getCurrentMode()) ? com.android.camera.data.data.c.VALUE_ON : com.android.camera.data.data.c.VALUE_OFF);
        V3.B.impl().ifPresent(new A.T0(c2311m, 15));
        V3.c1.impl().ifPresent(new H2(c2311m, 20));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r2.h lambda$getCarPanningItemBuilder$49(C2311m c2311m, int i10) {
        int[] iArr = new int[2];
        String[] strArr = new String[2];
        int iH = c2311m.h();
        com.android.camera.data.data.d dVarG = c2311m.g();
        String str = dVarG != null ? dVarG.f12810v : "null";
        int iY = c4.i.f11670a.Y(c2311m.isSwitchOn(c2311m.getCurrentMode()));
        if (iY == 0) {
            iY = 0;
        }
        r2.h hVar = new r2.h();
        hVar.f27833a = iH;
        hVar.d = 0;
        hVar.e = iY;
        hVar.f27835f = 0;
        hVar.f27836g = str;
        hVar.f27837h = false;
        hVar.f27838i = true;
        hVar.f27839j = 0;
        hVar.f27840k = null;
        hVar.f27841l = false;
        hVar.f27842m = true;
        hVar.f27843n = true;
        hVar.b = iArr;
        hVar.f27834c = strArr;
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r2.h lambda$getCclockExtraItemBuilder$66(C1302i c1302i, int i10) {
        int[] iArr = new int[2];
        String[] strArr = new String[2];
        String componentValue = c1302i.getComponentValue(i10);
        componentValue.getClass();
        int i11 = !componentValue.equals(SessionDescription.SUPPORTED_SDP_VERSION) ? !componentValue.equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE) ? 0 : O9.c.ic_video_cclock_topbar_on : O9.c.ic_video_cclock_topbar_off;
        String componentValue2 = c1302i.getComponentValue(i10);
        componentValue2.getClass();
        int i12 = !componentValue2.equals(SessionDescription.SUPPORTED_SDP_VERSION) ? !componentValue2.equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE) ? 0 : O9.e.cclock_topbar_on : O9.e.cclock_topbar_off;
        if (i12 == 0) {
            i12 = 0;
        }
        int i13 = c1302i.isSwitchOn(c1302i.f11291f) ? R.string.f7s : R.string.f7r;
        r2.h hVar = new r2.h();
        hVar.f27833a = i11;
        hVar.d = 0;
        hVar.e = i12;
        hVar.f27835f = i13;
        hVar.f27836g = null;
        hVar.f27837h = false;
        hVar.f27838i = true;
        hVar.f27839j = 0;
        hVar.f27840k = null;
        hVar.f27841l = false;
        hVar.f27842m = true;
        hVar.f27843n = true;
        hVar.b = iArr;
        hVar.f27834c = strArr;
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$getCclockExtraItemBuilder$68(C1302i c1302i, V3.c1 c1Var) {
        e0.q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        if (c1302i.f11293h) {
            return;
        }
        boolean zG = com.android.camera.data.data.j.G(iB);
        c1Var.alertTopBarOperationTip("cclock", 0, zG ? R.string.f7s : R.string.f7r);
        G4.a.f("attr_cinelook", Boolean.valueOf(zG), null, "top_bar");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getCclockExtraItemBuilder$69(C1302i c1302i, View view) {
        V3.e1.impl().ifPresent(new W1(view, 11));
        V3.c1.impl().ifPresent(new A3.B(c1302i, 21));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r2.h lambda$getCineMasterItemBuilder$112(int i10) {
        r2.h hVar = new r2.h();
        hVar.f27833a = R.drawable.ic_vector_cine_popup_connect_view_mm;
        hVar.d = 0;
        hVar.e = 0;
        hVar.f27835f = R.string.fe5;
        hVar.f27836g = null;
        hVar.f27837h = false;
        hVar.f27838i = true;
        hVar.f27839j = 0;
        hVar.f27840k = null;
        hVar.f27841l = false;
        hVar.f27842m = true;
        hVar.f27843n = true;
        hVar.b = new int[2];
        hVar.f27834c = new String[2];
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getCineMasterItemBuilder$114(View view) {
        V3.B.impl().ifPresent(new com.android.camera.features.mode.capture.i(16));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r2.h lambda$getCinematicAspectRatioItemBuilder$1(int i10) {
        boolean zX = com.android.camera.data.data.v.x(i10);
        int[] iArr = new int[2];
        String[] strArr = new String[2];
        int i11 = zX ? R.drawable.ic_cinematic_on : R.drawable.ic_cinematic_off;
        int i12 = zX ? R.raw.top_anim_cinematic_on : R.raw.top_anim_cinematic_off;
        if (i12 == 0) {
            i12 = 0;
        }
        int i13 = zX ? R.string.et0 : R.string.esz;
        r2.h hVar = new r2.h();
        hVar.f27833a = i11;
        hVar.d = 0;
        hVar.e = i12;
        hVar.f27835f = i13;
        hVar.f27836g = null;
        hVar.f27837h = zX;
        hVar.f27838i = true;
        hVar.f27839j = 0;
        hVar.f27840k = null;
        hVar.f27841l = false;
        hVar.f27842m = true;
        hVar.f27843n = true;
        hVar.b = iArr;
        hVar.f27834c = strArr;
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getCinematicAspectRatioItemBuilder$2(View view) {
        V3.B bA = V3.B.a();
        if (bA != null) {
            bA.i7(251);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r2.h lambda$getCloseItemBuilder$122(int i10) {
        r2.h hVar = new r2.h();
        hVar.f27833a = R.drawable.ic_new_config_mode_close;
        hVar.d = 0;
        hVar.e = 0;
        hVar.f27835f = R.string.ftg;
        hVar.f27836g = null;
        hVar.f27837h = false;
        hVar.f27838i = true;
        hVar.f27839j = 0;
        hVar.f27840k = null;
        hVar.f27841l = false;
        hVar.f27842m = true;
        hVar.f27843n = true;
        hVar.b = new int[2];
        hVar.f27834c = new String[2];
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getCloseItemBuilder$123(View view) {
        V3.B bA = V3.B.a();
        if (bA != null) {
            bA.i7(217);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r2.h lambda$getCloseObjectFocusItemBuilder$92(int i10) {
        int[] iArr = new int[2];
        String[] strArr = new String[2];
        int i11 = com.android.camera.data.data.v.C(i10) ? 0 : 8;
        C2318u c2318u = (C2318u) Z.a.i().v(C2318u.class);
        int i12 = c2318u.isSwitchOn(c2318u.getCurrentMode()) ? O9.f.close_focus_tips_switch_on : O9.f.close_focus_tips_switch_off;
        r2.h hVar = new r2.h();
        hVar.f27833a = R.drawable.ic_vector_config_close_focus_top_mm;
        hVar.d = 0;
        hVar.e = 0;
        hVar.f27835f = i12;
        hVar.f27836g = null;
        hVar.f27837h = false;
        hVar.f27838i = true;
        hVar.f27839j = i11;
        hVar.f27840k = null;
        hVar.f27841l = false;
        hVar.f27842m = true;
        hVar.f27843n = true;
        hVar.b = iArr;
        hVar.f27834c = strArr;
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getCloseObjectFocusItemBuilder$94(V3.e1 e1Var) {
        e1Var.updateConfigItem(530);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$getCloseObjectFocusItemBuilder$97(View view) {
        if (C0628t2.f402f.d && view != null) {
            view.postDelayed(new T(view, 0), 400L);
        }
        V3.e1.impl().ifPresent(new V1.p(24));
        V3.B.impl().ifPresent(new Vc.a(29));
        V3.c1.impl().ifPresent(new com.android.camera.features.mode.capture.f(18));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r2.h lambda$getCvTypeItemBuilder$30(int i10) {
        C1329w c1329w = (C1329w) ((C2784a.C0314a) Z.a.h()).a().v(C1329w.class);
        if (c1329w.isEmpty()) {
            return null;
        }
        int[] iArr = new int[2];
        String[] strArr = new String[2];
        com.android.camera.data.data.d dVarH = c1329w.h();
        int i11 = dVarH != null ? dVarH.f12793c : -1;
        com.android.camera.data.data.d dVarH2 = c1329w.h();
        int backgroundResourceId = getBackgroundResourceId(dVarH2 != null ? dVarH2.e : -1);
        com.android.camera.data.data.d dVarH3 = c1329w.h();
        int i12 = dVarH3 != null ? dVarH3.f12799k : -1;
        r2.h hVar = new r2.h();
        hVar.f27833a = i11;
        hVar.d = backgroundResourceId;
        hVar.e = 0;
        hVar.f27835f = i12;
        hVar.f27836g = null;
        hVar.f27837h = false;
        hVar.f27838i = false;
        hVar.f27839j = 0;
        hVar.f27840k = null;
        hVar.f27841l = false;
        hVar.f27842m = true;
        hVar.f27843n = true;
        hVar.b = iArr;
        hVar.f27834c = strArr;
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$getCvTypeItemBuilder$31(View view) {
        V3.e1 e1VarA = V3.e1.a();
        if (e1VarA != null) {
            e1VarA.onCvClick(view);
        }
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_common";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.b(new H4.c());
        iVar.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r2.h lambda$getDollyZoomUseGuideItemBuilder$128(int i10) {
        r2.h hVar = new r2.h();
        hVar.f27833a = R.drawable.ic_config_clone_use_guide_mm;
        hVar.d = 0;
        hVar.e = 0;
        hVar.f27835f = R.string.er8;
        hVar.f27836g = null;
        hVar.f27837h = false;
        hVar.f27838i = true;
        hVar.f27839j = 0;
        hVar.f27840k = null;
        hVar.f27841l = false;
        hVar.f27842m = true;
        hVar.f27843n = true;
        hVar.b = new int[2];
        hVar.f27834c = new String[2];
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$getDollyZoomUseGuideItemBuilder$129(View view) {
        V3.E e = (V3.E) g.a.f8386a.c(V3.E.class);
        if (e != null) {
            e.onGuideClicked();
        }
        V3.B bA = V3.B.a();
        if (bA != null) {
            bA.i7(179);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r2.h lambda$getEisItemBuilder$75(int i10) {
        boolean zC0 = com.android.camera.data.data.h.C0();
        Resources resources = Global.getApplication().getResources();
        String string = resources.getString(zC0 ? R.string.er6 : R.string.er5, resources.getString(R.string.g_y));
        int[] iArr = new int[2];
        String[] strArr = new String[2];
        int iC = c4.i.f11670a.C(zC0);
        if (iC == 0) {
            iC = 0;
        }
        r2.h hVar = new r2.h();
        hVar.f27833a = 0;
        hVar.d = 0;
        hVar.e = iC;
        hVar.f27835f = 0;
        hVar.f27836g = string;
        hVar.f27837h = false;
        hVar.f27838i = true;
        hVar.f27839j = 0;
        hVar.f27840k = null;
        hVar.f27841l = false;
        hVar.f27842m = true;
        hVar.f27843n = true;
        hVar.b = iArr;
        hVar.f27834c = strArr;
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getEisItemBuilder$77(View view) {
        V3.e1.impl().ifPresent(new S(view, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getEquipTopItemBuilder$43(View view) {
        V3.B.impl().ifPresent(new V3.i1(23));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r2.h lambda$getEquipTopItemBuilder$44(int i10) {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.D();
        r2.h hVar = new r2.h();
        hVar.f27833a = R.drawable.ic_vector_config_equip_street;
        hVar.d = 0;
        hVar.e = 0;
        hVar.f27835f = R.string.gsr;
        hVar.f27836g = null;
        hVar.f27837h = false;
        hVar.f27838i = true;
        hVar.f27839j = 8;
        hVar.f27840k = null;
        hVar.f27841l = false;
        hVar.f27842m = false;
        hVar.f27843n = true;
        hVar.b = new int[2];
        hVar.f27834c = new String[2];
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r2.h lambda$getEspDisplayItemBuilder$25(int i10, int i11, int i12) {
        boolean zIsIsNeedHideEspButton = isIsNeedHideEspButton();
        int[] iArr = new int[2];
        String[] strArr = new String[2];
        boolean zI = com.android.camera.data.data.j.I();
        int backgroundResourceId = getBackgroundResourceId(i11);
        String espDisplayContentDescriptString = getEspDisplayContentDescriptString();
        int i13 = zIsIsNeedHideEspButton ? 8 : 0;
        r2.h hVar = new r2.h();
        hVar.f27833a = i10;
        hVar.d = backgroundResourceId;
        hVar.e = 0;
        hVar.f27835f = 0;
        hVar.f27836g = espDisplayContentDescriptString;
        hVar.f27837h = zI;
        hVar.f27838i = true;
        hVar.f27839j = i13;
        hVar.f27840k = null;
        hVar.f27841l = false;
        hVar.f27842m = true;
        hVar.f27843n = true;
        hVar.b = iArr;
        hVar.f27834c = strArr;
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$getEspDisplayItemBuilder$27(View view) {
        if (C0628t2.f402f.d && view != null) {
            view.postDelayed(new com.android.camera.fragment.beauty.y(view, 1), 400L);
        }
        V3.B bA = V3.B.a();
        if (bA != null) {
            bA.i7(181);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r2.h lambda$getFlashItemBuilder$10(int i10) {
        b0.D d = (b0.D) Z.a.a().v(b0.D.class);
        if (d.isEmpty()) {
            return null;
        }
        String string = Global.getContext().getString(d.w(i10));
        if (d.getComponentValue(i10).equals("104")) {
            StringBuilder sbI = A3.H2.i(string, ab.b);
            sbI.append(Global.getContext().getString(R.string.ere));
            string = sbI.toString();
        }
        boolean z4 = d.z(i10);
        int iV = d.v(i10);
        boolean zY = d.y(i10);
        boolean zM = Y.a.f10219f.m();
        r2.h hVar = new r2.h();
        hVar.f27833a = iV;
        hVar.d = 0;
        hVar.e = 0;
        hVar.f27835f = 0;
        hVar.f27836g = string;
        hVar.f27837h = z4;
        hVar.f27838i = true;
        hVar.f27839j = 0;
        hVar.f27840k = null;
        hVar.f27841l = zY;
        hVar.f27842m = true;
        hVar.f27843n = zM;
        hVar.b = new int[2];
        hVar.f27834c = new String[2];
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getFlashItemBuilder$12(View view) {
        V3.e1.impl().ifPresent(new S(view, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r2.h lambda$getFlipItemBuilder$134(int i10) {
        int[] iArr = new int[2];
        String[] strArr = new String[2];
        boolean z4 = Z.a.g().f20612o;
        int backgroundResourceId = getBackgroundResourceId(R.drawable.ic_extra_top_item_bg);
        String galleryContentDescriptString = getGalleryContentDescriptString();
        int i11 = (Z3.a.d() || Z3.a.i()) ? 8 : 0;
        r2.h hVar = new r2.h();
        hVar.f27833a = R.drawable.ic_config_gallery_mode;
        hVar.d = backgroundResourceId;
        hVar.e = 0;
        hVar.f27835f = 0;
        hVar.f27836g = galleryContentDescriptString;
        hVar.f27837h = z4;
        hVar.f27838i = true;
        hVar.f27839j = i11;
        hVar.f27840k = null;
        hVar.f27841l = false;
        hVar.f27842m = true;
        hVar.f27843n = true;
        hVar.b = iArr;
        hVar.f27834c = strArr;
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getFlipItemBuilder$135(View view) {
        V3.B bA = V3.B.a();
        if (bA != null) {
            bA.i7(236);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r2.h lambda$getFlipSwitchItemBuilder$132(int i10) {
        int[] iArr = new int[2];
        String[] strArr = new String[2];
        int i11 = Z.a.g().f20613p ? R.drawable.ic_config_switch_flip_preview_down : R.drawable.ic_config_switch_flip_preview_up;
        String string = Global.getContext().getString(R.string.goz);
        r2.h hVar = new r2.h();
        hVar.f27833a = i11;
        hVar.d = 0;
        hVar.e = 0;
        hVar.f27835f = 0;
        hVar.f27836g = string;
        hVar.f27837h = false;
        hVar.f27838i = true;
        hVar.f27839j = 0;
        hVar.f27840k = null;
        hVar.f27841l = false;
        hVar.f27842m = true;
        hVar.f27843n = true;
        hVar.b = iArr;
        hVar.f27834c = strArr;
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getFlipSwitchItemBuilder$133(View view) {
        V3.B bA = V3.B.a();
        if (bA != null) {
            bA.i7(UnknownRecord.BITMAP_00E9);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r2.h lambda$getGalleryItemBuilder$3(int i10) {
        int[] iArr = new int[2];
        String[] strArr = new String[2];
        boolean z4 = Z.a.g().f20610m;
        String galleryContentDescriptString = getGalleryContentDescriptString();
        int i11 = (Z3.a.d() || Z3.a.i()) ? 8 : 0;
        r2.h hVar = new r2.h();
        hVar.f27833a = R.drawable.ic_config_gallery_mode;
        hVar.d = 0;
        hVar.e = 0;
        hVar.f27835f = 0;
        hVar.f27836g = galleryContentDescriptString;
        hVar.f27837h = z4;
        hVar.f27838i = true;
        hVar.f27839j = i11;
        hVar.f27840k = null;
        hVar.f27841l = false;
        hVar.f27842m = true;
        hVar.f27843n = true;
        hVar.b = iArr;
        hVar.f27834c = strArr;
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getGalleryItemBuilder$4(View view) {
        V3.B bA = V3.B.a();
        if (bA != null) {
            bA.i7(234);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r2.h lambda$getHDRItemBuilder$13(int i10) {
        b0.F f10 = (b0.F) Z.a.a().v(b0.F.class);
        if (f10.isEmpty()) {
            return null;
        }
        String componentValue = f10.getComponentValue(i10);
        int[] iArr = new int[2];
        String[] strArr = new String[2];
        boolean z4 = isHdrActivated(i10) && !com.android.camera.data.data.j.G(i10);
        int iM = f10.m(i10);
        int iN = f10.n(i10);
        int i11 = "off".equals(componentValue) ? b0.F.q() ? O9.e.top_anim_hdr_off_halo_mm : O9.e.top_anim_hdr_off_mm : "normal".equals(componentValue) ? b0.F.q() ? O9.e.top_anim_hdr_on_halo_mm : O9.e.top_anim_hdr_auto_mm : TtmlNode.TEXT_EMPHASIS_AUTO.equals(componentValue) ? b0.F.q() ? O9.e.top_anim_hdr_on_halo_mm : O9.e.top_anim_hdr_auto_mm : 0;
        if (i11 == 0) {
            i11 = 0;
        }
        boolean zG = com.android.camera.data.data.j.G(i10);
        boolean zM = Y.a.f10219f.m();
        r2.h hVar = new r2.h();
        hVar.f27833a = iM;
        hVar.d = 0;
        hVar.e = i11;
        hVar.f27835f = iN;
        hVar.f27836g = null;
        hVar.f27837h = z4;
        hVar.f27838i = true;
        hVar.f27839j = 0;
        hVar.f27840k = null;
        hVar.f27841l = zG;
        hVar.f27842m = true;
        hVar.f27843n = zM;
        hVar.b = iArr;
        hVar.f27834c = strArr;
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getHDRItemBuilder$14(V3.c1 c1Var) {
        c1Var.alertRecommendTipHint(0, Global.getContext().getString(R.string.f7q), com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$getHDRItemBuilder$16(View view) {
        e0.q qVarF = Z.a.f();
        if (com.android.camera.data.data.j.G(qVarF.B(qVarF.f21573r))) {
            V3.c1.impl().ifPresent(new C1615j(2));
        } else {
            V3.e1.impl().ifPresent(new A3.B(view, 20));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r2.h lambda$getHandGestureItemBuilder$63(int i10) {
        int[] iArr = new int[2];
        String[] strArr = new String[2];
        int i11 = com.android.camera.data.data.o.L() ? 0 : 8;
        String str = Global.getContext().getString(R.string.fny) + ab.b + Global.getContext().getString(R.string.et8);
        boolean zM = Y.a.f10219f.m();
        r2.h hVar = new r2.h();
        hVar.f27833a = R.drawable.ic_config_hand_gesture_mm;
        hVar.d = 0;
        hVar.e = 0;
        hVar.f27835f = 0;
        hVar.f27836g = str;
        hVar.f27837h = false;
        hVar.f27838i = true;
        hVar.f27839j = i11;
        hVar.f27840k = null;
        hVar.f27841l = false;
        hVar.f27842m = true;
        hVar.f27843n = zM;
        hVar.b = iArr;
        hVar.f27834c = strArr;
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getHandGestureItemBuilder$64(V3.e1 e1Var) {
        e1Var.updateConfigItem(252);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getHandGestureItemBuilder$65(View view) {
        V3.B bA = V3.B.a();
        if (bA != null) {
            bA.i7(252);
        }
        V3.e1.impl().ifPresent(new V3.i1(24));
        V3.c1 c1VarA = V3.c1.a();
        if (c1VarA != null) {
            c1VarA.alertTopBarOperationTip("hand_gesture", 0, R.string.gr_);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r2.h lambda$getInvalidItemBuilder$0(int i10) {
        r2.h hVar = new r2.h();
        hVar.f27833a = 0;
        hVar.d = 0;
        hVar.e = 0;
        hVar.f27835f = 0;
        hVar.f27836g = null;
        hVar.f27837h = false;
        hVar.f27838i = true;
        hVar.f27839j = 0;
        hVar.f27840k = null;
        hVar.f27841l = false;
        hVar.f27842m = true;
        hVar.f27843n = true;
        hVar.b = new int[2];
        hVar.f27834c = new String[2];
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static r2.h lambda$getLiveShotItemBuilder$53(boolean z4, int i10) {
        int i11;
        if (!com.android.camera.data.data.j.L()) {
            boolean z7 = C3593b.f29847h;
            i11 = !C3593b.C0436b.f29857a.e.Z1() ? 0 : 8;
        }
        b0.G g2 = (b0.G) Z.a.a().v(b0.G.class);
        boolean zBooleanValue = ((Boolean) T3.a.impl().map(new C0586l(7)).orElse(Boolean.FALSE)).booleanValue();
        int[] iArr = new int[2];
        String[] strArr = new String[2];
        boolean zL = com.android.camera.data.data.j.L();
        g2.getClass();
        c4.j jVar = c4.i.f11670a;
        int iL = jVar.L(zL);
        int i12 = com.android.camera.data.data.j.L() ? R.string.eqd : R.string.eqc;
        boolean zM = Y.a.f10219f.m();
        int iF = jVar.f(com.android.camera.data.data.j.L(), zBooleanValue);
        if (iF == 0) {
            iF = 0;
        }
        boolean z10 = z4 || g2.f11210a;
        r2.h hVar = new r2.h();
        hVar.f27833a = iL;
        hVar.d = 0;
        hVar.e = iF;
        hVar.f27835f = i12;
        hVar.f27836g = null;
        hVar.f27837h = false;
        hVar.f27838i = true;
        hVar.f27839j = i11;
        hVar.f27840k = null;
        hVar.f27841l = z10;
        hVar.f27842m = true;
        hVar.f27843n = zM;
        hVar.b = iArr;
        hVar.f27834c = strArr;
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getLiveShotItemBuilder$55(V3.c1 c1Var) {
        c1Var.alertTopBarOperationTip("live_shot", 0, com.android.camera.data.data.j.L() ? R.string.grd : R.string.grc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$getLiveShotItemBuilder$56(boolean z4, View view) {
        if (((b0.G) Z.a.a().v(b0.G.class)).f11210a || z4) {
            return;
        }
        if (C0628t2.f402f.d && view != null) {
            view.postDelayed(new V1.l(view, 2), 400L);
        }
        V3.B bA = V3.B.a();
        if (bA != null) {
            bA.i7(206);
        }
        V3.e1 e1VarA = V3.e1.a();
        if (e1VarA != null) {
            e1VarA.updateConfigItem(206);
        }
        V3.c1.impl().ifPresent(new com.android.camera.features.mode.capture.j(21));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r2.h lambda$getLiveVideoQualityItemBuilder$126(int i10) {
        d0.g gVar = (d0.g) Z.a.g().v(d0.g.class);
        int[] iArr = {gVar.getValueSelectedDrawable(i10), c4.i.f11670a.U("", true)};
        int[] iArr2 = {iArr[0], iArr[1]};
        String[] strArr = {gVar.getValueDisplayStringNotFromResource(i10), gVar.h(i10)};
        String[] strArr2 = {strArr[0], strArr[1]};
        boolean zM = Y.a.f10219f.m();
        r2.h hVar = new r2.h();
        hVar.f27833a = 0;
        hVar.d = 0;
        hVar.e = 0;
        hVar.f27835f = 0;
        hVar.f27836g = null;
        hVar.f27837h = false;
        hVar.f27838i = true;
        hVar.f27839j = 0;
        hVar.f27840k = null;
        hVar.f27841l = false;
        hVar.f27842m = true;
        hVar.f27843n = zM;
        hVar.b = iArr2;
        hVar.f27834c = strArr2;
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getLiveVideoQualityItemBuilder$127(View view) {
        int id2 = view.getId();
        V3.e1 e1VarA = V3.e1.a();
        if (e1VarA == null || id2 != 1) {
            return;
        }
        e1VarA.onMiLiveVideoQualityClick(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r2.h lambda$getMacroModeItemBuilder$57(int i10) {
        int i11;
        f0.Y y10 = (f0.Y) Z.a.i().v(f0.Y.class);
        if (y10 == null) {
            return null;
        }
        String str = y10.e;
        if (str.equals(com.android.camera.data.data.c.VALUE_ON)) {
            y10.getComponentValue(i10).equals(com.android.camera.data.data.c.VALUE_OFF);
        }
        if (str.equals("AUTO") && y10.getComponentValue(i10).equals(com.android.camera.data.data.c.VALUE_OFF)) {
            int i12 = y10.f21775a;
        }
        int[] iArr = new int[2];
        String[] strArr = new String[2];
        boolean zG = com.android.camera.data.data.v.G(i10);
        int i13 = (com.android.camera.data.data.h.A0(i10) || ("AUTO".equals(y10.getComponentValue(i10)) && com.android.camera.data.data.v.H(i10))) ? 0 : 8;
        if (!com.android.camera.data.data.v.H(i10) || com.android.camera.data.data.v.G(i10)) {
            String componentValue = y10.getComponentValue(i10);
            i11 = com.android.camera.data.data.c.VALUE_ON.equals(componentValue) ? O9.c.ic_config_super_macro_mode_mm : "AUTO".equals(componentValue) ? O9.c.ic_config_super_macro_mode_auto_mm : com.android.camera.data.data.c.VALUE_OFF.equals(componentValue) ? O9.c.ic_config_super_macro_mode_mm : -1;
        } else {
            i11 = R.drawable.ic_config_super_macro_mode_off_mm;
        }
        int backgroundResourceId = getBackgroundResourceId(R.drawable.ic_config_super_macro_mode_mm);
        boolean z4 = i10 != 188 && y10.d && y10.isSwitchOn(i10);
        boolean z7 = C3593b.f29847h;
        C3593b.C0436b.f29857a.Y();
        int i14 = z4 ? O9.f.accessibility_macro_on : O9.f.accessibility_macro_off;
        r2.h hVar = new r2.h();
        hVar.f27833a = i11;
        hVar.d = backgroundResourceId;
        hVar.e = 0;
        hVar.f27835f = i14;
        hVar.f27836g = null;
        hVar.f27837h = zG;
        hVar.f27838i = true;
        hVar.f27839j = i13;
        hVar.f27840k = null;
        hVar.f27841l = false;
        hVar.f27842m = true;
        hVar.f27843n = true;
        hVar.b = iArr;
        hVar.f27834c = strArr;
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getMacroModeItemBuilder$58(View view) {
        V3.e1 e1VarA = V3.e1.a();
        if (e1VarA != null) {
            e1VarA.onMacroClick(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r2.h lambda$getMasterFilterItemBuilder$23(int i10) {
        boolean zI = com.android.camera.data.data.v.I(i10);
        int backgroundResourceId = getBackgroundResourceId(R.drawable.ic_new_effect_button_normal_mm_bg);
        r2.h hVar = new r2.h();
        hVar.f27833a = R.drawable.ic_new_effect_button_normal;
        hVar.d = backgroundResourceId;
        hVar.e = 0;
        hVar.f27835f = R.string.erk;
        hVar.f27836g = null;
        hVar.f27837h = zI;
        hVar.f27838i = true;
        hVar.f27839j = 0;
        hVar.f27840k = null;
        hVar.f27841l = false;
        hVar.f27842m = true;
        hVar.f27843n = true;
        hVar.b = new int[2];
        hVar.f27834c = new String[2];
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$getMasterFilterItemBuilder$24(View view) {
        G4.a.f("attr_click_filter_top_button", null, null, "none");
        V3.B bA = V3.B.a();
        if (bA != null) {
            bA.i7(ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_R4G4B4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ r2.h lambda$getMenuIndicatorItemBuilder$59(int i10) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$getMenuIndicatorItemBuilder$60(View view) {
        Optional<V3.D0> optionalImpl = V3.D0.impl();
        if (optionalImpl.isPresent() && optionalImpl.get().isExpanded()) {
            optionalImpl.get().Sf(true);
            return;
        }
        Optional optionalD = g.a.f8386a.d(S3.i.class);
        if (optionalD.isPresent()) {
            ((S3.i) optionalD.get()).t9();
            return;
        }
        V3.j1 j1VarA = V3.j1.a();
        if (j1VarA != null && j1VarA.isShowing()) {
            j1VarA.dismiss(2, 6);
        } else {
            InterfaceC1065d0.impl().ifPresent(new C0684g(27));
            G4.a.f("menu_more", null, "click", "none");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getMotionCaptureBuilder$38(b0.L l8, V3.B b) {
        b.Gc(l8.h(l8.getCurrentMode()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getMotionCaptureBuilder$39(b0.L l8, V3.c1 c1Var) {
        c1Var.alertTopBarOperationTip("motion_capture", 0, l8.j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$getMotionCaptureBuilder$40(b0.L l8, View view) {
        if (C0628t2.f402f.d && view != null) {
            view.postDelayed(new RunnableC0556f(view, 22), 400L);
        }
        V3.B.impl().ifPresent(new A3.B(l8, 22));
        V3.c1.impl().ifPresent(new E3.b(l8, 19));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r2.h lambda$getMotionCaptureBuilder$41(b0.L l8, int i10) {
        int[] iArr = new int[2];
        String[] strArr = new String[2];
        int i11 = l8.i();
        boolean z4 = l8.isSwitchOn(i10) && l8.f11217a;
        int iG = l8.g();
        if (iG == 0) {
            iG = 0;
        }
        r2.h hVar = new r2.h();
        hVar.f27833a = 0;
        hVar.d = 0;
        hVar.e = iG;
        hVar.f27835f = i11;
        hVar.f27836g = null;
        hVar.f27837h = z4;
        hVar.f27838i = true;
        hVar.f27839j = 0;
        hVar.f27840k = null;
        hVar.f27841l = false;
        hVar.f27842m = true;
        hVar.f27843n = true;
        hVar.b = iArr;
        hVar.f27834c = strArr;
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r2.h lambda$getMotionDetectionItemBuilder$28(int i10) {
        b0.M m4 = (b0.M) Z.a.a().v(b0.M.class);
        if (m4.isEmpty()) {
            return null;
        }
        String componentValue = m4.getComponentValue(i10);
        int[] iArr = new int[2];
        String[] strArr = new String[2];
        boolean zM = com.android.camera.data.data.j.M(i10);
        String componentValue2 = m4.getComponentValue(i10);
        int i11 = -1;
        int i12 = "off".equals(componentValue2) ? O9.c.ic_new_config_motion_detection_off : "on".equals(componentValue2) ? O9.c.ic_new_config_motion_detection_on : -1;
        String componentValue3 = m4.getComponentValue(i10);
        if ("off".equals(componentValue3)) {
            i11 = O9.f.accessibility_moiton_detection_off;
        } else if ("on".equals(componentValue3)) {
            i11 = O9.f.accessibility_moiton_detection_on;
        }
        int i13 = "off".equals(componentValue) ? O9.e.top_anim_motion_detection_off : "on".equals(componentValue) ? O9.e.top_anim_motion_detection_on : 0;
        if (i13 == 0) {
            i13 = 0;
        }
        r2.h hVar = new r2.h();
        hVar.f27833a = i12;
        hVar.d = 0;
        hVar.e = i13;
        hVar.f27835f = i11;
        hVar.f27836g = null;
        hVar.f27837h = zM;
        hVar.f27838i = true;
        hVar.f27839j = 0;
        hVar.f27840k = null;
        hVar.f27841l = false;
        hVar.f27842m = true;
        hVar.f27843n = true;
        hVar.b = iArr;
        hVar.f27834c = strArr;
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getMotionDetectionItemBuilder$29(View view) {
        V3.B bA = V3.B.a();
        if (bA != null) {
            bA.i7(189);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r2.h lambda$getMultiCamReselectItemBuilder$117(int i10) {
        int[] iArr = new int[2];
        String[] strArr = new String[2];
        int backgroundResourceId = getBackgroundResourceId(R.drawable.ic_dual_video_rechoose_mm);
        int i11 = isConfigMultiCamRelelect() ? 0 : 8;
        r2.h hVar = new r2.h();
        hVar.f27833a = R.drawable.ic_dual_video_rechoose_mm;
        hVar.d = backgroundResourceId;
        hVar.e = 0;
        hVar.f27835f = R.string.et7;
        hVar.f27836g = null;
        hVar.f27837h = false;
        hVar.f27838i = true;
        hVar.f27839j = i11;
        hVar.f27840k = null;
        hVar.f27841l = false;
        hVar.f27842m = true;
        hVar.f27843n = true;
        hVar.b = iArr;
        hVar.f27834c = strArr;
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getMultiCamReselectItemBuilder$118(View view) {
        V3.B bA = V3.B.a();
        if (bA != null) {
            bA.i7(513);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r2.h lambda$getParameterDescriptionTip$136(int i10) {
        int[] iArr = new int[2];
        String[] strArr = new String[2];
        int parameterDescriptionStringId = getParameterDescriptionStringId(i10);
        int i11 = (Z3.a.i() || Z3.a.f()) ? 8 : 0;
        r2.h hVar = new r2.h();
        hVar.f27833a = R.drawable.ic_parameter_description_entrance_normal_mm;
        hVar.d = 0;
        hVar.e = 0;
        hVar.f27835f = parameterDescriptionStringId;
        hVar.f27836g = null;
        hVar.f27837h = false;
        hVar.f27838i = true;
        hVar.f27839j = i11;
        hVar.f27840k = null;
        hVar.f27841l = false;
        hVar.f27842m = false;
        hVar.f27843n = true;
        hVar.b = iArr;
        hVar.f27834c = strArr;
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getParameterDescriptionTip$138(View view) {
        V3.B.impl().ifPresent(new Zc.c(20));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r2.h lambda$getParameterResetTip$139(int i10) {
        int i11 = (!isChangeManuallyParameters(i10) || Z3.a.i() || Z3.a.f()) ? 8 : 0;
        r2.h hVar = new r2.h();
        hVar.f27833a = R.drawable.ic_parameter_reset_normal_mm;
        hVar.d = 0;
        hVar.e = 0;
        hVar.f27835f = R.string.gl9;
        hVar.f27836g = null;
        hVar.f27837h = false;
        hVar.f27838i = true;
        hVar.f27839j = i11;
        hVar.f27840k = null;
        hVar.f27841l = false;
        hVar.f27842m = false;
        hVar.f27843n = true;
        hVar.b = new int[2];
        hVar.f27834c = new String[2];
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$getParameterResetTip$140(View view) {
        G4.a.c(167, "reset_params_click", "none");
        g.a.f8386a.d(V3.K.class).ifPresent(new Uc.b(28));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r2.h lambda$getPortraitRepairItemBuilder$120(int i10) {
        b0.O o10 = (b0.O) Z.a.a().v(b0.O.class);
        boolean zH0 = com.android.camera.data.data.h.H0();
        boolean zBooleanValue = ((Boolean) T3.a.impl().map(new C0586l(7)).orElse(Boolean.FALSE)).booleanValue();
        o10.getClass();
        int iY = c4.i.f11670a.y(zH0, zBooleanValue);
        Resources resources = Global.getApplication().getResources();
        String string = zH0 ? resources.getString(R.string.er6, resources.getString(R.string.fda)) : resources.getString(R.string.er5, resources.getString(R.string.fda));
        int[] iArr = new int[2];
        String[] strArr = new String[2];
        boolean zM = Y.a.f10219f.m();
        if (iY == 0) {
            iY = 0;
        }
        r2.h hVar = new r2.h();
        hVar.f27833a = 0;
        hVar.d = 0;
        hVar.e = iY;
        hVar.f27835f = 0;
        hVar.f27836g = string;
        hVar.f27837h = false;
        hVar.f27838i = true;
        hVar.f27839j = 0;
        hVar.f27840k = null;
        hVar.f27841l = false;
        hVar.f27842m = true;
        hVar.f27843n = zM;
        hVar.b = iArr;
        hVar.f27834c = strArr;
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$getPortraitRepairItemBuilder$121(View view) {
        Resources resources = Global.getApplication().getResources();
        view.announceForAccessibility(!com.android.camera.data.data.h.H0() ? resources.getString(R.string.er6, resources.getString(R.string.fda)) : resources.getString(R.string.er5, resources.getString(R.string.fda)));
        V3.B bA = V3.B.a();
        if (bA != null) {
            bA.i7(MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR);
        }
        G4.a.e("attr_super_clear_face", Boolean.valueOf(com.android.camera.data.data.h.H0()), "click", "top_bar");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r2.h lambda$getRawItemBuilder$100(b0.V v2, int i10) {
        int valueSelectedDrawable = v2.getValueSelectedDrawable(i10);
        String strJ = v2.j(i10);
        r2.h hVar = new r2.h();
        hVar.f27833a = valueSelectedDrawable;
        hVar.d = 0;
        hVar.e = 0;
        hVar.f27835f = 0;
        hVar.f27836g = strJ;
        hVar.f27837h = false;
        hVar.f27838i = true;
        hVar.f27839j = 0;
        hVar.f27840k = null;
        hVar.f27841l = false;
        hVar.f27842m = true;
        hVar.f27843n = true;
        hVar.b = new int[2];
        hVar.f27834c = new String[2];
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getRawItemBuilder$102(b0.V v2, View view) {
        V3.e1.impl().ifPresent(new Y1(5, v2, view));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r2.h lambda$getShineItemBuilder$17(int i10) {
        f0.d0 d0Var = (f0.d0) Z.a.i().v(f0.d0.class);
        int[] iArr = new int[2];
        String[] strArr = new String[2];
        int iD = d0Var.D(i10);
        int iD2 = d0Var.D(i10);
        int i11 = O9.c.ic_shine_off;
        if (iD2 != i11) {
            if (iD2 == O9.c.ic_new_effect_button_normal_mm || iD2 == O9.c.ic_new_effect_button_selected) {
                i11 = O9.c.ic_new_effect_button_normal_mm_bg;
            } else {
                i11 = O9.c.ic_vector_beauty_off;
                if (iD2 != i11) {
                    i11 = -1;
                }
            }
        }
        int backgroundResourceId = getBackgroundResourceId(i11);
        boolean z4 = d0Var.f21805i == 5;
        boolean zI = d0Var.i(i10);
        String shineContentDescriptString = getShineContentDescriptString();
        r2.h hVar = new r2.h();
        hVar.f27833a = iD;
        hVar.d = backgroundResourceId;
        hVar.e = 0;
        hVar.f27835f = 0;
        hVar.f27836g = shineContentDescriptString;
        hVar.f27837h = zI;
        hVar.f27838i = !z4;
        hVar.f27839j = 0;
        hVar.f27840k = null;
        hVar.f27841l = false;
        hVar.f27842m = true;
        hVar.f27843n = true;
        hVar.b = iArr;
        hVar.f27834c = strArr;
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$getShineItemBuilder$18(View view) {
        V3.B bA = V3.B.a();
        if (bA != null) {
            G4.a.f("attr_click_filter_top_button", null, null, "none");
            bA.i7(((r2.g) view.getTag()).f27820c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r2.h lambda$getSlowQualityItemBuilder$73(int i10) {
        b0.Z z4 = (b0.Z) Z.a.a().v(b0.Z.class);
        b0.Y y10 = (b0.Y) Z.a.a().v(b0.Y.class);
        int[] iArr = {z4.getValueSelectedDrawable(i10), y10.getValueSelectedDrawable(i10)};
        int[] iArr2 = {iArr[0], iArr[1]};
        String[] strArr = {z4.getValueDisplayStringNotFromResource(i10), y10.getValueDisplayStringNotFromResource(i10)};
        String[] strArr2 = {strArr[0], strArr[1]};
        r2.h hVar = new r2.h();
        hVar.f27833a = 0;
        hVar.d = 0;
        hVar.e = 0;
        hVar.f27835f = 0;
        hVar.f27836g = null;
        hVar.f27837h = false;
        hVar.f27838i = true;
        hVar.f27839j = 0;
        hVar.f27840k = null;
        hVar.f27841l = false;
        hVar.f27842m = true;
        hVar.f27843n = true;
        hVar.b = iArr2;
        hVar.f27834c = strArr2;
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getSlowQualityItemBuilder$74(View view) {
        int id2 = view.getId();
        V3.e1 e1VarA = V3.e1.a();
        if (e1VarA != null) {
            if (id2 == 1) {
                e1VarA.onSlowMotionVideoQualityClick(view);
            } else if (id2 == 2) {
                e1VarA.onSlowMotionVideoFpsClick(view);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r2.h lambda$getSuperEisItemBuilder$80(int i10) {
        int[] iArr = new int[2];
        String[] strArr = new String[2];
        int i11 = com.android.camera.data.data.v.P(i10) ? 0 : 8;
        int i12 = com.android.camera.data.data.v.P(i10) ? R.drawable.ic_config_super_eis_on_mm : R.drawable.ic_config_super_eis_off_mm;
        int i13 = com.android.camera.data.data.v.P(i10) ? R.string.ew_ : R.string.ew9;
        r2.h hVar = new r2.h();
        hVar.f27833a = i12;
        hVar.d = 0;
        hVar.e = 0;
        hVar.f27835f = i13;
        hVar.f27836g = null;
        hVar.f27837h = false;
        hVar.f27838i = true;
        hVar.f27839j = i11;
        hVar.f27840k = null;
        hVar.f27841l = false;
        hVar.f27842m = true;
        hVar.f27843n = true;
        hVar.b = iArr;
        hVar.f27834c = strArr;
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getSuperEisItemBuilder$81(View view) {
        V3.B bA = V3.B.a();
        if (bA != null) {
            bA.i7(218);
        }
        V3.c1 c1VarA = V3.c1.a();
        if (c1VarA != null) {
            c1VarA.alertTopBarOperationTip("super_eis", 0, R.string.gqq);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r2.h lambda$getSuperEisProItemBuilder$78(int i10) {
        C2291D c2291d = (C2291D) Z.a.i().v(C2291D.class);
        if (c2291d.isEmpty()) {
            return null;
        }
        int[] iArr = new int[2];
        String[] strArr = new String[2];
        int i11 = com.android.camera.data.data.v.P(i10) ? 0 : 8;
        int iH = c2291d.h(i10);
        int i12 = c2291d.i(i10);
        r2.h hVar = new r2.h();
        hVar.f27833a = iH;
        hVar.d = 0;
        hVar.e = 0;
        hVar.f27835f = i12;
        hVar.f27836g = null;
        hVar.f27837h = false;
        hVar.f27838i = true;
        hVar.f27839j = i11;
        hVar.f27840k = null;
        hVar.f27841l = false;
        hVar.f27842m = true;
        hVar.f27843n = true;
        hVar.b = iArr;
        hVar.f27834c = strArr;
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getSuperEisProItemBuilder$79(View view) {
        V3.e1 e1VarA = V3.e1.a();
        if (e1VarA != null) {
            e1VarA.onEisProClick(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r2.h lambda$getSwitchGalleryPreviewItemBuilder$5(int i10) {
        boolean z4 = Z.a.g().f20611n;
        int backgroundResourceId = getBackgroundResourceId(R.drawable.ic_config_switch_gallery_preview);
        String string = Global.getContext().getString(R.string.goz);
        boolean zM = Y.a.f10219f.m();
        r2.h hVar = new r2.h();
        hVar.f27833a = R.drawable.ic_config_switch_gallery_preview;
        hVar.d = backgroundResourceId;
        hVar.e = 0;
        hVar.f27835f = 0;
        hVar.f27836g = string;
        hVar.f27837h = z4;
        hVar.f27838i = true;
        hVar.f27839j = 0;
        hVar.f27840k = null;
        hVar.f27841l = false;
        hVar.f27842m = true;
        hVar.f27843n = zM;
        hVar.b = new int[2];
        hVar.f27834c = new String[2];
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getSwitchGalleryPreviewItemBuilder$6(View view) {
        V3.B bA = V3.B.a();
        if (bA != null) {
            bA.i7(238);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r2.h lambda$getTimerBurstBuilder$61(int i10) {
        int[] iArr = new int[2];
        String[] strArr = new String[2];
        int i11 = ((d0.d) Z.a.g().v(d0.d.class)).getComponentValue(i10).equals(com.android.camera.data.data.c.VALUE_ON) ? 0 : 8;
        boolean zM = Y.a.f10219f.m();
        r2.h hVar = new r2.h();
        hVar.f27833a = 0;
        hVar.d = 0;
        hVar.e = 0;
        hVar.f27835f = 0;
        hVar.f27836g = null;
        hVar.f27837h = false;
        hVar.f27838i = true;
        hVar.f27839j = i11;
        hVar.f27840k = null;
        hVar.f27841l = false;
        hVar.f27842m = true;
        hVar.f27843n = zM;
        hVar.b = iArr;
        hVar.f27834c = strArr;
        int iD = com.android.camera.data.data.s.d();
        String strValueOf = String.valueOf(iD);
        String str = String.format(Global.getApplication().getResources().getQuantityString(R.plurals.ep_, iD), String.valueOf(iD));
        if (((s4.e) Z.a.g().v(s4.e.class)).c()) {
            strValueOf = Global.getApplication().getString(R.string.gq2);
            str = strValueOf;
        }
        int iC = com.android.camera.data.data.s.c();
        String quantityString = Global.getApplication().getResources().getQuantityString(R.plurals.ep6, iC, Integer.valueOf(iC));
        String quantityString2 = Global.getApplication().getResources().getQuantityString(R.plurals.eom, iC, Integer.valueOf(iC));
        hVar.f27840k = B2.g(strValueOf, ";", quantityString);
        hVar.f27836g = androidx.concurrent.futures.a.g(str, quantityString2);
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getTimerBurstBuilder$62(View view) {
        V3.B bA = V3.B.a();
        if (bA != null) {
            bA.i7(249);
        }
        V3.c1 c1VarA = V3.c1.a();
        if (c1VarA != null) {
            c1VarA.alertTopBarOperationTip("timer_burst", 0, R.string.grv);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r2.h lambda$getTimerItemBuilder$7(int i10) {
        f0.l0 l0Var = (f0.l0) Z.a.i().v(f0.l0.class);
        int[] iArr = new int[2];
        String[] strArr = new String[2];
        int valueSelectedDrawable = l0Var.getValueSelectedDrawable(i10);
        int i11 = l0Var.f21898a ? true : l0Var.i() ? 0 : 8;
        int valueContentDescription = l0Var.getValueContentDescription(i10);
        boolean zM = Y.a.f10219f.m();
        r2.h hVar = new r2.h();
        hVar.f27833a = valueSelectedDrawable;
        hVar.d = 0;
        hVar.e = 0;
        hVar.f27835f = valueContentDescription;
        hVar.f27836g = null;
        hVar.f27837h = false;
        hVar.f27838i = true;
        hVar.f27839j = i11;
        hVar.f27840k = null;
        hVar.f27841l = false;
        hVar.f27842m = true;
        hVar.f27843n = zM;
        hVar.b = iArr;
        hVar.f27834c = strArr;
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getTimerItemBuilder$9(View view) {
        V3.e1.impl().ifPresent(new S(view, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r2.h lambda$getUltraPixelCustomSizeItemBuilder$106(int i10) {
        C1293d0 c1293d0 = (C1293d0) Z.a.a().v(C1293d0.class);
        Resources resources = Global.getApplication().getResources();
        boolean z4 = com.android.camera.data.data.j.X() && Z.a.i().B();
        int iP = z4 ? c4.i.f11670a.P("REARx7", true) : c1293d0.o()[0];
        int[] iArr = new int[2];
        String[] strArr = new String[2];
        String strN = z4 ? String.format(resources.getString(R.string.ewt), new Object[0]) : c1293d0.n();
        r2.h hVar = new r2.h();
        hVar.f27833a = iP;
        hVar.d = 0;
        hVar.e = 0;
        hVar.f27835f = 0;
        hVar.f27836g = strN;
        hVar.f27837h = false;
        hVar.f27838i = true;
        hVar.f27839j = 0;
        hVar.f27840k = null;
        hVar.f27841l = false;
        hVar.f27842m = true;
        hVar.f27843n = true;
        hVar.b = iArr;
        hVar.f27834c = strArr;
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$getUltraPixelCustomSizeItemBuilder$107(View view) {
        V3.B bA = V3.B.a();
        if (bA != null) {
            bA.i7(254);
        }
        Resources resources = Global.getApplication().getResources();
        String strN = (com.android.camera.data.data.j.X() && Z.a.i().B()) ? String.format(resources.getString(R.string.gs5), resources.getString(R.string.gs9)) : ((C1293d0) Z.a.a().v(C1293d0.class)).n();
        V3.c1 c1VarA = V3.c1.a();
        if (c1VarA != null) {
            c1VarA.alertTopBarOperationTip("ultra_pixel", 0, strN);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r2.h lambda$getUltraPixelItemBuilder$103(int i10) {
        C1293d0 c1293d0 = (C1293d0) Z.a.a().v(C1293d0.class);
        int valueSelectedDrawable = c1293d0.getValueSelectedDrawable(i10);
        String valueContentDescriptionStr = c1293d0.getValueContentDescriptionStr(i10);
        r2.h hVar = new r2.h();
        hVar.f27833a = valueSelectedDrawable;
        hVar.d = 0;
        hVar.e = 0;
        hVar.f27835f = 0;
        hVar.f27836g = valueContentDescriptionStr;
        hVar.f27837h = false;
        hVar.f27838i = true;
        hVar.f27839j = 0;
        hVar.f27840k = null;
        hVar.f27841l = false;
        hVar.f27842m = true;
        hVar.f27843n = true;
        hVar.b = new int[2];
        hVar.f27834c = new String[2];
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getUltraPixelItemBuilder$105(View view) {
        V3.e1.impl().ifPresent(new A.E0(view, 13));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r2.h lambda$getUltraWideBokehItemBuilder$110(int i10) {
        boolean zG = Z.a.a().g("pref_ultra_wide_bokeh_enabled", false);
        int[] iArr = new int[2];
        String[] strArr = new String[2];
        int i11 = zG ? 0 : 8;
        int i12 = zG ? R.string.eqk : R.string.eqj;
        r2.h hVar = new r2.h();
        hVar.f27833a = R.drawable.ic_ultra_wide_bokeh_mm;
        hVar.d = 0;
        hVar.e = 0;
        hVar.f27835f = i12;
        hVar.f27836g = null;
        hVar.f27837h = false;
        hVar.f27838i = true;
        hVar.f27839j = i11;
        hVar.f27840k = null;
        hVar.f27841l = false;
        hVar.f27842m = true;
        hVar.f27843n = true;
        hVar.b = iArr;
        hVar.f27834c = strArr;
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getUltraWideBokehItemBuilder$111(View view) {
        V3.B bA = V3.B.a();
        if (bA != null) {
            bA.i7(MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD);
        }
        V3.c1 c1VarA = V3.c1.a();
        if (c1VarA != null) {
            c1VarA.alertTopBarOperationTip("ultra_wide_bokeh", 0, R.string.gsa);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r2.h lambda$getUseGuideItemBuilder$115(int i10) {
        int backgroundResourceId = getBackgroundResourceId(R.drawable.ic_config_clone_use_guide_mm_bg);
        int useGuideContentDescriptionId = getUseGuideContentDescriptionId(i10);
        r2.h hVar = new r2.h();
        hVar.f27833a = R.drawable.ic_config_clone_use_guide_mm;
        hVar.d = backgroundResourceId;
        hVar.e = 0;
        hVar.f27835f = useGuideContentDescriptionId;
        hVar.f27836g = null;
        hVar.f27837h = false;
        hVar.f27838i = true;
        hVar.f27839j = 0;
        hVar.f27840k = null;
        hVar.f27841l = false;
        hVar.f27842m = true;
        hVar.f27843n = true;
        hVar.b = new int[2];
        hVar.f27834c = new String[2];
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getUseGuideItemBuilder$116(View view) {
        V3.B bA = V3.B.a();
        if (bA != null) {
            bA.i7(164);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r2.h lambda$getVVWorkspaceItemBuilder$124(int i10) {
        int backgroundResourceId = getBackgroundResourceId(R.drawable.ic_vector_workspace);
        r2.h hVar = new r2.h();
        hVar.f27833a = R.drawable.ic_vector_workspace;
        hVar.d = backgroundResourceId;
        hVar.e = 0;
        hVar.f27835f = R.string.fr8;
        hVar.f27836g = null;
        hVar.f27837h = false;
        hVar.f27838i = true;
        hVar.f27839j = 0;
        hVar.f27840k = null;
        hVar.f27841l = false;
        hVar.f27842m = true;
        hVar.f27843n = true;
        hVar.b = new int[2];
        hVar.f27834c = new String[2];
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getVVWorkspaceItemBuilder$125(View view) {
        V3.B bA = V3.B.a();
        if (bA != null) {
            bA.i7(172);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r2.h lambda$getVideoLogItemBuilder$108(int i10) {
        int[] iArr = new int[2];
        String[] strArr = new String[2];
        int i11 = com.android.camera.data.data.o.X(i10) ? 0 : 8;
        r2.h hVar = new r2.h();
        hVar.f27833a = R.drawable.ic_parameter_log_mm;
        hVar.d = 0;
        hVar.e = 0;
        hVar.f27835f = 0;
        hVar.f27836g = null;
        hVar.f27837h = false;
        hVar.f27838i = true;
        hVar.f27839j = i11;
        hVar.f27840k = null;
        hVar.f27841l = false;
        hVar.f27842m = true;
        hVar.f27843n = true;
        hVar.b = iArr;
        hVar.f27834c = strArr;
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getVideoLogItemBuilder$109(View view) {
        V3.B bA = V3.B.a();
        if (bA != null) {
            bA.i7(ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_B5G5R5T);
        }
        V3.c1 c1VarA = V3.c1.a();
        if (c1VarA != null) {
            c1VarA.alertTopBarOperationTip("video_log", 0, R.string.gre);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r2.h lambda$getVideoQualityBuilder$70(int i10) {
        C1297f0 c1297f0 = (C1297f0) Z.a.a().v(C1297f0.class);
        C1301h0 c1301h0 = c1297f0.e;
        int valueSelectedDrawable = c1301h0.getValueSelectedDrawable(i10);
        C1299g0 c1299g0 = c1297f0.f11284f;
        int[] iArr = {valueSelectedDrawable, c1299g0.getValueSelectedDrawable(i10)};
        int[] iArr2 = {iArr[0], iArr[1]};
        String[] strArr = {c1301h0.getValueDisplayStringNotFromResource(i10), c1299g0.getValueDisplayStringNotFromResource(i10)};
        String[] strArr2 = {strArr[0], strArr[1]};
        boolean zM = Y.a.f10219f.m();
        r2.h hVar = new r2.h();
        hVar.f27833a = 0;
        hVar.d = 0;
        hVar.e = 0;
        hVar.f27835f = 0;
        hVar.f27836g = null;
        hVar.f27837h = false;
        hVar.f27838i = true;
        hVar.f27839j = 0;
        hVar.f27840k = null;
        hVar.f27841l = false;
        hVar.f27842m = true;
        hVar.f27843n = zM;
        hVar.b = iArr2;
        hVar.f27834c = strArr2;
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getVideoQualityBuilder$71(int i10, View view, V3.e1 e1Var) {
        if (i10 == 1) {
            e1Var.onVideoQualityClick(view);
        } else if (i10 == 2) {
            e1Var.onVideoFpsClick(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getVideoQualityBuilder$72(View view) {
        V3.e1.impl().ifPresent(new C0726s1(view.getId(), view));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getViewfinderBuilder$34(V3.c1 c1Var) {
        c1Var.alertTopBarOperationTip("view_finder", 0, com.android.camera.data.data.j.v() ? R.string.go9 : R.string.go8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$getViewfinderBuilder$35(View view) {
        if (C0628t2.f402f.d && view != null) {
            view.postDelayed(new com.android.camera2.compat.theme.common.g(view, 1), 400L);
        }
        V3.B.impl().ifPresent(new C1615j(3));
        V3.c1.impl().ifPresent(new M(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r2.h lambda$getViewfinderBuilder$36(C1305j0 c1305j0, int i10) {
        int[] iArr = new int[2];
        String[] strArr = new String[2];
        int i11 = "-1.0".equals(c1305j0.getComponentValue(i10)) ? O9.c.ic_view_finder_off_top_mm : O9.c.ic_view_finder_on_top_mm;
        int i12 = "-1.0".equals(c1305j0.getComponentValue(i10)) ? O9.f.accessibility_viewfinder_off : O9.f.accessibility_viewfinder_on;
        int i13 = "-1.0".equals(c1305j0.getComponentValue(i10)) ? O9.e.top_anim_view_finder_off : O9.e.top_anim_view_finder_on;
        if (i13 == 0) {
            i13 = 0;
        }
        r2.h hVar = new r2.h();
        hVar.f27833a = i11;
        hVar.d = 0;
        hVar.e = i13;
        hVar.f27835f = i12;
        hVar.f27836g = null;
        hVar.f27837h = false;
        hVar.f27838i = true;
        hVar.f27839j = 0;
        hVar.f27840k = null;
        hVar.f27841l = false;
        hVar.f27842m = true;
        hVar.f27843n = true;
        hVar.b = iArr;
        hVar.f27834c = strArr;
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$isConfigMultiCamRelelect$119(f.a aVar) {
        return aVar.a() == EnumC0933z.f4626c;
    }
}
