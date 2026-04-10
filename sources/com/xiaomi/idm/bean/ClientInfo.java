package com.xiaomi.idm.bean;

import A.W;

/* JADX INFO: loaded from: classes4.dex */
public final class ClientInfo {
    private final String clientId;

    public ClientInfo(String str) {
        this.clientId = str;
    }

    public String getClientId() {
        return this.clientId;
    }

    public String toString() {
        return W.h(new StringBuilder("ClientInfo{clientId='"), this.clientId, "'}");
    }
}
