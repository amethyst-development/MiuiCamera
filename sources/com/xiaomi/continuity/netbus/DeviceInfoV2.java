package com.xiaomi.continuity.netbus;

import A.N;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class DeviceInfoV2 implements Parcelable {
    public static final Parcelable.Creator<DeviceInfoV2> CREATOR = new a();
    private static final int mLocalVer = 0;
    private DeviceInfo mDeviceInfo;
    private int mScreenState;

    public class a implements Parcelable.Creator<DeviceInfoV2> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final DeviceInfoV2 createFromParcel(Parcel parcel) {
            int i10 = parcel.readInt();
            int iDataPosition = parcel.dataPosition();
            DeviceInfoV2 deviceInfoV2 = new DeviceInfoV2(parcel, parcel.readInt(), null);
            parcel.setDataPosition(iDataPosition + i10);
            return deviceInfoV2;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final DeviceInfoV2[] newArray(int i10) {
            return new DeviceInfoV2[i10];
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private DeviceInfoV2() {
        this.mDeviceInfo = new DeviceInfo();
    }

    private /* synthetic */ void lambda$writeToParcel$0(Parcel parcel, int i10, Parcel parcel2, int i11) {
        parcel.writeInt(0);
        this.mDeviceInfo.writeToParcel(parcel, i10);
        parcel.writeInt(this.mScreenState);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getCapability() {
        return this.mDeviceInfo.getCapability();
    }

    public int getConnectMediumTypes() {
        return this.mDeviceInfo.getConnectMediumTypes();
    }

    public String getDeviceId() {
        return this.mDeviceInfo.getDeviceId();
    }

    public DeviceInfo getDeviceInfo() {
        return this.mDeviceInfo;
    }

    public String getDeviceName() {
        return this.mDeviceInfo.getDeviceName();
    }

    public int getDeviceType() {
        return this.mDeviceInfo.getDeviceType();
    }

    public int getDiscoveryMediumTypes() {
        return this.mDeviceInfo.getDiscoveryMediumTypes();
    }

    public int getGroupId() {
        return this.mDeviceInfo.getGroupId();
    }

    public boolean getIsCutOff() {
        return this.mDeviceInfo.getIsCutOff();
    }

    public long getNoGroupId() {
        return this.mDeviceInfo.getNoGroupId();
    }

    public int getScreenState() {
        return this.mScreenState;
    }

    public String getUidHash() {
        return this.mDeviceInfo.getUidHash();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("DeviceInfo{mDeviceType=");
        sb2.append(this.mDeviceInfo.getDeviceType());
        sb2.append(", mDeviceName='");
        sb2.append(this.mDeviceInfo.getDeviceName());
        sb2.append("', mDeviceId='");
        sb2.append(this.mDeviceInfo.getDeviceId());
        sb2.append("', mUidHash=");
        sb2.append(this.mDeviceInfo.getUidHash());
        sb2.append(", mGroupId=");
        sb2.append(Integer.toHexString(this.mDeviceInfo.getGroupId()));
        sb2.append(", mNoGroupId=");
        sb2.append(Long.toHexString(this.mDeviceInfo.getNoGroupId()));
        sb2.append(", mDiscMediumTypes=");
        sb2.append(Integer.toHexString(this.mDeviceInfo.getDiscoveryMediumTypes()));
        sb2.append(", mConnMediumTypes=");
        sb2.append(Integer.toHexString(this.mDeviceInfo.getConnectMediumTypes()));
        sb2.append(", mIsCutOff=");
        sb2.append(this.mDeviceInfo.getIsCutOff());
        sb2.append(", mCapability=");
        sb2.append(this.mDeviceInfo.getCapability());
        sb2.append(", mScreenState=");
        return N.h(sb2, this.mScreenState, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iDataPosition = parcel.dataPosition();
        parcel.writeInt(0);
        int iDataPosition2 = parcel.dataPosition();
        lambda$writeToParcel$0(parcel, i10, parcel, i10);
        int iDataPosition3 = parcel.dataPosition();
        parcel.setDataPosition(iDataPosition);
        parcel.writeInt(iDataPosition3 - iDataPosition2);
        parcel.setDataPosition(iDataPosition3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private DeviceInfoV2(Parcel parcel, int i10) {
        this.mDeviceInfo = new DeviceInfo(parcel);
        this.mScreenState = parcel.readInt();
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR (r1v0 android.os.Parcel), (r2v0 int) A[MD:(android.os.Parcel, int):void (m)] (LINE:3) call: com.xiaomi.continuity.netbus.DeviceInfoV2.<init>(android.os.Parcel, int):void type: THIS */
    public /* synthetic */ DeviceInfoV2(Parcel parcel, int i10, a aVar) {
        this(parcel, i10);
    }

    public DeviceInfoV2(DeviceInfo deviceInfo) {
        Objects.requireNonNull(deviceInfo);
        this.mDeviceInfo = deviceInfo;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:5) call: com.xiaomi.continuity.netbus.DeviceInfoV2.<init>():void type: THIS */
    public /* synthetic */ DeviceInfoV2(a aVar) {
        this();
    }
}
