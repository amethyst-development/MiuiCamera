package w3;

import A.C0644w3;
import V3.c1;
import V3.e1;
import androidx.annotation.UiThread;
import androidx.exifinterface.media.ExifInterface;
import b0.D;
import com.android.camera.log.Log;
import com.android.camera.module.BaseModule;
import com.android.camera.module.F;
import com.android.camera.module.J;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import e6.i;
import hd.C2701c;
import java.lang.ref.WeakReference;
import s3.InterfaceC3311g;

/* JADX INFO: renamed from: w3.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3581a implements F, InterfaceC3311g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29823a = -3;
    public int b = -2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public i.a[] f29824c;
    public final WeakReference<J> d;

    public C3581a(BaseModule baseModule) {
        this.d = new WeakReference<>(baseModule);
    }

    public static void b(boolean z4) {
        D d = (D) Z.a.a().v(D.class);
        if (z4 != d.f11184h) {
            d.f11184h = z4;
            e1.impl().ifPresent(new C2701c(11));
        }
    }

    public final boolean a() {
        J j10 = this.d.get();
        return j10 == null || (j10.isDoingAction() && !j10.isInCountDown()) || !j10.getModuleState().w() || j10.getModuleCallback().isActivityPaused();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00aa  */
    @UiThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(int i10) {
        Log.e("FlashAsdManager", C0644w3.i("update asd scene result,newResult:", i10), new Object[0]);
        int i11 = this.f29823a;
        WeakReference<J> weakReference = this.d;
        J j10 = weakReference.get();
        if (j10 != null) {
            c1 c1VarA = c1.a();
            if (i11 == -1) {
                j10.getUserEventMgr().updatePreferenceInWorkThread(10);
            } else if (i11 != 0) {
                switch (i11) {
                    case 9:
                    case 11:
                        String componentValue = ((D) Z.a.a().v(D.class)).getComponentValue(j10.getModuleIndex());
                        if (ExifInterface.GPS_MEASUREMENT_3D.equals(componentValue) || "105".equals(componentValue) || "103".equals(componentValue)) {
                            c1VarA.alertFlash(8, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, false);
                        }
                        j10.getUserEventMgr().updatePreferenceInWorkThread(10);
                        break;
                }
            } else {
                String componentValue2 = ((D) Z.a.a().v(D.class)).getComponentValue(j10.getModuleIndex());
                if (!IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(componentValue2) && !"101".equals(componentValue2) && !ExifInterface.GPS_MEASUREMENT_2D.equals(componentValue2)) {
                    c1VarA.alertFlash(8, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, false);
                    j10.getUserEventMgr().updatePreferenceTrampoline(11, 149);
                }
            }
        }
        this.f29823a = i10;
        J j11 = weakReference.get();
        if (j11 == null) {
            return;
        }
        b(false);
        c1 c1VarA2 = c1.a();
        String componentValue3 = ((D) Z.a.a().v(D.class)).getComponentValue(j11.getModuleIndex());
        if (i10 == -1) {
            if ("105".equals(componentValue3)) {
                j11.getUserEventMgr().updatePreferenceInWorkThread(10);
            }
            return;
        }
        if (i10 == 0) {
            if (ExifInterface.GPS_MEASUREMENT_3D.equals(componentValue3)) {
                b(true);
            }
            if (j11.getModuleIndex() != 182) {
                Log.d("FlashAsdManager", "alertFlash", new Object[0]);
                c1VarA2.alertFlash(0, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, false);
            }
            j11.getUserEventMgr().updatePreferenceTrampoline(11, 149);
            return;
        }
        switch (i10) {
            case 9:
            case 11:
                if (ExifInterface.GPS_MEASUREMENT_3D.equals(componentValue3) || "105".equals(componentValue3)) {
                    b(true);
                    c1VarA2.alertFlash(0, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, false);
                    j11.getUserEventMgr().updatePreferenceInWorkThread(10);
                } else if ("103".equals(componentValue3)) {
                    b(true);
                    c1VarA2.alertFlash(0, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, false);
                    Log.d("FlashAsdManager", "enterAsdScene(): turn off HDR as FLASH has higher priority than HDR", new Object[0]);
                    J j12 = weakReference.get();
                    if (j12 != null) {
                        j12.onHdrSceneChanged(false);
                    }
                    j11.getUserEventMgr().updatePreferenceInWorkThread(10);
                }
                break;
            case 10:
                if ("105".equals(componentValue3)) {
                    b(true);
                    c1VarA2.alertFlash(0, ExifInterface.GPS_MEASUREMENT_2D, false);
                    j11.getUserEventMgr().updatePreferenceInWorkThread(10);
                }
                break;
        }
    }

    @Override // com.android.camera.module.F
    public final void consumeFlashAsdResult(int i10) {
        int i11 = this.b;
        if (i11 != -2) {
            this.b = -2;
            if (a()) {
                return;
            }
            c(i11);
            i10 = i11;
        }
        if (this.f29823a == i10 || a()) {
            return;
        }
        c(i10);
    }
}
