package net.majorkernelpanic.streaming.video;

import A3.H2;
import com.google.android.exoplayer2.util.MimeTypes;

/* JADX INFO: loaded from: classes7.dex */
public class VideoQuality {
    public static final VideoQuality DEFAULT_VIDEO_QUALITY = new VideoQuality(1, 176, 144, 20, 500000);
    public int bitRate;
    public int encoder;
    public int frameRate;
    public int resX;
    public int resY;

    public VideoQuality(int i10, int i11, int i12, int i13, int i14) {
        this.encoder = i10;
        this.frameRate = i13;
        this.bitRate = i14;
        this.resX = i11;
        this.resY = i12;
    }

    public static VideoQuality copyOf(VideoQuality videoQuality) {
        return new VideoQuality(videoQuality.encoder, videoQuality.resX, videoQuality.resY, videoQuality.frameRate, videoQuality.bitRate);
    }

    public static VideoQuality parseQuality(String str, String str2) {
        VideoQuality videoQualityCopyOf = copyOf(DEFAULT_VIDEO_QUALITY);
        if (str != null) {
            if (!str.equals(MimeTypes.VIDEO_H264) && str.equals(MimeTypes.VIDEO_H265)) {
                videoQualityCopyOf.encoder = 2;
            } else {
                videoQualityCopyOf.encoder = 1;
            }
        }
        if (str2 != null) {
            String[] strArrSplit = str2.split("-");
            try {
                videoQualityCopyOf.bitRate = Integer.parseInt(strArrSplit[0]) * 1000;
                videoQualityCopyOf.frameRate = Integer.parseInt(strArrSplit[1]);
                videoQualityCopyOf.resX = Integer.parseInt(strArrSplit[2]);
                videoQualityCopyOf.resY = Integer.parseInt(strArrSplit[3]);
            } catch (IndexOutOfBoundsException unused) {
            }
        }
        return videoQualityCopyOf;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof VideoQuality)) {
            return false;
        }
        VideoQuality videoQuality = (VideoQuality) obj;
        return videoQuality.encoder == this.encoder && videoQuality.resX == this.resX && videoQuality.resY == this.resY && videoQuality.frameRate == this.frameRate && videoQuality.bitRate == this.bitRate;
    }

    public String toString() {
        int i10 = this.encoder;
        StringBuilder sbI = H2.i(i10 == 1 ? "H.264" : i10 == 2 ? "H.265" : "UNKNOWN", ": (");
        sbI.append(this.resX);
        sbI.append("x");
        sbI.append(this.resY);
        sbI.append(" px, ");
        sbI.append(this.frameRate);
        sbI.append(" fps, ");
        sbI.append(this.bitRate / 1000);
        sbI.append(" kbps)");
        return sbI.toString();
    }
}
