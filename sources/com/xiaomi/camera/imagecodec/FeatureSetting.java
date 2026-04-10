package com.xiaomi.camera.imagecodec;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public class FeatureSetting implements Parcelable {
    public static final Parcelable.Creator<FeatureSetting> CREATOR = new Parcelable.Creator<FeatureSetting>() { // from class: com.xiaomi.camera.imagecodec.FeatureSetting.1
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object; */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FeatureSetting createFromParcel(Parcel parcel) {
            return new FeatureSetting(parcel);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: newArray(I)[Ljava/lang/Object; */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FeatureSetting[] newArray(int i10) {
            return new FeatureSetting[i10];
        }
    };
    private int mFrameCount;
    private long[] mTuningIndexes;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public FeatureSetting(int i10, long[] jArr) {
        this.mFrameCount = i10;
        this.mTuningIndexes = jArr;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getFrameCount() {
        return this.mFrameCount;
    }

    public long[] getTuningIndexes() {
        return this.mTuningIndexes;
    }

    public String toString() {
        return "FeatureSetting{frameCount=" + this.mFrameCount + ", tuningIndexes=" + Arrays.toString(this.mTuningIndexes) + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.mFrameCount);
        parcel.writeLongArray(this.mTuningIndexes);
    }

    public FeatureSetting(Parcel parcel) {
        this.mFrameCount = parcel.readInt();
        this.mTuningIndexes = parcel.createLongArray();
    }
}
