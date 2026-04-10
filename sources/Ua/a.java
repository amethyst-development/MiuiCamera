package Ua;

import A.W;
import A3.H2;
import ba.h;
import java.util.Arrays;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f8782a;
    public final float[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f8783c;
    public final String d;

    public a(h previewImage, float[] docPoints, String docEffect, String str) {
        l.f(previewImage, "previewImage");
        l.f(docPoints, "docPoints");
        l.f(docEffect, "docEffect");
        this.f8782a = previewImage;
        this.b = docPoints;
        this.f8783c = docEffect;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return l.a(this.f8782a, aVar.f8782a) && l.a(this.b, aVar.b) && l.a(this.f8783c, aVar.f8783c) && l.a(this.d, aVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + H2.b((Arrays.hashCode(this.b) + (this.f8782a.hashCode() * 31)) * 31, 31, this.f8783c);
    }

    public final String toString() {
        String string = Arrays.toString(this.b);
        StringBuilder sb2 = new StringBuilder("DocShotData(previewImage=");
        sb2.append(this.f8782a);
        sb2.append(", docPoints=");
        sb2.append(string);
        sb2.append(", docEffect=");
        sb2.append(this.f8783c);
        sb2.append(", privacyWatermark=");
        return W.h(sb2, this.d, ")");
    }
}
