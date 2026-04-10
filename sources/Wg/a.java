package Wg;

import Xe.x;
import kotlin.jvm.internal.H;
import kotlin.jvm.internal.l;
import sf.InterfaceC3332d;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f9932a;
    public final x b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x f9933c;

    public a() {
        x xVar = x.f10169a;
        this.f9932a = xVar;
        this.b = xVar;
        this.f9933c = xVar;
    }

    @Override // Wg.b
    public final <T> Pg.a v(InterfaceC3332d<? super T> baseClass, T value) {
        l.f(baseClass, "baseClass");
        l.f(value, "value");
        if (!baseClass.d(value)) {
            return null;
        }
        this.b.getClass();
        this.f9933c.getClass();
        H.e(1, null);
        return null;
    }
}
