package ng;

import Bf.U;

/* JADX INFO: renamed from: ng.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3057h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Xf.c f26847a;
    public final Vf.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Xf.a f26848c;
    public final U d;

    public C3057h(Xf.c nameResolver, Vf.b classProto, Xf.a aVar, U sourceElement) {
        kotlin.jvm.internal.l.f(nameResolver, "nameResolver");
        kotlin.jvm.internal.l.f(classProto, "classProto");
        kotlin.jvm.internal.l.f(sourceElement, "sourceElement");
        this.f26847a = nameResolver;
        this.b = classProto;
        this.f26848c = aVar;
        this.d = sourceElement;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3057h)) {
            return false;
        }
        C3057h c3057h = (C3057h) obj;
        return kotlin.jvm.internal.l.a(this.f26847a, c3057h.f26847a) && kotlin.jvm.internal.l.a(this.b, c3057h.b) && kotlin.jvm.internal.l.a(this.f26848c, c3057h.f26848c) && kotlin.jvm.internal.l.a(this.d, c3057h.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.f26848c.hashCode() + ((this.b.hashCode() + (this.f26847a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ClassData(nameResolver=" + this.f26847a + ", classProto=" + this.b + ", metadataVersion=" + this.f26848c + ", sourceElement=" + this.d + ')';
    }
}
