package O1;

import A.N2;
import V3.e1;
import V3.j1;
import android.os.SystemClock;
import android.os.Trace;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.xiaomi.ocr.sdk_ocr.OCRData;
import com.xiaomi.ocr.sdk_ocr.OCREngine;
import java.util.Optional;
import qa.C3189a;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class u implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5959a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getLiveShotItemBuilder$lambda$210$lambda$208(boolean, android.view.View, b0.G):We.s] */
    public /* synthetic */ u(int i10) {
        this.f5959a = i10;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f5959a) {
            case 0:
                j1 obj2 = (j1) obj;
                kotlin.jvm.internal.l.f(obj2, "obj");
                return Boolean.valueOf(obj2.isShowing());
            case 1:
                return TopConfigItemUtil.getLiveShotItemBuilder$lambda$210$lambda$208$lambda$204((e1) obj);
            case 2:
                OCRData.FocusPoint it = (OCRData.FocusPoint) obj;
                kotlin.jvm.internal.l.f(it, "it");
                C3189a c3189a = C3189a.f27673g;
                c3189a.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                Trace.beginSection("OCR_REGION_DETECT");
                OCREngine oCREngine = c3189a.f27674a.f22232a.get();
                OCRData.Location locationDoOCRRegionDetect = oCREngine == null ? null : oCREngine.doOCRRegionDetect(it);
                Trace.endSection();
                LogC.v("OCRManager", "doOCRRegionDetection: cost time " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + "ms", new Object[0]);
                return Optional.ofNullable(locationDoOCRRegionDetect);
            default:
                Log.e("MiScannerHelper", N2.g("installScanner: ", ((Throwable) obj).getMessage()), new Object[0]);
                return We.s.f9920a;
        }
    }
}
