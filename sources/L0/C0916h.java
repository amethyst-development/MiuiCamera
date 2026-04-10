package L0;

import java.util.function.Predicate;

/* JADX INFO: renamed from: L0.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0916h implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4601a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [L0.X.b(f6.g, android.util.Size):boolean, U1.n.updateLayout():void, com.android.camera2.compat.theme.custom.mm.top.v.accept(java.lang.Object):void, com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase.lambda$addViewForGestureRecognize$28(android.view.MotionEvent, L0.X):java.lang.Boolean] */
    public /* synthetic */ C0916h(int i10) {
        this.f4601a = i10;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f4601a) {
            case 0:
                return ((InterfaceC0915g) obj).h();
            case 1:
                return ((Y) obj).a() == M0.g.MAIN_SOURCE;
            case 2:
                return M0.f.f().f5072a.stream().noneMatch(new f0((InterfaceC0915g) obj, 0));
            default:
                a4.d dVar = (a4.d) obj;
                return dVar.Vh() && !dVar.Kc();
        }
    }
}
