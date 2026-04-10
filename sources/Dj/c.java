package Dj;

import android.os.HidlSupport;
import android.os.HwBinder;
import android.os.HwBlob;
import android.os.HwParcel;
import android.os.IHwBinder;
import android.os.IHwInterface;
import android.os.NativeHandle;
import android.os.RemoteException;
import c.C1408a;
import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;
import java.util.ArrayList;
import java.util.Arrays;
import org.apache.poi.hslf.model.PPFont;
import org.apache.poi.ss.formula.ptg.Area3DPtg;
import org.apache.poi.ss.formula.ptg.RefPtg;

/* JADX INFO: loaded from: classes8.dex */
public interface c extends IHwInterface {

    public static abstract class a extends HwBinder implements c {
        public IHwBinder asBinder() {
            return this;
        }

        public void debug(NativeHandle nativeHandle, ArrayList<String> arrayList) {
        }

        public final C1408a getDebugInfo() {
            C1408a c1408a = new C1408a();
            c1408a.f11600a = HidlSupport.getPidIfSharable();
            return c1408a;
        }

        public final ArrayList<byte[]> getHashChain() {
            return new ArrayList<>(Arrays.asList(new byte[]{-4, -46, -25, -88, -41, -45, -112, -19, -51, 6, -44, -83, -55, -89, -114, 116, PPFont.FF_MODERN, 119, -51, -27, -3, 32, 24, -76, -93, -83, 5, -16, UnsignedBytes.MAX_POWER_OF_TWO, -84, 106, -14}, new byte[]{-20, Ascii.DEL, -41, -98, -48, 45, -6, -123, -68, 73, -108, 38, -83, -82, 62, -66, 35, -17, 5, RefPtg.sid, -13, -51, 105, 87, 19, -109, RefPtg.sid, -72, Area3DPtg.sid, 24, -54, 76}));
        }

        public final ArrayList<String> interfaceChain() {
            return new ArrayList<>(Arrays.asList("vendor.xiaomi.hardware.bgservice@1.0::IEventCallback", "android.hidl.base@1.0::IBase"));
        }

        public final String interfaceDescriptor() {
            return "vendor.xiaomi.hardware.bgservice@1.0::IEventCallback";
        }

        public final boolean linkToDeath(IHwBinder.DeathRecipient deathRecipient, long j10) {
            return true;
        }

        public final void notifySyspropsChanged() {
            HwBinder.enableInstrumentation();
        }

        public void onTransact(int i10, HwParcel hwParcel, HwParcel hwParcel2, int i11) throws RemoteException {
            if (i10 == 1) {
                hwParcel.enforceInterface("vendor.xiaomi.hardware.bgservice@1.0::IEventCallback");
                Dj.a aVar = new Dj.a();
                HwBlob buffer = hwParcel.readBuffer(64L);
                aVar.f2086a = buffer.getInt32(0L);
                aVar.b = buffer.getInt32(4L);
                aVar.f2087c = buffer.getInt32(8L);
                aVar.d = buffer.getInt32(12L);
                aVar.e = buffer.getInt64(16L);
                aVar.f2088f = buffer.getBool(24L);
                aVar.f2089g = buffer.getString(32L);
                hwParcel.readEmbeddedBuffer(r2.getBytes().length + 1, buffer.handle(), 32L, false);
                int int32 = buffer.getInt32(56L);
                HwBlob embeddedBuffer = hwParcel.readEmbeddedBuffer(int32 * 12, buffer.handle(), 48L, true);
                ArrayList<d> arrayList = aVar.f2090h;
                arrayList.clear();
                for (int i12 = 0; i12 < int32; i12++) {
                    d dVar = new d();
                    long j10 = i12 * 12;
                    dVar.f2092a = embeddedBuffer.getInt32(j10);
                    dVar.b = embeddedBuffer.getInt32(j10 + 4);
                    dVar.f2093c = embeddedBuffer.getInt32(j10 + 8);
                    arrayList.add(dVar);
                }
                boolean zNotifyCallback = notifyCallback(aVar);
                hwParcel2.writeStatus(0);
                hwParcel2.writeBool(zNotifyCallback);
                hwParcel2.send();
                return;
            }
            if (i10 == 2) {
                hwParcel.enforceInterface("vendor.xiaomi.hardware.bgservice@1.0::IEventCallback");
                boolean zNotifySnapshotAvailability = notifySnapshotAvailability(hwParcel.readInt32());
                hwParcel2.writeStatus(0);
                hwParcel2.writeBool(zNotifySnapshotAvailability);
                hwParcel2.send();
                return;
            }
            if (i10 == 3) {
                hwParcel.enforceInterface("vendor.xiaomi.hardware.bgservice@1.0::IEventCallback");
                boolean zOnCaptureCompleted = onCaptureCompleted(hwParcel.readString(), hwParcel.readInt32());
                hwParcel2.writeStatus(0);
                hwParcel2.writeBool(zOnCaptureCompleted);
                hwParcel2.send();
                return;
            }
            if (i10 == 4) {
                hwParcel.enforceInterface("vendor.xiaomi.hardware.bgservice@1.0::IEventCallback");
                boolean zOnCaptureFailed = onCaptureFailed(hwParcel.readString(), hwParcel.readInt32());
                hwParcel2.writeStatus(0);
                hwParcel2.writeBool(zOnCaptureFailed);
                hwParcel2.send();
                return;
            }
            switch (i10) {
                case 256067662:
                    hwParcel.enforceInterface("android.hidl.base@1.0::IBase");
                    ArrayList<String> arrayListInterfaceChain = interfaceChain();
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeStringVector(arrayListInterfaceChain);
                    hwParcel2.send();
                    return;
                case 256131655:
                    hwParcel.enforceInterface("android.hidl.base@1.0::IBase");
                    debug(hwParcel.readNativeHandle(), hwParcel.readStringVector());
                    hwParcel2.writeStatus(0);
                    hwParcel2.send();
                    return;
                case 256136003:
                    hwParcel.enforceInterface("android.hidl.base@1.0::IBase");
                    String strInterfaceDescriptor = interfaceDescriptor();
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeString(strInterfaceDescriptor);
                    hwParcel2.send();
                    return;
                case 256398152:
                    hwParcel.enforceInterface("android.hidl.base@1.0::IBase");
                    ArrayList<byte[]> hashChain = getHashChain();
                    hwParcel2.writeStatus(0);
                    HwBlob hwBlob = new HwBlob(16);
                    int size = hashChain.size();
                    hwBlob.putInt32(8L, size);
                    hwBlob.putBool(12L, false);
                    HwBlob hwBlob2 = new HwBlob(size * 32);
                    for (int i13 = 0; i13 < size; i13++) {
                        long j11 = i13 * 32;
                        byte[] bArr = hashChain.get(i13);
                        if (bArr == null || bArr.length != 32) {
                            throw new IllegalArgumentException("Array element is not of the expected length");
                        }
                        hwBlob2.putInt8Array(j11, bArr);
                    }
                    hwBlob.putBlob(0L, hwBlob2);
                    hwParcel2.writeBuffer(hwBlob);
                    hwParcel2.send();
                    return;
                case 256462420:
                    hwParcel.enforceInterface("android.hidl.base@1.0::IBase");
                    setHALInstrumentation();
                    return;
                case 256921159:
                    hwParcel.enforceInterface("android.hidl.base@1.0::IBase");
                    ping();
                    hwParcel2.writeStatus(0);
                    hwParcel2.send();
                    return;
                case 257049926:
                    hwParcel.enforceInterface("android.hidl.base@1.0::IBase");
                    C1408a debugInfo = getDebugInfo();
                    hwParcel2.writeStatus(0);
                    debugInfo.getClass();
                    HwBlob hwBlob3 = new HwBlob(24);
                    hwBlob3.putInt32(0L, debugInfo.f11600a);
                    hwBlob3.putInt64(8L, 0L);
                    hwBlob3.putInt32(16L, 0);
                    hwParcel2.writeBuffer(hwBlob3);
                    hwParcel2.send();
                    return;
                case 257120595:
                    hwParcel.enforceInterface("android.hidl.base@1.0::IBase");
                    notifySyspropsChanged();
                    return;
                default:
                    return;
            }
        }

        public final void ping() {
        }

        public IHwInterface queryLocalInterface(String str) {
            if ("vendor.xiaomi.hardware.bgservice@1.0::IEventCallback".equals(str)) {
                return this;
            }
            return null;
        }

        public void registerAsService(String str) throws RemoteException {
            registerService(str);
        }

        public final void setHALInstrumentation() {
        }

        public String toString() {
            return interfaceDescriptor() + "@Stub";
        }

        public final boolean unlinkToDeath(IHwBinder.DeathRecipient deathRecipient) {
            return true;
        }
    }

    boolean notifyCallback(Dj.a aVar) throws RemoteException;

    boolean notifySnapshotAvailability(int i10) throws RemoteException;

    boolean onCaptureCompleted(String str, int i10) throws RemoteException;

    boolean onCaptureFailed(String str, int i10) throws RemoteException;
}
