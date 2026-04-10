package org.jcodec.containers.mp4.boxes;

import java.nio.ByteBuffer;
import oj.i;

/* JADX INFO: loaded from: classes7.dex */
public class MovieHeaderBox extends FullBox {
    private long created;
    private long duration;
    private int[] matrix;
    private long modified;
    private int nextTrackId;
    private float rate;
    private int timescale;
    private float volume;

    public MovieHeaderBox(b bVar) {
        super(bVar);
    }

    public static MovieHeaderBox createMovieHeaderBox(int i10, long j10, float f10, float f11, long j11, long j12, int[] iArr, int i11) {
        MovieHeaderBox movieHeaderBox = new MovieHeaderBox(new b(fourcc()));
        movieHeaderBox.timescale = i10;
        movieHeaderBox.duration = j10;
        movieHeaderBox.rate = f10;
        movieHeaderBox.volume = f11;
        movieHeaderBox.created = j11;
        movieHeaderBox.modified = j12;
        movieHeaderBox.matrix = iArr;
        movieHeaderBox.nextTrackId = i11;
        return movieHeaderBox;
    }

    public static String fourcc() {
        return "mvhd";
    }

    private int[] readMatrix(ByteBuffer byteBuffer) {
        int[] iArr = new int[9];
        for (int i10 = 0; i10 < 9; i10++) {
            iArr[i10] = byteBuffer.getInt();
        }
        return iArr;
    }

    private float readRate(ByteBuffer byteBuffer) {
        return byteBuffer.getInt() / 65536.0f;
    }

    private float readVolume(ByteBuffer byteBuffer) {
        return byteBuffer.getShort() / 256.0f;
    }

    private void writeFixed1616(ByteBuffer byteBuffer, float f10) {
        byteBuffer.putInt((int) (((double) f10) * 65536.0d));
    }

    private void writeFixed88(ByteBuffer byteBuffer, float f10) {
        byteBuffer.putShort((short) (((double) f10) * 256.0d));
    }

    private void writeMatrix(ByteBuffer byteBuffer) {
        for (int i10 = 0; i10 < Math.min(9, this.matrix.length); i10++) {
            byteBuffer.putInt(this.matrix[i10]);
        }
        for (int iMin = Math.min(9, this.matrix.length); iMin < 9; iMin++) {
            byteBuffer.putInt(0);
        }
    }

    @Override // org.jcodec.containers.mp4.boxes.FullBox, org.jcodec.containers.mp4.boxes.Box
    public void doWrite(ByteBuffer byteBuffer) {
        super.doWrite(byteBuffer);
        byteBuffer.putInt(i.b(this.created));
        byteBuffer.putInt(i.b(this.modified));
        byteBuffer.putInt(this.timescale);
        byteBuffer.putInt((int) this.duration);
        writeFixed1616(byteBuffer, this.rate);
        writeFixed88(byteBuffer, this.volume);
        byteBuffer.put(new byte[10]);
        writeMatrix(byteBuffer);
        byteBuffer.put(new byte[24]);
        byteBuffer.putInt(this.nextTrackId);
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public int estimateSize() {
        return 144;
    }

    public long getCreated() {
        return this.created;
    }

    public long getDuration() {
        return this.duration;
    }

    public int[] getMatrix() {
        return this.matrix;
    }

    public long getModified() {
        return this.modified;
    }

    public int getNextTrackId() {
        return this.nextTrackId;
    }

    public float getRate() {
        return this.rate;
    }

    public int getTimescale() {
        return this.timescale;
    }

    public float getVolume() {
        return this.volume;
    }

    @Override // org.jcodec.containers.mp4.boxes.FullBox, org.jcodec.containers.mp4.boxes.Box
    public void parse(ByteBuffer byteBuffer) {
        super.parse(byteBuffer);
        byte b = this.version;
        if (b == 0) {
            this.created = i.a(byteBuffer.getInt());
            this.modified = i.a(byteBuffer.getInt());
            this.timescale = byteBuffer.getInt();
            this.duration = byteBuffer.getInt();
        } else {
            if (b != 1) {
                throw new RuntimeException("Unsupported version");
            }
            this.created = i.a((int) byteBuffer.getLong());
            this.modified = i.a((int) byteBuffer.getLong());
            this.timescale = byteBuffer.getInt();
            this.duration = byteBuffer.getLong();
        }
        this.rate = readRate(byteBuffer);
        this.volume = readVolume(byteBuffer);
        mj.b.g(byteBuffer, 10);
        this.matrix = readMatrix(byteBuffer);
        mj.b.g(byteBuffer, 24);
        this.nextTrackId = byteBuffer.getInt();
    }

    public void setDuration(long j10) {
        this.duration = j10;
    }

    public void setNextTrackId(int i10) {
        this.nextTrackId = i10;
    }

    public void setTimescale(int i10) {
        this.timescale = i10;
    }
}
