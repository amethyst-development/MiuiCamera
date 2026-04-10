package com.xiaomi.Video2GifPlayer.enums;

/* JADX INFO: loaded from: classes4.dex */
public enum PlayerCacheType {
    PlayerCacheNo(0),
    PlayerCacheFile(1),
    PlayerCacheMemory(2),
    PlayerCacheAll(3);

    private int nCode;

    PlayerCacheType(int i10) {
        this.nCode = i10;
    }

    public static PlayerCacheType int2enum(int i10) {
        PlayerCacheType playerCacheType = PlayerCacheNo;
        for (PlayerCacheType playerCacheType2 : values()) {
            if (playerCacheType2.ordinal() == i10) {
                playerCacheType = playerCacheType2;
            }
        }
        return playerCacheType;
    }

    @Override // java.lang.Enum
    public String toString() {
        return String.valueOf(this.nCode);
    }
}
