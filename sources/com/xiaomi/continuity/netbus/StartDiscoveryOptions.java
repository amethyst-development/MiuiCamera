package com.xiaomi.continuity.netbus;

import A.Q;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes5.dex */
public final class StartDiscoveryOptions implements Parcelable {
    public static final Parcelable.Creator<StartDiscoveryOptions> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f18647a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f18648c;
    public boolean d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f18649f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f18650g;

    public class a implements Parcelable.Creator<StartDiscoveryOptions> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final StartDiscoveryOptions createFromParcel(Parcel parcel) {
            StartDiscoveryOptions startDiscoveryOptions = new StartDiscoveryOptions();
            startDiscoveryOptions.b = 1;
            startDiscoveryOptions.f18647a = parcel.readInt();
            startDiscoveryOptions.b = parcel.readInt();
            startDiscoveryOptions.f18648c = parcel.readInt();
            startDiscoveryOptions.d = parcel.readByte() != 0;
            startDiscoveryOptions.e = parcel.readByte() != 0;
            startDiscoveryOptions.f18649f = parcel.readByte() != 0;
            startDiscoveryOptions.f18650g = parcel.readByte() != 0;
            return startDiscoveryOptions;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final StartDiscoveryOptions[] newArray(int i10) {
            return new StartDiscoveryOptions[i10];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("StartDiscoveryOptions{mMediumType=");
        sb2.append(this.f18647a);
        sb2.append(", mFrequency=");
        sb2.append(this.f18648c);
        sb2.append(", mDataType=");
        sb2.append(this.b);
        sb2.append(", mSameAccount=");
        sb2.append(this.d);
        sb2.append(", mRealtime=");
        return Q.g(sb2, this.f18650g, '}');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f18647a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.f18648c);
        parcel.writeByte(this.d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.e ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f18649f ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f18650g ? (byte) 1 : (byte) 0);
    }
}
