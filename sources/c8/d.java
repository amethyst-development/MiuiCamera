package c8;

import A3.H2;
import androidx.annotation.RestrictTo;
import e8.InterfaceC2262a;
import java.util.Locale;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC2262a f11728a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f11729c;
    public final String d;
    public final Locale e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e f11730f;

    public d(InterfaceC2262a interfaceC2262a, String jsonUrl, String stringIdentifier, String placeholder, Locale locale, e eVar) {
        l.f(jsonUrl, "jsonUrl");
        l.f(stringIdentifier, "stringIdentifier");
        l.f(placeholder, "placeholder");
        l.f(locale, "locale");
        this.f11728a = interfaceC2262a;
        this.b = jsonUrl;
        this.f11729c = stringIdentifier;
        this.d = placeholder;
        this.e = locale;
        this.f11730f = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            InterfaceC2262a interfaceC2262a = dVar.f11728a;
            String str = dVar.b;
            String str2 = dVar.f11729c;
            String str3 = dVar.d;
            if (l.a(this.f11728a, interfaceC2262a) && l.a(this.b, str) && l.a(this.f11729c, str2) && l.a(this.e, str3)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.e.hashCode() + H2.b(H2.b(this.f11728a.hashCode() * 31, 31, this.b), 31, this.f11729c)) * 31;
    }

    public final String toString() {
        return "Request(target=" + this.f11728a + ", jsonUrl=" + this.b + ", stringIdentifier=" + this.f11729c + ", placeholder=" + this.d + ", locale=" + this.e + ", listener=" + this.f11730f + ')';
    }
}
