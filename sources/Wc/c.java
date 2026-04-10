package Wc;

import S3.g;
import V3.A0;
import Yc.d;
import com.android.camera.features.mode.idcard.IdCardModule;
import com.android.camera.log.Log;
import com.android.camera.module.VideoModule;
import com.android.camera2.compat.theme.custom.mm.top.M;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9905a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.features.mode.idcard.IdCardModule.handleSaveFinishIfNeed(android.net.Uri, java.lang.String):void, com.android.camera.fragment.film.FragmentFilmDreamProcess.o():void, com.android.camera.module.VideoModule.notifyFirstFrameArrived(int):void, com.xiaomi.mimoji.mimojifu2.ui.fragment.FragmentFu2Edit.Zc():void] */
    public /* synthetic */ c(int i10) {
        this.f9905a = i10;
    }

    private final void a() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9905a) {
            case 0:
                d dVarA = d.a();
                if (dVarA != null) {
                    dVarA.rb(false);
                    Log.d("MIMOJI_MimojiVideoEditorImpl", "mimoji void onPreviewPixelsRead[pixels, width, height] bitmap mPreviewCover null", new Object[0]);
                }
                Yc.a aVar = (Yc.a) g.a.f8386a.c(Yc.a.class);
                if (aVar != null) {
                    aVar.Md();
                }
                break;
            case 1:
                Log.i("MIMOJI_BaseFragmentMimoji", "showExitConfirm onClick negative", new Object[0]);
                break;
            case 2:
                break;
            case 3:
                VideoModule.lambda$notifyFirstFrameArrived$61();
                break;
            case 4:
                A0.impl().ifPresent(new M(6));
                break;
            default:
                IdCardModule.lambda$handleSaveFinishIfNeed$4();
                break;
        }
    }
}
