package com.android.camera.module;

import V3.InterfaceC1064d;
import android.hardware.camera2.CameraAccessException;
import com.android.camera.log.Log;
import java.util.function.Consumer;
import x9.C3627b;
import x9.EnumC3626a;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15689a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ r(boolean z4, int i10) {
        this.f15689a = i10;
        this.b = z4;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f15689a) {
            case 0:
                ((InterfaceC1064d) obj).Jc(this.b);
                break;
            default:
                C3627b c3627b = (C3627b) obj;
                boolean z4 = this.b;
                try {
                    c3627b.d(z4 ? EnumC3626a.b : EnumC3626a.f30009a);
                    Log.d("BaseModuleCameraManager", "setCameraAudioRestriction is enable = " + z4, new Object[0]);
                } catch (CameraAccessException e) {
                    Log.e("BaseModuleCameraManager", "setCameraAudioRestriction: " + e.getMessage(), new Object[0]);
                    return;
                } catch (IllegalStateException e2) {
                    Log.e("BaseModuleCameraManager", "CameraDevice was already closed", e2);
                }
                break;
        }
    }
}
