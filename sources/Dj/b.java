package Dj;

import android.os.HidlSupport;
import android.os.HwBinder;
import android.os.HwParcel;
import android.os.IHwBinder;
import android.os.IHwInterface;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes8.dex */
public interface b extends IHwInterface {

    public static final class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public IHwBinder f2091a;

        public final IHwBinder asBinder() {
            return this.f2091a;
        }

        @Override // Dj.b
        public final void e(String str) throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken("vendor.xiaomi.hardware.bgservice@1.0::IBGService");
            hwParcel.writeString(str);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.f2091a.transact(2, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
            } finally {
                hwParcel2.release();
            }
        }

        public final boolean equals(Object obj) {
            return HidlSupport.interfacesEqual(this, obj);
        }

        @Override // Dj.b
        public final boolean f(com.xiaomi.camera.mivi.b bVar) throws RemoteException {
            return this.f2091a.linkToDeath(bVar, 0L);
        }

        @Override // Dj.b
        public final int g(int i10, c cVar) throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken("vendor.xiaomi.hardware.bgservice@1.0::IBGService");
            hwParcel.writeInt32(i10);
            hwParcel.writeStrongBinder(cVar == null ? null : cVar.asBinder());
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.f2091a.transact(1, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readInt32();
            } finally {
                hwParcel2.release();
            }
        }

        public final int hashCode() {
            return this.f2091a.hashCode();
        }

        public final String toString() {
            try {
                StringBuilder sb2 = new StringBuilder();
                HwParcel hwParcel = new HwParcel();
                hwParcel.writeInterfaceToken("android.hidl.base@1.0::IBase");
                HwParcel hwParcel2 = new HwParcel();
                try {
                    this.f2091a.transact(256136003, hwParcel, hwParcel2, 0);
                    hwParcel2.verifySuccess();
                    hwParcel.releaseTemporaryStorage();
                    String string = hwParcel2.readString();
                    hwParcel2.release();
                    sb2.append(string);
                    sb2.append("@Proxy");
                    return sb2.toString();
                } catch (Throwable th2) {
                    hwParcel2.release();
                    throw th2;
                }
            } catch (RemoteException unused) {
                return "[class or subclass of vendor.xiaomi.hardware.bgservice@1.0::IBGService]@Proxy";
            }
        }
    }

    static b d() throws RemoteException {
        IHwBinder service = HwBinder.getService("vendor.xiaomi.hardware.bgservice@1.0::IBGService", "default", true);
        if (service == null) {
            return null;
        }
        IHwInterface iHwInterfaceQueryLocalInterface = service.queryLocalInterface("vendor.xiaomi.hardware.bgservice@1.0::IBGService");
        if (iHwInterfaceQueryLocalInterface != null && (iHwInterfaceQueryLocalInterface instanceof b)) {
            return (b) iHwInterfaceQueryLocalInterface;
        }
        a aVar = new a();
        aVar.f2091a = service;
        try {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken("android.hidl.base@1.0::IBase");
            HwParcel hwParcel2 = new HwParcel();
            try {
                service.transact(256067662, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                ArrayList stringVector = hwParcel2.readStringVector();
                hwParcel2.release();
                Iterator it = stringVector.iterator();
                while (it.hasNext()) {
                    if (((String) it.next()).equals("vendor.xiaomi.hardware.bgservice@1.0::IBGService")) {
                        return aVar;
                    }
                }
                return null;
            } catch (Throwable th2) {
                hwParcel2.release();
                throw th2;
            }
        } catch (RemoteException unused) {
            return null;
        }
    }

    void e(String str) throws RemoteException;

    boolean f(com.xiaomi.camera.mivi.b bVar) throws RemoteException;

    int g(int i10, c cVar) throws RemoteException;
}
