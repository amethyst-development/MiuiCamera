package org.jcodec.containers.mp4.boxes;

import java.nio.ByteBuffer;
import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public class TrunBox extends FullBox {
    private static final int DATA_OFFSET_AVAILABLE = 1;
    private static final int FIRST_SAMPLE_FLAGS_AVAILABLE = 4;
    private static final int SAMPLE_COMPOSITION_OFFSET_AVAILABLE = 2048;
    private static final int SAMPLE_DURATION_AVAILABLE = 256;
    private static final int SAMPLE_FLAGS_AVAILABLE = 1024;
    private static final int SAMPLE_SIZE_AVAILABLE = 512;
    private int dataOffset;
    private int firstSampleFlags;
    private int[] sampleCompositionOffset;
    private int sampleCount;
    private int[] sampleDuration;
    private int[] sampleFlags;
    private int[] sampleSize;

    public static class a {
    }

    public TrunBox(b bVar) {
        super(bVar);
    }

    public static a copy(TrunBox trunBox) {
        TrunBox trunBoxCreateTrunBox2 = createTrunBox2(trunBox.sampleCount, trunBox.dataOffset, trunBox.firstSampleFlags, trunBox.sampleDuration, trunBox.sampleSize, trunBox.sampleFlags, trunBox.sampleCompositionOffset);
        trunBoxCreateTrunBox2.setFlags(trunBox.getFlags());
        trunBoxCreateTrunBox2.setVersion(trunBox.getVersion());
        return new a();
    }

    public static a create(int i10) {
        createTrunBox1(i10);
        return new a();
    }

    public static TrunBox createTrunBox() {
        return new TrunBox(new b(fourcc()));
    }

    public static TrunBox createTrunBox1(int i10) {
        TrunBox trunBox = new TrunBox(new b(fourcc()));
        trunBox.sampleCount = i10;
        return trunBox;
    }

    public static TrunBox createTrunBox2(int i10, int i11, int i12, int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4) {
        TrunBox trunBox = new TrunBox(new b(fourcc()));
        trunBox.sampleCount = i10;
        trunBox.dataOffset = i11;
        trunBox.firstSampleFlags = i12;
        trunBox.sampleDuration = iArr;
        trunBox.sampleSize = iArr2;
        trunBox.sampleFlags = iArr3;
        trunBox.sampleCompositionOffset = iArr4;
        return trunBox;
    }

    public static int flagsGetSampleDegradationPriority(int i10) {
        return (i10 >> 16) & 65535;
    }

    public static int flagsGetSampleDependsOn(int i10) {
        return (i10 >> 6) & 3;
    }

    public static int flagsGetSampleHasRedundancy(int i10) {
        return (i10 >> 10) & 3;
    }

    public static int flagsGetSampleIsDependedOn(int i10) {
        return (i10 >> 8) & 3;
    }

    public static int flagsGetSampleIsDifferentSample(int i10) {
        return (i10 >> 15) & 1;
    }

    public static int flagsGetSamplePaddingValue(int i10) {
        return (i10 >> 12) & 7;
    }

    public static String fourcc() {
        return "trun";
    }

    @Override // org.jcodec.containers.mp4.boxes.FullBox, org.jcodec.containers.mp4.boxes.Box
    public void doWrite(ByteBuffer byteBuffer) {
        super.doWrite(byteBuffer);
        byteBuffer.putInt(this.sampleCount);
        if (isDataOffsetAvailable()) {
            byteBuffer.putInt(this.dataOffset);
        }
        if (isFirstSampleFlagsAvailable()) {
            byteBuffer.putInt(this.firstSampleFlags);
        }
        for (int i10 = 0; i10 < this.sampleCount; i10++) {
            if (isSampleDurationAvailable()) {
                byteBuffer.putInt(this.sampleDuration[i10]);
            }
            if (isSampleSizeAvailable()) {
                byteBuffer.putInt(this.sampleSize[i10]);
            }
            if (isSampleFlagsAvailable()) {
                byteBuffer.putInt(this.sampleFlags[i10]);
            }
            if (isSampleCompositionOffsetAvailable()) {
                byteBuffer.putInt(this.sampleCompositionOffset[i10]);
            }
        }
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public int estimateSize() {
        return (this.sampleCount * 16) + 24;
    }

    public int getDataOffset() {
        return this.dataOffset;
    }

    public int getFirstSampleFlags() {
        return this.firstSampleFlags;
    }

    public long getSampleCompositionOffset(int i10) {
        int i11 = this.sampleCompositionOffset[i10];
        HashMap map = sj.a.f28378a;
        return ((long) i11) & 4294967295L;
    }

    public int[] getSampleCompositionOffsets() {
        return this.sampleCompositionOffset;
    }

    public long getSampleCount() {
        int i10 = this.sampleCount;
        HashMap map = sj.a.f28378a;
        return ((long) i10) & 4294967295L;
    }

    public long getSampleDuration(int i10) {
        int i11 = this.sampleDuration[i10];
        HashMap map = sj.a.f28378a;
        return ((long) i11) & 4294967295L;
    }

    public int[] getSampleDurations() {
        return this.sampleDuration;
    }

    public int getSampleFlags(int i10) {
        return this.sampleFlags[i10];
    }

    public long getSampleSize(int i10) {
        int i11 = this.sampleSize[i10];
        HashMap map = sj.a.f28378a;
        return ((long) i11) & 4294967295L;
    }

    public int[] getSampleSizes() {
        return this.sampleSize;
    }

    public int[] getSamplesFlags() {
        return this.sampleFlags;
    }

    public boolean isDataOffsetAvailable() {
        return (this.flags & 1) != 0;
    }

    public boolean isFirstSampleFlagsAvailable() {
        return (this.flags & 4) != 0;
    }

    public boolean isSampleCompositionOffsetAvailable() {
        return (this.flags & 2048) != 0;
    }

    public boolean isSampleDurationAvailable() {
        return (this.flags & 256) != 0;
    }

    public boolean isSampleFlagsAvailable() {
        return (this.flags & 1024) != 0;
    }

    public boolean isSampleSizeAvailable() {
        return (this.flags & 512) != 0;
    }

    @Override // org.jcodec.containers.mp4.boxes.FullBox, org.jcodec.containers.mp4.boxes.Box
    public void parse(ByteBuffer byteBuffer) {
        super.parse(byteBuffer);
        if (isSampleFlagsAvailable() && isFirstSampleFlagsAvailable()) {
            throw new RuntimeException("Broken stream");
        }
        this.sampleCount = byteBuffer.getInt();
        if (isDataOffsetAvailable()) {
            this.dataOffset = byteBuffer.getInt();
        }
        if (isFirstSampleFlagsAvailable()) {
            this.firstSampleFlags = byteBuffer.getInt();
        }
        if (isSampleDurationAvailable()) {
            this.sampleDuration = new int[this.sampleCount];
        }
        if (isSampleSizeAvailable()) {
            this.sampleSize = new int[this.sampleCount];
        }
        if (isSampleFlagsAvailable()) {
            this.sampleFlags = new int[this.sampleCount];
        }
        if (isSampleCompositionOffsetAvailable()) {
            this.sampleCompositionOffset = new int[this.sampleCount];
        }
        for (int i10 = 0; i10 < this.sampleCount; i10++) {
            if (isSampleDurationAvailable()) {
                this.sampleDuration[i10] = byteBuffer.getInt();
            }
            if (isSampleSizeAvailable()) {
                this.sampleSize[i10] = byteBuffer.getInt();
            }
            if (isSampleFlagsAvailable()) {
                this.sampleFlags[i10] = byteBuffer.getInt();
            }
            if (isSampleCompositionOffsetAvailable()) {
                this.sampleCompositionOffset[i10] = byteBuffer.getInt();
            }
        }
    }

    public void setDataOffset(int i10) {
        this.dataOffset = i10;
    }
}
