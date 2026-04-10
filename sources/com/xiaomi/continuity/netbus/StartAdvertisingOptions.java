package com.xiaomi.continuity.netbus;

import A.N;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes5.dex */
public final class StartAdvertisingOptions implements Parcelable {
    public static final Parcelable.Creator<StartAdvertisingOptions> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f18643a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f18644c;

    public class a implements Parcelable.Creator<StartAdvertisingOptions> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final StartAdvertisingOptions createFromParcel(Parcel parcel) {
            StartAdvertisingOptions startAdvertisingOptions = new StartAdvertisingOptions();
            startAdvertisingOptions.b = 1;
            startAdvertisingOptions.f18643a = parcel.readInt();
            startAdvertisingOptions.b = parcel.readInt();
            startAdvertisingOptions.f18644c = parcel.readInt();
            return startAdvertisingOptions;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final StartAdvertisingOptions[] newArray(int i10) {
            return new StartAdvertisingOptions[i10];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("StartAdvertisingOptions{mMediumType=");
        sb2.append(this.f18643a);
        sb2.append(", mDataType=");
        sb2.append(this.b);
        sb2.append(", mFrequency=");
        return N.h(sb2, this.f18644c, '}');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f18643a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.f18644c);
    }
}
