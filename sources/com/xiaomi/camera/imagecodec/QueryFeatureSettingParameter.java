package com.xiaomi.camera.imagecodec;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes5.dex */
public class QueryFeatureSettingParameter implements Parcelable {
    public static final Parcelable.Creator<QueryFeatureSettingParameter> CREATOR = new Parcelable.Creator<QueryFeatureSettingParameter>() { // from class: com.xiaomi.camera.imagecodec.QueryFeatureSettingParameter.1
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object; */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public QueryFeatureSettingParameter createFromParcel(Parcel parcel) {
            return new QueryFeatureSettingParameter(parcel);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: newArray(I)[Ljava/lang/Object; */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public QueryFeatureSettingParameter[] newArray(int i10) {
            return new QueryFeatureSettingParameter[i10];
        }
    };
    private int mActiveCameraId;
    private long mExposureTime;
    private int mFeatureType;
    private int mISO;
    private boolean mIsQuickShot;

    public static final class Builder {
        private final QueryFeatureSettingParameter mParameter = new QueryFeatureSettingParameter();

        public QueryFeatureSettingParameter build() {
            return this.mParameter;
        }

        public Builder setActiveCameraId(int i10) {
            this.mParameter.mActiveCameraId = i10;
            return this;
        }

        public Builder setExposureTime(long j10) {
            this.mParameter.mExposureTime = j10;
            return this;
        }

        public Builder setFeatureType(int i10) {
            this.mParameter.mFeatureType = i10;
            return this;
        }

        public Builder setISO(int i10) {
            this.mParameter.mISO = i10;
            return this;
        }

        public Builder setQuickShot(boolean z4) {
            this.mParameter.mIsQuickShot = z4;
            return this;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getActiveCameraId() {
        return this.mActiveCameraId;
    }

    public long getExposureTime() {
        return this.mExposureTime;
    }

    public int getFeatureType() {
        return this.mFeatureType;
    }

    public int getISO() {
        return this.mISO;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.mActiveCameraId);
        parcel.writeInt(this.mFeatureType);
        parcel.writeInt(this.mISO);
        parcel.writeLong(this.mExposureTime);
        parcel.writeByte(this.mIsQuickShot ? (byte) 1 : (byte) 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private QueryFeatureSettingParameter() {
        this.mFeatureType = 1;
    }

    public QueryFeatureSettingParameter(Parcel parcel) {
        this.mActiveCameraId = parcel.readInt();
        this.mFeatureType = parcel.readInt();
        this.mISO = parcel.readInt();
        this.mExposureTime = parcel.readLong();
        this.mIsQuickShot = parcel.readByte() == 1;
    }
}
