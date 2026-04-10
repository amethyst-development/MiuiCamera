package y5;

import A3.C0671c2;
import android.util.Pair;

/* JADX INFO: renamed from: y5.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3658b {
    public static final boolean d = u5.a.f28738a;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Pair<Integer, Integer> f30243a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f30244c = false;

    public final boolean a() {
        Pair<Integer, Integer> pair = this.f30243a;
        boolean z4 = false;
        boolean z7 = (pair.first == null || pair.second == null) ? false : true;
        boolean z10 = d;
        if (z10) {
            C0671c2.G("b", "isVideoSizeAvailable " + z7);
        }
        if (z7) {
            if (z10) {
                C0671c2.G("b", "isSurfaceTextureAvailable " + this.b);
            }
            if (this.b) {
                z4 = true;
            }
        }
        if (z10) {
            C0671c2.G("b", "isReadyForPlayback " + z4);
        }
        return z4;
    }

    public final String toString() {
        return C3658b.class.getSimpleName() + a();
    }
}
