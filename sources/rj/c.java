package rj;

import G1.m;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.Map;
import oj.g;
import org.jcodec.containers.mp4.boxes.MetaBox;
import org.jcodec.containers.mp4.boxes.NodeBox;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map<String, org.jcodec.containers.mp4.boxes.c> f28080a;
    public Map<Integer, org.jcodec.containers.mp4.boxes.c> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public File f28081c;

    public static c a(File file) throws IOException {
        int iIntValue;
        HashMap map = lj.d.f23903a;
        FileChannel fileChannel = null;
        mj.a aVarF = null;
        try {
            FileChannel channel = new FileInputStream(file).getChannel();
            try {
                ByteBuffer byteBufferB = mj.b.b(channel, 204800);
                mj.b.a(channel);
                lj.b bVar = null;
                int i10 = 0;
                for (Map.Entry entry : lj.d.f23903a.entrySet()) {
                    try {
                        iIntValue = ((Integer) sj.a.b((Class) entry.getValue(), new Object[]{byteBufferB.duplicate()})).intValue();
                    } catch (Exception unused) {
                        iIntValue = 0;
                    }
                    if (iIntValue > i10) {
                        bVar = (lj.b) entry.getKey();
                        i10 = iIntValue;
                    }
                }
                if (bVar != lj.b.f23900a) {
                    throw new IllegalArgumentException("Unsupported format: " + bVar);
                }
                try {
                    aVarF = mj.b.f(file);
                    g.b bVarC = g.c(aVarF);
                    aVarF.close();
                    MetaBox metaBox = (MetaBox) NodeBox.findFirst(bVarC.f27268a, MetaBox.class, MetaBox.fourcc());
                    MetaBox metaBox2 = (MetaBox) NodeBox.findFirstPath(bVarC.f27268a, MetaBox.class, new String[]{"udta", MetaBox.fourcc()});
                    Map<String, org.jcodec.containers.mp4.boxes.c> map2 = metaBox == null ? new HashMap<>() : metaBox.getKeyedMeta();
                    Map<Integer, org.jcodec.containers.mp4.boxes.c> map3 = metaBox2 == null ? new HashMap<>() : metaBox2.getItunesMeta();
                    c cVar = new c();
                    cVar.f28081c = file;
                    cVar.f28080a = map2;
                    cVar.b = map3;
                    return cVar;
                } catch (Throwable th2) {
                    if (aVarF != null) {
                        aVarF.close();
                    }
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                fileChannel = channel;
                mj.b.a(fileChannel);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public final void b() throws IOException {
        d.a(this.f28081c, new m(this, 3));
    }
}
