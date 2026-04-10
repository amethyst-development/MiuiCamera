package tc;

import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: tc.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3379b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28536a;
    public final String b;

    public C3379b(int i10, String reviewId) {
        l.f(reviewId, "reviewId");
        this.f28536a = i10;
        this.b = reviewId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3379b)) {
            return false;
        }
        C3379b c3379b = (C3379b) obj;
        return this.f28536a == c3379b.f28536a && l.a(this.b, c3379b.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.f28536a) * 31);
    }

    public final String toString() {
        return "AuditResponse(code=" + this.f28536a + ", reviewId=" + this.b + ")";
    }
}
