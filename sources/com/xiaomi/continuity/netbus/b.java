package com.xiaomi.continuity.netbus;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ResultReceiver;

/* JADX INFO: loaded from: classes5.dex */
public interface b extends IInterface {

    public static abstract class a extends Binder implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f18661a = 0;

        /* JADX INFO: renamed from: com.xiaomi.continuity.netbus.b$a$a, reason: collision with other inner class name */
        public static class C0267a implements b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public IBinder f18662a;

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f18662a;
            }

            @Override // com.xiaomi.continuity.netbus.b
            public final void p0(String str, int i10, String str2, ResultReceiver resultReceiver) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.continuity.netbus.IDeviceService");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeInt(1);
                    resultReceiver.writeToParcel(parcelObtain, 0);
                    if (!this.f18662a.transact(5, parcelObtain, null, 1)) {
                        int i11 = a.f18661a;
                    }
                } finally {
                    parcelObtain.recycle();
                }
            }
        }
    }

    void p0(String str, int i10, String str2, ResultReceiver resultReceiver);
}
