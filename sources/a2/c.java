package a2;

import A3.C0684g;
import V3.InterfaceC1098u0;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.android.camera.fragment.dual.FragmentDualMenu;
import com.android.camera.log.Log;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;
import java.util.Optional;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f10667a;
    public final /* synthetic */ FragmentDualMenu b;

    public c(FragmentDualMenu fragmentDualMenu, float f10) {
        this.b = fragmentDualMenu;
        this.f10667a = f10;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        super.onAnimationCancel(animator);
        this.b.e.removeAllListeners();
        com.android.camera.data.data.j.E0(0.0f);
        a4.c.impl().ifPresent(new A.r(21));
        a4.c.impl().ifPresent(new V1.x(1));
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        this.b.e.removeAllListeners();
        com.android.camera.data.data.j.E0(0.0f);
        a4.c.impl().ifPresent(new A.r(21));
        InterfaceC1098u0 interfaceC1098u0A = InterfaceC1098u0.a();
        if (interfaceC1098u0A != null) {
            interfaceC1098u0A.I1(this.f10667a, 4);
        }
        a4.c.impl().ifPresent(new C0684g(29));
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        Log.d(((BaseFragmentV2) this.b).TAG, "Start Zoom Process Animator", new Object[0]);
        Optional<a4.c> optionalImpl = a4.c.impl();
        final float f10 = this.f10667a;
        optionalImpl.ifPresent(new Consumer() { // from class: a2.b
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                a4.c cVar = (a4.c) obj;
                com.android.camera.data.data.j.E0(cVar.Ue(f10));
                cVar.M();
            }
        });
        InterfaceC1098u0 interfaceC1098u0A = InterfaceC1098u0.a();
        if (interfaceC1098u0A != null) {
            interfaceC1098u0A.D(f10);
        }
    }
}
