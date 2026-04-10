package org.jcodec.containers.mp4.boxes;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class CleanApertureExtension extends Box {
    private int apertureHeightDenominator;
    private int apertureHeightNumerator;
    private int apertureWidthDenominator;
    private int apertureWidthNumerator;
    private int horizOffsetDenominator;
    private int horizOffsetNumerator;
    private int vertOffsetDenominator;
    private int vertOffsetNumerator;

    public CleanApertureExtension(b bVar) {
        super(bVar);
    }

    public static CleanApertureExtension createCleanApertureExtension(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        CleanApertureExtension cleanApertureExtension = new CleanApertureExtension(new b(fourcc()));
        cleanApertureExtension.apertureWidthNumerator = i10;
        cleanApertureExtension.apertureWidthDenominator = i11;
        cleanApertureExtension.apertureHeightNumerator = i12;
        cleanApertureExtension.apertureHeightDenominator = i13;
        cleanApertureExtension.horizOffsetNumerator = i14;
        cleanApertureExtension.horizOffsetDenominator = i15;
        cleanApertureExtension.vertOffsetNumerator = i16;
        cleanApertureExtension.vertOffsetDenominator = i17;
        return cleanApertureExtension;
    }

    public static String fourcc() {
        return "clap";
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public void doWrite(ByteBuffer byteBuffer) {
        byteBuffer.putInt(this.apertureWidthNumerator);
        byteBuffer.putInt(this.apertureWidthDenominator);
        byteBuffer.putInt(this.apertureHeightNumerator);
        byteBuffer.putInt(this.apertureHeightDenominator);
        byteBuffer.putInt(this.horizOffsetNumerator);
        byteBuffer.putInt(this.horizOffsetDenominator);
        byteBuffer.putInt(this.vertOffsetNumerator);
        byteBuffer.putInt(this.vertOffsetDenominator);
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public int estimateSize() {
        return 40;
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public void parse(ByteBuffer byteBuffer) {
        this.apertureWidthNumerator = byteBuffer.getInt();
        this.apertureWidthDenominator = byteBuffer.getInt();
        this.apertureHeightNumerator = byteBuffer.getInt();
        this.apertureHeightDenominator = byteBuffer.getInt();
        this.horizOffsetNumerator = byteBuffer.getInt();
        this.horizOffsetDenominator = byteBuffer.getInt();
        this.vertOffsetNumerator = byteBuffer.getInt();
        this.vertOffsetDenominator = byteBuffer.getInt();
    }
}
