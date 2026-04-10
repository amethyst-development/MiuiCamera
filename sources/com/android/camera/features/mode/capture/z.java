package com.android.camera.features.mode.capture;

import android.view.View;
import com.android.camera.R;
import com.android.camera.ui.TopAlertSlideSwitchButton;
import com.android.camera2.compat.theme.custom.mm.top.C1627p;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import java.util.LinkedHashMap;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class z implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13065a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [androidx.appcompat.widget.a.a(android.view.View):void, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getCvTypeItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getSuperEisItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getUseGuideItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getBeautyModeItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getMasterFilterItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getMotionCaptureItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getTimerItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getVideoFpsItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getWorkspaceItemBuilder():r2.g$a] */
    public /* synthetic */ z(int i10) {
        this.f13065a = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f13065a) {
            case 0:
                TopAlertSlideSwitchButton topAlertSlideSwitchButton = (TopAlertSlideSwitchButton) view.getRootView().findViewById(R.id.beauty_mode_switch);
                if (!Z3.a.b()) {
                    topAlertSlideSwitchButton.onClick(topAlertSlideSwitchButton.getChildAt(1));
                    V3.B bA = V3.B.a();
                    if (bA != null) {
                        bA.B1(188, "male");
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
                    iVar.c("attr_beauty_mode_male", "attr_operate_state");
                    iVar.d();
                } else {
                    Ib.i iVar2 = new Ib.i();
                    iVar2.f3746a = "key_beauty_click";
                    Ib.g gVar2 = new Ib.g();
                    gVar2.f3742a = new LinkedHashMap();
                    gVar2.b = new LinkedHashMap();
                    gVar2.e = new LinkedHashMap();
                    iVar2.b = gVar2;
                    iVar2.c("texture", "attr_beauty_mode");
                    iVar2.d();
                }
                break;
            case 1:
                TopBarUtils.lambda$getCvTypeItemBuilder$31(view);
                break;
            case 2:
                TopBarUtils.lambda$getSuperEisItemBuilder$81(view);
                break;
            case 3:
                TopBarUtils.lambda$getUseGuideItemBuilder$116(view);
                break;
            case 4:
                TopConfigItemUtil.getWorkspaceItemBuilder$lambda$505(view);
                break;
            case 5:
                TopConfigItemUtil.getMasterFilterItemBuilder$lambda$226(view);
                break;
            case 6:
                TopConfigItemUtil.getMotionCaptureItemBuilder$lambda$260(view);
                break;
            case 7:
                TopConfigItemUtil.getVideoFpsItemBuilder$lambda$479(view);
                break;
            case 8:
                TopConfigItemUtil.getBeautyModeItemBuilder$lambda$105(view);
                break;
            case 9:
                TopConfigItemUtil.getTimerItemBuilder$lambda$405(view);
                break;
            default:
                Rc.f.impl().ifPresent(new C1627p(view, 1));
                break;
        }
    }
}
