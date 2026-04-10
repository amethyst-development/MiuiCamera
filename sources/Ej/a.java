package Ej;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import vendor.xiaomi.hardware.misys.common.Ashmem;
import vendor.xiaomi.hardware.misys.common.FileInfo;

/* JADX INFO: loaded from: classes8.dex */
public interface a extends IInterface {

    /* JADX INFO: renamed from: Ej.a$a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0034a extends Binder implements a {

        /* JADX INFO: renamed from: Ej.a$a$a, reason: collision with other inner class name */
        public static class C0035a implements a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public IBinder f2518a;

            @Override // Ej.a
            public final void I(String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("vendor.xiaomi.hardware.misys.common.IMiSysImpl");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    this.f2518a.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // Ej.a
            public final boolean R(String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("vendor.xiaomi.hardware.misys.common.IMiSysImpl");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    this.f2518a.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // Ej.a
            public final FileInfo[] X() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("vendor.xiaomi.hardware.misys.common.IMiSysImpl");
                    parcelObtain.writeString("/mnt/vendor/persist/camera/");
                    this.f2518a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (FileInfo[]) parcelObtain2.createTypedArray(FileInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f2518a;
            }

            @Override // Ej.a
            public final void b(Ashmem ashmem, String str, String str2, long j10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("vendor.xiaomi.hardware.misys.common.IMiSysImpl");
                    parcelObtain.writeInt(1);
                    ashmem.writeToParcel(parcelObtain, 0);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeLong(j10);
                    this.f2518a.transact(18, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // Ej.a
            public final void d0(String str, String str2, byte[] bArr, long j10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("vendor.xiaomi.hardware.misys.common.IMiSysImpl");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeByteArray(bArr);
                    parcelObtain.writeLong(j10);
                    this.f2518a.transact(8, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // Ej.a
            public final void m0(Ashmem ashmem, String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("vendor.xiaomi.hardware.misys.common.IMiSysImpl");
                    parcelObtain.writeInt(1);
                    ashmem.writeToParcel(parcelObtain, 0);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    this.f2518a.transact(17, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // Ej.a
            public final long n(String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("vendor.xiaomi.hardware.misys.common.IMiSysImpl");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    this.f2518a.transact(15, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readLong();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // Ej.a
            public final void t0(String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("vendor.xiaomi.hardware.misys.common.IMiSysImpl");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    this.f2518a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // Ej.a
            public final byte[] v(String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("vendor.xiaomi.hardware.misys.common.IMiSysImpl");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    this.f2518a.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createByteArray();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public static a u0(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("vendor.xiaomi.hardware.misys.common.IMiSysImpl");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof a)) {
                return (a) iInterfaceQueryLocalInterface;
            }
            C0035a c0035a = new C0035a();
            c0035a.f2518a = iBinder;
            return c0035a;
        }
    }

    void I(String str, String str2) throws RemoteException;

    boolean R(String str, String str2) throws RemoteException;

    FileInfo[] X() throws RemoteException;

    void b(Ashmem ashmem, String str, String str2, long j10) throws RemoteException;

    void d0(String str, String str2, byte[] bArr, long j10) throws RemoteException;

    void m0(Ashmem ashmem, String str, String str2) throws RemoteException;

    long n(String str, String str2) throws RemoteException;

    void t0(String str, String str2) throws RemoteException;

    byte[] v(String str, String str2) throws RemoteException;
}
