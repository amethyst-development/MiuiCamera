package P5;

import android.util.Range;
import android.util.Size;

/* JADX INFO: loaded from: classes2.dex */
public final class I0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Size f6776a;
    public final Range<Integer> b;

    public I0(int i10, int i11, int i12, int i13, int i14) {
        if (i13 < 120) {
            throw new IllegalArgumentException("fpsMax must be at least 120");
        }
        if (i10 <= 0) {
            throw new IllegalArgumentException("width must be positive");
        }
        if (i11 <= 0) {
            throw new IllegalArgumentException("height must be positive");
        }
        if (i12 <= 0) {
            throw new IllegalArgumentException("fpsMin must be positive");
        }
        this.f6776a = new Size(i10, i11);
        if (i14 <= 0) {
            throw new IllegalArgumentException("batchSizeMax must be positive");
        }
        this.b = new Range<>(Integer.valueOf(i12), Integer.valueOf(i13));
    }
}
