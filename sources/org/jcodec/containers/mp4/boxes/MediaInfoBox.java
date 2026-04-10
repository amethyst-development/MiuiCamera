package org.jcodec.containers.mp4.boxes;

/* JADX INFO: loaded from: classes7.dex */
public class MediaInfoBox extends NodeBox {
    public MediaInfoBox(b bVar) {
        super(bVar);
    }

    public static MediaInfoBox createMediaInfoBox() {
        return new MediaInfoBox(new b(fourcc()));
    }

    public static String fourcc() {
        return "minf";
    }

    public DataInfoBox getDinf() {
        return (DataInfoBox) NodeBox.findFirst(this, DataInfoBox.class, "dinf");
    }

    public NodeBox getStbl() {
        return (NodeBox) NodeBox.findFirst(this, NodeBox.class, "stbl");
    }
}
