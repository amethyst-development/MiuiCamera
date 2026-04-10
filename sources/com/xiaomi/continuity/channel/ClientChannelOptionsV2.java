package com.xiaomi.continuity.channel;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes5.dex */
public class ClientChannelOptionsV2 implements Parcelable {
    public static final Parcelable.Creator<ClientChannelOptionsV2> CREATOR = new a();
    private static final int localVer = 0;
    private int connectMediumType;
    private int mExFlag;
    private Bundle optionalValues;
    private int protocolType;
    private int timeout;
    private int trustLevel;
    private String userData;

    public class a implements Parcelable.Creator<ClientChannelOptionsV2> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final ClientChannelOptionsV2 createFromParcel(Parcel parcel) {
            int i10 = parcel.readInt();
            int iDataPosition = parcel.dataPosition();
            ClientChannelOptionsV2 clientChannelOptionsV2 = new ClientChannelOptionsV2(parcel, parcel.readInt());
            parcel.setDataPosition(iDataPosition + i10);
            return clientChannelOptionsV2;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final ClientChannelOptionsV2[] newArray(int i10) {
            return new ClientChannelOptionsV2[i10];
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ClientChannelOptionsV2() {
    }

    private /* synthetic */ void lambda$writeToParcel$0(Parcel parcel, Parcel parcel2, int i10) {
        parcel.writeInt(0);
        parcel.writeInt(this.connectMediumType);
        parcel.writeInt(this.trustLevel);
        parcel.writeInt(this.timeout);
        parcel.writeInt(this.protocolType);
        parcel.writeString(this.userData);
        parcel.writeBundle(this.optionalValues);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getConnectMediumType() {
        return this.connectMediumType;
    }

    public int getExFlag() {
        return this.mExFlag;
    }

    public Bundle getOptionalValues() {
        return this.optionalValues;
    }

    public int getProtocolType() {
        return this.protocolType;
    }

    public int getTimeout() {
        return this.timeout;
    }

    public int getTrustLevel() {
        return this.trustLevel;
    }

    public String getUserData() {
        return this.userData;
    }

    public ClientChannelOptionsV2 setConnectMediumType(int i10) {
        this.connectMediumType = i10;
        return this;
    }

    public void setExFlag(int i10) {
        this.mExFlag = i10;
    }

    public ClientChannelOptionsV2 setOptionalValues(Bundle bundle) {
        this.optionalValues = bundle;
        return this;
    }

    public ClientChannelOptionsV2 setProtocolType(int i10) {
        this.protocolType = i10;
        return this;
    }

    public ClientChannelOptionsV2 setTimeout(int i10) {
        this.timeout = i10;
        return this;
    }

    public ClientChannelOptionsV2 setTrustLevel(int i10) {
        this.trustLevel = i10;
        return this;
    }

    public ClientChannelOptionsV2 setUserData(String str) {
        this.userData = str;
        return this;
    }

    public ClientChannelOptions toClientChannelOptions() {
        ClientChannelOptions clientChannelOptions = new ClientChannelOptions();
        clientChannelOptions.setConnectMediumType(this.connectMediumType);
        clientChannelOptions.setTrustLevel(this.trustLevel);
        clientChannelOptions.setTimeout(this.timeout);
        clientChannelOptions.setProtocolType(this.protocolType);
        return clientChannelOptions;
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("ChannelOptions{connectMediumType=");
        sb2.append(this.connectMediumType);
        sb2.append(", trustLevel=");
        sb2.append(this.trustLevel);
        sb2.append(", timeout=");
        sb2.append(this.timeout);
        sb2.append(", protocolType=");
        sb2.append(this.protocolType);
        String str2 = "";
        if (this.userData != null) {
            str = ", userData=" + this.userData;
        } else {
            str = "";
        }
        sb2.append(str);
        if (this.optionalValues != null) {
            str2 = ", optionalValues=" + this.optionalValues.size();
        }
        return androidx.appcompat.widget.a.h(sb2, str2, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iDataPosition = parcel.dataPosition();
        parcel.writeInt(0);
        int iDataPosition2 = parcel.dataPosition();
        lambda$writeToParcel$0(parcel, parcel, i10);
        int iDataPosition3 = parcel.dataPosition();
        parcel.setDataPosition(iDataPosition);
        parcel.writeInt(iDataPosition3 - iDataPosition2);
        parcel.setDataPosition(iDataPosition3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ClientChannelOptionsV2(Parcel parcel, int i10) {
        this.connectMediumType = parcel.readInt();
        this.trustLevel = parcel.readInt();
        this.timeout = parcel.readInt();
        this.protocolType = parcel.readInt();
        this.userData = parcel.readString();
        this.optionalValues = parcel.readBundle();
        this.mExFlag = 0;
    }

    public ClientChannelOptionsV2(ClientChannelOptions clientChannelOptions) {
        this.connectMediumType = clientChannelOptions.getConnectMediumType();
        this.trustLevel = clientChannelOptions.getTrustLevel();
        this.timeout = clientChannelOptions.getTimeout();
        this.protocolType = clientChannelOptions.getProtocolType();
        this.mExFlag = 0;
        this.userData = null;
        this.optionalValues = null;
    }

    public ClientChannelOptionsV2(ClientChannelOptionsV2 clientChannelOptionsV2) {
        this.connectMediumType = clientChannelOptionsV2.getConnectMediumType();
        this.trustLevel = clientChannelOptionsV2.getTrustLevel();
        this.timeout = clientChannelOptionsV2.getTimeout();
        this.protocolType = clientChannelOptionsV2.getProtocolType();
        this.mExFlag = clientChannelOptionsV2.mExFlag;
        this.userData = clientChannelOptionsV2.userData;
        this.optionalValues = null;
    }
}
