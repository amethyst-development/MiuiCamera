package com.xiaomi.protocol;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes6.dex */
public final class IGraphDescriptorBean implements Parcelable {
    public static final Parcelable.Creator<IGraphDescriptorBean> CREATOR = new Parcelable.Creator<IGraphDescriptorBean>() { // from class: com.xiaomi.protocol.IGraphDescriptorBean.1
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object; */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public IGraphDescriptorBean createFromParcel(Parcel parcel) {
            return new IGraphDescriptorBean(parcel);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: newArray(I)[Ljava/lang/Object; */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public IGraphDescriptorBean[] newArray(int i10) {
            return new IGraphDescriptorBean[i10];
        }
    };
    private boolean mIsFrontCamera;
    private boolean mIsSnapshot;
    private int mOperationModeID;
    private int mStreamNumber;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public IGraphDescriptorBean() {
        this.mOperationModeID = 0;
        this.mStreamNumber = 0;
        this.mIsSnapshot = true;
        this.mIsFrontCamera = false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getOperationModeID() {
        return this.mOperationModeID;
    }

    public int getStreamNumber() {
        return this.mStreamNumber;
    }

    public boolean isFrontCamera() {
        return this.mIsFrontCamera;
    }

    public boolean isSnapshot() {
        return this.mIsSnapshot;
    }

    public void setFrontCamera(boolean z4) {
        this.mIsFrontCamera = z4;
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

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.mOperationModeID);
        parcel.writeInt(this.mStreamNumber);
        parcel.writeByte(this.mIsSnapshot ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mIsFrontCamera ? (byte) 1 : (byte) 0);
    }

    public IGraphDescriptorBean(int i10, int i11, boolean z4, boolean z7) {
        this.mOperationModeID = i10;
        this.mStreamNumber = i11;
        this.mIsSnapshot = z4;
        this.mIsFrontCamera = z7;
    }

    public IGraphDescriptorBean(Parcel parcel) {
        this.mOperationModeID = parcel.readInt();
        this.mStreamNumber = parcel.readInt();
        this.mIsSnapshot = parcel.readByte() != 0;
        this.mIsFrontCamera = parcel.readByte() != 0;
    }
}
