package A3;

import b0.C1293d0;
import com.android.camera2.compat.theme.custom.cv.widget.MiuiWidgetUtil;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class F1 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f465a = 1;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f466c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ F1(int i10, AtomicBoolean atomicBoolean) {
        this.b = i10;
        this.f466c = atomicBoolean;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f465a) {
            case 0:
                V3.c1 c1Var = (V3.c1) obj;
                String componentValue = ((C1293d0) this.f466c).getComponentValue(this.b);
                c1Var.alertTopBarOperationTip("handle_camera_function", 0, "REARx7".equals(componentValue) ? O9.f.camera_handle_ultra_pixel_tips_200mp : "REARx5".equals(componentValue) ? O9.f.camera_handle_ultra_pixel_tips_50mp : com.android.camera.data.data.c.VALUE_OFF.equals(componentValue) ? O9.f.camera_handle_ultra_pixel_tips_12_5mp : -1);
                break;
            default:
                MiuiWidgetUtil.lambda$setWidgetCameraMasterFilter$0(this.b, (AtomicBoolean) this.f466c, (V3.B) obj);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ F1(C1293d0 c1293d0, int i10) {
        this.f466c = c1293d0;
        this.b = i10;
    }
}
