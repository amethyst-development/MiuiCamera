package com.xiaomi.continuity.netbus;

import A.N;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes5.dex */
public class PayloadInfo implements Parcelable {
    public static final Parcelable.Creator<PayloadInfo> CREATOR = new a();
    private static final int localVer = 0;
    private int mMsgId;

    public static class Builder {
        private final PayloadInfo mInfo = new PayloadInfo();

        public PayloadInfo build() {
            return this.mInfo;
        }

        public Builder setMsgId(int i10) {
            this.mInfo.mMsgId = i10;
            return this;
        }
    }

    public class a implements Parcelable.Creator<PayloadInfo> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final PayloadInfo createFromParcel(Parcel parcel) {
            int i10 = parcel.readInt();
            int iDataPosition = parcel.dataPosition();
            PayloadInfo payloadInfo = new PayloadInfo(parcel, parcel.readInt());
            parcel.setDataPosition(iDataPosition + i10);
            return payloadInfo;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final PayloadInfo[] newArray(int i10) {
            return new PayloadInfo[i10];
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public PayloadInfo() {
        this.mMsgId = 0;
    }

    private /* synthetic */ void lambda$writeToParcel$0(Parcel parcel, Parcel parcel2, int i10) {
        parcel.writeInt(0);
        parcel.writeInt(this.mMsgId);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getMsgId() {
        return this.mMsgId;
    }

    public String toString() {
        return N.h(new StringBuilder("PayloadInfo{mMsgId="), this.mMsgId, '}');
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
    public PayloadInfo(Parcel parcel, int i10) {
        this.mMsgId = parcel.readInt();
    }
}
