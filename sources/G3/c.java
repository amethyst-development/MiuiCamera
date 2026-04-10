package G3;

import A.C0542c0;
import A.C0644w3;
import G3.e;
import P5.AbstractC0984a;
import android.graphics.ImageFormat;
import android.graphics.Rect;
import android.media.Image;
import com.android.camera.data.observeable.VMResource;
import com.android.camera.log.Log;
import com.xiaomi.gl.texture.Jpeg;
import io.reactivex.ObservableSource;
import io.reactivex.functions.Function;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3000a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, int i10) {
        this.f3000a = i10;
        this.b = obj;
    }

    @Override // io.reactivex.functions.Function
    public final Object apply(Object p02) {
        Image image;
        boolean z4;
        Image image2;
        Image image3;
        e.b bVar;
        Rect rect;
        int iE;
        Object obj = this.b;
        int i10 = 1;
        switch (this.f3000a) {
            case 0:
                e.a aVar = (e.a) p02;
                e eVar = (e) obj;
                AtomicInteger atomicInteger = eVar.d;
                e.b bVar2 = aVar.d;
                if (bVar2 == null || (image = bVar2.f3012a) == null) {
                    return 0L;
                }
                String str = r9.e.f27879a;
                int format = image.getFormat();
                if (format == 17 || format == 35 || format == 842094169) {
                    z4 = true;
                } else {
                    Log.w("ImageUtil", C0644w3.i("unexpected preview format: ", format), new Object[0]);
                    z4 = false;
                }
                String str2 = "can't convert Image to byte array, format " + image.getFormat();
                if (!z4) {
                    throw new IllegalArgumentException(str2);
                }
                Rect cropRect = image.getCropRect();
                int format2 = image.getFormat();
                int iWidth = cropRect.width();
                int iHeight = cropRect.height();
                Image.Plane[] planes = image.getPlanes();
                int i11 = iWidth * iHeight;
                byte[] bArr = new byte[(ImageFormat.getBitsPerPixel(format2) * i11) / 8];
                byte[] bArr2 = new byte[planes[0].getRowStride()];
                int i12 = 1;
                int i13 = 0;
                int i14 = 0;
                while (i13 < planes.length) {
                    try {
                        if (i13 == 0) {
                            i12 = i10;
                            i14 = 0;
                        } else if (i13 == i10) {
                            i14 = i11 + 1;
                            i12 = 2;
                        } else if (i13 == 2) {
                            i12 = 2;
                            i14 = i11;
                        }
                        ByteBuffer buffer = planes[i13].getBuffer();
                        int rowStride = planes[i13].getRowStride();
                        int pixelStride = planes[i13].getPixelStride();
                        Image.Plane[] planeArr = planes;
                        int i15 = i13 == 0 ? 0 : 1;
                        int i16 = iWidth >> i15;
                        int i17 = iWidth;
                        int i18 = iHeight >> i15;
                        int i19 = iHeight;
                        int i20 = i11;
                        buffer.position(((cropRect.left >> i15) * pixelStride) + ((cropRect.top >> i15) * rowStride));
                        int i21 = 0;
                        while (i21 < i18) {
                            if (pixelStride == 1 && i12 == 1) {
                                buffer.get(bArr, i14, i16);
                                i14 += i16;
                                rect = cropRect;
                                iE = i16;
                            } else {
                                rect = cropRect;
                                iE = C0542c0.e(i16, 1, pixelStride, 1);
                                buffer.get(bArr2, 0, iE);
                                for (int i22 = 0; i22 < i16; i22++) {
                                    bArr[i14] = bArr2[i22 * pixelStride];
                                    i14 += i12;
                                }
                            }
                            if (i21 < i18 - 1) {
                                buffer.position((buffer.position() + rowStride) - iE);
                            }
                            i21++;
                            cropRect = rect;
                        }
                        i13++;
                        planes = planeArr;
                        i10 = 1;
                        iWidth = i17;
                        iHeight = i19;
                        i11 = i20;
                    } catch (Throwable th2) {
                        e.b bVar3 = aVar.d;
                        if (bVar3 != null && (image2 = bVar3.f3012a) != null) {
                            image2.close();
                            atomicInteger.decrementAndGet();
                        }
                        throw th2;
                    }
                }
                try {
                    AbstractC0984a.InterfaceC0086a interfaceC0086a = eVar.f3006h.get();
                    if (interfaceC0086a != null) {
                        interfaceC0086a.b(Jpeg.a(bArr, aVar.b, aVar.f3011c, 80), aVar.b, aVar.f3011c, aVar.d.b, aVar.e);
                    } else {
                        Log.e("CacheImageDecoder", "only camera module could anchor frame", new Object[0]);
                    }
                    bVar = aVar.d;
                } catch (Exception e) {
                    Log.e("CacheImageDecoder", "Error:" + e.getMessage(), new Object[0]);
                    e.b bVar4 = aVar.d;
                    if (bVar4 != null && (image3 = bVar4.f3012a) != null) {
                    }
                }
                if (bVar != null && (image3 = bVar.f3012a) != null) {
                    image3.close();
                    atomicInteger.decrementAndGet();
                }
                return Long.valueOf(aVar.f3010a);
            case 1:
                Pc.a aVar2 = (Pc.a) p02;
                ((Pc.c) obj).f7930a = aVar2;
                return aVar2;
            case 2:
                l.f(p02, "p0");
                return (ObservableSource) ((X2.b) obj).invoke(p02);
            default:
                return VMResource.lambda$startAndGetDownloadDisposable$0((String) obj, (I3.a) p02);
        }
    }
}
