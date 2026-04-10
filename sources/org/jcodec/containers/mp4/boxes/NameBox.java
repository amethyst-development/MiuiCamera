package org.jcodec.containers.mp4.boxes;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class NameBox extends Box {
    private String name;

    public NameBox(b bVar) {
        super(bVar);
    }

    public static NameBox createNameBox(String str) {
        NameBox nameBox = new NameBox(new b(fourcc()));
        nameBox.name = str;
        return nameBox;
    }

    public static String fourcc() {
        return "name";
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public void doWrite(ByteBuffer byteBuffer) {
        byteBuffer.put(sj.a.a(this.name));
        byteBuffer.putInt(0);
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public int estimateSize() {
        return sj.a.a(this.name).length + 12;
    }

    public String getName() {
        return this.name;
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public void parse(ByteBuffer byteBuffer) {
        this.name = mj.b.d(byteBuffer);
    }
}
