package C3;

import V9.a;
import android.graphics.Rect;
import android.hardware.camera2.CaptureResult;
import androidx.annotation.NonNull;
import com.android.camera.log.LogC;
import com.android.camera.module.BaseModule;
import com.xiaomi.camera.rx.CameraSchedulers;

/* JADX INFO: loaded from: classes2.dex */
public final class Z extends B3.j<BaseModule> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final long f1419k = Wb.f.f("camera.ocr.zooming", 500);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Xb.A f1420g = new Xb.A();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Y f1421h = new Y(this, 0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f1422i = 1.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Rect f1423j;

    @Override // B3.d
    public final void a() {
        Float f10 = (Float) r(0, null);
        Rect rect = (Rect) r(1, null);
        if (f10 != null) {
            if (f10.floatValue() == this.f1422i) {
                return;
            }
            LogC.v("OCRPreviewMultipleASD", "acceptResult: zoomRatio=" + f10 + ", mLastZoomRatio=" + this.f1422i, new Object[0]);
            this.f1422i = f10.floatValue();
        } else {
            if (rect == null || rect.equals(this.f1423j)) {
                return;
            }
            LogC.v("OCRPreviewMultipleASD", "acceptResult: zoomCropRegion=" + rect + ", mLastZoomCropRegion=" + this.f1423j, new Object[0]);
            this.f1423j = rect;
        }
        a.c.f9018o.a();
        this.f1420g.c(this.f1421h, CameraSchedulers.sASDScheduler, f1419k);
    }

    @Override // B3.d
    public final void b() {
    }

    @Override // B3.d
    public final boolean c() {
        return true;
    }

    @Override // B3.d
    public final int d() {
        return 30;
    }

    @Override // B3.d
    @NonNull
    public final String f() {
        return "OCRPreviewMultipleASD";
    }

    @Override // B3.d
    public final boolean g() {
        return true;
    }

    @Override // B3.d
    public final boolean h() {
        return false;
    }

    @Override // B3.j
    public final void q() {
        n(CaptureResult.CONTROL_ZOOM_RATIO);
        n(CaptureResult.SCALER_CROP_REGION);
    }

    @Override // B3.j
    public final void s() {
    }
}
