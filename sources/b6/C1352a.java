package b6;

import java.util.Objects;

/* JADX INFO: renamed from: b6.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1352a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f11351a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f11352c;
    public final boolean d;
    public final String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f11353f;

    public C1352a(String str, float f10, boolean z4, boolean z7, String str2, String str3) {
        this.f11351a = str;
        this.b = f10;
        this.f11352c = z4;
        this.d = z7;
        this.e = str2;
        this.f11353f = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1352a.class != obj.getClass()) {
            return false;
        }
        C1352a c1352a = (C1352a) obj;
        return c1352a.f11351a.equals(this.f11351a) && Math.abs(c1352a.b - this.b) < 1.0E-6f && c1352a.f11352c == this.f11352c && c1352a.d == this.d && c1352a.e.equals(this.e) && c1352a.f11353f.equals(this.f11353f);
    }

    public final int hashCode() {
        return Objects.hash(this.f11351a, Float.valueOf(this.b), Boolean.valueOf(this.f11352c), Boolean.valueOf(this.d), this.e, this.f11353f);
    }
}
