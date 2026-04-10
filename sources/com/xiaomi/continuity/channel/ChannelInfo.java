package com.xiaomi.continuity.channel;

import A.Q;
import android.os.Parcel;
import android.os.Parcelable;
import com.xiaomi.continuity.ServiceName;

/* JADX INFO: loaded from: classes5.dex */
public class ChannelInfo implements Parcelable {
    public static final Parcelable.Creator<ChannelInfo> CREATOR = new a();
    private String address;
    private int channelId;
    private int channelRole;
    private String deviceId;
    private boolean isSdkSocket;
    private String localAddress;
    private int peerChannelId;
    private int port;
    private ServiceName serviceName;
    private byte[] transKey;

    public class a implements Parcelable.Creator<ChannelInfo> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final ChannelInfo createFromParcel(Parcel parcel) {
            return new ChannelInfo(parcel, null);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final ChannelInfo[] newArray(int i10) {
            return new ChannelInfo[i10];
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private ChannelInfo() {
    }

    public void WipeTransKey() {
        int i10 = 0;
        while (true) {
            byte[] bArr = this.transKey;
            if (i10 >= bArr.length) {
                return;
            }
            bArr[i10] = 0;
            i10++;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAddress() {
        return this.address;
    }

    public int getChannelId() {
        return this.channelId;
    }

    public int getChannelRole() {
        return this.channelRole;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getLocalAddress() {
        return this.localAddress;
    }

    public int getPeerChannelId() {
        return this.peerChannelId;
    }

    public int getPort() {
        return this.port;
    }

    public ServiceName getServiceName() {
        return this.serviceName;
    }

    public byte[] getTransKey() {
        return this.transKey;
    }

    public boolean isSdkSocket() {
        return this.isSdkSocket;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ChannelInfo{channelId=");
        sb2.append(this.channelId);
        sb2.append(", peerChannelId=");
        sb2.append(this.peerChannelId);
        sb2.append(", deviceId='");
        sb2.append(this.deviceId);
        sb2.append("', serviceName='");
        sb2.append(this.serviceName);
        sb2.append("', port=");
        sb2.append(this.port);
        sb2.append(", channelRole=");
        sb2.append(this.channelRole);
        sb2.append(", isSdkSocket=");
        return Q.g(sb2, this.isSdkSocket, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.channelId);
        parcel.writeInt(this.peerChannelId);
        parcel.writeString(this.deviceId);
        parcel.writeParcelable(this.serviceName, i10);
        parcel.writeString(this.address);
        parcel.writeInt(this.port);
        parcel.writeInt(this.channelRole);
        parcel.writeByte(this.isSdkSocket ? (byte) 1 : (byte) 0);
        parcel.writeString(this.localAddress);
        byte[] bArr = this.transKey;
        if (bArr == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(this.transKey);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private ChannelInfo(Parcel parcel) {
        this.channelId = parcel.readInt();
        this.peerChannelId = parcel.readInt();
        this.deviceId = parcel.readString();
        this.serviceName = (ServiceName) parcel.readParcelable(ServiceName.class.getClassLoader());
        this.address = parcel.readString();
        this.port = parcel.readInt();
        this.channelRole = parcel.readInt();
        this.isSdkSocket = parcel.readByte() != 0;
        this.localAddress = parcel.readString();
        int i10 = parcel.readInt();
        if (i10 != 32) {
            this.transKey = new byte[0];
            return;
        }
        byte[] bArr = new byte[i10];
        this.transKey = bArr;
        parcel.readByteArray(bArr);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR (r1v0 android.os.Parcel) A[MD:(android.os.Parcel):void (m)] (LINE:3) call: com.xiaomi.continuity.channel.ChannelInfo.<init>(android.os.Parcel):void type: THIS */
    public /* synthetic */ ChannelInfo(Parcel parcel, a aVar) {
        this(parcel);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:4) call: com.xiaomi.continuity.channel.ChannelInfo.<init>():void type: THIS */
    public /* synthetic */ ChannelInfo(a aVar) {
        this();
    }
}
