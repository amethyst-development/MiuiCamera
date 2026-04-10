package rj;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.Iterator;
import java.util.LinkedList;
import lj.e;
import oj.g;
import org.jcodec.containers.mp4.boxes.MovieBox;

/* JADX INFO: loaded from: classes7.dex */
public final class d {
    /* JADX DEBUG: Multi-variable search result rejected for r2v4, resolved type: T1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: T0 */
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(File file, b bVar) throws IOException {
        mj.a aVar;
        boolean z4;
        mj.a aVar2;
        FileChannel channel;
        try {
            aVar = new mj.a(new RandomAccessFile(file, "rw").getChannel());
            try {
                LinkedList<e> linkedListA = a.a(aVar, bVar);
                if (linkedListA == null) {
                    mj.b.a(aVar);
                    z4 = false;
                } else {
                    for (e eVar : linkedListA) {
                        g.a aVar3 = (g.a) eVar.f23904a;
                        ByteBuffer byteBuffer = (ByteBuffer) eVar.b;
                        aVar.a(aVar3.f27267a);
                        aVar.write(byteBuffer);
                    }
                    mj.b.a(aVar);
                    z4 = true;
                }
                if (z4) {
                    return;
                }
                mj.a aVar4 = null;
                g.a aVar5 = null;
                try {
                    channel = new RandomAccessFile(file, "rw").getChannel();
                    aVar2 = new mj.a(channel);
                } catch (Throwable th2) {
                    th = th2;
                }
                try {
                    Iterator it = g.b(aVar2).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        g.a aVar6 = (g.a) it.next();
                        if ("moov".equals(aVar6.b.f27322a)) {
                            aVar5 = aVar6;
                            break;
                        }
                    }
                    long j10 = aVar5.f27267a;
                    org.jcodec.containers.mp4.boxes.b bVar2 = aVar5.b;
                    aVar2.a(j10);
                    ByteBuffer byteBufferB = mj.b.b(aVar2, (int) bVar2.b);
                    MovieBox movieBox = (MovieBox) oj.c.a(byteBufferB, org.jcodec.containers.mp4.boxes.b.d(byteBufferB), oj.b.b);
                    bVar.b(movieBox);
                    long j11 = bVar2.b;
                    long j12 = aVar5.f27267a;
                    if (j11 + j12 < channel.size()) {
                        aVar2.a(j12 + 4);
                        aVar2.write(ByteBuffer.wrap(org.jcodec.containers.mp4.boxes.b.d));
                        aVar2.a(channel.size());
                    } else {
                        aVar2.a(j12);
                    }
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate((movieBox.estimateSize() + 4096) * 4);
                    movieBox.write(byteBufferAllocate);
                    byteBufferAllocate.flip();
                    aVar2.write(byteBufferAllocate);
                    mj.b.a(aVar2);
                } catch (Throwable th3) {
                    th = th3;
                    aVar4 = aVar2;
                    mj.b.a(aVar4);
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                mj.b.a(aVar);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            aVar = null;
        }
    }
}
