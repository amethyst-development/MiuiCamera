package org.jcodec.containers.mp4.boxes;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27324a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f27325c;

    public c(int i10, int i11, byte[] bArr) {
        this.f27324a = i10;
        this.b = i11;
        this.f27325c = bArr;
    }

    public static c a(int i10) {
        byte[] bArr = new byte[4];
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.BIG_ENDIAN);
        byteBufferWrap.putInt(i10);
        return new c(21, 0, bArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        double d;
        String str;
        byte[] bArr = this.f27325c;
        int i10 = this.f27324a;
        if (i10 != 21 && i10 != 22 && i10 != 65 && i10 != 66 && i10 != 67) {
            if (i10 == 23 || i10 == 24) {
                if (i10 == 23) {
                    ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
                    byteBufferWrap.order(ByteOrder.BIG_ENDIAN);
                    d = byteBufferWrap.getFloat();
                } else if (i10 == 24) {
                    ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(bArr);
                    byteBufferWrap2.order(ByteOrder.BIG_ENDIAN);
                    d = byteBufferWrap2.getDouble();
                } else {
                    d = 0.0d;
                }
                return String.valueOf(d);
            }
            if (i10 != 1 && i10 != 2) {
                return "BLOB";
            }
            if (i10 == 1) {
                HashMap map = sj.a.f28378a;
                str = new String(bArr, Charset.forName("UTF-8"));
            } else if (i10 == 2) {
                HashMap map2 = sj.a.f28378a;
                str = new String(bArr, Charset.forName("UTF-16BE"));
            } else {
                str = null;
            }
            return String.valueOf(str);
        }
        int i11 = 0;
        if (i10 == 21 || i10 == 22) {
            int length = bArr.length;
            if (length == 1) {
                i11 = bArr[0];
            } else if (length == 2) {
                ByteBuffer byteBufferWrap3 = ByteBuffer.wrap(bArr);
                byteBufferWrap3.order(ByteOrder.BIG_ENDIAN);
                i11 = byteBufferWrap3.getShort();
            } else if (length == 3) {
                ByteBuffer byteBufferWrap4 = ByteBuffer.wrap(bArr);
                byteBufferWrap4.order(ByteOrder.BIG_ENDIAN);
                i11 = ((byteBufferWrap4.getShort() & 65535) << 8) | (byteBufferWrap4.get() & 255);
            } else if (length == 4) {
                ByteBuffer byteBufferWrap5 = ByteBuffer.wrap(bArr);
                byteBufferWrap5.order(ByteOrder.BIG_ENDIAN);
                i11 = byteBufferWrap5.getInt();
            } else if (i10 == 65) {
                i11 = bArr[0];
            } else if (i10 == 66) {
                ByteBuffer byteBufferWrap6 = ByteBuffer.wrap(bArr);
                byteBufferWrap6.order(ByteOrder.BIG_ENDIAN);
                i11 = byteBufferWrap6.getShort();
            } else if (i10 == 67) {
                ByteBuffer byteBufferWrap7 = ByteBuffer.wrap(bArr);
                byteBufferWrap7.order(ByteOrder.BIG_ENDIAN);
                i11 = byteBufferWrap7.getInt();
            }
        }
        return String.valueOf(i11);
    }
}
