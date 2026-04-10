package f0;

import android.graphics.Rect;
import androidx.annotation.NonNull;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes.dex */
public final class v0 implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21978a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f21979c;
    public boolean d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f21980f;

    public static v0 b(int i10) {
        v0 v0Var = new v0();
        v0Var.f21978a = i10;
        v0Var.f21980f = C3290b.b();
        return v0Var;
    }

    /* JADX DEBUG: Method merged with bridge method: clone()Ljava/lang/Object; */
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final v0 clone() {
        v0 v0Var = new v0();
        v0Var.f21978a = this.f21978a;
        v0Var.b = this.b;
        v0Var.f21979c = this.f21979c;
        v0Var.d = this.d;
        v0Var.e = this.e;
        return v0Var;
    }

    public final Rect d() {
        int i10 = this.f21978a;
        return (i10 == 189 || i10 == 212 || i10 == 213) ? C3290b.q(this.e, false) : C3290b.p(this.e);
    }

    public final boolean e() {
        if (C3290b.f()) {
            int i10 = this.e;
            return i10 == 4 || i10 == 0;
        }
        if (C3290b.b()) {
            if (C3290b.e()) {
                boolean z4 = C3593b.f29847h;
                C3593b.C0436b.f29857a.getClass();
                if (C3594c.f29859c) {
                    return this.e == 4 && !C3294f.f28108n && C3294f.z();
                }
            }
            return this.e == 5 && C3294f.f28108n;
        }
        if (C3290b.P()) {
            return true;
        }
        if (!C3290b.Y()) {
            return this.e == 4;
        }
        int i11 = this.e;
        return i11 == 0 || i11 == 1;
    }

    public final boolean g() {
        if (!C3290b.b()) {
            return this.e == 3;
        }
        if (C3290b.e()) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3594c.f29859c) {
                return this.e != 4 || C3294f.f28108n;
            }
        }
        return !C3290b.d() || d().top == 0;
    }
}
