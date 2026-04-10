package com.xiaomi.continuity.netbus;

import A.Q;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes5.dex */
public final class StartDiscoveryOptionsV2 implements Parcelable {
    public static final Parcelable.Creator<StartDiscoveryOptionsV2> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f18651a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f18652c;
    public boolean d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f18653f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f18654g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f18655h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f18656i;

    public class a implements Parcelable.Creator<StartDiscoveryOptionsV2> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final StartDiscoveryOptionsV2 createFromParcel(Parcel parcel) {
            int i10 = parcel.readInt();
            int iDataPosition = parcel.dataPosition();
            StartDiscoveryOptionsV2 startDiscoveryOptionsV2 = new StartDiscoveryOptionsV2();
            startDiscoveryOptionsV2.b = 1;
            startDiscoveryOptionsV2.f18655h = false;
            startDiscoveryOptionsV2.f18656i = false;
            parcel.readInt();
            startDiscoveryOptionsV2.f18651a = parcel.readInt();
            startDiscoveryOptionsV2.b = parcel.readInt();
            startDiscoveryOptionsV2.f18652c = parcel.readInt();
            startDiscoveryOptionsV2.d = parcel.readByte() != 0;
            startDiscoveryOptionsV2.e = parcel.readByte() != 0;
            startDiscoveryOptionsV2.f18653f = parcel.readByte() != 0;
            startDiscoveryOptionsV2.f18654g = parcel.readByte() != 0;
            startDiscoveryOptionsV2.f18655h = parcel.readByte() != 0;
            startDiscoveryOptionsV2.f18656i = parcel.readByte() != 0;
            parcel.setDataPosition(iDataPosition + i10);
            return startDiscoveryOptionsV2;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final StartDiscoveryOptionsV2[] newArray(int i10) {
            return new StartDiscoveryOptionsV2[i10];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("StartDiscoveryOptionsV2{mMediumType=");
        sb2.append(this.f18651a);
        sb2.append(", mFrequency=");
        sb2.append(this.f18652c);
        sb2.append(", mDataType=");
        sb2.append(this.b);
        sb2.append(", mSameAccount=");
        sb2.append(this.d);
        sb2.append(", mRealtime=");
        sb2.append(this.f18654g);
        sb2.append(", mWaitForEnvSatisfied=");
        sb2.append(this.f18655h);
        sb2.append(", mWorkWhenScreenOff=");
        return Q.g(sb2, this.f18656i, '}');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iDataPosition = parcel.dataPosition();
        parcel.writeInt(0);
        int iDataPosition2 = parcel.dataPosition();
        parcel.writeInt(0);
        parcel.writeInt(this.f18651a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.f18652c);
        parcel.writeByte(this.d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.e ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f18653f ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f18654g ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f18655h ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f18656i ? (byte) 1 : (byte) 0);
        int iDataPosition3 = parcel.dataPosition();
        parcel.setDataPosition(iDataPosition);
        parcel.writeInt(iDataPosition3 - iDataPosition2);
        parcel.setDataPosition(iDataPosition3);
    }
}
