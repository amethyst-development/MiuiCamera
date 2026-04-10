package i8;

import f8.C2347b;
import java.io.IOException;
import okio.Utf8;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[][] f22708a;

    @Override // i8.b
    public final int a() {
        return (65531 - d.f22709c.length) * 255;
    }

    @Override // i8.b
    public final void g(byte[] bArr) {
        int length = d.f22709c.length;
        int i10 = bArr[length] & 255;
        int i11 = bArr[length + 1] & 255;
        int i12 = length + 2;
        byte[][] bArr2 = this.f22708a;
        if (bArr2 == null || i11 != bArr2.length) {
            this.f22708a = new byte[i11][];
        }
        byte[][] bArr3 = this.f22708a;
        bArr3[i10] = bArr;
        for (byte[] bArr4 : bArr3) {
            if (bArr4 == null) {
                return;
            }
        }
        int i13 = i11 - 1;
        int i14 = (Utf8.REPLACEMENT_CODE_POINT - i12) * i13;
        byte[][] bArr5 = this.f22708a;
        byte[] bArr6 = new byte[(i14 + bArr5[i13].length) - i12];
        int length2 = 0;
        for (byte[] bArr7 : bArr5) {
            System.arraycopy(bArr7, i12, bArr6, length2, bArr7.length - i12);
            length2 += bArr7.length - i12;
        }
        this.f22708a = null;
        ((d) this).b = bArr6;
    }

    @Override // i8.b
    public final void i(C2347b.c cVar) throws IOException {
        byte[] bArr = d.f22709c;
        byte[] bArr2 = ((d) this).b;
        int length = bArr.length + 4;
        int i10 = 65535 - length;
        int length2 = ((bArr2.length + i10) - 1) / i10;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length2) {
            int length3 = i11 == length2 + (-1) ? bArr2.length - i12 : i10;
            cVar.c((short) (-27));
            cVar.c((short) (length3 + length));
            cVar.write(bArr);
            cVar.a(i11);
            cVar.a(length2);
            cVar.write(bArr2, i12, length3);
            i12 += length3;
            i11++;
        }
    }
}
