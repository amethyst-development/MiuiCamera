package vendor.xiaomi.hardware.aidlbgservice;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes8.dex */
public interface b extends IInterface {

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public static final String f29441P = "vendor$xiaomi$hardware$aidlbgservice$IEventCallback".replace('$', NameUtil.PERIOD);

    public static abstract class a extends Binder implements b {
        static final int TRANSACTION_getInterfaceHash = 16777214;
        static final int TRANSACTION_getInterfaceVersion = 16777215;
        static final int TRANSACTION_notifyCallback = 1;
        static final int TRANSACTION_notifyCallbackInfo = 3;
        static final int TRANSACTION_notifySnapshotAvailability = 2;
        static final int TRANSACTION_onCaptureCompleted = 4;
        static final int TRANSACTION_onCaptureFailed = 5;

        /* JADX INFO: renamed from: vendor.xiaomi.hardware.aidlbgservice.b$a$a, reason: collision with other inner class name */
        public static class C0422a implements b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public IBinder f29442a;

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f29442a;
            }
        }

        public a() {
            markVintfStability();
            attachInterface(this, b.f29441P);
        }

        public static b asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(b.f29441P);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof b)) {
                return (b) iInterfaceQueryLocalInterface;
            }
            C0422a c0422a = new C0422a();
            c0422a.f29442a = iBinder;
            return c0422a;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            String str = b.f29441P;
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface(str);
            }
            switch (i10) {
                case 16777214:
                    parcel2.writeNoException();
                    parcel2.writeString(getInterfaceHash());
                    return true;
                case 16777215:
                    parcel2.writeNoException();
                    parcel2.writeInt(getInterfaceVersion());
                    return true;
                case 1598968902:
                    parcel2.writeString(str);
                    return true;
                default:
                    if (i10 == 1) {
                        CallbackData callbackData = (CallbackData) parcel.readTypedObject(CallbackData.CREATOR);
                        parcel.enforceNoDataAvail();
                        String strNotifyCallback = notifyCallback(callbackData);
                        parcel2.writeNoException();
                        parcel2.writeString(strNotifyCallback);
                    } else if (i10 == 2) {
                        int i12 = parcel.readInt();
                        parcel.enforceNoDataAvail();
                        String strNotifySnapshotAvailability = notifySnapshotAvailability(i12);
                        parcel2.writeNoException();
                        parcel2.writeString(strNotifySnapshotAvailability);
                    } else if (i10 == 3) {
                        CallbackInfo callbackInfo = (CallbackInfo) parcel.readTypedObject(CallbackInfo.CREATOR);
                        parcel.enforceNoDataAvail();
                        String strNotifyCallbackInfo = notifyCallbackInfo(callbackInfo);
                        parcel2.writeNoException();
                        parcel2.writeString(strNotifyCallbackInfo);
                    } else if (i10 == 4) {
                        String string = parcel.readString();
                        int i13 = parcel.readInt();
                        String string2 = parcel.readString();
                        parcel.enforceNoDataAvail();
                        String strOnCaptureCompleted = onCaptureCompleted(string, i13, string2);
                        parcel2.writeNoException();
                        parcel2.writeString(strOnCaptureCompleted);
                    } else {
                        if (i10 != 5) {
                            return super.onTransact(i10, parcel, parcel2, i11);
                        }
                        String string3 = parcel.readString();
                        int i14 = parcel.readInt();
                        String string4 = parcel.readString();
                        parcel.enforceNoDataAvail();
                        String strOnCaptureFailed = onCaptureFailed(string3, i14, string4);
                        parcel2.writeNoException();
                        parcel2.writeString(strOnCaptureFailed);
                    }
                    return true;
            }
        }
    }

    String getInterfaceHash() throws RemoteException;

    int getInterfaceVersion() throws RemoteException;

    String notifyCallback(CallbackData callbackData) throws RemoteException;

    String notifyCallbackInfo(CallbackInfo callbackInfo) throws RemoteException;

    String notifySnapshotAvailability(int i10) throws RemoteException;

    String onCaptureCompleted(String str, int i10, String str2) throws RemoteException;

    String onCaptureFailed(String str, int i10, String str2) throws RemoteException;
}
