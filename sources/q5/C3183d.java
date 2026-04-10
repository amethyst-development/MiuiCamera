package q5;

import Ui.j;
import android.graphics.Point;
import com.android.camera.ui.CameraSnapView;
import com.android.camera.ui.suspendshutter.V9SuspendShutterButton;
import l5.C2882b;
import l5.G;

/* JADX INFO: renamed from: q5.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3183d extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ V9SuspendShutterButton f27623a;

    public C3183d(V9SuspendShutterButton v9SuspendShutterButton) {
        this.f27623a = v9SuspendShutterButton;
    }

    @Override // Ui.j, android.animation.TimeInterpolator
    public final float getInterpolation(float f10) {
        float interpolation = super.getInterpolation(f10);
        V9SuspendShutterButton v9SuspendShutterButton = this.f27623a;
        C2882b c2882b = ((CameraSnapView) v9SuspendShutterButton.f17053l).d;
        c2882b.f23657c.n(interpolation);
        c2882b.d.n(interpolation);
        c2882b.f23658f.n(interpolation);
        c2882b.invalidateSelf();
        G g2 = v9SuspendShutterButton.f17057p;
        g2.f23643c0.n(interpolation);
        g2.f23657c.n(interpolation);
        g2.d.n(interpolation);
        g2.f23658f.n(interpolation);
        g2.invalidateSelf();
        Point point = v9SuspendShutterButton.f17065y;
        v9SuspendShutterButton.h((int) ((point.x - v9SuspendShutterButton.getX()) * interpolation), (int) ((point.y - v9SuspendShutterButton.getY()) * interpolation));
        v9SuspendShutterButton.r();
        return interpolation;
    }
}
