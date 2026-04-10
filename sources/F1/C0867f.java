package F1;

import android.graphics.Bitmap;
import java.util.function.Supplier;

/* JADX INFO: renamed from: F1.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0867f implements Supplier<Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0868g f2604a;

    public C0867f(C0868g c0868g) {
        this.f2604a = c0868g;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // java.util.function.Supplier
    public final Bitmap get() {
        C0868g c0868g = this.f2604a;
        return C0868g.b((A) c0868g.f2605a, (u) c0868g.b, false);
    }
}
