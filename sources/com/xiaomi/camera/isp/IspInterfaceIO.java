package com.xiaomi.camera.isp;

import A.X;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.xiaomi.camera.imagecodec.HashCodeHelpers;
import com.xiaomi.camera.imagecodec.OutputConfiguration;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class IspInterfaceIO implements Parcelable {
    public static final Parcelable.Creator<IspInterfaceIO> CREATOR = new Parcelable.Creator<IspInterfaceIO>() { // from class: com.xiaomi.camera.isp.IspInterfaceIO.1
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object; */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public IspInterfaceIO createFromParcel(Parcel parcel) {
            return new IspInterfaceIO(parcel);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: newArray(I)[Ljava/lang/Object; */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public IspInterfaceIO[] newArray(int i10) {
            return new IspInterfaceIO[i10];
        }
    };
    public boolean isIdle;
    private OutputConfiguration mPicOutputConfiguration;
    public int mRawFormat;
    private Size mRawInputSize;
    private Size mYuvInputSize;
    private OutputConfiguration mYuvOutputConfiguration;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public IspInterfaceIO(@NonNull Size size, @Nullable Size size2, @NonNull OutputConfiguration outputConfiguration, int i10) {
        this.mYuvInputSize = size;
        this.mPicOutputConfiguration = outputConfiguration;
        if (size2 != null) {
            this.mRawInputSize = size2;
            this.mYuvOutputConfiguration = new OutputConfiguration(size.getWidth(), size.getHeight(), 35);
        }
        this.mRawFormat = i10;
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
        IspInterfaceIO ispInterfaceIO = (IspInterfaceIO) obj;
        Size size = this.mRawInputSize;
        return size == null ? this.mYuvInputSize.equals(ispInterfaceIO.mYuvInputSize) && this.mPicOutputConfiguration.equals(ispInterfaceIO.mPicOutputConfiguration) && this.mRawFormat == ispInterfaceIO.mRawFormat : size.equals(ispInterfaceIO.mRawInputSize) && this.mYuvInputSize.equals(ispInterfaceIO.mYuvInputSize) && this.mPicOutputConfiguration.equals(ispInterfaceIO.mPicOutputConfiguration) && this.mRawFormat == ispInterfaceIO.mRawFormat;
    }

    public OutputConfiguration getPicOutputConfiguration() {
        return this.mPicOutputConfiguration;
    }

    public Size getRawInputSize() {
        return this.mRawInputSize;
    }

    public Size getYuvInputSize() {
        return this.mYuvInputSize;
    }

    public OutputConfiguration getYuvOutputConfiguration() {
        return this.mYuvOutputConfiguration;
    }

    public int hashCode() {
        Size size = this.mRawInputSize;
        return size == null ? HashCodeHelpers.hashCode(this.mYuvInputSize.getWidth(), this.mYuvInputSize.getHeight(), this.mPicOutputConfiguration.hashCode(), this.mRawFormat) : HashCodeHelpers.hashCode(size.getWidth(), this.mRawInputSize.getHeight(), this.mYuvInputSize.getWidth(), this.mYuvInputSize.getHeight(), this.mPicOutputConfiguration.hashCode(), this.mRawFormat);
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        Size size = this.mRawInputSize;
        if (size != null) {
            Locale locale = Locale.ENGLISH;
            sb2.append(X.g(size.getWidth(), this.mRawInputSize.getHeight(), "RawInputSize: ", "x", " "));
        }
        Locale locale2 = Locale.ENGLISH;
        sb2.append(X.g(this.mYuvInputSize.getWidth(), this.mYuvInputSize.getHeight(), "YuvInputSize: ", "x", " "));
        sb2.append("rawFormat: " + this.mRawFormat + " ");
        sb2.append(this.mPicOutputConfiguration.toString());
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        if (parcel == null) {
            throw new IllegalArgumentException("dest must not be null");
        }
        parcel.writeInt(this.mYuvInputSize.getWidth());
        parcel.writeInt(this.mYuvInputSize.getHeight());
        parcel.writeParcelable(this.mPicOutputConfiguration, 0);
        if (this.mRawInputSize != null) {
            parcel.writeInt(1);
            parcel.writeInt(this.mRawInputSize.getWidth());
            parcel.writeInt(this.mRawInputSize.getHeight());
            parcel.writeParcelable(this.mYuvOutputConfiguration, 0);
        } else {
            parcel.writeInt(0);
        }
        parcel.writeInt(this.mRawFormat);
    }

    public IspInterfaceIO(@NonNull Size size, @Nullable Size size2, @NonNull OutputConfiguration outputConfiguration) {
        this(size, size2, outputConfiguration, 32);
    }

    public IspInterfaceIO(Parcel parcel) {
        this.mYuvInputSize = new Size(parcel.readInt(), parcel.readInt());
        this.mPicOutputConfiguration = new OutputConfiguration(parcel);
        if (parcel.readInt() > 0) {
            this.mRawInputSize = new Size(parcel.readInt(), parcel.readInt());
            this.mYuvOutputConfiguration = new OutputConfiguration(parcel);
        }
        this.mRawFormat = parcel.readInt();
    }
}
