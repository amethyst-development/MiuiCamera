package com.xiaomi.idm.api;

import com.xiaomi.idm.api.proto.IDMServiceProto;
import com.xiaomi.idm.bean.EndPoint;

/* JADX INFO: loaded from: classes4.dex */
public interface IIDMService {
    byte[] getAppData();

    EndPoint getEndpoint();

    IDMServiceProto.IDMService getIDMServiceProto();

    String getName();

    String getServiceId();

    String getType();
}
