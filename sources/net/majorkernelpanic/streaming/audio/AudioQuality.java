package net.majorkernelpanic.streaming.audio;

import A.C0542c0;
import A3.H2;

/* JADX INFO: loaded from: classes7.dex */
public class AudioQuality {
    public static final AudioQuality DEFAULT_AUDIO_QUALITY = new AudioQuality(1, 8000, 32000);
    public int bitRate;
    public int encoder;
    public int samplingRate;

    public AudioQuality(int i10, int i11, int i12) {
        this.encoder = i10;
        this.samplingRate = i11;
        this.bitRate = i12;
    }

    public static AudioQuality copyOf(AudioQuality audioQuality) {
        return new AudioQuality(audioQuality.encoder, audioQuality.samplingRate, audioQuality.bitRate);
    }

    public static AudioQuality parseQuality(String str, String str2) {
        AudioQuality audioQualityCopyOf = copyOf(DEFAULT_AUDIO_QUALITY);
        if (str2 != null) {
            String[] strArrSplit = str2.split("-");
            try {
                audioQualityCopyOf.bitRate = Integer.parseInt(strArrSplit[0]) * 1000;
                audioQualityCopyOf.samplingRate = Integer.parseInt(strArrSplit[1]);
            } catch (IndexOutOfBoundsException unused) {
            }
        }
        return audioQualityCopyOf;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioQuality)) {
            return false;
        }
        AudioQuality audioQuality = (AudioQuality) obj;
        return audioQuality.encoder == this.encoder && audioQuality.samplingRate == this.samplingRate && audioQuality.bitRate == this.bitRate;
    }

    public String toString() {
        StringBuilder sbI = H2.i(this.encoder == 1 ? "AAC" : "UNKNOWN", ": (samplingRate: ");
        sbI.append(this.samplingRate);
        sbI.append(" bitRate: ");
        return C0542c0.k(sbI, ")", this.bitRate);
    }
}
