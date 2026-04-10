package ba;

import A.B2;
import K2.j;
import V1.A;
import X6.o;
import android.media.Image;
import android.os.SystemClock;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f11475a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f11476c;
    public long d;
    public i e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicInteger f11477f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public o f11478g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public h(Image image, boolean z4) throws IllegalStateException, IllegalArgumentException {
        l.f(image, "image");
        this.f11477f = new AtomicInteger(0);
        d(image);
        int width = image.getWidth();
        this.b = width;
        int height = image.getHeight();
        this.f11476c = height;
        this.d = image.getTimestamp();
        this.f11475a = new byte[((width * height) * 3) / 2];
        LogC.v("PreviewImage", B2.e(width, height, "PreviewImage: imageSize=", "x"), new Object[0]);
        a(image, z4);
    }

    public static void d(Image image) {
        if (image.getFormat() != 35) {
            throw new IllegalArgumentException("YUV format image required!");
        }
        image.getDataSpace();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r11v10, resolved type: byte[] */
    /* JADX DEBUG: Multi-variable search result rejected for r11v11, resolved type: byte[] */
    /* JADX DEBUG: Multi-variable search result rejected for r11v4, resolved type: byte[] */
    /* JADX DEBUG: Multi-variable search result rejected for r11v9, resolved type: byte[] */
    /* JADX DEBUG: Multi-variable search result rejected for r3v2, resolved type: java.nio.ByteBuffer */
    /* JADX DEBUG: Multi-variable search result rejected for r3v7, resolved type: java.nio.ByteBuffer */
    /* JADX DEBUG: Multi-variable search result rejected for r6v16, resolved type: byte[] */
    /* JADX DEBUG: Multi-variable search result rejected for r6v17, resolved type: byte[] */
    /* JADX DEBUG: Multi-variable search result rejected for r6v18, resolved type: byte[] */
    /* JADX DEBUG: Multi-variable search result rejected for r6v3, resolved type: byte[] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0127  */
    /* JADX WARN: Type inference failed for: r11v3, types: [byte[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r6v2, types: [byte[], java.io.Serializable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Image image, boolean z4) {
        byte[] bArr;
        byte[] bArr2;
        byte[] bArr3;
        byte[] bArr4;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Image.Plane plane = image.getPlanes()[0];
        int rowStride = plane.getRowStride();
        ByteBuffer buffer = plane.getBuffer();
        int iLimit = buffer.limit();
        LogC.v("PreviewImage", B2.e(iLimit, rowStride, "fillYData: yBufSize=", ", yRowStride="), new Object[0]);
        o oVar = this.f11478g;
        int i10 = this.b;
        byte[] bArr5 = this.f11475a;
        if (rowStride == i10) {
            buffer.rewind();
            buffer.get(bArr5, 0, iLimit);
        } else if (oVar == null || (bArr2 = (byte[]) oVar.f10074a) == null) {
            buffer.rewind();
            ?? r62 = new byte[buffer.limit()];
            buffer.get((byte[]) r62);
            bArr = r62;
            if (oVar != null) {
                oVar.f10074a = r62;
                bArr = r62;
            }
            int length = bArr.length - 1;
            if (rowStride > 0) {
                throw new IllegalArgumentException(j.g(rowStride, "Step must be positive, was: ", "."));
            }
            int iK = Ae.b.k(0, length, rowStride);
            if (iK >= 0) {
                int i11 = 0;
                while (true) {
                    Jg.i.e(bArr, bArr5, (i11 / rowStride) * i10, i11, i11 + i10);
                    if (i11 == iK) {
                        break;
                    } else {
                        i11 += rowStride;
                    }
                }
            }
        } else {
            int length2 = bArr2.length;
            byte[] bArr6 = bArr2;
            if (length2 != buffer.limit()) {
                bArr6 = null;
            }
            if (bArr6 != null) {
                buffer.rewind();
                buffer.get(bArr6);
                bArr = bArr6;
            }
            int length3 = bArr.length - 1;
            if (rowStride > 0) {
            }
        }
        buffer.rewind();
        if (!z4) {
            Image.Plane plane2 = image.getPlanes()[2];
            int rowStride2 = plane2.getRowStride();
            ByteBuffer buffer2 = plane2.getBuffer();
            int iLimit2 = buffer2.limit();
            int i12 = this.f11476c * i10;
            LogC.v("PreviewImage", B2.e(iLimit2, rowStride2, "fillUVData: uvBufSize=", ", uvRowStride="), new Object[0]);
            if (rowStride2 == i10) {
                buffer2.rewind();
                buffer2.get(bArr5, i12, iLimit2);
            } else if (oVar == null || (bArr4 = (byte[]) oVar.b) == null) {
                buffer2.rewind();
                ?? r11 = new byte[buffer2.limit()];
                buffer2.get((byte[]) r11);
                bArr3 = r11;
                if (oVar != null) {
                    oVar.b = r11;
                    bArr3 = r11;
                }
                int length4 = bArr3.length - 1;
                if (rowStride2 > 0) {
                    throw new IllegalArgumentException(j.g(rowStride2, "Step must be positive, was: ", "."));
                }
                int iK2 = Ae.b.k(0, length4, rowStride2);
                if (iK2 >= 0) {
                    int i13 = 0;
                    while (true) {
                        Jg.i.e(bArr3, bArr5, androidx.constraintlayout.core.a.e(i13, rowStride2, i10, i12), i13, Math.min(i10, bArr3.length - i13) + i13);
                        if (i13 == iK2) {
                            break;
                        } else {
                            i13 += rowStride2;
                        }
                    }
                }
            } else {
                byte[] bArr7 = bArr4.length == buffer2.limit() ? bArr4 : null;
                if (bArr7 != null) {
                    buffer2.rewind();
                    buffer2.get(bArr7);
                    bArr3 = bArr7;
                }
                int length42 = bArr3.length - 1;
                if (rowStride2 > 0) {
                }
            }
            bArr5[bArr5.length - 1] = bArr5[bArr5.length - 3];
            buffer2.rewind();
        }
        LogC.v("PreviewImage", A.d(SystemClock.elapsedRealtime() - jElapsedRealtime, "fillYUVDataWithoutPadding: cost time ", " ms"), new Object[0]);
    }

    public final boolean b(Image image, boolean z4) {
        l.f(image, "image");
        d(image);
        if (this.b != image.getWidth() || this.f11476c != image.getHeight()) {
            Log.w("PreviewImage", "refillImage: image size changed!", new Object[0]);
            return false;
        }
        if (this.f11477f.get() > 0) {
            Log.w("PreviewImage", "refillImage: image still had usages!", new Object[0]);
            return false;
        }
        this.d = image.getTimestamp();
        a(image, z4);
        return true;
    }

    public final void c() {
        i iVar = this.e;
        if (iVar != null) {
            if (this.f11477f.getAndUpdate(new g()) != 1 || iVar.f11480c.size() + 1 > iVar.e) {
                return;
            }
            iVar.f11480c.offer(this);
        }
    }

    public h(h previewImage) {
        l.f(previewImage, "previewImage");
        this.f11477f = new AtomicInteger(0);
        byte[] bArr = previewImage.f11475a;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        l.e(bArrCopyOf, "copyOf(...)");
        this.f11475a = bArrCopyOf;
        this.b = previewImage.b;
        this.f11476c = previewImage.f11476c;
        this.d = previewImage.d;
    }
}
