package com.android.camera2.compat.theme.custom.mm.top;

import A.C0627t1;
import com.android.camera.R;
import r2.g;

/* JADX INFO: renamed from: com.android.camera2.compat.theme.custom.mm.top.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1640w implements g.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17464a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getDollyZoomUseGuideItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getGalleryItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getConfigEquipStreetItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getSubtitleItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getTiltItemBuilder():r2.g$a] */
    public /* synthetic */ C1640w(int i10) {
        this.f17464a = i10;
    }

    @Override // r2.g.c
    public final r2.h updateResource(int i10) {
        switch (this.f17464a) {
            case 0:
                return TopBarUtils.lambda$getDollyZoomUseGuideItemBuilder$128(i10);
            case 1:
                return TopBarUtils.lambda$getGalleryItemBuilder$3(i10);
            case 2:
                return TopConfigItemUtil.getConfigEquipStreetItemBuilder$lambda$128(i10);
            case 3:
                return TopConfigItemUtil.getSubtitleItemBuilder$lambda$366(i10);
            case 4:
                return TopConfigItemUtil.getTiltItemBuilder$lambda$394(i10);
            default:
                int[] iArr = new int[2];
                String[] strArr = new String[2];
                int i11 = ((Boolean) Rc.f.impl().map(new C0627t1(24)).orElse(Boolean.FALSE)).booleanValue() ? 0 : 8;
                r2.h hVar = new r2.h();
                hVar.f27833a = R.drawable.ic_new_config_mode_close;
                hVar.d = 0;
                hVar.e = 0;
                hVar.f27835f = R.string.ftg;
                hVar.f27836g = null;
                hVar.f27837h = false;
                hVar.f27838i = true;
                hVar.f27839j = i11;
                hVar.f27840k = null;
                hVar.f27841l = false;
                hVar.f27842m = true;
                hVar.f27843n = true;
                hVar.b = iArr;
                hVar.f27834c = strArr;
                return hVar;
        }
    }
}
