package jc;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.xiaomi.continuity.ServiceName;
import com.xiaomi.continuity.channel.ChannelConfirmOptions;
import com.xiaomi.continuity.channel.ClientChannelOptions;
import com.xiaomi.continuity.channel.ClientChannelOptionsV2;
import com.xiaomi.continuity.channel.ContinuityConnectionManager;
import com.xiaomi.continuity.channel.ServerChannelOptions;
import com.xiaomi.continuity.netbus.LinkAddress;

/* JADX INFO: loaded from: classes5.dex */
public interface f extends IInterface {

    public static abstract class a extends Binder implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f23065a = 0;

        /* JADX INFO: renamed from: jc.f$a$a, reason: collision with other inner class name */
        public static class C0317a implements f {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public IBinder f23066a;

            @Override // jc.f
            public final void D(int i10) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.continuity.IContinuityConnectionManager");
                    parcelObtain.writeInt(i10);
                    if (!this.f23066a.transact(6, parcelObtain, parcelObtain2, 0)) {
                        int i11 = a.f23065a;
                    }
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // jc.f
            public final int F(String str, String str2, ServiceName serviceName, ClientChannelOptions clientChannelOptions, ContinuityConnectionManager.b bVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.continuity.IContinuityConnectionManager");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (serviceName != null) {
                        parcelObtain.writeInt(1);
                        serviceName.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (clientChannelOptions != null) {
                        parcelObtain.writeInt(1);
                        clientChannelOptions.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(bVar);
                    if (!this.f23066a.transact(3, parcelObtain, parcelObtain2, 0)) {
                        int i10 = a.f23065a;
                    }
                    parcelObtain2.readException();
                    int i11 = parcelObtain2.readInt();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return i11;
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }

            @Override // jc.f
            public final int N(String str, ServiceName serviceName, ServerChannelOptions serverChannelOptions, com.xiaomi.continuity.channel.a aVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.continuity.IContinuityConnectionManager");
                    parcelObtain.writeString(str);
                    if (serviceName != null) {
                        parcelObtain.writeInt(1);
                        serviceName.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (serverChannelOptions != null) {
                        parcelObtain.writeInt(1);
                        serverChannelOptions.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(aVar);
                    if (!this.f23066a.transact(1, parcelObtain, parcelObtain2, 0)) {
                        int i10 = a.f23065a;
                    }
                    parcelObtain2.readException();
                    int i11 = parcelObtain2.readInt();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return i11;
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }

            @Override // jc.f
            public final void Q(int i10, int i11) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.continuity.IContinuityConnectionManager");
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    if (!this.f23066a.transact(5, parcelObtain, parcelObtain2, 0)) {
                        int i12 = a.f23065a;
                    }
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // jc.f
            public final void U(int i10, int i11, String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.continuity.IContinuityConnectionManager");
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeString(str);
                    if (!this.f23066a.transact(13, parcelObtain, parcelObtain2, 0)) {
                        int i12 = a.f23065a;
                    }
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // jc.f
            public final int a(String str, String str2, ServiceName serviceName, ClientChannelOptionsV2 clientChannelOptionsV2, ContinuityConnectionManager.b bVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.continuity.IContinuityConnectionManager");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (serviceName != null) {
                        parcelObtain.writeInt(1);
                        serviceName.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (clientChannelOptionsV2 != null) {
                        parcelObtain.writeInt(1);
                        clientChannelOptionsV2.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(bVar);
                    if (!this.f23066a.transact(11, parcelObtain, parcelObtain2, 0)) {
                        int i10 = a.f23065a;
                    }
                    parcelObtain2.readException();
                    int i11 = parcelObtain2.readInt();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return i11;
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f23066a;
            }

            @Override // jc.f
            public final void b0(int i10, int i11) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.continuity.IContinuityConnectionManager");
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    if (!this.f23066a.transact(8, parcelObtain, parcelObtain2, 0)) {
                        int i12 = a.f23065a;
                    }
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // jc.f
            public final Bundle f0(int i10, int i11) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.continuity.IContinuityConnectionManager");
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    if (!this.f23066a.transact(9, parcelObtain, parcelObtain2, 0)) {
                        int i12 = a.f23065a;
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // jc.f
            public final String i() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.continuity.IContinuityConnectionManager");
                    if (!this.f23066a.transact(10, parcelObtain, parcelObtain2, 0)) {
                        int i10 = a.f23065a;
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // jc.f
            public final void i0(int i10, int i11, ChannelConfirmOptions channelConfirmOptions) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.continuity.IContinuityConnectionManager");
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    if (channelConfirmOptions != null) {
                        parcelObtain.writeInt(1);
                        channelConfirmOptions.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.f23066a.transact(15, parcelObtain, parcelObtain2, 0)) {
                        int i12 = a.f23065a;
                    }
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }

            @Override // jc.f
            public final void k(ServiceName serviceName, int i10) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.continuity.IContinuityConnectionManager");
                    if (serviceName != null) {
                        parcelObtain.writeInt(1);
                        serviceName.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeInt(i10);
                    if (!this.f23066a.transact(14, parcelObtain, parcelObtain2, 0)) {
                        int i11 = a.f23065a;
                    }
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }

            @Override // jc.f
            public final int n0(ServiceName serviceName) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.continuity.IContinuityConnectionManager");
                    if (serviceName != null) {
                        parcelObtain.writeInt(1);
                        serviceName.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.f23066a.transact(2, parcelObtain, parcelObtain2, 0)) {
                        int i10 = a.f23065a;
                    }
                    parcelObtain2.readException();
                    int i11 = parcelObtain2.readInt();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return i11;
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }

            @Override // jc.f
            public final int u(String str, LinkAddress linkAddress, ServiceName serviceName, ClientChannelOptionsV2 clientChannelOptionsV2, ContinuityConnectionManager.c cVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.continuity.IContinuityConnectionManager");
                    parcelObtain.writeString(str);
                    if (linkAddress != null) {
                        parcelObtain.writeInt(1);
                        linkAddress.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (serviceName != null) {
                        parcelObtain.writeInt(1);
                        serviceName.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (clientChannelOptionsV2 != null) {
                        parcelObtain.writeInt(1);
                        clientChannelOptionsV2.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(cVar);
                    if (!this.f23066a.transact(12, parcelObtain, parcelObtain2, 0)) {
                        int i10 = a.f23065a;
                    }
                    parcelObtain2.readException();
                    int i11 = parcelObtain2.readInt();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return i11;
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }

            @Override // jc.f
            public final int w(int i10, byte[] bArr, Bundle bundle, com.xiaomi.continuity.channel.f fVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.continuity.IContinuityConnectionManager");
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeByteArray(bArr);
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(fVar);
                    if (!this.f23066a.transact(7, parcelObtain, parcelObtain2, 0)) {
                        int i11 = a.f23065a;
                    }
                    parcelObtain2.readException();
                    int i12 = parcelObtain2.readInt();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return i12;
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }

            @Override // jc.f
            public final int z(String str, LinkAddress linkAddress, ServiceName serviceName, ClientChannelOptions clientChannelOptions, ContinuityConnectionManager.c cVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.continuity.IContinuityConnectionManager");
                    parcelObtain.writeString(str);
                    if (linkAddress != null) {
                        parcelObtain.writeInt(1);
                        linkAddress.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (serviceName != null) {
                        parcelObtain.writeInt(1);
                        serviceName.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (clientChannelOptions != null) {
                        parcelObtain.writeInt(1);
                        clientChannelOptions.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(cVar);
                    if (!this.f23066a.transact(4, parcelObtain, parcelObtain2, 0)) {
                        int i10 = a.f23065a;
                    }
                    parcelObtain2.readException();
                    int i11 = parcelObtain2.readInt();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return i11;
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }
        }
    }

    void D(int i10);

    int F(String str, String str2, ServiceName serviceName, ClientChannelOptions clientChannelOptions, ContinuityConnectionManager.b bVar);

    int N(String str, ServiceName serviceName, ServerChannelOptions serverChannelOptions, com.xiaomi.continuity.channel.a aVar);

    void Q(int i10, int i11);

    void U(int i10, int i11, String str);

    int a(String str, String str2, ServiceName serviceName, ClientChannelOptionsV2 clientChannelOptionsV2, ContinuityConnectionManager.b bVar);

    void b0(int i10, int i11);

    Bundle f0(int i10, int i11);

    String i();

    void i0(int i10, int i11, ChannelConfirmOptions channelConfirmOptions);

    void k(ServiceName serviceName, int i10);

    int n0(ServiceName serviceName);

    int u(String str, LinkAddress linkAddress, ServiceName serviceName, ClientChannelOptionsV2 clientChannelOptionsV2, ContinuityConnectionManager.c cVar);

    int w(int i10, byte[] bArr, Bundle bundle, com.xiaomi.continuity.channel.f fVar);

    int z(String str, LinkAddress linkAddress, ServiceName serviceName, ClientChannelOptions clientChannelOptions, ContinuityConnectionManager.c cVar);
}
