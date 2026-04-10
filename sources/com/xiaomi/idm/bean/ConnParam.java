package com.xiaomi.idm.bean;

import A.N;
import android.util.Base64;
import com.google.protobuf.ByteString;
import com.google.protobuf.InvalidProtocolBufferException;
import com.xiaomi.idm.api.proto.IDMServiceProto;
import com.xiaomi.idm.util.LogUtil;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class ConnParam {
    public static final int BLE_GATT = 16;
    public static final int BT_GATT = 8;
    public static final int BT_RFCOMM = 4;
    public static final int COAP = 32;
    public static final int CONNTYPE_WIFI_P2P_GC = 1;
    public static final int CONNTYPE_WIFI_P2P_GO = 0;
    public static final int CONNTYPE_WIFI_SOFTAP = 2;
    public static final int CONNTYPE_WIFI_STATION = 3;
    public static final int IDB = 128;
    public static final int NFC = 64;
    private static final String TAG = "ConnParam";
    public static final int WLAN_GC_SOFTAP = 1024;
    public static final int WLAN_P2P = 256;
    public static final int WLAN_SOFTAP = 512;
    private ConnConfig config;
    private int connLevel;
    private int connType;
    private int errCode;
    private String errMsg;
    private String idHash;
    private LinkRole linkRole;
    private byte[] privateData;
    private int rpcChannel;

    public enum LinkRole {
        MC_LINK_ROLE_NONE(0),
        MC_LINK_ROLE_INITIATOR(1),
        MC_LINK_ROLE_RESPONDER(2);

        public int value;

        LinkRole(int i10) {
            this.value = i10;
        }

        public static LinkRole fromValue(int i10) {
            for (LinkRole linkRole : values()) {
                if (linkRole.value == i10) {
                    return linkRole;
                }
            }
            return MC_LINK_ROLE_NONE;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ConnParam buildFromProto(byte[] bArr) {
        IDMServiceProto.ConnParam from = null;
        if (bArr == null) {
            return null;
        }
        try {
            from = IDMServiceProto.ConnParam.parseFrom(bArr);
        } catch (InvalidProtocolBufferException e) {
            LogUtil.e(TAG, e.getMessage(), e);
        }
        return buildFromProto(from);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ConnParam buildFromQRCodeProto(String str) {
        IDMServiceProto.ConnectionQRCode from = null;
        if (str == null || str.isEmpty()) {
            return null;
        }
        try {
            from = IDMServiceProto.ConnectionQRCode.parseFrom(Base64.decode(str, 0));
        } catch (InvalidProtocolBufferException | IllegalArgumentException e) {
            LogUtil.d(TAG, "QR Code: ".concat(str), new Object[0]);
            LogUtil.e(TAG, e.getMessage(), e);
        }
        return buildFromQRCodeProto(from);
    }

    public ConnConfig getConfig() {
        return this.config;
    }

    public int getConnLevel() {
        return this.connLevel;
    }

    public int getConnType() {
        return this.connType;
    }

    public int getErrCode() {
        return this.errCode;
    }

    public String getErrMsg() {
        return this.errMsg;
    }

    public String getIdHash() {
        return this.idHash;
    }

    public LinkRole getLinkRole() {
        return this.linkRole;
    }

    public byte[] getPrivateData() {
        return this.privateData;
    }

    public int getRpcChannel() {
        return this.rpcChannel;
    }

    public void setConfig(ConnConfig connConfig) {
        this.config = connConfig;
    }

    public void setConnLevel(int i10) {
        this.connLevel = i10;
    }

    public void setConnType(int i10) {
        this.connType = i10;
    }

    public void setIdHash(String str) {
        this.idHash = str;
    }

    public void setLinkRole(LinkRole linkRole) {
        this.linkRole = linkRole;
    }

    public void setPrivateData(byte[] bArr) {
        this.privateData = bArr;
    }

    public void setRpcChannel(int i10) {
        this.rpcChannel = i10;
    }

    public IDMServiceProto.ConnParam toProto() {
        IDMServiceProto.ConnParam.Builder builderNewBuilder = IDMServiceProto.ConnParam.newBuilder();
        int i10 = this.connType;
        if (i10 == 0) {
            builderNewBuilder.setConnType(IDMServiceProto.ConnParam.ConnType.WIFI_P2P_GO);
        } else if (i10 == 1) {
            builderNewBuilder.setConnType(IDMServiceProto.ConnParam.ConnType.WIFI_P2P_GC);
        } else if (i10 == 2) {
            builderNewBuilder.setConnType(IDMServiceProto.ConnParam.ConnType.WIFI_SOFTAP);
        } else if (i10 == 3) {
            builderNewBuilder.setConnType(IDMServiceProto.ConnParam.ConnType.WIFI_STATION);
        } else if (i10 == 4) {
            builderNewBuilder.setConnType(IDMServiceProto.ConnParam.ConnType.BT_RFCOMM);
        } else if (i10 == 8) {
            builderNewBuilder.setConnType(IDMServiceProto.ConnParam.ConnType.BT_GATT);
        } else if (i10 == 16) {
            builderNewBuilder.setConnType(IDMServiceProto.ConnParam.ConnType.BLE_GATT);
        } else if (i10 == 256) {
            builderNewBuilder.setConnType(IDMServiceProto.ConnParam.ConnType.WLAN_P2P);
        } else if (i10 == 512) {
            builderNewBuilder.setConnType(IDMServiceProto.ConnParam.ConnType.WLAN_SOFTAP);
        } else if (i10 != 1024) {
            builderNewBuilder.setConnType(IDMServiceProto.ConnParam.ConnType.UNKNOWN);
            LogUtil.e(TAG, "ConnType is unKnown", new Object[0]);
        } else {
            builderNewBuilder.setConnType(IDMServiceProto.ConnParam.ConnType.WLAN_GC_SOFTAP);
        }
        ConnConfig connConfig = this.config;
        if (connConfig != null) {
            builderNewBuilder.setConfig(connConfig.toProto().toByteString());
        }
        byte[] bArr = this.privateData;
        if (bArr != null) {
            builderNewBuilder.setPrivateData(ByteString.copyFrom(bArr));
        }
        builderNewBuilder.setErrCode(this.errCode);
        String str = this.idHash;
        if (str != null) {
            builderNewBuilder.setIdHash(str);
        }
        String str2 = this.errMsg;
        if (str2 != null) {
            builderNewBuilder.setErrMsg(str2);
        }
        builderNewBuilder.setConnLevel(this.connLevel);
        LinkRole linkRole = this.linkRole;
        if (linkRole != null) {
            builderNewBuilder.setLinkRole(linkRole.value);
        }
        builderNewBuilder.setRpcChannel(this.rpcChannel);
        return builderNewBuilder.build();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ConnParam{connType = ");
        sb2.append(this.connType);
        sb2.append(", errCode = ");
        sb2.append(this.errCode);
        sb2.append(", errMsg = '");
        sb2.append(this.errMsg);
        sb2.append("', idHash = '");
        sb2.append(this.idHash);
        sb2.append("', connLevel = '");
        sb2.append(this.connLevel);
        sb2.append("', config = '");
        sb2.append(this.config);
        sb2.append("', privateData = '");
        sb2.append(Arrays.toString(this.privateData));
        sb2.append("', linkRole='");
        sb2.append(this.linkRole);
        sb2.append("', rpcChannel='");
        return N.h(sb2, this.rpcChannel, '}');
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ConnParam buildFromProto(IDMServiceProto.ConnParam connParam) {
        if (connParam == null) {
            return null;
        }
        ConnParam connParam2 = new ConnParam();
        connParam2.connType = connParam.getConnTypeValue();
        connParam2.errCode = connParam.getErrCode();
        connParam2.errMsg = connParam.getErrMsg();
        connParam2.idHash = connParam.getIdHash();
        connParam2.connLevel = connParam.getConnLevel();
        connParam2.privateData = connParam.getPrivateData().toByteArray();
        connParam2.linkRole = LinkRole.fromValue(connParam.getLinkRole());
        connParam2.rpcChannel = connParam.getRpcChannel();
        int connTypeValue = connParam.getConnTypeValue();
        if (connTypeValue == 0 || connTypeValue == 1 || connTypeValue == 2 || connTypeValue == 3) {
            connParam2.config = WifiConfig.buildFromProto(connParam.getConfig().toByteArray());
        } else if (connTypeValue != 4 && connTypeValue != 8) {
            if (connTypeValue == 16) {
                connParam2.config = BLEConfig.buildFromProto(connParam.getConfig().toByteArray());
            } else if (connTypeValue == 256 || connTypeValue == 512 || connTypeValue == 1024) {
            }
            LogUtil.e(TAG, "Unknown ConnType = [" + connParam.getConnTypeValue() + "]", new Object[0]);
        } else {
            connParam2.config = BTConfig.buildFromProto(connParam.getConfig().toByteArray());
        }
        return connParam2;
    }

    public static ConnParam buildFromQRCodeProto(IDMServiceProto.ConnectionQRCode connectionQRCode) {
        if (connectionQRCode == null) {
            return null;
        }
        ConnParam connParam = new ConnParam();
        int i10 = 1;
        if (connectionQRCode.getConnType() != 2 && connectionQRCode.getConnType() != 0) {
            i10 = -1;
        }
        if (i10 == -1) {
            LogUtil.e(TAG, "Illegal connType!", new Object[0]);
            return null;
        }
        connParam.setConnType(i10);
        connParam.setIdHash(connectionQRCode.getIdHash());
        WifiConfig wifiConfig = new WifiConfig();
        wifiConfig.ssid = connectionQRCode.getSsid();
        wifiConfig.pwd = connectionQRCode.getPwd();
        wifiConfig.channel = connectionQRCode.getChannel();
        wifiConfig.macAddr = connectionQRCode.getMacAddr();
        connParam.setConfig(wifiConfig);
        return connParam;
    }
}
