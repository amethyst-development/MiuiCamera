package nb;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import nb.g;

/* JADX INFO: renamed from: nb.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC3031c extends IInterface {

    /* JADX INFO: renamed from: nb.c$a */
    public static abstract class a extends Binder implements InterfaceC3031c {

        /* JADX INFO: renamed from: nb.c$a$a, reason: collision with other inner class name */
        public static class C0364a implements InterfaceC3031c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public IBinder f26744a;

            @Override // nb.InterfaceC3031c
            public final void A(int i10, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.camera.rcs.IRemoteControlClient");
                    parcelObtain.writeInt(i10);
                    b.a(parcelObtain, bundle, 0);
                    this.f26744a.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // nb.InterfaceC3031c
            public final Bundle J() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.camera.rcs.IRemoteControlClient");
                    this.f26744a.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (Bundle) (parcelObtain2.readInt() != 0 ? Bundle.CREATOR.createFromParcel(parcelObtain2) : null);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // nb.InterfaceC3031c
            public final void L(Bundle bundle, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.camera.rcs.IRemoteControlClient");
                    parcelObtain.writeString(str);
                    b.a(parcelObtain, bundle, 0);
                    this.f26744a.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f26744a;
            }

            @Override // nb.InterfaceC3031c
            public final void g(int i10, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.camera.rcs.IRemoteControlClient");
                    parcelObtain.writeInt(i10);
                    b.a(parcelObtain, bundle, 0);
                    this.f26744a.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public static InterfaceC3031c u0(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.xiaomi.camera.rcs.IRemoteControlClient");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC3031c)) {
                return (InterfaceC3031c) iInterfaceQueryLocalInterface;
            }
            C0364a c0364a = new C0364a();
            c0364a.f26744a = iBinder;
            return c0364a;
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface("com.xiaomi.camera.rcs.IRemoteControlClient");
            }
            if (i10 == 1598968902) {
                parcel2.writeString("com.xiaomi.camera.rcs.IRemoteControlClient");
                return true;
            }
            if (i10 == 1) {
                ((g.a) this).g(parcel.readInt(), (Bundle) (parcel.readInt() != 0 ? Bundle.CREATOR.createFromParcel(parcel) : null));
            } else if (i10 == 2) {
                ((g.a) this).A(parcel.readInt(), (Bundle) (parcel.readInt() != 0 ? Bundle.CREATOR.createFromParcel(parcel) : null));
            } else if (i10 == 3) {
                ((g.a) this).L((Bundle) (parcel.readInt() != 0 ? Bundle.CREATOR.createFromParcel(parcel) : null), parcel.readString());
            } else {
                if (i10 != 4) {
                    return super.onTransact(i10, parcel, parcel2, i11);
                }
                Bundle bundle = ((g.a) this).f26748a;
                parcel2.writeNoException();
                b.a(parcel2, bundle, 1);
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: nb.c$b */
    public static class b {
        public static void a(Parcel parcel, Bundle bundle, int i10) {
            if (bundle == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                bundle.writeToParcel(parcel, i10);
            }
        }
    }

    void A(int i10, Bundle bundle) throws RemoteException;

    Bundle J() throws RemoteException;

    void L(Bundle bundle, String str) throws RemoteException;

    void g(int i10, Bundle bundle) throws RemoteException;
}
