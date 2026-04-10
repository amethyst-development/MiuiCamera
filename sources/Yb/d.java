package Yb;

import Xb.r;
import android.animation.Animator;
import kotlin.jvm.internal.InterfaceC2860h;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d implements r, InterfaceC2860h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f10301a = new d();

    @Override // Xb.r
    public final void apply(Object obj) {
        ((Animator) obj).cancel();
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof r) && (obj instanceof InterfaceC2860h)) {
            return l.a(getFunctionDelegate(), ((InterfaceC2860h) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.InterfaceC2860h
    public final We.a<?> getFunctionDelegate() {
        return new k(1, Animator.class, "cancel", "cancel()V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
