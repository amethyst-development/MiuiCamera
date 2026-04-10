package v3;

import A.C0644w3;
import A.W;
import V3.InterfaceC1064d;
import V3.O0;
import V3.c1;
import com.android.camera.features.mode.pixel.PixelModule;
import com.android.camera.features.mode.pro.photo.ProModule;
import com.android.camera.log.Log;
import com.android.camera.module.Camera2Module;
import io.reactivex.functions.Consumer;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: v3.F, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3454F implements Consumer<Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f28937a = 1;
    public final WeakReference<Camera2Module> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e6.y f28938c;

    public C3454F(Camera2Module camera2Module, e6.y yVar) {
        this.b = new WeakReference<>(camera2Module);
        this.f28938c = yVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // io.reactivex.functions.Consumer
    public final void accept(Integer num) throws Exception {
        Integer num2 = num;
        Log.d("UltraPixelEventConsumer", W.e("UltraPixel: state > ", num2), new Object[0]);
        WeakReference<Camera2Module> weakReference = this.b;
        Camera2Module camera2Module = weakReference.get();
        if (camera2Module == null || !camera2Module.getModuleState().w()) {
            return;
        }
        int iIntValue = num2.intValue();
        e6.y yVar = this.f28938c;
        if (iIntValue == yVar.b) {
            Log.d("UltraPixelEventConsumer", "UltraPixel: trigger shutter animation, sound and post saving", new Object[0]);
            c1.a();
            c1 c1VarA = c1.a();
            if (c1VarA != null) {
                c1VarA.alertUltraPixelTip(0);
            }
            O0 o0A = O0.a();
            if (o0A != null) {
                o0A.B2(6);
            }
        } else if (num2.intValue() == yVar.b + yVar.f21652c) {
            if (camera2Module instanceof PixelModule) {
                ((PixelModule) camera2Module).handledUltraPixelResult();
            } else if (camera2Module instanceof ProModule) {
                ((ProModule) camera2Module).handledUltraPixelResult();
            }
        }
        int iIntValue2 = num2.intValue();
        if (iIntValue2 != 1 && iIntValue2 != 2 && iIntValue2 != 4 && iIntValue2 != 8) {
            if (iIntValue2 != 50) {
                return;
            }
            Log.d("UltraPixelEventConsumer", "UltraPixel: show capture instruction hint", new Object[0]);
            c1 c1VarA2 = c1.a();
            if (c1VarA2 != null) {
                c1VarA2.alertSuperNightSeTip(0);
                return;
            }
            return;
        }
        int iIntValue3 = num2.intValue();
        Log.d("UltraPixelEventConsumer", C0644w3.i("handleNewAnimation: E > ", iIntValue3), new Object[0]);
        O0 o0A2 = O0.a();
        if (o0A2 == null) {
            return;
        }
        int i10 = this.f28937a | iIntValue3;
        if (i10 == 1) {
            Log.d("UltraPixelEventConsumer", "handleNewAnimation: startAnimation  duration = " + Z.a.i().f21931A, new Object[0]);
            o0A2.le(weakReference.get());
            o0A2.onStart();
        } else if (i10 == 3 || i10 == 5) {
            Log.d("UltraPixelEventConsumer", "handleNewAnimation: startWaitingImage >> ", new Object[0]);
            o0A2.B2(4);
        } else if (i10 == 9) {
            Log.d("UltraPixelEventConsumer", "handleNewAnimation: specified time complete ", new Object[0]);
            InterfaceC1064d interfaceC1064dA = InterfaceC1064d.a();
            if (interfaceC1064dA != null) {
                interfaceC1064dA.ne(5);
            }
        } else if (i10 == 7) {
            o0A2.xg();
            Z.a.i().f21931A = 0;
            Log.d("DataItemRunning", "resetMultiFrameTotalCaptureDuration", new Object[0]);
            Camera2Module camera2Module2 = weakReference.get();
            if (camera2Module2 != null) {
                camera2Module2.getNightManager().h();
            }
            this.f28937a = 1;
            return;
        }
        this.f28937a = iIntValue3 | this.f28937a;
        Log.d("UltraPixelEventConsumer", "handleNewAnimation: mstate = " + this.f28937a, new Object[0]);
    }
}
