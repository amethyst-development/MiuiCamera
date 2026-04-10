package com.xiaomi.continuity.netbus;

import A.N;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes5.dex */
public class StopAdvertisingOptions implements Parcelable {
    public static final Parcelable.Creator<StopAdvertisingOptions> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f18657a;
    public int b;

    public class a implements Parcelable.Creator<StopAdvertisingOptions> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final StopAdvertisingOptions createFromParcel(Parcel parcel) {
            StopAdvertisingOptions stopAdvertisingOptions = new StopAdvertisingOptions();
            stopAdvertisingOptions.b = 1;
            stopAdvertisingOptions.f18657a = parcel.readInt();
            stopAdvertisingOptions.b = parcel.readInt();
            return stopAdvertisingOptions;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final StopAdvertisingOptions[] newArray(int i10) {
            return new StopAdvertisingOptions[i10];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("StopAdvertisingOptions{mMediumType=");
        sb2.append(this.f18657a);
        sb2.append(", mDataType=");
        return N.h(sb2, this.b, '}');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f18657a);
        parcel.writeInt(this.b);
    }
}
