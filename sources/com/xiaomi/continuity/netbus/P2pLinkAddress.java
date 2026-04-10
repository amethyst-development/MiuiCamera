package com.xiaomi.continuity.netbus;

import A.N;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes5.dex */
public class P2pLinkAddress extends LinkAddress {
    public static final Parcelable.Creator<P2pLinkAddress> CREATOR = new a();
    private P2p mP2p;

    public static class P2p implements Parcelable {
        public static final Parcelable.Creator<P2p> CREATOR = new a();
        private final int mChannel;
        private final String mIp;
        private final String mMac;
        private final int mPort;
        private final String mPwd;
        private final String mSsid;

        public class a implements Parcelable.Creator<P2p> {
            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            @Override // android.os.Parcelable.Creator
            public final P2p createFromParcel(Parcel parcel) {
                return new P2p(parcel);
            }

            /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
            @Override // android.os.Parcelable.Creator
            public final P2p[] newArray(int i10) {
                return new P2p[i10];
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public P2p(Parcel parcel) {
            this.mMac = parcel.readString();
            this.mSsid = parcel.readString();
            this.mPwd = parcel.readString();
            this.mChannel = parcel.readInt();
            this.mIp = parcel.readString();
            this.mPort = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public int getChannel() {
            return this.mChannel;
        }

        public String getIp() {
            return this.mIp;
        }

        public String getMac() {
            return this.mMac;
        }

        public int getPort() {
            return this.mPort;
        }

        public String getPwd() {
            return this.mPwd;
        }

        public String getSsid() {
            return this.mSsid;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("P2p{mMac='");
            sb2.append(this.mMac);
            sb2.append("', mSsid='");
            sb2.append(this.mSsid);
            sb2.append("', mPsw='");
            sb2.append(this.mPwd);
            sb2.append("', mChannel=");
            sb2.append(this.mChannel);
            sb2.append(", mIp='");
            sb2.append(this.mIp);
            sb2.append("', mPort=");
            return N.h(sb2, this.mPort, '}');
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.mMac);
            parcel.writeString(this.mSsid);
            parcel.writeString(this.mPwd);
            parcel.writeInt(this.mChannel);
            parcel.writeString(this.mIp);
            parcel.writeInt(this.mPort);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public P2p(String str, String str2, String str3, int i10, String str4, int i11) {
            this.mMac = str;
            this.mSsid = str2;
            this.mPwd = str3;
            this.mChannel = i10;
            this.mIp = str4;
            this.mPort = i11;
        }
    }

    public class a implements Parcelable.Creator<P2pLinkAddress> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final P2pLinkAddress createFromParcel(Parcel parcel) {
            return new P2pLinkAddress(parcel);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final P2pLinkAddress[] newArray(int i10) {
            return new P2pLinkAddress[i10];
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private P2pLinkAddress() {
    }

    @Override // com.xiaomi.continuity.netbus.LinkAddress, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public P2p getP2p() {
        return this.mP2p;
    }

    @Override // com.xiaomi.continuity.netbus.LinkAddress
    public String toString() {
        return "P2pLinkAddress{mMediumType=" + this.mMediumType + ", mP2p=" + this.mP2p + '}';
    }

    @Override // com.xiaomi.continuity.netbus.LinkAddress, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.mMediumType);
        if (this.mMediumType != 32) {
            return;
        }
        this.mP2p.writeToParcel(parcel, i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public P2pLinkAddress(Parcel parcel) {
        int i10 = parcel.readInt();
        this.mMediumType = i10;
        if (i10 != 32) {
            return;
        }
        this.mP2p = new P2p(parcel);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:3) call: com.xiaomi.continuity.netbus.P2pLinkAddress.<init>():void type: THIS */
    public /* synthetic */ P2pLinkAddress(a aVar) {
        this();
    }
}
