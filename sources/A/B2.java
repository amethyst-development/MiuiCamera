package A;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.core.state.Interpolator;
import androidx.constraintlayout.core.state.Transition;
import com.android.camera.CameraAppImpl;
import com.android.camera.R;
import com.android.camera.b;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.android.camera2.compat.theme.custom.mm.top.topbarview.bus.TopBarAdapter;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.source.chunk.ChunkExtractor;
import com.google.android.exoplayer2.source.chunk.MediaParserChunkExtractor;
import com.google.protobuf.CodedOutputStream;
import com.xiaomi.camera.imagecodec.ReprocessorFactory;
import com.xiaomi.camera.imagecodec.impl.VirtualCameraReprocessor;
import com.xiaomi.camera.mivi.MIVISDKConfig;
import d6.C2215h;
import java.util.ArrayList;
import java.util.List;
import org.apache.poi.hssf.record.ExtendedFormatRecord;
import r2.C3211a;
import r2.g;
import s5.C3316a;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class B2 implements Interpolator, g.b, z.e, Bundleable.Creator, ChunkExtractor.Factory, C3316a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.x2.run():void, androidx.constraintlayout.core.state.Transition.getInterpolator(int, java.lang.String):androidx.constraintlayout.core.state.Interpolator, com.android.camera.fragment.manually.FragmentManuallyExtra.initAdapter(com.android.camera.data.data.c):void, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getAiAudioSingleItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getCvTypeItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getRatioItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getSupportedTimerBurstConfig():java.util.List<r2.g>, com.android.camera2.compat.theme.custom.mm.top.topbarview.bus.TopBarAdapter.updateThemeColor(r2.h, com.android.camera2.compat.theme.custom.mm.top.StrikethroughImageView):void, com.google.android.exoplayer2.Player.Commands.<clinit>():void, com.google.android.exoplayer2.source.chunk.MediaParserChunkExtractor.<clinit>():void] */
    public /* synthetic */ B2(int i10) {
        this.f10a = i10;
    }

    public static int b(int i10, int i11, int i12, int i13) {
        return CodedOutputStream.computeUInt32SizeNoTag(i10) + i11 + i12 + i13;
    }

    public static String e(int i10, int i11, String str, String str2) {
        return str + i10 + str2 + i11;
    }

    public static String f(Rect rect, String str) {
        return str + rect;
    }

    public static String g(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String h(kotlin.jvm.internal.E e, Class cls, StringBuilder sb2) {
        sb2.append(e.b(cls));
        return sb2.toString();
    }

    public static r2.g i(g.a aVar, g.a aVar2) {
        aVar.getClass();
        return new r2.g(aVar2);
    }

    public static void j(ExtendedFormatRecord extendedFormatRecord, short s9, short s10, short s11, short s12) {
        extendedFormatRecord.setIndentionOptions(s9);
        extendedFormatRecord.setBorderOptions(s10);
        extendedFormatRecord.setPaletteOptions(s11);
        extendedFormatRecord.setAdtlPaletteOptions(s12);
    }

    @Override // s5.C3316a.b
    public void a(View view) {
        M.i.f(view, null);
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.exoplayer2.source.chunk.MediaParserChunkExtractor.a(int, com.google.android.exoplayer2.Format, boolean, java.util.List, com.google.android.exoplayer2.extractor.TrackOutput, com.google.android.exoplayer2.analytics.PlayerId):com.google.android.exoplayer2.source.chunk.ChunkExtractor */
    @Override // com.google.android.exoplayer2.source.chunk.ChunkExtractor.Factory
    public ChunkExtractor createProgressiveMediaExtractor(int i10, Format format, boolean z4, List list, TrackOutput trackOutput, PlayerId playerId) {
        return MediaParserChunkExtractor.lambda$static$0(i10, format, z4, list, trackOutput, playerId);
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.mm.top.topbarview.bus.TopBarAdapter.c(z.b):android.graphics.ColorFilter */
    @Override // z.e
    public Object d(z.b bVar) {
        return TopBarAdapter.lambda$updateThemeColor$6(bVar);
    }

    @Override // com.google.android.exoplayer2.Bundleable.Creator
    public Bundleable fromBundle(Bundle bundle) {
        return Player.Commands.fromBundle(bundle);
    }

    @Override // androidx.constraintlayout.core.state.Interpolator
    public float getInterpolation(float f10) {
        return Transition.lambda$getInterpolator$1(f10);
    }

    public void k(String str, String str2, String str3, String str4, ArrayList arrayList, SparseArray sparseArray) {
        int i10 = CameraAppImpl.f12143f;
        if (b.c.f12763a.a() != null) {
            com.android.camera.b.b().setVirtualCameraIds(str, str2);
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.U()) {
                ReprocessorFactory.getReprocessor(ReprocessorFactory.ReprocessorType.OFFLINE_CAMERA).setOfflineCameraIds(str3, str4);
            }
        } else {
            boolean z7 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            if (c3593b.e.P5() && !c3593b.x1()) {
                VirtualCameraReprocessor.sInstance.get().setVirtualCameraIds(str, str2);
                MIVISDKConfig.getInstance().setVirtualCameraIds(str, str2);
            }
            MIVISDKConfig.getInstance().setMockCameraIds(arrayList);
        }
        if (sparseArray != null && sparseArray.size() > 0) {
            MIVISDKConfig mIVISDKConfig = MIVISDKConfig.getInstance();
            Byte b = (Byte) d6.K.g((CameraCharacteristics) sparseArray.get(0), C2215h.f21124v4, 57005);
            boolean z10 = b != null && b.byteValue() == 1;
            Log.d("CameraCapabilitiesUtil", O.b("isSupportSmallPicCheckInMivi = ", z10), new Object[0]);
            mIVISDKConfig.setSupportSmallPicCheck(z10);
            MIVISDKConfig mIVISDKConfig2 = MIVISDKConfig.getInstance();
            Byte b4 = (Byte) d6.K.g((CameraCharacteristics) sparseArray.get(0), C2215h.f21130w4, 57005);
            boolean z11 = b4 != null && b4.byteValue() == 1;
            Log.d("CameraCapabilitiesUtil", O.b("isEnableUfsform = ", z11), new Object[0]);
            mIVISDKConfig2.setEnableUfsform(z11);
        }
        MIVISDKConfig.getInstance().setCameraCharacteristics(sparseArray);
    }

    @Override // r2.g.b
    public C3211a updateResource(int i10) {
        switch (this.f10a) {
            case 6:
                return TopConfigItemUtil.getRatioItemBuilder$lambda$317(i10);
            case 7:
                return TopConfigItemUtil.getSupportedTimerBurstConfig$lambda$2(i10);
            case 8:
                return TopConfigItemUtil.getCvTypeItemBuilder$lambda$147(i10);
            case 9:
                return TopConfigItemUtil.getAiAudioSingleItemBuilder$lambda$44(i10);
            default:
                C3211a c3211a = new C3211a();
                c3211a.b = 0;
                c3211a.f27803c = R.string.g6e;
                c3211a.f27804f = null;
                c3211a.f27805g = false;
                c3211a.f27806h = true;
                c3211a.f27807i = null;
                c3211a.d = -1;
                c3211a.e = null;
                c3211a.f27808j = false;
                c3211a.f27809k = true;
                c3211a.f27802a = R.drawable.ic_vector_config_close_focus;
                c3211a.f27805g = com.android.camera.data.data.v.C(i10);
                c3211a.b = R.raw.extra_anim_close_focus_top_mm;
                return c3211a;
        }
    }
}
