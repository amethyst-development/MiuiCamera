package org.jcodec.containers.mp4.boxes;

/* JADX INFO: loaded from: classes7.dex */
public class MediaBox extends NodeBox {
    public MediaBox(b bVar) {
        super(bVar);
    }

    public static MediaBox createMediaBox() {
        return new MediaBox(new b(fourcc()));
    }

    public static String fourcc() {
        return "mdia";
    }

    public MediaInfoBox getMinf() {
        return (MediaInfoBox) NodeBox.findFirst(this, MediaInfoBox.class, "minf");
    }
}
