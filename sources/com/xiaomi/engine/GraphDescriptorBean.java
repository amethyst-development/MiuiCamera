package com.xiaomi.engine;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class GraphDescriptorBean implements Parcelable {
    public static final Parcelable.Creator<GraphDescriptorBean> CREATOR = new Parcelable.Creator<GraphDescriptorBean>() { // from class: com.xiaomi.engine.GraphDescriptorBean.1
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object; */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GraphDescriptorBean createFromParcel(Parcel parcel) {
            return new GraphDescriptorBean(parcel);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: newArray(I)[Ljava/lang/Object; */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GraphDescriptorBean[] newArray(int i10) {
            return new GraphDescriptorBean[i10];
        }
    };
    private int mCameraCombinationMode;
    private boolean mIsSnapshot;
    private int mOperationModeID;
    private int mStreamNumber;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public GraphDescriptorBean() {
        this.mOperationModeID = 0;
        this.mStreamNumber = 0;
        this.mIsSnapshot = true;
        this.mCameraCombinationMode = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GraphDescriptorBean)) {
            return false;
        }
        GraphDescriptorBean graphDescriptorBean = (GraphDescriptorBean) obj;
        return this.mOperationModeID == graphDescriptorBean.mOperationModeID && this.mStreamNumber == graphDescriptorBean.mStreamNumber && this.mIsSnapshot == graphDescriptorBean.mIsSnapshot && this.mCameraCombinationMode == graphDescriptorBean.mCameraCombinationMode;
    }

    public int getCameraCombinationMode() {
        return this.mCameraCombinationMode;
    }

    public int getOperationModeID() {
        return this.mOperationModeID;
    }

    public int getStreamNumber() {
        return this.mStreamNumber;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mOperationModeID), Integer.valueOf(this.mStreamNumber), Boolean.valueOf(this.mIsSnapshot), Integer.valueOf(this.mCameraCombinationMode));
    }

    public boolean isSnapshot() {
        return this.mIsSnapshot;
    }

    public void setCameraCombinationMode(int i10) {
        this.mCameraCombinationMode = i10;
    }

    public void setOperationModeID(int i10) {
        this.mOperationModeID = i10;
    }

    public void setSnapshot(boolean z4) {
        this.mIsSnapshot = z4;
    }

    public void setStreamNumber(int i10) {
        this.mStreamNumber = i10;
    }

    public String toString() {
        return String.format(Locale.ENGLISH, "GraphDescriptorBean{mOperationModeID=%s, mStreamNumber=%s, mIsSnapshot=%s, mCameraCombinationMode=0x%x}", Integer.valueOf(this.mOperationModeID), Integer.valueOf(this.mStreamNumber), Boolean.valueOf(this.mIsSnapshot), Integer.valueOf(this.mCameraCombinationMode));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.mOperationModeID);
        parcel.writeInt(this.mStreamNumber);
        parcel.writeByte(this.mIsSnapshot ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.mCameraCombinationMode);
    }

    public GraphDescriptorBean(int i10, int i11, boolean z4, int i12) {
        this.mOperationModeID = i10;
        this.mStreamNumber = i11;
        this.mIsSnapshot = z4;
        this.mCameraCombinationMode = i12;
    }

    public GraphDescriptorBean(Parcel parcel) {
        this.mOperationModeID = parcel.readInt();
        this.mStreamNumber = parcel.readInt();
        this.mIsSnapshot = parcel.readByte() != 0;
        this.mCameraCombinationMode = parcel.readInt();
    }
}
