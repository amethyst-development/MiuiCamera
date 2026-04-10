package com.xiaomi.idm.constant;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes4.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface AppConnLevel {
    public static final int CONN_LEVEL_ADVANCED = 2;
    public static final int CONN_LEVEL_ADVANCED_DIRECT = 3;
    public static final int CONN_LEVEL_AUTO = 0;
    public static final int CONN_LEVEL_BASIC = 1;
}
