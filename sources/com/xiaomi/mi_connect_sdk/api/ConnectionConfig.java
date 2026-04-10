package com.xiaomi.mi_connect_sdk.api;

/* JADX INFO: loaded from: classes6.dex */
public class ConnectionConfig {
    private byte[] commData;
    private int endPointId;
    private boolean endPointTrusted;
    private int roleType;

    public byte[] getCommData() {
        return this.commData;
    }

    public int getEndPointId() {
        return this.endPointId;
    }

    public int getRoleType() {
        return this.roleType;
    }

    public boolean isEndPointTrusted() {
        return this.endPointTrusted;
    }

    public void setCommData(byte[] bArr) {
        this.commData = bArr;
    }

    public void setEndPointId(int i10) {
        this.endPointId = i10;
    }

    public void setEndPointTrusted(boolean z4) {
        this.endPointTrusted = z4;
    }

    public void setRoleType(int i10) {
        this.roleType = i10;
    }
}
