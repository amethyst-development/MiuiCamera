package p3;

import V3.InterfaceC1059a0;
import android.util.SparseArray;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import o3.C3081d;
import o3.C3083f;

/* JADX INFO: loaded from: classes2.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3081d f27427a;
    public final SparseArray<List<T.c>> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f27428c;
    public SparseArray<Set<Integer>> d;
    public SparseArray<Set<Integer>> e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f27429f;

    public g(C3081d c3081d, C3083f c3083f) {
        this.f27427a = c3081d;
        this.b = c3083f.f27070c;
        this.f27428c = c3083f.b;
    }

    public final List<T.c> a(int i10) {
        SparseArray<List<T.c>> sparseArray = this.b;
        List<T.c> list = sparseArray.get(i10);
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        sparseArray.put(i10, arrayList);
        return arrayList;
    }

    public final Fragment b(FragmentManager fragmentManager, int i10) {
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag(String.valueOf(i10));
        if (fragmentFindFragmentByTag != null) {
            return fragmentFindFragmentByTag;
        }
        WeakReference weakReference = (WeakReference) this.f27428c.get(Integer.valueOf(i10));
        return weakReference != null ? (Fragment) weakReference.get() : fragmentFindFragmentByTag;
    }

    public boolean c() {
        return this instanceof p;
    }

    public abstract void d(FragmentActivity fragmentActivity, Fragment fragment, InterfaceC1059a0 interfaceC1059a0, FragmentTransaction fragmentTransaction);

    public final String toString() {
        return "Opt{o=" + this.f27427a + '}';
    }
}
