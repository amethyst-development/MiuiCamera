package A3;

import P5.AbstractC0984a;
import V3.InterfaceC1098u0;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.MeteringRectangle;
import com.android.camera.features.mode.pro.photo.ProModule;
import com.android.camera.log.Log;
import com.android.camera.module.video.ProVideoModule;
import com.android.camera.ui.DragLayout;
import com.android.camera2.compat.MiCameraCompat;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class W implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f613a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ W(boolean z4, int i10) {
        this.f613a = i10;
        this.b = z4;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        boolean z4 = this.b;
        switch (this.f613a) {
            case 0:
                ((com.android.camera.ui.e0) obj).i(De.d.f1944Y, z4);
                break;
            case 1:
                com.android.camera.module.J j10 = (com.android.camera.module.J) obj;
                if (j10 instanceof ProModule) {
                    Log.d("ConfigChangeImpl", "isPhotoHistogramOn : " + (!z4), new Object[0]);
                    ProModule proModule = (ProModule) j10;
                    if (!z4) {
                        proModule.initComputeRender();
                    } else {
                        proModule.destroyComputeRender();
                    }
                } else if (j10 instanceof ProVideoModule) {
                    Log.d("ConfigChangeImpl", "isVideoHistogramOn : " + (!z4), new Object[0]);
                    ProVideoModule proVideoModule = (ProVideoModule) j10;
                    if (!z4) {
                        proVideoModule.initComputeRender();
                    } else if (z4) {
                        proVideoModule.destroyComputeRender();
                    }
                }
                break;
            case 2:
                ((S3.i) obj).v7(new E2.b(z4));
                break;
            case 3:
                CaptureRequest.Builder builderB = ((AbstractC0984a) obj).B();
                MeteringRectangle[] meteringRectangleArr = P5.K.f6799a;
                if (builderB != null) {
                    MiCameraCompat.instance().applyLiveShot(builderB, z4 ? 1 : 0);
                    break;
                }
                break;
            case 4:
                ((InterfaceC1098u0) obj).da(z4);
                break;
            default:
                DragLayout.c cVar = (DragLayout.c) obj;
                if (cVar != null) {
                    cVar.h7(z4);
                }
                break;
        }
    }
}
