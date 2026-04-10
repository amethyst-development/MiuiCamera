package A3;

import P5.AbstractC0984a;
import com.android.camera.R;
import com.xiaomi.camera.basic.Global;
import java.util.function.Consumer;

/* JADX INFO: renamed from: A3.r0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0722r0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f796a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ C0722r0(boolean z4, int i10) {
        this.f796a = i10;
        this.b = z4;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f796a) {
            case 0:
                AbstractC0984a abstractC0984aR = ((com.android.camera.module.J) obj).getCameraManager().r();
                if (abstractC0984aR != null) {
                    abstractC0984aR.T0(this.b);
                }
                break;
            case 1:
                ((V3.c1) obj).alertRecommendDescTip("ai_aduio_mics_blocking_desc", this.b ? 0 : 8, R.string.ggd, -1L);
                break;
            case 2:
                ((V3.B) obj).l6(true, this.b);
                break;
            case 3:
                ((V3.B) obj).D0(this.b ? com.android.camera.data.data.c.VALUE_OFF : com.android.camera.data.data.c.VALUE_ON);
                break;
            default:
                ((V3.c1) obj).alertRecommendTipHint(this.b ? 0 : 8, Global.getApplication().getString(R.string.gam), -1L);
                break;
        }
    }
}
