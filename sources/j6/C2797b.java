package j6;

import A.U3;
import Bg.l;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoIgnore;
import com.market.sdk.utils.Constants$Properties;
import com.xiaomi.camera.rx.CameraSchedulers;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import w7.C3594c;

/* JADX INFO: renamed from: j6.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2797b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final boolean f22958A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final boolean f22959B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final boolean f22960C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final boolean f22961D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final int f22962E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final int f22963F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final boolean f22964G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final boolean f22965H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final boolean f22966I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final boolean f22967J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final boolean f22968K;
    public static final boolean L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final int f22969M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final boolean f22970N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static final int f22971O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public static final boolean f22972P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final boolean f22973Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public static final boolean f22974R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public static final String f22975S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final boolean f22976T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final boolean f22977U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final int f22978V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final boolean f22979W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public static final String f22980X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final boolean f22981Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final long f22982Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f22983a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final List<String> f22984a0;
    public static final boolean b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final List<String> f22985b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f22986c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static String f22987c0;
    public static final boolean d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static volatile String f22988d0;
    public static final boolean e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final boolean f22989e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final boolean f22990f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f22991g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final boolean f22992h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final boolean f22993i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final boolean f22994j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final boolean f22995k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final boolean f22996l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f22997m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final long f22998n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f22999o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f23000p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final boolean f23001q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f23002r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String f23003s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final boolean f23004t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final boolean f23005u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final boolean f23006v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final boolean f23007w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final boolean f23008x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final boolean f23009y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f23010z;

    static {
        boolean z4 = C3594c.d;
        boolean z7 = !z4;
        f22983a = z7;
        b = Wb.f.c("camera_dump_parameters", z7);
        boolean z10 = false;
        f22986c = Wb.f.c("camera_dump_bug_report", false);
        d = Wb.f.c("cam.app.debug.fps", false);
        e = Wb.f.c("cam.app.debug.performance", false);
        f22990f = Wb.f.c("cam.debug.fd.dump", false);
        Wb.f.c("xiaomi.camera.DolbyVision.Brightness", false);
        f22991g = Wb.f.c("dump_water_mark", false);
        f22992h = Wb.f.c("persist.vendor.camera.mtbf.test", false);
        f22993i = Wb.f.c("persist.camera.stresstest.trace", false);
        f22994j = Wb.f.c("camera.test.auto", false);
        f22995k = Wb.f.c("camera.test.immuneSystem.forceOn", false);
        f22996l = Wb.f.c("kill_camera_service_enable", z4);
        f22997m = Wb.f.e("persist.mibokeh.depth.scale", 1);
        f22998n = Wb.f.f("animation_time_multiple", 1L);
        f22999o = Wb.f.b("ro.vendor.display.type", null);
        f23000p = Wb.f.e(Constants$Properties.RO_MI_OS_VERSION_CODE, 0);
        f23001q = Wb.f.c("persist.vendor.low.cutoff", false);
        f23002r = Wb.f.b("ro.boot.product.theme_customize", "");
        f23003s = Wb.f.b("ro.theme_customize", "");
        f23004t = Wb.f.c("camera.debug.theme_customize.disabled", false);
        f23005u = Wb.f.c("debug.vendor.camera.app.quickshot.enable", false);
        f23006v = Wb.f.c("camera.lab.options", false);
        f23007w = Wb.f.c("camera.ExternalFrameProcessor.power.test", false);
        f23008x = Wb.f.c("camera.feature.saliencychecker", false);
        f23009y = Wb.f.c("camera.feature.clone", false);
        f23010z = Wb.f.e("camera.support.mimoji.version", -1);
        f22958A = Wb.f.c("camera.skip.multi", false);
        f22959B = Wb.f.c("camera.skip.imageprocessor", false);
        f22960C = Wb.f.c("camera.skip.render", false);
        f22961D = Wb.f.c("show_debug_info_as_watermark", false);
        f22962E = Wb.f.e("camera.sat.enabled", 0);
        f22963F = Wb.f.e("camera.moremode.type", 0);
        f22964G = Wb.f.c("camera.photo.manually.focus.enabled", false);
        f22965H = Wb.f.c("camera.drag.layout.enabled", false);
        f22966I = Wb.f.c("camera.ocr.enabled", true);
        f22967J = Wb.f.c("camera.ev.adjust.rect.enabled", false);
        f22968K = Wb.f.c("camera.polaroid.mode.enabled", false);
        L = Wb.f.c("camera.debug.highDynamicColor.forceEnable", false);
        f22969M = Wb.f.e("camera.debug.facesRect.showTime", -1);
        f22970N = Wb.f.c("camera.test.ai.beauty.mode.enabled", false);
        f22971O = Wb.f.e("camera.debug.capture.jpegQuality", 0);
        f22972P = Wb.f.c("camera.feature.NewPortraitBokehTag", false);
        f22973Q = Wb.f.c("camera.debug.preview.10bit", false);
        f22974R = Wb.f.c("camera.debug.agent", false);
        boolean zC = Wb.f.c("persist.sys.cam_lowmem_restart", false);
        boolean zC2 = Wb.f.c("persist.sys.cam_4glowmem_restart", false);
        boolean zC3 = Wb.f.c("persist.sys.cam_3glowmem_restart", false);
        f22975S = Wb.f.b("camera.debug.image.switch.animation.params", "true;360;SineEaseInInterpolator");
        f22976T = Wb.f.c("camera.debug.mivi3.output.jpeg", false);
        f22977U = Wb.f.c("camera.debug.infinity.quick.snapshot", false);
        f22978V = Wb.f.e("vendor.debug.camera.liveshot.version", 0);
        f22979W = Wb.f.c("camera.debug.safe.check.disable", true);
        f22980X = Wb.f.b("camera.debug.zoom_vibrate", null);
        f22981Y = Wb.f.c("camera_debug_quickview_public", false);
        f22982Z = Wb.f.f("camera.debug.setting.upload.minimum.latency", 0L);
        f22984a0 = Arrays.asList("TW", "KR", "SA", "US", "CA", "BR", "CO", "MX", "PH");
        f22985b0 = Arrays.asList("KR", "JP");
        int i10 = C2801f.b;
        if (i10 > 4 || ((i10 == 4 && (zC2 || zC)) || (i10 == 3 && zC3))) {
            z10 = true;
        }
        f22989e0 = z10;
    }

    public static boolean a() {
        return C3594c.f29862h.contains(Build.DEVICE) && !f22995k;
    }

    public static boolean b() {
        return Locale.CHINESE.getLanguage().equals(Locale.getDefault().getLanguage());
    }

    public static boolean c() {
        return Locale.ENGLISH.getLanguage().equals(Locale.getDefault().getLanguage());
    }

    public static boolean d(String str) {
        Locale locale = Locale.getDefault();
        return !TextUtils.isEmpty(str) && !TextUtils.isEmpty("CN") && locale.getLanguage().contains(str) && locale.getCountry().contains("CN");
    }

    @JacocoIgnore(ignore = false, key = "isGlobalDevice", type = 1)
    public static void e(@NonNull Context context) {
        f22987c0 = Wb.f.b("ro.miui.region", "");
        if ("jp_kd".equals(Wb.f.a("ro.miui.customized.region")) || "jp_sb".equals(Wb.f.a("ro.miui.customized.region"))) {
            f22987c0 = "JP";
        }
        if (TextUtils.equals(f22988d0, f22987c0)) {
            return;
        }
        f22988d0 = f22987c0;
        l.u(CameraSchedulers.sCameraWorkScheduler, new U3(context, 20));
    }
}
