package A3;

import A.C0554e2;
import A.C0587l0;
import com.android.camera.R;
import com.xiaomi.camera.basic.Global;
import java.util.function.Consumer;

/* JADX INFO: renamed from: A3.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0719q implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f788a;
    public final /* synthetic */ int b;

    public /* synthetic */ C0719q(int i10, int i11) {
        this.f788a = i11;
        this.b = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f788a) {
            case 0:
                ((V3.c1) obj).alertSwitchTip("cvtype", 0, this.b);
                break;
            case 1:
                ((V3.c1) obj).alertRecommendTipHint(0, Global.getContext().getString(this.b, Global.getContext().getString(R.string.ga6)), com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
                break;
            case 2:
                ((V3.c1) obj).alertTopBarOperationTip("hdr", 0, this.b);
                break;
            case 3:
                b0.K k10 = (b0.K) obj;
                int i10 = this.b;
                V3.B.impl().ifPresent(new C0708m0(k10.h(i10), 1));
                V3.e1.impl().ifPresent(new A.H(10));
                V3.j1.impl().ifPresent(new C0587l0(25));
                V3.c1.impl().ifPresent(new C0554e2(k10, i10, 1));
                break;
            default:
                V3.T0 t02 = (V3.T0) obj;
                t02.g6(true, false);
                t02.r3(this.b);
                break;
        }
    }
}
