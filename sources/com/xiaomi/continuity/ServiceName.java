package com.xiaomi.continuity;

import A.W;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class ServiceName implements Parcelable {
    public static final Parcelable.Creator<ServiceName> CREATOR = new a();
    private String name;
    private String packageName;

    public class a implements Parcelable.Creator<ServiceName> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final ServiceName createFromParcel(Parcel parcel) {
            return new ServiceName(parcel);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final ServiceName[] newArray(int i10) {
            return new ServiceName[i10];
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ServiceName(Parcel parcel) {
        this.packageName = parcel.readString();
        this.name = parcel.readString();
    }

    public static ServiceName parse(String str) {
        String[] strArrSplit;
        if (str == null || str.length() == 0 || (strArrSplit = str.split(":")) == null || strArrSplit.length == 0) {
            return null;
        }
        if (strArrSplit.length == 1) {
            if (strArrSplit[0].contains(":")) {
                return null;
            }
            return new ServiceName(strArrSplit[0]);
        }
        if (strArrSplit[0].contains(":") || strArrSplit[1].contains(":")) {
            return null;
        }
        return new ServiceName(strArrSplit[0], strArrSplit[1]);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ServiceName serviceName = (ServiceName) obj;
        return Objects.equals(this.packageName, serviceName.packageName) && Objects.equals(this.name, serviceName.name);
    }

    public String getName() {
        return this.name;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public int hashCode() {
        return Objects.hash(this.packageName, this.name);
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public String toMergeString() {
        StringBuilder sb2;
        if (this.packageName == null) {
            sb2 = new StringBuilder(":");
        } else {
            sb2 = new StringBuilder();
            sb2.append(this.packageName);
            sb2.append(":");
        }
        sb2.append(this.name);
        return sb2.toString();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ServiceName{packageName='");
        sb2.append(this.packageName);
        sb2.append("', name='");
        return W.h(sb2, this.name, "'}");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.packageName);
        parcel.writeString(this.name);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ServiceName(String str) {
        this.name = str;
    }

    public ServiceName(String str, String str2) {
        this.packageName = str;
        this.name = str2;
    }
}
