package com.xiaomi.continuity.netbus;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class AdvertisingResultData implements Parcelable {
    public static final Parcelable.Creator<AdvertisingResultData> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashMap f18628a = new HashMap();

    public class a implements Parcelable.Creator<AdvertisingResultData> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final AdvertisingResultData createFromParcel(Parcel parcel) {
            AdvertisingResultData advertisingResultData = new AdvertisingResultData();
            advertisingResultData.f18628a = new HashMap();
            advertisingResultData.f18628a = parcel.readHashMap(AdvertisingResultData.class.getClassLoader());
            return advertisingResultData;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final AdvertisingResultData[] newArray(int i10) {
            return new AdvertisingResultData[i10];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "AdvertisingResultData{mAdvResult=" + this.f18628a + '}';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeMap(this.f18628a);
    }
}
