package vendor.xiaomi.hardware.aidlbgservice;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes8.dex */
public interface a extends IInterface {

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static final String f29438O = "vendor$xiaomi$hardware$aidlbgservice$IBGService".replace('$', NameUtil.PERIOD);

    /* JADX INFO: renamed from: vendor.xiaomi.hardware.aidlbgservice.a$a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0420a extends Binder implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f29439a = 0;

        /* JADX INFO: renamed from: vendor.xiaomi.hardware.aidlbgservice.a$a$a, reason: collision with other inner class name */
        public static class C0421a implements a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public IBinder f29440a;

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f29440a;
            }

            @Override // vendor.xiaomi.hardware.aidlbgservice.a
            public final void c(long j10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f29438O);
                    parcelObtain.writeLong(j10);
                    if (!this.f29440a.transact(4, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method setRequstCompleted is unimplemented.");
                    }
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.xiaomi.hardware.aidlbgservice.a
            public final void e(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f29438O);
                    parcelObtain.writeString(str);
                    if (!this.f29440a.transact(1, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method setCapabilities is unimplemented.");
                    }
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.xiaomi.hardware.aidlbgservice.a
            public final int j0(int i10, b bVar) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f29438O);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeStrongInterface(bVar);
                    if (!this.f29440a.transact(2, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method setEventCallback is unimplemented.");
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.xiaomi.hardware.aidlbgservice.a
            public final void q(int i10, long j10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f29438O);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeLong(j10);
                    if (!this.f29440a.transact(3, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method setTimestamps is unimplemented.");
                    }
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }

    void c(long j10) throws RemoteException;

    void e(String str) throws RemoteException;

    int j0(int i10, b bVar) throws RemoteException;

    void q(int i10, long j10) throws RemoteException;
}
