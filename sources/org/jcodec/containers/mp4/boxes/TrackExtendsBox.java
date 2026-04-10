package org.jcodec.containers.mp4.boxes;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class TrackExtendsBox extends FullBox {
    private int defaultSampleBytes;
    private int defaultSampleDescriptionIndex;
    private int defaultSampleDuration;
    private int defaultSampleFlags;
    private int trackId;

    public TrackExtendsBox(b bVar) {
        super(bVar);
    }

    public static TrackExtendsBox createTrackExtendsBox() {
        return new TrackExtendsBox(new b(fourcc()));
    }

    public static String fourcc() {
        return "trex";
    }

    @Override // org.jcodec.containers.mp4.boxes.FullBox, org.jcodec.containers.mp4.boxes.Box
    public void doWrite(ByteBuffer byteBuffer) {
        super.doWrite(byteBuffer);
        byteBuffer.putInt(this.trackId);
        byteBuffer.putInt(this.defaultSampleDescriptionIndex);
        byteBuffer.putInt(this.defaultSampleDuration);
        byteBuffer.putInt(this.defaultSampleBytes);
        byteBuffer.putInt(this.defaultSampleFlags);
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public int estimateSize() {
        return 32;
    }

    public int getDefaultSampleBytes() {
        return this.defaultSampleBytes;
    }

    public int getDefaultSampleDescriptionIndex() {
        return this.defaultSampleDescriptionIndex;
    }

    public int getDefaultSampleDuration() {
        return this.defaultSampleDuration;
    }

    public int getDefaultSampleFlags() {
        return this.defaultSampleFlags;
    }

    public int getTrackId() {
        return this.trackId;
    }

    @Override // org.jcodec.containers.mp4.boxes.FullBox, org.jcodec.containers.mp4.boxes.Box
    public void parse(ByteBuffer byteBuffer) {
        super.parse(byteBuffer);
        this.trackId = byteBuffer.getInt();
        this.defaultSampleDescriptionIndex = byteBuffer.getInt();
        this.defaultSampleDuration = byteBuffer.getInt();
        this.defaultSampleBytes = byteBuffer.getInt();
        this.defaultSampleFlags = byteBuffer.getInt();
    }

    public void setDefaultSampleBytes(int i10) {
        this.defaultSampleBytes = i10;
    }

    public void setDefaultSampleDescriptionIndex(int i10) {
        this.defaultSampleDescriptionIndex = i10;
    }

    public void setDefaultSampleDuration(int i10) {
        this.defaultSampleDuration = i10;
    }

    public void setDefaultSampleFlags(int i10) {
        this.defaultSampleFlags = i10;
    }

    public void setTrackId(int i10) {
        this.trackId = i10;
    }
}
