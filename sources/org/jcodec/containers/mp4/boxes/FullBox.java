package org.jcodec.containers.mp4.boxes;

import androidx.core.view.ViewCompat;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
public abstract class FullBox extends Box {
    protected int flags;
    protected byte version;

    public FullBox(b bVar) {
        super(bVar);
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public void doWrite(ByteBuffer byteBuffer) {
        byteBuffer.putInt((this.flags & ViewCompat.MEASURED_SIZE_MASK) | (this.version << 24));
    }

    public int getFlags() {
        return this.flags;
    }

    public byte getVersion() {
        return this.version;
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public void parse(ByteBuffer byteBuffer) {
        int i10 = byteBuffer.getInt();
        this.version = (byte) ((i10 >> 24) & 255);
        this.flags = i10 & ViewCompat.MEASURED_SIZE_MASK;
    }

    public void setFlags(int i10) {
        this.flags = i10;
    }

    public void setVersion(byte b) {
        this.version = b;
    }
}
