package mj;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public final class b {
    public static void a(ByteChannel byteChannel) {
        if (byteChannel == null) {
            return;
        }
        try {
            byteChannel.close();
        } catch (IOException unused) {
        }
    }

    public static ByteBuffer b(ByteChannel byteChannel, int i10) throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i10);
        byteBufferAllocate.position();
        while (byteChannel.read(byteBufferAllocate) != -1 && byteBufferAllocate.hasRemaining()) {
        }
        byteBufferAllocate.position();
        byteBufferAllocate.flip();
        return byteBufferAllocate;
    }

    public static final ByteBuffer c(ByteBuffer byteBuffer, int i10) {
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        int iPosition = byteBuffer.position() + i10;
        byteBufferDuplicate.limit(iPosition);
        byteBuffer.position(iPosition);
        return byteBufferDuplicate;
    }

    public static String d(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        while (byteBuffer.hasRemaining() && byteBuffer.get() != 0) {
        }
        if (byteBuffer.hasRemaining()) {
            byteBufferDuplicate.limit(byteBuffer.position() - 1);
        }
        byte[] bArrH = h(byteBufferDuplicate);
        HashMap map = sj.a.f28378a;
        return new String(bArrH, Charset.forName("UTF-8"));
    }

    public static String e(ByteBuffer byteBuffer, int i10) {
        ByteBuffer byteBufferC = c(byteBuffer, i10 + 1);
        return sj.a.d(h(c(byteBufferC, Math.min(byteBufferC.get() & 255, i10))));
    }

    public static a f(File file) throws FileNotFoundException {
        return new a(new FileInputStream(file).getChannel());
    }

    public static void g(ByteBuffer byteBuffer, int i10) {
        byteBuffer.position(byteBuffer.position() + Math.min(byteBuffer.remaining(), i10));
    }

    public static byte[] h(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.duplicate().get(bArr);
        return bArr;
    }

    public static void i(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        if (byteBuffer2.hasArray()) {
            byteBuffer.put(byteBuffer2.array(), byteBuffer2.position() + byteBuffer2.arrayOffset(), Math.min(byteBuffer.remaining(), byteBuffer2.remaining()));
        } else {
            byte[] bArr = new byte[Math.min(byteBuffer2.remaining(), byteBuffer.remaining())];
            byteBuffer2.duplicate().get(bArr);
            byteBuffer.put(bArr);
        }
    }

    public static void j(ByteBuffer byteBuffer, String str, int i10) {
        byteBuffer.put((byte) str.length());
        byteBuffer.put(sj.a.a(str));
        g(byteBuffer, i10 - str.length());
    }
}
