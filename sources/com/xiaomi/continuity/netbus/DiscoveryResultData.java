package com.xiaomi.continuity.netbus;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class DiscoveryResultData implements Parcelable {
    public static final Parcelable.Creator<DiscoveryResultData> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashMap f18632a = new HashMap();

    public class a implements Parcelable.Creator<DiscoveryResultData> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final DiscoveryResultData createFromParcel(Parcel parcel) {
            DiscoveryResultData discoveryResultData = new DiscoveryResultData();
            discoveryResultData.f18632a = new HashMap();
            discoveryResultData.f18632a = parcel.readHashMap(DiscoveryResultData.class.getClassLoader());
            return discoveryResultData;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final DiscoveryResultData[] newArray(int i10) {
            return new DiscoveryResultData[i10];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "DiscoveryResultData{mDiscResult=" + this.f18632a + '}';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeMap(this.f18632a);
    }
}
