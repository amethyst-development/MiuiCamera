package com.xiaomi.idm.bean;

import com.google.protobuf.InvalidProtocolBufferException;
import com.xiaomi.idm.api.proto.IDMServiceProto;
import com.xiaomi.idm.util.LogUtil;

/* JADX INFO: loaded from: classes4.dex */
public class BTConfig extends ConnConfig<IDMServiceProto.BTConfig> {
    private static final String TAG = "BTConfig";
    private int rssi;
    private String staticBTAddress;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static BTConfig buildFromProto(byte[] bArr) {
        IDMServiceProto.BTConfig from = null;
        if (bArr == null) {
            return null;
        }
        try {
            from = IDMServiceProto.BTConfig.parseFrom(bArr);
        } catch (InvalidProtocolBufferException e) {
            LogUtil.e(TAG, e.getMessage(), e);
        }
        return buildFromProto(from);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: toProto()Lcom/google/protobuf/GeneratedMessageLite; */
    @Override // com.xiaomi.idm.bean.ConnConfig
    public IDMServiceProto.BTConfig toProto() {
        IDMServiceProto.BTConfig.Builder builderNewBuilder = IDMServiceProto.BTConfig.newBuilder();
        builderNewBuilder.setRssi(this.rssi);
        String str = this.staticBTAddress;
        if (str != null) {
            builderNewBuilder.setStaticBTAddress(str);
        }
        return builderNewBuilder.build();
    }

    public static BTConfig buildFromProto(IDMServiceProto.BTConfig bTConfig) {
        if (bTConfig == null) {
            return null;
        }
        BTConfig bTConfig2 = new BTConfig();
        bTConfig2.staticBTAddress = bTConfig.getStaticBTAddress();
        bTConfig2.rssi = bTConfig.getRssi();
        return bTConfig2;
    }
}
