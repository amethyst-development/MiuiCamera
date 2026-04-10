package zd;

import K2.j;
import java.util.ArrayList;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30773a;
    public final double b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final JSONObject f30774c;
    public boolean d;
    public final ArrayList<String> e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList<String> f30775f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList<String> f30776g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList<String> f30777h;

    public g() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public g(String str, double d, JSONObject jSONObject) {
        ArrayList<String> arrayList = new ArrayList<>();
        ArrayList<String> arrayList2 = new ArrayList<>();
        ArrayList<String> arrayList3 = new ArrayList<>();
        ArrayList<String> arrayList4 = new ArrayList<>();
        this.f30773a = str;
        this.b = d;
        this.f30774c = jSONObject;
        this.d = false;
        this.e = arrayList;
        this.f30775f = arrayList2;
        this.f30776g = arrayList3;
        this.f30777h = arrayList4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return l.a(this.f30773a, gVar.f30773a) && Double.compare(this.b, gVar.b) == 0 && l.a(this.f30774c, gVar.f30774c) && this.d == gVar.d && l.a(this.e, gVar.e) && l.a(this.f30775f, gVar.f30775f) && l.a(this.f30776g, gVar.f30776g) && l.a(this.f30777h, gVar.f30777h);
    }

    public final int hashCode() {
        String str = this.f30773a;
        return this.f30777h.hashCode() + ((this.f30776g.hashCode() + ((this.f30775f.hashCode() + ((this.e.hashCode() + j.e((this.f30774c.hashCode() + ((Double.hashCode(this.b) + ((str == null ? 0 : str.hashCode()) * 31)) * 31)) * 31, 31, this.d)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "SubCategoryParams(placeholderPath=" + this.f30773a + ", ratio=" + this.b + ", subCategoryObj=" + this.f30774c + ", hasNoneItemBean=" + this.d + ", iconExclude=" + this.e + ", itemAssociate=" + this.f30775f + ", itemExclude=" + this.f30776g + ", colorAssociate=" + this.f30777h + ")";
    }
}
