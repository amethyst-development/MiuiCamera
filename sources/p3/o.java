package p3;

import L0.C0924p;
import V3.InterfaceC1059a0;
import V3.InterfaceC1061b0;
import V3.InterfaceC1065d0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import java.util.List;
import o3.C3081d;

/* JADX INFO: loaded from: classes2.dex */
public final class o extends g {
    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: androidx.fragment.app.Fragment */
    /* JADX DEBUG: Multi-variable search result rejected for r5v4, resolved type: androidx.fragment.app.Fragment */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p3.g
    public final void d(FragmentActivity fragmentActivity, Fragment fragment, InterfaceC1059a0 interfaceC1059a0, FragmentTransaction fragmentTransaction) {
        C3081d c3081d = this.f27427a;
        int i10 = c3081d.b;
        int i11 = c3081d.f27064c;
        int i12 = c3081d.e;
        List<T.c> listA = a(i10);
        if (i12 >= 0 && i12 < listA.size()) {
            i11 = listA.get(i12).f8495a;
        }
        Fragment fragmentB = b(fragmentActivity.getSupportFragmentManager(), i11);
        if (fragmentB != 0) {
            if (fragmentB instanceof InterfaceC1061b0) {
                ((InterfaceC1061b0) fragmentB).pendingGone(false);
            }
            fragmentTransaction.remove(fragmentB);
        }
        a(i10).removeIf(new C0924p(i11, 2));
        Fragment fragmentB2 = b(fragmentActivity.getSupportFragmentManager(), ((Integer) InterfaceC1065d0.impl().map(new o3.s(i10, 1)).orElse(Integer.valueOf(PsExtractor.VIDEO_STREAM_MASK))).intValue());
        if (fragmentB2 != 0) {
            if (fragmentB2 instanceof InterfaceC1061b0) {
                ((InterfaceC1061b0) fragmentB2).pendingShow();
            }
            fragmentTransaction.show(fragmentB2);
        }
    }
}
