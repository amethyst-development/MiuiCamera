package O5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.android.camera.fragment.presentation.MainScreenSlideFragment;
import com.android.camera.guide.DualScreenManager;
import com.android.camera.log.Log;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5999a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j(Object obj, int i10) {
        this.f5999a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.fragment.presentation.MainScreenSlideFragment.wc(com.android.camera.fragment.presentation.MainScreenSlideFragment):java.lang.String */
    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f5999a) {
            case 0:
                ((k) this.b).f6013q.setVisibility(8);
                break;
            default:
                super.onAnimationEnd(animator);
                MainScreenSlideFragment mainScreenSlideFragment = (MainScreenSlideFragment) this.b;
                int displayId = mainScreenSlideFragment.getContext() == null ? 0 : mainScreenSlideFragment.getContext().getDisplay().getDisplayId();
                String str = ((BaseFragmentV2) mainScreenSlideFragment).TAG;
                StringBuilder sb2 = new StringBuilder("onAnimationEnd context is : ");
                sb2.append(mainScreenSlideFragment.getContext() == null);
                Log.d(str, sb2.toString(), new Object[0]);
                DualScreenManager.e.a();
                DualScreenManager.f(displayId, false);
                Ib.i iVar = new Ib.i();
                iVar.f3746a = "key_common";
                Ib.g gVar = new Ib.g();
                gVar.f3742a = new LinkedHashMap();
                gVar.b = new LinkedHashMap();
                gVar.e = new LinkedHashMap();
                iVar.b = gVar;
                iVar.c("switch_screen", "attr_feature_name");
                iVar.c(displayId == 0 ? "first_screen" : "second_screen", "attr_value");
                iVar.d();
                if (mainScreenSlideFragment.getActivity() != null) {
                    mainScreenSlideFragment.getActivity().finishAndRemoveTask();
                }
                break;
        }
    }
}
