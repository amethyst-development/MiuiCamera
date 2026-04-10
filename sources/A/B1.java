package A;

import android.content.DialogInterface;
import com.android.camera.Camera;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class B1 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Camera f9a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.Camera.Cj(boolean, boolean):void] */
    public /* synthetic */ B1(Camera camera) {
        this.f9a = camera;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        AtomicBoolean atomicBoolean = Camera.f12073b2;
        Camera camera = this.f9a;
        camera.getClass();
        dialogInterface.dismiss();
        camera.f12085K1 = null;
        camera.finish();
    }
}
