package A3;

import V3.InterfaceC1064d;
import b0.C1283A;
import com.android.camera.module.Camera2Module;
import com.android.camera2.compat.theme.custom.mm.top.MainTopBar;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class O implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f554a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ O(boolean z4, int i10) {
        this.f554a = i10;
        this.b = z4;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f554a) {
            case 0:
                com.android.camera.module.J j10 = (com.android.camera.module.J) obj;
                if (j10 instanceof Camera2Module) {
                    ((Camera2Module) j10).onHandGestureSwitched(!this.b);
                }
                break;
            case 1:
                ((C1283A) obj).setComponentValue(160, this.b ? com.android.camera.data.data.c.VALUE_ON : com.android.camera.data.data.c.VALUE_OFF);
                break;
            case 2:
                MainTopBar.lambda$onRawClick$25(this.b, (InterfaceC1064d) obj);
                break;
            default:
                V3.O0 o02 = (V3.O0) obj;
                if (this.b) {
                    o02.B2(5);
                }
                o02.onFinish();
                break;
        }
    }
}
