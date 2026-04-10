package Y5;

import android.util.Size;
import com.android.camera.log.Log;
import com.xiaomi.protocol.IImageReaderParameterSets;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b extends H3.b<c, d> {
    public static e g(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        IImageReaderParameterSets iImageReaderParameterSets = new IImageReaderParameterSets(i12, i13, i14, i15, i16, i17);
        iImageReaderParameterSets.setPhysicCameraId(i10);
        e eVar = new e();
        eVar.f10254f = iImageReaderParameterSets;
        eVar.f10252a = i11;
        return eVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r10v1, resolved type: P */
    /* JADX WARN: Multi-variable type inference failed */
    public final void d(d dVar) {
        Size size;
        c cVar = (c) this.f3289a;
        if (!cVar.f10244i || (size = cVar.f10239a.f6703l) == null || Hg.g.s(size)) {
            return;
        }
        e eVarG = g(-1, 5, size.getWidth(), size.getHeight(), 35, cVar.f10241f, 0, 1);
        eVarG.f10254f.setShouldHoldImages(false);
        dVar.a(5, eVarG);
        Log.d("ImageReaderHandler", "need binning size", new Object[0]);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: P */
    /* JADX WARN: Multi-variable type inference failed */
    public final void e(d dVar, Size size) {
        Size size2;
        int i10;
        c cVar = (c) this.f3289a;
        int i11 = cVar.f10246k;
        boolean z4 = C3593b.f29847h;
        if (!C3593b.C0436b.f29857a.B1()) {
            if (size == null || Hg.g.s(size) || (i11 & 16) == 0) {
                return;
            }
            dVar.a(15, cVar.f10250o ? g(-1, 15, size.getWidth(), size.getHeight(), 37, cVar.f10241f, 0, 1) : g(-1, 15, size.getWidth(), size.getHeight(), 32, cVar.f10241f, 0, 1));
            Log.d("ImageReaderHandler", "add single raw spec not for mtk hidl 15 size: " + size, new Object[0]);
            return;
        }
        Log.d("ImageReaderHandler", "need mtk isp hidl", new Object[0]);
        if (size != null && !Hg.g.s(size)) {
            if (cVar.f10239a.f6682g3) {
                Log.d("ImageReaderHandler", "checkMTKIspHidl isMfnrRaw10", new Object[0]);
                i10 = 37;
            } else {
                i10 = 32;
            }
            int i12 = i10;
            if ((i11 & 40) != 0) {
                Log.d("ImageReaderHandler", "config raw for SuperNight or SE", new Object[0]);
            } else {
                Log.d("ImageReaderHandler", "config raw for other usecase", new Object[0]);
            }
            dVar.a(15, g(-1, 15, size.getWidth(), size.getHeight(), i12, cVar.f10241f, 0, 1));
            Log.d("ImageReaderHandler", "add shared raw spec: 15 size: " + size, new Object[0]);
            if (cVar.f10239a.f6682g3) {
                dVar.a(34, g(-1, 34, size.getWidth(), size.getHeight(), 32, cVar.f10241f, 0, 1));
            }
            Size size3 = cVar.f10239a.f6615Q;
            if (size3 != null) {
                dVar.a(16, g(-1, 16, size3.getWidth(), size3.getHeight(), 842094169, cVar.f10241f, 2, 1));
                Log.d("ImageReaderHandler", "add raw tuning spec: 16 size: " + size3, new Object[0]);
            }
        }
        if ((i11 & 8) != 0 || (size2 = cVar.f10239a.f6592K) == null) {
            return;
        }
        dVar.a(17, g(-1, 17, size2.getWidth(), size2.getHeight(), 842094169, cVar.f10241f, 2, 1));
        Log.d("ImageReaderHandler", "add yuv tuning spec: 17 size: " + size2, new Object[0]);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r9v1, resolved type: P */
    /* JADX WARN: Multi-variable type inference failed */
    public final void f(d dVar) {
        c cVar = (c) this.f3289a;
        Size size = cVar.f10239a.f6717o;
        if (size != null) {
            dVar.a(6, g(-1, 6, size.getWidth(), size.getHeight(), 35, cVar.f10241f, 1, 1));
            Log.d("ImageReaderHandler", "add sub spec: 6 size: " + size, new Object[0]);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r11v1, resolved type: P */
    /* JADX WARN: Multi-variable type inference failed */
    public final void h(d dVar) {
        c cVar = (c) this.f3289a;
        Size size = cVar.f10239a.f6769z;
        if (size != null) {
            dVar.a(32, g(-1, 32, size.getWidth(), size.getHeight(), 32, cVar.f10241f, 0, 1));
            Log.d("ImageReaderHandler", "prepareBokehRawSurface: index = 32, size = " + size, new Object[0]);
        }
        Size size2 = cVar.f10239a.f6547A;
        if (size2 != null) {
            dVar.a(33, g(-1, 33, size2.getWidth(), size2.getHeight(), 37, cVar.f10241f, 1, 1));
            Log.d("ImageReaderHandler", "prepareBokehRawSurface: index = 33, size = " + size2, new Object[0]);
        }
    }
}
