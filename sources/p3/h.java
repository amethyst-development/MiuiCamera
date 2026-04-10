package p3;

import V3.InterfaceC1059a0;
import V3.InterfaceC1061b0;
import android.util.SparseArray;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends g {
    /* JADX DEBUG: Multi-variable search result rejected for r0v4, resolved type: androidx.fragment.app.Fragment */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p3.g
    public final void d(FragmentActivity fragmentActivity, Fragment fragment, InterfaceC1059a0 interfaceC1059a0, FragmentTransaction fragmentTransaction) {
        int i10 = this.f27427a.b;
        Iterator<T.c> it = a(i10).iterator();
        while (it.hasNext()) {
            Fragment fragmentB = b(fragmentActivity.getSupportFragmentManager(), it.next().f8495a);
            if (fragmentB != 0) {
                if (fragmentB instanceof InterfaceC1061b0) {
                    ((InterfaceC1061b0) fragmentB).pendingGone(false);
                }
                fragmentTransaction.remove(fragmentB);
            }
        }
        SparseArray<Set<Integer>> sparseArray = this.d;
        if (sparseArray != null) {
            sparseArray.remove(i10);
        }
        a(i10).clear();
    }
}
