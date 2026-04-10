package A;

import A3.C0671c2;
import android.os.Bundle;
import androidx.constraintlayout.core.state.Interpolator;
import androidx.constraintlayout.core.state.Transition;
import com.android.camera.R;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.google.android.datatransport.Transformer;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.Rating;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.extractor.DefaultExtractorsFactory;
import com.google.android.exoplayer2.util.Consumer;
import com.google.android.exoplayer2.util.Log;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.send.DataTransportCrashlyticsReportSender;
import com.xiaomi.idm.api.IDMServer;
import java.io.PrintStream;
import java.lang.reflect.Constructor;
import okhttp3.Call;
import okhttp3.EventListener;
import org.apache.poi.util.POILogger;
import r2.C3211a;
import r2.g;
import z8.C3764d;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class W implements g.b, Interpolator, Bundleable.Creator, Consumer, DefaultExtractorsFactory.ExtensionLoader.ConstructorSupplier, Transformer, EventListener.Factory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f179a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [androidx.constraintlayout.core.state.Transition.getInterpolator(int, java.lang.String):androidx.constraintlayout.core.state.Interpolator, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getSlowMotionFpsItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getSlowMotionQualityItemBuilder():r2.g$a, com.google.android.exoplayer2.Rating.<clinit>():void, com.google.android.exoplayer2.extractor.DefaultExtractorsFactory.<clinit>():void, com.google.firebase.crashlytics.internal.send.DataTransportCrashlyticsReportSender.<clinit>():void] */
    public /* synthetic */ W(int i10) {
        this.f179a = i10;
    }

    public static String a(long j10, String str, StringBuilder sb2) {
        sb2.append(System.currentTimeMillis() - j10);
        sb2.append(str);
        return sb2.toString();
    }

    public static String b(IDMServer iDMServer, StringBuilder sb2, String str) {
        sb2.append(iDMServer.getClientId());
        sb2.append(str);
        return sb2.toString();
    }

    public static String c(Class cls, String str) {
        return str + cls;
    }

    public static String d(Exception exc, String str) {
        return str + exc;
    }

    public static String e(String str, Integer num) {
        return str + num;
    }

    public static String f(String str, String str2) {
        StringBuffer stringBuffer = new StringBuffer(str);
        stringBuffer.append(str2);
        return stringBuffer.toString();
    }

    public static String g(StringBuffer stringBuffer, String str, int i10) {
        stringBuffer.append(i10);
        stringBuffer.append(str);
        return stringBuffer.toString();
    }

    public static String h(StringBuilder sb2, String str, String str2) {
        sb2.append(str);
        sb2.append(str2);
        return sb2.toString();
    }

    public static void i(int i10, String str, String str2) {
        Log.w(str2, str + i10);
    }

    public static void j(PrintStream printStream, String str, String str2, String str3, String str4) {
        printStream.println(str);
        printStream.println(str2);
        printStream.println(str3);
        printStream.println(str4);
    }

    public static void k(String str, int i10, POILogger pOILogger, int i11) {
        pOILogger.log(i11, str + i10);
    }

    public static void l(StringBuilder sb2, String str, int i10) {
        sb2.append(i10);
        android.util.Log.d(str, sb2.toString());
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: ?: TERNARY null = ((r1v0 int) != (1 int)) ? (wrap:java.lang.String:?: TERNARY null = ((r1v0 int) != (2 int)) ? (wrap:java.lang.String:?: TERNARY null = ((r1v0 int) != (3 int)) ? ("null") : ("OUT_VARIANCE")) : ("IN_VARIANCE")) : ("INVARIANT") */
    public static /* synthetic */ String m(int i10) {
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? "null" : "OUT_VARIANCE" : "IN_VARIANCE" : "INVARIANT";
    }

    @Override // com.google.android.exoplayer2.util.Consumer
    public void accept(Object obj) {
        ((DrmSessionEventListener.EventDispatcher) obj).drmKeysRestored();
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.firebase.crashlytics.internal.send.DataTransportCrashlyticsReportSender.a(com.google.firebase.crashlytics.internal.model.CrashlyticsReport):byte[] */
    @Override // com.google.android.datatransport.Transformer
    public Object apply(Object obj) {
        return DataTransportCrashlyticsReportSender.lambda$static$0((CrashlyticsReport) obj);
    }

    @Override // okhttp3.EventListener.Factory
    public EventListener create(Call it) {
        kotlin.jvm.internal.l.f(it, "it");
        return new B8.a(C3764d.b);
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.exoplayer2.Rating.a(android.os.Bundle):com.google.android.exoplayer2.Rating */
    @Override // com.google.android.exoplayer2.Bundleable.Creator
    public Bundleable fromBundle(Bundle bundle) {
        return Rating.fromBundle(bundle);
    }

    @Override // com.google.android.exoplayer2.extractor.DefaultExtractorsFactory.ExtensionLoader.ConstructorSupplier
    public Constructor getConstructor() {
        return DefaultExtractorsFactory.getMidiExtractorConstructor();
    }

    @Override // androidx.constraintlayout.core.state.Interpolator
    public float getInterpolation(float f10) {
        return Transition.lambda$getInterpolator$3(f10);
    }

    @Override // r2.g.b
    public C3211a updateResource(int i10) {
        switch (this.f179a) {
            case 2:
                int i11 = Sa.h.config_name_privacy_watermark;
                boolean zP = C0671c2.p();
                int iE = c4.i.f11670a.E();
                C3211a c3211a = new C3211a();
                c3211a.f27802a = iE;
                c3211a.b = 0;
                c3211a.f27803c = i11;
                c3211a.f27804f = null;
                c3211a.f27805g = zP;
                c3211a.f27806h = true;
                c3211a.f27807i = null;
                c3211a.d = -1;
                c3211a.e = null;
                c3211a.f27808j = false;
                c3211a.f27809k = true;
                return c3211a;
            case 8:
                return TopConfigItemUtil.getSlowMotionQualityItemBuilder$lambda$364(i10);
            case 9:
                return TopConfigItemUtil.getSlowMotionFpsItemBuilder$lambda$356(i10);
            case 20:
                com.android.camera.data.data.c cVar = (com.android.camera.data.data.c) Z.a.g().v(d0.d.class);
                C3211a c3211a2 = new C3211a();
                c3211a2.f27802a = 0;
                c3211a2.b = 0;
                c3211a2.f27803c = -1;
                c3211a2.f27804f = null;
                c3211a2.f27805g = false;
                c3211a2.f27806h = true;
                c3211a2.f27807i = cVar;
                c3211a2.d = -1;
                c3211a2.e = null;
                c3211a2.f27808j = false;
                c3211a2.f27809k = true;
                return c3211a2;
            default:
                boolean zJ0 = com.android.camera.data.data.o.j0();
                C3211a c3211a3 = new C3211a();
                c3211a3.f27802a = R.drawable.ic_vector_tap_shoot_top;
                c3211a3.b = 0;
                c3211a3.f27803c = R.string.gbg;
                c3211a3.f27804f = null;
                c3211a3.f27805g = zJ0;
                c3211a3.f27806h = true;
                c3211a3.f27807i = null;
                c3211a3.d = -1;
                c3211a3.e = null;
                c3211a3.f27808j = false;
                c3211a3.f27809k = true;
                return c3211a3;
        }
    }
}
