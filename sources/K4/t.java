package K4;

import android.view.MotionEvent;
import com.android.camera2.compat.theme.custom.mm.top.C1616j0;
import com.android.camera2.compat.theme.custom.mm.top.G0;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class t implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4246a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t(Object obj, int i10) {
        this.f4246a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f4246a) {
            case 0:
                return (Boolean) ((Bg.o) this.b).invoke(obj);
            case 1:
                return (String) ((Bg.o) this.b).invoke(obj);
            case 2:
                return TopConfigItemUtil.getVideoFpsItemBuilder$lambda$479$lambda$477$lambda$474((C1616j0) this.b, obj);
            case 3:
                return (Integer) ((G0) this.b).invoke(obj);
            default:
                ((a4.b) obj).D6((MotionEvent) this.b);
                return Boolean.TRUE;
        }
    }
}
