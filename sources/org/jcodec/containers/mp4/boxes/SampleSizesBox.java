package org.jcodec.containers.mp4.boxes;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class SampleSizesBox extends FullBox {
    private int count;
    private int defaultSize;
    private int[] sizes;

    public SampleSizesBox(b bVar) {
        super(bVar);
    }

    public static SampleSizesBox createSampleSizesBox(int i10, int i11) {
        SampleSizesBox sampleSizesBox = new SampleSizesBox(new b(fourcc()));
        sampleSizesBox.defaultSize = i10;
        sampleSizesBox.count = i11;
        return sampleSizesBox;
    }

    public static SampleSizesBox createSampleSizesBox2(int[] iArr) {
        SampleSizesBox sampleSizesBox = new SampleSizesBox(new b(fourcc()));
        sampleSizesBox.sizes = iArr;
        sampleSizesBox.count = iArr.length;
        return sampleSizesBox;
    }

    public static String fourcc() {
        return "stsz";
    }

    @Override // org.jcodec.containers.mp4.boxes.FullBox, org.jcodec.containers.mp4.boxes.Box
    public void doWrite(ByteBuffer byteBuffer) {
        super.doWrite(byteBuffer);
        byteBuffer.putInt(this.defaultSize);
        if (this.defaultSize != 0) {
            byteBuffer.putInt(this.count);
            return;
        }
        byteBuffer.putInt(this.count);
        int i10 = 0;
        while (true) {
            if (i10 >= this.sizes.length) {
                return;
            }
            byteBuffer.putInt(r1[i10]);
            i10++;
        }
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public int estimateSize() {
        return (this.defaultSize == 0 ? this.sizes.length * 4 : 0) + 20;
    }

    public int getCount() {
        return this.count;
    }

    public int getDefaultSize() {
        return this.defaultSize;
    }

    public int[] getSizes() {
        return this.sizes;
    }

    @Override // org.jcodec.containers.mp4.boxes.FullBox, org.jcodec.containers.mp4.boxes.Box
    public void parse(ByteBuffer byteBuffer) {
        super.parse(byteBuffer);
        this.defaultSize = byteBuffer.getInt();
        int i10 = byteBuffer.getInt();
        this.count = i10;
        if (this.defaultSize == 0) {
            this.sizes = new int[i10];
            for (int i11 = 0; i11 < this.count; i11++) {
                this.sizes[i11] = byteBuffer.getInt();
            }
        }
    }

    public void setCount(int i10) {
        this.count = i10;
    }

    public void setSizes(int[] iArr) {
        this.sizes = iArr;
        this.count = iArr.length;
    }
}
