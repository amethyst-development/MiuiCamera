package com.xiaomi.inceptionmediaprocess;

/* JADX INFO: loaded from: classes4.dex */
public enum PreViewStatus {
    PreViewStopped(0),
    PreViewPlaying(1),
    PreViewPaused(2);

    private int nCode;

    PreViewStatus(int i10) {
        this.nCode = i10;
    }

    public static PreViewStatus int2enum(int i10) {
        PreViewStatus preViewStatus = PreViewStopped;
        for (PreViewStatus preViewStatus2 : values()) {
            if (preViewStatus2.ordinal() == i10) {
                preViewStatus = preViewStatus2;
            }
        }
        return preViewStatus;
    }

    @Override // java.lang.Enum
    public String toString() {
        return String.valueOf(this.nCode);
    }
}
