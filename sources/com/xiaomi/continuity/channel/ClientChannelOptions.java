package com.xiaomi.continuity.channel;

import A.N;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes5.dex */
public class ClientChannelOptions implements Parcelable {
    public static final Parcelable.Creator<ClientChannelOptions> CREATOR = new a();
    private int connectMediumType;
    private int protocolType;
    private int timeout;
    private int trustLevel;

    public class a implements Parcelable.Creator<ClientChannelOptions> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final ClientChannelOptions createFromParcel(Parcel parcel) {
            return new ClientChannelOptions(parcel, null);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final ClientChannelOptions[] newArray(int i10) {
            return new ClientChannelOptions[i10];
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ClientChannelOptions() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getConnectMediumType() {
        return this.connectMediumType;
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

    public void setConnectMediumType(int i10) {
        this.connectMediumType = i10;
    }

    public void setProtocolType(int i10) {
        this.protocolType = i10;
    }

    public void setTimeout(int i10) {
        this.timeout = i10;
    }

    public void setTrustLevel(int i10) {
        this.trustLevel = i10;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ChannelOptions{, connectMediumType=");
        sb2.append(this.connectMediumType);
        sb2.append(", trustLevel=");
        sb2.append(this.trustLevel);
        sb2.append(", timeout=");
        sb2.append(this.timeout);
        sb2.append(", protocolType=");
        return N.h(sb2, this.protocolType, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.connectMediumType);
        parcel.writeInt(this.trustLevel);
        parcel.writeInt(this.timeout);
        parcel.writeInt(this.protocolType);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private ClientChannelOptions(Parcel parcel) {
        this.connectMediumType = parcel.readInt();
        this.trustLevel = parcel.readInt();
        this.timeout = parcel.readInt();
        this.protocolType = parcel.readInt();
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR (r1v0 android.os.Parcel) A[MD:(android.os.Parcel):void (m)] (LINE:3) call: com.xiaomi.continuity.channel.ClientChannelOptions.<init>(android.os.Parcel):void type: THIS */
    public /* synthetic */ ClientChannelOptions(Parcel parcel, a aVar) {
        this(parcel);
    }
}
