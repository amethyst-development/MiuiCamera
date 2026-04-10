package V5;

import android.content.DialogInterface;
import com.android.camera2.compat.theme.custom.mm.friend.FragmentFriendHost;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e implements DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8981a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e(Object obj, int i10) {
        this.f8981a = i10;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        switch (this.f8981a) {
            case 0:
                ((FragmentFriendHost) this.b).lambda$showInviteDialog$14(dialogInterface);
                break;
            default:
                Runnable runnable = (Runnable) this.b;
                if (runnable != null) {
                    runnable.run();
                }
                break;
        }
    }
}
