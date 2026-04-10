package oj;

import java.nio.ByteBuffer;
import org.jcodec.containers.mp4.boxes.Box;

/* JADX INFO: loaded from: classes7.dex */
public final class c {
    public static Box a(ByteBuffer byteBuffer, org.jcodec.containers.mp4.boxes.b bVar, b bVar2) {
        Box boxA = bVar2.a(bVar);
        if (bVar.b() >= 134217728) {
            return new Box.LeafBox(org.jcodec.containers.mp4.boxes.b.a(8L, "free"));
        }
        boxA.parse(byteBuffer);
        return boxA;
    }
}
