package org.jcodec.containers.mp4.boxes;

/* JADX INFO: loaded from: classes7.dex */
public class DataInfoBox extends NodeBox {
    public DataInfoBox(b bVar) {
        super(bVar);
    }

    public static DataInfoBox createDataInfoBox() {
        return new DataInfoBox(new b(fourcc()));
    }

    public static String fourcc() {
        return "dinf";
    }

    public DataRefBox getDref() {
        return (DataRefBox) NodeBox.findFirst(this, DataRefBox.class, "dref");
    }
}
