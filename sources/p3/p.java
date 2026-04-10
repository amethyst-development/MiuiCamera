package p3;

import V3.InterfaceC1059a0;
import V3.InterfaceC1061b0;
import android.util.SparseArray;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import h2.C2674a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import o3.C3081d;

/* JADX INFO: loaded from: classes2.dex */
public final class p extends g {
    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: androidx.fragment.app.Fragment */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p3.g
    public final void d(FragmentActivity fragmentActivity, Fragment fragment, InterfaceC1059a0 interfaceC1059a0, FragmentTransaction fragmentTransaction) {
        C3081d c3081d = this.f27427a;
        int i10 = c3081d.b;
        int i11 = c3081d.f27064c;
        fragmentTransaction.replace(((C2674a) interfaceC1059a0).a(i10), fragment, fragment instanceof InterfaceC1061b0 ? ((InterfaceC1061b0) fragment).getFragmentTag() : fragment.getTag());
        this.f27428c.put(Integer.valueOf(i11), new WeakReference(fragment));
        fragmentTransaction.runOnCommit(new f(this, i11));
        SparseArray<List<T.c>> sparseArray = this.b;
        List<T.c> list = sparseArray.get(i10);
        if (list != null) {
            list.clear();
            list.add(new T.c(i11));
        } else {
            ArrayList arrayList = new ArrayList();
            sparseArray.put(i10, arrayList);
            arrayList.add(new T.c(i11));
        }
    }
}
