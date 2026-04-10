package rj;

import java.io.IOException;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.LinkedList;
import lj.e;
import oj.g;
import org.jcodec.containers.mp4.boxes.Box;
import org.jcodec.containers.mp4.boxes.MovieBox;
import org.jcodec.containers.mp4.boxes.MovieFragmentBox;
import org.jcodec.containers.mp4.boxes.NodeBox;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    /* JADX DEBUG: Multi-variable search result rejected for r11v5, resolved type: T1 */
    /* JADX DEBUG: Multi-variable search result rejected for r5v8, resolved type: T0 */
    /* JADX WARN: Multi-variable type inference failed */
    public static LinkedList a(mj.a aVar, b bVar) throws IOException {
        g.a aVar2;
        Iterator it = g.b(aVar).iterator();
        while (true) {
            if (!it.hasNext()) {
                aVar2 = null;
                break;
            }
            aVar2 = (g.a) it.next();
            if ("moov".equals(aVar2.b.f27322a)) {
                break;
            }
        }
        aVar2.getClass();
        aVar.a(aVar2.f27267a);
        ByteBuffer byteBufferB = mj.b.b(aVar, (int) aVar2.b.b);
        MovieBox movieBox = (MovieBox) oj.c.a(byteBufferB, org.jcodec.containers.mp4.boxes.b.d(byteBufferB), oj.b.b);
        LinkedList linkedList = new LinkedList();
        if (NodeBox.findFirstPath(movieBox, Box.class, new String[]{"mvex"}) != null) {
            LinkedList<e> linkedList2 = new LinkedList();
            LinkedList<g.a> linkedList3 = new LinkedList();
            for (g.a aVar3 : g.b(aVar)) {
                if ("moof".equals(aVar3.b.f27322a)) {
                    linkedList3.add(aVar3);
                }
            }
            for (g.a aVar4 : linkedList3) {
                aVar.a(aVar4.f27267a);
                ByteBuffer byteBufferB2 = mj.b.b(aVar, (int) aVar4.b.b);
                linkedList.add(new e(aVar4, byteBufferB2));
                MovieFragmentBox movieFragmentBox = (MovieFragmentBox) oj.c.a(byteBufferB2, org.jcodec.containers.mp4.boxes.b.d(byteBufferB2), oj.b.b);
                movieFragmentBox.setMovie(movieBox);
                linkedList2.add(new e(byteBufferB2, movieFragmentBox));
            }
            LinkedList linkedList4 = new LinkedList();
            Iterator it2 = linkedList2.iterator();
            while (it2.hasNext()) {
                linkedList4.add(((e) it2.next()).b);
            }
            for (e eVar : linkedList2) {
                if (!b((ByteBuffer) eVar.f23904a, (Box) eVar.b)) {
                    return null;
                }
            }
        } else {
            bVar.b(movieBox);
        }
        if (!b(byteBufferB, movieBox)) {
            return null;
        }
        linkedList.add(new e(aVar2, byteBufferB));
        return linkedList;
    }

    public static boolean b(ByteBuffer byteBuffer, Box box) {
        try {
            byteBuffer.clear();
            box.write(byteBuffer);
            if (byteBuffer.hasRemaining()) {
                if (byteBuffer.remaining() < 8) {
                    return false;
                }
                byteBuffer.putInt(byteBuffer.remaining());
                byteBuffer.put(new byte[]{102, 114, 101, 101});
            }
            byteBuffer.flip();
            return true;
        } catch (BufferOverflowException unused) {
            return false;
        }
    }
}
