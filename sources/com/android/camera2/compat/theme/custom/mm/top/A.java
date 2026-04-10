package com.android.camera2.compat.theme.custom.mm.top;

import com.android.camera.R;
import r2.g;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class A implements g.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17312a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getHandGestureItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getSuperEisProItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getSlowMotionFpsItemBuilder():r2.g$a] */
    public /* synthetic */ A(int i10) {
        this.f17312a = i10;
    }

    @Override // r2.g.c
    public final r2.h updateResource(int i10) {
        switch (this.f17312a) {
            case 0:
                return TopBarUtils.lambda$getSuperEisProItemBuilder$78(i10);
            case 1:
                return TopBarUtils.lambda$getHandGestureItemBuilder$63(i10);
            case 2:
                return TopConfigItemUtil.getSlowMotionFpsItemBuilder$lambda$352(i10);
            case 3:
                int backgroundResourceId = TopBarUtils.getBackgroundResourceId(R.drawable.ic_cosmetic_mirror_mode_close);
                r2.h hVar = new r2.h();
                hVar.f27833a = R.drawable.ic_cosmetic_mirror_mode_close;
                hVar.d = backgroundResourceId;
                hVar.e = 0;
                hVar.f27835f = R.string.ftg;
                hVar.f27836g = null;
                hVar.f27837h = false;
                hVar.f27838i = true;
                hVar.f27839j = 0;
                hVar.f27840k = null;
                hVar.f27841l = false;
                hVar.f27842m = true;
                hVar.f27843n = true;
                hVar.b = new int[2];
                hVar.f27834c = new String[2];
                return hVar;
            default:
                int backgroundResourceId2 = TopBarUtils.getBackgroundResourceId(R.drawable.ic_config_clone_use_guide_mm_bg);
                r2.h hVar2 = new r2.h();
                hVar2.f27833a = R.drawable.ic_config_clone_use_guide_mm;
                hVar2.d = backgroundResourceId2;
                hVar2.e = 0;
                hVar2.f27835f = R.string.er8;
                hVar2.f27836g = null;
                hVar2.f27837h = false;
                hVar2.f27838i = true;
                hVar2.f27839j = 0;
                hVar2.f27840k = null;
                hVar2.f27841l = false;
                hVar2.f27842m = true;
                hVar2.f27843n = true;
                hVar2.b = new int[2];
                hVar2.f27834c = new String[2];
                return hVar2;
        }
    }
}
