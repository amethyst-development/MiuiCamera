package ac;

import A.C0594m2;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f10841a;
    public final float b;

    public b(float f10, float f11, float f12, float f13) {
        this.f10841a = f12 - f10;
        this.b = f13 - f11;
    }

    @NonNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Vector{");
        sb2.append(this.f10841a);
        sb2.append(", ");
        return C0594m2.g(sb2, "}", this.b);
    }
}
