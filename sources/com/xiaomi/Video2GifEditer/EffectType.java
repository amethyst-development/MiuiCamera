package com.xiaomi.Video2GifEditer;

/* JADX INFO: loaded from: classes4.dex */
public enum EffectType {
    BasicTransitionFilter2(0),
    ExtractCoverFilter(1),
    PhotoFilter(2),
    PngTransformFilter(3),
    ReverseFilter(4),
    RotateFilter(5),
    ScaleFilter(6),
    SetptsExtFilter(7),
    TrimFilter(8),
    TransitionFilter(9),
    TransitionOverlappFilter(10),
    TransitionEraseFilter(11),
    TransitionRotateFilter(12),
    TransitionZoomFilter(13),
    AF_Mp3MixFilter(14),
    AF_SpeedFilter(15),
    AudioMixerFilter(16),
    BasicImageFilter(17),
    CropFilter(18),
    ShakeFilter(19),
    VideoSegmentFilter(20),
    SubtitleFilter(21),
    CCropFilter(22),
    VoiceChangeFilter(23);

    private int nCode;

    EffectType(int i10) {
        this.nCode = i10;
    }

    public static EffectType int2enum(int i10) {
        EffectType effectType = BasicTransitionFilter2;
        for (EffectType effectType2 : values()) {
            if (effectType2.ordinal() == i10) {
                effectType = effectType2;
            }
        }
        return effectType;
    }

    @Override // java.lang.Enum
    public String toString() {
        return String.valueOf(this.nCode);
    }
}
