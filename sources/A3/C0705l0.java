package A3;

import P5.AbstractC0984a;
import V3.InterfaceC1098u0;
import com.android.camera.module.video.FastMotionModule;
import com.android.camera.ui.ColorImageView;
import java.util.function.Consumer;

/* JADX INFO: renamed from: A3.l0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0705l0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f743a;
    public final /* synthetic */ String b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ C0705l0(String str, int i10) {
        this.f743a = i10;
        this.b = str;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f743a) {
            case 0:
                ((V3.c1) obj).alertTopBarOperationTip("cvlens", 0, this.b);
                break;
            case 1:
                ((InterfaceC1098u0) obj).fd(this.b);
                break;
            case 2:
                ((V3.B) obj).vf(this.b);
                break;
            case 3:
                ((V3.B) obj).Gc(this.b);
                break;
            case 4:
                ((V3.B) obj).Ta(this.b);
                break;
            case 5:
                FastMotionModule.lambda$updateTimeLapseSpeed$4(this.b, (AbstractC0984a) obj);
                break;
            case 6:
                ((ColorImageView) obj).setContentDescription(this.b);
                break;
            default:
                ((V3.B) obj).B1(210, this.b);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ C0705l0(String str, String str2) {
        this.f743a = 2;
        this.b = str2;
    }
}
