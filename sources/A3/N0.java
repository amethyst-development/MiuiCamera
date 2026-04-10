package A3;

import com.android.camera.module.Camera2Module;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class N0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f551a;
    public final /* synthetic */ String b;

    public /* synthetic */ N0(String str, int i10) {
        this.f551a = i10;
        this.b = str;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f551a) {
            case 0:
                com.android.camera.module.J j10 = (com.android.camera.module.J) obj;
                if (j10 instanceof Camera2Module) {
                    ((Camera2Module) j10).mHdrManager.e(this.b);
                }
                break;
            case 1:
                ((V3.c1) obj).alertTopBarOperationTip("handle_camera_function", 0, this.b);
                break;
            default:
                ((V3.B) obj).A4(this.b);
                break;
        }
    }
}
