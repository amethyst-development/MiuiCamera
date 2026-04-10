package A3;

import V3.InterfaceC1065d0;
import V3.InterfaceC1086o;
import com.android.camera.ui.DragLayout;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class X implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f617a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ X(boolean z4, int i10) {
        this.f617a = i10;
        this.b = z4;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        boolean z4 = this.b;
        switch (this.f617a) {
            case 0:
                ((InterfaceC1065d0) obj).U3(8, -4, z4 ? 1 : 3);
                break;
            case 1:
                ((kb.b) obj).W8(z4);
                break;
            case 2:
                ((InterfaceC1086o) obj).af(!z4);
                break;
            case 3:
                ((V3.B) obj).ni(z4);
                break;
            case 4:
                boolean z7 = DragLayout.f16062r;
                ((g5.d) obj).L6(z4);
                break;
            default:
                ((V3.b1) obj).A3(z4, true, false);
                break;
        }
    }
}
