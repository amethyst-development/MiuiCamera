package v3;

import A.C0644w3;
import A.W;
import V3.InterfaceC1064d;
import V3.O0;
import V3.c1;
import com.android.camera.log.Log;
import com.android.camera.module.J;
import f0.C2288A;
import fb.InterfaceC2586a;
import io.reactivex.functions.Consumer;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: v3.E, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3453E implements Consumer<Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f28936a = 1;
    public final WeakReference<InterfaceC2586a> b;

    public C3453E(InterfaceC2586a interfaceC2586a) {
        this.b = new WeakReference<>(interfaceC2586a);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // io.reactivex.functions.Consumer
    public final void accept(Integer num) throws Exception {
        Integer num2 = num;
        Log.d("SuperNightEventConsumer", W.e("SuperNight: state > ", num2), new Object[0]);
        WeakReference<InterfaceC2586a> weakReference = this.b;
        InterfaceC2586a interfaceC2586a = weakReference.get();
        if (interfaceC2586a == null || !interfaceC2586a.getModuleState().w()) {
            return;
        }
        int iIntValue = num2.intValue();
        if (iIntValue != 1 && iIntValue != 2 && iIntValue != 4 && iIntValue != 8) {
            if (iIntValue == 300) {
                Log.d("SuperNightEventConsumer", "SuperNight: show capture instruction hint", new Object[0]);
                c1.impl().ifPresent(new com.android.camera.fragment.s(28, (byte) 0));
                return;
            } else {
                if (iIntValue != 2000) {
                    return;
                }
                Log.d("SuperNightEventConsumer", "SuperNight: trigger shutter animation, sound and post saving", new Object[0]);
                interfaceC2586a.getNightManager().f29079k = true;
                O0.impl().ifPresent(new C2288A(10));
                return;
            }
        }
        int iIntValue2 = num2.intValue();
        Log.d("SuperNightEventConsumer", C0644w3.i("handleNewAnimation: E > ", iIntValue2), new Object[0]);
        O0 o0A = O0.a();
        if (o0A == null) {
            return;
        }
        int i10 = this.f28936a | iIntValue2;
        if (i10 == 1) {
            Log.d("SuperNightEventConsumer", "handleNewAnimation: startAnimation  duration = " + Z.a.i().f21931A, new Object[0]);
            o0A.le((J) weakReference.get());
            o0A.onStart();
        } else if (i10 == 3 || i10 == 5) {
            Log.d("SuperNightEventConsumer", "handleNewAnimation: startWaitingImage >> ", new Object[0]);
            o0A.B2(4);
        } else if (i10 == 9) {
            Log.d("SuperNightEventConsumer", "handleNewAnimation: specified time complete ", new Object[0]);
            InterfaceC1064d interfaceC1064dA = InterfaceC1064d.a();
            if (interfaceC1064dA != null) {
                interfaceC1064dA.ne(5);
            }
        } else if (i10 == 7) {
            o0A.xg();
            Z.a.i().f21931A = 0;
            Log.d("DataItemRunning", "resetMultiFrameTotalCaptureDuration", new Object[0]);
            InterfaceC2586a interfaceC2586a2 = weakReference.get();
            if (interfaceC2586a2 != null) {
                interfaceC2586a2.getNightManager().h();
            }
            this.f28936a = 1;
            return;
        }
        this.f28936a = iIntValue2 | this.f28936a;
        Log.d("SuperNightEventConsumer", "handleNewAnimation: mstate = " + this.f28936a, new Object[0]);
    }
}
