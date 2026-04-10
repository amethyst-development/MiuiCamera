package org.jcodec.containers.mp4.boxes;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class TimecodeMediaInfoBox extends FullBox {
    private short[] bgcolor;
    private short[] color;
    private short face;
    private short font;
    private String name;
    private short size;

    public TimecodeMediaInfoBox(b bVar) {
        super(bVar);
        this.color = new short[3];
        this.bgcolor = new short[3];
    }

    public static TimecodeMediaInfoBox createTimecodeMediaInfoBox(short s9, short s10, short s11, short[] sArr, short[] sArr2, String str) {
        TimecodeMediaInfoBox timecodeMediaInfoBox = new TimecodeMediaInfoBox(new b(fourcc()));
        timecodeMediaInfoBox.font = s9;
        timecodeMediaInfoBox.face = s10;
        timecodeMediaInfoBox.size = s11;
        timecodeMediaInfoBox.color = sArr;
        timecodeMediaInfoBox.bgcolor = sArr2;
        timecodeMediaInfoBox.name = str;
        return timecodeMediaInfoBox;
    }

    public static String fourcc() {
        return "tcmi";
    }

    @Override // org.jcodec.containers.mp4.boxes.FullBox, org.jcodec.containers.mp4.boxes.Box
    public void doWrite(ByteBuffer byteBuffer) {
        super.doWrite(byteBuffer);
        byteBuffer.putShort(this.font);
        byteBuffer.putShort(this.face);
        byteBuffer.putShort(this.size);
        byteBuffer.putShort((short) 0);
        byteBuffer.putShort(this.color[0]);
        byteBuffer.putShort(this.color[1]);
        byteBuffer.putShort(this.color[2]);
        byteBuffer.putShort(this.bgcolor[0]);
        byteBuffer.putShort(this.bgcolor[1]);
        byteBuffer.putShort(this.bgcolor[2]);
        String str = this.name;
        byteBuffer.put((byte) str.length());
        byteBuffer.put(sj.a.a(str));
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public int estimateSize() {
        return sj.a.a(this.name).length + 33;
    }

    @Override // org.jcodec.containers.mp4.boxes.FullBox, org.jcodec.containers.mp4.boxes.Box
    public void parse(ByteBuffer byteBuffer) {
        super.parse(byteBuffer);
        this.font = byteBuffer.getShort();
        this.face = byteBuffer.getShort();
        this.size = byteBuffer.getShort();
        byteBuffer.getShort();
        this.color[0] = byteBuffer.getShort();
        this.color[1] = byteBuffer.getShort();
        this.color[2] = byteBuffer.getShort();
        this.bgcolor[0] = byteBuffer.getShort();
        this.bgcolor[1] = byteBuffer.getShort();
        this.bgcolor[2] = byteBuffer.getShort();
        this.name = sj.a.d(mj.b.h(mj.b.c(byteBuffer, byteBuffer.get() & 255)));
    }
}
