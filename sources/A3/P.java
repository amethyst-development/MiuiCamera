package A3;

import P5.C0998h;
import com.android.camera.R;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class P implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f559a;
    public final /* synthetic */ Q0 b;

    public /* synthetic */ P(Q0 q02, int i10) {
        this.f559a = i10;
        this.b = q02;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f559a) {
            case 0:
                Q0 q02 = this.b;
                q02.getClass();
                if (!C0998h.b3(((com.android.camera.module.J) obj).getCameraManager().getCapabilities())) {
                    q02.Cc(0.0f);
                }
                break;
            default:
                this.b.getClass();
                Q0.Aa("audio_volume_overhigh_desc", false);
                ((V3.c1) obj).alertRecommendDescTip("audio_volume_overhigh_desc", 0, R.string.f1e);
                break;
        }
    }
}
