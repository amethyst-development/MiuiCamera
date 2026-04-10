package com.xiaomi.Video2GifPlayer.enums;

/* JADX INFO: loaded from: classes4.dex */
public enum AVErrorState {
    AVErrorStreamNotFound(0),
    AVErrorDecoderNotFound(1),
    AVErrorHttpBadRequest(2),
    AVErrorHttpUnauthorized(3),
    AVErrorHttpForbidden(4),
    AVErrorHttpNotFound(5),
    AVErrorTimedOut(6),
    AVErrorNoEntrance(7),
    AVErrorNoMemory(8),
    AVErrorIO(9),
    AVErrorAccess(10),
    AVErrorOther(11);

    private int nCode;

    AVErrorState(int i10) {
        this.nCode = i10;
    }

    public static AVErrorState int2enum(int i10) {
        AVErrorState aVErrorState = AVErrorStreamNotFound;
        for (AVErrorState aVErrorState2 : values()) {
            if (aVErrorState2.ordinal() == i10) {
                aVErrorState = aVErrorState2;
            }
        }
        return aVErrorState;
    }

    public int getCode() {
        return this.nCode;
    }

    @Override // java.lang.Enum
    public String toString() {
        return String.valueOf(this.nCode);
    }
}
