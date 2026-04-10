package ec;

import java.util.Objects;

/* JADX INFO: renamed from: ec.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C2266a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21655a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f21656c;
    public final String d;
    public final boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f21657f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f21658g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f21659h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f21660i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f21661j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final e f21662k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C2266a(int i10, int i11, int i12, String str, boolean z4, boolean z7, boolean z10, int i13, e eVar) {
        this.f21655a = i10;
        this.b = i11;
        this.f21656c = i12;
        this.d = str;
        this.e = z4;
        this.f21657f = z7;
        this.f21658g = z10;
        this.f21659h = true;
        this.f21660i = i13;
        this.f21661j = 0;
        this.f21662k = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2266a.class != obj.getClass()) {
            return false;
        }
        C2266a c2266a = (C2266a) obj;
        return this.f21655a == c2266a.f21655a && this.b == c2266a.b && this.f21656c == c2266a.f21656c && this.e == c2266a.e && this.f21657f == c2266a.f21657f && this.f21658g == c2266a.f21658g && this.d.equals(c2266a.d) && this.f21659h == c2266a.f21659h && this.f21660i == c2266a.f21660i && this.f21661j == c2266a.f21661j && this.f21662k == c2266a.f21662k;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f21655a), Integer.valueOf(this.b), Integer.valueOf(this.f21656c), this.d, Boolean.valueOf(this.e), Boolean.valueOf(this.f21657f), Boolean.valueOf(this.f21658g), Boolean.valueOf(this.f21659h), Integer.valueOf(this.f21660i), Integer.valueOf(this.f21661j), this.f21662k);
    }

    public C2266a(int i10, int i11, int i12, e eVar, String str, boolean z4, boolean z7, boolean z10) {
        this.f21655a = i10;
        this.b = i11;
        this.f21656c = i12;
        this.d = str;
        this.e = z4;
        this.f21657f = z7;
        this.f21658g = z10;
        this.f21659h = false;
        this.f21660i = 0;
        this.f21661j = 0;
        this.f21662k = eVar;
    }

    public C2266a(int i10, int i11) {
        this.f21661j = i10;
        this.f21655a = 0;
        this.b = 0;
        this.f21656c = i11;
        this.d = "";
        this.e = false;
        this.f21657f = false;
        this.f21658g = false;
        this.f21659h = false;
        this.f21660i = 0;
        this.f21662k = null;
    }
}
