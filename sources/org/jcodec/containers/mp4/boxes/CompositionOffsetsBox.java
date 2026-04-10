package org.jcodec.containers.mp4.boxes;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class CompositionOffsetsBox extends FullBox {
    private a[] entries;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f27311a;
        public int b;
    }

    public CompositionOffsetsBox(b bVar) {
        super(bVar);
    }

    public static CompositionOffsetsBox createCompositionOffsetsBox(a[] aVarArr) {
        CompositionOffsetsBox compositionOffsetsBox = new CompositionOffsetsBox(new b(fourcc()));
        compositionOffsetsBox.entries = aVarArr;
        return compositionOffsetsBox;
    }

    public static String fourcc() {
        return "ctts";
    }

    @Override // org.jcodec.containers.mp4.boxes.FullBox, org.jcodec.containers.mp4.boxes.Box
    public void doWrite(ByteBuffer byteBuffer) {
        super.doWrite(byteBuffer);
        byteBuffer.putInt(this.entries.length);
        int i10 = 0;
        while (true) {
            a[] aVarArr = this.entries;
            if (i10 >= aVarArr.length) {
                return;
            }
            byteBuffer.putInt(aVarArr[i10].f27311a);
            byteBuffer.putInt(this.entries[i10].b);
            i10++;
        }
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public int estimateSize() {
        return (this.entries.length * 8) + 16;
    }

    public a[] getEntries() {
        return this.entries;
    }

    @Override // org.jcodec.containers.mp4.boxes.FullBox, org.jcodec.containers.mp4.boxes.Box
    public void parse(ByteBuffer byteBuffer) {
        super.parse(byteBuffer);
        int i10 = byteBuffer.getInt();
        this.entries = new a[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            a[] aVarArr = this.entries;
            int i12 = byteBuffer.getInt();
            int i13 = byteBuffer.getInt();
            a aVar = new a();
            aVar.f27311a = i12;
            aVar.b = i13;
            aVarArr[i11] = aVar;
        }
    }
}
