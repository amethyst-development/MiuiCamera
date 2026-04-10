package com.android.camera2.compat.theme.custom.mm.top;

import S3.g;
import com.android.camera.log.LogC;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.xiaomi.ocr.sdk_ocr.OCRData;
import io.reactivex.MaybeEmitter;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import sa.C3323c;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class X0 implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17369a;
    public final /* synthetic */ Object b;

    public /* synthetic */ X0(Object obj, int i10) {
        this.f17369a = i10;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003f  */
    @Override // lf.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj) {
        Barcode barcode;
        String rawValue;
        switch (this.f17369a) {
            case 0:
                break;
            case 1:
                C3323c c3323c = (C3323c) this.b;
                OCRData.Location location = (OCRData.Location) ((Optional) obj).orElse(null);
                if (location != null) {
                    float[] poly = location.poly;
                    kotlin.jvm.internal.l.e(poly, "poly");
                    c3323c.f28306o = !(poly.length == 0);
                    String str = c3323c.f28307p;
                    String string = Arrays.toString(location.poly);
                    kotlin.jvm.internal.l.e(string, "toString(...)");
                    String string2 = Arrays.toString(location.box);
                    kotlin.jvm.internal.l.e(string2, "toString(...)");
                    LogC.v(str, "launchOCRRegionDetectionTask: ocrRegion poly=" + string + ", box=" + string2, new Object[0]);
                } else {
                    c3323c.f28306o = false;
                    LogC.v(c3323c.f28307p, "launchOCRRegionDetectionTask: ocrRegion null", new Object[0]);
                }
                g.a.f8386a.d(lb.b.class).ifPresent(new d3.e(new Bg.n(location, 7), 3));
                c3323c.f28305n = false;
                break;
            case 2:
                List list = (List) obj;
                MaybeEmitter maybeEmitter = (MaybeEmitter) this.b;
                if (list == null) {
                    maybeEmitter.onSuccess("");
                } else {
                    if (list.isEmpty()) {
                        list = null;
                    }
                    if (list != null && (barcode = (Barcode) list.get(0)) != null && (rawValue = barcode.getRawValue()) != null) {
                        maybeEmitter.onSuccess(rawValue);
                    }
                }
                break;
            default:
                ((za.e) this.b).f30674a.setChecked(((Boolean) obj).booleanValue());
                break;
        }
        return We.s.f9920a;
    }
}
