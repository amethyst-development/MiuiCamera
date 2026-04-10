package lc;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.util.Log;
import com.xiaomi.continuity.netbus.DeviceInfo;
import com.xiaomi.continuity.netbus.DeviceInfoV2;
import com.xiaomi.continuity.netbus.DiscoveryData;
import com.xiaomi.continuity.netbus.NetBusManager;
import java.util.HashSet;
import mc.C2974a;
import rb.b;

/* JADX INFO: loaded from: classes5.dex */
public abstract class l extends Binder implements IInterface {
    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v17, types: [int] */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r9v0, types: [android.os.Parcel] */
    @Override // android.os.Binder
    public final boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1598968902) {
            parcel2.writeString("com.xiaomi.continuity.netbus.IDiscoveryListener");
            return true;
        }
        switch (i10) {
            case 1:
                parcel.enforceInterface("com.xiaomi.continuity.netbus.IDiscoveryListener");
                String string = parcel.readString();
                DeviceInfo deviceInfoCreateFromParcel = parcel.readInt() != 0 ? DeviceInfo.CREATOR.createFromParcel(parcel) : null;
                C2974a.c("NetBusManager", "IDiscoveryListener.onDeviceFound serviceId:%s, info:%s", string, deviceInfoCreateFromParcel);
                i iVar = ((NetBusManager.a) this).f18641a;
                iVar.getClass();
                ((b.f) iVar).a(deviceInfoCreateFromParcel);
                return true;
            case 2:
                parcel.enforceInterface("com.xiaomi.continuity.netbus.IDiscoveryListener");
                String string2 = parcel.readString();
                DeviceInfo deviceInfoCreateFromParcel2 = parcel.readInt() != 0 ? DeviceInfo.CREATOR.createFromParcel(parcel) : null;
                C2974a.c("NetBusManager", "IDiscoveryListener.onDeviceLost serviceId:%s, info:%s", string2, deviceInfoCreateFromParcel2);
                i iVar2 = ((NetBusManager.a) this).f18641a;
                iVar2.getClass();
                ((b.f) iVar2).b(deviceInfoCreateFromParcel2);
                return true;
            case 3:
                parcel.enforceInterface("com.xiaomi.continuity.netbus.IDiscoveryListener");
                String string3 = parcel.readString();
                int i12 = parcel.readInt();
                DeviceInfo deviceInfoCreateFromParcel3 = parcel.readInt() != 0 ? DeviceInfo.CREATOR.createFromParcel(parcel) : null;
                C2974a.c("NetBusManager", "IDiscoveryListener.onDeviceInfoChanged serviceId:%s, changeMask:%s, info:%s", string3, Integer.valueOf(i12), deviceInfoCreateFromParcel3);
                i iVar3 = ((NetBusManager.a) this).f18641a;
                iVar3.getClass();
                ((b.f) iVar3).getClass();
                Log.println(3, rb.e.f27921t, "onDeviceInfoChanged: " + deviceInfoCreateFromParcel3);
                return true;
            case 4:
                parcel.enforceInterface("com.xiaomi.continuity.netbus.IDiscoveryListener");
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                DiscoveryData discoveryDataCreateFromParcel = parcel.readInt() != 0 ? DiscoveryData.CREATOR.createFromParcel(parcel) : null;
                NetBusManager.a aVar = (NetBusManager.a) this;
                Integer numValueOf = Integer.valueOf(discoveryDataCreateFromParcel.f18630a);
                byte[] bArr = discoveryDataCreateFromParcel.f18631c;
                Integer numValueOf2 = Integer.valueOf(bArr != null ? bArr.length : -1);
                byte[] bArr2 = discoveryDataCreateFromParcel.d;
                C2974a.c("NetBusManager", "IDiscoveryListener.onReceiveData serviceId:%s, deviceId:%s, mediumType:%s, data.len:%s, extendData.len:%s", string4, string5, numValueOf, numValueOf2, Integer.valueOf(bArr2 != null ? bArr2.length : -1));
                i iVar4 = aVar.f18641a;
                iVar4.getClass();
                ((b.f) iVar4).getClass();
                Log.println(3, rb.e.f27921t, "onReceiveData: " + discoveryDataCreateFromParcel);
                return true;
            case 5:
                parcel.enforceInterface("com.xiaomi.continuity.netbus.IDiscoveryListener");
                String string6 = parcel.readString();
                ?? Contains = string6 == null ? 0 : ((HashSet) jc.i.a()).contains(string6);
                parcel2.writeNoException();
                parcel2.writeInt(Contains);
                return true;
            case 6:
                parcel.enforceInterface("com.xiaomi.continuity.netbus.IDiscoveryListener");
                String string7 = parcel.readString();
                DeviceInfoV2 deviceInfoV2CreateFromParcel = parcel.readInt() != 0 ? DeviceInfoV2.CREATOR.createFromParcel(parcel) : null;
                C2974a.c("NetBusManager", "IDiscoveryListener.onDeviceFoundV2 serviceId:%s, info:%s", string7, deviceInfoV2CreateFromParcel);
                i iVar5 = ((NetBusManager.a) this).f18641a;
                iVar5.getClass();
                iVar5.getClass();
                ((b.f) iVar5).a(deviceInfoV2CreateFromParcel.getDeviceInfo());
                return true;
            case 7:
                parcel.enforceInterface("com.xiaomi.continuity.netbus.IDiscoveryListener");
                String string8 = parcel.readString();
                DeviceInfoV2 deviceInfoV2CreateFromParcel2 = parcel.readInt() != 0 ? DeviceInfoV2.CREATOR.createFromParcel(parcel) : null;
                C2974a.c("NetBusManager", "IDiscoveryListener.onDeviceLostV2 serviceId:%s, info:%s", string8, deviceInfoV2CreateFromParcel2);
                i iVar6 = ((NetBusManager.a) this).f18641a;
                iVar6.getClass();
                iVar6.getClass();
                ((b.f) iVar6).b(deviceInfoV2CreateFromParcel2.getDeviceInfo());
                return true;
            case 8:
                parcel.enforceInterface("com.xiaomi.continuity.netbus.IDiscoveryListener");
                String string9 = parcel.readString();
                int i13 = parcel.readInt();
                DeviceInfoV2 deviceInfoV2CreateFromParcel3 = parcel.readInt() != 0 ? DeviceInfoV2.CREATOR.createFromParcel(parcel) : null;
                C2974a.c("NetBusManager", "IDiscoveryListener.onDeviceInfoChangedV2 serviceId:%s, changeMask:%s, info:%s", string9, Integer.valueOf(i13), deviceInfoV2CreateFromParcel3);
                i iVar7 = ((NetBusManager.a) this).f18641a;
                iVar7.getClass();
                iVar7.getClass();
                if (i13 != 512) {
                    DeviceInfo deviceInfo = deviceInfoV2CreateFromParcel3.getDeviceInfo();
                    Log.println(3, rb.e.f27921t, "onDeviceInfoChanged: " + deviceInfo);
                }
                return true;
            default:
                return super.onTransact(i10, parcel, parcel2, i11);
        }
    }
}
