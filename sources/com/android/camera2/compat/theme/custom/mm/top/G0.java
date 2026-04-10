package com.android.camera2.compat.theme.custom.mm.top;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import java.lang.ref.WeakReference;
import o3.C3083f;
import r2.C3211a;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class G0 implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17327a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f17328c;

    public /* synthetic */ G0(int i10, Object obj, int i11) {
        this.f17327a = i11;
        this.b = i10;
        this.f17328c = obj;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        WeakReference weakReference;
        switch (this.f17327a) {
            case 0:
                return TopConfigItemUtil.getTimerItemBuilder$lambda$408$lambda$406(this.b, (C3211a.C0391a) this.f17328c, (f0.l0) obj);
            case 1:
                return TopConfigItemUtil.getFlashItemBuilder$lambda$173$lambda$171(this.b, (C3211a.C0391a) this.f17328c, (b0.D) obj);
            default:
                FragmentActivity activity = (FragmentActivity) obj;
                kotlin.jvm.internal.l.f(activity, "activity");
                FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
                int i10 = this.b;
                Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(String.valueOf(i10));
                if (fragmentFindFragmentByTag == null && (weakReference = (WeakReference) ((C3083f) this.f17328c).b.get(Integer.valueOf(i10))) != null) {
                    fragmentFindFragmentByTag = (Fragment) weakReference.get();
                }
                if (fragmentFindFragmentByTag == null) {
                    return 2;
                }
                return Integer.valueOf(fragmentFindFragmentByTag.isVisible() ? 8 : 16);
        }
    }
}
