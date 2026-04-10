package vendor.xiaomi.hardware.aidlbgservice;

import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes8.dex */
public class CallbackData implements Parcelable {
    public static final Parcelable.Creator<CallbackData> CREATOR = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f29430f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Image[] f29431g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29428a = 0;
    public int b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f29429c = 0;
    public int d = 0;
    public long e = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f29432h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f29433i = 0;

    public class a implements Parcelable.Creator<CallbackData> {
        /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final CallbackData createFromParcel(Parcel parcel) {
            CallbackData callbackData = new CallbackData();
            int iDataPosition = parcel.dataPosition();
            int i10 = parcel.readInt();
            try {
                if (i10 < 4) {
                    throw new BadParcelableException("Parcelable too small");
                }
                if (parcel.dataPosition() - iDataPosition < i10) {
                    callbackData.f29428a = parcel.readInt();
                    if (parcel.dataPosition() - iDataPosition < i10) {
                        callbackData.b = parcel.readInt();
                        if (parcel.dataPosition() - iDataPosition < i10) {
                            callbackData.f29429c = parcel.readInt();
                            if (parcel.dataPosition() - iDataPosition < i10) {
                                callbackData.d = parcel.readInt();
                                if (parcel.dataPosition() - iDataPosition < i10) {
                                    callbackData.e = parcel.readLong();
                                    if (parcel.dataPosition() - iDataPosition < i10) {
                                        callbackData.f29430f = parcel.readString();
                                        if (parcel.dataPosition() - iDataPosition < i10) {
                                            callbackData.f29431g = (Image[]) parcel.createTypedArray(Image.CREATOR);
                                            if (parcel.dataPosition() - iDataPosition < i10) {
                                                callbackData.f29432h = parcel.readBoolean();
                                                if (parcel.dataPosition() - iDataPosition < i10) {
                                                    callbackData.f29433i = parcel.readInt();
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
                } else if (iDataPosition > Integer.MAX_VALUE - i10) {
                    throw new BadParcelableException("Overflow in the size of parcelable");
                }
                parcel.setDataPosition(iDataPosition + i10);
                return callbackData;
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
        public final CallbackData[] newArray(int i10) {
            return new CallbackData[i10];
        }
    }

    public static int c(Object obj) {
        if (obj == null) {
            return 0;
        }
        if (!(obj instanceof Object[])) {
            if (obj instanceof Parcelable) {
                return ((Parcelable) obj).describeContents();
            }
            return 0;
        }
        int iC = 0;
        for (Object obj2 : (Object[]) obj) {
            iC |= c(obj2);
        }
        return iC;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return c(this.f29431g);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iDataPosition = parcel.dataPosition();
        parcel.writeInt(0);
        parcel.writeInt(this.f29428a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.f29429c);
        parcel.writeInt(this.d);
        parcel.writeLong(this.e);
        parcel.writeString(this.f29430f);
        parcel.writeTypedArray(this.f29431g, i10);
        parcel.writeBoolean(this.f29432h);
        parcel.writeInt(this.f29433i);
        int iDataPosition2 = parcel.dataPosition();
        parcel.setDataPosition(iDataPosition);
        parcel.writeInt(iDataPosition2 - iDataPosition);
        parcel.setDataPosition(iDataPosition2);
    }
}
