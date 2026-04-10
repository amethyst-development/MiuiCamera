package qa;

import V9.a;
import Wb.f;
import android.graphics.Point;
import android.graphics.Rect;
import android.media.Image;
import android.os.SystemClock;
import android.util.Size;
import androidx.view.MutableLiveData;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.xiaomi.ocr.sdk_ocr.OCRData;
import com.xiaomi.ocr.sdk_ocr.OCREngine;
import gb.C2641a;

/* JADX INFO: renamed from: qa.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3189a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final boolean f27672f = f.c("camera.ocr.faketimeout", false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C3189a f27673g = new C3189a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2641a f27674a = new C2641a();
    public final a.C0115a b = new a.C0115a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MutableLiveData<Boolean> f27675c = new MutableLiveData<>(Boolean.FALSE);
    public volatile Point d;
    public volatile Size e;

    public final OCRData.FocusPoint a(Rect rect) {
        OCRData.FocusPoint focusPoint = new OCRData.FocusPoint();
        if (this.d != null) {
            focusPoint.norm_x = r3.x / rect.width();
            focusPoint.norm_y = r3.y / rect.height();
            focusPoint.type = OCRData.FocusFlags.FOCUS_TYPE_FORCE.ordinal();
        } else {
            focusPoint.norm_x = 0.5f;
            focusPoint.norm_y = 0.5f;
            focusPoint.type = OCRData.FocusFlags.FOCUS_TYPE_AUTO.ordinal();
        }
        return focusPoint;
    }

    public final OCRData.RegionData b() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        OCREngine oCREngine = this.f27674a.f22232a.get();
        OCRData.RegionData oCRRegionImage = oCREngine == null ? null : oCREngine.getOCRRegionImage();
        Log.d("OCRManager", "getOCRRegionData: cost time " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + "ms", new Object[0]);
        return oCRRegionImage;
    }

    public final void c(Point point) {
        if (this.d != point) {
            this.d = point;
            Log.d("OCRManager", "setFocusPoint: mFocusPoint=" + this.d, new Object[0]);
            if (this.d != null) {
                a.c.f9021r.a();
            } else {
                a.c.f9021r.b(false);
            }
        }
    }

    public final void d(int i10, int i11) {
        if (this.e != null && this.e.getWidth() == i10 && this.e.getHeight() == i11) {
            return;
        }
        this.e = new Size(i10, i11);
        Log.d("OCRManager", "setFrameSize: mFrameSize=" + this.e, new Object[0]);
    }

    public final void e(Image image, OCRData.RotateFlags rotateFlags) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        OCREngine oCREngine = this.f27674a.f22232a.get();
        if (oCREngine != null) {
            oCREngine.setOCRRegionDetectImage(image, rotateFlags);
        }
        LogC.v("OCRManager", "setOCRRegionDetectionImage: cost time " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + "ms", new Object[0]);
    }

    public final void f(boolean z4) {
        C2641a c2641a = this.f27674a;
        OCREngine oCREngine = c2641a.f22232a.get();
        if (oCREngine == null || c2641a.a()) {
            return;
        }
        oCREngine.startOCRRegionDetect(z4);
        this.f27675c.postValue(Boolean.TRUE);
        Log.d("OCRManager", "startRegionDetection: started", new Object[0]);
    }
}
