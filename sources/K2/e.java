package K2;

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.ocr.sdk_ocr.OCRData;
import com.xiaomi.ocr.sdk_ocr.OCREngine;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import qa.C3189a;
import tc.C3381d;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4217a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e(Object obj, int i10) {
        this.f4217a = i10;
        this.b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        OCRData.OCRResult oCRResultDoOCRRegionRecognize;
        switch (this.f4217a) {
            case 0:
                return C3381d.a(Global.getContext(), (Bitmap) this.b);
            default:
                C3189a c3189a = C3189a.f27673g;
                c3189a.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                OCREngine oCREngine = c3189a.f27674a.f22232a.get();
                if (oCREngine == null) {
                    oCRResultDoOCRRegionRecognize = null;
                } else {
                    OCRData.RegionData regionData = (OCRData.RegionData) this.b;
                    oCRResultDoOCRRegionRecognize = oCREngine.doOCRRegionRecognize(regionData.regionImg, regionData.texts_locations);
                }
                if (C3189a.f27672f) {
                    LockSupport.parkNanos(TimeUnit.MILLISECONDS.toNanos(6000L));
                }
                Log.d("OCRManager", "doOCRRecognition: cost time " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + "ms", new Object[0]);
                return oCRResultDoOCRRegionRecognize;
        }
    }
}
