package A;

import android.content.DialogInterface;
import com.android.camera.Camera;

/* JADX INFO: renamed from: A.n2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class DialogInterfaceOnClickListenerC0599n2 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Camera f344a;

    public DialogInterfaceOnClickListenerC0599n2(Camera camera) {
        this.f344a = camera;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        Camera camera = this.f344a;
        camera.f12084J1 = null;
        camera.finish();
    }
}
