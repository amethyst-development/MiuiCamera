package r;

import A3.H2;
import androidx.annotation.RestrictTo;
import java.util.ArrayList;

/* JADX INFO: renamed from: r.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class C3202d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f27789a;
    public final char b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f27790c;
    public final String d;
    public final String e;

    public C3202d(ArrayList arrayList, char c6, double d, String str, String str2) {
        this.f27789a = arrayList;
        this.b = c6;
        this.f27790c = d;
        this.d = str;
        this.e = str2;
    }

    public static int a(char c6, String str, String str2) {
        return str2.hashCode() + H2.b(c6 * 31, 31, str);
    }

    public final int hashCode() {
        return a(this.b, this.e, this.d);
    }
}
