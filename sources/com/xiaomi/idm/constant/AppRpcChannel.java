package com.xiaomi.idm.constant;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes4.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface AppRpcChannel {
    public static final int RPC_CHANNEL_TYPE_COAP = 3;
    public static final int RPC_CHANNEL_TYPE_MPP = 2;
    public static final int RPC_CHANNEL_TYPE_NONE = 0;
    public static final int RPC_CHANNEL_TYPE_TCP = 1;
}
