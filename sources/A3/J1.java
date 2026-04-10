package A3;

import com.android.camera.ui.DragLayout;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class J1 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f507a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f508c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ J1(int i10, boolean z4) {
        this.f507a = 1;
        this.b = i10;
        this.f508c = z4;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f507a) {
            case 0:
                ((X3.c) obj).onCustomWheelScroll(null, false, this.f508c, this.b, 8);
                break;
            case 1:
                DragLayout.c cVar = (DragLayout.c) obj;
                if (cVar != null) {
                    cVar.Z(this.b, this.f508c);
                }
                break;
            default:
                V3.c1 c1Var = (V3.c1) obj;
                boolean z4 = this.f508c;
                int i10 = this.b;
                if (!z4) {
                    c1Var.alertSmartCompositionTip(8, i10);
                } else {
                    c1Var.alertSmartCompositionTip(0, i10);
                }
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ J1(boolean z4, int i10, int i11) {
        this.f507a = i11;
        this.f508c = z4;
        this.b = i10;
    }
}
