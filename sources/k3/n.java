package k3;

import androidx.annotation.NonNull;
import java.util.Arrays;
import l3.C2864a;
import l3.C2870g;

/* JADX INFO: loaded from: classes2.dex */
public final class n extends m {
    @Override // k3.a, k3.g
    public final boolean e(g gVar) {
        boolean zE = super.e(gVar);
        if (gVar instanceof n) {
            return zE && this.f23167h == ((n) gVar).f23167h;
        }
        return zE;
    }

    @Override // k3.m, k3.a
    public final C2864a g() {
        return new C2870g(this);
    }

    @Override // k3.m, k3.g
    public final k s() {
        return k.f23204c;
    }

    @Override // k3.m
    @NonNull
    public final String toString() {
        return "PadLayout{mWholeArea=" + this.f23163a + ", mPreviewViews=" + Arrays.toString(this.d) + ", mControlViews=" + Arrays.toString(this.e) + ", mGalleryViews=" + Arrays.toString(this.f23165f) + "} ";
    }
}
