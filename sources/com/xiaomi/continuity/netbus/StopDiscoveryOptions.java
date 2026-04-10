package com.xiaomi.continuity.netbus;

import A.N;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes5.dex */
public class StopDiscoveryOptions implements Parcelable {
    public static final Parcelable.Creator<StopDiscoveryOptions> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f18658a;
    public int b;

    public class a implements Parcelable.Creator<StopDiscoveryOptions> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final StopDiscoveryOptions createFromParcel(Parcel parcel) {
            StopDiscoveryOptions stopDiscoveryOptions = new StopDiscoveryOptions();
            stopDiscoveryOptions.b = 1;
            stopDiscoveryOptions.f18658a = parcel.readInt();
            stopDiscoveryOptions.b = parcel.readInt();
            return stopDiscoveryOptions;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final StopDiscoveryOptions[] newArray(int i10) {
            return new StopDiscoveryOptions[i10];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("StopDiscoveryOptions{mMediumType=");
        sb2.append(this.f18658a);
        sb2.append(", mDataType=");
        return N.h(sb2, this.b, '}');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f18658a);
        parcel.writeInt(this.b);
    }
}
