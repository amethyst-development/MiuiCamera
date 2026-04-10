package com.xiaomi.continuity.netbus;

import A.N;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class IpLinkAddress extends LinkAddress {
    public static final Parcelable.Creator<IpLinkAddress> CREATOR = new a();
    private Ip mIp;

    public static class Builder {
        private final IpLinkAddress mLinkAddress = new IpLinkAddress((a) null);

        public IpLinkAddress build() {
            return this.mLinkAddress;
        }

        public Builder setIp(Ip ip) {
            Objects.requireNonNull(ip);
            this.mLinkAddress.mIp = ip;
            return this;
        }

        public Builder setMediumType(int i10) {
            this.mLinkAddress.mMediumType = i10;
            return this;
        }
    }

    public static class Ip implements Parcelable {
        public static final Parcelable.Creator<Ip> CREATOR = new a();
        private final String mIp;
        private final int mPort;

        public class a implements Parcelable.Creator<Ip> {
            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            @Override // android.os.Parcelable.Creator
            public final Ip createFromParcel(Parcel parcel) {
                return new Ip(parcel);
            }

            /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
            @Override // android.os.Parcelable.Creator
            public final Ip[] newArray(int i10) {
                return new Ip[i10];
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public Ip(Parcel parcel) {
            this.mIp = parcel.readString();
            this.mPort = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String getIp() {
            return this.mIp;
        }

        public int getPort() {
            return this.mPort;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("Ip{mIp='");
            sb2.append(this.mIp);
            sb2.append("', mPort=");
            return N.h(sb2, this.mPort, '}');
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.mIp);
            parcel.writeInt(this.mPort);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public Ip(String str, int i10) {
            this.mIp = str;
            this.mPort = i10;
        }
    }

    public class a implements Parcelable.Creator<IpLinkAddress> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final IpLinkAddress createFromParcel(Parcel parcel) {
            return new IpLinkAddress(parcel);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final IpLinkAddress[] newArray(int i10) {
            return new IpLinkAddress[i10];
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private IpLinkAddress() {
    }

    @Override // com.xiaomi.continuity.netbus.LinkAddress, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Ip getIp() {
        return this.mIp;
    }

    @Override // com.xiaomi.continuity.netbus.LinkAddress
    public String toString() {
        return "IpLinkAddress{mMediumType=" + this.mMediumType + ", mIp=" + this.mIp + '}';
    }

    @Override // com.xiaomi.continuity.netbus.LinkAddress, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.mMediumType);
        int i11 = this.mMediumType;
        if (i11 == 64 || i11 == 128 || i11 == 256 || i11 == 512 || i11 == 8192 || i11 == 16384) {
            this.mIp.writeToParcel(parcel, i10);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public IpLinkAddress(Parcel parcel) {
        int i10 = parcel.readInt();
        this.mMediumType = i10;
        if (i10 == 64 || i10 == 128 || i10 == 256 || i10 == 512 || i10 == 8192 || i10 == 16384) {
            this.mIp = new Ip(parcel);
        }
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:3) call: com.xiaomi.continuity.netbus.IpLinkAddress.<init>():void type: THIS */
    public /* synthetic */ IpLinkAddress(a aVar) {
        this();
    }
}
