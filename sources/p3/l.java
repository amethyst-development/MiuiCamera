package p3;

import V3.InterfaceC1059a0;
import android.util.SparseArray;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import o3.C3081d;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends g {
    @Override // p3.g
    public final void d(FragmentActivity activity, Fragment fragment, InterfaceC1059a0 container, FragmentTransaction fragmentTransaction) {
        kotlin.jvm.internal.l.f(activity, "activity");
        kotlin.jvm.internal.l.f(container, "container");
        kotlin.jvm.internal.l.f(fragmentTransaction, "fragmentTransaction");
        C3081d c3081d = this.f27427a;
        int i10 = c3081d.f27064c;
        Fragment fragmentB = b(activity.getSupportFragmentManager(), i10);
        Optional<T.c> optionalFindFirst = a(c3081d.b).stream().filter(new U1.f(new k(i10), 4)).findFirst();
        if (fragmentB == null || !optionalFindFirst.isPresent()) {
            return;
        }
        int i11 = c3081d.d;
        SparseArray<Set<Integer>> sparseArray = this.e;
        if (sparseArray != null && i11 != 1 && i11 != 2) {
            Set<Integer> hashSet = sparseArray.get(i10);
            if (hashSet == null) {
                hashSet = new HashSet<>();
                this.e.put(i10, hashSet);
            }
            hashSet.add(Integer.valueOf(i11));
        }
        fragmentTransaction.hide(fragmentB);
        optionalFindFirst.get().b = false;
    }
}
