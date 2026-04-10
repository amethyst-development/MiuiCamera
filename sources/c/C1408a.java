package c;

import android.os.HidlSupport;
import java.util.Objects;

/* JADX INFO: renamed from: c.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1408a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11600a = 0;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && obj.getClass() == C1408a.class && this.f11600a == ((C1408a) obj).f11600a;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.f11600a))), Integer.valueOf(HidlSupport.deepHashCode(0L)), Integer.valueOf(HidlSupport.deepHashCode(0)));
    }

    public final String toString() {
        return "{.pid = " + this.f11600a + ", .ptr = 0, .arch = UNKNOWN}";
    }
}
