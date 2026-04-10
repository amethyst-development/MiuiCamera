package com.xiaomi.continuity.netbus;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes5.dex */
public class SystemDataRtm implements Parcelable {
    public static final Parcelable.Creator<SystemDataRtm> CREATOR = new a();
    private static final int localVer = 2;
    private static final int verAddSystemDataRtm = 2;
    private final int mRtmSupportSyncSend;

    public class a implements Parcelable.Creator<SystemDataRtm> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final SystemDataRtm createFromParcel(Parcel parcel) {
            int i10 = parcel.readInt();
            int iDataPosition = parcel.dataPosition();
            SystemDataRtm systemDataRtm = new SystemDataRtm(parcel, parcel.readInt());
            parcel.setDataPosition(iDataPosition + i10);
            return systemDataRtm;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final SystemDataRtm[] newArray(int i10) {
            return new SystemDataRtm[i10];
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private SystemDataRtm(int i10) {
        this.mRtmSupportSyncSend = i10;
    }

    private /* synthetic */ void lambda$writeToParcel$0(Parcel parcel, int i10) {
        parcel.writeInt(2);
        parcel.writeInt(this.mRtmSupportSyncSend);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getRtmSupportSyncSend() {
        return this.mRtmSupportSyncSend;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iDataPosition = parcel.dataPosition();
        parcel.writeInt(0);
        int iDataPosition2 = parcel.dataPosition();
        lambda$writeToParcel$0(parcel, i10);
        int iDataPosition3 = parcel.dataPosition();
        parcel.setDataPosition(iDataPosition);
        parcel.writeInt(iDataPosition3 - iDataPosition2);
        parcel.setDataPosition(iDataPosition3);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR (r1v0 int) A[MD:(int):void (m)] (LINE:2) call: com.xiaomi.continuity.netbus.SystemDataRtm.<init>(int):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ SystemDataRtm(int i10, a aVar) {
        this(i10);
    }

    public SystemDataRtm(Parcel parcel, int i10) {
        this.mRtmSupportSyncSend = parcel.readInt();
    }
}
