package com.xiaomi.Video2GifPlayer.enums;

/* JADX INFO: loaded from: classes4.dex */
public enum PlayerSeekingMode {
    PlayerSeekingNormalMode(0),
    PlayerSeekingFastMode(1),
    PlayerSeekingPreciseMode(2);

    private int nCode;

    PlayerSeekingMode(int i10) {
        this.nCode = i10;
    }

    public static PlayerSeekingMode int2enum(int i10) {
        PlayerSeekingMode playerSeekingMode = PlayerSeekingNormalMode;
        for (PlayerSeekingMode playerSeekingMode2 : values()) {
            if (playerSeekingMode2.ordinal() == i10) {
                playerSeekingMode = playerSeekingMode2;
            }
        }
        return playerSeekingMode;
    }

    @Override // java.lang.Enum
    public String toString() {
        return String.valueOf(this.nCode);
    }
}
