package org.jcodec.containers.mp4.boxes;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class ColorExtension extends Box {
    static final byte AVCOL_RANGE_JPEG = 2;
    static final byte AVCOL_RANGE_MPEG = 1;
    static final byte RANGE_UNSPECIFIED = 0;
    private Byte colorRange;
    private short matrixIndex;
    private short primariesIndex;
    private short transferFunctionIndex;
    private String type;

    public ColorExtension(b bVar) {
        super(bVar);
        this.type = "nclc";
        this.colorRange = null;
    }

    public static ColorExtension createColorExtension(short s9, short s10, short s11) {
        ColorExtension colorExtension = new ColorExtension(new b(fourcc()));
        colorExtension.primariesIndex = s9;
        colorExtension.transferFunctionIndex = s10;
        colorExtension.matrixIndex = s11;
        return colorExtension;
    }

    public static ColorExtension createColr() {
        return new ColorExtension(new b(fourcc()));
    }

    public static String fourcc() {
        return "colr";
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public void doWrite(ByteBuffer byteBuffer) {
        byteBuffer.put(sj.a.a(this.type));
        byteBuffer.putShort(this.primariesIndex);
        byteBuffer.putShort(this.transferFunctionIndex);
        byteBuffer.putShort(this.matrixIndex);
        Byte b = this.colorRange;
        if (b != null) {
            byteBuffer.put(b.byteValue());
        }
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public int estimateSize() {
        return 16;
    }

    public short getMatrixIndex() {
        return this.matrixIndex;
    }

    public short getPrimariesIndex() {
        return this.primariesIndex;
    }

    public short getTransferFunctionIndex() {
        return this.transferFunctionIndex;
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public void parse(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[4];
        byteBuffer.get(bArr);
        this.type = sj.a.d(bArr);
        this.primariesIndex = byteBuffer.getShort();
        this.transferFunctionIndex = byteBuffer.getShort();
        this.matrixIndex = byteBuffer.getShort();
        if (byteBuffer.hasRemaining()) {
            this.colorRange = Byte.valueOf(byteBuffer.get());
        }
    }

    public void setColorRange(Byte b) {
        this.colorRange = b;
    }
}
