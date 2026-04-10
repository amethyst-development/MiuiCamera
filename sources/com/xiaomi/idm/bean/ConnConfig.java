package com.xiaomi.idm.bean;

import com.google.protobuf.GeneratedMessageLite;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ConnConfig<T extends GeneratedMessageLite> {
    public static final String TAG = "ConnConfig";

    public abstract T toProto();
}
