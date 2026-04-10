package miuix.appcompat.app.floatingactivity.multiapp;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import miuix.appcompat.app.floatingactivity.multiapp.MultiAppFloatingActivitySwitcher;
import miuix.appcompat.app.floatingactivity.multiapp.b;

/* JADX INFO: loaded from: classes6.dex */
public interface a extends IInterface {

    /* JADX INFO: renamed from: miuix.appcompat.app.floatingactivity.multiapp.a$a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0343a extends Binder implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f24687a = 0;

        /* JADX INFO: renamed from: miuix.appcompat.app.floatingactivity.multiapp.a$a$a, reason: collision with other inner class name */
        public static class C0344a implements a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final IBinder f24688a;

            public C0344a(IBinder iBinder) {
                this.f24688a = iBinder;
            }

            @Override // miuix.appcompat.app.floatingactivity.multiapp.a
            public final void B(MultiAppFloatingActivitySwitcher.d dVar, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("miuix.appcompat.app.floatingactivity.multiapp.IFloatingService");
                    if (dVar == null) {
                        dVar = null;
                    }
                    parcelObtain.writeStrongBinder(dVar);
                    parcelObtain.writeString(str);
                    this.f24688a.transact(4, parcelObtain, parcelObtain2, 0);
                } finally {
                    parcelObtain.recycle();
                    parcelObtain2.recycle();
                }
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f24688a;
            }

            @Override // miuix.appcompat.app.floatingactivity.multiapp.a
            public final int h0(b bVar, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("miuix.appcompat.app.floatingactivity.multiapp.IFloatingService");
                    parcelObtain.writeStrongBinder(bVar == null ? null : (b.a) bVar);
                    parcelObtain.writeString(str);
                    this.f24688a.transact(3, parcelObtain, parcelObtain2, 0);
                    int i10 = parcelObtain2.readInt();
                    parcelObtain2.readException();
                    return i10;
                } finally {
                    parcelObtain.recycle();
                    parcelObtain2.recycle();
                }
            }

            @Override // miuix.appcompat.app.floatingactivity.multiapp.a
            public final Bundle o0(int i10, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("miuix.appcompat.app.floatingactivity.multiapp.IFloatingService");
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeBundle(bundle);
                    this.f24688a.transact(2, parcelObtain, parcelObtain2, 0);
                    Bundle bundle2 = parcelObtain2.readBundle(C0344a.class.getClassLoader());
                    parcelObtain2.readException();
                    return bundle2;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // miuix.appcompat.app.floatingactivity.multiapp.a
            public final void r(int i10, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("miuix.appcompat.app.floatingactivity.multiapp.IFloatingService");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i10);
                    this.f24688a.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain.recycle();
                    parcelObtain2.recycle();
                }
            }
        }
    }

    void B(MultiAppFloatingActivitySwitcher.d dVar, String str) throws RemoteException;

    int h0(b bVar, String str) throws RemoteException;

    Bundle o0(int i10, Bundle bundle) throws RemoteException;

    void r(int i10, String str) throws RemoteException;
}
