package org.jcodec.containers.mp4.boxes;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class FormatBox extends Box {
    private String fmt;

    public FormatBox(b bVar) {
        super(bVar);
    }

    public static FormatBox createFormatBox(String str) {
        FormatBox formatBox = new FormatBox(new b(fourcc()));
        formatBox.fmt = str;
        return formatBox;
    }

    public static String fourcc() {
        return "frma";
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public void doWrite(ByteBuffer byteBuffer) {
        byteBuffer.put(sj.a.a(this.fmt));
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public int estimateSize() {
        return sj.a.a(this.fmt).length + 8;
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public void parse(ByteBuffer byteBuffer) {
        this.fmt = sj.a.d(mj.b.h(mj.b.c(byteBuffer, 4)));
    }
}
