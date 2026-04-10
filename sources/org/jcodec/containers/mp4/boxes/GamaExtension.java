package org.jcodec.containers.mp4.boxes;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class GamaExtension extends Box {
    private float gamma;

    public GamaExtension(b bVar) {
        super(bVar);
    }

    public static GamaExtension createGamaExtension(float f10) {
        GamaExtension gamaExtension = new GamaExtension(new b(fourcc()));
        gamaExtension.gamma = f10;
        return gamaExtension;
    }

    public static String fourcc() {
        return "gama";
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public void doWrite(ByteBuffer byteBuffer) {
        byteBuffer.putInt((int) (this.gamma * 65536.0f));
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public int estimateSize() {
        return 12;
    }

    public float getGamma() {
        return this.gamma;
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public void parse(ByteBuffer byteBuffer) {
        this.gamma = byteBuffer.getInt() / 65536.0f;
    }
}
