package Bg;

import V3.c1;
import V3.e1;
import android.content.res.Resources;
import android.media.MediaMetadataRetriever;
import android.view.View;
import b0.C1293d0;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.xiaomi.ocr.sdk_ocr.OCRData;
import f0.C2311m;
import java.io.File;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import r2.h;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class n implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1265a;
    public final /* synthetic */ Object b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ n(Object obj, int i10) {
        this.f1265a = i10;
        this.b = obj;
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [kotlin.jvm.internal.n, lf.a] */
    @Override // lf.l
    public final Object invoke(Object it) {
        switch (this.f1265a) {
            case 0:
                kotlin.jvm.internal.l.f(it, "it");
                return ((Lambda) this.b).invoke();
            case 1:
                X2.h hVar = (X2.h) this.b;
                X2.a aVar = hVar.f10039a;
                kotlin.jvm.internal.l.f(aVar, "<this>");
                File fileA = com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.download.b.a(aVar);
                File fileC = com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.download.b.c(fileA);
                File fileD = com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.download.b.d(fileA);
                fileC.delete();
                fileD.delete();
                fileA.delete();
                Log.e(hVar.f10039a.f10028c, "crash happened!", (Throwable) it);
                return We.s.f9920a;
            case 2:
                MediaMetadataRetriever getMediaDuration = (MediaMetadataRetriever) it;
                kotlin.jvm.internal.l.f(getMediaDuration, "$this$getMediaDuration");
                getMediaDuration.setDataSource((String) this.b);
                return We.s.f9920a;
            case 3:
                return TopConfigItemUtil.getUltraPixelItemBuilder$lambda$431$lambda$429((View) this.b, (e1) it);
            case 4:
                return TopConfigItemUtil.getUltraPixelXXXItemBuilder$lambda$449$lambda$447((Resources) this.b, (C1293d0) it);
            case 5:
                return TopConfigItemUtil.getCarPanningCaptureItemBuilder$lambda$118$lambda$116$lambda$114((C2311m) this.b, (c1) it);
            case 6:
                return TopConfigItemUtil.getUltraPixelXXXItemBuilder$lambda$442$lambda$440((h.a) this.b, (C1293d0) it);
            default:
                lb.b it2 = (lb.b) it;
                kotlin.jvm.internal.l.f(it2, "it");
                it2.g4((OCRData.Location) this.b);
                return We.s.f9920a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: lf.a */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ n(InterfaceC2906a interfaceC2906a) {
        this.f1265a = 0;
        this.b = (Lambda) interfaceC2906a;
    }
}
