package A3;

import S3.g;
import V3.InterfaceC1072h;
import android.annotation.SuppressLint;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.LogU;
import java.util.Stack;

/* JADX INFO: renamed from: A3.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0664b implements InterfaceC1072h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Stack<V3.Y> f643a;

    @JacocoForceIgnore
    public static void n(Stack stack, int i10) {
        if (stack == null || stack.isEmpty()) {
            return;
        }
        for (Object obj : stack.toArray()) {
            if (obj instanceof V3.Y) {
                V3.Y y10 = (V3.Y) obj;
                if (y10.canProvide()) {
                    y10.onBackEvent(i10);
                }
            }
        }
    }

    @Override // V3.InterfaceC1072h
    public final void H1() {
        n(this.f643a, 8);
    }

    @Override // V3.InterfaceC1072h
    public final <P extends V3.Y> void U5(P p10) {
        this.f643a.add(p10);
    }

    @Override // V3.InterfaceC1072h
    public final void Ua() {
        n(this.f643a, 3);
    }

    @Override // V3.InterfaceC1072h
    public final boolean handleBackStackFromTapDown(int i10, int i11) {
        return m(2);
    }

    @JacocoForceIgnore
    @SuppressLint({"ClassSimpleName"})
    public final boolean m(int i10) {
        Stack<V3.Y> stack = this.f643a;
        if (stack.isEmpty()) {
            return false;
        }
        for (Object obj : stack.toArray()) {
            if (obj instanceof V3.Y) {
                V3.Y y10 = (V3.Y) obj;
                if (y10.canProvide() && y10.onBackEvent(i10)) {
                    StringBuilder sbG = Mf.f.g(i10, "consume global backEvent ", " | ");
                    sbG.append(y10.getClass().getSimpleName());
                    LogU.i("BackStack", sbG.toString());
                    return true;
                }
            }
        }
        return false;
    }

    @Override // S3.a
    public final void registerProtocol() {
        g.a.f8386a.a(InterfaceC1072h.class, this);
    }

    @Override // V3.InterfaceC1072h
    public final boolean s1() {
        return m(1);
    }

    @Override // S3.a
    public final void unRegisterProtocol() {
        this.f643a.clear();
        g.a.f8386a.b(InterfaceC1072h.class, this);
    }

    @Override // V3.InterfaceC1072h
    public final <P extends V3.Y> void v3(P p10) {
        this.f643a.remove(p10);
    }
}
