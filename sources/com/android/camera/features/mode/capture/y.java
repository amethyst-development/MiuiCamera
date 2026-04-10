package com.android.camera.features.mode.capture;

import android.view.View;
import com.android.camera.R;
import com.android.camera.ui.TopAlertSlideSwitchButton;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import java.util.LinkedHashMap;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13064a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [androidx.appcompat.widget.a.a(android.view.View):void, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getDollyZoomUseGuideItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getGalleryItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getHandGestureItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getAiAudioTrackItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getCarPanningCaptureItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getCineMasterPopupItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getConfigEquipStreetItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getPortraitRepairItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getTiltItemBuilder():r2.g$a] */
    public /* synthetic */ y(int i10) {
        this.f13064a = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f13064a) {
            case 0:
                TopAlertSlideSwitchButton topAlertSlideSwitchButton = (TopAlertSlideSwitchButton) view.getRootView().findViewById(R.id.beauty_mode_switch);
                if (!Z3.a.b()) {
                    topAlertSlideSwitchButton.onClick(topAlertSlideSwitchButton.getChildAt(0));
                    V3.B bA = V3.B.a();
                    if (bA != null) {
                        bA.B1(188, "female");
                    }
                }
                boolean z4 = C3593b.f29847h;
                if (!C3593b.C0436b.f29857a.O()) {
                    Ib.i iVar = new Ib.i();
                    iVar.f3746a = "key_beauty_click";
                    Ib.g gVar = new Ib.g();
                    gVar.f3742a = new LinkedHashMap();
                    gVar.b = new LinkedHashMap();
                    gVar.e = new LinkedHashMap();
                    iVar.b = gVar;
                    iVar.c("attr_beauty_mode_female", "attr_operate_state");
                    iVar.d();
                } else {
                    Ib.i iVar2 = new Ib.i();
                    iVar2.f3746a = "key_beauty_click";
                    Ib.g gVar2 = new Ib.g();
                    gVar2.f3742a = new LinkedHashMap();
                    gVar2.b = new LinkedHashMap();
                    gVar2.e = new LinkedHashMap();
                    iVar2.b = gVar2;
                    iVar2.c("classic", "attr_beauty_mode");
                    iVar2.d();
                }
                break;
            case 1:
                TopBarUtils.lambda$getDollyZoomUseGuideItemBuilder$129(view);
                break;
            case 2:
                TopBarUtils.lambda$getGalleryItemBuilder$4(view);
                break;
            case 3:
                TopBarUtils.lambda$getHandGestureItemBuilder$65(view);
                break;
            case 4:
                TopConfigItemUtil.getCineMasterPopupItemBuilder$lambda$126(view);
                break;
            case 5:
                TopConfigItemUtil.getConfigEquipStreetItemBuilder$lambda$131(view);
                break;
            case 6:
                TopConfigItemUtil.getAiAudioTrackItemBuilder$lambda$53(view);
                break;
            case 7:
                TopConfigItemUtil.getPortraitRepairItemBuilder$lambda$307(view);
                break;
            case 8:
                TopConfigItemUtil.getCarPanningCaptureItemBuilder$lambda$120(view);
                break;
            default:
                TopConfigItemUtil.getTiltItemBuilder$lambda$395(view);
                break;
        }
    }
}
