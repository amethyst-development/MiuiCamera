package q5;

import We.j;
import android.annotation.SuppressLint;
import android.graphics.Point;
import android.graphics.Rect;

/* JADX INFO: renamed from: q5.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"RtlHardcoded"})
public final class C3180a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f27617a = new Rect();
    public final Rect b = new Rect();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f27618c = new Rect();
    public final Point d = new Point();
    public float e = -0.1f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f27619f = -0.1f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f27620g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f27621h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f27622i;

    public static void c(Rect rect, Rect rect2, int i10) {
        if (Rect.intersects(rect, rect2)) {
            Point point = i10 != 51 ? i10 != 53 ? i10 != 83 ? i10 != 85 ? new Point() : new Point(rect.left, rect.top) : new Point(rect.right, rect.top) : new Point(rect.left, rect.bottom) : new Point(rect.right, rect.bottom);
            Point point2 = new Point(point);
            if (i10 == 51) {
                int i11 = point2.x;
                int i12 = rect2.left;
                int i13 = i11 - i12;
                int i14 = point2.y;
                int i15 = rect2.top;
                if (i13 < i14 - i15) {
                    point2.x = i12;
                } else {
                    point2.y = i15;
                }
            } else if (i10 == 53) {
                int i16 = rect2.right;
                int i17 = i16 - point2.x;
                int i18 = point2.y;
                int i19 = rect2.top;
                if (i17 < i18 - i19) {
                    point2.x = i16;
                } else {
                    point2.y = i19;
                }
            } else if (i10 == 83) {
                int i20 = point2.x;
                int i21 = rect2.left;
                int i22 = i20 - i21;
                int i23 = rect2.bottom;
                if (i22 < i23 - point2.y) {
                    point2.x = i21;
                } else {
                    point2.y = i23;
                }
            } else if (i10 == 85) {
                int i24 = rect2.right;
                int i25 = i24 - point2.x;
                int i26 = rect2.bottom;
                if (i25 < i26 - point2.y) {
                    point2.x = i24;
                } else {
                    point2.y = i26;
                }
            }
            rect.offset(point2.x - point.x, point2.y - point.y);
        }
    }

    public final j<Integer, Integer> a() {
        float f10 = this.e;
        Rect rect = this.f27618c;
        return new j<>(Integer.valueOf((int) (f10 * rect.width())), Integer.valueOf((int) (this.f27619f * rect.height())));
    }

    public final boolean b() {
        return (this.e == -0.1f || this.f27619f == -0.1f) ? false : true;
    }

    public final void d() {
        Point point = this.d;
        Rect rect = this.f27618c;
        this.e = (point.x - (this.f27620g / 2.0f)) / rect.width();
        this.f27619f = (point.y - (this.f27620g / 2.0f)) / rect.height();
    }
}
