package nb;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.core.view.InputDeviceCompat;
import com.xiaomi.camera.rcs.service.RemoteControlService;
import nb.InterfaceC3031c;
import tb.C3377a;

/* JADX INFO: renamed from: nb.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC3030b extends IInterface {

    /* JADX INFO: renamed from: nb.b$a */
    public static abstract class a extends Binder implements InterfaceC3030b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f26742a = 0;

        /* JADX INFO: renamed from: nb.b$a$a, reason: collision with other inner class name */
        public static class C0362a implements InterfaceC3030b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public IBinder f26743a;

            @Override // nb.InterfaceC3030b
            public final void K(InterfaceC3031c interfaceC3031c) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.camera.rcs.IRemoteControl");
                    parcelObtain.writeStrongInterface(interfaceC3031c);
                    this.f26743a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // nb.InterfaceC3030b
            public final void M(InterfaceC3031c interfaceC3031c, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.camera.rcs.IRemoteControl");
                    parcelObtain.writeStrongInterface(interfaceC3031c);
                    C0363b.b(parcelObtain, bundle, 0);
                    this.f26743a.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // nb.InterfaceC3030b
            public final boolean P(InterfaceC3031c interfaceC3031c) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.camera.rcs.IRemoteControl");
                    parcelObtain.writeStrongInterface(interfaceC3031c);
                    this.f26743a.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // nb.InterfaceC3030b
            public final Bundle Z(InterfaceC3031c interfaceC3031c, String str, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.camera.rcs.IRemoteControl");
                    parcelObtain.writeStrongInterface(interfaceC3031c);
                    parcelObtain.writeString("com.xiaomi.camera.rcs.setHdrExtData");
                    C0363b.b(parcelObtain, bundle, 0);
                    this.f26743a.transact(8, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (Bundle) C0363b.a(parcelObtain2, Bundle.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f26743a;
            }

            @Override // nb.InterfaceC3030b
            public final void e0(InterfaceC3031c interfaceC3031c, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.camera.rcs.IRemoteControl");
                    parcelObtain.writeStrongInterface(interfaceC3031c);
                    C0363b.b(parcelObtain, bundle, 0);
                    this.f26743a.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // nb.InterfaceC3030b
            public final int q0(InterfaceC3031c interfaceC3031c) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.camera.rcs.IRemoteControl");
                    parcelObtain.writeStrongInterface(interfaceC3031c);
                    this.f26743a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // nb.InterfaceC3030b
            public final Bundle y(Bundle bundle, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.xiaomi.camera.rcs.IRemoteControl");
                    parcelObtain.writeString(str);
                    C0363b.b(parcelObtain, bundle, 0);
                    this.f26743a.transact(9, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (Bundle) C0363b.a(parcelObtain2, Bundle.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface("com.xiaomi.camera.rcs.IRemoteControl");
            }
            if (i10 == 1598968902) {
                parcel2.writeString("com.xiaomi.camera.rcs.IRemoteControl");
                return true;
            }
            switch (i10) {
                case 1:
                    ((RemoteControlService.a) this).q0(InterfaceC3031c.a.u0(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(0);
                    return true;
                case 2:
                    ((RemoteControlService.a) this).K(InterfaceC3031c.a.u0(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 3:
                    InterfaceC3031c interfaceC3031cU0 = InterfaceC3031c.a.u0(parcel.readStrongBinder());
                    KeyEvent keyEvent = (KeyEvent) C0363b.a(parcel, KeyEvent.CREATOR);
                    RemoteControlService.a aVar = (RemoteControlService.a) this;
                    synchronized (RemoteControlService.this.f18553a) {
                        RemoteControlService.b bVar = RemoteControlService.this.f18554c.get(interfaceC3031cU0.asBinder());
                        Log.println(3, RemoteControlService.f18551i, "injectKeyEvent: " + bVar);
                        if (bVar != null) {
                            try {
                                try {
                                    RemoteControlService.this.d.injectInputEvent(keyEvent, 0);
                                    break;
                                } catch (Throwable unused) {
                                }
                            } catch (Exception e) {
                                C3377a.c(RemoteControlService.b.f18559j, "exception in injectKeyEvent", e);
                            }
                        }
                    }
                    parcel2.writeNoException();
                    return true;
                case 4:
                    InterfaceC3031c interfaceC3031cU02 = InterfaceC3031c.a.u0(parcel.readStrongBinder());
                    MotionEvent motionEvent = (MotionEvent) C0363b.a(parcel, MotionEvent.CREATOR);
                    RemoteControlService.a aVar2 = (RemoteControlService.a) this;
                    synchronized (RemoteControlService.this.f18553a) {
                        RemoteControlService.b bVar2 = RemoteControlService.this.f18554c.get(interfaceC3031cU02.asBinder());
                        Log.println(3, RemoteControlService.f18551i, "injectMotionEvent: " + bVar2);
                        if (bVar2 != null) {
                            try {
                                motionEvent.setSource(InputDeviceCompat.SOURCE_TOUCHSCREEN);
                                try {
                                    RemoteControlService.this.d.injectInputEvent(motionEvent, 0);
                                    break;
                                } catch (Throwable unused2) {
                                }
                            } catch (Exception e2) {
                                C3377a.c(RemoteControlService.b.f18559j, "exception in injectMotionEvent", e2);
                            }
                        }
                    }
                    parcel2.writeNoException();
                    return true;
                case 5:
                    ((RemoteControlService.a) this).M(InterfaceC3031c.a.u0(parcel.readStrongBinder()), (Bundle) C0363b.a(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 6:
                    boolean zP = ((RemoteControlService.a) this).P(InterfaceC3031c.a.u0(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zP ? 1 : 0);
                    return true;
                case 7:
                    ((RemoteControlService.a) this).e0(InterfaceC3031c.a.u0(parcel.readStrongBinder()), (Bundle) C0363b.a(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 8:
                    Bundle bundleZ = ((RemoteControlService.a) this).Z(InterfaceC3031c.a.u0(parcel.readStrongBinder()), parcel.readString(), (Bundle) C0363b.a(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    C0363b.b(parcel2, bundleZ, 1);
                    return true;
                case 9:
                    Bundle bundleY = ((RemoteControlService.a) this).y((Bundle) C0363b.a(parcel, Bundle.CREATOR), parcel.readString());
                    parcel2.writeNoException();
                    C0363b.b(parcel2, bundleY, 1);
                    return true;
                default:
                    return super.onTransact(i10, parcel, parcel2, i11);
            }
        }
    }

    /* JADX INFO: renamed from: nb.b$b, reason: collision with other inner class name */
    public static class C0363b {
        public static Object a(Parcel parcel, Parcelable.Creator creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        public static void b(Parcel parcel, Bundle bundle, int i10) {
            if (bundle == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                bundle.writeToParcel(parcel, i10);
            }
        }
    }

    void K(InterfaceC3031c interfaceC3031c) throws RemoteException;

    void M(InterfaceC3031c interfaceC3031c, Bundle bundle) throws RemoteException;

    boolean P(InterfaceC3031c interfaceC3031c) throws RemoteException;

    Bundle Z(InterfaceC3031c interfaceC3031c, String str, Bundle bundle) throws RemoteException;

    void e0(InterfaceC3031c interfaceC3031c, Bundle bundle) throws RemoteException;

    int q0(InterfaceC3031c interfaceC3031c) throws RemoteException;

    Bundle y(Bundle bundle, String str) throws RemoteException;
}
