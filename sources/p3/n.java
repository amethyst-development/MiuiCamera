package p3;

import V3.InterfaceC1059a0;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import f0.r0;
import h2.C2674a;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class n extends g {
    @Override // p3.g
    public final void d(final FragmentActivity fragmentActivity, Fragment fragment, final InterfaceC1059a0 interfaceC1059a0, FragmentTransaction fragmentTransaction) {
        final int i10 = this.f27427a.b;
        a(i10).forEach(new r0(1, this, fragmentActivity, fragmentTransaction));
        Runnable runnable = new Runnable() { // from class: p3.m
            @Override // java.lang.Runnable
            public final void run() {
                n nVar = this.f27434a;
                nVar.getClass();
                C2674a c2674a = (C2674a) interfaceC1059a0;
                int i11 = i10;
                int iA = c2674a.a(i11);
                int iA2 = c2674a.a(0);
                FragmentActivity fragmentActivity2 = fragmentActivity;
                View viewFindViewById = fragmentActivity2.findViewById(iA);
                ViewGroup viewGroup = (ViewGroup) fragmentActivity2.findViewById(iA2);
                if (viewFindViewById != null && viewGroup != null) {
                    viewGroup.removeView(viewFindViewById);
                }
                SparseArray<List<T.c>> sparseArray = nVar.b;
                if (sparseArray != null) {
                    sparseArray.remove(i11);
                }
            }
        };
        if (fragmentTransaction.isEmpty()) {
            runnable.run();
        } else {
            fragmentTransaction.runOnCommit(runnable);
        }
    }
}
