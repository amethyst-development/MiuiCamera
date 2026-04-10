package Dc;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes5.dex */
public interface a extends IInterface {

    /* JADX INFO: renamed from: Dc.a$a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0022a extends Binder implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f1914a = 0;

        /* JADX INFO: renamed from: Dc.a$a$a, reason: collision with other inner class name */
        public static class C0023a implements a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public IBinder f1915a;

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f1915a;
            }

            @Override // Dc.a
            public final boolean f() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.market.ICheckUpdateManager");
                    if (!this.f1915a.transact(3, parcelObtain, parcelObtain2, 0)) {
                        int i10 = AbstractBinderC0022a.f1914a;
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // Dc.a
            public final Bundle p(Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.market.ICheckUpdateManager");
                    parcelObtain.writeInt(1);
                    bundle.writeToParcel(parcelObtain, 0);
                    if (!this.f1915a.transact(1, parcelObtain, parcelObtain2, 0)) {
                        int i10 = AbstractBinderC0022a.f1914a;
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // Dc.a
            public final boolean t() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.market.ICheckUpdateManager");
                    if (!this.f1915a.transact(2, parcelObtain, parcelObtain2, 0)) {
                        int i10 = AbstractBinderC0022a.f1914a;
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }

    boolean f() throws RemoteException;

    Bundle p(Bundle bundle) throws RemoteException;

    boolean t() throws RemoteException;
}
