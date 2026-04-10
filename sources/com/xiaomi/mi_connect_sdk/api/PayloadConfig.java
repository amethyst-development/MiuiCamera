package com.xiaomi.mi_connect_sdk.api;

/* JADX INFO: loaded from: classes6.dex */
public class PayloadConfig {
    private int endPointId;
    private byte[] payload;
    private int roleType;

    public int getEndPointId() {
        return this.endPointId;
    }

    public byte[] getPayload() {
        return this.payload;
    }

    public int getRoleType() {
        return this.roleType;
    }

    public void setEndPointId(int i10) {
        this.endPointId = i10;
    }

    public void setPayload(byte[] bArr) {
        this.payload = bArr;
    }

    public void setRoleType(int i10) {
        this.roleType = i10;
    }
}
