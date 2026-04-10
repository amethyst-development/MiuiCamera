package org.jcodec.containers.mp4.boxes;

/* JADX INFO: loaded from: classes7.dex */
public class EncodedPixelBox extends ClearApertureBox {
    public static final String ENOF = "enof";

    public EncodedPixelBox(b bVar) {
        super(bVar);
    }

    public static EncodedPixelBox createEncodedPixelBox(int i10, int i11) {
        EncodedPixelBox encodedPixelBox = new EncodedPixelBox(new b(ENOF));
        encodedPixelBox.width = i10;
        encodedPixelBox.height = i11;
        return encodedPixelBox;
    }
}
