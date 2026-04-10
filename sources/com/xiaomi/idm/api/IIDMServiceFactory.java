package com.xiaomi.idm.api;

import com.xiaomi.idm.api.proto.IDMServiceProto;

/* JADX INFO: loaded from: classes4.dex */
public interface IIDMServiceFactory {
    IDMService createIdmService(IDMClient iDMClient, IDMServiceProto.IDMService iDMService);
}
