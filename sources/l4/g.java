package l4;

import A.C0550d3;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureResult;
import android.util.Size;
import com.android.camera.log.Log;
import java.io.File;
import java.nio.ByteBuffer;
import l4.h;
import l4.n;
import l4.s;

/* JADX INFO: loaded from: classes2.dex */
public final class g {
    public static void a(j jVar, P9.o oVar) {
        h.a aVar = new h.a();
        aVar.b = oVar;
        if (oVar.f7760c == 17) {
            aVar.f23522q = false;
        }
        aVar.f23511f = AbstractC2875b.a(oVar);
        aVar.f23515j = AbstractC2875b.c(oVar);
        jVar.d(new h(aVar), false);
    }

    public static void b(j jVar, P9.o oVar, Bb.c cVar) {
        n.a aVar = new n.a();
        aVar.b = oVar;
        aVar.f23511f = AbstractC2875b.a(oVar);
        aVar.f23515j = AbstractC2875b.c(oVar);
        aVar.f23491u = cVar;
        jVar.d(new n(aVar), false);
    }

    public static void c(j jVar, P9.o oVar, CaptureResult captureResult, CameraCharacteristics cameraCharacteristics) {
        String strG;
        int i10;
        if (captureResult == null || cameraCharacteristics == null) {
            Log.w("ImageSaver", "insertRawImageSaveRequest failed, %s %s", captureResult, cameraCharacteristics);
            return;
        }
        byte[] bArr = oVar.f7774k;
        P9.p pVar = oVar.f7788r;
        if (oVar.f7757a || oVar.b || (i10 = oVar.f7760c) == 14 || i10 == 20 || i10 == 101) {
            strG = Xb.t.g(new File(oVar.f7786q));
        } else {
            strG = C0550d3.a(System.currentTimeMillis()) + oVar.f7788r.f7816N;
        }
        Size size = pVar.f7846k;
        if (size == null) {
            size = pVar.f7812I;
        }
        int width = size.getWidth();
        int height = size.getHeight();
        if (oVar.f7794u) {
            width = oVar.f7748R;
            height = oVar.f7749S;
        }
        Integer num = (Integer) captureResult.get(CaptureResult.JPEG_ORIENTATION);
        int iIntValue = num != null ? num.intValue() : 0;
        long j10 = oVar.f7740I - 1;
        Log.d("ImageSaver", "insertRawImageSaveRequest title = " + strG + ", orientation = " + iIntValue, new Object[0]);
        s.a aVar = new s.a();
        aVar.f23605r = bArr;
        byte[] bArr2 = oVar.f7772j;
        if (bArr2 != null) {
            int length = bArr2.length;
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(length);
            aVar.f23606s = byteBufferAllocateDirect;
            byteBufferAllocateDirect.clear();
            aVar.f23606s.put(bArr2, 0, length);
        }
        aVar.f23607t = oVar.f7794u;
        Size size2 = pVar.f7812I;
        if (size2 == null) {
            aVar.f23608u = new Size(0, 0);
        } else {
            aVar.f23608u = new Size(size2.getWidth(), size2.getHeight());
        }
        aVar.f23601B = captureResult;
        aVar.f23600A = cameraCharacteristics;
        aVar.f23609v = j10;
        aVar.f23610w = strG;
        aVar.f23611x = width;
        aVar.f23612y = height;
        aVar.f23613z = iIntValue;
        aVar.f23602C = oVar.f7764f;
        aVar.f23603D = pVar.f7853n0;
        aVar.f23604E = jVar;
        s sVar = new s(aVar);
        byte[] bArr3 = aVar.f23605r;
        sVar.f23596u = bArr3;
        sVar.f23597w = aVar.f23606s;
        sVar.f23598x = aVar.f23607t;
        sVar.f23599y = aVar.f23608u;
        sVar.f23592d0 = aVar.f23601B;
        sVar.f23591c0 = aVar.f23600A;
        sVar.f23585V = aVar.f23609v;
        sVar.f23586W = aVar.f23610w;
        sVar.f23587Y = aVar.f23611x;
        sVar.f23588Z = aVar.f23612y;
        sVar.f23590b0 = aVar.f23613z;
        sVar.f23589a0 = bArr3 == null ? 0 : bArr3.length;
        sVar.f23593e0 = aVar.f23602C;
        sVar.f23594f0 = aVar.f23603D;
        sVar.f23595g0 = aVar.f23604E;
        jVar.d(sVar, false);
    }
}
