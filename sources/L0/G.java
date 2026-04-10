package L0;

import android.graphics.Point;
import android.graphics.Rect;
import s0.C3294f;

/* JADX INFO: loaded from: classes.dex */
public final class G {
    public static final int e = C3294f.b(14.5f);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f4505f = C3294f.b(14.5f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4506a = 0;
    public int b = e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f4507c = new Rect();
    public final Rect d = new Rect();

    public final synchronized Rect a() {
        return new Rect(this.f4507c);
    }

    public final synchronized Point b() {
        return new Point(this.f4506a, this.b);
    }
}
