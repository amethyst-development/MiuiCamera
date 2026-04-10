package com.xiaomi.continuity.netbus;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes5.dex */
public class RegisterServiceResultData implements Parcelable {
    public static final Parcelable.Creator<RegisterServiceResultData> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f18642a;

    public class a implements Parcelable.Creator<RegisterServiceResultData> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final RegisterServiceResultData createFromParcel(Parcel parcel) {
            RegisterServiceResultData registerServiceResultData = new RegisterServiceResultData();
            registerServiceResultData.f18642a = parcel.readString();
            return registerServiceResultData;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final RegisterServiceResultData[] newArray(int i10) {
            return new RegisterServiceResultData[i10];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return androidx.appcompat.widget.a.h(new StringBuilder("RegisterServiceResultData{mServiceId="), this.f18642a, '}');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f18642a);
    }
}
