package com.xiaomi.continuity.netbus;

import A.N;
import android.os.Parcel;
import android.os.Parcelable;
import com.xiaomi.continuity.netbus.BtLinkAddress;
import com.xiaomi.continuity.netbus.IpLinkAddress;
import com.xiaomi.continuity.netbus.P2pLinkAddress;

/* JADX INFO: loaded from: classes5.dex */
public class LinkAddress implements Parcelable {
    public static final Parcelable.Creator<LinkAddress> CREATOR = new a();
    public int mMediumType;

    public class a implements Parcelable.Creator<LinkAddress> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final LinkAddress createFromParcel(Parcel parcel) {
            LinkAddress linkAddress;
            int i10 = parcel.readInt();
            if (i10 == 1) {
                BtLinkAddress btLinkAddress = new BtLinkAddress((BtLinkAddress.a) null);
                btLinkAddress.mMediumType = i10;
                btLinkAddress.mBt = new BtLinkAddress.Bt(parcel);
                linkAddress = btLinkAddress;
            } else {
                if (i10 != 32) {
                    if (i10 == 64 || i10 == 128 || i10 == 256 || i10 == 512 || i10 == 8192 || i10 == 16384) {
                        return new IpLinkAddress.Builder().setMediumType(i10).setIp(new IpLinkAddress.Ip(parcel)).build();
                    }
                    return null;
                }
                P2pLinkAddress p2pLinkAddress = new P2pLinkAddress((P2pLinkAddress.a) null);
                p2pLinkAddress.mMediumType = i10;
                p2pLinkAddress.mP2p = new P2pLinkAddress.P2p(parcel);
                linkAddress = p2pLinkAddress;
            }
            return linkAddress;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final LinkAddress[] newArray(int i10) {
            return new LinkAddress[i10];
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public LinkAddress() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getMediumType() {
        return this.mMediumType;
    }

    public String toString() {
        return N.h(new StringBuilder("LinkAddress{mMediumType="), this.mMediumType, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.mMediumType);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public LinkAddress(Parcel parcel) {
        this.mMediumType = parcel.readInt();
    }
}
