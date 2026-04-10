package a7;

import java.lang.reflect.Array;

/* JADX INFO: renamed from: a7.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1165a extends m {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f10708l = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final J6.i f10709j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f10710k;

    public C1165a(J6.i iVar, n nVar, Object obj, Object obj2, Object obj3, boolean z4) {
        super(obj.getClass(), nVar, null, null, iVar.b, obj2, obj3, z4);
        this.f10709j = iVar;
        this.f10710k = obj;
    }

    @Override // J6.i
    public final J6.i E(Class<?> cls, n nVar, J6.i iVar, J6.i[] iVarArr) {
        return null;
    }

    @Override // J6.i
    public final J6.i F(J6.i iVar) {
        return new C1165a(iVar, this.f10738h, Array.newInstance(iVar.f3983a, 0), this.f3984c, this.d, this.e);
    }

    @Override // J6.i
    public final J6.i G(Object obj) {
        J6.i iVar = this.f10709j;
        if (obj == iVar.d) {
            return this;
        }
        return new C1165a(iVar.K(obj), this.f10738h, this.f10710k, this.f3984c, this.d, this.e);
    }

    @Override // J6.i
    /* JADX INFO: renamed from: H */
    public final J6.i Q(J6.j jVar) {
        J6.i iVar = this.f10709j;
        if (jVar == iVar.f3984c) {
            return this;
        }
        return new C1165a(iVar.L(jVar), this.f10738h, this.f10710k, this.f3984c, this.d, this.e);
    }

    @Override // J6.i
    /* JADX INFO: renamed from: J */
    public final J6.i R() {
        if (this.e) {
            return this;
        }
        return new C1165a(this.f10709j.R(), this.f10738h, this.f10710k, this.f3984c, this.d, true);
    }

    @Override // J6.i
    public final J6.i K(Object obj) {
        if (obj == this.d) {
            return this;
        }
        return new C1165a(this.f10709j, this.f10738h, this.f10710k, this.f3984c, obj, this.e);
    }

    @Override // J6.i
    public final J6.i L(Object obj) {
        if (obj == this.f3984c) {
            return this;
        }
        return new C1165a(this.f10709j, this.f10738h, this.f10710k, obj, this.d, this.e);
    }

    @Override // J6.i
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass() == C1165a.class) {
            return this.f10709j.equals(((C1165a) obj).f10709j);
        }
        return false;
    }

    @Override // J6.i
    public final J6.i k() {
        return this.f10709j;
    }

    @Override // J6.i
    public final StringBuilder l(StringBuilder sb2) {
        sb2.append('[');
        return this.f10709j.l(sb2);
    }

    @Override // J6.i
    public final StringBuilder m(StringBuilder sb2) {
        sb2.append('[');
        return this.f10709j.m(sb2);
    }

    @Override // J6.i
    public final boolean s() {
        return this.f10709j.s();
    }

    @Override // J6.i
    public final boolean t() {
        return super.t() || this.f10709j.t();
    }

    @Override // J6.i
    public final String toString() {
        return "[array type, component type: " + this.f10709j + "]";
    }

    @Override // J6.i
    public final boolean v() {
        return false;
    }

    @Override // J6.i
    public final boolean x() {
        return true;
    }

    @Override // J6.i
    public final boolean y() {
        return true;
    }
}
