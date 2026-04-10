package w;

import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.collection.SparseArrayCompat;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.view.animation.PathInterpolatorCompat;
import java.io.IOException;
import java.lang.ref.WeakReference;
import m.C2932d;
import x.AbstractC3610b;
import z.C3731a;

/* JADX INFO: loaded from: classes.dex */
public final class q {
    public static SparseArrayCompat<WeakReference<Interpolator>> b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinearInterpolator f29807a = new LinearInterpolator();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AbstractC3610b.a f29808c = AbstractC3610b.a.a("t", "s", "e", "o", "i", "h", TypedValues.TransitionType.S_TO, "ti");

    public static <T> C3731a<T> a(AbstractC3610b abstractC3610b, C2932d c2932d, float f10, H<T> h10, boolean z4) throws IOException {
        Interpolator interpolator;
        T t10;
        WeakReference<Interpolator> weakReference;
        if (!z4) {
            return new C3731a<>(h10.a(abstractC3610b, f10));
        }
        abstractC3610b.b();
        PointF pointFB = null;
        PointF pointFB2 = null;
        T tA = null;
        T tA2 = null;
        PointF pointFB3 = null;
        PointF pointFB4 = null;
        float fG = 0.0f;
        while (true) {
            boolean z7 = false;
            while (abstractC3610b.e()) {
                switch (abstractC3610b.l(f29808c)) {
                    case 0:
                        fG = (float) abstractC3610b.g();
                        break;
                    case 1:
                        tA2 = h10.a(abstractC3610b, f10);
                        break;
                    case 2:
                        tA = h10.a(abstractC3610b, f10);
                        break;
                    case 3:
                        pointFB = p.b(abstractC3610b, f10);
                        break;
                    case 4:
                        pointFB2 = p.b(abstractC3610b, f10);
                        break;
                    case 5:
                        if (abstractC3610b.h() == 1) {
                            z7 = true;
                        }
                        break;
                    case 6:
                        pointFB4 = p.b(abstractC3610b, f10);
                        break;
                    case 7:
                        pointFB3 = p.b(abstractC3610b, f10);
                        break;
                    default:
                        abstractC3610b.n();
                        break;
                }
            }
            abstractC3610b.d();
            if (z7) {
                interpolator = f29807a;
                t10 = tA2;
            } else {
                if (pointFB == null || pointFB2 == null) {
                    interpolator = f29807a;
                } else {
                    float f11 = -f10;
                    pointFB.x = y.f.b(pointFB.x, f11, f10);
                    pointFB.y = y.f.b(pointFB.y, -100.0f, 100.0f);
                    pointFB2.x = y.f.b(pointFB2.x, f11, f10);
                    float fB = y.f.b(pointFB2.y, -100.0f, 100.0f);
                    pointFB2.y = fB;
                    float f12 = pointFB.x;
                    float f13 = pointFB.y;
                    float f14 = pointFB2.x;
                    PathMeasure pathMeasure = y.g.f30220a;
                    int i10 = f12 != 0.0f ? (int) (527 * f12) : 17;
                    if (f13 != 0.0f) {
                        i10 = (int) (i10 * 31 * f13);
                    }
                    if (f14 != 0.0f) {
                        i10 = (int) (i10 * 31 * f14);
                    }
                    if (fB != 0.0f) {
                        i10 = (int) (i10 * 31 * fB);
                    }
                    synchronized (q.class) {
                        if (b == null) {
                            b = new SparseArrayCompat<>();
                        }
                        weakReference = b.get(i10);
                    }
                    Interpolator interpolatorCreate = weakReference != null ? weakReference.get() : null;
                    if (weakReference == null || interpolatorCreate == null) {
                        interpolatorCreate = PathInterpolatorCompat.create(pointFB.x / f10, pointFB.y / f10, pointFB2.x / f10, pointFB2.y / f10);
                        try {
                            WeakReference<Interpolator> weakReference2 = new WeakReference<>(interpolatorCreate);
                            synchronized (q.class) {
                                b.put(i10, weakReference2);
                            }
                        } catch (ArrayIndexOutOfBoundsException unused) {
                        }
                    }
                    interpolator = interpolatorCreate;
                }
                t10 = tA;
            }
            C3731a<T> c3731a = new C3731a<>(c2932d, tA2, t10, interpolator, fG, null);
            c3731a.f30547m = pointFB4;
            c3731a.f30548n = pointFB3;
            return c3731a;
        }
    }
}
