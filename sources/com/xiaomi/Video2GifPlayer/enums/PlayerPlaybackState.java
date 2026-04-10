package com.xiaomi.Video2GifPlayer.enums;

/* JADX INFO: loaded from: classes4.dex */
public enum PlayerPlaybackState {
    PlayerPlaybackStateIdle(0),
    PlayerPlaybackStatePlaying(1),
    PlayerPlaybackStatePaused(2),
    PlayerPlaybackStateResumed(3),
    PlayerPlaybackStateStarted(4),
    PlayerPlaybackStateStoped(5),
    PlayerPlaybackStateBuffering(6),
    PlayerPlaybackStateEnded(7);

    private int nCode;

    PlayerPlaybackState(int i10) {
        this.nCode = i10;
    }

    public static PlayerPlaybackState int2enum(int i10) {
        PlayerPlaybackState playerPlaybackState = PlayerPlaybackStateIdle;
        for (PlayerPlaybackState playerPlaybackState2 : values()) {
            if (playerPlaybackState2.ordinal() == i10) {
                playerPlaybackState = playerPlaybackState2;
            }
        }
        return playerPlaybackState;
    }

    @Override // java.lang.Enum
    public String toString() {
        return String.valueOf(this.nCode);
    }
}
