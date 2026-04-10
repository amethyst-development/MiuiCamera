package org.jcodec.containers.mp4.boxes;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public class UrlBox extends FullBox {
    private String url;

    public UrlBox(b bVar) {
        super(bVar);
    }

    public static UrlBox createUrlBox(String str) {
        UrlBox urlBox = new UrlBox(new b(fourcc()));
        urlBox.url = str;
        return urlBox;
    }

    public static String fourcc() {
        return "url ";
    }

    @Override // org.jcodec.containers.mp4.boxes.FullBox, org.jcodec.containers.mp4.boxes.Box
    public void doWrite(ByteBuffer byteBuffer) {
        super.doWrite(byteBuffer);
        String str = this.url;
        if (str != null) {
            HashMap map = sj.a.f28378a;
            mj.b.i(byteBuffer, ByteBuffer.wrap(str.getBytes(Charset.forName("UTF-8"))));
            byteBuffer.put((byte) 0);
        }
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public int estimateSize() {
        String str = this.url;
        if (str == null) {
            return 13;
        }
        HashMap map = sj.a.f28378a;
        return 13 + str.getBytes(Charset.forName("UTF-8")).length;
    }

    public String getUrl() {
        return this.url;
    }

    @Override // org.jcodec.containers.mp4.boxes.FullBox, org.jcodec.containers.mp4.boxes.Box
    public void parse(ByteBuffer byteBuffer) {
        super.parse(byteBuffer);
        if ((this.flags & 1) != 0) {
            return;
        }
        this.url = mj.b.d(byteBuffer);
    }
}
