package com.xiaomi.idm.bean;

/* JADX INFO: loaded from: classes4.dex */
public final class RpcChannelStatus {
    public final String clientId;
    public final int connectLevel;
    public final int rpcChannelType;
    public final String serviceId;

    public static class Builder {
        String clientId;
        int connectLevel;
        int rpcChannelType;
        String serviceId;

        private Builder() {
        }

        public static Builder newBuilder() {
            return new Builder();
        }

        public RpcChannelStatus build() {
            return new RpcChannelStatus(this.clientId, this.serviceId, this.connectLevel, this.rpcChannelType);
        }

        public String getClientId() {
            return this.clientId;
        }

        public int getConnectLevel() {
            return this.connectLevel;
        }

        public int getRpcChannelType() {
            return this.rpcChannelType;
        }

        public String getServiceId() {
            return this.serviceId;
        }

        public Builder setClientId(String str) {
            this.clientId = str;
            return this;
        }

        public Builder setConnectLevel(int i10) {
            this.connectLevel = i10;
            return this;
        }

        public Builder setRpcChannelType(int i10) {
            this.rpcChannelType = i10;
            return this;
        }

        public Builder setServiceId(String str) {
            this.serviceId = str;
            return this;
        }
    }

    public RpcChannelStatus(String str, String str2, int i10, int i11) {
        this.clientId = str;
        this.serviceId = str2;
        this.connectLevel = i10;
        this.rpcChannelType = i11;
    }
}
