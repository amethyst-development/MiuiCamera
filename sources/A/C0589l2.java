package A;

import android.os.Bundle;
import androidx.constraintlayout.core.state.Interpolator;
import androidx.constraintlayout.core.state.Transition;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.extractor.DefaultExtractorsFactory;
import com.google.android.exoplayer2.util.ListenerSet;
import com.xiaomi.camera.mivi.qcom.MockCameraImageReceiver;
import java.lang.reflect.Constructor;
import java.util.Objects;
import okhttp3.Call;
import org.apache.poi.util.HexDump;
import r2.C3211a;
import r2.g;

/* JADX INFO: renamed from: A.l2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0589l2 implements Interpolator, g.b, ListenerSet.Event, Bundleable.Creator, DefaultExtractorsFactory.ExtensionLoader.ConstructorSupplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f334a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [androidx.constraintlayout.core.state.Transition.getInterpolator(int, java.lang.String):androidx.constraintlayout.core.state.Interpolator, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getApertureItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getShineItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getVideoQualityItemBuilder():r2.g$a, com.google.android.exoplayer2.ExoPlayerImpl.ComponentListener.onRenderedFirstFrame(java.lang.Object, long):void, com.google.android.exoplayer2.Player.PositionInfo.<clinit>():void, com.google.android.exoplayer2.extractor.DefaultExtractorsFactory.<clinit>():void] */
    public /* synthetic */ C0589l2(int i10) {
        this.f334a = i10;
    }

    public static String a(MockCameraImageReceiver mockCameraImageReceiver, StringBuilder sb2) {
        sb2.append(mockCameraImageReceiver.hashCode());
        return sb2.toString();
    }

    public static StringBuilder b(int i10, int i11, String str, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(i10);
        sb2.append(str2);
        sb2.append(i11);
        sb2.append(str3);
        return sb2;
    }

    public static StringBuilder c(long j10, String str, String str2) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(j10);
        sb2.append(str2);
        return sb2;
    }

    public static o3.o d(int i10, int i11, int i12) {
        o3.o oVar = new o3.o();
        oVar.d(i10, i11, i12);
        return oVar;
    }

    public static void e(StringBuffer stringBuffer, String str, int i10) {
        stringBuffer.append(HexDump.shortToHex(i10));
        stringBuffer.append(str);
    }

    public static void f(Call call) {
        Objects.toString(call.request().url());
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.exoplayer2.Player.PositionInfo.a(android.os.Bundle):com.google.android.exoplayer2.Player$PositionInfo */
    @Override // com.google.android.exoplayer2.Bundleable.Creator
    public Bundleable fromBundle(Bundle bundle) {
        return Player.PositionInfo.fromBundle(bundle);
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.exoplayer2.extractor.DefaultExtractorsFactory.b():java.lang.reflect.Constructor */
    @Override // com.google.android.exoplayer2.extractor.DefaultExtractorsFactory.ExtensionLoader.ConstructorSupplier
    public Constructor getConstructor() {
        return DefaultExtractorsFactory.getFlacExtractorConstructor();
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.constraintlayout.core.state.Transition.h(float):float */
    @Override // androidx.constraintlayout.core.state.Interpolator
    public float getInterpolation(float f10) {
        return Transition.lambda$getInterpolator$2(f10);
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public void invoke(Object obj) {
        ((Player.Listener) obj).onRenderedFirstFrame();
    }

    @Override // r2.g.b
    public C3211a updateResource(int i10) {
        switch (this.f334a) {
            case 5:
                return TopConfigItemUtil.getShineItemBuilder$lambda$348(i10);
            case 6:
                return TopConfigItemUtil.getVideoQualityItemBuilder$lambda$488(i10);
            default:
                return TopConfigItemUtil.getApertureItemBuilder$lambda$72(i10);
        }
    }
}
