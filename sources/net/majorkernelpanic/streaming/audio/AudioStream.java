package net.majorkernelpanic.streaming.audio;

import net.majorkernelpanic.streaming.MediaStream;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AudioStream extends MediaStream {
    protected int mAudioEncoder;
    protected int mOutputFormat;
    protected AudioQuality mQuality;
    protected AudioQuality mRequestedQuality;

    public AudioStream() {
        AudioQuality audioQualityCopyOf = AudioQuality.copyOf(AudioQuality.DEFAULT_AUDIO_QUALITY);
        this.mRequestedQuality = audioQualityCopyOf;
        this.mQuality = AudioQuality.copyOf(audioQualityCopyOf);
    }

    public AudioQuality getAudioQuality() {
        return this.mQuality;
    }

    public void setAudioEncoder(int i10) {
        this.mAudioEncoder = i10;
    }

    public void setAudioQuality(AudioQuality audioQuality) {
        this.mRequestedQuality = audioQuality;
    }

    public void setOutputFormat(int i10) {
        this.mOutputFormat = i10;
    }
}
