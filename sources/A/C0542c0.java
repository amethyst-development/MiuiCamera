package A;

import V1.F;
import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import com.android.camera.R;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.source.hls.HlsExtractorFactory;
import com.google.android.exoplayer2.source.hls.HlsMediaChunkExtractor;
import com.google.android.exoplayer2.source.hls.MediaParserHlsMediaChunkExtractor;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import d0.C2189b;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import r2.C3211a;
import r2.g;
import s5.C3316a;

/* JADX INFO: renamed from: A.c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0542c0 implements g.b, Bundleable.Creator, HlsExtractorFactory, C3316a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f271a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getAiAudioZoomItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getMultiCamReselectItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getRawItemBuilder():r2.g$a, com.google.android.exoplayer2.Timeline.Period.<clinit>():void, com.google.android.exoplayer2.source.hls.MediaParserHlsMediaChunkExtractor.<clinit>():void] */
    public /* synthetic */ C0542c0(int i10) {
        this.f271a = i10;
    }

    public static double b(double d, double d10, double d11) {
        return (Math.atan(d) / d10) * d11;
    }

    public static float d(float f10, float f11, float f12, float f13) {
        return ((f10 - f11) * f12) + f13;
    }

    public static int e(int i10, int i11, int i12, int i13) {
        return ((i10 - i11) * i12) + i13;
    }

    public static V1.F f() {
        return new F.a().a();
    }

    public static Object g(Class cls) {
        Object objV = Z.a.a().v(cls);
        kotlin.jvm.internal.l.c(objV);
        return objV;
    }

    public static String h(char c6, String str, String str2) {
        return str + str2 + c6;
    }

    public static String i(int i10, String str, int i11) {
        StringBuilder sb2 = new StringBuilder(i10);
        sb2.append(str);
        sb2.append(i11);
        return sb2.toString();
    }

    public static String j(StringBuilder sb2, double d, String str) {
        sb2.append(d);
        sb2.append(str);
        return sb2.toString();
    }

    public static String k(StringBuilder sb2, String str, int i10) {
        sb2.append(i10);
        sb2.append(str);
        return sb2.toString();
    }

    public static Throwable l(ClassNotFoundException classNotFoundException) {
        return new NoClassDefFoundError().initCause(classNotFoundException);
    }

    public static void m(float f10, float f11, float f12, PointF pointF, float f13) {
        pointF.set(f12 - (f10 * f11), f13);
    }

    public static void n(int i10, HashMap map, String str, int i11, String str2) {
        map.put(str, Integer.valueOf(i10));
        map.put(str2, Integer.valueOf(i11));
    }

    public static void o(long j10, String str, String str2) {
        Log.d(str2, str + j10);
    }

    public static void p(ValueAnimator valueAnimator) {
        valueAnimator.setInterpolator(new Ui.g());
    }

    public static void q(StringBuilder sb2, int i10, String str, String str2) {
        sb2.append(i10);
        sb2.append(str);
        sb2.append(str2);
    }

    @Override // s5.C3316a.b
    public void a(View view) {
        M.i.f(view, null);
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.exoplayer2.source.hls.MediaParserHlsMediaChunkExtractor.a(android.net.Uri, com.google.android.exoplayer2.Format, java.util.List, com.google.android.exoplayer2.util.TimestampAdjuster, java.util.Map, com.google.android.exoplayer2.extractor.ExtractorInput, com.google.android.exoplayer2.analytics.PlayerId):com.google.android.exoplayer2.source.hls.HlsMediaChunkExtractor */
    @Override // com.google.android.exoplayer2.source.hls.HlsExtractorFactory
    public HlsMediaChunkExtractor createExtractor(Uri uri, Format format, List list, TimestampAdjuster timestampAdjuster, Map map, ExtractorInput extractorInput, PlayerId playerId) {
        return MediaParserHlsMediaChunkExtractor.lambda$static$0(uri, format, list, timestampAdjuster, map, extractorInput, playerId);
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.exoplayer2.Timeline.Period.a(android.os.Bundle):com.google.android.exoplayer2.Timeline$Period */
    @Override // com.google.android.exoplayer2.Bundleable.Creator
    public Bundleable fromBundle(Bundle bundle) {
        return Timeline.Period.fromBundle(bundle);
    }

    @Override // r2.g.b
    public C3211a updateResource(int i10) {
        switch (this.f271a) {
            case 8:
                return TopConfigItemUtil.getMultiCamReselectItemBuilder$lambda$290(i10);
            case 9:
                return TopConfigItemUtil.getAiAudioZoomItemBuilder$lambda$56(i10);
            case 10:
                return TopConfigItemUtil.getRawItemBuilder$lambda$335(i10);
            default:
                boolean z4 = com.android.camera.data.data.o.E() || com.android.camera.data.data.o.K() || !((C2189b) Z.a.g().v(C2189b.class)).getComponentValue(i10).equals("off");
                C3211a c3211a = new C3211a();
                c3211a.f27802a = R.drawable.ic_vector_rl_jiugongge;
                c3211a.b = 0;
                c3211a.f27803c = R.string.gb0;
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
    }
}
