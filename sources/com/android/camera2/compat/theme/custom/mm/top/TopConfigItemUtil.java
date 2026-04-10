package com.android.camera2.compat.theme.custom.mm.top;

import A.B2;
import A.C0542c0;
import A.C0589l2;
import A.C0591m;
import A.C0592m0;
import A.C0594m2;
import A.C0628t2;
import A.C0644w3;
import A.C0655z;
import A.H2;
import A.N2;
import A.O1;
import A.P1;
import A.W1;
import A3.C0671c2;
import A3.C0684g;
import A3.C0690h1;
import A3.C0693i0;
import A3.C0713o;
import A3.C0736w;
import A3.C0738w1;
import A3.C0739x;
import A3.C0740x0;
import A3.C0741x1;
import A3.C0745z;
import C3.C0774b;
import F1.C0863b;
import I2.C0886c;
import O1.C0967a;
import O1.C0968b;
import S3.g;
import V3.InterfaceC1065d0;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.GravityCompat;
import b0.C1288b;
import b0.C1293d0;
import b0.C1297f0;
import b0.C1299g0;
import b0.C1300h;
import b0.C1301h0;
import b0.C1312n;
import b0.C1321s;
import b0.C1323t;
import b0.C1325u;
import b0.C1329w;
import com.android.camera.R;
import com.android.camera.data.data.runing.ComponentRunningTiltValue;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.LogU;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.arcsoft.camera.wideselfie.ArcWideSelfieDef;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.mlkit.common.MlKitException;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.onetrack.util.ab;
import f0.C2291D;
import f0.C2302d;
import f0.C2308j;
import f0.C2311m;
import h0.AbstractC2668c;
import j4.C2792a;
import j6.C2797b;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Optional;
import kotlin.Metadata;
import org.apache.poi.hssf.record.UnknownRecord;
import org.apache.poi.openxml4j.opc.ContentTypes;
import r2.C3211a;
import r2.g;
import r2.h;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b \bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002J\"\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\"\u0010\u0011\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0012\u0010\u0012\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0002J\u0012\u0010\u0013\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0002J\u000e\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u000eJ\u0006\u0010\u0016\u001a\u00020\u0017J\b\u0010\u0018\u001a\u00020\u0017H\u0002J\b\u0010\u0019\u001a\u00020\u0017H\u0002J\u0006\u0010\u001a\u001a\u00020\u0017J\u0006\u0010\u001b\u001a\u00020\u0017J\u0006\u0010\u001c\u001a\u00020\u0017J\u0006\u0010\u001d\u001a\u00020\u0017J\u0006\u0010\u001e\u001a\u00020\u0017J\b\u0010\u001f\u001a\u00020\u0017H\u0002J\u0006\u0010 \u001a\u00020\u0017J\b\u0010!\u001a\u00020\u0017H\u0007J\u0006\u0010\"\u001a\u00020\u0017J\u0006\u0010#\u001a\u00020\u0017J\u0006\u0010$\u001a\u00020\u0017J\u0006\u0010%\u001a\u00020\u0017J\u0006\u0010&\u001a\u00020\u0017J\u0006\u0010'\u001a\u00020\u0017J\u0006\u0010(\u001a\u00020\u0017J\u0006\u0010)\u001a\u00020\u0017J\u0006\u0010*\u001a\u00020\u0017J\u0006\u0010+\u001a\u00020\u0017J\u000e\u0010,\u001a\u00020\u00172\u0006\u0010-\u001a\u00020.J\u0006\u0010/\u001a\u00020\u0017J\u0006\u00100\u001a\u00020\u0017J\u0006\u00101\u001a\u00020\u0017J\u0006\u00102\u001a\u00020\u0017J\b\u00103\u001a\u00020\u0017H\u0007J\u0006\u00104\u001a\u00020\u0017J\u0006\u00105\u001a\u00020\u0017J\u0006\u00106\u001a\u00020\u0017J\u0006\u00107\u001a\u00020\u0017J\b\u00108\u001a\u00020\u0017H\u0002J\u0006\u00109\u001a\u00020\u0017J\u0006\u0010:\u001a\u00020\u0017J\u0006\u0010;\u001a\u00020\u0017J\u0006\u0010<\u001a\u00020\u0017J\u0006\u0010=\u001a\u00020\u0017J\u0006\u0010>\u001a\u00020\u0017J\u0006\u0010?\u001a\u00020\u0017J\u0006\u0010@\u001a\u00020\u0017J\b\u0010A\u001a\u00020\u0017H\u0002J\b\u0010B\u001a\u00020\u0017H\u0002J\u0006\u0010C\u001a\u00020\u0017J\u0006\u0010D\u001a\u00020\u0017J\u0006\u0010E\u001a\u00020\u0017J\u0006\u0010F\u001a\u00020\u0017J\u0006\u0010G\u001a\u00020\u0017J\u0006\u0010H\u001a\u00020\u0017J\u0006\u0010I\u001a\u00020\u0017J\u0006\u0010J\u001a\u00020\u0017J\u0006\u0010K\u001a\u00020\u0017J\u0006\u0010L\u001a\u00020\u0017J\u0006\u0010M\u001a\u00020\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006N"}, d2 = {"Lcom/android/camera2/compat/theme/custom/mm/top/TopConfigItemUtil;", "", "<init>", "()V", "TAG", "", "getSupportedTimerBurstConfig", "", "Lcom/android/camera/fragment/modeui/topconfig/TopConfigItem;", "onSlowMotionVideoFpsClick", "", "v", "Landroid/view/View;", "mode", "", "type", "Lcom/android/camera2/compat/theme/custom/mm/top/ConfigItemType;", "onSlowMotionVideoQualityClick", "postDelayedHoverEnter", "showTopMenuExtra", "getTopConfigItem", "configItem", "getAiAudioSingleItemBuilder", "Lcom/android/camera/fragment/modeui/topconfig/TopConfigItem$Builder;", "getAiAudioTrackItemBuilder", "getAiAudioZoomItemBuilder", "getAiDetectItemBuilder", "getAiSceneItemBuilder", "getApertureItemBuilder", "getBeautyItemBuilder", "getBeautyModeItemBuilder", "getBlankItemBuilder", "getBackItemBuilder", "getCarPanningCaptureItemBuilder", "getCineMasterPopupItemBuilder", "getConfigEquipStreetItemBuilder", "getCustomShutterItemBuilder", "getCvTypeItemBuilder", "getDolbyVisionItemBuilder", "getEisItemBuilder", "getFlashItemBuilder", "getFriendModeItemBuilder", "getHdrItemBuilder", "getInvalidItemBuilder", "getLiveShotItemBuilder", "forceDisable", "", "getVideoLogItemBuilder", "getMasterFilterItemBuilder", "getMeterItemBuilder", "getMenuIndicatorItemBuilder", "getMimojiGifItemBuilder", "getMotionCaptureItemBuilder", "getNewMacroModeItemBuilder", "getLoficItemBuilder", "getMultiCamReselectItemBuilder", "getPrivacyWatermarkItemBuilder", "getPortraitRepairItemBuilder", "getRatioItemBuilder", "getRawItemBuilder", "getSettingItemBuilder", "getShineItemBuilder", "getSlowMotionFpsItemBuilder", "getSlowMotionQualityItemBuilder", "getSubtitleItemBuilder", "getSuperEisItemBuilder", "getSuperEisProItemBuilder", "getSuperNightVideoItemBuilder", "getTiltItemBuilder", "getTimerItemBuilder", "getTimerBurstItemBuilder", "getUltraPixelItemBuilder", "getUltraPixelXXXItemBuilder", "getVideoPrompterItemBuilder", "getVideoFpsItemBuilder", "getVideoQualityItemBuilder", "getWatermarkItemBuilder", "getWorkspaceItemBuilder", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TopConfigItemUtil {
    public static final TopConfigItemUtil INSTANCE = new TopConfigItemUtil();
    private static final String TAG = "TopConfigItemUtil";

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ConfigItemType.values().length];
            try {
                iArr[ConfigItemType.BAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ConfigItemType.MENU.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private TopConfigItemUtil() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r2.h getAiAudioSingleItemBuilder$lambda$38(int i10) {
        h.a aVar = new h.a();
        Z.a.i().t(C2302d.class).ifPresent(new W1(new C1612h0(aVar, 0), 13));
        return aVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getAiAudioSingleItemBuilder$lambda$38$lambda$36(h.a aVar, C2302d it) {
        kotlin.jvm.internal.l.f(it, "it");
        aVar.f27844a = R.drawable.ic_vector_config_ai_audio_single_on_mm;
        aVar.e = O9.f.pref_video_ai_audio_single;
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getAiAudioSingleItemBuilder$lambda$41(View view) {
        V3.B.impl().ifPresent(new W1(new Bg.p(2), 16));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getAiAudioSingleItemBuilder$lambda$41$lambda$39(V3.B configChanges) {
        kotlin.jvm.internal.l.f(configChanges, "configChanges");
        configChanges.i7(182);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3211a getAiAudioSingleItemBuilder$lambda$44(final int i10) {
        final C3211a.C0391a c0391a = new C3211a.C0391a();
        Z.a.i().t(C2302d.class).ifPresent(new A.T0(new lf.l() { // from class: com.android.camera2.compat.theme.custom.mm.top.s0
            @Override // lf.l
            public final Object invoke(Object obj) {
                return TopConfigItemUtil.getAiAudioSingleItemBuilder$lambda$44$lambda$42(c0391a, i10, (C2302d) obj);
            }
        }, 18));
        return c0391a.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getAiAudioSingleItemBuilder$lambda$44$lambda$42(C3211a.C0391a c0391a, int i10, C2302d it) {
        kotlin.jvm.internal.l.f(it, "it");
        c0391a.f27815i = C2792a.g();
        c0391a.f27812f = it.isSwitchOn(i10);
        c0391a.f27811c = O9.f.pref_video_ai_audio_single;
        c0391a.f27810a = R.drawable.ic_vector_config_ai_audio_single;
        c0391a.b = R.raw.extra_anim_ai_audio_single;
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getAiAudioSingleItemBuilder$lambda$47(View view) {
        if (C2792a.g()) {
            V3.c1.impl().ifPresent(new A.E0(new j1(0), 18));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getAiAudioSingleItemBuilder$lambda$47$lambda$45(V3.c1 p10) {
        kotlin.jvm.internal.l.f(p10, "p");
        p10.alertAiAudioMutexToastIfNeed(R.string.gge);
        return We.s.f9920a;
    }

    private final g.a getAiAudioTrackItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 2848;
        aVar.f27828c = new Y(2);
        aVar.e = new O(7);
        aVar.d = new V1.A(8);
        aVar.f27829f = new com.android.camera.features.mode.capture.y(6);
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r2.h getAiAudioTrackItemBuilder$lambda$48(int i10) {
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

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: RETURN  */
    /* JADX INFO: Access modifiers changed from: private */
    public static final void getAiAudioTrackItemBuilder$lambda$49(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3211a getAiAudioTrackItemBuilder$lambda$50(int i10) {
        boolean zG = C2792a.g();
        boolean zA = com.android.camera.data.data.o.A(i10);
        C3211a c3211a = new C3211a();
        c3211a.f27802a = R.drawable.ic_vector_config_ai_audio_track_mm;
        c3211a.b = R.raw.extra_anim_ai_audio_track_mm;
        c3211a.f27803c = R.string.fg9;
        c3211a.f27804f = null;
        c3211a.f27805g = zA;
        c3211a.f27806h = true;
        c3211a.f27807i = null;
        c3211a.d = -1;
        c3211a.e = null;
        c3211a.f27808j = zG;
        c3211a.f27809k = true;
        return c3211a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getAiAudioTrackItemBuilder$lambda$53(View view) {
        if (C2792a.g()) {
            V3.c1.impl().ifPresent(new H2(new Eg.B(5), 25));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getAiAudioTrackItemBuilder$lambda$53$lambda$51(V3.c1 p10) {
        kotlin.jvm.internal.l.f(p10, "p");
        p10.alertAiAudioMutexToastIfNeed(R.string.fg9);
        return We.s.f9920a;
    }

    private final g.a getAiAudioZoomItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 178;
        aVar.f27828c = new C1636u(5);
        aVar.e = new P1.c(9);
        aVar.d = new C0542c0(9);
        aVar.f27829f = new Ya.d(7);
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r2.h getAiAudioZoomItemBuilder$lambda$54(int i10) {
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

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: RETURN  */
    /* JADX INFO: Access modifiers changed from: private */
    public static final void getAiAudioZoomItemBuilder$lambda$55(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3211a getAiAudioZoomItemBuilder$lambda$56(int i10) {
        boolean zG = C2792a.g();
        boolean zA = com.android.camera.data.data.o.A(i10);
        C3211a c3211a = new C3211a();
        c3211a.f27802a = R.drawable.ic_vector_config_ai_audio_zoom_mm;
        c3211a.b = R.raw.extra_anim_ai_audio_zoom_mm;
        c3211a.f27803c = R.string.gas;
        c3211a.f27804f = null;
        c3211a.f27805g = zA;
        c3211a.f27806h = true;
        c3211a.f27807i = null;
        c3211a.d = -1;
        c3211a.e = null;
        c3211a.f27808j = zG;
        c3211a.f27809k = true;
        return c3211a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getAiAudioZoomItemBuilder$lambda$59(View view) {
        V3.c1.impl().ifPresent(new C0739x(new O1.h(5), 22));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getAiAudioZoomItemBuilder$lambda$59$lambda$57(V3.c1 p10) {
        kotlin.jvm.internal.l.f(p10, "p");
        p10.alertAiAudioMutexToastIfNeed(R.string.gas);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r2.h getAiDetectItemBuilder$lambda$60(int i10) {
        int iD0 = c4.i.f11670a.d0();
        r2.h hVar = new r2.h();
        hVar.f27833a = iD0;
        hVar.d = 0;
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
    public static final C3211a getAiDetectItemBuilder$lambda$62(int i10) {
        C3211a c3211a = new C3211a();
        c3211a.f27802a = 0;
        c3211a.b = 0;
        c3211a.f27803c = -1;
        c3211a.f27804f = null;
        c3211a.f27805g = false;
        c3211a.f27806h = true;
        c3211a.f27807i = null;
        c3211a.d = -1;
        c3211a.e = null;
        c3211a.f27808j = false;
        c3211a.f27809k = true;
        return c3211a;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: RETURN  */
    /* JADX INFO: Access modifiers changed from: private */
    public static final void getAiDetectItemBuilder$lambda$63(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r2.h getAiSceneItemBuilder$lambda$64(int i10) {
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

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: RETURN  */
    /* JADX INFO: Access modifiers changed from: private */
    public static final void getAiSceneItemBuilder$lambda$65(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3211a getAiSceneItemBuilder$lambda$66(int i10) {
        boolean z4 = C3593b.f29847h;
        int i11 = C3593b.C0436b.f29857a.e.c3() ? R.drawable.ic_new_ai_scene_off_top_mm_leica : R.drawable.ic_new_ai_scene_off_top_mm;
        boolean zG = com.android.camera.data.data.h.g(i10);
        C3211a c3211a = new C3211a();
        c3211a.f27802a = i11;
        c3211a.b = 0;
        c3211a.f27803c = R.string.g5l;
        c3211a.f27804f = null;
        c3211a.f27805g = zG;
        c3211a.f27806h = true;
        c3211a.f27807i = null;
        c3211a.d = -1;
        c3211a.e = null;
        c3211a.f27808j = false;
        c3211a.f27809k = true;
        return c3211a;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: RETURN  */
    /* JADX INFO: Access modifiers changed from: private */
    public static final void getAiSceneItemBuilder$lambda$67(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r2.h getApertureItemBuilder$lambda$68(int i10) {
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

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: RETURN  */
    /* JADX INFO: Access modifiers changed from: private */
    public static final void getApertureItemBuilder$lambda$69(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3211a getApertureItemBuilder$lambda$72(int i10) {
        C3211a.C0391a c0391a = new C3211a.C0391a();
        Z.a.i().t(C2308j.class).ifPresent(new C0592m0(new E0(c0391a, i10, 0), 15));
        return c0391a.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getApertureItemBuilder$lambda$72$lambda$70(C3211a.C0391a c0391a, int i10, C2308j it) {
        kotlin.jvm.internal.l.f(it, "it");
        c0391a.f27810a = it.getValueSelectedDrawable(i10);
        c0391a.f27811c = R.string.f17;
        c0391a.f27815i = !it.D();
        c0391a.e = it.getValueDisplayStringNotFromResource(i10);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getApertureItemBuilder$lambda$83(View view) {
        Z.a.i().t(C2308j.class).ifPresent(new C0739x(new C1596a0(view, 1), 17));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getApertureItemBuilder$lambda$83$lambda$81(View view, C2308j it) {
        kotlin.jvm.internal.l.f(it, "it");
        if (it.D()) {
            V3.j1.impl().ifPresent(new W1(new K2.f(3, it, view), 14));
        } else {
            V3.j1.impl().ifPresent(new C0713o(new J2.b(5), 19));
            V3.c1.impl().ifPresent(new A.N0(new V2.d(it.w(), 2), 23));
        }
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getApertureItemBuilder$lambda$83$lambda$81$lambda$73(V3.j1 p10) {
        kotlin.jvm.internal.l.f(p10, "p");
        p10.dismiss(2, 7);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getApertureItemBuilder$lambda$83$lambda$81$lambda$77(String str, V3.c1 topAlert) {
        kotlin.jvm.internal.l.f(topAlert, "topAlert");
        kotlin.jvm.internal.l.c(str);
        if (str.length() > 0) {
            V3.e1.impl().ifPresent(new P1(new C0863b(3), 15));
            topAlert.alertRecommendTipHint(0, str, com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
        }
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getApertureItemBuilder$lambda$83$lambda$81$lambda$77$lambda$75(V3.e1 p10) {
        kotlin.jvm.internal.l.f(p10, "p");
        p10.hideExtraMenu();
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getApertureItemBuilder$lambda$83$lambda$81$lambda$79(C2308j c2308j, View view, V3.j1 p10) {
        kotlin.jvm.internal.l.f(p10, "p");
        p10.xa(c2308j, view, 3392);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r2.h getBackItemBuilder$lambda$107(int i10) {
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

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: RETURN  */
    /* JADX INFO: Access modifiers changed from: private */
    public static final void getBackItemBuilder$lambda$108(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r2.h getBeautyItemBuilder$lambda$84(int i10, int i11, int i12, int i13) {
        int[] iArr = new int[2];
        String[] strArr = new String[2];
        if (i11 == 0) {
            i11 = 0;
        }
        r2.h hVar = new r2.h();
        hVar.f27833a = i10;
        hVar.d = 0;
        hVar.e = i11;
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
    public static final void getBeautyItemBuilder$lambda$90(View view) {
        V3.B.impl().ifPresent(new E3.b(new C0968b(5), 20));
        Z.a.i().t(f0.d0.class).ifPresent(new A.T0(new O1.l(3), 19));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getBeautyItemBuilder$lambda$90$lambda$85(V3.B configChanges) {
        kotlin.jvm.internal.l.f(configChanges, "configChanges");
        configChanges.i7(UnknownRecord.PHONETICPR_00EF);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getBeautyItemBuilder$lambda$90$lambda$88(f0.d0 it) {
        kotlin.jvm.internal.l.f(it, "it");
        List<com.android.camera.data.data.d> listFilterShineForBeauty = MiThemeCompat.getImpl().getOperationNewTopMenu().filterShineForBeauty(it.y(), true);
        if (listFilterShineForBeauty != null && !listFilterShineForBeauty.isEmpty()) {
            it.M(listFilterShineForBeauty, 8, listFilterShineForBeauty.get(0).f12804p);
        }
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3211a getBeautyItemBuilder$lambda$91(boolean z4, int i10, int i11, int i12, int i13) {
        C3211a c3211a = new C3211a();
        c3211a.f27802a = i11;
        c3211a.b = i12;
        c3211a.f27803c = i10;
        c3211a.f27804f = null;
        c3211a.f27805g = z4;
        c3211a.f27806h = true;
        c3211a.f27807i = null;
        c3211a.d = -1;
        c3211a.e = null;
        c3211a.f27808j = false;
        c3211a.f27809k = true;
        return c3211a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getBeautyItemBuilder$lambda$95(View view) {
        Z.a.i().t(f0.d0.class).ifPresent(new P1(new C0863b(4), 19));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getBeautyItemBuilder$lambda$95$lambda$93(f0.d0 it) {
        kotlin.jvm.internal.l.f(it, "it");
        List<com.android.camera.data.data.d> listFilterShineForBeauty = MiThemeCompat.getImpl().getOperationNewTopMenu().filterShineForBeauty(it.y(), true);
        if (listFilterShineForBeauty != null && !listFilterShineForBeauty.isEmpty()) {
            it.M(listFilterShineForBeauty, 8, listFilterShineForBeauty.get(0).f12804p);
        }
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3211a getBeautyModeItemBuilder$lambda$100(int i10) {
        C3211a.C0391a c0391a = new C3211a.C0391a();
        Z.a.a().t(C1300h.class).ifPresent(new C0693i0(new C1645y0(c0391a, i10, 1), 19));
        return c0391a.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getBeautyModeItemBuilder$lambda$100$lambda$98(C3211a.C0391a c0391a, int i10, C1300h it) {
        kotlin.jvm.internal.l.f(it, "it");
        c0391a.f27811c = R.string.fd6;
        if (!it.isEmpty()) {
            c0391a.f27810a = it.getSelectedTopMenuDrawable(i10);
            com.android.camera.data.data.d dVarH = it.h();
            c0391a.d = dVarH != null ? dVarH.f12799k : -1;
        }
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getBeautyModeItemBuilder$lambda$105(View view) {
        G4.a.e("attr_beauty_type_menu", null, "click", "panel_menu");
        Z.a.a().t(C1300h.class).ifPresent(new E3.b(new C1596a0(view, 2), 24));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getBeautyModeItemBuilder$lambda$105$lambda$103(View view, C1300h it) {
        kotlin.jvm.internal.l.f(it, "it");
        V3.j1.impl().ifPresent(new W1(new K2.f(2, it, view), 12));
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getBeautyModeItemBuilder$lambda$105$lambda$103$lambda$101(C1300h c1300h, View view, V3.j1 p10) {
        kotlin.jvm.internal.l.f(p10, "p");
        p10.xa(c1300h, view, 188);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r2.h getBeautyModeItemBuilder$lambda$96(int i10) {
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

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: RETURN  */
    /* JADX INFO: Access modifiers changed from: private */
    public static final void getBeautyModeItemBuilder$lambda$97(View view) {
    }

    private final g.a getBlankItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 216;
        aVar.f27828c = new C1629q(2);
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r2.h getBlankItemBuilder$lambda$106(int i10) {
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
    public static final r2.h getCarPanningCaptureItemBuilder$lambda$111(int i10) {
        h.a aVar = new h.a();
        Z.a.i().t(C2311m.class).ifPresent(new A.H0(new B0(aVar, 2), 21));
        return aVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getCarPanningCaptureItemBuilder$lambda$111$lambda$109(h.a aVar, C2311m component) {
        kotlin.jvm.internal.l.f(component, "component");
        aVar.getClass();
        aVar.f27844a = component.h();
        com.android.camera.data.data.d dVarG = component.g();
        aVar.f27846f = dVarG != null ? dVarG.f12810v : "null";
        int iY = c4.i.f11670a.Y(component.isSwitchOn(component.getCurrentMode()));
        if (iY != 0) {
            aVar.d = iY;
        }
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getCarPanningCaptureItemBuilder$lambda$118(View view) {
        INSTANCE.postDelayedHoverEnter(view);
        Z.a.i().t(C2311m.class).ifPresent(new C0736w(new O1.f(2), 28));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getCarPanningCaptureItemBuilder$lambda$118$lambda$116(C2311m component) {
        kotlin.jvm.internal.l.f(component, "component");
        int currentMode = component.getCurrentMode();
        component.setComponentValue(currentMode, !component.isSwitchOn(currentMode) ? com.android.camera.data.data.c.VALUE_ON : com.android.camera.data.data.c.VALUE_OFF);
        V3.B.impl().ifPresent(new C0693i0(new C1645y0(component, currentMode, 0), 18));
        V3.c1.impl().ifPresent(new C0745z(new Bg.n(component, 5), 21));
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getCarPanningCaptureItemBuilder$lambda$118$lambda$116$lambda$112(C2311m c2311m, int i10, V3.B configChanges) {
        kotlin.jvm.internal.l.f(configChanges, "configChanges");
        configChanges.qe(c2311m.getComponentValue(i10));
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getCarPanningCaptureItemBuilder$lambda$118$lambda$116$lambda$114(C2311m c2311m, V3.c1 it) {
        kotlin.jvm.internal.l.f(it, "it");
        String componentValue = c2311m.getComponentValue(c2311m.getCurrentMode());
        componentValue.getClass();
        it.alertTopBarOperationTip("car_panning_capture", 0, !componentValue.equals(com.android.camera.data.data.c.VALUE_ON) ? !componentValue.equals(com.android.camera.data.data.c.VALUE_OFF) ? null : c2311m.d : c2311m.f21900c);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3211a getCarPanningCaptureItemBuilder$lambda$119(int i10) {
        C3211a c3211a = new C3211a();
        c3211a.f27802a = 0;
        c3211a.b = 0;
        c3211a.f27803c = -1;
        c3211a.f27804f = null;
        c3211a.f27805g = false;
        c3211a.f27806h = true;
        c3211a.f27807i = null;
        c3211a.d = -1;
        c3211a.e = null;
        c3211a.f27808j = false;
        c3211a.f27809k = true;
        return c3211a;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: RETURN  */
    /* JADX INFO: Access modifiers changed from: private */
    public static final void getCarPanningCaptureItemBuilder$lambda$120(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r2.h getCineMasterPopupItemBuilder$lambda$121(int i10) {
        int iX = c4.i.f11670a.X();
        com.android.camera.data.data.v.w();
        r2.h hVar = new r2.h();
        hVar.f27833a = iX;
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
    public static final void getCineMasterPopupItemBuilder$lambda$124(View view) {
        V3.B.impl().ifPresent(new A.N0(new C0774b(5), 28));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getCineMasterPopupItemBuilder$lambda$124$lambda$122(V3.B c6) {
        kotlin.jvm.internal.l.f(c6, "c");
        c6.i7(145);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3211a getCineMasterPopupItemBuilder$lambda$125(int i10) {
        c4.j jVar = c4.i.f11670a;
        boolean zW = com.android.camera.data.data.v.w();
        int iX = jVar.X();
        com.android.camera.data.data.v.w();
        C3211a c3211a = new C3211a();
        c3211a.f27802a = iX;
        c3211a.b = 0;
        c3211a.f27803c = R.string.fe5;
        c3211a.f27804f = null;
        c3211a.f27805g = zW;
        c3211a.f27806h = true;
        c3211a.f27807i = null;
        c3211a.d = -1;
        c3211a.e = null;
        c3211a.f27808j = false;
        c3211a.f27809k = true;
        return c3211a;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: RETURN  */
    /* JADX INFO: Access modifiers changed from: private */
    public static final void getCineMasterPopupItemBuilder$lambda$126(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r2.h getConfigEquipStreetItemBuilder$lambda$128(int i10) {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.D();
        int iQ = c4.i.f11670a.q();
        r2.h hVar = new r2.h();
        hVar.f27833a = iQ;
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
    public static final Boolean getConfigEquipStreetItemBuilder$lambda$128$lambda$127(lf.l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getConfigEquipStreetItemBuilder$lambda$131(View view) {
        V3.B.impl().ifPresent(new H2(new Eg.B(6), 27));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getConfigEquipStreetItemBuilder$lambda$131$lambda$129(V3.B configChanges) {
        kotlin.jvm.internal.l.f(configChanges, "configChanges");
        configChanges.bd(160, true);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3211a getConfigEquipStreetItemBuilder$lambda$133(int i10) {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.D();
        C3211a c3211a = new C3211a();
        c3211a.f27802a = 0;
        c3211a.b = 0;
        c3211a.f27803c = -1;
        c3211a.f27804f = null;
        c3211a.f27805g = false;
        c3211a.f27806h = true;
        c3211a.f27807i = null;
        c3211a.d = -1;
        c3211a.e = null;
        c3211a.f27808j = false;
        c3211a.f27809k = true;
        return c3211a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean getConfigEquipStreetItemBuilder$lambda$133$lambda$132(lf.l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: RETURN  */
    /* JADX INFO: Access modifiers changed from: private */
    public static final void getConfigEquipStreetItemBuilder$lambda$134(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r2.h getCustomShutterItemBuilder$lambda$135(int i10) {
        int[] iArr = new int[2];
        String[] strArr = new String[2];
        c4.j jVar = c4.i.f11670a;
        boolean z4 = !TextUtils.equals(com.android.camera.data.data.o.u(), "custom_shutter_default");
        int iH = jVar.H();
        int iR = jVar.r(z4);
        if (iR == 0) {
            iR = 0;
        }
        r2.h hVar = new r2.h();
        hVar.f27833a = iH;
        hVar.d = 0;
        hVar.e = iR;
        hVar.f27835f = R.string.gfw;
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
    public static final void getCustomShutterItemBuilder$lambda$136(View view) {
        INSTANCE.showTopMenuExtra(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3211a getCustomShutterItemBuilder$lambda$137(int i10) {
        String strU = com.android.camera.data.data.o.u();
        boolean zEquals = TextUtils.equals(strU, "custom_shutter_default");
        boolean zI = !zEquals;
        if (!zEquals) {
            String strF = com.android.camera.data.data.o.f(strU);
            if (!TextUtils.isEmpty(strF)) {
                String path = Uri.parse(strF).getPath();
                kotlin.jvm.internal.l.c(path);
                zI = Xb.t.i(path);
            }
        }
        c4.j jVar = c4.i.f11670a;
        int iH = jVar.H();
        int iR = jVar.r(zI);
        C3211a c3211a = new C3211a();
        c3211a.f27802a = iH;
        c3211a.b = iR;
        c3211a.f27803c = R.string.gfw;
        c3211a.f27804f = null;
        c3211a.f27805g = zI;
        c3211a.f27806h = true;
        c3211a.f27807i = null;
        c3211a.d = -1;
        c3211a.e = null;
        c3211a.f27808j = false;
        c3211a.f27809k = true;
        return c3211a;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: RETURN  */
    /* JADX INFO: Access modifiers changed from: private */
    public static final void getCustomShutterItemBuilder$lambda$138(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r2.h getCvTypeItemBuilder$lambda$141(int i10) {
        h.a aVar = new h.a();
        Z.a.a().t(C1329w.class).ifPresent(new C0655z(new Za.c(aVar, 1), 29));
        return aVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getCvTypeItemBuilder$lambda$141$lambda$139(h.a aVar, C1329w it) {
        kotlin.jvm.internal.l.f(it, "it");
        if (!it.isEmpty()) {
            aVar.f27848h = false;
            com.android.camera.data.data.d dVarH = it.h();
            aVar.f27844a = dVarH != null ? dVarH.f12793c : -1;
            com.android.camera.data.data.d dVarH2 = it.h();
            aVar.e = dVarH2 != null ? dVarH2.f12799k : -1;
        }
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getCvTypeItemBuilder$lambda$144(View view) {
        V3.e1.impl().ifPresent(new H2(new C1628p0(view, 0), 22));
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
    public static final We.s getCvTypeItemBuilder$lambda$144$lambda$142(View view, V3.e1 p10) {
        kotlin.jvm.internal.l.f(p10, "p");
        p10.onCvClick(view);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3211a getCvTypeItemBuilder$lambda$147(int i10) {
        C3211a.C0391a c0391a = new C3211a.C0391a();
        c0391a.f27811c = R.string.fd_;
        Z.a.a().t(C1329w.class).ifPresent(new C0736w(new C1639v0(c0391a, i10, 1), 26));
        return c0391a.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getCvTypeItemBuilder$lambda$147$lambda$145(C3211a.C0391a c0391a, int i10, C1329w it) {
        kotlin.jvm.internal.l.f(it, "it");
        if (!it.isEmpty()) {
            c0391a.f27810a = it.getSelectedTopMenuDrawable(i10);
            com.android.camera.data.data.d dVarH = it.h();
            c0391a.d = dVarH != null ? dVarH.f12799k : -1;
            List<com.android.camera.data.data.d> items = it.getItems();
            kotlin.jvm.internal.l.e(items, "getItems(...)");
            for (com.android.camera.data.data.d dVar : items) {
                if (!SessionDescription.SUPPORTED_SDP_VERSION.equals(dVar.f12804p)) {
                    dVar.f12807s = it.j(i10);
                }
            }
        }
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getCvTypeItemBuilder$lambda$152(View view) {
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_common";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.b(new H4.c());
        iVar.d();
        Z.a.a().t(C1329w.class).ifPresent(new C0741x1(new B0(view, 0), 28));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getCvTypeItemBuilder$lambda$152$lambda$150(View view, C1329w it) {
        kotlin.jvm.internal.l.f(it, "it");
        V3.j1.impl().ifPresent(new A.K0(new N2.d(2, it, view), 24));
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getCvTypeItemBuilder$lambda$152$lambda$150$lambda$148(C1329w c1329w, View view, V3.j1 p10) {
        kotlin.jvm.internal.l.f(p10, "p");
        p10.xa(c1329w, view, 190);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r2.h getDolbyVisionItemBuilder$lambda$153(int i10) {
        int[] iArr = new int[2];
        String[] strArr = new String[2];
        int iJ = c4.i.f11670a.J(com.android.camera.data.data.h.b1());
        if (iJ == 0) {
            iJ = 0;
        }
        r2.h hVar = new r2.h();
        hVar.f27833a = 0;
        hVar.d = 0;
        hVar.e = iJ;
        hVar.f27835f = R.string.gg7;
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
    public static final void getDolbyVisionItemBuilder$lambda$156(View view) {
        V3.B.impl().ifPresent(new C0741x1(new C0968b(4), 25));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getDolbyVisionItemBuilder$lambda$156$lambda$154(V3.B p10) {
        kotlin.jvm.internal.l.f(p10, "p");
        p10.i7(2850);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3211a getDolbyVisionItemBuilder$lambda$157(int i10) {
        int iJ = c4.i.f11670a.J(com.android.camera.data.data.h.b1());
        boolean zB1 = com.android.camera.data.data.h.b1();
        C3211a c3211a = new C3211a();
        c3211a.f27802a = 0;
        c3211a.b = iJ;
        c3211a.f27803c = R.string.gg7;
        c3211a.f27804f = null;
        c3211a.f27805g = zB1;
        c3211a.f27806h = true;
        c3211a.f27807i = null;
        c3211a.d = -1;
        c3211a.e = null;
        c3211a.f27808j = false;
        c3211a.f27809k = false;
        return c3211a;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: RETURN  */
    /* JADX INFO: Access modifiers changed from: private */
    public static final void getDolbyVisionItemBuilder$lambda$158(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r2.h getEisItemBuilder$lambda$159(int i10) {
        int[] iArr = new int[2];
        String[] strArr = new String[2];
        boolean zC0 = com.android.camera.data.data.h.C0();
        Resources resources = Global.getApplication().getResources();
        String string = resources.getString(zC0 ? R.string.er6 : R.string.er5, resources.getString(R.string.g_y));
        kotlin.jvm.internal.l.e(string, "getString(...)");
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
    public static final void getEisItemBuilder$lambda$162(View view) {
        V3.e1.impl().ifPresent(new C0693i0(new Z(view, 0), 16));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getEisItemBuilder$lambda$162$lambda$160(View view, V3.e1 p10) {
        kotlin.jvm.internal.l.f(p10, "p");
        p10.onEisClick(view);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3211a getEisItemBuilder$lambda$163(int i10) {
        int iC = c4.i.f11670a.C(com.android.camera.data.data.h.C0());
        C3211a c3211a = new C3211a();
        c3211a.f27802a = 0;
        c3211a.b = iC;
        c3211a.f27803c = -1;
        c3211a.f27804f = null;
        c3211a.f27805g = false;
        c3211a.f27806h = true;
        c3211a.f27807i = null;
        c3211a.d = -1;
        c3211a.e = null;
        c3211a.f27808j = false;
        c3211a.f27809k = true;
        return c3211a;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: RETURN  */
    /* JADX INFO: Access modifiers changed from: private */
    public static final void getEisItemBuilder$lambda$164(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r2.h getFlashItemBuilder$lambda$167(int i10) {
        h.a aVar = new h.a();
        Z.a.a().t(b0.D.class).ifPresent(new A.T0(new C1624n0(i10, aVar), 17));
        return aVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getFlashItemBuilder$lambda$167$lambda$165(int i10, h.a aVar, b0.D it) {
        kotlin.jvm.internal.l.f(it, "it");
        if (!it.isEmpty()) {
            String string = Global.getContext().getString(it.w(i10));
            kotlin.jvm.internal.l.e(string, "getString(...)");
            if ("104".equals(it.getComponentValue(i10))) {
                string = B2.g(string, ab.b, Global.getContext().getString(R.string.ere));
            }
            MiThemeCompat.getImpl().getOperationNewTopMenu().setFlashIconTopBarBuilderResource(aVar, it, i10);
            aVar.f27847g = it.z(i10);
            aVar.f27846f = string;
            aVar.f27850j = it.y(i10);
            aVar.f27851k = Y.a.f10219f.m();
            aVar.f27849i = 0;
            aVar.a();
        }
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getFlashItemBuilder$lambda$170(View view) {
        V3.e1.impl().ifPresent(new C0745z(new C1631r0(view, 1), 25));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getFlashItemBuilder$lambda$170$lambda$168(View view, V3.e1 p10) {
        kotlin.jvm.internal.l.f(p10, "p");
        p10.onFlashClick(view);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3211a getFlashItemBuilder$lambda$173(int i10) {
        C3211a.C0391a c0391a = new C3211a.C0391a();
        Z.a.a().t(b0.D.class).ifPresent(new C0655z(new G0(i10, c0391a, 1), 28));
        return c0391a.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getFlashItemBuilder$lambda$173$lambda$171(int i10, C3211a.C0391a c0391a, b0.D it) {
        kotlin.jvm.internal.l.f(it, "it");
        if (!it.isEmpty()) {
            boolean z4 = ("108".equals(it.getComponentValue(i10)) || it.y(i10)) ? false : true;
            MiThemeCompat.getImpl().getOperationNewTopMenu().setFlashIconMenuBuilderResource(c0391a, it, i10);
            c0391a.f27811c = it.f11183g ? O9.f.config_name_front_flash : O9.f.config_name_flash;
            c0391a.f27812f = it.z(i10);
            c0391a.f27815i = it.y(i10);
            c0391a.d = it.w(i10);
            c0391a.f27813g = z4;
        }
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getFlashItemBuilder$lambda$176(View view) {
        V3.j1.impl().ifPresent(new A.T0(new V0(view, 1), 22));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getFlashItemBuilder$lambda$176$lambda$174(View view, V3.j1 p10) {
        kotlin.jvm.internal.l.f(p10, "p");
        p10.onFlashClick(view);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r2.h getFriendModeItemBuilder$lambda$177(int i10) {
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

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: RETURN  */
    /* JADX INFO: Access modifiers changed from: private */
    public static final void getFriendModeItemBuilder$lambda$178(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3211a getFriendModeItemBuilder$lambda$179(int i10) {
        boolean z4 = Z.a.g().f20609l;
        C3211a c3211a = new C3211a();
        c3211a.f27802a = R.drawable.vector_drawable_friend_mode;
        c3211a.b = R.raw.extra_anim_friend_mode;
        c3211a.f27803c = R.string.fnj;
        c3211a.f27804f = null;
        c3211a.f27805g = z4;
        c3211a.f27806h = true;
        c3211a.f27807i = null;
        c3211a.d = -1;
        c3211a.e = null;
        c3211a.f27808j = false;
        c3211a.f27809k = true;
        return c3211a;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: RETURN  */
    /* JADX INFO: Access modifiers changed from: private */
    public static final void getFriendModeItemBuilder$lambda$180(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r2.h getHdrItemBuilder$lambda$185(int i10) {
        h.a aVar = new h.a();
        Z.a.a().t(b0.F.class).ifPresent(new A.N0(new f1(i10, aVar), 26));
        return aVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getHdrItemBuilder$lambda$185$lambda$183(int i10, h.a aVar, b0.F it) {
        kotlin.jvm.internal.l.f(it, "it");
        String componentValue = it.getComponentValue(i10);
        Optional<U> map = V3.f1.impl().map(new C0738w1(TopConfigItemUtil$getHdrItemBuilder$1$1$hdrTargetState$1.INSTANCE, 1));
        Boolean bool = Boolean.FALSE;
        boolean z4 = "on".equals(componentValue) || ("normal".equals(componentValue) && ((Boolean) V3.f1.impl().map(new M5.b(TopConfigItemUtil$getHdrItemBuilder$1$1$normalHdrTargetState$1.INSTANCE, 2)).orElse(bool)).booleanValue()) || (TtmlNode.TEXT_EMPHASIS_AUTO.equals(componentValue) && ((Boolean) map.orElse(bool)).booleanValue());
        if (!it.isEmpty()) {
            String componentValue2 = it.getComponentValue(i10);
            aVar.f27847g = z4 && !com.android.camera.data.data.j.G(i10);
            aVar.f27844a = it.m(i10);
            aVar.e = it.n(i10);
            int iH0 = c4.i.f11670a.h0(componentValue2);
            if (iH0 != 0) {
                aVar.d = iH0;
            }
            aVar.f27850j = com.android.camera.data.data.j.G(i10);
            aVar.f27851k = Y.a.f10219f.m();
        }
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean getHdrItemBuilder$lambda$185$lambda$183$lambda$181(lf.l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean getHdrItemBuilder$lambda$185$lambda$183$lambda$182(lf.l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getHdrItemBuilder$lambda$188(View view) {
        V3.e1.impl().ifPresent(new C0736w(new C1622m0(view, 1), 27));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getHdrItemBuilder$lambda$188$lambda$186(View view, V3.e1 it) {
        kotlin.jvm.internal.l.f(it, "it");
        it.onHdrClick(view);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3211a getHdrItemBuilder$lambda$191(int i10) {
        C3211a.C0391a c0391a = new C3211a.C0391a();
        Z.a.a().t(b0.F.class).ifPresent(new C0736w(new C1639v0(c0391a, i10, 0), 23));
        return c0391a.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getHdrItemBuilder$lambda$191$lambda$189(C3211a.C0391a c0391a, int i10, b0.F it) {
        kotlin.jvm.internal.l.f(it, "it");
        c0391a.f27811c = R.string.fd5;
        c0391a.f27812f = it.isSwitchOn(i10);
        c0391a.f27810a = it.getSelectedTopMenuDrawable(i10);
        c0391a.b = c4.i.f11670a.h0(it.getComponentValue(i10));
        c0391a.d = it.n(i10);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getHdrItemBuilder$lambda$196(View view) {
        Z.a.a().t(b0.F.class).ifPresent(new A.T0(new V0(view, 0), 21));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getHdrItemBuilder$lambda$196$lambda$194(View view, b0.F it) {
        kotlin.jvm.internal.l.f(it, "it");
        if (it.f()) {
            V3.j1.impl().ifPresent(new C0741x1(new Ng.c(2, it, view), 24));
        }
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getHdrItemBuilder$lambda$196$lambda$194$lambda$192(b0.F f10, View view, V3.j1 p10) {
        kotlin.jvm.internal.l.f(p10, "p");
        p10.xa(f10, view, 194);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r2.h getInvalidItemBuilder$lambda$197(int i10) {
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
    /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final r2.h getLiveShotItemBuilder$lambda$201(final boolean z4, int i10) {
        final int i11;
        final h.a aVar = new h.a();
        if (!com.android.camera.data.data.j.L()) {
            boolean z7 = C3593b.f29847h;
            i11 = !C3593b.C0436b.f29857a.e.Z1() ? 0 : 8;
        }
        final Boolean bool = (Boolean) T3.a.impl().map(new A2.a(TopConfigItemUtil$getLiveShotItemBuilder$1$isHaloEnable$1.INSTANCE, 3)).orElse(Boolean.FALSE);
        Z.a.a().t(b0.G.class).ifPresent(new C0741x1(new lf.l() { // from class: com.android.camera2.compat.theme.custom.mm.top.i0
            @Override // lf.l
            public final Object invoke(Object obj) {
                return TopConfigItemUtil.getLiveShotItemBuilder$lambda$201$lambda$199(aVar, i11, bool, z4, (b0.G) obj);
            }
        }, 26));
        return aVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean getLiveShotItemBuilder$lambda$201$lambda$198(lf.l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getLiveShotItemBuilder$lambda$201$lambda$199(h.a aVar, int i10, Boolean bool, boolean z4, b0.G it) {
        kotlin.jvm.internal.l.f(it, "it");
        boolean zL = com.android.camera.data.data.j.L();
        int i11 = zL ? R.string.eqd : R.string.eqc;
        aVar.f27849i = i10;
        c4.j jVar = c4.i.f11670a;
        aVar.f27844a = jVar.L(zL);
        aVar.e = i11;
        aVar.f27851k = Y.a.f10219f.m();
        kotlin.jvm.internal.l.c(bool);
        int iF = jVar.f(zL, bool.booleanValue());
        if (iF != 0) {
            aVar.d = iF;
        }
        aVar.f27850j = z4 || it.f11210a;
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getLiveShotItemBuilder$lambda$210(final boolean z4, final View view) {
        Z.a.a().t(b0.G.class).ifPresent(new E3.b(new lf.l() { // from class: com.android.camera2.compat.theme.custom.mm.top.Y0
            @Override // lf.l
            public final Object invoke(Object obj) {
                return TopConfigItemUtil.getLiveShotItemBuilder$lambda$210$lambda$208(z4, view, (b0.G) obj);
            }
        }, 23));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getLiveShotItemBuilder$lambda$210$lambda$208(boolean z4, View view, b0.G it) {
        kotlin.jvm.internal.l.f(it, "it");
        if (it.f11210a || z4) {
            return We.s.f9920a;
        }
        INSTANCE.postDelayedHoverEnter(view);
        V3.B.impl().ifPresent(new C0740x0(new O1.t(2), 21));
        V3.e1.impl().ifPresent(new A.K0(new O1.u(1), 22));
        V3.c1.impl().ifPresent(new C0693i0(new J2.c(3), 17));
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getLiveShotItemBuilder$lambda$210$lambda$208$lambda$202(V3.B configChanges) {
        kotlin.jvm.internal.l.f(configChanges, "configChanges");
        configChanges.i7(206);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getLiveShotItemBuilder$lambda$210$lambda$208$lambda$204(V3.e1 p10) {
        kotlin.jvm.internal.l.f(p10, "p");
        p10.updateConfigItem(206);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getLiveShotItemBuilder$lambda$210$lambda$208$lambda$206(V3.c1 topAlert) {
        kotlin.jvm.internal.l.f(topAlert, "topAlert");
        topAlert.alertTopBarOperationTip("live_shot", 0, com.android.camera.data.data.j.L() ? R.string.grd : R.string.grc);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3211a getLiveShotItemBuilder$lambda$213(final boolean z4, int i10) {
        final C3211a.C0391a c0391a = new C3211a.C0391a();
        Z.a.a().t(b0.G.class).ifPresent(new C0693i0(new lf.l() { // from class: com.android.camera2.compat.theme.custom.mm.top.Z0
            @Override // lf.l
            public final Object invoke(Object obj) {
                return TopConfigItemUtil.getLiveShotItemBuilder$lambda$213$lambda$211(z4, c0391a, (b0.G) obj);
            }
        }, 22));
        return c0391a.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getLiveShotItemBuilder$lambda$213$lambda$211(boolean z4, C3211a.C0391a c0391a, b0.G it) {
        kotlin.jvm.internal.l.f(it, "it");
        boolean z7 = (Z.a.g().f20609l || it.f11210a || z4) ? false : true;
        boolean zL = com.android.camera.data.data.j.L();
        c0391a.f27812f = zL;
        c0391a.f27813g = z7;
        c0391a.f27815i = !z7;
        c4.j jVar = c4.i.f11670a;
        c0391a.f27810a = jVar.L(zL);
        c0391a.b = jVar.f(zL, false);
        c0391a.f27811c = O9.f.pref_retain_live_shot;
        return We.s.f9920a;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: RETURN  */
    /* JADX INFO: Access modifiers changed from: private */
    public static final void getLiveShotItemBuilder$lambda$214(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getLoficItemBuilder$lambda$284(View view) {
        Z.a.i().t(f0.S.class).ifPresent(new C0739x(new O1.h(4), 21));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getLoficItemBuilder$lambda$284$lambda$282(f0.S it) {
        kotlin.jvm.internal.l.f(it, "it");
        it.setComponentValue(it.getCurrentMode(), it.g(it.getCurrentMode()));
        V3.B.impl().ifPresent(new H2(new Eg.B(7), 28));
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getLoficItemBuilder$lambda$284$lambda$282$lambda$280(V3.B configChanges) {
        kotlin.jvm.internal.l.f(configChanges, "configChanges");
        configChanges.Fa();
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3211a getLoficItemBuilder$lambda$287(int i10) {
        C3211a.C0391a c0391a = new C3211a.C0391a();
        Z.a.i().t(f0.S.class).ifPresent(new C0745z(new C1610g0(c0391a, i10, 1), 22));
        return c0391a.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getLoficItemBuilder$lambda$287$lambda$285(C3211a.C0391a c0391a, int i10, f0.S it) {
        kotlin.jvm.internal.l.f(it, "it");
        com.android.camera.data.data.d dVarH = it.h();
        c0391a.f27810a = dVarH != null ? dVarH.f12793c : -1;
        com.android.camera.data.data.d dVarH2 = it.h();
        c0391a.d = dVarH2 != null ? dVarH2.f12799k : -1;
        c0391a.f27812f = it.isSwitchOn(i10);
        c0391a.f27811c = R.string.fd9;
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r2.h getMasterFilterItemBuilder$lambda$221(int i10) {
        boolean zI = com.android.camera.data.data.v.I(i10);
        r2.h hVar = new r2.h();
        hVar.f27833a = R.drawable.ic_new_effect_button_normal;
        hVar.d = 0;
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
    public static final void getMasterFilterItemBuilder$lambda$224(View view) {
        V3.B.impl().ifPresent(new C0736w(new O1.f(1), 25));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getMasterFilterItemBuilder$lambda$224$lambda$222(V3.B configChanges) {
        kotlin.jvm.internal.l.f(configChanges, "configChanges");
        configChanges.i7(ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_R4G4B4);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3211a getMasterFilterItemBuilder$lambda$225(int i10) {
        C3211a c3211a = new C3211a();
        c3211a.f27802a = 0;
        c3211a.b = 0;
        c3211a.f27803c = -1;
        c3211a.f27804f = null;
        c3211a.f27805g = false;
        c3211a.f27806h = true;
        c3211a.f27807i = null;
        c3211a.d = -1;
        c3211a.e = null;
        c3211a.f27808j = false;
        c3211a.f27809k = true;
        return c3211a;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: RETURN  */
    /* JADX INFO: Access modifiers changed from: private */
    public static final void getMasterFilterItemBuilder$lambda$226(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r2.h getMenuIndicatorItemBuilder$lambda$241(int i10) {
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
    public static final void getMenuIndicatorItemBuilder$lambda$242(View view) {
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
        Optional<V3.j1> optionalImpl2 = V3.j1.impl();
        if (optionalImpl2.isPresent() && optionalImpl2.get().isShowing()) {
            optionalImpl2.get().dismiss(2, 6);
        } else {
            InterfaceC1065d0.impl().ifPresent(new C0684g(27));
            G4.a.e("menu_more", null, "click", "top_bar");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r2.h getMeterItemBuilder$lambda$229(int i10) {
        h.a aVar = new h.a();
        Z.a.a().t(b0.K.class).ifPresent(new P0(new C1618k0(aVar, i10, 2), 0));
        return aVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getMeterItemBuilder$lambda$229$lambda$227(h.a aVar, int i10, b0.K it) {
        kotlin.jvm.internal.l.f(it, "it");
        aVar.f27844a = it.getValueSelectedDrawable(i10);
        aVar.e = it.k(i10);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getMeterItemBuilder$lambda$232(View view) {
        V3.e1.impl().ifPresent(new E3.b(new U0(view, 0), 21));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getMeterItemBuilder$lambda$232$lambda$230(View view, V3.e1 p10) {
        kotlin.jvm.internal.l.f(p10, "p");
        p10.onMeterClick(view);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3211a getMeterItemBuilder$lambda$235(int i10) {
        C3211a.C0391a c0391a = new C3211a.C0391a();
        Z.a.a().t(b0.K.class).ifPresent(new A.E0(new C1618k0(c0391a, i10, 3), 16));
        return c0391a.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getMeterItemBuilder$lambda$235$lambda$233(C3211a.C0391a c0391a, int i10, b0.K it) {
        kotlin.jvm.internal.l.f(it, "it");
        c0391a.f27811c = R.string.g67;
        c0391a.f27810a = it.getSelectedTopMenuDrawable(i10);
        c0391a.d = it.k(i10);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getMeterItemBuilder$lambda$240(View view) {
        Z.a.a().t(b0.K.class).ifPresent(new C0736w(new C1622m0(view, 0), 21));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getMeterItemBuilder$lambda$240$lambda$238(View view, b0.K it) {
        kotlin.jvm.internal.l.f(it, "it");
        V3.j1.impl().ifPresent(new C0591m(new C1323t(1, it, view), 21));
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getMeterItemBuilder$lambda$240$lambda$238$lambda$236(b0.K k10, View view, V3.j1 p10) {
        kotlin.jvm.internal.l.f(p10, "p");
        p10.xa(k10, view, 214);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r2.h getMimojiGifItemBuilder$lambda$243(int i10) {
        int[] iArr = new int[2];
        String[] strArr = new String[2];
        AbstractC2668c abstractC2668cA = Z.a.d().a(Tc.v.class);
        kotlin.jvm.internal.l.e(abstractC2668cA, "get(...)");
        boolean z4 = ((Tc.v) abstractC2668cA).b(0) == 2;
        int i11 = z4 ? R.string.esv : R.string.esu;
        r2.h hVar = new r2.h();
        hVar.f27833a = R.drawable.ic_vector_new_config_gif_mm;
        hVar.d = 0;
        hVar.e = 0;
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
    public static final void getMimojiGifItemBuilder$lambda$248(View view) {
        V3.B.impl().ifPresent(new A.T0(new O1.l(4), 20));
        V3.c1.impl().ifPresent(new C0690h1(new C0886c(3), 20));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getMimojiGifItemBuilder$lambda$248$lambda$244(V3.B configChanges) {
        kotlin.jvm.internal.l.f(configChanges, "configChanges");
        configChanges.i7(162);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getMimojiGifItemBuilder$lambda$248$lambda$246(V3.c1 topAlert) {
        kotlin.jvm.internal.l.f(topAlert, "topAlert");
        AbstractC2668c abstractC2668cA = Z.a.d().a(Tc.v.class);
        kotlin.jvm.internal.l.e(abstractC2668cA, "get(...)");
        topAlert.alertTopBarOperationTip(ContentTypes.EXTENSION_GIF, 0, ((Tc.v) abstractC2668cA).b(0) == 2 ? R.string.gr9 : R.string.gr8);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3211a getMimojiGifItemBuilder$lambda$249(int i10) {
        C3211a c3211a = new C3211a();
        c3211a.f27802a = 0;
        c3211a.b = 0;
        c3211a.f27803c = -1;
        c3211a.f27804f = null;
        c3211a.f27805g = false;
        c3211a.f27806h = true;
        c3211a.f27807i = null;
        c3211a.d = -1;
        c3211a.e = null;
        c3211a.f27808j = false;
        c3211a.f27809k = true;
        return c3211a;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: RETURN  */
    /* JADX INFO: Access modifiers changed from: private */
    public static final void getMimojiGifItemBuilder$lambda$250(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r2.h getMotionCaptureItemBuilder$lambda$253(int i10) {
        h.a aVar = new h.a();
        Z.a.a().t(b0.L.class).ifPresent(new C0655z(new C1626o0(aVar, i10, 1), 26));
        return aVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getMotionCaptureItemBuilder$lambda$253$lambda$251(h.a aVar, int i10, b0.L it) {
        kotlin.jvm.internal.l.f(it, "it");
        aVar.e = it.i();
        aVar.f27847g = it.isSwitchOn(i10) && it.f11217a;
        int iG = it.g();
        if (iG != 0) {
            aVar.d = iG;
        }
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getMotionCaptureItemBuilder$lambda$260(View view) {
        INSTANCE.postDelayedHoverEnter(view);
        Z.a.a().t(b0.L.class).ifPresent(new P0(new Bg.t(4), 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getMotionCaptureItemBuilder$lambda$260$lambda$258(b0.L it) {
        kotlin.jvm.internal.l.f(it, "it");
        V3.B.impl().ifPresent(new C0592m0(new Z(it.h(it.getCurrentMode()), 3), 17));
        V3.c1.impl().ifPresent(new C0739x(new C3.a0(it, 2), 19));
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getMotionCaptureItemBuilder$lambda$260$lambda$258$lambda$254(String str, V3.B configChanges) {
        kotlin.jvm.internal.l.f(configChanges, "configChanges");
        configChanges.Gc(str);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getMotionCaptureItemBuilder$lambda$260$lambda$258$lambda$256(b0.L l8, V3.c1 topAlert) {
        kotlin.jvm.internal.l.f(topAlert, "topAlert");
        topAlert.alertTopBarOperationTip("motion_capture", 0, l8.j());
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3211a getMotionCaptureItemBuilder$lambda$263(int i10) {
        C3211a.C0391a c0391a = new C3211a.C0391a();
        Z.a.a().t(b0.L.class).ifPresent(new A3.B(new A0(c0391a, i10, 0), 24));
        return c0391a.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getMotionCaptureItemBuilder$lambda$263$lambda$261(C3211a.C0391a c0391a, int i10, b0.L it) {
        kotlin.jvm.internal.l.f(it, "it");
        c0391a.f27811c = O9.f.pref_camera_predictive_shutter_title;
        c0391a.f27812f = it.isSwitchOn(i10);
        c0391a.d = it.i();
        c0391a.b = it.g();
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getMotionCaptureItemBuilder$lambda$268(View view) {
        Z.a.a().t(b0.L.class).ifPresent(new C0592m0(new K4.q(5), 19));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getMotionCaptureItemBuilder$lambda$268$lambda$266(b0.L it) {
        kotlin.jvm.internal.l.f(it, "it");
        V3.B.impl().ifPresent(new C0713o(new i1(it.h(it.getCurrentMode()), 0), 23));
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getMotionCaptureItemBuilder$lambda$268$lambda$266$lambda$264(String str, V3.B configChanges) {
        kotlin.jvm.internal.l.f(configChanges, "configChanges");
        configChanges.Gc(str);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r2.h getMultiCamReselectItemBuilder$lambda$288(int i10) {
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

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: RETURN  */
    /* JADX INFO: Access modifiers changed from: private */
    public static final void getMultiCamReselectItemBuilder$lambda$289(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3211a getMultiCamReselectItemBuilder$lambda$290(int i10) {
        C3211a c3211a = new C3211a();
        c3211a.f27802a = 0;
        c3211a.b = 0;
        c3211a.f27803c = -1;
        c3211a.f27804f = null;
        c3211a.f27805g = false;
        c3211a.f27806h = true;
        c3211a.f27807i = null;
        c3211a.d = -1;
        c3211a.e = null;
        c3211a.f27808j = false;
        c3211a.f27809k = true;
        return c3211a;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: RETURN  */
    /* JADX INFO: Access modifiers changed from: private */
    public static final void getMultiCamReselectItemBuilder$lambda$291(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r2.h getNewMacroModeItemBuilder$lambda$271(int i10) {
        h.a aVar = new h.a();
        Z.a.i().t(f0.Y.class).ifPresent(new A.K0(new C1624n0(aVar, i10), 25));
        return aVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getNewMacroModeItemBuilder$lambda$271$lambda$269(h.a aVar, int i10, f0.Y it) {
        kotlin.jvm.internal.l.f(it, "it");
        c4.j jVar = c4.i.f11670a;
        aVar.f27844a = jVar.O();
        int iC = jVar.c(it.isSwitchOn(i10));
        if (iC != 0) {
            aVar.d = iC;
        }
        aVar.e = it.isSwitchOn(i10) ? O9.f.accessibility_open : O9.f.accessibility_closed;
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getNewMacroModeItemBuilder$lambda$276(View view) {
        Z.a.i().t(f0.Y.class).ifPresent(new C0592m0(new K4.q(4), 13));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getNewMacroModeItemBuilder$lambda$276$lambda$274(f0.Y it) {
        kotlin.jvm.internal.l.f(it, "it");
        e0.q qVarF = Z.a.f();
        V3.B.impl().ifPresent(new C0713o(new i1(it.isSwitchOn(qVarF.B(qVarF.f21573r)) ? com.android.camera.data.data.c.VALUE_OFF : com.android.camera.data.data.c.VALUE_ON, 1), 24));
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getNewMacroModeItemBuilder$lambda$276$lambda$274$lambda$272(String str, V3.B configChanges) {
        kotlin.jvm.internal.l.f(configChanges, "configChanges");
        configChanges.D0(str);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3211a getNewMacroModeItemBuilder$lambda$279(int i10) {
        C3211a.C0391a c0391a = new C3211a.C0391a();
        Z.a.i().t(f0.Y.class).ifPresent(new C0741x1(new A0(c0391a, i10, 1), 29));
        return c0391a.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getNewMacroModeItemBuilder$lambda$279$lambda$277(C3211a.C0391a c0391a, int i10, f0.Y it) {
        kotlin.jvm.internal.l.f(it, "it");
        c4.j jVar = c4.i.f11670a;
        c0391a.f27810a = jVar.O();
        c0391a.f27811c = it.g();
        c0391a.b = jVar.c(it.isSwitchOn(i10));
        c0391a.f27812f = it.isSwitchOn(i10);
        c0391a.d = it.isSwitchOn(i10) ? O9.f.accessibility_open : O9.f.accessibility_closed;
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r2.h getPortraitRepairItemBuilder$lambda$302(int i10) {
        h.a aVar = new h.a();
        Z.a.a().t(b0.O.class).ifPresent(new C0591m(new Tb.i(aVar, 2), 22));
        return aVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getPortraitRepairItemBuilder$lambda$302$lambda$300(h.a aVar, b0.O it) {
        kotlin.jvm.internal.l.f(it, "it");
        boolean zH0 = com.android.camera.data.data.h.H0();
        Boolean bool = (Boolean) T3.a.impl().map(new k1(new O1.h(6), 0)).orElse(Boolean.FALSE);
        kotlin.jvm.internal.l.c(bool);
        int iY = c4.i.f11670a.y(zH0, bool.booleanValue());
        Resources resources = Global.getApplication().getResources();
        String string = resources.getString(zH0 ? R.string.er6 : R.string.er5, resources.getString(R.string.fda));
        kotlin.jvm.internal.l.e(string, "getString(...)");
        aVar.f27846f = string;
        aVar.f27851k = Y.a.f10219f.m();
        if (iY != 0) {
            aVar.d = iY;
        }
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean getPortraitRepairItemBuilder$lambda$302$lambda$300$lambda$298(T3.a aVar) {
        return Boolean.valueOf(aVar.F6());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean getPortraitRepairItemBuilder$lambda$302$lambda$300$lambda$299(lf.l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getPortraitRepairItemBuilder$lambda$305(View view) {
        Resources resources = Global.getApplication().getResources();
        String string = resources.getString(com.android.camera.data.data.h.H0() ? R.string.er6 : R.string.er5, resources.getString(R.string.fda));
        kotlin.jvm.internal.l.e(string, "getString(...)");
        view.announceForAccessibility(string);
        V3.B.impl().ifPresent(new C0690h1(new C0886c(2), 19));
        G4.a.e("attr_super_clear_face", Boolean.valueOf(!com.android.camera.data.data.h.H0()), "click", "top_bar");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getPortraitRepairItemBuilder$lambda$305$lambda$303(V3.B p10) {
        kotlin.jvm.internal.l.f(p10, "p");
        p10.i7(MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3211a getPortraitRepairItemBuilder$lambda$306(int i10) {
        boolean zH0 = com.android.camera.data.data.h.H0();
        c4.j jVar = c4.i.f11670a;
        int iS = jVar.S();
        boolean zH02 = com.android.camera.data.data.h.H0();
        int iE0 = jVar.e0(zH0);
        C3211a c3211a = new C3211a();
        c3211a.f27802a = iS;
        c3211a.b = iE0;
        c3211a.f27803c = R.string.fda;
        c3211a.f27804f = null;
        c3211a.f27805g = zH02;
        c3211a.f27806h = true;
        c3211a.f27807i = null;
        c3211a.d = R.string.fda;
        c3211a.e = null;
        c3211a.f27808j = false;
        c3211a.f27809k = true;
        return c3211a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getPortraitRepairItemBuilder$lambda$307(View view) {
        G4.a.e("attr_super_clear_face", Boolean.valueOf(!com.android.camera.data.data.h.H0()), "click", "top_bar");
    }

    private final g.a getPrivacyWatermarkItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 163;
        aVar.b = GravityCompat.END;
        aVar.f27828c = new D(4);
        aVar.e = new Ya.d(9);
        aVar.d = new androidx.appcompat.widget.a(4);
        aVar.f27829f = new F(6);
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r2.h getPrivacyWatermarkItemBuilder$lambda$292(int i10) {
        String string = Global.getContext().getString(R.string.ets);
        kotlin.jvm.internal.l.e(string, "getString(...)");
        String string2 = C0671c2.p() ? Global.getContext().getString(R.string.et8) : Global.getContext().getString(R.string.eqs);
        kotlin.jvm.internal.l.c(string2);
        int iG = c4.i.f11670a.g();
        boolean zP = C0671c2.p();
        String strG = B2.g(string, ", ", string2);
        r2.h hVar = new r2.h();
        hVar.f27833a = iG;
        hVar.d = 0;
        hVar.e = 0;
        hVar.f27835f = 0;
        hVar.f27836g = strG;
        hVar.f27837h = zP;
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
    public static final void getPrivacyWatermarkItemBuilder$lambda$295(View view) {
        V3.B.impl().ifPresent(new A.H0(new O1.s(1), 20));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getPrivacyWatermarkItemBuilder$lambda$295$lambda$293(V3.B p10) {
        kotlin.jvm.internal.l.f(p10, "p");
        p10.i7(163);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3211a getPrivacyWatermarkItemBuilder$lambda$296(int i10) {
        boolean zP = C0671c2.p();
        int iE = c4.i.f11670a.E();
        C3211a c3211a = new C3211a();
        c3211a.f27802a = iE;
        c3211a.b = 0;
        c3211a.f27803c = R.string.fdb;
        c3211a.f27804f = null;
        c3211a.f27805g = zP;
        c3211a.f27806h = true;
        c3211a.f27807i = null;
        c3211a.d = -1;
        c3211a.e = null;
        c3211a.f27808j = false;
        c3211a.f27809k = true;
        return c3211a;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: RETURN  */
    /* JADX INFO: Access modifiers changed from: private */
    public static final void getPrivacyWatermarkItemBuilder$lambda$297(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r2.h getRatioItemBuilder$lambda$310(int i10) {
        h.a aVar = new h.a();
        Z.a.a().t(b0.U.class).ifPresent(new C0592m0(new E0(aVar, i10, 1), 20));
        return aVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getRatioItemBuilder$lambda$310$lambda$308(h.a aVar, int i10, b0.U it) {
        kotlin.jvm.internal.l.f(it, "it");
        if (!it.isEmpty()) {
            aVar.f27844a = it.getValueSelectedDrawable(i10);
            aVar.e = it.getValueContentDescription(i10);
        }
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getRatioItemBuilder$lambda$313(View view) {
        V3.e1.impl().ifPresent(new E3.b(new U0(view, 1), 22));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getRatioItemBuilder$lambda$313$lambda$311(View view, V3.e1 p10) {
        kotlin.jvm.internal.l.f(p10, "p");
        p10.onRatioClick(view);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3211a getRatioItemBuilder$lambda$317(final int i10) {
        final C3211a.C0391a c0391a = new C3211a.C0391a();
        Z.a.a().t(b0.U.class).ifPresent(new P1(new lf.l() { // from class: com.android.camera2.compat.theme.custom.mm.top.b1
            @Override // lf.l
            public final Object invoke(Object obj) {
                return TopConfigItemUtil.getRatioItemBuilder$lambda$317$lambda$315(c0391a, i10, (b0.U) obj);
            }
        }, 18));
        return c0391a.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getRatioItemBuilder$lambda$317$lambda$315(C3211a.C0391a c0391a, int i10, b0.U it) {
        kotlin.jvm.internal.l.f(it, "it");
        List<com.android.camera.data.data.d> items = it.getItems();
        kotlin.jvm.internal.l.c(items);
        for (com.android.camera.data.data.d dVar : items) {
            if (Xe.k.T(C1288b.f11254a).contains(dVar.f12804p)) {
                dVar.f12807s = Z.a.g().f20609l;
            }
        }
        c0391a.f27811c = it.getValueDisplayString(i10);
        c0391a.d = it.getValueContentDescription(i10);
        c0391a.f27810a = it.getValueSelectedDrawable(i10);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getRatioItemBuilder$lambda$322(View view) {
        Z.a.a().t(b0.U.class).ifPresent(new A.H0(new X0.c(view, 1), 18));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getRatioItemBuilder$lambda$322$lambda$320(View view, b0.U it) {
        kotlin.jvm.internal.l.f(it, "it");
        V3.j1.impl().ifPresent(new P0(new Ng.c(3, it, view), 2));
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getRatioItemBuilder$lambda$322$lambda$320$lambda$318(b0.U u10, View view, V3.j1 p10) {
        kotlin.jvm.internal.l.f(p10, "p");
        if (u10.f()) {
            p10.xa(u10, view, 210);
        }
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean getRawItemBuilder$lambda$323(b0.V v2) {
        return Boolean.valueOf(v2.f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean getRawItemBuilder$lambda$324(lf.l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r2.h getRawItemBuilder$lambda$327(int i10) {
        h.a aVar = new h.a();
        Z.a.a().t(b0.V.class).ifPresent(new g1(new C1626o0(aVar, i10, 3), 1));
        return aVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getRawItemBuilder$lambda$327$lambda$325(h.a aVar, int i10, b0.V it) {
        kotlin.jvm.internal.l.f(it, "it");
        aVar.f27849i = 0;
        aVar.f27844a = it.getValueSelectedDrawable(i10);
        aVar.f27846f = it.j(i10);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getRawItemBuilder$lambda$332(View view) {
        Z.a.a().t(b0.V.class).ifPresent(new C0690h1(new O0(view, 1), 23));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getRawItemBuilder$lambda$332$lambda$330(View view, b0.V it) {
        kotlin.jvm.internal.l.f(it, "it");
        V3.e1.impl().ifPresent(new C0690h1(new C1312n(1, it, view), 24));
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getRawItemBuilder$lambda$332$lambda$330$lambda$328(b0.V v2, View view, V3.e1 p10) {
        kotlin.jvm.internal.l.f(p10, "p");
        p10.expandExtraView(v2, view, 237, 4);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3211a getRawItemBuilder$lambda$335(int i10) {
        C3211a.C0391a c0391a = new C3211a.C0391a();
        Z.a.a().t(b0.V.class).ifPresent(new C0740x0(new I0(c0391a, i10, 0), 22));
        return c0391a.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getRawItemBuilder$lambda$335$lambda$333(C3211a.C0391a c0391a, int i10, b0.V it) {
        kotlin.jvm.internal.l.f(it, "it");
        c0391a.f27810a = it.getValueSelectedDrawable(i10);
        c0391a.d = it.getValueContentDescription(i10);
        c0391a.f27811c = O9.f.pref_camera_picture_format_title;
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getRawItemBuilder$lambda$340(View view) {
        Z.a.a().t(b0.V.class).ifPresent(new C0713o(new C1628p0(view, 1), 22));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getRawItemBuilder$lambda$340$lambda$338(View view, b0.V it) {
        kotlin.jvm.internal.l.f(it, "it");
        V3.j1.impl().ifPresent(new C0736w(new C1325u(1, it, view), 22));
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getRawItemBuilder$lambda$340$lambda$338$lambda$336(b0.V v2, View view, V3.j1 p10) {
        kotlin.jvm.internal.l.f(p10, "p");
        if (v2.f()) {
            p10.xa(v2, view, 237);
        }
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3211a getSettingItemBuilder$lambda$341(int i10) {
        C3211a c3211a = new C3211a();
        c3211a.f27802a = R.drawable.ic_vector_config_extra_setting_top;
        c3211a.b = 0;
        c3211a.f27803c = R.string.fde;
        c3211a.f27804f = null;
        c3211a.f27805g = false;
        c3211a.f27806h = true;
        c3211a.f27807i = null;
        c3211a.d = -1;
        c3211a.e = null;
        c3211a.f27808j = false;
        c3211a.f27809k = true;
        return c3211a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r2.h getShineItemBuilder$lambda$344(int i10) {
        h.a aVar = new h.a();
        Z.a.i().t(f0.d0.class).ifPresent(new C0741x1(new C1618k0(aVar, i10, 1), 27));
        return aVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getShineItemBuilder$lambda$344$lambda$342(h.a aVar, int i10, f0.d0 it) {
        kotlin.jvm.internal.l.f(it, "it");
        aVar.f27844a = it.D(i10);
        aVar.f27848h = !(it.f21805i == 5);
        aVar.f27847g = it.i(i10);
        aVar.f27846f = Global.getContext().getString(it.f21805i != 5 ? O9.f.accessibility_beauty_function_panel_on : O9.f.accessibility_filter_open_panel);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getShineItemBuilder$lambda$347(View view) {
        V3.B.impl().ifPresent(new C0739x(new C3.a0(view, 3), 23));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getShineItemBuilder$lambda$347$lambda$345(View view, V3.B configChanges) {
        kotlin.jvm.internal.l.f(configChanges, "configChanges");
        Object tag = view.getTag();
        kotlin.jvm.internal.l.d(tag, "null cannot be cast to non-null type com.android.camera.fragment.modeui.topconfig.TopConfigItem");
        configChanges.i7(((r2.g) tag).f27820c);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3211a getShineItemBuilder$lambda$348(int i10) {
        C3211a c3211a = new C3211a();
        c3211a.f27802a = 0;
        c3211a.b = 0;
        c3211a.f27803c = -1;
        c3211a.f27804f = null;
        c3211a.f27805g = false;
        c3211a.f27806h = true;
        c3211a.f27807i = null;
        c3211a.d = -1;
        c3211a.e = null;
        c3211a.f27808j = false;
        c3211a.f27809k = true;
        return c3211a;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: RETURN  */
    /* JADX INFO: Access modifiers changed from: private */
    public static final void getShineItemBuilder$lambda$349(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r2.h getSlowMotionFpsItemBuilder$lambda$352(int i10) {
        h.a aVar = new h.a();
        Z.a.a().t(b0.Y.class).ifPresent(new A.T0(new C1618k0(i10, aVar), 16));
        return aVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getSlowMotionFpsItemBuilder$lambda$352$lambda$350(int i10, h.a aVar, b0.Y fps) {
        kotlin.jvm.internal.l.f(fps, "fps");
        aVar.f27844a = fps.getValueSelectedDrawable(i10);
        aVar.f27846f = fps.getValueContentDescriptionStr(i10);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getSlowMotionFpsItemBuilder$lambda$353(View view) {
        INSTANCE.onSlowMotionVideoFpsClick(view, com.android.camera.module.L.f15593a, ConfigItemType.BAR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3211a getSlowMotionFpsItemBuilder$lambda$356(int i10) {
        C3211a.C0391a c0391a = new C3211a.C0391a();
        Z.a.a().t(b0.Y.class).ifPresent(new A3.B(new A0(i10, c0391a), 26));
        return c0391a.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getSlowMotionFpsItemBuilder$lambda$356$lambda$354(int i10, C3211a.C0391a c0391a, b0.Y fps) {
        kotlin.jvm.internal.l.f(fps, "fps");
        c0391a.f27810a = fps.getValueSelectedDrawable(i10);
        c0391a.e = fps.getValueContentDescriptionStr(i10);
        c0391a.f27811c = R.string.fdk;
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getSlowMotionFpsItemBuilder$lambda$357(View view) {
        INSTANCE.onSlowMotionVideoFpsClick(view, com.android.camera.module.L.f15593a, ConfigItemType.MENU);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r2.h getSlowMotionQualityItemBuilder$lambda$360(int i10) {
        h.a aVar = new h.a();
        Z.a.a().t(b0.Z.class).ifPresent(new g1(new C1626o0(i10, aVar), 0));
        return aVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getSlowMotionQualityItemBuilder$lambda$360$lambda$358(int i10, h.a aVar, b0.Z quality) {
        kotlin.jvm.internal.l.f(quality, "quality");
        aVar.f27844a = quality.getValueSelectedDrawable(i10);
        aVar.f27846f = quality.getValueContentDescriptionStr(i10);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getSlowMotionQualityItemBuilder$lambda$361(View view) {
        INSTANCE.onSlowMotionVideoQualityClick(view, com.android.camera.module.L.f15593a, ConfigItemType.BAR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3211a getSlowMotionQualityItemBuilder$lambda$364(final int i10) {
        final C3211a.C0391a c0391a = new C3211a.C0391a();
        Z.a.a().t(b0.Z.class).ifPresent(new C0690h1(new lf.l() { // from class: com.android.camera2.compat.theme.custom.mm.top.W0
            @Override // lf.l
            public final Object invoke(Object obj) {
                return TopConfigItemUtil.getSlowMotionQualityItemBuilder$lambda$364$lambda$362(i10, c0391a, (b0.Z) obj);
            }
        }, 21));
        return c0391a.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getSlowMotionQualityItemBuilder$lambda$364$lambda$362(int i10, C3211a.C0391a c0391a, b0.Z quality) {
        kotlin.jvm.internal.l.f(quality, "quality");
        c0391a.f27810a = quality.getValueSelectedDrawable(i10);
        c0391a.e = quality.getValueContentDescriptionStr(i10);
        c0391a.f27811c = R.string.fdc;
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getSlowMotionQualityItemBuilder$lambda$365(View view) {
        INSTANCE.onSlowMotionVideoQualityClick(view, com.android.camera.module.L.f15593a, ConfigItemType.MENU);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r2.h getSubtitleItemBuilder$lambda$366(int i10) {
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

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: RETURN  */
    /* JADX INFO: Access modifiers changed from: private */
    public static final void getSubtitleItemBuilder$lambda$367(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3211a getSubtitleItemBuilder$lambda$370(int i10) {
        C3211a.C0391a c0391a = new C3211a.C0391a();
        Z.a.i().t(f0.h0.class).ifPresent(new C0693i0(new C1600c0(i10, c0391a, 1), 20));
        return c0391a.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getSubtitleItemBuilder$lambda$370$lambda$368(int i10, C3211a.C0391a c0391a, f0.h0 it) {
        kotlin.jvm.internal.l.f(it, "it");
        boolean zIsSwitchOn = it.isSwitchOn(i10);
        int i11 = zIsSwitchOn ? R.raw.extra_anim_subtitle_top_mm_open : R.raw.extra_anim_subtitle_top_mm_close;
        c0391a.f27812f = zIsSwitchOn;
        c0391a.f27810a = R.drawable.ic_vector_config_subtitle_top_mm;
        c0391a.b = i11;
        c0391a.f27811c = O9.f.pref_video_subtitle;
        return We.s.f9920a;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: RETURN  */
    /* JADX INFO: Access modifiers changed from: private */
    public static final void getSubtitleItemBuilder$lambda$371(View view) {
    }

    private final g.a getSuperEisItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 218;
        aVar.f27828c = new r(2);
        aVar.e = new C1.b(7);
        aVar.d = new A.P(9);
        aVar.f27829f = new c1.h(3);
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r2.h getSuperEisItemBuilder$lambda$372(int i10) {
        int[] iArr = new int[2];
        String[] strArr = new String[2];
        c4.j jVar = c4.i.f11670a;
        int iG = jVar.G();
        int iA = jVar.A(com.android.camera.data.data.v.P(i10));
        if (iA == 0) {
            iA = 0;
        }
        r2.h hVar = new r2.h();
        hVar.f27833a = iG;
        hVar.d = 0;
        hVar.e = iA;
        hVar.f27835f = R.string.fdh;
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
    public static final void getSuperEisItemBuilder$lambda$375(View view) {
        V3.B.impl().ifPresent(new A.N0(new C0774b(4), 22));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getSuperEisItemBuilder$lambda$375$lambda$373(V3.B configChanges) {
        kotlin.jvm.internal.l.f(configChanges, "configChanges");
        configChanges.i7(218);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3211a getSuperEisItemBuilder$lambda$376(int i10) {
        c4.j jVar = c4.i.f11670a;
        boolean zP = com.android.camera.data.data.v.P(i10);
        int iG = jVar.G();
        int iA = jVar.A(com.android.camera.data.data.v.P(i10));
        C3211a c3211a = new C3211a();
        c3211a.f27802a = iG;
        c3211a.b = iA;
        c3211a.f27803c = R.string.fdh;
        c3211a.f27804f = null;
        c3211a.f27805g = zP;
        c3211a.f27806h = true;
        c3211a.f27807i = null;
        c3211a.d = -1;
        c3211a.e = null;
        c3211a.f27808j = false;
        c3211a.f27809k = true;
        return c3211a;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: RETURN  */
    /* JADX INFO: Access modifiers changed from: private */
    public static final void getSuperEisItemBuilder$lambda$377(View view) {
    }

    private final g.a getSuperEisProItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 165;
        aVar.f27828c = new r(6);
        aVar.e = new C1.b(12);
        aVar.d = new A.P(11);
        aVar.f27829f = new c1.h(6);
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r2.h getSuperEisProItemBuilder$lambda$380(int i10) {
        h.a aVar = new h.a();
        Z.a.i().t(C2291D.class).ifPresent(new C0655z(new C1626o0(aVar, i10, 0), 25));
        return aVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getSuperEisProItemBuilder$lambda$380$lambda$378(h.a aVar, int i10, C2291D it) {
        kotlin.jvm.internal.l.f(it, "it");
        aVar.f27844a = it.h(i10);
        aVar.e = it.i(i10);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getSuperEisProItemBuilder$lambda$383(View view) {
        V3.B.impl().ifPresent(new C0690h1(new C0886c(4), 22));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getSuperEisProItemBuilder$lambda$383$lambda$381(V3.B configChanges) {
        kotlin.jvm.internal.l.f(configChanges, "configChanges");
        configChanges.i7(165);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3211a getSuperEisProItemBuilder$lambda$386(int i10) {
        C3211a.C0391a c0391a = new C3211a.C0391a();
        Z.a.i().t(C2291D.class).ifPresent(new A.N0(new f1(c0391a, i10, 1), 29));
        return c0391a.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getSuperEisProItemBuilder$lambda$386$lambda$384(C3211a.C0391a c0391a, int i10, C2291D it) {
        kotlin.jvm.internal.l.f(it, "it");
        c0391a.f27811c = R.string.fdh;
        c0391a.f27812f = it.isSwitchOn(i10);
        c0391a.f27810a = it.getSelectedTopMenuDrawable(i10);
        c0391a.d = it.i(i10);
        return We.s.f9920a;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: RETURN  */
    /* JADX INFO: Access modifiers changed from: private */
    public static final void getSuperEisProItemBuilder$lambda$387(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r2.h getSuperNightVideoItemBuilder$lambda$388(int i10) {
        int[] iArr = new int[2];
        String[] strArr = new String[2];
        c4.j jVar = c4.i.f11670a;
        boolean zT = com.android.camera.data.data.v.T();
        int iT = jVar.t();
        int iB = jVar.b(zT);
        if (iB == 0) {
            iB = 0;
        }
        r2.h hVar = new r2.h();
        hVar.f27833a = iT;
        hVar.d = 0;
        hVar.e = iB;
        hVar.f27835f = R.string.gb7;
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
    public static final void getSuperNightVideoItemBuilder$lambda$391(View view) {
        V3.B.impl().ifPresent(new C0713o(new J2.b(4), 18));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getSuperNightVideoItemBuilder$lambda$391$lambda$389(V3.B p10) {
        kotlin.jvm.internal.l.f(p10, "p");
        p10.i7(3393);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3211a getSuperNightVideoItemBuilder$lambda$392(int i10) {
        boolean zT = com.android.camera.data.data.v.T();
        c4.j jVar = c4.i.f11670a;
        int iT = jVar.t();
        boolean zT2 = com.android.camera.data.data.v.T();
        int iB = jVar.b(zT);
        C3211a c3211a = new C3211a();
        c3211a.f27802a = iT;
        c3211a.b = iB;
        c3211a.f27803c = R.string.gb7;
        c3211a.f27804f = null;
        c3211a.f27805g = zT2;
        c3211a.f27806h = true;
        c3211a.f27807i = null;
        c3211a.d = -1;
        c3211a.e = null;
        c3211a.f27808j = false;
        c3211a.f27809k = true;
        return c3211a;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: RETURN  */
    /* JADX INFO: Access modifiers changed from: private */
    public static final void getSuperNightVideoItemBuilder$lambda$393(View view) {
    }

    private final List<r2.g> getSupportedTimerBurstConfig() {
        g.a aVar = new g.a();
        aVar.f27827a = 248;
        aVar.d = new B2(7);
        return Bg.l.q(new r2.g(aVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3211a getSupportedTimerBurstConfig$lambda$2(int i10) {
        C3211a.C0391a c0391a = new C3211a.C0391a();
        Z.a.g().t(d0.d.class).ifPresent(new C0739x(new C3.a0(c0391a, 1), 18));
        return c0391a.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getSupportedTimerBurstConfig$lambda$2$lambda$0(C3211a.C0391a c0391a, d0.d it) {
        kotlin.jvm.internal.l.f(it, "it");
        c0391a.f27814h = it;
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r2.h getTiltItemBuilder$lambda$394(int i10) {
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

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: RETURN  */
    /* JADX INFO: Access modifiers changed from: private */
    public static final void getTiltItemBuilder$lambda$395(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3211a getTiltItemBuilder$lambda$398(final int i10) {
        final C3211a.C0391a c0391a = new C3211a.C0391a();
        Z.a.i().t(ComponentRunningTiltValue.class).ifPresent(new A.E0(new lf.l() { // from class: com.android.camera2.compat.theme.custom.mm.top.h1
            @Override // lf.l
            public final Object invoke(Object obj) {
                return TopConfigItemUtil.getTiltItemBuilder$lambda$398$lambda$396(i10, c0391a, (ComponentRunningTiltValue) obj);
            }
        }, 17));
        return c0391a.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getTiltItemBuilder$lambda$398$lambda$396(int i10, C3211a.C0391a c0391a, ComponentRunningTiltValue it) {
        kotlin.jvm.internal.l.f(it, "it");
        boolean zIsSwitchOn = it.isSwitchOn(i10);
        int i11 = zIsSwitchOn ? R.raw.extra_anim_tilt_top_mm_open : R.raw.extra_anim_tilt_top_mm_close;
        c0391a.f27812f = zIsSwitchOn;
        c0391a.f27811c = R.string.fdi;
        c0391a.f27810a = R.drawable.ic_vector_config_tilt_top_mm;
        c0391a.b = i11;
        return We.s.f9920a;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: RETURN  */
    /* JADX INFO: Access modifiers changed from: private */
    public static final void getTiltItemBuilder$lambda$399(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r2.h getTimerBurstItemBuilder$lambda$416(final int i10) {
        int[] iArr = new int[2];
        String[] strArr = new String[2];
        String str = (String) Z.a.g().t(d0.d.class).map(new D7.f(new lf.l() { // from class: com.android.camera2.compat.theme.custom.mm.top.t0
            @Override // lf.l
            public final Object invoke(Object obj) {
                return TopConfigItemUtil.getTimerBurstItemBuilder$lambda$416$lambda$414(i10, (d0.d) obj);
            }
        }, 4)).orElse(com.android.camera.data.data.c.VALUE_OFF);
        c4.j jVar = c4.i.f11670a;
        int i11 = jVar.i();
        int iD = jVar.d(com.android.camera.data.data.c.VALUE_ON.equals(str));
        if (iD == 0) {
            iD = 0;
        }
        r2.h hVar = new r2.h();
        hVar.f27833a = i11;
        hVar.d = 0;
        hVar.e = iD;
        hVar.f27835f = R.string.gpx;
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
    public static final String getTimerBurstItemBuilder$lambda$416$lambda$414(int i10, d0.d dVar) {
        return dVar.getComponentValue(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getTimerBurstItemBuilder$lambda$416$lambda$415(lf.l lVar, Object obj) {
        return (String) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getTimerBurstItemBuilder$lambda$417(View view) {
        INSTANCE.showTopMenuExtra(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r6v13, types: [T, java.lang.String] */
    public static final C3211a getTimerBurstItemBuilder$lambda$422(final int i10) {
        String str = (String) Z.a.g().t(d0.d.class).map(new D7.f(new lf.l() { // from class: com.android.camera2.compat.theme.custom.mm.top.q0
            @Override // lf.l
            public final Object invoke(Object obj) {
                return TopConfigItemUtil.getTimerBurstItemBuilder$lambda$422$lambda$418(i10, (d0.d) obj);
            }
        }, 3)).orElse(com.android.camera.data.data.c.VALUE_OFF);
        c4.j jVar = c4.i.f11670a;
        boolean zEquals = com.android.camera.data.data.c.VALUE_ON.equals(str);
        boolean z4 = !Z.a.g().f20609l;
        int i11 = jVar.i();
        int iD = jVar.d(com.android.camera.data.data.c.VALUE_ON.equals(str));
        C3211a c3211a = new C3211a();
        c3211a.f27802a = i11;
        c3211a.b = iD;
        c3211a.f27803c = -1;
        c3211a.f27804f = null;
        c3211a.f27805g = zEquals;
        c3211a.f27806h = z4;
        c3211a.f27807i = null;
        c3211a.d = -1;
        c3211a.e = null;
        c3211a.f27808j = false;
        c3211a.f27809k = true;
        if (zEquals) {
            c3211a.f27803c = -1;
            int iD2 = com.android.camera.data.data.s.d();
            kotlin.jvm.internal.C c6 = new kotlin.jvm.internal.C();
            String quantityString = Global.getApplication().getResources().getQuantityString(R.plurals.ep_, iD2);
            kotlin.jvm.internal.l.e(quantityString, "getQuantityString(...)");
            c6.f23410a = String.format(quantityString, Arrays.copyOf(new Object[]{String.valueOf(iD2)}, 1));
            Z.a.g().t(s4.e.class).ifPresent(new A.E0(new C1631r0(c6, 0), 14));
            int iC = com.android.camera.data.data.s.c();
            String quantityString2 = C2797b.b() ? Global.getApplication().getResources().getQuantityString(R.plurals.ep6, iC, Integer.valueOf(iC)) : N2.g(" ", Global.getApplication().getResources().getQuantityString(R.plurals.ep6, iC, Integer.valueOf(iC)));
            kotlin.jvm.internal.l.c(quantityString2);
            c3211a.f27804f = c6.f23410a + quantityString2;
        } else {
            c3211a.f27803c = R.string.gpx;
        }
        return c3211a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getTimerBurstItemBuilder$lambda$422$lambda$418(int i10, d0.d dVar) {
        return dVar.getComponentValue(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getTimerBurstItemBuilder$lambda$422$lambda$419(lf.l lVar, Object obj) {
        return (String) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r2v3, types: [T, java.lang.Object, java.lang.String] */
    public static final We.s getTimerBurstItemBuilder$lambda$422$lambda$420(kotlin.jvm.internal.C c6, s4.e it) {
        kotlin.jvm.internal.l.f(it, "it");
        if (it.c()) {
            ?? string = Global.getApplication().getString(R.string.gq2);
            kotlin.jvm.internal.l.e(string, "getString(...)");
            c6.f23410a = string;
        }
        return We.s.f9920a;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: RETURN  */
    /* JADX INFO: Access modifiers changed from: private */
    public static final void getTimerBurstItemBuilder$lambda$423(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r2.h getTimerItemBuilder$lambda$402(final int i10) {
        final h.a aVar = new h.a();
        Z.a.i().t(f0.l0.class).ifPresent(new W1(new lf.l() { // from class: com.android.camera2.compat.theme.custom.mm.top.N0
            @Override // lf.l
            public final Object invoke(Object obj) {
                return TopConfigItemUtil.getTimerItemBuilder$lambda$402$lambda$400(i10, aVar, (f0.l0) obj);
            }
        }, 15));
        return aVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getTimerItemBuilder$lambda$402$lambda$400(int i10, h.a aVar, f0.l0 it) {
        kotlin.jvm.internal.l.f(it, "it");
        aVar.f27844a = it.isSwitchOn(i10) ? it.getSelectedTopMenuDrawable(i10) : c4.i.f11670a.T("-1");
        aVar.e = it.getValueContentDescription(i10);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getTimerItemBuilder$lambda$405(View view) {
        V3.e1.impl().ifPresent(new C0592m0(new Z(view, 2), 16));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getTimerItemBuilder$lambda$405$lambda$403(View view, V3.e1 p10) {
        kotlin.jvm.internal.l.f(p10, "p");
        p10.onTimerClick(view);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3211a getTimerItemBuilder$lambda$408(int i10) {
        C3211a.C0391a c0391a = new C3211a.C0391a();
        Z.a.i().t(f0.l0.class).ifPresent(new C0655z(new G0(i10, c0391a, 0), 27));
        return c0391a.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getTimerItemBuilder$lambda$408$lambda$406(int i10, C3211a.C0391a c0391a, f0.l0 it) {
        kotlin.jvm.internal.l.f(it, "it");
        boolean zIsSwitchOn = it.isSwitchOn(i10);
        int selectedTopMenuDrawable = zIsSwitchOn ? it.getSelectedTopMenuDrawable(i10) : c4.i.f11670a.T("-1");
        c0391a.f27811c = R.string.fdj;
        c0391a.f27810a = selectedTopMenuDrawable;
        c0391a.f27812f = zIsSwitchOn;
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getTimerItemBuilder$lambda$413(View view) {
        Z.a.i().t(f0.l0.class).ifPresent(new C0740x0(new C1596a0(view, 0), 20));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getTimerItemBuilder$lambda$413$lambda$411(View view, f0.l0 it) {
        kotlin.jvm.internal.l.f(it, "it");
        V3.j1.impl().ifPresent(new A3.B(new M0(1, it, view), 27));
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getTimerItemBuilder$lambda$413$lambda$411$lambda$409(f0.l0 l0Var, View view, V3.j1 p10) {
        kotlin.jvm.internal.l.f(p10, "p");
        p10.xa(l0Var, view, 226);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean getUltraPixelItemBuilder$lambda$424(C1293d0 c1293d0) {
        return Boolean.valueOf(c1293d0.f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean getUltraPixelItemBuilder$lambda$425(lf.l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r2.h getUltraPixelItemBuilder$lambda$428(final int i10) {
        final h.a aVar = new h.a();
        Z.a.a().t(C1293d0.class).ifPresent(new C0739x(new lf.l() { // from class: com.android.camera2.compat.theme.custom.mm.top.d0
            @Override // lf.l
            public final Object invoke(Object obj) {
                return TopConfigItemUtil.getUltraPixelItemBuilder$lambda$428$lambda$426(aVar, i10, (C1293d0) obj);
            }
        }, 16));
        return aVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getUltraPixelItemBuilder$lambda$428$lambda$426(h.a aVar, int i10, C1293d0 it) {
        kotlin.jvm.internal.l.f(it, "it");
        aVar.f27844a = it.getValueSelectedDrawable(i10);
        aVar.f27846f = it.getValueContentDescriptionStr(i10);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getUltraPixelItemBuilder$lambda$431(View view) {
        V3.e1.impl().ifPresent(new C0745z(new Bg.n(view, 3), 19));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getUltraPixelItemBuilder$lambda$431$lambda$429(View view, V3.e1 p10) {
        kotlin.jvm.internal.l.f(p10, "p");
        p10.onUltraPixelClick(view);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3211a getUltraPixelItemBuilder$lambda$434(int i10) {
        C3211a.C0391a c0391a = new C3211a.C0391a();
        Z.a.a().t(C1293d0.class).ifPresent(new H2(new C1598b0(i10, c0391a), 23));
        return c0391a.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getUltraPixelItemBuilder$lambda$434$lambda$432(C3211a.C0391a c0391a, int i10, C1293d0 it) {
        kotlin.jvm.internal.l.f(it, "it");
        c0391a.f27811c = R.string.gti;
        c0391a.f27810a = it.getValueSelectedDrawable(i10);
        c0391a.e = it.getValueContentDescriptionStr(i10);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getUltraPixelItemBuilder$lambda$439(View view) {
        Z.a.a().t(C1293d0.class).ifPresent(new C0592m0(new Z(view, 1), 14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getUltraPixelItemBuilder$lambda$439$lambda$437(View view, C1293d0 it) {
        kotlin.jvm.internal.l.f(it, "it");
        if (it.f()) {
            V3.j1.impl().ifPresent(new A3.B(new M0(0, it, view), 25));
        }
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getUltraPixelItemBuilder$lambda$439$lambda$437$lambda$435(C1293d0 c1293d0, View view, V3.j1 p10) {
        kotlin.jvm.internal.l.f(p10, "p");
        p10.xa(c1293d0, view, 209);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r2.h getUltraPixelXXXItemBuilder$lambda$442(int i10) {
        h.a aVar = new h.a();
        Z.a.a().t(C1293d0.class).ifPresent(new C0745z(new Bg.n(aVar, 6), 23));
        return aVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getUltraPixelXXXItemBuilder$lambda$442$lambda$440(h.a aVar, C1293d0 it) {
        String strN;
        kotlin.jvm.internal.l.f(it, "it");
        Resources resources = Global.getContext().getResources();
        boolean z4 = com.android.camera.data.data.j.X() && Z.a.i().B();
        int iP = z4 ? c4.i.f11670a.P("REARx7", true) : it.o()[0];
        if (z4) {
            String string = resources.getString(R.string.ewt);
            kotlin.jvm.internal.l.e(string, "getString(...)");
            strN = String.format(string, Arrays.copyOf(new Object[0], 0));
        } else {
            strN = it.n();
        }
        aVar.f27844a = iP;
        aVar.f27846f = strN;
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getUltraPixelXXXItemBuilder$lambda$449(View view) {
        V3.B.impl().ifPresent(new C0591m(new J2.c(2), 20));
        Z.a.a().t(C1293d0.class).ifPresent(new A.E0(new Bg.n(Global.getContext().getResources(), 4), 15));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getUltraPixelXXXItemBuilder$lambda$449$lambda$443(V3.B configChanges) {
        kotlin.jvm.internal.l.f(configChanges, "configChanges");
        configChanges.i7(254);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getUltraPixelXXXItemBuilder$lambda$449$lambda$447(Resources resources, C1293d0 it) {
        String strN;
        kotlin.jvm.internal.l.f(it, "it");
        if (com.android.camera.data.data.j.X() && Z.a.i().B()) {
            String string = resources.getString(R.string.ewt);
            kotlin.jvm.internal.l.e(string, "getString(...)");
            strN = String.format(string, Arrays.copyOf(new Object[0], 0));
        } else {
            strN = it.n();
        }
        V3.c1.impl().ifPresent(new W1(new C1612h0(strN, 1), 17));
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getUltraPixelXXXItemBuilder$lambda$449$lambda$447$lambda$445(String str, V3.c1 topAlert) {
        kotlin.jvm.internal.l.f(topAlert, "topAlert");
        topAlert.alertTopBarOperationTip("ultra_pixel", 0, str);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3211a getUltraPixelXXXItemBuilder$lambda$450(int i10) {
        C3211a c3211a = new C3211a();
        c3211a.f27802a = 0;
        c3211a.b = 0;
        c3211a.f27803c = -1;
        c3211a.f27804f = null;
        c3211a.f27805g = false;
        c3211a.f27806h = true;
        c3211a.f27807i = null;
        c3211a.d = -1;
        c3211a.e = null;
        c3211a.f27808j = false;
        c3211a.f27809k = true;
        return c3211a;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: RETURN  */
    /* JADX INFO: Access modifiers changed from: private */
    public static final void getUltraPixelXXXItemBuilder$lambda$451(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r2.h getVideoFpsItemBuilder$lambda$464(int i10) {
        h.a aVar = new h.a();
        Z.a.a().t(C1297f0.class).ifPresent(new H2(new C1598b0(i10, aVar), 21));
        return aVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getVideoFpsItemBuilder$lambda$464$lambda$462(int i10, h.a aVar, C1297f0 it) {
        kotlin.jvm.internal.l.f(it, "it");
        C1299g0 c1299g0 = it.f11284f;
        aVar.f27844a = c1299g0.getValueSelectedDrawable(i10);
        aVar.f27846f = c1299g0.getValueContentDescriptionStr(i10);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getVideoFpsItemBuilder$lambda$467(View view) {
        V3.e1.impl().ifPresent(new A.N0(new F0(view, 0), 24));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getVideoFpsItemBuilder$lambda$467$lambda$465(View view, V3.e1 p10) {
        kotlin.jvm.internal.l.f(p10, "p");
        p10.onVideoFpsClick(view);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3211a getVideoFpsItemBuilder$lambda$470(int i10) {
        C3211a.C0391a c0391a = new C3211a.C0391a();
        Z.a.a().t(C1297f0.class).ifPresent(new A.N0(new f1(c0391a, i10, 0), 27));
        return c0391a.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getVideoFpsItemBuilder$lambda$470$lambda$468(C3211a.C0391a c0391a, int i10, C1297f0 it) {
        kotlin.jvm.internal.l.f(it, "it");
        C1299g0 c1299g0 = it.f11284f;
        c0391a.f27810a = c1299g0.getSelectedTopMenuDrawable(i10);
        c0391a.e = c1299g0.getValueContentDescriptionStr(i10);
        c0391a.f27811c = R.string.fdk;
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getVideoFpsItemBuilder$lambda$479(View view) {
        b0.W0 w0A = Z.a.a();
        w0A.t(C1297f0.class).ifPresent(new C0713o(new N2.e(2, w0A, view), 17));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getVideoFpsItemBuilder$lambda$479$lambda$477(b0.W0 w02, View view, C1297f0 it) {
        kotlin.jvm.internal.l.f(it, "it");
        C1299g0 c1299g0 = it.f11284f;
        if (c1299g0.f()) {
            V3.j1.impl().ifPresent(new A.N0(new X2.b(2, c1299g0, view), 21));
        } else {
            e0.q qVarF = Z.a.f();
            final int iB = qVarF.B(qVarF.f21573r);
            String strK = c1299g0.f11287a.k(iB);
            String strI = c1299g0.i(iB);
            if (strK.equals(strI)) {
                return We.s.f9920a;
            }
            com.android.camera.data.data.o.B0(iB, !M9.a.c(iB, (String) w02.t(C1297f0.class).map(new K4.t(new lf.l() { // from class: com.android.camera2.compat.theme.custom.mm.top.j0
                @Override // lf.l
                public final Object invoke(Object obj) {
                    return TopConfigItemUtil.getVideoFpsItemBuilder$lambda$479$lambda$477$lambda$473(iB, (C1297f0) obj);
                }
            }, 2)).orElse(""), strI));
            G4.a.e("attr_video_fps", C1299g0.g(strI), "click", "top_bar");
            V3.B.impl().ifPresent(new A3.B(new C0967a(strI, 2), 23));
        }
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getVideoFpsItemBuilder$lambda$479$lambda$477$lambda$471(C1299g0 c1299g0, View view, V3.j1 p10) {
        kotlin.jvm.internal.l.f(p10, "p");
        p10.xa(c1299g0, view, 174);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getVideoFpsItemBuilder$lambda$479$lambda$477$lambda$473(int i10, C1297f0 c1297f0) {
        return c1297f0.e.f11288a.l(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getVideoFpsItemBuilder$lambda$479$lambda$477$lambda$474(lf.l lVar, Object obj) {
        return (String) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getVideoFpsItemBuilder$lambda$479$lambda$477$lambda$475(String str, V3.B c6) {
        kotlin.jvm.internal.l.f(c6, "c");
        c6.B1(174, str);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r2.h getVideoLogItemBuilder$lambda$215(int i10) {
        int[] iArr = new int[2];
        String[] strArr = new String[2];
        c4.j jVar = c4.i.f11670a;
        int iH = jVar.h();
        int iZ = jVar.z(com.android.camera.data.data.o.X(i10));
        if (iZ == 0) {
            iZ = 0;
        }
        r2.h hVar = new r2.h();
        hVar.f27833a = iH;
        hVar.d = 0;
        hVar.e = iZ;
        hVar.f27835f = R.string.frf;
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
    public static final void getVideoLogItemBuilder$lambda$218(View view) {
        V3.B.impl().ifPresent(new C0592m0(new K4.q(3), 12));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getVideoLogItemBuilder$lambda$218$lambda$216(V3.B c6) {
        kotlin.jvm.internal.l.f(c6, "c");
        c6.i7(ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_B5G5R5T);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3211a getVideoLogItemBuilder$lambda$219(int i10) {
        boolean zX = com.android.camera.data.data.o.X(i10);
        c4.j jVar = c4.i.f11670a;
        int iH = jVar.h();
        int iZ = jVar.z(com.android.camera.data.data.o.X(i10));
        C3211a c3211a = new C3211a();
        c3211a.f27802a = iH;
        c3211a.b = iZ;
        c3211a.f27803c = R.string.frf;
        c3211a.f27804f = null;
        c3211a.f27805g = zX;
        c3211a.f27806h = true;
        c3211a.f27807i = null;
        c3211a.d = -1;
        c3211a.e = null;
        c3211a.f27808j = false;
        c3211a.f27809k = true;
        return c3211a;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: RETURN  */
    /* JADX INFO: Access modifiers changed from: private */
    public static final void getVideoLogItemBuilder$lambda$220(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r2.h getVideoPrompterItemBuilder$lambda$454(int i10) {
        h.a aVar = new h.a();
        Z.a.i().t(f0.o0.class).ifPresent(new C0745z(new C1610g0(aVar, i10, 0), 20));
        return aVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getVideoPrompterItemBuilder$lambda$454$lambda$452(h.a aVar, int i10, f0.o0 it) {
        kotlin.jvm.internal.l.f(it, "it");
        c4.j jVar = c4.i.f11670a;
        aVar.f27844a = jVar.W();
        int iV = jVar.v(it.isSwitchOn(i10));
        if (iV != 0) {
            aVar.d = iV;
        }
        aVar.e = O9.f.pref_video_prompter;
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getVideoPrompterItemBuilder$lambda$457(View view) {
        V3.B.impl().ifPresent(new A.T0(new O1.l(5), 23));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getVideoPrompterItemBuilder$lambda$457$lambda$455(V3.B configChanges) {
        kotlin.jvm.internal.l.f(configChanges, "configChanges");
        configChanges.i7(211);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3211a getVideoPrompterItemBuilder$lambda$460(int i10) {
        C3211a.C0391a c0391a = new C3211a.C0391a();
        Z.a.i().t(f0.o0.class).ifPresent(new C0740x0(new I0(c0391a, i10, 1), 24));
        return c0391a.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getVideoPrompterItemBuilder$lambda$460$lambda$458(C3211a.C0391a c0391a, int i10, f0.o0 it) {
        kotlin.jvm.internal.l.f(it, "it");
        c4.j jVar = c4.i.f11670a;
        c0391a.f27812f = it.isSwitchOn(i10);
        c0391a.f27810a = jVar.W();
        c0391a.b = jVar.v(it.isSwitchOn(i10));
        c0391a.f27811c = O9.f.pref_video_prompter;
        return We.s.f9920a;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: RETURN  */
    /* JADX INFO: Access modifiers changed from: private */
    public static final void getVideoPrompterItemBuilder$lambda$461(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r2.h getVideoQualityItemBuilder$lambda$482(int i10) {
        h.a aVar = new h.a();
        Z.a.a().t(C1297f0.class).ifPresent(new C0591m(new C1600c0(i10, aVar, 0), 19));
        return aVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getVideoQualityItemBuilder$lambda$482$lambda$480(int i10, h.a aVar, C1297f0 it) {
        kotlin.jvm.internal.l.f(it, "it");
        C1301h0 c1301h0 = it.e;
        aVar.f27844a = c1301h0.getValueSelectedDrawable(i10);
        aVar.f27846f = c1301h0.getValueContentDescriptionStr(i10);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getVideoQualityItemBuilder$lambda$485(View view) {
        V3.e1.impl().ifPresent(new C0693i0(new X0(view, 0), 21));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getVideoQualityItemBuilder$lambda$485$lambda$483(View view, V3.e1 p10) {
        kotlin.jvm.internal.l.f(p10, "p");
        p10.onVideoQualityClick(view);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3211a getVideoQualityItemBuilder$lambda$488(final int i10) {
        final C3211a.C0391a c0391a = new C3211a.C0391a();
        Z.a.a().t(C1297f0.class).ifPresent(new C0592m0(new lf.l() { // from class: com.android.camera2.compat.theme.custom.mm.top.a1
            @Override // lf.l
            public final Object invoke(Object obj) {
                return TopConfigItemUtil.getVideoQualityItemBuilder$lambda$488$lambda$486(c0391a, i10, (C1297f0) obj);
            }
        }, 21));
        return c0391a.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getVideoQualityItemBuilder$lambda$488$lambda$486(C3211a.C0391a c0391a, int i10, C1297f0 it) {
        kotlin.jvm.internal.l.f(it, "it");
        C1301h0 c1301h0 = it.e;
        c0391a.f27810a = c1301h0.getSelectedTopMenuDrawable(i10);
        c0391a.e = c1301h0.getValueContentDescriptionStr(i10);
        c0391a.f27811c = R.string.fdc;
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getVideoQualityItemBuilder$lambda$497(View view) {
        Z.a.a().t(C1297f0.class).ifPresent(new H2(new F1.y(view, 2), 26));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getVideoQualityItemBuilder$lambda$497$lambda$495(View view, C1297f0 it) {
        kotlin.jvm.internal.l.f(it, "it");
        C1301h0 c1301h0 = it.e;
        if (c1301h0.f()) {
            V3.j1.impl().ifPresent(new H2(new C1321s(1, c1301h0, view), 24));
        } else {
            e0.q qVarF = Z.a.f();
            final int iB = qVarF.B(qVarF.f21573r);
            String strL = c1301h0.f11288a.l(iB);
            String strH = c1301h0.h(iB);
            if (strL.equals(strH)) {
                return We.s.f9920a;
            }
            com.android.camera.data.data.o.B0(iB, !M9.a.c(iB, strH, (String) Z.a.a().t(C1297f0.class).map(new O1.d(new lf.l() { // from class: com.android.camera2.compat.theme.custom.mm.top.C0
                @Override // lf.l
                public final Object invoke(Object obj) {
                    return TopConfigItemUtil.getVideoQualityItemBuilder$lambda$497$lambda$495$lambda$491(iB, (C1297f0) obj);
                }
            }, 1)).orElse("")));
            c1301h0.setComponentValue(iB, strH);
            V3.B.impl().ifPresent(new P1(new D0(strH, 0), 17));
            G4.a.e("attr_video_quality", c1301h0.i(iB), "click", "top_bar");
        }
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getVideoQualityItemBuilder$lambda$497$lambda$495$lambda$489(C1301h0 c1301h0, View view, V3.j1 p10) {
        kotlin.jvm.internal.l.f(p10, "p");
        p10.xa(c1301h0, view, 173);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getVideoQualityItemBuilder$lambda$497$lambda$495$lambda$491(int i10, C1297f0 c1297f0) {
        return c1297f0.f11284f.f11287a.k(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getVideoQualityItemBuilder$lambda$497$lambda$495$lambda$492(lf.l lVar, Object obj) {
        return (String) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s getVideoQualityItemBuilder$lambda$497$lambda$495$lambda$493(String str, V3.B c6) {
        kotlin.jvm.internal.l.f(c6, "c");
        c6.B1(173, str);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r2.h getWatermarkItemBuilder$lambda$498(int i10) {
        int[] iArr = new int[2];
        String[] strArr = new String[2];
        boolean zG = Eh.a.g();
        c4.j jVar = c4.i.f11670a;
        int iR = jVar.R();
        int iK = jVar.K(zG);
        if (iK == 0) {
            iK = 0;
        }
        r2.h hVar = new r2.h();
        hVar.f27833a = iR;
        hVar.d = 0;
        hVar.e = iK;
        hVar.f27835f = R.drawable.ic_watermark_top_cloud_config;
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
    public static final void getWatermarkItemBuilder$lambda$499(View view) {
        INSTANCE.showTopMenuExtra(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3211a getWatermarkItemBuilder$lambda$500(int i10) {
        boolean zG = Eh.a.g();
        c4.j jVar = c4.i.f11670a;
        int iR = jVar.R();
        int iK = jVar.K(zG);
        C3211a c3211a = new C3211a();
        c3211a.f27802a = iR;
        c3211a.b = iK;
        c3211a.f27803c = R.string.gi0;
        c3211a.f27804f = null;
        c3211a.f27805g = zG;
        c3211a.f27806h = true;
        c3211a.f27807i = null;
        c3211a.d = -1;
        c3211a.e = null;
        c3211a.f27808j = false;
        c3211a.f27809k = true;
        return c3211a;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: RETURN  */
    /* JADX INFO: Access modifiers changed from: private */
    public static final void getWatermarkItemBuilder$lambda$501(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r2.h getWorkspaceItemBuilder$lambda$502(int i10) {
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

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: RETURN  */
    /* JADX INFO: Access modifiers changed from: private */
    public static final void getWorkspaceItemBuilder$lambda$503(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3211a getWorkspaceItemBuilder$lambda$504(int i10) {
        C3211a c3211a = new C3211a();
        c3211a.f27802a = 0;
        c3211a.b = 0;
        c3211a.f27803c = -1;
        c3211a.f27804f = null;
        c3211a.f27805g = false;
        c3211a.f27806h = true;
        c3211a.f27807i = null;
        c3211a.d = -1;
        c3211a.e = null;
        c3211a.f27808j = false;
        c3211a.f27809k = true;
        return c3211a;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: RETURN  */
    /* JADX INFO: Access modifiers changed from: private */
    public static final void getWorkspaceItemBuilder$lambda$505(View view) {
    }

    private final void onSlowMotionVideoFpsClick(final View v2, final int mode, final ConfigItemType type) {
        if (v2 != null) {
            LogU.i(TAG, "onSlowMotionVideoFpsClick");
            Z.a.a().t(b0.Y.class).ifPresent(new C0693i0(new lf.l() { // from class: com.android.camera2.compat.theme.custom.mm.top.f0
                @Override // lf.l
                public final Object invoke(Object obj) {
                    View view = v2;
                    int i10 = mode;
                    return TopConfigItemUtil.onSlowMotionVideoFpsClick$lambda$14$lambda$12(type, view, i10, 204, (b0.Y) obj);
                }
            }, 15));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s onSlowMotionVideoFpsClick$lambda$14$lambda$12(ConfigItemType configItemType, final View view, final int i10, final int i11, final b0.Y it) {
        kotlin.jvm.internal.l.f(it, "it");
        if (it.f()) {
            int i12 = WhenMappings.$EnumSwitchMapping$0[configItemType.ordinal()];
            if (i12 == 1) {
                V3.e1.impl().ifPresent(new C0592m0(new lf.l() { // from class: com.android.camera2.compat.theme.custom.mm.top.Q0
                    @Override // lf.l
                    public final Object invoke(Object obj) {
                        return TopConfigItemUtil.onSlowMotionVideoFpsClick$lambda$14$lambda$12$lambda$3(it, view, i11, (V3.e1) obj);
                    }
                }, 18));
            } else {
                if (i12 != 2) {
                    throw new We.h();
                }
                V3.j1.impl().ifPresent(new C0739x(new lf.l() { // from class: com.android.camera2.compat.theme.custom.mm.top.R0
                    @Override // lf.l
                    public final Object invoke(Object obj) {
                        return TopConfigItemUtil.onSlowMotionVideoFpsClick$lambda$14$lambda$12$lambda$5(it, view, i11, (V3.j1) obj);
                    }
                }, 20));
            }
        } else {
            INSTANCE.postDelayedHoverEnter(view);
            String componentValue = it.getComponentValue(i10);
            String strG = it.g(i10);
            if (componentValue != null) {
                if (componentValue.equals(strG)) {
                    return We.s.f9920a;
                }
                it.setComponentValue(i10, strG);
                V3.e1.impl().ifPresent(new C0713o(new S0(i11, 0), 21));
                V3.B.impl().ifPresent(new C0745z(new lf.l() { // from class: com.android.camera2.compat.theme.custom.mm.top.T0
                    @Override // lf.l
                    public final Object invoke(Object obj) {
                        return TopConfigItemUtil.onSlowMotionVideoFpsClick$lambda$14$lambda$12$lambda$11$lambda$9(it, i10, i11, (V3.B) obj);
                    }
                }, 24));
            }
        }
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s onSlowMotionVideoFpsClick$lambda$14$lambda$12$lambda$11$lambda$7(int i10, V3.e1 p10) {
        kotlin.jvm.internal.l.f(p10, "p");
        p10.updateConfigItem(i10);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s onSlowMotionVideoFpsClick$lambda$14$lambda$12$lambda$11$lambda$9(b0.Y y10, int i10, int i11, V3.B configChanges) {
        kotlin.jvm.internal.l.f(configChanges, "configChanges");
        configChanges.B1(i11, y10.getComponentValue(i10));
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s onSlowMotionVideoFpsClick$lambda$14$lambda$12$lambda$3(b0.Y y10, View view, int i10, V3.e1 p10) {
        kotlin.jvm.internal.l.f(p10, "p");
        p10.expandExtraView(y10, view, i10, 4);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s onSlowMotionVideoFpsClick$lambda$14$lambda$12$lambda$5(b0.Y y10, View view, int i10, V3.j1 p10) {
        kotlin.jvm.internal.l.f(p10, "p");
        p10.xa(y10, view, i10);
        return We.s.f9920a;
    }

    private final void onSlowMotionVideoQualityClick(final View v2, final int mode, final ConfigItemType type) {
        if (v2 != null) {
            LogU.i(TAG, "onSlowMotionVideoQualityClick");
            Z.a.a().t(b0.Z.class).ifPresent(new A.K0(new lf.l() { // from class: com.android.camera2.compat.theme.custom.mm.top.x0
                @Override // lf.l
                public final Object invoke(Object obj) {
                    View view = v2;
                    int i10 = mode;
                    return TopConfigItemUtil.onSlowMotionVideoQualityClick$lambda$26$lambda$24(type, view, i10, 213, (b0.Z) obj);
                }
            }, 23));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s onSlowMotionVideoQualityClick$lambda$26$lambda$24(ConfigItemType configItemType, final View view, final int i10, final int i11, final b0.Z it) {
        kotlin.jvm.internal.l.f(it, "it");
        if (it.f()) {
            int i12 = WhenMappings.$EnumSwitchMapping$0[configItemType.ordinal()];
            if (i12 == 1) {
                V3.e1.impl().ifPresent(new P1(new lf.l() { // from class: com.android.camera2.compat.theme.custom.mm.top.w0
                    @Override // lf.l
                    public final Object invoke(Object obj) {
                        return TopConfigItemUtil.onSlowMotionVideoQualityClick$lambda$26$lambda$24$lambda$15(it, view, i11, (V3.e1) obj);
                    }
                }, 16));
            } else {
                if (i12 != 2) {
                    throw new We.h();
                }
                V3.j1.impl().ifPresent(new C0736w(new lf.l() { // from class: com.android.camera2.compat.theme.custom.mm.top.z0
                    @Override // lf.l
                    public final Object invoke(Object obj) {
                        return TopConfigItemUtil.onSlowMotionVideoQualityClick$lambda$26$lambda$24$lambda$17(it, view, i11, (V3.j1) obj);
                    }
                }, 24));
            }
        } else {
            INSTANCE.postDelayedHoverEnter(view);
            String componentValue = it.getComponentValue(i10);
            String strG = it.g(i10);
            if (componentValue != null) {
                if (componentValue.equals(strG)) {
                    return We.s.f9920a;
                }
                it.setComponentValue(i10, strG);
                V3.e1.impl().ifPresent(new A.H0(new lf.l() { // from class: com.android.camera2.compat.theme.custom.mm.top.H0
                    @Override // lf.l
                    public final Object invoke(Object obj) {
                        return TopConfigItemUtil.onSlowMotionVideoQualityClick$lambda$26$lambda$24$lambda$23$lambda$19(i11, (V3.e1) obj);
                    }
                }, 19));
                V3.B.impl().ifPresent(new C0740x0(new lf.l() { // from class: com.android.camera2.compat.theme.custom.mm.top.J0
                    @Override // lf.l
                    public final Object invoke(Object obj) {
                        return TopConfigItemUtil.onSlowMotionVideoQualityClick$lambda$26$lambda$24$lambda$23$lambda$21(it, i10, i11, (V3.B) obj);
                    }
                }, 23));
            }
        }
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s onSlowMotionVideoQualityClick$lambda$26$lambda$24$lambda$15(b0.Z z4, View view, int i10, V3.e1 p10) {
        kotlin.jvm.internal.l.f(p10, "p");
        p10.expandExtraView(z4, view, i10, 4);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s onSlowMotionVideoQualityClick$lambda$26$lambda$24$lambda$17(b0.Z z4, View view, int i10, V3.j1 p10) {
        kotlin.jvm.internal.l.f(p10, "p");
        p10.xa(z4, view, i10);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s onSlowMotionVideoQualityClick$lambda$26$lambda$24$lambda$23$lambda$19(int i10, V3.e1 p10) {
        kotlin.jvm.internal.l.f(p10, "p");
        p10.updateConfigItem(i10);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s onSlowMotionVideoQualityClick$lambda$26$lambda$24$lambda$23$lambda$21(b0.Z z4, int i10, int i11, V3.B configChanges) {
        kotlin.jvm.internal.l.f(configChanges, "configChanges");
        configChanges.B1(i11, z4.getComponentValue(i10));
        return We.s.f9920a;
    }

    private final void postDelayedHoverEnter(View v2) {
        if (v2 == null || !C0628t2.f402f.d) {
            return;
        }
        v2.postDelayed(new O1(v2, 24), 400L);
    }

    private final void showTopMenuExtra(View v2) {
        InterfaceC1065d0.impl().ifPresent(new C0713o(new O0(v2, 0), 20));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s showTopMenuExtra$lambda$34(View view, InterfaceC1065d0 ui2) {
        kotlin.jvm.internal.l.f(ui2, "ui");
        if (ui2.Wb(13, 255)) {
            V3.j1.impl().ifPresent(new A.N0(new F0(view, 1), 25));
        } else {
            o3.o oVarD = C0589l2.d(13, 255, 1);
            oVarD.d = new com.android.camera2.compat.theme.custom.mm.manually.adapter.a(view, 1);
            oVarD.f27103c = new o3.x();
            ui2.Bd(oVarD);
        }
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showTopMenuExtra$lambda$34$lambda$31(View view) {
        V3.j1.impl().ifPresent(new P0(new B0(view, 1), 3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s showTopMenuExtra$lambda$34$lambda$31$lambda$29(View view, V3.j1 p10) {
        kotlin.jvm.internal.l.f(p10, "p");
        p10.ue(view);
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s showTopMenuExtra$lambda$34$lambda$32(View view, V3.j1 p10) {
        kotlin.jvm.internal.l.f(p10, "p");
        p10.ue(view);
        return We.s.f9920a;
    }

    public final g.a getAiAudioSingleItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 182;
        aVar.f27828c = new C1646z(7);
        aVar.e = new com.android.camera2.compat.theme.custom.mm.cinemaster.j(8);
        aVar.d = new B2(9);
        aVar.f27829f = new com.android.camera.features.mode.street.a(7);
        return aVar;
    }

    public final g.a getAiDetectItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 242;
        aVar.b = GravityCompat.START;
        aVar.f27828c = new C1620l0(1);
        aVar.e = new K1.b(4);
        aVar.d = new A3.H2(9);
        aVar.f27829f = new O(4);
        return aVar;
    }

    public final g.a getAiSceneItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 201;
        aVar.f27828c = new C1629q(3);
        aVar.e = new O1.w(4);
        aVar.d = new A.O();
        aVar.f27829f = new H1.e(6);
        return aVar;
    }

    public final g.a getApertureItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 3392;
        aVar.f27831h = false;
        aVar.f27828c = new I(3);
        aVar.e = new com.android.camera2.compat.theme.custom.mm.cinemaster.k(7);
        aVar.d = new C0589l2(7);
        aVar.f27829f = new X(5);
        return aVar;
    }

    public final g.a getBackItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 217;
        aVar.b = GravityCompat.START;
        aVar.f27828c = new D(3);
        aVar.e = new Ya.d(6);
        return aVar;
    }

    public final g.a getBeautyItemBuilder() {
        boolean zM = com.android.camera.module.L.m(com.android.camera.module.L.f15593a);
        final int iN = 0;
        final boolean zIsSwitchOn = zM ? ((b0.Q) Z.a.a().v(b0.Q.class)).isSwitchOn(225) : !com.android.camera.data.data.j.N();
        final int i10 = zM ? R.string.gnm : R.string.f43;
        final int iF = zM ? c4.i.f11670a.F(zIsSwitchOn) : c4.i.f11670a.o(zIsSwitchOn);
        if (zM) {
            iN = c4.i.f11670a.n(zIsSwitchOn);
        } else {
            c4.i.f11670a.getClass();
        }
        g.a aVar = new g.a();
        aVar.f27827a = UnknownRecord.PHONETICPR_00EF;
        aVar.f27828c = new g.c() { // from class: com.android.camera2.compat.theme.custom.mm.top.K0
            @Override // r2.g.c
            public final r2.h updateResource(int i11) {
                return TopConfigItemUtil.getBeautyItemBuilder$lambda$84(iF, iN, i10, i11);
            }
        };
        aVar.e = new O1.w(5);
        aVar.d = new g.b() { // from class: com.android.camera2.compat.theme.custom.mm.top.L0
            @Override // r2.g.b
            public final C3211a updateResource(int i11) {
                return TopConfigItemUtil.getBeautyItemBuilder$lambda$91(zIsSwitchOn, i10, iF, iN, i11);
            }
        };
        aVar.f27829f = new H1.e(7);
        return aVar;
    }

    public final g.a getBeautyModeItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 188;
        aVar.f27831h = false;
        aVar.f27828c = new Y(4);
        aVar.e = new O(9);
        aVar.d = new N2(9);
        aVar.f27829f = new com.android.camera.features.mode.capture.z(8);
        return aVar;
    }

    @JacocoIgnore(ignore = false, key = "isSupportCarPanningCapture", type = 2)
    public final g.a getCarPanningCaptureItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 264;
        aVar.b = GravityCompat.START;
        aVar.f27828c = new Y(5);
        aVar.e = new O(10);
        aVar.d = new V1.A(10);
        aVar.f27829f = new com.android.camera.features.mode.capture.y(8);
        return aVar;
    }

    public final g.a getCineMasterPopupItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 145;
        aVar.f27828c = new Y(1);
        aVar.e = new O(3);
        aVar.d = new V1.A(7);
        aVar.f27829f = new com.android.camera.features.mode.capture.y(4);
        return aVar;
    }

    public final g.a getConfigEquipStreetItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 265;
        aVar.b = GravityCompat.END;
        aVar.f27828c = new C1640w(2);
        aVar.e = new com.android.camera.features.mode.capture.y(5);
        aVar.d = new Mf.f(4);
        aVar.f27829f = new c1.g(6);
        return aVar;
    }

    public final g.a getCustomShutterItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 266;
        aVar.f27828c = new B(2);
        aVar.e = new W1.l(5);
        aVar.d = new C0594m2(14);
        aVar.f27829f = new L1.b(2);
        return aVar;
    }

    public final g.a getCvTypeItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 190;
        aVar.b = GravityCompat.END;
        aVar.f27828c = new C1646z(6);
        aVar.e = new com.android.camera2.compat.theme.custom.mm.cinemaster.j(7);
        aVar.d = new B2(8);
        aVar.f27829f = new com.android.camera.features.mode.street.a(6);
        return aVar;
    }

    public final g.a getDolbyVisionItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 2850;
        aVar.f27828c = new Q(1);
        aVar.e = new ViewOnClickListenerC1637u0(1);
        aVar.d = new androidx.constraintlayout.core.a(6);
        aVar.f27829f = new K1.b(7);
        return aVar;
    }

    public final g.a getEisItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 160;
        aVar.b = GravityCompat.START;
        aVar.f27828c = new r(5);
        aVar.e = new H1.e(8);
        aVar.d = new A.Q(5);
        aVar.f27829f = new ViewOnClickListenerC1634t(3);
        return aVar;
    }

    public final g.a getFlashItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 193;
        aVar.b = GravityCompat.START;
        aVar.f27828c = new V1.k(2);
        aVar.e = new H1.e(9);
        aVar.d = new A.Q(6);
        aVar.f27829f = new ViewOnClickListenerC1634t(4);
        return aVar;
    }

    public final g.a getFriendModeItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 147;
        aVar.f27828c = new W(2);
        aVar.e = new X(4);
        aVar.d = new C0594m2(15);
        aVar.f27829f = new L1.b(3);
        return aVar;
    }

    public final g.a getHdrItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 194;
        aVar.b = GravityCompat.END;
        aVar.f27828c = new C1642x(2);
        aVar.e = new c1.g(5);
        aVar.d = new A.M(7);
        aVar.f27829f = new O1.w(3);
        return aVar;
    }

    public final g.a getInvalidItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 176;
        aVar.f27828c = new C1629q(4);
        return aVar;
    }

    public final g.a getLiveShotItemBuilder(final boolean z4) {
        g.a aVar = new g.a();
        aVar.f27827a = 206;
        aVar.b = GravityCompat.END;
        aVar.f27828c = new g.c() { // from class: com.android.camera2.compat.theme.custom.mm.top.c1
            @Override // r2.g.c
            public final r2.h updateResource(int i10) {
                return TopConfigItemUtil.getLiveShotItemBuilder$lambda$201(z4, i10);
            }
        };
        aVar.e = new View.OnClickListener() { // from class: com.android.camera2.compat.theme.custom.mm.top.d1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TopConfigItemUtil.getLiveShotItemBuilder$lambda$210(z4, view);
            }
        };
        aVar.d = new g.b() { // from class: com.android.camera2.compat.theme.custom.mm.top.e1
            @Override // r2.g.b
            public final C3211a updateResource(int i10) {
                return TopConfigItemUtil.getLiveShotItemBuilder$lambda$213(z4, i10);
            }
        };
        aVar.f27829f = new H1.e(10);
        return aVar;
    }

    public final g.a getLoficItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 2851;
        aVar.b = GravityCompat.END;
        aVar.f27831h = false;
        aVar.e = new X(6);
        aVar.d = new A.X(11);
        return aVar;
    }

    public final g.a getMasterFilterItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_R4G4B4;
        aVar.b = GravityCompat.END;
        aVar.f27828c = new E(4);
        aVar.e = new F(4);
        aVar.d = new N2(7);
        aVar.f27829f = new com.android.camera.features.mode.capture.z(5);
        return aVar;
    }

    public final g.a getMenuIndicatorItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 197;
        aVar.b = 17;
        aVar.f27828c = new C1644y(2);
        aVar.e = new c1.h(4);
        return aVar;
    }

    public final g.a getMeterItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 214;
        aVar.f27828c = new r(4);
        aVar.e = new C1.b(9);
        aVar.d = new A.P(10);
        aVar.f27829f = new c1.h(5);
        return aVar;
    }

    @JacocoIgnore(ignore = false, key = "supportGifVideoSegment", type = 0)
    public final g.a getMimojiGifItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 162;
        aVar.b = GravityCompat.END;
        aVar.f27828c = new C1632s(4);
        aVar.e = new ViewOnClickListenerC1634t(2);
        aVar.d = new androidx.concurrent.futures.a(6);
        aVar.f27829f = new com.android.camera2.compat.theme.custom.mm.cinemaster.k(4);
        return aVar;
    }

    public final g.a getMotionCaptureItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 149;
        aVar.b = GravityCompat.START;
        aVar.f27828c = new G(3);
        aVar.e = new com.android.camera.features.mode.capture.z(6);
        aVar.d = new C0644w3(8);
        aVar.f27829f = new V1.j(5);
        return aVar;
    }

    public final g.a getMultiCamReselectItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 513;
        aVar.b = GravityCompat.END;
        aVar.f27828c = new C1636u(4);
        aVar.e = new P1.c(8);
        aVar.d = new C0542c0(8);
        aVar.f27829f = new Ya.d(5);
        return aVar;
    }

    public final g.a getNewMacroModeItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 521;
        aVar.b = GravityCompat.END;
        aVar.f27828c = new B(1);
        aVar.e = new W1.l(3);
        aVar.d = new C0594m2(13);
        return aVar;
    }

    public final g.a getPortraitRepairItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR;
        aVar.b = GravityCompat.START;
        aVar.f27828c = new Y(3);
        aVar.e = new O(8);
        aVar.d = new V1.A(9);
        aVar.f27829f = new com.android.camera.features.mode.capture.y(7);
        return aVar;
    }

    public final g.a getRatioItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 210;
        aVar.b = GravityCompat.END;
        aVar.f27828c = new C1646z(4);
        aVar.e = new com.android.camera2.compat.theme.custom.mm.cinemaster.j(4);
        aVar.d = new B2(6);
        aVar.f27829f = new com.android.camera.features.mode.street.a(3);
        return aVar;
    }

    public final g.a getRawItemBuilder() {
        Boolean bool = (Boolean) Z.a.a().t(b0.V.class).map(new A2.a(new C0968b(6), 4)).orElse(Boolean.FALSE);
        g.a aVar = new g.a();
        aVar.f27827a = 237;
        aVar.b = GravityCompat.END;
        aVar.f27831h = !bool.booleanValue();
        aVar.f27828c = new L1.a(5);
        aVar.e = new P1.c(10);
        aVar.d = new C0542c0(10);
        aVar.f27829f = new Ya.d(8);
        return aVar;
    }

    public final g.a getSettingItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 224;
        aVar.d = new Mf.f(5);
        return aVar;
    }

    public final g.a getShineItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 212;
        aVar.b = GravityCompat.END;
        aVar.f27828c = new I(2);
        aVar.e = new com.android.camera2.compat.theme.custom.mm.cinemaster.k(5);
        aVar.d = new C0589l2(5);
        aVar.f27829f = new X(2);
        return aVar;
    }

    public final g.a getSlowMotionFpsItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 204;
        aVar.b = GravityCompat.END;
        aVar.f27828c = new A(2);
        aVar.e = new com.android.camera.features.mode.street.a(4);
        aVar.d = new A.W(9);
        aVar.f27829f = new W1.l(4);
        return aVar;
    }

    public final g.a getSlowMotionQualityItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 213;
        aVar.b = GravityCompat.END;
        aVar.f27831h = false;
        aVar.f27828c = new r(7);
        aVar.e = new L1.b(4);
        aVar.d = new A.W(8);
        aVar.f27829f = new c1.g(4);
        return aVar;
    }

    public final g.a getSubtitleItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 220;
        aVar.f27828c = new C1640w(3);
        aVar.e = new com.android.camera2.compat.theme.custom.mm.cinemaster.k(6);
        aVar.d = new N2(10);
        aVar.f27829f = new com.android.camera.features.mode.street.a(5);
        return aVar;
    }

    public final g.a getSuperNightVideoItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 3393;
        aVar.f27828c = new C1620l0(0);
        aVar.e = new K1.b(3);
        aVar.d = new A3.H2(8);
        aVar.f27829f = new O(2);
        return aVar;
    }

    public final g.a getTiltItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 228;
        aVar.f27828c = new C1640w(4);
        aVar.e = new com.android.camera.features.mode.capture.y(9);
        aVar.d = new Mf.f(6);
        aVar.f27829f = new c1.g(7);
        return aVar;
    }

    public final g.a getTimerBurstItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 170;
        aVar.f27828c = new L1.a(4);
        aVar.e = new O1.w(6);
        aVar.d = new androidx.constraintlayout.core.a(5);
        aVar.f27830g = getSupportedTimerBurstConfig();
        aVar.f27829f = new C1.b(10);
        return aVar;
    }

    public final g.a getTimerItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 226;
        aVar.b = GravityCompat.END;
        aVar.f27828c = new G(4);
        aVar.e = new com.android.camera.features.mode.capture.z(9);
        aVar.d = new C0644w3(9);
        aVar.f27829f = new V1.j(7);
        return aVar;
    }

    public final r2.g getTopConfigItem(int i10) {
        if (i10 == 162) {
            g.a mimojiGifItemBuilder = getMimojiGifItemBuilder();
            return B2.i(mimojiGifItemBuilder, mimojiGifItemBuilder);
        }
        if (i10 == 163) {
            g.a privacyWatermarkItemBuilder = getPrivacyWatermarkItemBuilder();
            return B2.i(privacyWatermarkItemBuilder, privacyWatermarkItemBuilder);
        }
        if (i10 == 173) {
            g.a videoQualityItemBuilder = getVideoQualityItemBuilder();
            return B2.i(videoQualityItemBuilder, videoQualityItemBuilder);
        }
        if (i10 == 174) {
            g.a videoFpsItemBuilder = getVideoFpsItemBuilder();
            return B2.i(videoFpsItemBuilder, videoFpsItemBuilder);
        }
        if (i10 == 193) {
            g.a flashItemBuilder = getFlashItemBuilder();
            return B2.i(flashItemBuilder, flashItemBuilder);
        }
        if (i10 == 194) {
            g.a hdrItemBuilder = getHdrItemBuilder();
            return B2.i(hdrItemBuilder, hdrItemBuilder);
        }
        if (i10 == 223) {
            g.a watermarkItemBuilder = getWatermarkItemBuilder();
            return B2.i(watermarkItemBuilder, watermarkItemBuilder);
        }
        if (i10 == 224) {
            g.a settingItemBuilder = getSettingItemBuilder();
            return B2.i(settingItemBuilder, settingItemBuilder);
        }
        if (i10 == 265) {
            g.a configEquipStreetItemBuilder = getConfigEquipStreetItemBuilder();
            return B2.i(configEquipStreetItemBuilder, configEquipStreetItemBuilder);
        }
        if (i10 == 266) {
            g.a customShutterItemBuilder = getCustomShutterItemBuilder();
            return B2.i(customShutterItemBuilder, customShutterItemBuilder);
        }
        if (i10 == 3392) {
            g.a apertureItemBuilder = getApertureItemBuilder();
            return B2.i(apertureItemBuilder, apertureItemBuilder);
        }
        if (i10 == 3393) {
            g.a superNightVideoItemBuilder = getSuperNightVideoItemBuilder();
            return B2.i(superNightVideoItemBuilder, superNightVideoItemBuilder);
        }
        switch (i10) {
            case 145:
                g.a cineMasterPopupItemBuilder = getCineMasterPopupItemBuilder();
                return B2.i(cineMasterPopupItemBuilder, cineMasterPopupItemBuilder);
            case 147:
                g.a friendModeItemBuilder = getFriendModeItemBuilder();
                return B2.i(friendModeItemBuilder, friendModeItemBuilder);
            case 149:
                g.a motionCaptureItemBuilder = getMotionCaptureItemBuilder();
                return B2.i(motionCaptureItemBuilder, motionCaptureItemBuilder);
            case 160:
                g.a eisItemBuilder = getEisItemBuilder();
                return B2.i(eisItemBuilder, eisItemBuilder);
            case 165:
                g.a superEisProItemBuilder = getSuperEisProItemBuilder();
                return B2.i(superEisProItemBuilder, superEisProItemBuilder);
            case 170:
                g.a timerBurstItemBuilder = getTimerBurstItemBuilder();
                return B2.i(timerBurstItemBuilder, timerBurstItemBuilder);
            case 176:
                g.a invalidItemBuilder = getInvalidItemBuilder();
                return B2.i(invalidItemBuilder, invalidItemBuilder);
            case 178:
                g.a aiAudioZoomItemBuilder = getAiAudioZoomItemBuilder();
                return B2.i(aiAudioZoomItemBuilder, aiAudioZoomItemBuilder);
            case 182:
                g.a aiAudioSingleItemBuilder = getAiAudioSingleItemBuilder();
                return B2.i(aiAudioSingleItemBuilder, aiAudioSingleItemBuilder);
            case 188:
                g.a beautyModeItemBuilder = getBeautyModeItemBuilder();
                return B2.i(beautyModeItemBuilder, beautyModeItemBuilder);
            case 190:
                g.a cvTypeItemBuilder = getCvTypeItemBuilder();
                return B2.i(cvTypeItemBuilder, cvTypeItemBuilder);
            case 197:
                g.a menuIndicatorItemBuilder = getMenuIndicatorItemBuilder();
                return B2.i(menuIndicatorItemBuilder, menuIndicatorItemBuilder);
            case 201:
                g.a aiSceneItemBuilder = getAiSceneItemBuilder();
                return B2.i(aiSceneItemBuilder, aiSceneItemBuilder);
            case 216:
                g.a blankItemBuilder = getBlankItemBuilder();
                return B2.i(blankItemBuilder, blankItemBuilder);
            case 218:
                g.a superEisItemBuilder = getSuperEisItemBuilder();
                return B2.i(superEisItemBuilder, superEisItemBuilder);
            case 220:
                g.a subtitleItemBuilder = getSubtitleItemBuilder();
                return B2.i(subtitleItemBuilder, subtitleItemBuilder);
            case 226:
                g.a timerItemBuilder = getTimerItemBuilder();
                return B2.i(timerItemBuilder, timerItemBuilder);
            case 228:
                g.a tiltItemBuilder = getTiltItemBuilder();
                return B2.i(tiltItemBuilder, tiltItemBuilder);
            case 237:
                g.a rawItemBuilder = getRawItemBuilder();
                return B2.i(rawItemBuilder, rawItemBuilder);
            case UnknownRecord.PHONETICPR_00EF /* 239 */:
                g.a beautyItemBuilder = getBeautyItemBuilder();
                return B2.i(beautyItemBuilder, beautyItemBuilder);
            case 242:
                g.a aiDetectItemBuilder = getAiDetectItemBuilder();
                return B2.i(aiDetectItemBuilder, aiDetectItemBuilder);
            case 254:
                g.a ultraPixelXXXItemBuilder = getUltraPixelXXXItemBuilder();
                return B2.i(ultraPixelXXXItemBuilder, ultraPixelXXXItemBuilder);
            case ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_B5G5R5T /* 260 */:
                g.a videoLogItemBuilder = getVideoLogItemBuilder();
                return B2.i(videoLogItemBuilder, videoLogItemBuilder);
            case ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_R4G4B4 /* 263 */:
                g.a masterFilterItemBuilder = getMasterFilterItemBuilder();
                return B2.i(masterFilterItemBuilder, masterFilterItemBuilder);
            case 521:
                g.a newMacroModeItemBuilder = getNewMacroModeItemBuilder();
                return B2.i(newMacroModeItemBuilder, newMacroModeItemBuilder);
            case 2848:
                g.a aiAudioTrackItemBuilder = getAiAudioTrackItemBuilder();
                return B2.i(aiAudioTrackItemBuilder, aiAudioTrackItemBuilder);
            case 2850:
                g.a dolbyVisionItemBuilder = getDolbyVisionItemBuilder();
                return B2.i(dolbyVisionItemBuilder, dolbyVisionItemBuilder);
            default:
                switch (i10) {
                    case 204:
                        g.a slowMotionFpsItemBuilder = getSlowMotionFpsItemBuilder();
                        return B2.i(slowMotionFpsItemBuilder, slowMotionFpsItemBuilder);
                    case MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR /* 205 */:
                        g.a portraitRepairItemBuilder = getPortraitRepairItemBuilder();
                        return B2.i(portraitRepairItemBuilder, portraitRepairItemBuilder);
                    case 206:
                        g.a liveShotItemBuilder = getLiveShotItemBuilder(Z.a.f().L());
                        liveShotItemBuilder.getClass();
                        return new r2.g(liveShotItemBuilder);
                    default:
                        switch (i10) {
                            case 209:
                                g.a ultraPixelItemBuilder = getUltraPixelItemBuilder();
                                return B2.i(ultraPixelItemBuilder, ultraPixelItemBuilder);
                            case 210:
                                g.a ratioItemBuilder = getRatioItemBuilder();
                                return B2.i(ratioItemBuilder, ratioItemBuilder);
                            case 211:
                                g.a videoPrompterItemBuilder = getVideoPrompterItemBuilder();
                                return B2.i(videoPrompterItemBuilder, videoPrompterItemBuilder);
                            case 212:
                                g.a shineItemBuilder = getShineItemBuilder();
                                return B2.i(shineItemBuilder, shineItemBuilder);
                            case 213:
                                g.a slowMotionQualityItemBuilder = getSlowMotionQualityItemBuilder();
                                return B2.i(slowMotionQualityItemBuilder, slowMotionQualityItemBuilder);
                            case 214:
                                g.a meterItemBuilder = getMeterItemBuilder();
                                return B2.i(meterItemBuilder, meterItemBuilder);
                            default:
                                throw new IllegalArgumentException(C0644w3.i("Illegal config item: ", i10));
                        }
                }
        }
    }

    public final g.a getUltraPixelItemBuilder() {
        Boolean bool = (Boolean) Z.a.a().t(C1293d0.class).map(new Ya.a(new Bg.t(3), 1)).orElse(Boolean.FALSE);
        g.a aVar = new g.a();
        aVar.f27827a = 209;
        aVar.b = GravityCompat.END;
        aVar.f27831h = !bool.booleanValue();
        aVar.f27828c = new C1620l0(3);
        aVar.e = new K1.b(6);
        aVar.d = new A3.H2(11);
        aVar.f27829f = new O(6);
        return aVar;
    }

    public final g.a getUltraPixelXXXItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 254;
        aVar.b = GravityCompat.END;
        aVar.f27828c = new C1620l0(2);
        aVar.e = new K1.b(5);
        aVar.d = new A3.H2(10);
        aVar.f27829f = new O(5);
        return aVar;
    }

    public final g.a getVideoFpsItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 174;
        aVar.b = GravityCompat.END;
        aVar.f27828c = new E(5);
        aVar.e = new F(5);
        aVar.d = new N2(8);
        aVar.f27829f = new com.android.camera.features.mode.capture.z(7);
        return aVar;
    }

    public final g.a getVideoLogItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_B5G5R5T;
        aVar.f27828c = new V1.i(3);
        aVar.e = new V1.j(6);
        aVar.d = new A.N(11);
        aVar.f27829f = new C1.b(11);
        return aVar;
    }

    public final g.a getVideoPrompterItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 211;
        aVar.f27828c = new r(3);
        aVar.e = new C1.b(8);
        aVar.d = new A.S(10);
        aVar.f27829f = new com.android.camera2.compat.theme.custom.mm.cinemaster.j(5);
        return aVar;
    }

    public final g.a getVideoQualityItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 173;
        aVar.b = GravityCompat.END;
        aVar.f27831h = false;
        aVar.f27828c = new C1646z(5);
        aVar.e = new com.android.camera2.compat.theme.custom.mm.cinemaster.j(6);
        aVar.d = new C0589l2(6);
        aVar.f27829f = new X(3);
        return aVar;
    }

    public final g.a getWatermarkItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 223;
        aVar.b = GravityCompat.END;
        aVar.f27828c = new W(1);
        aVar.e = new X(1);
        aVar.d = new A.X(10);
        aVar.f27829f = new ViewOnClickListenerC1637u0(0);
        return aVar;
    }

    public final g.a getWorkspaceItemBuilder() {
        g.a aVar = new g.a();
        aVar.f27827a = 172;
        aVar.b = GravityCompat.END;
        aVar.f27828c = new E(3);
        aVar.e = new F(3);
        aVar.d = new N2(6);
        aVar.f27829f = new com.android.camera.features.mode.capture.z(4);
        return aVar;
    }
}
