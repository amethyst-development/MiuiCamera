package E2;

import android.content.DialogInterface;
import android.view.View;
import com.android.camera.fragment.videoprompter.FragmentVideoPrompterEdit;
import com.android.camera2.compat.theme.custom.mm.friend.wizad.screen.ListScreen;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2116a;
    public final /* synthetic */ View.OnClickListener b;

    public /* synthetic */ m(int i10, View.OnClickListener onClickListener) {
        this.f2116a = i10;
        this.b = onClickListener;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.mm.friend.wizad.screen.ListScreen.d(com.android.camera2.compat.theme.custom.mm.friend.wizad.screen.ListScreen, android.content.DialogInterface, int):void */
    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        int i11 = this.f2116a;
        View.OnClickListener onClickListener = this.b;
        switch (i11) {
            case 0:
                FragmentVideoPrompterEdit.Ac((FragmentVideoPrompterEdit) onClickListener);
                break;
            default:
                ((ListScreen) onClickListener).lambda$showConfirmDialog$1(dialogInterface, i10);
                break;
        }
    }
}
