package gb;

import com.xiaomi.ocr.sdk_ocr.OCREngine;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: gb.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2641a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference<OCREngine> f22232a = new AtomicReference<>();

    public final boolean a() {
        OCREngine oCREngine = this.f22232a.get();
        if (oCREngine == null) {
            return false;
        }
        return oCREngine.isOCRRegionDetectStart();
    }
}
