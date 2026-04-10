package com.xiaomi.inceptionplayer.enums;

/* JADX INFO: loaded from: classes4.dex */
public enum PlayerScalingMode {
    PlayerScalingModeNone(0),
    PlayerScalingModeAspectFit(1),
    PlayerScalingModeAspectFill(2),
    PlayerScalingModeFill(3);

    private int nCode;

    PlayerScalingMode(int i10) {
        this.nCode = i10;
    }

    public static PlayerScalingMode int2enum(int i10) {
        PlayerScalingMode playerScalingMode = PlayerScalingModeNone;
        for (PlayerScalingMode playerScalingMode2 : values()) {
            if (playerScalingMode2.ordinal() == i10) {
                playerScalingMode = playerScalingMode2;
            }
        }
        return playerScalingMode;
    }

    @Override // java.lang.Enum
    public String toString() {
        return String.valueOf(this.nCode);
    }
}
