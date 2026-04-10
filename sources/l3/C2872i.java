package l3;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import java.util.Objects;

/* JADX INFO: renamed from: l3.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2872i extends ValueAnimator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Rect f23429a;
    public Rect b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2872i.class != obj.getClass()) {
            return false;
        }
        C2872i c2872i = (C2872i) obj;
        if (Objects.equals(this.f23429a, c2872i.f23429a)) {
            return Objects.equals(this.b, c2872i.b);
        }
        return false;
    }

    public final int hashCode() {
        Rect rect = this.f23429a;
        int iHashCode = (rect != null ? rect.hashCode() : 0) * 31;
        Rect rect2 = this.b;
        return iHashCode + (rect2 != null ? rect2.hashCode() : 0);
    }
}
