package z;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import androidx.annotation.Nullable;
import m.C2932d;

/* JADX INFO: renamed from: z.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3731a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final C2932d f30538a;

    @Nullable
    public final T b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public T f30539c;

    @Nullable
    public final Interpolator d;
    public final float e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public Float f30540f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f30541g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f30542h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f30543i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f30544j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f30545k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f30546l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public PointF f30547m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public PointF f30548n;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C3731a(C2932d c2932d, @Nullable T t10, @Nullable T t11, @Nullable Interpolator interpolator, float f10, @Nullable Float f11) {
        this.f30541g = -3987645.8f;
        this.f30542h = -3987645.8f;
        this.f30543i = 784923401;
        this.f30544j = 784923401;
        this.f30545k = Float.MIN_VALUE;
        this.f30546l = Float.MIN_VALUE;
        this.f30547m = null;
        this.f30548n = null;
        this.f30538a = c2932d;
        this.b = t10;
        this.f30539c = t11;
        this.d = interpolator;
        this.e = f10;
        this.f30540f = f11;
    }

    public final float a() {
        C2932d c2932d = this.f30538a;
        if (c2932d == null) {
            return 1.0f;
        }
        if (this.f30546l == Float.MIN_VALUE) {
            if (this.f30540f == null) {
                this.f30546l = 1.0f;
            } else {
                this.f30546l = ((this.f30540f.floatValue() - this.e) / (c2932d.f23914l - c2932d.f23913k)) + b();
            }
        }
        return this.f30546l;
    }

    public final float b() {
        C2932d c2932d = this.f30538a;
        if (c2932d == null) {
            return 0.0f;
        }
        if (this.f30545k == Float.MIN_VALUE) {
            float f10 = c2932d.f23913k;
            this.f30545k = (this.e - f10) / (c2932d.f23914l - f10);
        }
        return this.f30545k;
    }

    public final boolean c() {
        return this.d == null;
    }

    public final String toString() {
        return "Keyframe{startValue=" + this.b + ", endValue=" + this.f30539c + ", startFrame=" + this.e + ", endFrame=" + this.f30540f + ", interpolator=" + this.d + '}';
    }

    public C3731a(T t10) {
        this.f30541g = -3987645.8f;
        this.f30542h = -3987645.8f;
        this.f30543i = 784923401;
        this.f30544j = 784923401;
        this.f30545k = Float.MIN_VALUE;
        this.f30546l = Float.MIN_VALUE;
        this.f30547m = null;
        this.f30548n = null;
        this.f30538a = null;
        this.b = t10;
        this.f30539c = t10;
        this.d = null;
        this.e = Float.MIN_VALUE;
        this.f30540f = Float.valueOf(Float.MAX_VALUE);
    }
}
