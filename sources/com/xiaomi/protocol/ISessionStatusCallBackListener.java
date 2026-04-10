package com.xiaomi.protocol;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes6.dex */
public interface ISessionStatusCallBackListener extends IInterface {

    public static class Default implements ISessionStatusCallBackListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.xiaomi.protocol.ISessionStatusCallBackListener
        public void onSessionStatusFlawResultData(int i10, int i11) throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements ISessionStatusCallBackListener {
        private static final String DESCRIPTOR = "com.xiaomi.protocol.ISessionStatusCallBackListener";
        static final int TRANSACTION_onSessionStatusFlawResultData = 1;

        public static class Proxy implements ISessionStatusCallBackListener {
            public static ISessionStatusCallBackListener sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return Stub.DESCRIPTOR;
            }

            @Override // com.xiaomi.protocol.ISessionStatusCallBackListener
            public void onSessionStatusFlawResultData(int i10, int i11) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    if (this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onSessionStatusFlawResultData(i10, i11);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static ISessionStatusCallBackListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ISessionStatusCallBackListener)) ? new Proxy(iBinder) : (ISessionStatusCallBackListener) iInterfaceQueryLocalInterface;
        }

        public static ISessionStatusCallBackListener getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(ISessionStatusCallBackListener iSessionStatusCallBackListener) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (iSessionStatusCallBackListener == null) {
                return false;
            }
            Proxy.sDefaultImpl = iSessionStatusCallBackListener;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            if (i10 != 1) {
                if (i10 != 1598968902) {
                    return super.onTransact(i10, parcel, parcel2, i11);
                }
                parcel2.writeString(DESCRIPTOR);
                return true;
            }
            parcel.enforceInterface(DESCRIPTOR);
            onSessionStatusFlawResultData(parcel.readInt(), parcel.readInt());
            parcel2.writeNoException();
            return true;
        }
    }

    void onSessionStatusFlawResultData(int i10, int i11) throws RemoteException;
}
