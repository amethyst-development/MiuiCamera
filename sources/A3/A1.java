package A3;

import android.view.KeyEvent;
import com.android.camera.module.Camera2Module;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class A1 implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f437a;
    public final /* synthetic */ KeyEvent b;

    public /* synthetic */ A1(int i10, KeyEvent keyEvent) {
        this.f437a = i10;
        this.b = keyEvent;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f437a) {
            case 0:
                return Boolean.valueOf(((V3.J) obj).ef(this.b));
            default:
                return Camera2Module.lambda$performKeyClicked$45(this.b, (V3.J) obj);
        }
    }
}
