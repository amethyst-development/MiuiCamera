package p3;

import A.C0644w3;
import L0.C0921m;
import V3.InterfaceC1059a0;
import android.util.SparseArray;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.top.S0;
import java.util.Optional;
import java.util.Set;
import o3.C3081d;

/* JADX INFO: loaded from: classes2.dex */
public final class t extends g {
    @Override // p3.g
    public final void d(FragmentActivity activity, Fragment fragment, InterfaceC1059a0 container, FragmentTransaction fragmentTransaction) {
        Set<Integer> set;
        kotlin.jvm.internal.l.f(activity, "activity");
        kotlin.jvm.internal.l.f(container, "container");
        kotlin.jvm.internal.l.f(fragmentTransaction, "fragmentTransaction");
        C3081d c3081d = this.f27427a;
        int i10 = c3081d.f27064c;
        int i11 = c3081d.d;
        SparseArray<Set<Integer>> sparseArray = this.e;
        if (sparseArray != null && i11 != 1 && i11 != 2 && (set = sparseArray.get(i10)) != null) {
            set.remove(Integer.valueOf(i11));
            if (!set.isEmpty()) {
                Log.d("HideContainer", "skip show container, caz this hided by " + set, new Object[0]);
                return;
            }
            Log.d("HideContainer", C0644w3.i("show container, by ", i11), new Object[0]);
        }
        Fragment fragmentB = b(activity.getSupportFragmentManager(), i10);
        Optional<T.c> optionalFindFirst = a(c3081d.b).stream().filter(new C0921m(new S0(i10, 1), 4)).findFirst();
        if (fragmentB == null || !optionalFindFirst.isPresent()) {
            return;
        }
        fragmentTransaction.show(fragmentB);
        optionalFindFirst.get().b = true;
    }
}
