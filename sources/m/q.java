package m;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class q<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final V f23988a;

    @Nullable
    public final Throwable b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public q(V v2) {
        this.f23988a = v2;
        this.b = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        V v2 = this.f23988a;
        if (v2 != null && v2.equals(qVar.f23988a)) {
            return true;
        }
        Throwable th2 = this.b;
        if (th2 == null || qVar.b == null) {
            return false;
        }
        return th2.toString().equals(th2.toString());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f23988a, this.b});
    }

    public q(Throwable th2) {
        this.b = th2;
        this.f23988a = null;
    }
}
