package com.xiaomi.continuity.netbus;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class DiscoveryData implements Parcelable {
    public static final Parcelable.Creator<DiscoveryData> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f18630a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f18631c;
    public byte[] d;

    public class a implements Parcelable.Creator<DiscoveryData> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final DiscoveryData createFromParcel(Parcel parcel) {
            DiscoveryData discoveryData = new DiscoveryData();
            discoveryData.f18630a = parcel.readInt();
            discoveryData.b = parcel.readInt();
            int i10 = parcel.readInt();
            if (i10 > 0) {
                byte[] bArr = new byte[i10];
                discoveryData.f18631c = bArr;
                parcel.readByteArray(bArr);
            }
            int i11 = parcel.readInt();
            if (i11 > 0) {
                byte[] bArr2 = new byte[i11];
                discoveryData.d = bArr2;
                parcel.readByteArray(bArr2);
            }
            return discoveryData;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final DiscoveryData[] newArray(int i10) {
            return new DiscoveryData[i10];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "DiscoveryData{mMediumType=" + this.f18630a + ", mDataType=" + this.b + ", mData=" + Arrays.toString(this.f18631c) + ", mExtendData=" + Arrays.toString(this.d) + '}';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f18630a);
        parcel.writeInt(this.b);
        byte[] bArr = this.f18631c;
        if (bArr == null || bArr.length == 0) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(bArr);
        }
        byte[] bArr2 = this.d;
        if (bArr2 == null || bArr2.length == 0) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(bArr2.length);
            parcel.writeByteArray(bArr2);
        }
    }
}
