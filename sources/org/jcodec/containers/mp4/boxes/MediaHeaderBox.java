package org.jcodec.containers.mp4.boxes;

import java.nio.ByteBuffer;
import oj.i;

/* JADX INFO: loaded from: classes7.dex */
public class MediaHeaderBox extends FullBox {
    private long created;
    private long duration;
    private int language;
    private long modified;
    private int quality;
    private int timescale;

    public MediaHeaderBox(b bVar) {
        super(bVar);
    }

    public static MediaHeaderBox createMediaHeaderBox(int i10, long j10, int i11, long j11, long j12, int i12) {
        MediaHeaderBox mediaHeaderBox = new MediaHeaderBox(new b(fourcc()));
        mediaHeaderBox.timescale = i10;
        mediaHeaderBox.duration = j10;
        mediaHeaderBox.language = i11;
        mediaHeaderBox.created = j11;
        mediaHeaderBox.modified = j12;
        mediaHeaderBox.quality = i12;
        return mediaHeaderBox;
    }

    public static String fourcc() {
        return "mdhd";
    }

    @Override // org.jcodec.containers.mp4.boxes.FullBox, org.jcodec.containers.mp4.boxes.Box
    public void doWrite(ByteBuffer byteBuffer) {
        super.doWrite(byteBuffer);
        byteBuffer.putInt(i.b(this.created));
        byteBuffer.putInt(i.b(this.modified));
        byteBuffer.putInt(this.timescale);
        byteBuffer.putInt((int) this.duration);
        byteBuffer.putShort((short) this.language);
        byteBuffer.putShort((short) this.quality);
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public int estimateSize() {
        return 32;
    }

    public long getCreated() {
        return this.created;
    }

    public long getDuration() {
        return this.duration;
    }

    public int getLanguage() {
        return this.language;
    }

    public long getModified() {
        return this.modified;
    }

    public int getQuality() {
        return this.quality;
    }

    public int getTimescale() {
        return this.timescale;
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
            return;
        }
        if (b != 1) {
            throw new RuntimeException("Unsupported version");
        }
        this.created = i.a((int) byteBuffer.getLong());
        this.modified = i.a((int) byteBuffer.getLong());
        this.timescale = byteBuffer.getInt();
        this.duration = byteBuffer.getLong();
    }

    public void setDuration(long j10) {
        this.duration = j10;
    }

    public void setTimescale(int i10) {
        this.timescale = i10;
    }
}
