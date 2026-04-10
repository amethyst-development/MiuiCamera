package org.jcodec.containers.mp4.boxes;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class SampleToChunkBox extends FullBox {
    private a[] sampleToChunk;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f27312a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f27313c;
    }

    public SampleToChunkBox(b bVar) {
        super(bVar);
    }

    public static SampleToChunkBox createSampleToChunkBox(a[] aVarArr) {
        SampleToChunkBox sampleToChunkBox = new SampleToChunkBox(new b(fourcc()));
        sampleToChunkBox.sampleToChunk = aVarArr;
        return sampleToChunkBox;
    }

    public static String fourcc() {
        return "stsc";
    }

    @Override // org.jcodec.containers.mp4.boxes.FullBox, org.jcodec.containers.mp4.boxes.Box
    public void doWrite(ByteBuffer byteBuffer) {
        super.doWrite(byteBuffer);
        byteBuffer.putInt(this.sampleToChunk.length);
        int i10 = 0;
        while (true) {
            a[] aVarArr = this.sampleToChunk;
            if (i10 >= aVarArr.length) {
                return;
            }
            a aVar = aVarArr[i10];
            byteBuffer.putInt((int) aVar.f27312a);
            byteBuffer.putInt(aVar.b);
            byteBuffer.putInt(aVar.f27313c);
            i10++;
        }
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public int estimateSize() {
        return (this.sampleToChunk.length * 12) + 16;
    }

    public a[] getSampleToChunk() {
        return this.sampleToChunk;
    }

    @Override // org.jcodec.containers.mp4.boxes.FullBox, org.jcodec.containers.mp4.boxes.Box
    public void parse(ByteBuffer byteBuffer) {
        super.parse(byteBuffer);
        int i10 = byteBuffer.getInt();
        this.sampleToChunk = new a[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            a[] aVarArr = this.sampleToChunk;
            long j10 = byteBuffer.getInt();
            int i12 = byteBuffer.getInt();
            int i13 = byteBuffer.getInt();
            a aVar = new a();
            aVar.f27312a = j10;
            aVar.b = i12;
            aVar.f27313c = i13;
            aVarArr[i11] = aVar;
        }
    }

    public void setSampleToChunk(a[] aVarArr) {
        this.sampleToChunk = aVarArr;
    }
}
