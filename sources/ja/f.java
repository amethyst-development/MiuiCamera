package ja;

import com.xiaomi.gl.texture.Jpeg;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f23047a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f23048c;
    public final int d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public f(byte[] bArr, int i10, int i11) {
        if (i10 <= 0 || i11 <= 0) {
            throw new IllegalArgumentException("width and height must large than 0");
        }
        if (bArr == null) {
            throw new IllegalArgumentException("yuv cannot be null");
        }
        this.f23047a = bArr;
        this.b = i10;
        this.f23048c = i11;
        this.d = 0;
    }

    public final byte[] a(int i10) {
        if (i10 < 0 || i10 > 100) {
            throw new IllegalArgumentException("quality must be 0..100");
        }
        return Jpeg.i420CompressToJpeg(this.f23047a, this.b, this.f23048c, i10);
    }

    public f(byte[] bArr, int i10, int i11, int i12) {
        this.f23047a = bArr;
        this.b = i10;
        this.f23048c = i11;
        this.d = 1;
    }
}
