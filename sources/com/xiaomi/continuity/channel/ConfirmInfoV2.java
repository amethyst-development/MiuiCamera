package com.xiaomi.continuity.channel;

import android.os.Parcel;
import android.os.Parcelable;
import com.xiaomi.continuity.netbus.SystemDataRtm;

/* JADX INFO: loaded from: classes5.dex */
public class ConfirmInfoV2 implements Parcelable {
    public static final Parcelable.Creator<ConfirmInfoV2> CREATOR = new a();
    private static final int localVer = 2;
    private static final int verAddSystemData = 1;
    private static final int verAddSystemDataRtm = 2;
    private String mAppPackage;
    private String mAppSignature;
    private String mComparisonNumber;
    private int mDevicePlatformType;
    private int mMediumType;
    private SystemDataRtm mSysDataRtm;
    private byte[] mSystemData;
    private int mTrustLevel;
    private String mUserData;

    public class a implements Parcelable.Creator<ConfirmInfoV2> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final ConfirmInfoV2 createFromParcel(Parcel parcel) {
            int i10 = parcel.readInt();
            int iDataPosition = parcel.dataPosition();
            ConfirmInfoV2 confirmInfoV2 = new ConfirmInfoV2(parcel, parcel.readInt());
            parcel.setDataPosition(iDataPosition + i10);
            return confirmInfoV2;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final ConfirmInfoV2[] newArray(int i10) {
            return new ConfirmInfoV2[i10];
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ConfirmInfoV2() {
    }

    private /* synthetic */ void lambda$writeToParcel$0(Parcel parcel, Parcel parcel2, int i10) {
        parcel.writeInt(2);
        parcel.writeInt(this.mTrustLevel);
        parcel.writeString(this.mComparisonNumber);
        parcel.writeString(this.mAppPackage);
        parcel.writeString(this.mAppSignature);
        parcel.writeInt(this.mDevicePlatformType);
        parcel.writeInt(this.mMediumType);
        parcel.writeString(this.mUserData);
        parcel.writeByteArray(this.mSystemData);
        parcel.writeParcelable(this.mSysDataRtm, i10);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAppPackage() {
        return this.mAppPackage;
    }

    public String getAppSignature() {
        return this.mAppSignature;
    }

    public String getComparisonNumber() {
        return this.mComparisonNumber;
    }

    public int getDevicePlatformType() {
        return this.mDevicePlatformType;
    }

    public int getMediumType() {
        return this.mMediumType;
    }

    public int getTrustLevel() {
        return this.mTrustLevel;
    }

    public String getUserData() {
        return this.mUserData;
    }

    public void setUserData(String str) {
        this.mUserData = str;
    }

    public ConfirmInfo toConfirmInfo() {
        return new ConfirmInfo(this.mTrustLevel, this.mComparisonNumber, this.mAppPackage, this.mAppSignature, this.mDevicePlatformType, this.mMediumType);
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
    public ConfirmInfoV2(int i10, String str, String str2, String str3, int i11, int i12, String str4, byte[] bArr) {
        this(i10, str, str2, str3, i11, i12, str4, bArr, null);
    }

    public ConfirmInfoV2(int i10, String str, String str2, String str3, int i11, int i12, String str4, byte[] bArr, SystemDataRtm systemDataRtm) {
        this.mTrustLevel = i10;
        this.mComparisonNumber = str;
        this.mAppPackage = str2;
        this.mAppSignature = str3;
        this.mDevicePlatformType = i11;
        this.mMediumType = i12;
        this.mUserData = str4;
        this.mSystemData = bArr;
        this.mSysDataRtm = systemDataRtm;
    }

    public ConfirmInfoV2(Parcel parcel, int i10) {
        this.mTrustLevel = parcel.readInt();
        this.mComparisonNumber = parcel.readString();
        this.mAppPackage = parcel.readString();
        this.mAppSignature = parcel.readString();
        this.mDevicePlatformType = parcel.readInt();
        this.mMediumType = parcel.readInt();
        this.mUserData = parcel.readString();
        if (i10 >= 1) {
            this.mSystemData = parcel.createByteArray();
        }
        if (i10 >= 2) {
            this.mSysDataRtm = (SystemDataRtm) parcel.readParcelable(SystemDataRtm.class.getClassLoader());
        }
    }

    public ConfirmInfoV2(ConfirmInfo confirmInfo) {
        this(confirmInfo.getTrustLevel(), confirmInfo.getComparisonNumber(), confirmInfo.getAppPackage(), confirmInfo.getAppSignature(), confirmInfo.getDevicePlatformType(), confirmInfo.getMediumType(), null, null, null);
    }
}
