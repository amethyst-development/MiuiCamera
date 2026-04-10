package s0;

import android.view.DisplayCutout;
import androidx.fragment.app.FragmentActivity;
import java.util.function.Function;

/* JADX INFO: renamed from: s0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3292d implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28096a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.Camera.Hj(c1.l, com.android.camera.module.loader.base.StartControl, A.L0):void, s0.f.d(android.view.Display):android.graphics.Rect] */
    public /* synthetic */ C3292d(int i10) {
        this.f28096a = i10;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f28096a) {
            case 0:
                DisplayCutout displayCutout = (DisplayCutout) obj;
                return C3294f.y() ? displayCutout.getBoundingRectRight() : displayCutout.getBoundingRectLeft();
            default:
                FragmentActivity fragmentActivity = (FragmentActivity) obj;
                return Boolean.valueOf(fragmentActivity.isFinishing() || fragmentActivity.isDestroyed());
        }
    }
}
