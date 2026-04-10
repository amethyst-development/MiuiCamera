package m3;

import android.widget.ImageView;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f24047a;
    public final int[] b;

    public s(ImageView imageView, int[] iArr) {
        this.f24047a = imageView;
        this.b = iArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f24047a.equals(sVar.f24047a) && this.b.equals(sVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (this.f24047a.hashCode() * 31);
    }

    public final String toString() {
        return "OverlayViewInfo(view=" + this.f24047a + ", location=" + Arrays.toString(this.b) + ")";
    }
}
