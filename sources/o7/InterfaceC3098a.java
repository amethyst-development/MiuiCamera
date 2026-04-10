package o7;

import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.market.pm.api.MarketInstallObserver;

/* JADX INFO: renamed from: o7.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC3098a extends IInterface {

    /* JADX INFO: renamed from: o7.a$a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0369a extends Binder implements InterfaceC3098a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f27157a = 0;

        /* JADX INFO: renamed from: o7.a$a$a, reason: collision with other inner class name */
        public static class C0370a implements InterfaceC3098a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public IBinder f27158a;

            @Override // o7.InterfaceC3098a
            public final void E(Uri uri, MarketInstallObserver marketInstallObserver, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.market.pm.IMarketInstallerService");
                    parcelObtain.writeInt(1);
                    uri.writeToParcel(parcelObtain, 0);
                    parcelObtain.writeInt(1);
                    marketInstallObserver.writeToParcel(parcelObtain, 0);
                    parcelObtain.writeInt(1);
                    bundle.writeToParcel(parcelObtain, 0);
                    if (!this.f27158a.transact(1, parcelObtain, parcelObtain2, 0)) {
                        int i10 = AbstractBinderC0369a.f27157a;
                    }
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f27158a;
            }
        }
    }

    void E(Uri uri, MarketInstallObserver marketInstallObserver, Bundle bundle) throws RemoteException;
}
