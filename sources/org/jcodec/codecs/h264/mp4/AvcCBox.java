package org.jcodec.codecs.h264.mp4;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import okio.Utf8;
import org.jcodec.containers.mp4.boxes.Box;
import org.jcodec.containers.mp4.boxes.b;

/* JADX INFO: loaded from: classes7.dex */
public class AvcCBox extends Box {
    private int level;
    private int nalLengthSize;
    private List<ByteBuffer> ppsList;
    private int profile;
    private int profileCompat;
    private List<ByteBuffer> spsList;

    public AvcCBox(b bVar) {
        super(bVar);
        this.spsList = new ArrayList();
        this.ppsList = new ArrayList();
    }

    public static String fourcc() {
        return "avcC";
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public void doWrite(ByteBuffer byteBuffer) {
        byteBuffer.put((byte) 1);
        byteBuffer.put((byte) this.profile);
        byteBuffer.put((byte) this.profileCompat);
        byteBuffer.put((byte) this.level);
        byteBuffer.put((byte) -1);
        byteBuffer.put((byte) (this.spsList.size() | 224));
        for (ByteBuffer byteBuffer2 : this.spsList) {
            byteBuffer.putShort((short) (byteBuffer2.remaining() + 1));
            byteBuffer.put((byte) 103);
            mj.b.i(byteBuffer, byteBuffer2);
        }
        byteBuffer.put((byte) this.ppsList.size());
        for (ByteBuffer byteBuffer3 : this.ppsList) {
            byteBuffer.putShort((byte) (byteBuffer3.remaining() + 1));
            byteBuffer.put((byte) 104);
            mj.b.i(byteBuffer, byteBuffer3);
        }
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public int estimateSize() {
        Iterator<ByteBuffer> it = this.spsList.iterator();
        int iRemaining = 17;
        while (it.hasNext()) {
            iRemaining += it.next().remaining() + 3;
        }
        Iterator<ByteBuffer> it2 = this.ppsList.iterator();
        while (it2.hasNext()) {
            iRemaining += it2.next().remaining() + 3;
        }
        return iRemaining;
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public void parse(ByteBuffer byteBuffer) {
        mj.b.g(byteBuffer, 1);
        this.profile = byteBuffer.get() & 255;
        this.profileCompat = byteBuffer.get() & 255;
        this.level = byteBuffer.get() & 255;
        this.nalLengthSize = (byteBuffer.get() & 3) + 1;
        int i10 = byteBuffer.get() & 31;
        for (int i11 = 0; i11 < i10; i11++) {
            short s9 = byteBuffer.getShort();
            if (39 != (byteBuffer.get() & Utf8.REPLACEMENT_BYTE)) {
                throw new IllegalStateException();
            }
            this.spsList.add(mj.b.c(byteBuffer, s9 - 1));
        }
        int i12 = byteBuffer.get() & 255;
        for (int i13 = 0; i13 < i12; i13++) {
            short s10 = byteBuffer.getShort();
            if (40 != (byteBuffer.get() & Utf8.REPLACEMENT_BYTE)) {
                throw new IllegalStateException();
            }
            this.ppsList.add(mj.b.c(byteBuffer, s10 - 1));
        }
    }
}
