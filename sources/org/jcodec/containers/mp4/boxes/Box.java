package org.jcodec.containers.mp4.boxes;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import oj.f;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes7.dex */
public abstract class Box {
    public static final int MAX_BOX_SIZE = 134217728;
    public b header;

    public static class LeafBox extends Box {
        ByteBuffer data;

        public LeafBox(b bVar) {
            super(bVar);
        }

        @Override // org.jcodec.containers.mp4.boxes.Box
        public void doWrite(ByteBuffer byteBuffer) {
            mj.b.i(byteBuffer, this.data);
        }

        @Override // org.jcodec.containers.mp4.boxes.Box
        public int estimateSize() {
            return (((long) (this.data.remaining() + 8)) > IjkMediaMeta.AV_CH_WIDE_RIGHT ? 16 : 8) + this.data.remaining();
        }

        public ByteBuffer getData() {
            return this.data.duplicate();
        }

        @Override // org.jcodec.containers.mp4.boxes.Box
        public void parse(ByteBuffer byteBuffer) {
            this.data = mj.b.c(byteBuffer, (int) this.header.b());
        }
    }

    public Box(b bVar) {
        this.header = bVar;
    }

    public static <T extends Box> T asBox(Class<T> cls, Box box) {
        try {
            T t10 = (T) sj.a.c(cls, new Object[]{box.getHeader()});
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate((int) box.getHeader().b());
            box.doWrite(byteBufferAllocate);
            byteBufferAllocate.flip();
            t10.parse(byteBufferAllocate);
            return t10;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static LeafBox createLeafBox(b bVar, ByteBuffer byteBuffer) {
        LeafBox leafBox = new LeafBox(bVar);
        leafBox.data = byteBuffer;
        return leafBox;
    }

    public static Box parseBox(ByteBuffer byteBuffer, b bVar, f fVar) {
        Box boxA = fVar.a(bVar);
        if (bVar.b() >= 134217728) {
            return new LeafBox(b.a(8L, "free"));
        }
        boxA.parse(byteBuffer);
        return boxA;
    }

    public static String[] path(String str) {
        if (str == null) {
            return null;
        }
        int length = str.length();
        if (length == 0) {
            return new String[0];
        }
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        boolean z4 = false;
        int i11 = 0;
        while (i10 < length) {
            if (str.charAt(i10) == '.') {
                if (z4) {
                    arrayList.add(str.substring(i11, i10));
                    z4 = false;
                }
                i11 = i10 + 1;
                i10 = i11;
            } else {
                i10++;
                z4 = true;
            }
        }
        if (z4) {
            arrayList.add(str.substring(i11, i10));
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static Box terminatorAtom() {
        return createLeafBox(new b(sj.a.d(new byte[4])), ByteBuffer.allocate(0));
    }

    public abstract void doWrite(ByteBuffer byteBuffer);

    public void dump(StringBuilder sb2) {
        sb2.append("{\"tag\":\"" + this.header.f27322a + "\"}");
    }

    public abstract int estimateSize();

    public String getFourcc() {
        return this.header.f27322a;
    }

    public b getHeader() {
        return this.header;
    }

    public abstract void parse(ByteBuffer byteBuffer);

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        dump(sb2);
        return sb2.toString();
    }

    public void write(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        mj.b.g(byteBuffer, 8);
        doWrite(byteBuffer);
        b bVar = this.header;
        bVar.b = bVar.c() + ((long) ((byteBuffer.position() - byteBufferDuplicate.position()) - 8));
        if (this.header.c() != 8) {
            throw new IllegalStateException();
        }
        b bVar2 = this.header;
        long j10 = bVar2.b;
        if (j10 > IjkMediaMeta.AV_CH_WIDE_RIGHT) {
            byteBufferDuplicate.putInt(1);
        } else {
            byteBufferDuplicate.putInt((int) j10);
        }
        byte[] bArrA = sj.a.a(bVar2.f27322a);
        if (bArrA == null || bArrA.length != 4) {
            byteBufferDuplicate.put(b.d);
        } else {
            byteBufferDuplicate.put(bArrA);
        }
        long j11 = bVar2.b;
        if (j11 > IjkMediaMeta.AV_CH_WIDE_RIGHT) {
            byteBufferDuplicate.putLong(j11);
        }
    }
}
