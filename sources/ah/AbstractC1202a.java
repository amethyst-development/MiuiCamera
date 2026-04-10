package ah;

import android.graphics.Paint;
import android.view.View;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: ah.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC1202a extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10894a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Paint f10895c;
    public float d;

    public final float getMDotStart() {
        return this.d;
    }

    public final Paint getMPaint() {
        return this.f10895c;
    }

    public final int getPageCount() {
        return this.f10894a;
    }

    public final int get_currentPage() {
        return this.b;
    }

    public void setCount(int i10) {
        this.f10894a = i10;
    }

    public void setCurrentPage(int i10) {
        this.b = i10;
        invalidate();
    }

    public final void setMDotStart(float f10) {
        this.d = f10;
    }

    public final void setMPaint(Paint paint) {
        l.f(paint, "<set-?>");
        this.f10895c = paint;
    }

    public final void setPageCount(int i10) {
        this.f10894a = i10;
    }

    public final void set_currentPage(int i10) {
        this.b = i10;
    }
}
