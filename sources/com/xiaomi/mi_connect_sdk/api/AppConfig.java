package com.xiaomi.mi_connect_sdk.api;

/* JADX INFO: loaded from: classes6.dex */
public final class AppConfig {
    private final byte[] advData;
    private final int appCommDataType;
    private final int appCommType;
    private final int appRoleType;
    private final byte[] commData;
    private final int[] discAppIds;
    private final int discType;

    public static class Builder {
        private byte[] advData;
        private int appCommDataType;
        private int appCommType;
        private int appRoleType;
        private byte[] commData;
        private int[] discAppIds;
        private int discType;

        public Builder advData(byte[] bArr) {
            this.advData = bArr;
            return this;
        }

        public AppConfig build() {
            return new AppConfig(this.appRoleType, this.discType, this.appCommType, this.advData, this.commData, this.appCommDataType, this.discAppIds);
        }

        public Builder commData(byte[] bArr) {
            this.commData = bArr;
            return this;
        }

        public Builder commDataType(int i10) {
            this.appCommDataType = i10;
            return this;
        }

        public Builder commType(int i10) {
            this.appCommType = i10;
            return this;
        }

        public Builder discAppIds(int[] iArr) {
            this.discAppIds = iArr;
            return this;
        }

        public Builder discType(int i10) {
            this.discType = i10;
            return this;
        }

        public Builder roleType(int i10) {
            this.appRoleType = i10;
            return this;
        }
    }

    public AppConfig(int i10, int i11, int i12, byte[] bArr, byte[] bArr2, int i13, int[] iArr) {
        this.appRoleType = i10;
        this.discType = i11;
        this.appCommType = i12;
        if (bArr != null) {
            this.advData = (byte[]) bArr.clone();
        } else {
            this.advData = new byte[0];
        }
        if (bArr2 != null) {
            this.commData = (byte[]) bArr2.clone();
        } else {
            this.commData = new byte[0];
        }
        this.appCommDataType = i13;
        if (iArr != null) {
            this.discAppIds = (int[]) iArr.clone();
        } else {
            this.discAppIds = new int[0];
        }
    }

    public byte[] getAdvData() {
        return (byte[]) this.advData.clone();
    }

    public int getAppCommDataType() {
        return this.appCommDataType;
    }

    public int getAppCommType() {
        return this.appCommType;
    }

    public int getAppRoleType() {
        return this.appRoleType;
    }

    public byte[] getCommData() {
        return (byte[]) this.commData.clone();
    }

    public int[] getDiscAppIds() {
        return (int[]) this.discAppIds.clone();
    }

    public int getDiscType() {
        return this.discType;
    }
}
