package M5;

import V3.InterfaceC1065d0;
import V3.J;
import V3.c1;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.zoomring.FragmentZoomRing;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5102a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ S3.a f5103c;

    public /* synthetic */ f(S3.a aVar, boolean z4, int i10) {
        this.f5102a = i10;
        this.f5103c = aVar;
        this.b = z4;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.fragment.zoomring.FragmentZoomRing.wc(com.android.camera.fragment.zoomring.FragmentZoomRing, boolean, V3.J):void */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f5102a) {
            case 0:
                c1 c1Var = (c1) obj;
                g gVar = (g) this.f5103c;
                if (!this.b) {
                    gVar.getClass();
                } else if (gVar.f5106c == 163) {
                    if (c1Var.isZoomTipShowing()) {
                        c1Var.clearZoomAlertStatus();
                    }
                }
                c1Var.clearZoomAlertStatusWithoutAnim();
                c1Var.alertAudioZoomIndicator(true);
                break;
            case 1:
                FragmentZoomRing.wc((FragmentZoomRing) this.f5103c, this.b, (J) obj);
                break;
            default:
                ((BaseFragment) this.f5103c).lambda$exclusiveRequest$2(this.b, (InterfaceC1065d0) obj);
                break;
        }
    }
}
