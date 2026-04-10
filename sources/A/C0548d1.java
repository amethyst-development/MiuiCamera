package A;

import P5.AbstractC0984a;
import P5.C0996g;
import V3.InterfaceC1064d;
import V3.InterfaceC1087o0;
import V3.InterfaceC1098u0;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.MeteringRectangle;
import com.android.camera.Camera;
import com.android.camera.log.Log;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;

/* JADX INFO: renamed from: A.d1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0548d1 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f278a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ C0548d1(boolean z4, int i10) {
        this.f278a = i10;
        this.b = z4;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        boolean z4 = this.b;
        switch (this.f278a) {
            case 0:
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                ((com.android.camera.module.J) obj).onDrawBlackFrameChanged(z4);
                break;
            case 1:
                ((V3.c1) obj).alertSlideSwitchLayout(z4, 188);
                break;
            case 2:
                ((V3.j1) obj).a5(z4 ? 1.0f : 0.5f);
                break;
            case 3:
                P5.K.a(((AbstractC0984a) obj).B(), z4);
                break;
            case 4:
                AbstractC0984a abstractC0984a = (AbstractC0984a) obj;
                CaptureRequest.Builder builderB = abstractC0984a.B();
                C0996g c0996gP = abstractC0984a.p();
                MeteringRectangle[] meteringRectangleArr = P5.K.f6799a;
                if (builderB != null) {
                    Log.d("CaptureRequestBuilder", "applyCaptureFilterEnable  = " + z4, new Object[0]);
                    if (c0996gP != null) {
                        d6.J<CaptureRequest.Key<Boolean>> j10 = d6.s.f21346d4;
                        if (c0996gP.B0(j10.b())) {
                            d6.K.d(builderB, j10, Boolean.valueOf(z4));
                        }
                    }
                    break;
                }
                break;
            case 5:
                V3.e1 e1Var = (V3.e1) obj;
                if (!z4) {
                    e1Var.disableTopBarItem(true, 217);
                } else {
                    e1Var.enableTopBarItem(true, 217);
                }
                break;
            case 6:
                ((InterfaceC1098u0) obj).Z7(z4);
                break;
            case 7:
                ((InterfaceC1064d) obj).changeViewAccessibility(z4);
                break;
            case 8:
                ((InterfaceC1087o0) obj).changeViewAccessibility(z4);
                break;
            case 9:
                ((S3.d) obj).onClientStreamStream(z4);
                break;
            default:
                V3.O0 o02 = (V3.O0) obj;
                if (z4) {
                    o02.onFinish();
                } else {
                    o02.Ye();
                }
                o02.we();
                break;
        }
    }
}
