package A;

import android.content.DialogInterface;
import android.content.Intent;
import com.android.camera.Camera;

/* JADX INFO: renamed from: A.q2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class DialogInterfaceOnClickListenerC0614q2 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Camera f369a;

    public DialogInterfaceOnClickListenerC0614q2(Camera camera) {
        this.f369a = camera;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        Camera camera = this.f369a;
        camera.f12084J1 = null;
        camera.startActivity(new Intent("com.miui.securitycenter.action.INVISIBLE_SETTING"));
    }
}
