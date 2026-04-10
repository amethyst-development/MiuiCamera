package Fj;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.Surface;
import vendor.xiaomi.hardware.postprocservice.SurfaceInfo;

/* JADX INFO: loaded from: classes8.dex */
public interface a extends IInterface {

    /* JADX INFO: renamed from: Fj.a$a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0038a extends Binder implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f2971a = 0;

        /* JADX INFO: renamed from: Fj.a$a$a, reason: collision with other inner class name */
        public static class C0039a implements a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public IBinder f2972a;

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f2972a;
            }

            @Override // Fj.a
            public final int close() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("vendor.xiaomi.hardware.postprocservice.IPostProcService");
                    this.f2972a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // Fj.a
            public final int l0(SurfaceInfo surfaceInfo, Surface surface) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("vendor.xiaomi.hardware.postprocservice.IPostProcService");
                    if (surfaceInfo != null) {
                        parcelObtain.writeInt(1);
                        surfaceInfo.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (surface != null) {
                        parcelObtain.writeInt(1);
                        surface.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.f2972a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }

    int close() throws RemoteException;

    int l0(SurfaceInfo surfaceInfo, Surface surface) throws RemoteException;
}
