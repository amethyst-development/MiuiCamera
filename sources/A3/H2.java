package A3;

import V1.G;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.Bundle;
import android.util.Log;
import com.android.camera.R;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.Timeline;
import com.google.android.material.carousel.MaskableFrameLayout;
import com.google.android.material.shape.CornerSize;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.xiaomi.milab.videosdk.interfaces.TimelineCallback;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import r2.C3211a;
import r2.g;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class H2 implements TimelineCallback, g.b, Bundleable.Creator, ShapeAppearanceModel.CornerSizeUnaryOperator, z.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f491a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getAiDetectItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getSuperNightVideoItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getUltraPixelItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getUltraPixelXXXItemBuilder():r2.g$a, com.google.android.exoplayer2.Timeline.Window.<clinit>():void, com.google.android.material.carousel.MaskableFrameLayout.setShapeAppearanceModel(com.google.android.material.shape.ShapeAppearanceModel):void] */
    public /* synthetic */ H2(int i10) {
        this.f491a = i10;
    }

    public static int a(int i10, int i11, int i12, int i13) {
        return ((i10 - i11) - i12) - i13;
    }

    public static int b(int i10, int i11, String str) {
        return (str.hashCode() + i10) * i11;
    }

    public static int c(int i10, String str) {
        return String.valueOf(str).length() + i10;
    }

    public static V1.G e() {
        return new G.a().a();
    }

    public static Object f(int i10, ArrayList arrayList) {
        return arrayList.get(arrayList.size() - i10);
    }

    public static Object g(int i10, List list) {
        return list.get(list.size() - i10);
    }

    public static String h(int i10, String str, String str2) {
        StringBuffer stringBuffer = new StringBuffer(str);
        stringBuffer.append(i10);
        stringBuffer.append(str2);
        return stringBuffer.toString();
    }

    public static StringBuilder i(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(str2);
        return sb2;
    }

    public static /* synthetic */ void j(int i10, String str) {
        if (i10 != 0) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException(kotlin.jvm.internal.l.i(str));
        kotlin.jvm.internal.l.j(nullPointerException, kotlin.jvm.internal.l.class.getName());
        throw nullPointerException;
    }

    public static void k(int i10, String str, String str2) {
        Log.w(str2, str + i10);
    }

    public static boolean l(String str) {
        return new File(str).exists();
    }

    public static void m(int i10, String str, String str2) {
        Log.d(str2, str + i10);
    }

    public static /* synthetic */ String n(int i10) {
        switch (i10) {
            case 1:
                return "DIALOG_START";
            case 2:
                return "ASR_RESULT_RECEIVING";
            case 3:
                return "ASR_STREAM_FINISH";
            case 4:
                return "ASR_RESULT_FINISH";
            case 5:
                return "TTS_START";
            case 6:
                return "TTS_DATA_RECEIVING";
            case 7:
                return "TTS_FINISH";
            case 8:
                return "DIALOG_FINISH";
            default:
                return "null";
        }
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.material.carousel.MaskableFrameLayout.a(com.google.android.material.shape.CornerSize):com.google.android.material.shape.CornerSize */
    @Override // com.google.android.material.shape.ShapeAppearanceModel.CornerSizeUnaryOperator
    public CornerSize apply(CornerSize cornerSize) {
        return MaskableFrameLayout.lambda$setShapeAppearanceModel$0(cornerSize);
    }

    @Override // z.e
    public Object d(z.b bVar) {
        return new PorterDuffColorFilter(Y.d.f10231c.a(R.color.black, true), PorterDuff.Mode.SRC_ATOP);
    }

    @Override // com.google.android.exoplayer2.Bundleable.Creator
    public Bundleable fromBundle(Bundle bundle) {
        return Timeline.Window.fromBundle(bundle);
    }

    @Override // com.xiaomi.milab.videosdk.interfaces.TimelineCallback
    public void onTimelineStarted() {
        com.android.camera.log.Log.d("VlogProPlayer", "onTimelineStarted", new Object[0]);
    }

    @Override // r2.g.b
    public C3211a updateResource(int i10) {
        switch (this.f491a) {
            case 8:
                return TopConfigItemUtil.getSuperNightVideoItemBuilder$lambda$392(i10);
            case 9:
                return TopConfigItemUtil.getAiDetectItemBuilder$lambda$62(i10);
            case 10:
                return TopConfigItemUtil.getUltraPixelXXXItemBuilder$lambda$450(i10);
            case 11:
                return TopConfigItemUtil.getUltraPixelItemBuilder$lambda$434(i10);
            default:
                boolean zG = Eh.a.g();
                C3211a c3211a = new C3211a();
                c3211a.f27802a = R.drawable.ic_watermark_top_cloud_config;
                c3211a.b = 0;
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
    }
}
