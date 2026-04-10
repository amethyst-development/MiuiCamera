package l2;

import S3.b;
import V3.InterfaceC1064d;
import V3.InterfaceC1087o0;
import V3.O0;
import V3.c1;
import android.animation.Animator;
import com.android.camera.ui.zoom.ZoomRatioToggleView;
import java.util.function.Consumer;

/* JADX INFO: renamed from: l2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2863a implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23426a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.module.Camera2Module.multiCapture():boolean, i1.f.run():void] */
    public /* synthetic */ C2863a(int i10) {
        this.f23426a = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f23426a) {
            case 0:
                ((c1) obj).alertUpdateValue(0, 0, null);
                break;
            case 1:
                Animator animator = (Animator) obj;
                int i10 = ZoomRatioToggleView.f17109v0;
                if (animator != null) {
                    animator.cancel();
                    animator.removeAllListeners();
                }
                break;
            case 2:
                ((O0) obj).onStart();
                break;
            case 3:
                ((b) obj).Qa(false);
                break;
            case 4:
                ((InterfaceC1064d) obj).h9(false);
                break;
            case 5:
                ((c1) obj).alertUltraPixelTip(8);
                break;
            default:
                ((InterfaceC1087o0) obj).pb();
                break;
        }
    }
}
