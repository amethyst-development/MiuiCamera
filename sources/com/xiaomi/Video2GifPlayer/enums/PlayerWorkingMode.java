package com.xiaomi.Video2GifPlayer.enums;

/* JADX INFO: loaded from: classes4.dex */
public enum PlayerWorkingMode {
    PlayerWorkingLipSyncMode(0),
    PlayerWorkingLowVideoDelayMode(1),
    PlayerWorkingVideoSmoothMode(2),
    PlayerWorkingDisableAudioDeviceMode(3),
    PlayerWorkingEditPreViewMode(4);

    private int nCode;

    PlayerWorkingMode(int i10) {
        this.nCode = i10;
    }

    public static PlayerWorkingMode int2enum(int i10) {
        PlayerWorkingMode playerWorkingMode = PlayerWorkingLipSyncMode;
        for (PlayerWorkingMode playerWorkingMode2 : values()) {
            if (playerWorkingMode2.ordinal() == i10) {
                playerWorkingMode = playerWorkingMode2;
            }
        }
        return playerWorkingMode;
    }

    @Override // java.lang.Enum
    public String toString() {
        return String.valueOf(this.nCode);
    }
}
