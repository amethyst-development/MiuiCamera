package org.jcodec.containers.mp4.boxes;

import java.nio.ByteBuffer;
import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public class KeysBox extends NodeBox {
    private static final String FOURCC = "keys";

    public static class a extends A5.a {
    }

    public KeysBox(b bVar) {
        super(bVar);
        a aVar = new a(2);
        ((HashMap) aVar.b).put(MdtaBox.fourcc(), MdtaBox.class);
        this.factory = new d(aVar);
    }

    public static KeysBox createKeysBox() {
        return new KeysBox(b.a(0L, "keys"));
    }

    public static String fourcc() {
        return "keys";
    }

    @Override // org.jcodec.containers.mp4.boxes.NodeBox, org.jcodec.containers.mp4.boxes.Box
    public void doWrite(ByteBuffer byteBuffer) {
        byteBuffer.putInt(0);
        byteBuffer.putInt(this.boxes.size());
        super.doWrite(byteBuffer);
    }

    @Override // org.jcodec.containers.mp4.boxes.NodeBox, org.jcodec.containers.mp4.boxes.Box
    public int estimateSize() {
        return super.estimateSize() + 8;
    }

    @Override // org.jcodec.containers.mp4.boxes.NodeBox, org.jcodec.containers.mp4.boxes.Box
    public void parse(ByteBuffer byteBuffer) {
        byteBuffer.getInt();
        byteBuffer.getInt();
        super.parse(byteBuffer);
    }
}
