package Ob;

import A.W;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6180a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f6181c;
    public final String d;
    public final String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f6182f;

    public a(String str, String str2, String str3, String str4, String str5, String str6) {
        this.f6180a = str;
        this.b = str2;
        this.f6181c = str3;
        this.d = str4;
        this.e = str5;
        this.f6182f = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return l.a(this.f6180a, aVar.f6180a) && l.a(this.b, aVar.b) && l.a(this.f6181c, aVar.f6181c) && l.a(this.d, aVar.d) && l.a(this.e, aVar.e) && l.a(this.f6182f, aVar.f6182f);
    }

    public final int hashCode() {
        int iHashCode = this.f6180a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f6181c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f6182f;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("KeyVlog2ClickBean(operation=");
        sb2.append(this.f6180a);
        sb2.append(", templateName=");
        sb2.append(this.b);
        sb2.append(", templateNumber=");
        sb2.append(this.f6181c);
        sb2.append(", demoSize=");
        sb2.append(this.d);
        sb2.append(", demoSite=");
        sb2.append(this.e);
        sb2.append(", exitSave=");
        return W.h(sb2, this.f6182f, ")");
    }
}
