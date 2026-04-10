package l5;

import V3.InterfaceC1064d;
import V3.InterfaceC1066e;
import V3.InterfaceC1086o;
import V3.InterfaceC1087o0;
import V3.e1;
import V3.j1;
import java.util.function.Consumer;

/* JADX INFO: renamed from: l5.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2883c implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23688a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.q0.accept(java.lang.Object):void, com.android.camera.module.Camera2Module.multiCapture():boolean, l5.b.d.onAnimationEnd(android.animation.Animator):void, s4.e.G6(com.android.camera.ui.seekbar.TimerBurstSeekBar, float, int, int):void, s4.e.e(boolean, boolean):void, v3.w.d():void] */
    public /* synthetic */ C2883c(int i10) {
        this.f23688a = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f23688a) {
            case 0:
                ((InterfaceC1066e) obj).onShutterAnimationEnd();
                break;
            case 1:
                ((e1) obj).updateConfigItem(193);
                break;
            case 2:
                ((j1) obj).M7();
                break;
            case 3:
                ((T3.a) obj).e4(false, true);
                break;
            case 4:
                InterfaceC1087o0 interfaceC1087o0 = (InterfaceC1087o0) obj;
                if (interfaceC1087o0.g3(1)) {
                    interfaceC1087o0.Wd();
                }
                break;
            case 5:
                fb.d dVar = new fb.d();
                dVar.f22145a = 4;
                dVar.b = 0;
                ((InterfaceC1086o) obj).ib(4, false, false, dVar);
                break;
            case 6:
                ((InterfaceC1064d) obj).h9(false);
                break;
            default:
                ((S3.j) obj).z7(2);
                break;
        }
    }
}
