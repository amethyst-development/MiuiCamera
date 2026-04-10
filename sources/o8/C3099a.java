package o8;

import android.util.Log;
import java.nio.ByteOrder;
import m8.C2966a;

/* JADX INFO: renamed from: o8.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public class C3099a extends C2966a {
    public final ByteOrder e;

    public C3099a(C2966a c2966a, ByteOrder byteOrder) {
        super(c2966a);
        this.e = byteOrder;
    }

    public final int o() {
        int i10;
        int i11;
        byte[] bArr = this.d;
        short s9 = 0;
        if (bArr != null && bArr.length >= 1) {
            byte b = bArr[0];
            byte b4 = bArr[1];
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            ByteOrder byteOrder2 = this.e;
            if (byteOrder2 == byteOrder) {
                i10 = (b4 & 255) << 8;
                i11 = b & 255;
            } else {
                if (byteOrder2 == ByteOrder.BIG_ENDIAN) {
                    i10 = (b & 255) << 8;
                    i11 = b4 & 255;
                }
                Log.d("ExifBufferUtil", String.format("bytesToShort %x %x, %x", Byte.valueOf(b), Byte.valueOf(b4), Short.valueOf(s9)));
            }
            s9 = (short) (i10 | i11);
            Log.d("ExifBufferUtil", String.format("bytesToShort %x %x, %x", Byte.valueOf(b), Byte.valueOf(b4), Short.valueOf(s9)));
        }
        return s9;
    }
}
