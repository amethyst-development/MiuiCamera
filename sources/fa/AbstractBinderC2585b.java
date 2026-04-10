package fa;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;

/* JADX INFO: renamed from: fa.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC2585b extends Binder implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f22142a = 0;

    /* JADX INFO: renamed from: fa.b$a */
    public static class a implements IInterface {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public IBinder f22143a;
        public Binder b;

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this.f22143a;
        }

        public final void u0(int i10) throws RemoteException {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("android.os.IPowerManager");
                switch (i10) {
                    case 16777208:
                        Binder binder = this.b;
                        if (binder != null) {
                            parcelObtain.writeStrongBinder(binder);
                        }
                        parcelObtain.writeInt(1);
                        break;
                    case 16777210:
                        Binder binder2 = new Binder();
                        this.b = binder2;
                        parcelObtain.writeStrongBinder(binder2);
                        parcelObtain.writeLong(SystemClock.uptimeMillis());
                        parcelObtain.writeInt(1);
                        parcelObtain.writeString("CAMERA_CALL");
                        break;
                    case 16777211:
                        parcelObtain.writeLong(SystemClock.uptimeMillis());
                        parcelObtain.writeString("CAMERA_CALL");
                        break;
                }
                this.f22143a.transact(i10, parcelObtain, parcelObtain2, 1);
                parcelObtain2.recycle();
                parcelObtain.recycle();
            } catch (Throwable th2) {
                parcelObtain2.recycle();
                parcelObtain.recycle();
                throw th2;
            }
        }
    }
}
