package com.xiaomi.continuity.channel;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes5.dex */
public class ChannelConfirmOptions implements Parcelable {
    public static final Parcelable.Creator<ChannelConfirmOptions> CREATOR = new a();
    private static final int localVer = 0;
    private byte[] mSystemData;
    private String mUserData;

    public class a implements Parcelable.Creator<ChannelConfirmOptions> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final ChannelConfirmOptions createFromParcel(Parcel parcel) {
            int i10 = parcel.readInt();
            int iDataPosition = parcel.dataPosition();
            ChannelConfirmOptions channelConfirmOptions = new ChannelConfirmOptions(parcel, (a) null);
            parcel.setDataPosition(iDataPosition + i10);
            return channelConfirmOptions;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final ChannelConfirmOptions[] newArray(int i10) {
            return new ChannelConfirmOptions[i10];
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ChannelConfirmOptions() {
    }

    private /* synthetic */ void lambda$writeToParcel$0(Parcel parcel, Parcel parcel2, int i10) {
        parcel.writeInt(0);
        parcel.writeString(this.mUserData);
        parcel.writeByteArray(this.mSystemData);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public byte[] getSystemData() {
        return this.mSystemData;
    }

    public String getUserData() {
        return this.mUserData;
    }

    public String toString() {
        return androidx.appcompat.widget.a.h(new StringBuilder("ChannelConfirmOptions{mUserData="), this.mUserData, '}');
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
    private ChannelConfirmOptions(Parcel parcel) {
        parcel.readInt();
        this.mUserData = parcel.readString();
        this.mSystemData = parcel.createByteArray();
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR (r1v0 android.os.Parcel) A[MD:(android.os.Parcel):void (m)] (LINE:3) call: com.xiaomi.continuity.channel.ChannelConfirmOptions.<init>(android.os.Parcel):void type: THIS */
    public /* synthetic */ ChannelConfirmOptions(Parcel parcel, a aVar) {
        this(parcel);
    }

    public ChannelConfirmOptions(String str, byte[] bArr) {
        this.mUserData = str;
        this.mSystemData = bArr;
    }
}
