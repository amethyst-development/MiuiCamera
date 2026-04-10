package com.xiaomi.onetrack.util.oaid.a;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes6.dex */
public interface c extends IInterface {

    public interface a extends IInterface {

        /* JADX INFO: renamed from: com.xiaomi.onetrack.util.oaid.a.c$a$a, reason: collision with other inner class name */
        public static abstract class AbstractBinderC0287a extends Binder implements a {
            public AbstractBinderC0287a() {
                attachInterface(this, "com.hihonor.cloudservice.oaid.IOAIDCallBack");
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this;
            }

            @Override // android.os.Binder
            public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
                if (i10 == 1) {
                    parcel.enforceInterface("com.hihonor.cloudservice.oaid.IOAIDCallBack");
                    a(parcel.readInt(), parcel.readLong(), parcel.readInt() != 0, parcel.readFloat(), parcel.readDouble(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                }
                if (i10 != 2) {
                    if (i10 != 1598968902) {
                        return super.onTransact(i10, parcel, parcel2, i11);
                    }
                    parcel2.writeString("com.hihonor.cloudservice.oaid.IOAIDCallBack");
                    return true;
                }
                parcel.enforceInterface("com.hihonor.cloudservice.oaid.IOAIDCallBack");
                a(parcel.readInt(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                return true;
            }
        }

        void a(int i10, long j10, boolean z4, float f10, double d, String str);

        void a(int i10, Bundle bundle);
    }

    public static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private IBinder f20455a;

        public b(IBinder iBinder) {
            this.f20455a = iBinder;
        }

        @Override // com.xiaomi.onetrack.util.oaid.a.c
        public void a(a.AbstractBinderC0287a abstractBinderC0287a) {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.hihonor.cloudservice.oaid.IOAIDService");
                parcelObtain.writeStrongBinder(abstractBinderC0287a);
                this.f20455a.transact(2, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                parcelObtain2.recycle();
                parcelObtain.recycle();
            } catch (Throwable th2) {
                parcelObtain2.recycle();
                parcelObtain.recycle();
                th2.printStackTrace();
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.f20455a;
        }
    }

    void a(a.AbstractBinderC0287a abstractBinderC0287a);
}
