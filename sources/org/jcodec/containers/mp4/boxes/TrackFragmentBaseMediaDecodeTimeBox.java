package org.jcodec.containers.mp4.boxes;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class TrackFragmentBaseMediaDecodeTimeBox extends FullBox {
    private long baseMediaDecodeTime;

    public static class a {
    }

    public TrackFragmentBaseMediaDecodeTimeBox(b bVar) {
        super(bVar);
    }

    public static a copy(TrackFragmentBaseMediaDecodeTimeBox trackFragmentBaseMediaDecodeTimeBox) {
        a aVar = new a();
        TrackFragmentBaseMediaDecodeTimeBox trackFragmentBaseMediaDecodeTimeBoxCreateTrackFragmentBaseMediaDecodeTimeBox = createTrackFragmentBaseMediaDecodeTimeBox(trackFragmentBaseMediaDecodeTimeBox.baseMediaDecodeTime);
        trackFragmentBaseMediaDecodeTimeBoxCreateTrackFragmentBaseMediaDecodeTimeBox.version = trackFragmentBaseMediaDecodeTimeBox.version;
        trackFragmentBaseMediaDecodeTimeBoxCreateTrackFragmentBaseMediaDecodeTimeBox.flags = trackFragmentBaseMediaDecodeTimeBox.flags;
        return aVar;
    }

    public static TrackFragmentBaseMediaDecodeTimeBox createTrackFragmentBaseMediaDecodeTimeBox(long j10) {
        TrackFragmentBaseMediaDecodeTimeBox trackFragmentBaseMediaDecodeTimeBox = new TrackFragmentBaseMediaDecodeTimeBox(new b(fourcc()));
        trackFragmentBaseMediaDecodeTimeBox.baseMediaDecodeTime = j10;
        if (j10 > 2147483647L) {
            trackFragmentBaseMediaDecodeTimeBox.version = (byte) 1;
        }
        return trackFragmentBaseMediaDecodeTimeBox;
    }

    public static String fourcc() {
        return "tfdt";
    }

    @Override // org.jcodec.containers.mp4.boxes.FullBox, org.jcodec.containers.mp4.boxes.Box
    public void doWrite(ByteBuffer byteBuffer) {
        super.doWrite(byteBuffer);
        byte b = this.version;
        if (b == 0) {
            byteBuffer.putInt((int) this.baseMediaDecodeTime);
        } else {
            if (b != 1) {
                throw new RuntimeException("Unsupported tfdt version");
            }
            byteBuffer.putLong(this.baseMediaDecodeTime);
        }
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public int estimateSize() {
        return 20;
    }

    public long getBaseMediaDecodeTime() {
        return this.baseMediaDecodeTime;
    }

    @Override // org.jcodec.containers.mp4.boxes.FullBox, org.jcodec.containers.mp4.boxes.Box
    public void parse(ByteBuffer byteBuffer) {
        super.parse(byteBuffer);
        byte b = this.version;
        if (b == 0) {
            this.baseMediaDecodeTime = byteBuffer.getInt();
        } else {
            if (b != 1) {
                throw new RuntimeException("Unsupported tfdt version");
            }
            this.baseMediaDecodeTime = byteBuffer.getLong();
        }
    }

    public void setBaseMediaDecodeTime(long j10) {
        this.baseMediaDecodeTime = j10;
    }
}
