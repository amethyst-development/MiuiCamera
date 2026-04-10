package A3;

import V3.InterfaceC1065d0;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.android.camera.ui.w0;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Q1 implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f567a;
    public final /* synthetic */ Object b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ Q1(w0.b bVar, MotionEvent motionEvent) {
        this.f567a = 1;
        this.b = bVar;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f567a) {
            case 0:
                return Boolean.valueOf(((V3.J) obj).Lb((KeyEvent) this.b));
            case 1:
                return Boolean.valueOf(((V3.B) obj).Le(com.android.camera.ui.w0.this.f17091m));
            case 2:
                return TopConfigItemUtil.getConfigEquipStreetItemBuilder$lambda$128$lambda$127((lf.l) this.b, obj);
            case 3:
                o3.n nVar = (o3.n) this.b;
                return Boolean.valueOf(((InterfaceC1065d0) obj).Wb(nVar.f27098a, nVar.b));
            default:
                return Boolean.valueOf(((a4.b) obj).J6((MotionEvent) this.b));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ Q1(Object obj, int i10) {
        this.f567a = i10;
        this.b = obj;
    }
}
