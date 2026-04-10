package miuix.view;

import A.C0542c0;
import android.content.res.Configuration;

/* JADX INFO: loaded from: classes7.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f26593a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f26594c;
    public int d;
    public float e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f26595f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f26596g;

    public d(Configuration configuration) {
        this.f26593a = configuration.screenWidthDp;
        this.b = configuration.screenHeightDp;
        int i10 = configuration.densityDpi;
        this.f26594c = i10;
        this.d = i10;
        float f10 = i10 * 0.00625f;
        this.e = f10;
        float f11 = configuration.fontScale;
        this.f26596g = f11;
        this.f26595f = f10 * (f11 == 0.0f ? 1.0f : f11);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Float.compare(this.e, dVar.e) == 0 && Float.compare(this.f26595f, dVar.f26595f) == 0 && Float.compare(this.f26596g, dVar.f26596g) == 0 && this.d == dVar.d && this.f26594c == dVar.f26594c;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("{ densityDpi:");
        sb2.append(this.d);
        sb2.append(", density:");
        sb2.append(this.e);
        sb2.append(", windowWidthDp:");
        sb2.append(this.f26593a);
        sb2.append(", windowHeightDp: ");
        sb2.append(this.b);
        sb2.append(", scaledDensity:");
        sb2.append(this.f26595f);
        sb2.append(", fontScale: ");
        sb2.append(this.f26596g);
        sb2.append(", defaultBitmapDensity:");
        return C0542c0.k(sb2, "}", this.f26594c);
    }
}
