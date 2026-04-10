package j2;

import com.android.camera.fragment.mode.FragmentMoreModeBase;
import com.android.camera.log.LogU;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f22933a;
    public final /* synthetic */ FragmentMoreModeBase b;

    /* JADX DEBUG: Incorrect args count in method signature: ()V */
    public d(FragmentMoreModeBase fragmentMoreModeBase, String str) {
        this.b = fragmentMoreModeBase;
        this.f22933a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FragmentMoreModeBase fragmentMoreModeBase = this.b;
        LogU.i(((BaseFragmentV2) fragmentMoreModeBase).TAG, "onClick confirmDownload confirm");
        fragmentMoreModeBase.rf(this.f22933a);
    }
}
