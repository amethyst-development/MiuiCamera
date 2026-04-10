package p3;

import A.C0606p;
import A.C0644w3;
import A3.C0677e0;
import A3.D0;
import L0.W;
import V3.InterfaceC1059a0;
import V3.InterfaceC1061b0;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.SparseArray;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.android.camera.log.Log;
import com.android.camera.ui.y0;
import h2.C2674a;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import o3.C3081d;

/* JADX INFO: loaded from: classes2.dex */
public final class s extends g {

    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicBoolean f27437a = new AtomicBoolean(false);
        public final /* synthetic */ List b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ FragmentActivity f27438c;
        public final /* synthetic */ int d;

        public a(List list, FragmentActivity fragmentActivity, int i10) {
            this.b = list;
            this.f27438c = fragmentActivity;
            this.d = i10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            this.f27437a.set(true);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            this.b.stream().map(new y0(1, this, this.f27438c)).filter(new W(3)).forEach(new C0677e0(this, this.d, 4));
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            this.f27437a.set(false);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r9v7, resolved type: androidx.fragment.app.Fragment */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p3.g
    public final void d(final FragmentActivity fragmentActivity, Fragment fragment, InterfaceC1059a0 interfaceC1059a0, FragmentTransaction fragmentTransaction) {
        Fragment fragmentB;
        Set<Integer> set;
        C3081d c3081d = this.f27427a;
        int i10 = c3081d.b;
        int i11 = c3081d.f27064c;
        int i12 = c3081d.d;
        SparseArray<Set<Integer>> sparseArray = this.d;
        if (sparseArray != null && i12 != 1 && i12 != 2 && (set = sparseArray.get(i10)) != null) {
            set.remove(Integer.valueOf(i12));
            if (!set.isEmpty()) {
                Log.d("ShowContainer", "skip show container, caz this hided by " + set, new Object[0]);
                return;
            }
            Log.d("ShowContainer", C0644w3.i("show container, by ", i12), new Object[0]);
        }
        View viewFindViewById = fragmentActivity.findViewById(((C2674a) interfaceC1059a0).a(i10));
        viewFindViewById.animate().cancel();
        o3.k kVar = c3081d.f27065f;
        List<T.c> listA = a(i10);
        if (kVar != null) {
            kVar.f27079h = new a(listA, fragmentActivity, i10);
            kVar.a(viewFindViewById);
        } else {
            viewFindViewById.setVisibility(0);
        }
        if (i11 != 0 && (fragmentB = b(fragmentActivity.getSupportFragmentManager(), i11)) != 0) {
            if (fragmentB instanceof InterfaceC1061b0) {
                ((InterfaceC1061b0) fragmentB).pendingShow();
            }
            fragmentTransaction.show(fragmentB);
        }
        listA.stream().map(new Function() { // from class: p3.r
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                s sVar = this.f27436a;
                sVar.getClass();
                return sVar.b(fragmentActivity.getSupportFragmentManager(), ((T.c) obj).f8495a);
            }
        }).filter(new C0606p(5)).forEach(new D0(i10, 4));
    }
}
