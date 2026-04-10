package com.faceunity.core.entity;

import com.android.camera.data.data.c;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/faceunity/core/entity/FULogicNodeEnum;", "", "nodeName", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getNodeName", "()Ljava/lang/String;", c.VALUE_SELECT_DEFAULT, "IDLE", "TALK", "LISTEN", "HEAD_ANIMATION", "ITEM_ANIMATION", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public enum FULogicNodeEnum {
    DEFAULT("DefaultState"),
    IDLE("IdleState"),
    TALK("TalkState"),
    LISTEN("ListenState"),
    HEAD_ANIMATION("HeadAnims"),
    ITEM_ANIMATION("ItemAnims");

    private final String nodeName;

    FULogicNodeEnum(String str) {
        this.nodeName = str;
    }

    public final String getNodeName() {
        return this.nodeName;
    }
}
