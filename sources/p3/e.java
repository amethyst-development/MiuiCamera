package p3;

import L0.D;
import V3.InterfaceC1059a0;
import V3.InterfaceC1061b0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.android.camera.log.Log;
import h2.C2674a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import o3.C3081d;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends g {
    @Override // p3.g
    public final boolean c() {
        C3081d c3081d = this.f27427a;
        int i10 = c3081d.e;
        if (i10 < 0) {
            return true;
        }
        int i11 = c3081d.b;
        final int i12 = c3081d.f27064c;
        List<T.c> listA = a(i11);
        return !listA.isEmpty() && i10 <= listA.size() && listA.stream().noneMatch(new Predicate() { // from class: p3.b
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((T.c) obj).f8495a == i12;
            }
        });
    }

    /* JADX DEBUG: Multi-variable search result rejected for r12v0, resolved type: androidx.fragment.app.Fragment */
    /* JADX DEBUG: Multi-variable search result rejected for r1v3, resolved type: androidx.fragment.app.Fragment */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p3.g
    public final void d(FragmentActivity fragmentActivity, Fragment fragment, InterfaceC1059a0 interfaceC1059a0, FragmentTransaction fragmentTransaction) {
        if (c()) {
            C3081d c3081d = this.f27427a;
            int i10 = c3081d.e;
            List<T.c> listA = a(c3081d.b);
            int size = listA.size();
            int i11 = c3081d.b;
            final int i12 = c3081d.f27064c;
            if (listA.stream().filter(new Predicate() { // from class: p3.c
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return Integer.valueOf(((T.c) obj).f8495a).equals(Integer.valueOf(i12));
                }
            }).toList().isEmpty()) {
                Integer numValueOf = Integer.valueOf(i12);
                HashMap map = this.f27428c;
                if (!map.containsKey(numValueOf)) {
                    ArrayList<Fragment> arrayList = new ArrayList();
                    if (i10 < 0 || i10 >= size - 1) {
                        arrayList.add(fragment);
                    } else {
                        List<Fragment> fragments = fragmentActivity.getSupportFragmentManager().getFragments();
                        arrayList.addAll(fragments);
                        arrayList.add(i10, fragment);
                        Iterator<Fragment> it = fragments.iterator();
                        while (it.hasNext()) {
                            fragmentTransaction.remove(it.next());
                        }
                    }
                    for (Fragment fragment2 : arrayList) {
                        if (fragment2 != 0) {
                            String fragmentTag = fragment2 instanceof InterfaceC1061b0 ? ((InterfaceC1061b0) fragment2).getFragmentTag() : fragment2.getTag();
                            fragmentTransaction.add(((C2674a) interfaceC1059a0).a(i11), fragment2, fragmentTag);
                            if (listA.stream().anyMatch(new D(fragmentTag, 2))) {
                                fragmentTransaction.hide(fragment2);
                            }
                        }
                    }
                    if (fragment instanceof InterfaceC1061b0) {
                        ((InterfaceC1061b0) fragment).pendingShow();
                    }
                    map.put(Integer.valueOf(i12), new WeakReference(fragment));
                    fragmentTransaction.runOnCommit(new f(this, i12));
                    int i13 = c3081d.e;
                    List<T.c> listA2 = a(i11);
                    listA2.removeIf(new Predicate() { // from class: p3.d
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj) {
                            return ((T.c) obj).f8495a == i12;
                        }
                    });
                    if (i13 < 0 || i13 >= listA2.size()) {
                        listA2.add(new T.c(i12));
                        return;
                    } else {
                        listA2.add(i13, new T.c(i12));
                        return;
                    }
                }
            }
            Log.d("AddOperation", "add process duplicate ", new Object[0]);
        }
    }
}
