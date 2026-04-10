package j2;

import android.content.DialogInterface;
import com.android.camera.fragment.mode.FragmentMoreModeBase;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentMoreModeBase f22934a;

    public e(FragmentMoreModeBase fragmentMoreModeBase) {
        this.f22934a = fragmentMoreModeBase;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.f22934a.b = null;
    }
}
