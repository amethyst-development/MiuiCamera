package jc;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes5.dex */
public interface g extends IInterface {

    public static abstract class a extends Binder implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f23067a = 0;

        /* JADX INFO: renamed from: jc.g$a$a, reason: collision with other inner class name */
        public static class C0318a implements g {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public IBinder f23068a;

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f23068a;
            }

            @Override // jc.g
            public final IBinder d() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.continuity.IContinuityServiceManager");
                    parcelObtain.writeString("continuity_connection");
                    if (!this.f23068a.transact(1, parcelObtain, parcelObtain2, 0)) {
                        int i10 = a.f23067a;
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readStrongBinder();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }

    IBinder d();
}
