package com.xiaomi.idm.constant;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes4.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface ServiceSecurityType {
    public static final int ACCOUNT = 1;
    public static final int NONE = 0;
    public static final int OFFLINE_ACCOUNT = 2;
}
