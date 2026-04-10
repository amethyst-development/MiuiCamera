package W2;

import android.content.DialogInterface;
import com.android.camera.module.VideoBase;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9795a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g(Object obj, int i10) {
        this.f9795a = i10;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        switch (this.f9795a) {
            case 0:
                h.f9796a = true;
                ((b) this.b).a(true);
                break;
            default:
                ((VideoBase) this.b).lambda$showRecordDialogOnLowBattery$16(dialogInterface, i10);
                break;
        }
    }
}
