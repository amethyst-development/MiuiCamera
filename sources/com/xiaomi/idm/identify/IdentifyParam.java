package com.xiaomi.idm.identify;

import com.google.protobuf.InvalidProtocolBufferException;
import com.xiaomi.idm.compat.proto.IPCParam;
import com.xiaomi.idm.util.LogUtil;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class IdentifyParam {
    private static final String TAG = "IdentifyParam";
    String appid;
    String cUserId;
    String domain;
    String serviceToken;
    String sid;
    String ssecurity;
    String timeDiff;
    String userId;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static IdentifyParam buildFromProto(byte[] bArr) {
        IPCParam.IdentifyParam from = null;
        if (bArr == null) {
            return null;
        }
        try {
            from = IPCParam.IdentifyParam.parseFrom(bArr);
        } catch (InvalidProtocolBufferException e) {
            LogUtil.e(TAG, e.getMessage(), e);
        }
        return buildFromProto(from);
    }

    public String getAppid() {
        return this.appid;
    }

    public String getDomain() {
        return this.domain;
    }

    public String getServiceToken() {
        return this.serviceToken;
    }

    public String getSid() {
        return this.sid;
    }

    public String getSsecurity() {
        return this.ssecurity;
    }

    public String getTimeDiff() {
        return this.timeDiff;
    }

    public String getUserId() {
        return this.userId;
    }

    public String getcUserId() {
        return this.cUserId;
    }

    public void setAppid(String str) {
        this.appid = str;
    }

    public void setDomain(String str) {
        this.domain = str;
    }

    public void setServiceToken(String str) {
        this.serviceToken = str;
    }

    public void setSid(String str) {
        this.sid = str;
    }

    public void setSsecurity(String str) {
        this.ssecurity = str;
    }

    public void setTimeDiff(String str) {
        this.timeDiff = str;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public void setcUserId(String str) {
        this.cUserId = str;
    }

    public IPCParam.IdentifyParam toProto() {
        IPCParam.IdentifyParam.Builder builderNewBuilder = IPCParam.IdentifyParam.newBuilder();
        String str = this.serviceToken;
        if (str != null) {
            builderNewBuilder.setServiceToken(str);
        }
        String str2 = this.userId;
        if (str2 != null) {
            builderNewBuilder.setUserId(str2);
        }
        String str3 = this.sid;
        if (str3 != null) {
            builderNewBuilder.setSid(str3);
        }
        String str4 = this.cUserId;
        if (str4 != null) {
            builderNewBuilder.setCUserId(str4);
        }
        String str5 = this.ssecurity;
        if (str5 != null) {
            builderNewBuilder.setSsecurity(str5);
        }
        String str6 = this.domain;
        if (str6 != null) {
            builderNewBuilder.setDomain(str6);
        }
        String str7 = this.timeDiff;
        if (str7 != null) {
            builderNewBuilder.setTimeDiff(str7);
        }
        String str8 = this.appid;
        if (str8 != null) {
            builderNewBuilder.setAppId(str8);
        }
        return builderNewBuilder.build();
    }

    public static IdentifyParam buildFromProto(IPCParam.IdentifyParam identifyParam) {
        if (identifyParam == null) {
            return null;
        }
        IdentifyParam identifyParam2 = new IdentifyParam();
        identifyParam2.serviceToken = identifyParam.getServiceToken();
        identifyParam2.timeDiff = identifyParam.getTimeDiff();
        identifyParam2.domain = identifyParam.getDomain();
        identifyParam2.sid = identifyParam.getSid();
        identifyParam2.userId = identifyParam.getUserId();
        identifyParam2.ssecurity = identifyParam.getSsecurity();
        identifyParam2.cUserId = identifyParam.getCUserId();
        identifyParam2.appid = identifyParam.getAppId();
        return identifyParam2;
    }
}
