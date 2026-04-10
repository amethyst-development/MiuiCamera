package Ya;

import Bg.t;
import android.view.MotionEvent;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import java.util.function.Function;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10295a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f10295a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f10295a) {
            case 0:
                ((b) this.b).getClass();
                return Boolean.valueOf(((T3.b) obj).gg(186));
            case 1:
                return TopConfigItemUtil.getUltraPixelItemBuilder$lambda$425((t) this.b, obj);
            default:
                ((a4.b) obj).D6((MotionEvent) this.b);
                return Boolean.TRUE;
        }
    }
}
