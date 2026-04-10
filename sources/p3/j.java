package p3;

import A.C0565g3;
import A.O0;
import L0.P;
import V3.InterfaceC1059a0;
import V3.InterfaceC1061b0;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.SparseArray;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import h2.C2674a;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import java.util.stream.Stream;
import o3.C3081d;
import p3.j;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends g {

    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicBoolean f27431a = new AtomicBoolean(false);
        public final /* synthetic */ List b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ FragmentActivity f27432c;
        public final /* synthetic */ int d;

        public a(List list, FragmentActivity fragmentActivity, int i10) {
            this.b = list;
            this.f27432c = fragmentActivity;
            this.d = i10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            this.f27431a.set(true);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            Stream stream = this.b.stream();
            final FragmentActivity fragmentActivity = this.f27432c;
            stream.map(new Function() { // from class: p3.i
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    j.a aVar = this.f27430a;
                    aVar.getClass();
                    return j.this.b(fragmentActivity.getSupportFragmentManager(), ((T.c) obj).f8495a);
                }
            }).filter(new C0565g3(7)).forEach(new d2.f(this, this.d, 3));
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            this.f27431a.set(false);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r8v0, resolved type: androidx.fragment.app.Fragment */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p3.g
    public final void d(FragmentActivity fragmentActivity, Fragment fragment, InterfaceC1059a0 interfaceC1059a0, FragmentTransaction fragmentTransaction) {
        Fragment fragmentB;
        C3081d c3081d = this.f27427a;
        int i10 = c3081d.b;
        int i11 = c3081d.f27064c;
        View viewFindViewById = fragmentActivity.findViewById(((C2674a) interfaceC1059a0).a(i10));
        List<T.c> listA = a(i10);
        if (viewFindViewById != null) {
            viewFindViewById.animate().cancel();
            o3.k kVar = c3081d.f27065f;
            if (kVar != null) {
                kVar.f27079h = new a(listA, fragmentActivity, i10);
                kVar.a(viewFindViewById);
            } else {
                viewFindViewById.setVisibility(4);
            }
            int i12 = c3081d.d;
            SparseArray<Set<Integer>> sparseArray = this.d;
            if (sparseArray != null && i12 != 1 && i12 != 2) {
                Set<Integer> hashSet = sparseArray.get(i10);
                if (hashSet == null) {
                    hashSet = new HashSet<>();
                    this.d.put(i10, hashSet);
                }
                hashSet.add(Integer.valueOf(i12));
            }
            if (i11 != 0 && (fragmentB = b(fragmentActivity.getSupportFragmentManager(), i11)) != null) {
                if (fragment instanceof InterfaceC1061b0) {
                    ((InterfaceC1061b0) fragment).pendingGone(true);
                }
                fragmentTransaction.hide(fragmentB);
            }
        }
        listA.stream().map(new S0.h(1, this, fragmentActivity)).filter(new P(4)).forEach(new O0(i10, 2));
    }
}
