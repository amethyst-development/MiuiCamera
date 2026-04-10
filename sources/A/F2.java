package A;

import android.content.ContentResolver;
import android.hardware.display.DisplayManager;
import android.os.Binder;
import android.os.IBinder;
import android.os.IPowerManager;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.ServiceManager;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import io.reactivex.schedulers.Schedulers;
import miui.hardware.display.DisplayFeatureManager;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final class F2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f32c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f35h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31a = -1;
    public boolean b = true;
    public boolean d = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f34g = 0.0f;
    public final DisplayManager e = (DisplayManager) Global.getApplication().getSystemService(DisplayManager.class);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ContentResolver f33f = Global.getApplication().getContentResolver();

    @JacocoForceIgnore
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final F2 f36a = new F2();
    }

    public static void d(boolean z4) {
        IBinder service = ServiceManager.getService("display");
        Binder binder = new Binder();
        if (service != null) {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            parcelObtain.writeInterfaceToken("android.view.android.hardware.display.IDisplayManager");
            parcelObtain.writeStrongBinder(binder);
            parcelObtain.writeBoolean(z4);
            parcelObtain.writeFloat(1.0f);
            try {
                try {
                    service.transact(16777206, parcelObtain, parcelObtain2, 0);
                } catch (RemoteException e) {
                    Log.e("CameraBrightness", "Failed to increase screen brightness...", e);
                }
            } finally {
                parcelObtain.recycle();
                parcelObtain2.recycle();
            }
        }
    }

    public static void e(final int i10) {
        Bg.l.u(CameraSchedulers.sCameraWorkScheduler, new Runnable() { // from class: A.D2
            @Override // java.lang.Runnable
            public final void run() {
                Log.v("CameraBrightness", "[WTP]setBrightnessRampRate: E");
                StringBuilder sb2 = new StringBuilder("setBrightnessRampRate1: ");
                int i11 = i10;
                sb2.append(i11);
                Log.v("CameraBrightness", sb2.toString());
                try {
                    IPowerManager.class.getMethod("setBrightnessRampRate", Integer.TYPE).invoke(Class.forName("android.os.IPowerManager.Stub").getMethod("asInterface", IBinder.class).invoke(null, ServiceManager.getService("power")), Integer.valueOf(i11));
                } catch (Exception e) {
                    Log.e("CameraBrightness", W.d(e, "modify screen light ramp rate failed, so screen light will rise slowly! throw:"), new Object[0]);
                }
                C0594m2.k(i11, "setBrightnessRampRate2: ", "CameraBrightness");
                boolean z4 = i11 == 0;
                IBinder service = ServiceManager.getService("display");
                if (service != null) {
                    Parcel parcelObtain = Parcel.obtain();
                    Parcel parcelObtain2 = Parcel.obtain();
                    try {
                        try {
                            parcelObtain.writeInterfaceToken("android.view.android.hardware.display.IDisplayManager");
                            parcelObtain.writeBoolean(z4);
                            service.transact(16777213, parcelObtain, parcelObtain2, 0);
                        } finally {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    } catch (RemoteException unused) {
                        Log.e("CameraBrightness", "setBrightnessRampRate2 failed!", new Object[0]);
                    }
                }
                Log.v("CameraBrightness", "[WTP]setBrightnessRampRate: X");
            }
        });
    }

    @JacocoForceIgnore
    public static void f(boolean z4) {
        try {
            DisplayFeatureManager.getInstance().setScreenEffect(14, z4 ? 1 : 0);
        } catch (Throwable unused) {
        }
    }

    public final void a() {
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.a()) {
            Bg.l.u(Schedulers.single(), new E2(this, 0));
        }
    }

    public final void b() {
        if (this.f31a != 1) {
            return;
        }
        boolean zC = c();
        DisplayManager displayManager = this.e;
        try {
            if (zC) {
                Log.d("CameraBrightness", "adjustBrightnessInAutoMode(0.5)", new Object[0]);
                this.f34g = 0.5f;
                displayManager.setTemporaryAutoBrightnessAdjustment(0.5f);
            } else {
                if (this.f34g != 0.5f) {
                    Log.d("CameraBrightness", "adjustBrightnessInAutoMode do nothing because mNeedCameraFrameReady is " + this.d + ",mUseDefaultValue is " + this.b + ",mPaused is " + this.f32c + ",mScreenAutoBrightnessRatio is " + this.f34g + ",mForceClose is " + this.f35h, new Object[0]);
                    return;
                }
                Log.d("CameraBrightness", "adjustBrightnessInAutoMode(0)", new Object[0]);
                this.f34g = 0.0f;
                displayManager.setTemporaryAutoBrightnessAdjustment(0.0f);
            }
        } catch (Throwable unused) {
        }
    }

    public final boolean c() {
        return (this.d || this.b || this.f32c || this.f34g != 0.0f || this.f35h) ? false : true;
    }
}
