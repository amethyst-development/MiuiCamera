package Nc;

import android.content.DialogInterface;
import com.android.camera.litegallery.GalleryContainerManager;
import com.xiaomi.microfilm.vlogpro.vp.VPWorkspaceActivity;
import com.xiaomi.mimoji.common.fragment.bottomlist.FragmentMimojiBottomList;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class t implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5788a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t(Object obj, int i10) {
        this.f5788a = i10;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.f5788a) {
            case 0:
                ((VPWorkspaceActivity) this.b).f19151j = null;
                break;
            case 1:
                ((FragmentMimojiBottomList) this.b).f19398w = null;
                break;
            default:
                ((GalleryContainerManager) this.b).f15499p = null;
                break;
        }
    }
}
