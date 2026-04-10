package A3;

import com.xiaomi.gl.MIGL;
import java.util.Objects;
import java.util.function.Consumer;

/* JADX INFO: renamed from: A3.u1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0732u1 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f827a;
    public final /* synthetic */ String b;

    public /* synthetic */ C0732u1(String str, int i10) {
        this.f827a = i10;
        this.b = str;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f827a) {
            case 0:
                ((V3.c1) obj).alertTopBarOperationTip("handle_camera_function", 0, this.b);
                break;
            case 1:
                ((V3.c1) obj).alertFlashFrontAdjustSwitchLayout(Objects.equals(this.b, "107"), false);
                break;
            case 2:
                ((V3.B) obj).X1(this.b);
                break;
            case 3:
                ((V3.c1) obj).updateRecordingTime(this.b);
                break;
            case 4:
                ((V3.B) obj).B1(226, this.b);
                break;
            default:
                MIGL.lambda$glDeleteProgram$4(this.b, (Integer) obj);
                break;
        }
    }
}
