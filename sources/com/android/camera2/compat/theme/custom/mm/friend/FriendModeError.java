package com.android.camera2.compat.theme.custom.mm.friend;

/* JADX INFO: loaded from: classes2.dex */
public class FriendModeError extends Exception {
    public static final int TYPE_IDM_ERROR = 1;
    public static final int TYPE_TCP_SERVER_ERROR = 2;
    private final int errorType;

    public FriendModeError(int i10, String str) {
        super(str);
        this.errorType = i10;
    }

    public int getErrorType() {
        return this.errorType;
    }
}
