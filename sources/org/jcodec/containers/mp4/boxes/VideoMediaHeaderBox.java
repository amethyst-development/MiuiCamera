package org.jcodec.containers.mp4.boxes;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class VideoMediaHeaderBox extends FullBox {
    int bOpColor;
    int gOpColor;
    int graphicsMode;
    int rOpColor;

    public VideoMediaHeaderBox(b bVar) {
        super(bVar);
    }

    public static VideoMediaHeaderBox createVideoMediaHeaderBox(int i10, int i11, int i12, int i13) {
        VideoMediaHeaderBox videoMediaHeaderBox = new VideoMediaHeaderBox(new b(fourcc()));
        videoMediaHeaderBox.graphicsMode = i10;
        videoMediaHeaderBox.rOpColor = i11;
        videoMediaHeaderBox.gOpColor = i12;
        videoMediaHeaderBox.bOpColor = i13;
        return videoMediaHeaderBox;
    }

    public static String fourcc() {
        return "vmhd";
    }

    @Override // org.jcodec.containers.mp4.boxes.FullBox, org.jcodec.containers.mp4.boxes.Box
    public void doWrite(ByteBuffer byteBuffer) {
        super.doWrite(byteBuffer);
        byteBuffer.putShort((short) this.graphicsMode);
        byteBuffer.putShort((short) this.rOpColor);
        byteBuffer.putShort((short) this.gOpColor);
        byteBuffer.putShort((short) this.bOpColor);
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public int estimateSize() {
        return 20;
    }

    public int getGraphicsMode() {
        return this.graphicsMode;
    }

    public int getbOpColor() {
        return this.bOpColor;
    }

    public int getgOpColor() {
        return this.gOpColor;
    }

    public int getrOpColor() {
        return this.rOpColor;
    }

    @Override // org.jcodec.containers.mp4.boxes.FullBox, org.jcodec.containers.mp4.boxes.Box
    public void parse(ByteBuffer byteBuffer) {
        super.parse(byteBuffer);
        this.graphicsMode = byteBuffer.getShort();
        this.rOpColor = byteBuffer.getShort();
        this.gOpColor = byteBuffer.getShort();
        this.bOpColor = byteBuffer.getShort();
    }
}
