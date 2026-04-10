package e0;

import V3.InterfaceC1064d;
import e0.p;
import java.util.ArrayList;
import java.util.function.Function;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21551a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.fragment.modeselector.FragmentModeSelector.p1():boolean, com.android.camera.module.Camera2Module.ignoreCameraKeyEvent():boolean, com.android.camera.module.Camera2Module.performKeyClicked(int, java.lang.String, android.view.KeyEvent, boolean):void, o3.v.a(h2.m, java.util.HashMap):void] */
    public /* synthetic */ o(int i10) {
        this.f21551a = i10;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f21551a) {
            case 0:
                return ((p.a) obj).b;
            case 1:
                return ((T3.a) obj).r1(18);
            case 2:
                return Boolean.valueOf(((InterfaceC1064d) obj).Ub());
            case 3:
                return new ArrayList();
            default:
                return Boolean.valueOf(((a4.d) obj).isInteractive());
        }
    }
}
