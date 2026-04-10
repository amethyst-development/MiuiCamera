package com.xiaomi.protocol;

import A.C0589l2;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.concurrent.futures.a;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public class IImageReaderParameterSets implements Parcelable {
    public static final Parcelable.Creator<IImageReaderParameterSets> CREATOR = new Parcelable.Creator<IImageReaderParameterSets>() { // from class: com.xiaomi.protocol.IImageReaderParameterSets.1
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object; */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public IImageReaderParameterSets createFromParcel(Parcel parcel) {
            return new IImageReaderParameterSets(parcel);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: newArray(I)[Ljava/lang/Object; */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public IImageReaderParameterSets[] newArray(int i10) {
            return new IImageReaderParameterSets[i10];
        }
    };
    public int cameraType;
    public int format;
    public int height;
    public int imageType;
    public boolean isParallel;
    private int mPhysicCameraId;
    public int maxImages;
    private boolean shouldHoldImages;
    public int width;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public IImageReaderParameterSets(int i10, int i11, int i12, int i13, int i14, int i15) {
        this.shouldHoldImages = true;
        this.mPhysicCameraId = -1;
        this.width = i10;
        this.height = i11;
        this.format = i12;
        this.maxImages = i13;
        this.imageType = i14;
        this.cameraType = i15;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof IImageReaderParameterSets)) {
            return super.equals(obj);
        }
        IImageReaderParameterSets iImageReaderParameterSets = (IImageReaderParameterSets) obj;
        return this.imageType == iImageReaderParameterSets.imageType && this.cameraType == iImageReaderParameterSets.cameraType && this.width == iImageReaderParameterSets.width && this.height == iImageReaderParameterSets.height && this.format == iImageReaderParameterSets.format && this.maxImages == iImageReaderParameterSets.maxImages && this.shouldHoldImages == iImageReaderParameterSets.shouldHoldImages && this.mPhysicCameraId == iImageReaderParameterSets.mPhysicCameraId;
    }

    public int getPhysicCameraId() {
        return this.mPhysicCameraId;
    }

    public boolean isShouldHoldImages() {
        return this.shouldHoldImages;
    }

    public void setPhysicCameraId(int i10) {
        this.mPhysicCameraId = i10;
    }

    public void setShouldHoldImages(boolean z4) {
        this.shouldHoldImages = z4;
    }

    public String toString() {
        Locale locale = Locale.ENGLISH;
        int i10 = this.width;
        int i11 = this.height;
        int i12 = this.format;
        int i13 = this.maxImages;
        int i14 = this.imageType;
        int i15 = this.cameraType;
        boolean z4 = this.shouldHoldImages;
        int i16 = this.mPhysicCameraId;
        StringBuilder sbB = C0589l2.b(i10, i11, "IImageReaderParameterSets[ ", ", ", ", ");
        a.h(sbB, i12, ", ", i13, ", ");
        a.h(sbB, i14, ", ", i15, ", ");
        sbB.append(z4);
        sbB.append(", ");
        sbB.append(i16);
        sbB.append("]");
        return sbB.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
        parcel.writeInt(this.format);
        parcel.writeInt(this.maxImages);
        parcel.writeInt(this.imageType);
        parcel.writeByte(this.shouldHoldImages ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isParallel ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.cameraType);
        parcel.writeInt(this.mPhysicCameraId);
    }

    public IImageReaderParameterSets(Parcel parcel) {
        this.shouldHoldImages = true;
        this.mPhysicCameraId = -1;
        this.width = parcel.readInt();
        this.height = parcel.readInt();
        this.format = parcel.readInt();
        this.maxImages = parcel.readInt();
        this.imageType = parcel.readInt();
        this.shouldHoldImages = parcel.readByte() != 0;
        this.isParallel = parcel.readByte() != 0;
        this.cameraType = parcel.readInt();
        this.mPhysicCameraId = parcel.readInt();
    }
}
