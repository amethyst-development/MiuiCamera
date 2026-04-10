package m;

import android.graphics.Rect;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.collection.LongSparseArray;
import androidx.collection.SparseArrayCompat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import r.C3202d;
import r.C3206h;
import y.C3648c;

/* JADX INFO: renamed from: m.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2932d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HashMap f23907c;
    public HashMap d;
    public HashMap e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f23908f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SparseArrayCompat<C3202d> f23909g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public LongSparseArray<u.e> f23910h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList f23911i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Rect f23912j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f23913k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f23914l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f23915m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f23906a = new t();
    public final HashSet<String> b = new HashSet<>();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f23916n = 0;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final void a(String str) {
        C3648c.b(str);
        this.b.add(str);
    }

    public final float b() {
        return (long) (((this.f23914l - this.f23913k) / this.f23915m) * 1000.0f);
    }

    @Nullable
    public final C3206h c(String str) {
        this.f23908f.size();
        for (int i10 = 0; i10 < this.f23908f.size(); i10++) {
            C3206h c3206h = (C3206h) this.f23908f.get(i10);
            String str2 = c3206h.f27793a;
            if (str2.equalsIgnoreCase(str) || (str2.endsWith("\r") && str2.substring(0, str2.length() - 1).equalsIgnoreCase(str))) {
                return c3206h;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LottieComposition:\n");
        Iterator it = this.f23911i.iterator();
        while (it.hasNext()) {
            sb2.append(((u.e) it.next()).a("\t"));
        }
        return sb2.toString();
    }
}
