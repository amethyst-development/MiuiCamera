package zd;

import A3.H2;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30765a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final JSONObject f30766c;

    public d(JSONObject jSONObject, String str, String str2) {
        this.f30765a = str;
        this.b = str2;
        this.f30766c = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return l.a(this.f30765a, dVar.f30765a) && l.a(this.b, dVar.b) && l.a(this.f30766c, dVar.f30766c);
    }

    public final int hashCode() {
        return this.f30766c.hashCode() + H2.b(this.f30765a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "MinorCategoryBean(key=" + this.f30765a + ", name=" + this.b + ", minorCategoryObj=" + this.f30766c + ")";
    }
}
