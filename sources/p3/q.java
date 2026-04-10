package p3;

import A.C0644w3;
import V3.InterfaceC1059a0;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.android.camera.log.Log;
import h2.C2674a;
import java.util.HashMap;
import java.util.Map;
import o3.C3081d;

/* JADX INFO: loaded from: classes2.dex */
public final class q extends g {
    public static void e(int i10, int i11, FragmentActivity fragmentActivity, InterfaceC1059a0 interfaceC1059a0) {
        if (i10 == -1) {
            HashMap map = o3.h.b;
            map.clear();
            map.putAll(o3.h.f27072a);
            f(fragmentActivity, interfaceC1059a0, true);
            return;
        }
        if (i10 != 0) {
            Integer numValueOf = Integer.valueOf(i11);
            Integer numValueOf2 = Integer.valueOf(i10);
            HashMap map2 = o3.h.b;
            if (!map2.containsKey(numValueOf)) {
                throw new IllegalArgumentException("Key does not exist in the map.");
            }
            map2.put(numValueOf, numValueOf2);
            f(fragmentActivity, interfaceC1059a0, false);
            return;
        }
        Integer num = (Integer) o3.h.f27072a.get(Integer.valueOf(i11));
        int iIntValue = num == null ? 0 : num.intValue();
        Integer numValueOf3 = Integer.valueOf(i11);
        Integer numValueOf4 = Integer.valueOf(iIntValue);
        HashMap map3 = o3.h.b;
        if (!map3.containsKey(numValueOf3)) {
            throw new IllegalArgumentException("Key does not exist in the map.");
        }
        map3.put(numValueOf3, numValueOf4);
        f(fragmentActivity, interfaceC1059a0, false);
    }

    public static void f(FragmentActivity fragmentActivity, InterfaceC1059a0 interfaceC1059a0, boolean z4) {
        HashMap map = o3.h.f27072a;
        HashMap map2 = new HashMap(o3.h.b);
        C2674a c2674a = (C2674a) interfaceC1059a0;
        View viewFindViewById = fragmentActivity.findViewById(c2674a.a(0));
        for (Map.Entry entry : map2.entrySet()) {
            View viewFindViewById2 = fragmentActivity.findViewById(c2674a.a(((Integer) entry.getKey()).intValue()));
            if (viewFindViewById2 != null) {
                if (viewFindViewById2.getParent() != viewFindViewById) {
                    viewFindViewById2 = (View) viewFindViewById2.getParent();
                    int i10 = 0;
                    View view = viewFindViewById2;
                    while (true) {
                        if (i10 >= 4) {
                            break;
                        }
                        View view2 = (View) view.getParent();
                        if (view2 == viewFindViewById) {
                            viewFindViewById2 = view;
                            break;
                        } else {
                            i10++;
                            view = view2;
                        }
                    }
                }
                int iIntValue = z4 ? 0 : ((Integer) entry.getValue()).intValue();
                if (!Float.valueOf(viewFindViewById2.getTranslationZ()).equals(Integer.valueOf(iIntValue))) {
                    viewFindViewById2.setZ(iIntValue);
                }
            }
        }
    }

    @Override // p3.g
    public final void d(FragmentActivity fragmentActivity, Fragment fragment, InterfaceC1059a0 interfaceC1059a0, FragmentTransaction fragmentTransaction) {
        C3081d c3081d = this.f27427a;
        int i10 = c3081d.f27066g;
        int i11 = c3081d.b;
        if (i11 == -1) {
            if (i10 == -1) {
                e(i10, i11, fragmentActivity, interfaceC1059a0);
                return;
            }
            return;
        }
        C2674a c2674a = (C2674a) interfaceC1059a0;
        View viewFindViewById = fragmentActivity.findViewById(c2674a.a(i11));
        if (viewFindViewById == null) {
            Log.e("process", C0644w3.i("View not found for containerType: ", i11), new Object[0]);
        } else if (viewFindViewById.getTranslationZ() != i10) {
            e(i10, i11, fragmentActivity, c2674a);
        }
    }
}
