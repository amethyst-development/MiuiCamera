package android.support.v4.media.session;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21;

/* JADX INFO: loaded from: classes.dex */
public interface b extends IInterface {

    public static abstract class a extends Binder implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f10965a = 0;

        /* JADX INFO: renamed from: android.support.v4.media.session.b$a$a, reason: collision with other inner class name */
        public static class C0172a implements b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public IBinder f10966a;

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f10966a;
            }

            @Override // android.support.v4.media.session.b
            public final void x(MediaControllerCompat$MediaControllerImplApi21.a aVar) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    parcelObtain.writeStrongBinder(aVar);
                    if (!this.f10966a.transact(3, parcelObtain, parcelObtain2, 0)) {
                        int i10 = a.f10965a;
                    }
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }

    void x(MediaControllerCompat$MediaControllerImplApi21.a aVar) throws RemoteException;
}
