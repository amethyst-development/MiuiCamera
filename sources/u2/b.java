package u2;

import android.content.DialogInterface;
import com.android.camera.jacoco.JacocoForceIgnore;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements DialogInterface.OnCancelListener {
    @Override // android.content.DialogInterface.OnCancelListener
    @JacocoForceIgnore
    public final void onCancel(DialogInterface dialogInterface) {
        dialogInterface.dismiss();
    }
}
