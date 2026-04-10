package a5;

import H.m;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: a5.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1161a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f10701a;
    public final m b;

    public C1161a(m mVar, m mVar2) {
        this.f10701a = mVar;
        this.b = mVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1161a)) {
            return false;
        }
        C1161a c1161a = (C1161a) obj;
        return l.a(this.f10701a, c1161a.f10701a) && l.a(this.b, c1161a.b);
    }

    public final int hashCode() {
        m mVar = this.f10701a;
        int iHashCode = (mVar == null ? 0 : mVar.hashCode()) * 31;
        m mVar2 = this.b;
        return iHashCode + (mVar2 != null ? mVar2.hashCode() : 0);
    }

    public final String toString() {
        return "MSuperMoonTrackBean(majorItem=" + this.f10701a + ", minorItem=" + this.b + ")";
    }
}
