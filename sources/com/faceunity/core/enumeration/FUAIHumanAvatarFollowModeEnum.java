package com.faceunity.core.enumeration;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/faceunity/core/enumeration/FUAIHumanAvatarFollowModeEnum;", "", "mode", "", "(Ljava/lang/String;II)V", "getMode", "()I", "FUAIHUMAN_FOLLOW_MODE_FIX", "FUAIHUMAN_FOLLOW_MODE_ALIGN", "FUAIHUMAN_FOLLOW_MODE_STAGE", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public enum FUAIHumanAvatarFollowModeEnum {
    FUAIHUMAN_FOLLOW_MODE_FIX(0),
    FUAIHUMAN_FOLLOW_MODE_ALIGN(1),
    FUAIHUMAN_FOLLOW_MODE_STAGE(2);

    private final int mode;

    FUAIHumanAvatarFollowModeEnum(int i10) {
        this.mode = i10;
    }

    public final int getMode() {
        return this.mode;
    }
}
