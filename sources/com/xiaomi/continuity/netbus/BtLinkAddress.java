package com.xiaomi.continuity.netbus;

import A.W;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes5.dex */
public class BtLinkAddress extends LinkAddress {
    public static final Parcelable.Creator<BtLinkAddress> CREATOR = new a();
    private Bt mBt;

    public static class Bt implements Parcelable {
        public static final Parcelable.Creator<Bt> CREATOR = new a();
        private final String mMac;

        public class a implements Parcelable.Creator<Bt> {
            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            @Override // android.os.Parcelable.Creator
            public final Bt createFromParcel(Parcel parcel) {
                return new Bt(parcel);
            }

            /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
            @Override // android.os.Parcelable.Creator
            public final Bt[] newArray(int i10) {
                return new Bt[i10];
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public Bt(Parcel parcel) {
            this.mMac = parcel.readString();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String getMac() {
            return this.mMac;
        }

        public String toString() {
            return W.h(new StringBuilder("Bt{mMac='"), this.mMac, "'}");
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.mMac);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public Bt(String str) {
            this.mMac = str;
        }
    }

    public class a implements Parcelable.Creator<BtLinkAddress> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final BtLinkAddress createFromParcel(Parcel parcel) {
            return new BtLinkAddress(parcel);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final BtLinkAddress[] newArray(int i10) {
            return new BtLinkAddress[i10];
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private BtLinkAddress() {
    }

    @Override // com.xiaomi.continuity.netbus.LinkAddress, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Bt getBt() {
        return this.mBt;
    }

    @Override // com.xiaomi.continuity.netbus.LinkAddress
    public String toString() {
        return "BtLinkAddress{mMediumType=" + this.mMediumType + ", mBt=" + this.mBt + '}';
    }

    @Override // com.xiaomi.continuity.netbus.LinkAddress, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.mMediumType);
        if (this.mMediumType != 1) {
            return;
        }
        this.mBt.writeToParcel(parcel, i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public BtLinkAddress(Parcel parcel) {
        int i10 = parcel.readInt();
        this.mMediumType = i10;
        if (i10 != 1) {
            return;
        }
        this.mBt = new Bt(parcel);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:3) call: com.xiaomi.continuity.netbus.BtLinkAddress.<init>():void type: THIS */
    public /* synthetic */ BtLinkAddress(a aVar) {
        this();
    }
}
