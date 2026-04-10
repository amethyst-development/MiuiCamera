package zi;

import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
import miuix.animation.Folme;

/* JADX INFO: renamed from: zi.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3800b {

    /* JADX INFO: renamed from: zi.b$a */
    public static class a extends ViewOutlineProvider {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f30807a;
        public int b;

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            Path path = new Path();
            RectF rectF = new RectF(0.0f, 0.0f, view.getWidth(), view.getHeight());
            float f10 = this.f30807a;
            int i10 = this.b;
            float[] fArr = i10 == 2 ? new float[]{f10, f10, f10, f10, 0.0f, 0.0f, 0.0f, 0.0f} : i10 == 4 ? new float[]{0.0f, 0.0f, 0.0f, 0.0f, f10, f10, f10, f10} : i10 == 1 ? new float[]{f10, f10, f10, f10, f10, f10, f10, f10} : null;
            if (fArr != null) {
                path.addRoundRect(rectF, fArr, Path.Direction.CW);
                outline.setAlpha(0.0f);
                outline.setConvexPath(path);
            }
        }
    }

    public static void a(int i10, float f10, View view) {
        if (Folme.isInDraggingState(view)) {
            return;
        }
        if (i10 != 2 && i10 != 4 && i10 != 1) {
            view.setOutlineProvider(null);
            view.setClipToOutline(false);
            return;
        }
        a aVar = new a();
        aVar.b = i10;
        aVar.f30807a = f10;
        view.setOutlineProvider(aVar);
        view.setClipToOutline(true);
    }
}
