package com.xiaomi.continuity.netbus;

import A.Q;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes5.dex */
public final class StartAdvertisingOptionsV2 implements Parcelable {
    public static final Parcelable.Creator<StartAdvertisingOptionsV2> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f18645a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f18646c;
    public boolean d;
    public boolean e;

    public class a implements Parcelable.Creator<StartAdvertisingOptionsV2> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final StartAdvertisingOptionsV2 createFromParcel(Parcel parcel) {
            int i10 = parcel.readInt();
            int iDataPosition = parcel.dataPosition();
            StartAdvertisingOptionsV2 startAdvertisingOptionsV2 = new StartAdvertisingOptionsV2();
            startAdvertisingOptionsV2.b = 1;
            startAdvertisingOptionsV2.d = false;
            startAdvertisingOptionsV2.e = false;
            parcel.readInt();
            startAdvertisingOptionsV2.f18645a = parcel.readInt();
            startAdvertisingOptionsV2.b = parcel.readInt();
            startAdvertisingOptionsV2.f18646c = parcel.readInt();
            startAdvertisingOptionsV2.d = parcel.readByte() != 0;
            startAdvertisingOptionsV2.e = parcel.readByte() != 0;
            parcel.setDataPosition(iDataPosition + i10);
            return startAdvertisingOptionsV2;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final StartAdvertisingOptionsV2[] newArray(int i10) {
            return new StartAdvertisingOptionsV2[i10];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("StartAdvertisingOptionsV2{mMediumType=");
        sb2.append(this.f18645a);
        sb2.append(", mDataType=");
        sb2.append(this.b);
        sb2.append(", mFrequency=");
        sb2.append(this.f18646c);
        sb2.append(", mWaitForEnvSatisfied=");
        sb2.append(this.d);
        sb2.append(", mWorkWhenScreenOff=");
        return Q.g(sb2, this.e, '}');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iDataPosition = parcel.dataPosition();
        parcel.writeInt(0);
        int iDataPosition2 = parcel.dataPosition();
        parcel.writeInt(0);
        parcel.writeInt(this.f18645a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.f18646c);
        parcel.writeByte(this.d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.e ? (byte) 1 : (byte) 0);
        int iDataPosition3 = parcel.dataPosition();
        parcel.setDataPosition(iDataPosition);
        parcel.writeInt(iDataPosition3 - iDataPosition2);
        parcel.setDataPosition(iDataPosition3);
    }
}
