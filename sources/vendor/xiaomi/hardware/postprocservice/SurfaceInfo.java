package vendor.xiaomi.hardware.postprocservice;

import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes8.dex */
public class SurfaceInfo implements Parcelable {
    public static final Parcelable.Creator<SurfaceInfo> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29446a = 0;
    public int b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f29447c = 0;

    public class a implements Parcelable.Creator<SurfaceInfo> {
        /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final SurfaceInfo createFromParcel(Parcel parcel) {
            SurfaceInfo surfaceInfo = new SurfaceInfo();
            int iDataPosition = parcel.dataPosition();
            int i10 = parcel.readInt();
            try {
                if (i10 < 4) {
                    throw new BadParcelableException("Parcelable too small");
                }
                if (parcel.dataPosition() - iDataPosition < i10) {
                    surfaceInfo.f29446a = parcel.readInt();
                    if (parcel.dataPosition() - iDataPosition < i10) {
                        surfaceInfo.b = parcel.readInt();
                        if (parcel.dataPosition() - iDataPosition < i10) {
                            surfaceInfo.f29447c = parcel.readInt();
                            if (iDataPosition > Integer.MAX_VALUE - i10) {
                                throw new BadParcelableException("Overflow in the size of parcelable");
                            }
                        } else if (iDataPosition > Integer.MAX_VALUE - i10) {
                            throw new BadParcelableException("Overflow in the size of parcelable");
                        }
                    } else if (iDataPosition > Integer.MAX_VALUE - i10) {
                        throw new BadParcelableException("Overflow in the size of parcelable");
                    }
                } else if (iDataPosition > Integer.MAX_VALUE - i10) {
                    throw new BadParcelableException("Overflow in the size of parcelable");
                }
                parcel.setDataPosition(iDataPosition + i10);
                return surfaceInfo;
            } catch (Throwable th2) {
                if (iDataPosition > Integer.MAX_VALUE - i10) {
                    throw new BadParcelableException("Overflow in the size of parcelable");
                }
                parcel.setDataPosition(iDataPosition + i10);
                throw th2;
            }
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final SurfaceInfo[] newArray(int i10) {
            return new SurfaceInfo[i10];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iDataPosition = parcel.dataPosition();
        parcel.writeInt(0);
        parcel.writeInt(this.f29446a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.f29447c);
        int iDataPosition2 = parcel.dataPosition();
        parcel.setDataPosition(iDataPosition);
        parcel.writeInt(iDataPosition2 - iDataPosition);
        parcel.setDataPosition(iDataPosition2);
    }
}
