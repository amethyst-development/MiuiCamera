package org.jcodec.containers.mp4.boxes;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class ClipRegionBox extends Box {
    private short height;
    private short rgnSize;
    private short width;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private short f27309x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private short f27310y;

    public ClipRegionBox(b bVar) {
        super(bVar);
    }

    public static ClipRegionBox createClipRegionBox(short s9, short s10, short s11, short s12) {
        ClipRegionBox clipRegionBox = new ClipRegionBox(new b(fourcc()));
        clipRegionBox.rgnSize = (short) 10;
        clipRegionBox.f27309x = s9;
        clipRegionBox.f27310y = s10;
        clipRegionBox.width = s11;
        clipRegionBox.height = s12;
        return clipRegionBox;
    }

    public static String fourcc() {
        return "crgn";
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public void doWrite(ByteBuffer byteBuffer) {
        byteBuffer.putShort(this.rgnSize);
        byteBuffer.putShort(this.f27310y);
        byteBuffer.putShort(this.f27309x);
        byteBuffer.putShort(this.height);
        byteBuffer.putShort(this.width);
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public int estimateSize() {
        return 18;
    }

    public short getHeight() {
        return this.height;
    }

    public short getRgnSize() {
        return this.rgnSize;
    }

    public short getWidth() {
        return this.width;
    }

    public short getX() {
        return this.f27309x;
    }

    public short getY() {
        return this.f27310y;
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public void parse(ByteBuffer byteBuffer) {
        this.rgnSize = byteBuffer.getShort();
        this.f27310y = byteBuffer.getShort();
        this.f27309x = byteBuffer.getShort();
        this.height = byteBuffer.getShort();
        this.width = byteBuffer.getShort();
    }
}
