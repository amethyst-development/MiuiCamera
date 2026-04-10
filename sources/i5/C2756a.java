package i5;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: renamed from: i5.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2756a extends Drawable {
    public static final int e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f22585a;
    public n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f22586c;
    public float d;

    static {
        int iRgb = Color.rgb(255, 204, 0);
        e = iRgb;
        Color.argb(102, Color.red(iRgb), Color.green(iRgb), Color.blue(iRgb));
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        if (canvas == null || this.f22586c == -1.0f || this.d == -1.0f) {
            return;
        }
        canvas.save();
        this.f22585a.b(canvas);
        canvas.restore();
        canvas.save();
        this.b.b(canvas);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(@IntRange(from = 0, to = IjkMediaMeta.AV_CH_LAYOUT_7POINT1_WIDE_BACK) int i10) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(@Nullable ColorFilter colorFilter) {
    }
}
