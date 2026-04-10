package vendor.xiaomi.hardware.aidlbgservice;

import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes8.dex */
public class CallbackInfo implements Parcelable {
    public static final Parcelable.Creator<CallbackInfo> CREATOR = new a();
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f29435c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29434a = 0;
    public int d = 0;

    public class a implements Parcelable.Creator<CallbackInfo> {
        /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final CallbackInfo createFromParcel(Parcel parcel) {
            CallbackInfo callbackInfo = new CallbackInfo();
            int iDataPosition = parcel.dataPosition();
            int i10 = parcel.readInt();
            try {
                if (i10 < 4) {
                    throw new BadParcelableException("Parcelable too small");
                }
                if (parcel.dataPosition() - iDataPosition < i10) {
                    callbackInfo.f29434a = parcel.readInt();
                    if (parcel.dataPosition() - iDataPosition < i10) {
                        callbackInfo.b = parcel.readString();
                        if (parcel.dataPosition() - iDataPosition < i10) {
                            callbackInfo.f29435c = parcel.readString();
                            if (parcel.dataPosition() - iDataPosition < i10) {
                                callbackInfo.d = parcel.readInt();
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
                } else if (iDataPosition > Integer.MAX_VALUE - i10) {
                    throw new BadParcelableException("Overflow in the size of parcelable");
                }
                parcel.setDataPosition(iDataPosition + i10);
                return callbackInfo;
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
        public final CallbackInfo[] newArray(int i10) {
            return new CallbackInfo[i10];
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
        parcel.writeInt(this.f29434a);
        parcel.writeString(this.b);
        parcel.writeString(this.f29435c);
        parcel.writeInt(this.d);
        int iDataPosition2 = parcel.dataPosition();
        parcel.setDataPosition(iDataPosition);
        parcel.writeInt(iDataPosition2 - iDataPosition);
        parcel.setDataPosition(iDataPosition2);
    }
}
