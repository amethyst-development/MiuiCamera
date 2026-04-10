package com.xiaomi.idm.constant;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes4.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface AppCommType {
    public static final int MC_COMM_TYPE_BT = 1;
    public static final int MC_COMM_TYPE_DEFAULT = 8;
    public static final int MC_COMM_TYPE_IP = 2;
    public static final int MC_COMM_TYPE_NONE = 0;
    public static final int MC_COMM_TYPE_WIFI_P2P = 4;
    public static final int MC_COMM_TYPE_WIFI_SOFTAP = 8;
}
