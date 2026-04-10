package com.xiaomi.inceptionmediaprocess;

/* JADX INFO: loaded from: classes4.dex */
public enum RecordingStatus {
    RecordingStopped(0),
    RecordingPlaying(1),
    RecordingPaused(2);

    private int nCode;

    RecordingStatus(int i10) {
        this.nCode = i10;
    }

    public static RecordingStatus int2enum(int i10) {
        RecordingStatus recordingStatus = RecordingStopped;
        for (RecordingStatus recordingStatus2 : values()) {
            if (recordingStatus2.ordinal() == i10) {
                recordingStatus = recordingStatus2;
            }
        }
        return recordingStatus;
    }

    @Override // java.lang.Enum
    public String toString() {
        return String.valueOf(this.nCode);
    }
}
