package org.jcodec.containers.mp4.boxes;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class VideoSampleEntry extends SampleEntry {
    private short clrTbl;
    private String compressorName;
    private short depth;
    private short frameCount;
    private float hRes;
    private short height;
    private short revision;
    private int spacialQual;
    private int temporalQual;
    private float vRes;

    /* JADX INFO: renamed from: vendor, reason: collision with root package name */
    private String f27319vendor;
    private short version;
    private short width;

    public VideoSampleEntry(b bVar) {
        super(bVar);
    }

    public static VideoSampleEntry createVideoSampleEntry(b bVar, short s9, short s10, String str, int i10, int i11, short s11, short s12, long j10, long j11, short s13, String str2, short s14, short s15, short s16) {
        VideoSampleEntry videoSampleEntry = new VideoSampleEntry(bVar);
        videoSampleEntry.drefInd = s15;
        videoSampleEntry.version = s9;
        videoSampleEntry.revision = s10;
        videoSampleEntry.f27319vendor = str;
        videoSampleEntry.temporalQual = i10;
        videoSampleEntry.spacialQual = i11;
        videoSampleEntry.width = s11;
        videoSampleEntry.height = s12;
        videoSampleEntry.hRes = j10;
        videoSampleEntry.vRes = j11;
        videoSampleEntry.frameCount = s13;
        videoSampleEntry.compressorName = str2;
        videoSampleEntry.depth = s14;
        videoSampleEntry.clrTbl = s16;
        return videoSampleEntry;
    }

    public static VideoSampleEntry videoSampleEntry(String str, nj.c cVar, String str2) {
        throw null;
    }

    @Override // org.jcodec.containers.mp4.boxes.SampleEntry, org.jcodec.containers.mp4.boxes.NodeBox, org.jcodec.containers.mp4.boxes.Box
    public void doWrite(ByteBuffer byteBuffer) {
        super.doWrite(byteBuffer);
        byteBuffer.putShort(this.version);
        byteBuffer.putShort(this.revision);
        byteBuffer.put(sj.a.a(this.f27319vendor), 0, 4);
        byteBuffer.putInt(this.temporalQual);
        byteBuffer.putInt(this.spacialQual);
        byteBuffer.putShort(this.width);
        byteBuffer.putShort(this.height);
        byteBuffer.putInt((int) (this.hRes * 65536.0f));
        byteBuffer.putInt((int) (this.vRes * 65536.0f));
        byteBuffer.putInt(0);
        byteBuffer.putShort(this.frameCount);
        mj.b.j(byteBuffer, this.compressorName, 31);
        byteBuffer.putShort(this.depth);
        byteBuffer.putShort(this.clrTbl);
        writeExtensions(byteBuffer);
    }

    public short getClrTbl() {
        return this.clrTbl;
    }

    public String getCompressorName() {
        return this.compressorName;
    }

    public long getDepth() {
        return this.depth;
    }

    public long getFrameCount() {
        return this.frameCount;
    }

    public int getHeight() {
        return this.height;
    }

    public short getRevision() {
        return this.revision;
    }

    public int getSpacialQual() {
        return this.spacialQual;
    }

    public int getTemporalQual() {
        return this.temporalQual;
    }

    public String getVendor() {
        return this.f27319vendor;
    }

    public short getVersion() {
        return this.version;
    }

    public int getWidth() {
        return this.width;
    }

    public float gethRes() {
        return this.hRes;
    }

    public float getvRes() {
        return this.vRes;
    }

    @Override // org.jcodec.containers.mp4.boxes.SampleEntry, org.jcodec.containers.mp4.boxes.NodeBox, org.jcodec.containers.mp4.boxes.Box
    public void parse(ByteBuffer byteBuffer) {
        super.parse(byteBuffer);
        this.version = byteBuffer.getShort();
        this.revision = byteBuffer.getShort();
        this.f27319vendor = sj.a.d(mj.b.h(mj.b.c(byteBuffer, 4)));
        this.temporalQual = byteBuffer.getInt();
        this.spacialQual = byteBuffer.getInt();
        this.width = byteBuffer.getShort();
        this.height = byteBuffer.getShort();
        this.hRes = byteBuffer.getInt() / 65536.0f;
        this.vRes = byteBuffer.getInt() / 65536.0f;
        byteBuffer.getInt();
        this.frameCount = byteBuffer.getShort();
        this.compressorName = mj.b.e(byteBuffer, 31);
        this.depth = byteBuffer.getShort();
        this.clrTbl = byteBuffer.getShort();
        parseExtensions(byteBuffer);
    }
}
