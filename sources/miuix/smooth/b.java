package miuix.smooth;

import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import miuix.smooth.SmoothContainerDrawable2;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends SmoothContainerDrawable2 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RectF f26494i = new RectF();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Path f26495j = new Path();

    @Override // miuix.smooth.SmoothContainerDrawable2, android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        int i10 = Build.VERSION.SDK_INT;
        SmoothContainerDrawable2.ContainerState containerState = this.f26483a;
        if (i10 < 30) {
            outline.setRoundRect(containerState.getBounds(), containerState.mRadius);
            return;
        }
        Path path = this.f26495j;
        path.reset();
        Rect bounds = containerState.getBounds();
        RectF rectF = this.f26494i;
        rectF.left = bounds.left;
        rectF.top = bounds.top;
        rectF.right = bounds.right;
        rectF.bottom = bounds.bottom;
        float f10 = containerState.mRadius;
        path.addRoundRect(rectF, f10, f10, Path.Direction.CW);
        outline.setPath(path);
    }
}
