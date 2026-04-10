package com.xiaomi.idm.bean;

import A.W;
import com.google.protobuf.InvalidProtocolBufferException;
import com.xiaomi.idm.api.proto.IDMServiceProto;
import com.xiaomi.idm.util.LogUtil;
import com.xiaomi.onetrack.util.ab;

/* JADX INFO: loaded from: classes4.dex */
public class WifiConfig extends ConnConfig<IDMServiceProto.WifiConfig> {
    private static final String TAG = "WifiConfig";
    int channel;
    String localIp;
    String macAddr;
    String pwd;
    String remoteIp;
    String ssid;
    boolean use5GBand;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static WifiConfig buildFromProto(byte[] bArr) {
        IDMServiceProto.WifiConfig from = null;
        if (bArr == null) {
            return null;
        }
        try {
            from = IDMServiceProto.WifiConfig.parseFrom(bArr);
        } catch (InvalidProtocolBufferException e) {
            LogUtil.e(TAG, e.getMessage(), e);
        }
        return buildFromProto(from);
    }

    public int getChannel() {
        return this.channel;
    }

    public String getLocalIp() {
        return this.localIp;
    }

    public String getMacAddr() {
        return this.macAddr;
    }

    public String getPwd() {
        return this.pwd;
    }

    public String getRemoteIp() {
        return this.remoteIp;
    }

    public String getSsid() {
        return this.ssid;
    }

    public boolean isUse5GBand() {
        return this.use5GBand;
    }

    public void setChannel(int i10) {
        this.channel = i10;
    }

    public void setLocalIp(String str) {
        this.localIp = str;
    }

    public void setMacAddr(String str) {
        this.macAddr = str;
    }

    public void setPwd(String str) {
        this.pwd = str;
    }

    public void setRemoteIp(String str) {
        this.remoteIp = str;
    }

    public void setSsid(String str) {
        this.ssid = str;
    }

    public void setUse5GBand(boolean z4) {
        this.use5GBand = z4;
    }

    public String toQCodeString() {
        return this.ssid + ab.b + this.pwd + ab.b + this.macAddr + ab.b + this.channel;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("WifiConfig{use5GBand=");
        sb2.append(this.use5GBand);
        sb2.append(", ssid='");
        sb2.append(this.ssid);
        sb2.append("', pwd='");
        sb2.append(this.pwd);
        sb2.append("', channel=");
        sb2.append(this.channel);
        sb2.append(", macAddr='");
        sb2.append(this.macAddr);
        sb2.append("', localIp='");
        sb2.append(this.localIp);
        sb2.append("', remoteIp='");
        return W.h(sb2, this.remoteIp, "'}");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: toProto()Lcom/google/protobuf/GeneratedMessageLite; */
    @Override // com.xiaomi.idm.bean.ConnConfig
    public IDMServiceProto.WifiConfig toProto() {
        IDMServiceProto.WifiConfig.Builder builderNewBuilder = IDMServiceProto.WifiConfig.newBuilder();
        String str = this.ssid;
        if (str != null) {
            builderNewBuilder.setSsid(str);
        }
        String str2 = this.pwd;
        if (str2 != null) {
            builderNewBuilder.setPwd(str2);
        }
        builderNewBuilder.setUse5GBand(isUse5GBand());
        builderNewBuilder.setChannel(this.channel);
        String str3 = this.macAddr;
        if (str3 != null) {
            builderNewBuilder.setMacAddr(str3);
        }
        String str4 = this.remoteIp;
        if (str4 != null) {
            builderNewBuilder.setRemoteIp(str4);
        }
        String str5 = this.localIp;
        if (str5 != null) {
            builderNewBuilder.setLocalIp(str5);
        }
        return builderNewBuilder.build();
    }

    public static WifiConfig buildFromProto(IDMServiceProto.WifiConfig wifiConfig) {
        if (wifiConfig == null) {
            return null;
        }
        WifiConfig wifiConfig2 = new WifiConfig();
        wifiConfig2.ssid = wifiConfig.getSsid();
        wifiConfig2.pwd = wifiConfig.getPwd();
        wifiConfig2.use5GBand = wifiConfig.getUse5GBand();
        wifiConfig2.channel = wifiConfig.getChannel();
        wifiConfig2.macAddr = wifiConfig.getMacAddr();
        wifiConfig2.remoteIp = wifiConfig.getRemoteIp();
        wifiConfig2.localIp = wifiConfig.getLocalIp();
        return wifiConfig2;
    }
}
