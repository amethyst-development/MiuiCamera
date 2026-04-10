package com.xiaomi.idm.bean;

import A.N;
import com.google.protobuf.InvalidProtocolBufferException;
import com.xiaomi.idm.api.proto.IDMServiceProto;
import com.xiaomi.idm.util.LogUtil;

/* JADX INFO: loaded from: classes4.dex */
public class BLEConfig extends ConnConfig<IDMServiceProto.BLEConfig> {
    private static final String TAG = "BLEConfig";
    private String bleAddress;
    private int rssi;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static BLEConfig buildFromProto(byte[] bArr) {
        IDMServiceProto.BLEConfig from = null;
        if (bArr == null) {
            return null;
        }
        try {
            from = IDMServiceProto.BLEConfig.parseFrom(bArr);
        } catch (InvalidProtocolBufferException e) {
            LogUtil.e(TAG, e.getMessage(), e);
        }
        return buildFromProto(from);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("BLEConfig{bleAddress='");
        sb2.append(this.bleAddress);
        sb2.append("', rssi=");
        return N.h(sb2, this.rssi, '}');
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: toProto()Lcom/google/protobuf/GeneratedMessageLite; */
    @Override // com.xiaomi.idm.bean.ConnConfig
    public IDMServiceProto.BLEConfig toProto() {
        IDMServiceProto.BLEConfig.Builder builderNewBuilder = IDMServiceProto.BLEConfig.newBuilder();
        String str = this.bleAddress;
        if (str != null) {
            builderNewBuilder.setBleAddress(str);
        }
        builderNewBuilder.setRssi(this.rssi);
        return builderNewBuilder.build();
    }

    public static BLEConfig buildFromProto(IDMServiceProto.BLEConfig bLEConfig) {
        if (bLEConfig == null) {
            return null;
        }
        BLEConfig bLEConfig2 = new BLEConfig();
        bLEConfig2.bleAddress = bLEConfig.getBleAddress();
        bLEConfig2.rssi = bLEConfig.getRssi();
        return bLEConfig2;
    }
}
