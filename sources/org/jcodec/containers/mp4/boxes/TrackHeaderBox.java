package org.jcodec.containers.mp4.boxes;

import java.nio.ByteBuffer;
import oj.i;

/* JADX INFO: loaded from: classes7.dex */
public class TrackHeaderBox extends FullBox {
    private long altGroup;
    private long created;
    private long duration;
    private float height;
    private short layer;
    private int[] matrix;
    private long modified;
    private int trackId;
    private float volume;
    private float width;

    public TrackHeaderBox(b bVar) {
        super(bVar);
    }

    public static TrackHeaderBox createTrackHeaderBox(int i10, long j10, float f10, float f11, long j11, long j12, float f12, short s9, long j13, int[] iArr) {
        TrackHeaderBox trackHeaderBox = new TrackHeaderBox(new b(fourcc()));
        trackHeaderBox.trackId = i10;
        trackHeaderBox.duration = j10;
        trackHeaderBox.width = f10;
        trackHeaderBox.height = f11;
        trackHeaderBox.created = j11;
        trackHeaderBox.modified = j12;
        trackHeaderBox.volume = f12;
        trackHeaderBox.layer = s9;
        trackHeaderBox.altGroup = j13;
        trackHeaderBox.matrix = iArr;
        return trackHeaderBox;
    }

    public static String fourcc() {
        return "tkhd";
    }

    private void readMatrix(ByteBuffer byteBuffer) {
        this.matrix = new int[9];
        for (int i10 = 0; i10 < 9; i10++) {
            this.matrix[i10] = byteBuffer.getInt() / 65536;
        }
    }

    private float readVolume(ByteBuffer byteBuffer) {
        return (float) (((double) byteBuffer.getShort()) / 256.0d);
    }

    private void writeMatrix(ByteBuffer byteBuffer) {
        for (int i10 = 0; i10 < 9; i10++) {
            byteBuffer.putInt(this.matrix[i10] * 65536);
        }
    }

    private void writeVolume(ByteBuffer byteBuffer) {
        byteBuffer.putShort((short) (((double) this.volume) * 256.0d));
    }

    @Override // org.jcodec.containers.mp4.boxes.FullBox, org.jcodec.containers.mp4.boxes.Box
    public void doWrite(ByteBuffer byteBuffer) {
        super.doWrite(byteBuffer);
        byteBuffer.putInt(i.b(this.created));
        byteBuffer.putInt(i.b(this.modified));
        byteBuffer.putInt(this.trackId);
        byteBuffer.putInt(0);
        byteBuffer.putInt((int) this.duration);
        byteBuffer.putInt(0);
        byteBuffer.putInt(0);
        byteBuffer.putShort(this.layer);
        byteBuffer.putShort((short) this.altGroup);
        writeVolume(byteBuffer);
        byteBuffer.putShort((short) 0);
        writeMatrix(byteBuffer);
        byteBuffer.putInt((int) (this.width * 65536.0f));
        byteBuffer.putInt((int) (this.height * 65536.0f));
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public int estimateSize() {
        return 92;
    }

    public long getAltGroup() {
        return this.altGroup;
    }

    public long getCreated() {
        return this.created;
    }

    public long getDuration() {
        return this.duration;
    }

    public float getHeight() {
        return this.height;
    }

    public short getLayer() {
        return this.layer;
    }

    public int[] getMatrix() {
        return this.matrix;
    }

    public long getModified() {
        return this.modified;
    }

    public int getNo() {
        return this.trackId;
    }

    public int getTrackId() {
        return this.trackId;
    }

    public float getVolume() {
        return this.volume;
    }

    public float getWidth() {
        return this.width;
    }

    public boolean isOrientation0() {
        int[] iArr = this.matrix;
        return iArr != null && iArr[0] == 1 && iArr[4] == 1;
    }

    public boolean isOrientation180() {
        int[] iArr = this.matrix;
        return iArr != null && iArr[0] == -1 && iArr[4] == -1;
    }

    public boolean isOrientation270() {
        int[] iArr = this.matrix;
        return iArr != null && iArr[1] == -1 && iArr[3] == 1;
    }

    public boolean isOrientation90() {
        int[] iArr = this.matrix;
        return iArr != null && iArr[1] == 1 && iArr[3] == -1;
    }

    @Override // org.jcodec.containers.mp4.boxes.FullBox, org.jcodec.containers.mp4.boxes.Box
    public void parse(ByteBuffer byteBuffer) {
        super.parse(byteBuffer);
        if (this.version == 0) {
            this.created = i.a(byteBuffer.getInt());
            this.modified = i.a(byteBuffer.getInt());
        } else {
            this.created = i.a((int) byteBuffer.getLong());
            this.modified = i.a((int) byteBuffer.getLong());
        }
        this.trackId = byteBuffer.getInt();
        byteBuffer.getInt();
        if (this.version == 0) {
            this.duration = byteBuffer.getInt();
        } else {
            this.duration = byteBuffer.getLong();
        }
        byteBuffer.getInt();
        byteBuffer.getInt();
        this.layer = byteBuffer.getShort();
        this.altGroup = byteBuffer.getShort();
        this.volume = readVolume(byteBuffer);
        byteBuffer.getShort();
        readMatrix(byteBuffer);
        this.width = byteBuffer.getInt() / 65536.0f;
        this.height = byteBuffer.getInt() / 65536.0f;
    }

    public void setDuration(long j10) {
        this.duration = j10;
    }

    public void setHeight(float f10) {
        this.height = f10;
    }

    public void setNo(int i10) {
        this.trackId = i10;
    }

    public void setWidth(float f10) {
        this.width = f10;
    }
}
