package com.xiaomi.continuity.netbus;

import A.C0644w3;
import A.X;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes5.dex */
public final class DeviceQosInfo implements Parcelable {
    public static final Parcelable.Creator<DeviceQosInfo> CREATOR = new a();
    public static final String KEY_QOS_TRANS_RTT_AVG = "transfer.rtt.avg";
    public static final String KEY_QOS_TRANS_RTT_JITTER = "transfer.jitter";
    public static final String KEY_QOS_TRANS_RTT_MAX = "transfer.rtt.max";
    public static final String KEY_QOS_TRANS_RTT_MIN = "transfer.rtt.max";
    public static final String KEY_QOS_TRANS_RTT_WEIGHT_RTT = "transfer.rtt.weight";
    private static final String KYE_HDR = "medium-";
    private static final int VERSION = 0;
    private int mConnMediumTypes;
    private String mDeviceId;
    private Bundle mQosInfoList;

    public static class Builder {
        private final DeviceQosInfo mQosInfo = new DeviceQosInfo((a) null);

        public DeviceQosInfo build() {
            return this.mQosInfo;
        }

        public Builder setConnectMediumTypes(int i10) {
            this.mQosInfo.mConnMediumTypes = i10;
            return this;
        }

        public Builder setDeviceId(String str) {
            this.mQosInfo.mDeviceId = str;
            return this;
        }

        public Builder setMediumQosInfo(int i10, Bundle bundle) {
            this.mQosInfo.addQosInfo(i10, bundle);
            return this;
        }
    }

    public class a implements Parcelable.Creator<DeviceQosInfo> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final DeviceQosInfo createFromParcel(Parcel parcel) {
            int i10 = parcel.readInt();
            int iDataPosition = parcel.dataPosition();
            try {
                return new DeviceQosInfo(parcel, null);
            } finally {
                parcel.setDataPosition(iDataPosition + i10);
            }
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final DeviceQosInfo[] newArray(int i10) {
            return new DeviceQosInfo[i10];
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private DeviceQosInfo() {
        this.mDeviceId = "";
        this.mConnMediumTypes = 0;
        this.mQosInfoList = null;
        this.mQosInfoList = new Bundle();
    }

    private String getQosInfoStr(int i10) {
        Bundle qosInfo = getQosInfo(i10);
        if (qosInfo == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder(64);
        sb2.append("{");
        for (String str : qosInfo.keySet()) {
            X.n(sb2, " ", str, "=");
            sb2.append(qosInfo.get(str));
        }
        sb2.append(" }");
        return sb2.toString();
    }

    private /* synthetic */ Integer lambda$toString$1(StringBuilder sb2, Long l8) {
        int iIntValue = l8.intValue();
        sb2.append(" medium[");
        sb2.append(iIntValue);
        sb2.append("]=");
        sb2.append(getQosInfoStr(iIntValue));
        return 0;
    }

    private /* synthetic */ void lambda$writeToParcel$0(Parcel parcel, Parcel parcel2, int i10) {
        parcel.writeInt(0);
        parcel.writeString(this.mDeviceId);
        parcel.writeInt(this.mConnMediumTypes);
        parcel.writeBundle(this.mQosInfoList);
    }

    public void addQosInfo(int i10, Bundle bundle) {
        String strI = C0644w3.i(KYE_HDR, i10);
        this.mQosInfoList.remove(strI);
        this.mQosInfoList.putBundle(strI, bundle);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getConnectMediumTypes() {
        return this.mConnMediumTypes;
    }

    public String getDeviceId() {
        return this.mDeviceId;
    }

    public Bundle getQosInfo(int i10) {
        return this.mQosInfoList.getBundle(C0644w3.i(KYE_HDR, i10));
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("DeviceInfo@");
        sb2.append(hashCode());
        sb2.append("{mDeviceId=");
        sb2.append(this.mDeviceId);
        sb2.append(" mConnMediumTypes=");
        sb2.append(this.mConnMediumTypes);
        long j10 = this.mConnMediumTypes;
        if (j10 > 0) {
            while (true) {
                long j11 = (j10 - 1) & j10;
                Integer numLambda$toString$1 = lambda$toString$1(sb2, Long.valueOf((~j11) & j10));
                if (numLambda$toString$1 != null) {
                    numLambda$toString$1.getClass();
                }
                if (j11 == 0) {
                    break;
                }
                j10 &= j11;
            }
        }
        return sb2.toString();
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
    private DeviceQosInfo(Parcel parcel) {
        this.mDeviceId = "";
        this.mConnMediumTypes = 0;
        this.mQosInfoList = null;
        parcel.readInt();
        this.mDeviceId = parcel.readString();
        this.mConnMediumTypes = parcel.readInt();
        this.mQosInfoList = parcel.readBundle();
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR (r1v0 android.os.Parcel) A[MD:(android.os.Parcel):void (m)] (LINE:3) call: com.xiaomi.continuity.netbus.DeviceQosInfo.<init>(android.os.Parcel):void type: THIS */
    public /* synthetic */ DeviceQosInfo(Parcel parcel, a aVar) {
        this(parcel);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:4) call: com.xiaomi.continuity.netbus.DeviceQosInfo.<init>():void type: THIS */
    public /* synthetic */ DeviceQosInfo(a aVar) {
        this();
    }
}
