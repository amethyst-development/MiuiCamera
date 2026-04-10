package K2;

import V1.C;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.constraintlayout.core.state.Interpolator;
import androidx.constraintlayout.core.state.Transition;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.analytics.DefaultAnalyticsCollector;
import com.google.android.exoplayer2.util.FlagSet;
import com.google.android.exoplayer2.util.ListenerSet;
import com.google.android.exoplayer2.video.VideoSize;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.ComponentRegistrarProcessor;
import com.xiaomi.ocr.sdk_ocr.OCRData;
import io.reactivex.functions.Predicate;
import java.util.List;
import miuix.animation.controller.AnimState;
import miuix.animation.property.ViewProperty;
import org.apache.poi.ss.formula.eval.ValueEval;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j implements Interpolator, Bundleable.Creator, ListenerSet.IterationFinishedEvent, ComponentRegistrarProcessor, Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4224a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [androidx.constraintlayout.core.state.Transition.getInterpolator(int, java.lang.String):androidx.constraintlayout.core.state.Interpolator, com.google.android.exoplayer2.Timeline.<clinit>():void, com.google.android.exoplayer2.analytics.DefaultAnalyticsCollector.<init>(com.google.android.exoplayer2.util.Clock):void, com.google.android.exoplayer2.video.VideoSize.<clinit>():void, com.xiaomi.camera.features.ocr.ui.fragments.FragmentOCRContent.Db(com.xiaomi.camera.features.ocr.ui.fragments.FragmentOCRContent):void] */
    public /* synthetic */ j(int i10) {
        this.f4224a = i10;
    }

    public static double a(double d, double d10, double d11) {
        return (Math.sin(d) * d10) + d11;
    }

    public static int b(int i10, int i11, int i12) {
        return (i11 - C3290b.p(i10).width()) / i12;
    }

    public static int c(int i10, int i11, int i12, int i13) {
        return (i10 * i11) + i12 + i13;
    }

    public static int d(int i10, int i11, long j10) {
        return (Long.hashCode(j10) + i10) * i11;
    }

    public static int e(int i10, int i11, boolean z4) {
        return (Boolean.hashCode(z4) + i10) * i11;
    }

    public static C f(int i10) {
        C.a aVar = new C.a();
        aVar.b(i10);
        return aVar.a();
    }

    public static String g(int i10, String str, String str2) {
        return str + i10 + str2;
    }

    public static String h(Class cls, String str) {
        return cls + str;
    }

    public static String i(ValueEval valueEval, StringBuilder sb2, String str) {
        sb2.append(valueEval.getClass().getName());
        sb2.append(str);
        return sb2.toString();
    }

    public static StringBuilder j(String str, float f10, String str2, float f11, String str3) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(f10);
        sb2.append(str2);
        sb2.append(f11);
        sb2.append(str3);
        return sb2;
    }

    public static AnimState k(String str, ViewProperty viewProperty, double d) {
        return new AnimState(str).add(viewProperty, d);
    }

    public static boolean l() {
        return MiThemeCompat.getImpl().getOperationNewTopMenu().isSettingEntranceInMenu();
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.exoplayer2.video.VideoSize.a(android.os.Bundle):com.google.android.exoplayer2.video.VideoSize */
    @Override // com.google.android.exoplayer2.Bundleable.Creator
    public Bundleable fromBundle(Bundle bundle) {
        switch (this.f4224a) {
            case 10:
                return Timeline.fromBundle(bundle);
            default:
                return VideoSize.lambda$static$0(bundle);
        }
    }

    @Override // androidx.constraintlayout.core.state.Interpolator
    public float getInterpolation(float f10) {
        return Transition.lambda$getInterpolator$7(f10);
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.exoplayer2.analytics.DefaultAnalyticsCollector.g(com.google.android.exoplayer2.analytics.AnalyticsListener, com.google.android.exoplayer2.util.FlagSet):void */
    @Override // com.google.android.exoplayer2.util.ListenerSet.IterationFinishedEvent
    public void invoke(Object obj, FlagSet flagSet) {
        DefaultAnalyticsCollector.lambda$new$0((AnalyticsListener) obj, flagSet);
    }

    @Override // com.google.firebase.components.ComponentRegistrarProcessor
    public List processRegistrar(ComponentRegistrar componentRegistrar) {
        return componentRegistrar.getComponents();
    }

    @Override // io.reactivex.functions.Predicate
    public boolean test(Object obj) {
        return !TextUtils.isEmpty(((OCRData.OCRResult) obj).total_text);
    }
}
