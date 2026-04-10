package com.xiaomi.idm.api;

import com.xiaomi.idm.constant.ResponseCode;

/* JADX INFO: loaded from: classes4.dex */
public interface IDMProcessCallback {
    void onProcessConnected();

    void onProcessConnectionError(ResponseCode.MiConnectCode miConnectCode);

    void onProcessDisconnected();
}
