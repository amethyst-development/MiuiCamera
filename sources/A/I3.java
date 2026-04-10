package A;

import android.content.DialogInterface;
import androidx.fragment.app.FragmentActivity;
import com.android.camera.R;
import miuix.appcompat.app.AlertDialog;

/* JADX INFO: loaded from: classes.dex */
public final class I3 {
    public static void a(FragmentActivity fragmentActivity, final Runnable runnable) {
        AlertDialog.a aVar = new AlertDialog.a(fragmentActivity);
        aVar.H(R.string.fg1);
        aVar.n(R.string.fg0);
        aVar.d(true);
        aVar.B(R.string.gbr, new DialogInterface.OnClickListener() { // from class: A.F3
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        });
        aVar.s(R.string.ffo, new G3());
        aVar.L();
    }
}
