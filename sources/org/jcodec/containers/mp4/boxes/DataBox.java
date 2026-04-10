package org.jcodec.containers.mp4.boxes;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class DataBox extends Box {
    private static final String FOURCC = "data";
    private byte[] data;
    private int locale;
    private int type;

    public DataBox(b bVar) {
        super(bVar);
    }

    public static DataBox createDataBox(int i10, int i11, byte[] bArr) {
        DataBox dataBox = new DataBox(b.a(0L, "data"));
        dataBox.type = i10;
        dataBox.locale = i11;
        dataBox.data = bArr;
        return dataBox;
    }

    public static String fourcc() {
        return "data";
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public void doWrite(ByteBuffer byteBuffer) {
        byteBuffer.putInt(this.type);
        byteBuffer.putInt(this.locale);
        byteBuffer.put(this.data);
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public int estimateSize() {
        return this.data.length + 16;
    }

    public byte[] getData() {
        return this.data;
    }

    public int getLocale() {
        return this.locale;
    }

    public int getType() {
        return this.type;
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public void parse(ByteBuffer byteBuffer) {
        this.type = byteBuffer.getInt();
        this.locale = byteBuffer.getInt();
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBuffer.position(byteBuffer.limit());
        this.data = mj.b.h(byteBufferDuplicate);
    }
}
