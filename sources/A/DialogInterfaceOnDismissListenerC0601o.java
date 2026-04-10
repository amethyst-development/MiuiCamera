package A;

import android.content.DialogInterface;
import android.os.CountDownTimer;
import com.android.camera.ActivityBase;
import com.android.camera.log.LogU;
import com.android.camera.module.VideoBase;
import com.xiaomi.mimoji.common.fragment.bottomlist.FragmentMimojiBottomList;

/* JADX INFO: renamed from: A.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DialogInterfaceOnDismissListenerC0601o implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f346a;
    public final /* synthetic */ Object b;

    public /* synthetic */ DialogInterfaceOnDismissListenerC0601o(Object obj, int i10) {
        this.f346a = i10;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Object obj = this.b;
        switch (this.f346a) {
            case 0:
                int i10 = ActivityBase.f11951V0;
                CountDownTimer countDownTimer = (CountDownTimer) obj;
                if (countDownTimer != null) {
                    countDownTimer.cancel();
                }
                break;
            case 1:
                FragmentMimojiBottomList.zh((FragmentMimojiBottomList) obj);
                break;
            case 2:
                LogU.i("MediaEditorHelper", "requireEditorInstalled: dailog onDismiss");
                ((X0.e) obj).b = null;
                break;
            default:
                ((VideoBase) obj).lambda$showRecordDialogOnLowBattery$17(dialogInterface);
                break;
        }
    }
}
