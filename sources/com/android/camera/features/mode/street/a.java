package com.android.camera.features.mode.street;

import S3.g;
import V3.B;
import V3.E;
import V3.InterfaceC1065d0;
import V3.e1;
import android.view.View;
import com.android.camera2.compat.theme.custom.mm.cinemaster.view.CinePopupConnectView;
import com.android.camera2.compat.theme.custom.mm.top.M;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import r2.C3213c;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13211a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera2.compat.theme.custom.mm.cinemaster.view.CinePopupConnectView.initListener():void, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getSuperEisProItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getAiAudioSingleItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getCvTypeItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getRatioItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getSlowMotionFpsItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getSubtitleItemBuilder():r2.g$a] */
    public /* synthetic */ a(int i10) {
        this.f13211a = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f13211a) {
            case 0:
                InterfaceC1065d0.impl().ifPresent(new Qc.c(12));
                break;
            case 1:
                CinePopupConnectView.lambda$initListener$0(view);
                break;
            case 2:
                TopBarUtils.lambda$getSuperEisProItemBuilder$79(view);
                break;
            case 3:
                TopConfigItemUtil.getRatioItemBuilder$lambda$322(view);
                break;
            case 4:
                TopConfigItemUtil.getSlowMotionFpsItemBuilder$lambda$353(view);
                break;
            case 5:
                TopConfigItemUtil.getSubtitleItemBuilder$lambda$371(view);
                break;
            case 6:
                TopConfigItemUtil.getCvTypeItemBuilder$lambda$152(view);
                break;
            case 7:
                TopConfigItemUtil.getAiAudioSingleItemBuilder$lambda$47(view);
                break;
            case 8:
                B.impl().ifPresent(new M(7));
                break;
            case 9:
                E e = (E) g.a.f8386a.c(E.class);
                if (e != null) {
                    e.onGuideClicked();
                }
                B bA = B.a();
                if (bA != null) {
                    bA.i7(179);
                }
                break;
            default:
                e1.impl().ifPresent(new C3213c(view, 0));
                break;
        }
    }
}
