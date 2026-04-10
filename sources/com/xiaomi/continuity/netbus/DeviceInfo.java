package com.xiaomi.continuity.netbus;

import A.N;
import V1.A;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes5.dex */
public final class DeviceInfo implements Parcelable {
    public static final Parcelable.Creator<DeviceInfo> CREATOR = new a();
    private int mCapability;
    private int mConnMediumTypes;
    private String mDeviceId;
    private String mDeviceName;
    private int mDeviceType;
    private int mDiscMediumTypes;
    private int mGroupId;
    private boolean mIsCutOff;
    private long mNoGroupId;
    private String mUidHash;

    public class a implements Parcelable.Creator<DeviceInfo> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final DeviceInfo createFromParcel(Parcel parcel) {
            return new DeviceInfo(parcel);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final DeviceInfo[] newArray(int i10) {
            return new DeviceInfo[i10];
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public DeviceInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getCapability() {
        return this.mCapability;
    }

    public int getConnectMediumTypes() {
        return this.mConnMediumTypes;
    }

    public String getDeviceId() {
        return this.mDeviceId;
    }

    public String getDeviceName() {
        return this.mDeviceName;
    }

    public int getDeviceType() {
        return this.mDeviceType;
    }

    public int getDiscoveryMediumTypes() {
        return this.mDiscMediumTypes;
    }

    public int getGroupId() {
        return this.mGroupId;
    }

    public boolean getIsCutOff() {
        return this.mIsCutOff;
    }

    public long getNoGroupId() {
        return this.mNoGroupId;
    }

    public String getUidHash() {
        return this.mUidHash;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("DeviceInfo{mDeviceType=");
        sb2.append(this.mDeviceType);
        sb2.append(", mDeviceName='");
        sb2.append(this.mDeviceName);
        sb2.append("', mDeviceId='");
        sb2.append(this.mDeviceId);
        sb2.append("', mUidHash=");
        sb2.append(this.mUidHash);
        sb2.append(", mDiscMediumTypes=");
        A.j(sb2, ", mConnMediumTypes=", this.mDiscMediumTypes);
        A.j(sb2, ", mIsCutOff=", this.mConnMediumTypes);
        sb2.append(this.mIsCutOff);
        sb2.append(", mCapability=");
        return N.h(sb2, this.mCapability, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.mDeviceType);
        parcel.writeString(this.mDeviceName);
        parcel.writeString(this.mDeviceId);
        parcel.writeString(this.mUidHash);
        parcel.writeInt(this.mGroupId);
        parcel.writeLong(this.mNoGroupId);
        parcel.writeInt(this.mDiscMediumTypes);
        parcel.writeInt(this.mConnMediumTypes);
        parcel.writeByte(this.mIsCutOff ? (byte) 1 : (byte) 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public DeviceInfo(Parcel parcel) {
        this.mDeviceType = parcel.readInt();
        this.mDeviceName = parcel.readString();
        this.mDeviceId = parcel.readString();
        this.mUidHash = parcel.readString();
        this.mGroupId = parcel.readInt();
        this.mNoGroupId = parcel.readLong();
        this.mDiscMediumTypes = parcel.readInt();
        this.mConnMediumTypes = parcel.readInt();
        this.mIsCutOff = parcel.readByte() != 0;
    }
}
