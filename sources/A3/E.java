package A3;

import com.android.camera.R;
import java.util.ArrayList;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class E implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f455a;
    public final /* synthetic */ Q0 b;

    public /* synthetic */ E(Q0 q02, int i10) {
        this.f455a = i10;
        this.b = q02;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Q0 q02 = this.b;
        switch (this.f455a) {
            case 0:
                com.android.camera.module.J j10 = (com.android.camera.module.J) obj;
                q02.getClass();
                if (j10.getModuleIndex() == 172) {
                    V3.c1 c1VarA = V3.c1.a();
                    V3.e1 e1VarA = V3.e1.a();
                    if (c1VarA != null && e1VarA != null && !e1VarA.isExtraMenuShowing()) {
                        b0.Y y10 = (b0.Y) Z.a.a().v(b0.Y.class);
                        if (com.android.camera.data.data.j.D(j10.getModuleIndex()) && !y10.k()) {
                            if (e1VarA.getTipsState("960fps_desc")) {
                                Q0.Aa("960fps_desc", false);
                                c1VarA.alertRecommendDescTip("960fps_desc", 0, R.string.fmq);
                            }
                        }
                        String componentValue = y10.getComponentValue(172);
                        ArrayList<String> arrayList = com.android.camera.module.video.y.f15822a;
                        if ("slow_motion_960_direct".equals(componentValue) && e1VarA.getTipsState("960fps_desc")) {
                            Q0.Aa("960fps_desc", false);
                            c1VarA.alertRecommendDescTip("960fps_desc", 0, q02.f565a.getString(R.string.fyu, new Object[]{960, 30}));
                            break;
                        }
                    }
                }
                break;
            default:
                q02.ud(true);
                break;
        }
    }
}
