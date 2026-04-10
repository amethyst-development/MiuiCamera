package com.xiaomi.continuity.netbus;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ResultReceiver;
import com.xiaomi.continuity.netbus.NetBusManager;

/* JADX INFO: loaded from: classes5.dex */
public interface c extends IInterface {

    public static abstract class a extends Binder implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f18663a = 0;

        /* JADX INFO: renamed from: com.xiaomi.continuity.netbus.c$a$a, reason: collision with other inner class name */
        public static class C0268a implements c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public IBinder f18664a;

            @Override // com.xiaomi.continuity.netbus.c
            public final void C(Binder binder, String str, StartAdvertisingOptions startAdvertisingOptions, byte[] bArr, ResultReceiver resultReceiver) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.continuity.netbus.INetBusService");
                    parcelObtain.writeStrongBinder(binder);
                    parcelObtain.writeString("00070B2B");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(1);
                    startAdvertisingOptions.writeToParcel(parcelObtain, 0);
                    parcelObtain.writeByteArray(bArr);
                    parcelObtain.writeByteArray(null);
                    parcelObtain.writeInt(1);
                    resultReceiver.writeToParcel(parcelObtain, 0);
                    if (!this.f18664a.transact(4, parcelObtain, null, 1)) {
                        int i10 = a.f18663a;
                    }
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.continuity.netbus.c
            public final void H(Binder binder, String str, StopAdvertisingOptions stopAdvertisingOptions, ResultReceiver resultReceiver) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.continuity.netbus.INetBusService");
                    parcelObtain.writeStrongBinder(binder);
                    parcelObtain.writeString("00070B2B");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(1);
                    stopAdvertisingOptions.writeToParcel(parcelObtain, 0);
                    parcelObtain.writeInt(1);
                    resultReceiver.writeToParcel(parcelObtain, 0);
                    if (!this.f18664a.transact(5, parcelObtain, null, 1)) {
                        int i10 = a.f18663a;
                    }
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.continuity.netbus.c
            public final void T(Binder binder, String str, StartAdvertisingOptionsV2 startAdvertisingOptionsV2, byte[] bArr, ResultReceiver resultReceiver) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.continuity.netbus.INetBusService");
                    parcelObtain.writeStrongBinder(binder);
                    parcelObtain.writeString("00070B2B");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(1);
                    startAdvertisingOptionsV2.writeToParcel(parcelObtain, 0);
                    parcelObtain.writeByteArray(bArr);
                    parcelObtain.writeByteArray(null);
                    parcelObtain.writeInt(1);
                    resultReceiver.writeToParcel(parcelObtain, 0);
                    if (!this.f18664a.transact(26, parcelObtain, null, 1)) {
                        int i10 = a.f18663a;
                    }
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.continuity.netbus.c
            public final void W(Binder binder, String str, StartDiscoveryOptionsV2 startDiscoveryOptionsV2, ResultReceiver resultReceiver) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.continuity.netbus.INetBusService");
                    parcelObtain.writeStrongBinder(binder);
                    parcelObtain.writeString("00070B2B");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(1);
                    startDiscoveryOptionsV2.writeToParcel(parcelObtain, 0);
                    parcelObtain.writeInt(1);
                    resultReceiver.writeToParcel(parcelObtain, 0);
                    if (!this.f18664a.transact(25, parcelObtain, null, 1)) {
                        int i10 = a.f18663a;
                    }
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.continuity.netbus.c
            public final void Y(Binder binder, NetBusManager.a aVar, ResultReceiver resultReceiver) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.continuity.netbus.INetBusService");
                    parcelObtain.writeStrongBinder(binder);
                    parcelObtain.writeString("00070B2B");
                    parcelObtain.writeStrongBinder(aVar);
                    parcelObtain.writeInt(1);
                    resultReceiver.writeToParcel(parcelObtain, 0);
                    if (!this.f18664a.transact(28, parcelObtain, null, 1)) {
                        int i10 = a.f18663a;
                    }
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.continuity.netbus.c
            public final void a0(Binder binder, NetBusManager.a aVar, ResultReceiver resultReceiver) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.continuity.netbus.INetBusService");
                    parcelObtain.writeStrongBinder(binder);
                    parcelObtain.writeString("00070B2B");
                    parcelObtain.writeStrongBinder(aVar);
                    parcelObtain.writeInt(1);
                    resultReceiver.writeToParcel(parcelObtain, 0);
                    if (!this.f18664a.transact(29, parcelObtain, null, 1)) {
                        int i10 = a.f18663a;
                    }
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f18664a;
            }

            @Override // com.xiaomi.continuity.netbus.c
            public final void c0(Binder binder, StopDiscoveryOptions stopDiscoveryOptions, ResultReceiver resultReceiver) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.continuity.netbus.INetBusService");
                    parcelObtain.writeStrongBinder(binder);
                    parcelObtain.writeString("00070B2B");
                    parcelObtain.writeInt(1);
                    stopDiscoveryOptions.writeToParcel(parcelObtain, 0);
                    parcelObtain.writeInt(1);
                    resultReceiver.writeToParcel(parcelObtain, 0);
                    if (!this.f18664a.transact(8, parcelObtain, null, 1)) {
                        int i10 = a.f18663a;
                    }
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.continuity.netbus.c
            public final void j(ResultReceiver resultReceiver) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.continuity.netbus.INetBusService");
                    parcelObtain.writeInt(1);
                    resultReceiver.writeToParcel(parcelObtain, 0);
                    if (!this.f18664a.transact(2, parcelObtain, null, 1)) {
                        int i10 = a.f18663a;
                    }
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.continuity.netbus.c
            public final void k0(Binder binder, String str, ResultReceiver resultReceiver) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.continuity.netbus.INetBusService");
                    parcelObtain.writeStrongBinder(binder);
                    parcelObtain.writeString("00070B2B");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(1);
                    resultReceiver.writeToParcel(parcelObtain, 0);
                    if (!this.f18664a.transact(3, parcelObtain, null, 1)) {
                        int i10 = a.f18663a;
                    }
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.continuity.netbus.c
            public final void l(Binder binder, String str, StartDiscoveryOptions startDiscoveryOptions, ResultReceiver resultReceiver) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.continuity.netbus.INetBusService");
                    parcelObtain.writeStrongBinder(binder);
                    parcelObtain.writeString("00070B2B");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(1);
                    startDiscoveryOptions.writeToParcel(parcelObtain, 0);
                    parcelObtain.writeInt(1);
                    resultReceiver.writeToParcel(parcelObtain, 0);
                    if (!this.f18664a.transact(7, parcelObtain, null, 1)) {
                        int i10 = a.f18663a;
                    }
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.continuity.netbus.c
            public final void o(Binder binder, NetBusManager.a aVar, ResultReceiver resultReceiver) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.continuity.netbus.INetBusService");
                    parcelObtain.writeStrongBinder(binder);
                    parcelObtain.writeString("00070B2B");
                    parcelObtain.writeStrongBinder(aVar);
                    parcelObtain.writeInt(1);
                    resultReceiver.writeToParcel(parcelObtain, 0);
                    if (!this.f18664a.transact(11, parcelObtain, null, 1)) {
                        int i10 = a.f18663a;
                    }
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.xiaomi.continuity.netbus.c
            public final void s0(Binder binder, NetBusManager.a aVar, ResultReceiver resultReceiver) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.continuity.netbus.INetBusService");
                    parcelObtain.writeStrongBinder(binder);
                    parcelObtain.writeString("00070B2B");
                    parcelObtain.writeStrongBinder(aVar);
                    parcelObtain.writeInt(1);
                    resultReceiver.writeToParcel(parcelObtain, 0);
                    if (!this.f18664a.transact(10, parcelObtain, null, 1)) {
                        int i10 = a.f18663a;
                    }
                } finally {
                    parcelObtain.recycle();
                }
            }
        }
    }

    void C(Binder binder, String str, StartAdvertisingOptions startAdvertisingOptions, byte[] bArr, ResultReceiver resultReceiver);

    void H(Binder binder, String str, StopAdvertisingOptions stopAdvertisingOptions, ResultReceiver resultReceiver);

    void T(Binder binder, String str, StartAdvertisingOptionsV2 startAdvertisingOptionsV2, byte[] bArr, ResultReceiver resultReceiver);

    void W(Binder binder, String str, StartDiscoveryOptionsV2 startDiscoveryOptionsV2, ResultReceiver resultReceiver);

    void Y(Binder binder, NetBusManager.a aVar, ResultReceiver resultReceiver);

    void a0(Binder binder, NetBusManager.a aVar, ResultReceiver resultReceiver);

    void c0(Binder binder, StopDiscoveryOptions stopDiscoveryOptions, ResultReceiver resultReceiver);

    void j(ResultReceiver resultReceiver);

    void k0(Binder binder, String str, ResultReceiver resultReceiver);

    void l(Binder binder, String str, StartDiscoveryOptions startDiscoveryOptions, ResultReceiver resultReceiver);

    void o(Binder binder, NetBusManager.a aVar, ResultReceiver resultReceiver);

    void s0(Binder binder, NetBusManager.a aVar, ResultReceiver resultReceiver);
}
