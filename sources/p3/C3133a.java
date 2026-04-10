package p3;

import V3.InterfaceC1059a0;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import h2.C2674a;
import java.lang.ref.WeakReference;
import s0.C3290b;

/* JADX INFO: renamed from: p3.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3133a extends g {
    @Override // p3.g
    public final void d(FragmentActivity fragmentActivity, Fragment fragment, InterfaceC1059a0 interfaceC1059a0, FragmentTransaction fragmentTransaction) {
        int i10 = this.f27427a.b;
        C2674a c2674a = (C2674a) interfaceC1059a0;
        int iA = c2674a.a(i10);
        int iA2 = c2674a.a(0);
        View viewFindViewById = fragmentActivity.findViewById(iA);
        ViewGroup viewGroup = (ViewGroup) fragmentActivity.findViewById(iA2);
        if (viewFindViewById == null && viewGroup != null) {
            WeakReference<FragmentActivity> weakReference = c2674a.f22304a;
            if (weakReference.get() == null) {
                throw new IllegalArgumentException("activity is null!");
            }
            int iA3 = c2674a.a(i10);
            View frameLayout = new FrameLayout(weakReference.get());
            Rect rectG = C3290b.g(i10);
            if (rectG != null) {
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(rectG.width(), rectG.height());
                layoutParams.leftMargin = rectG.left;
                layoutParams.topMargin = rectG.top;
                layoutParams.gravity = 3;
                frameLayout.setLayoutParams(layoutParams);
            } else {
                frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            }
            frameLayout.setId(iA3);
            viewGroup.addView(frameLayout);
        }
        this.b.put(i10, null);
    }
}
