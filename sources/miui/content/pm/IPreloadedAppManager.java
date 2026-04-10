package miui.content.pm;

import android.content.pm.IPackageInstallObserver2;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes6.dex */
public interface IPreloadedAppManager extends IInterface {
    public static final String DESCRIPTOR = "miui.content.pm.IPreloadedAppManager";

    public static class Default implements IPreloadedAppManager {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // miui.content.pm.IPreloadedAppManager
        public void reinstallPreloadedApp(String str, IPackageInstallObserver2 iPackageInstallObserver2, int i10) throws RemoteException {
        }

        @Override // miui.content.pm.IPreloadedAppManager
        public void reinstallPreloadedApp2(String str, IPackageInstallObserver2 iPackageInstallObserver2, int i10) throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements IPreloadedAppManager {
        static final int TRANSACTION_reinstallPreloadedApp = 1;
        static final int TRANSACTION_reinstallPreloadedApp2 = 2;

        public static class Proxy implements IPreloadedAppManager {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IPreloadedAppManager.DESCRIPTOR;
            }

            @Override // miui.content.pm.IPreloadedAppManager
            public void reinstallPreloadedApp(String str, IPackageInstallObserver2 iPackageInstallObserver2, int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IPreloadedAppManager.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongInterface(iPackageInstallObserver2);
                    parcelObtain.writeInt(i10);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // miui.content.pm.IPreloadedAppManager
            public void reinstallPreloadedApp2(String str, IPackageInstallObserver2 iPackageInstallObserver2, int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IPreloadedAppManager.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongInterface(iPackageInstallObserver2);
                    parcelObtain.writeInt(i10);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IPreloadedAppManager.DESCRIPTOR);
        }

        public static IPreloadedAppManager asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IPreloadedAppManager.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IPreloadedAppManager)) ? new Proxy(iBinder) : (IPreloadedAppManager) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface(IPreloadedAppManager.DESCRIPTOR);
            }
            if (i10 == 1598968902) {
                parcel2.writeString(IPreloadedAppManager.DESCRIPTOR);
                return true;
            }
            if (i10 == 1) {
                reinstallPreloadedApp(parcel.readString(), IPackageInstallObserver2.Stub.asInterface(parcel.readStrongBinder()), parcel.readInt());
                parcel2.writeNoException();
            } else {
                if (i10 != 2) {
                    return super.onTransact(i10, parcel, parcel2, i11);
                }
                reinstallPreloadedApp2(parcel.readString(), IPackageInstallObserver2.Stub.asInterface(parcel.readStrongBinder()), parcel.readInt());
                parcel2.writeNoException();
            }
            return true;
        }
    }

    void reinstallPreloadedApp(String str, IPackageInstallObserver2 iPackageInstallObserver2, int i10) throws RemoteException;

    void reinstallPreloadedApp2(String str, IPackageInstallObserver2 iPackageInstallObserver2, int i10) throws RemoteException;
}
