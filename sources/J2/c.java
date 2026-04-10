package J2;

import V3.B;
import V3.c1;
import We.s;
import ba.h;
import com.android.camera.fragment.watermark.wmSettingV2.custom.WmCustomTextActivity;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import lf.l;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3863a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.guide.DualScreenManager.k(android.app.Activity, androidx.fragment.app.FragmentManager, boolean):void, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getLiveShotItemBuilder$lambda$210$lambda$208(boolean, android.view.View, b0.G):We.s, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getUltraPixelXXXItemBuilder$lambda$449(android.view.View):void] */
    public /* synthetic */ c(int i10) {
        this.f3863a = i10;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f3863a) {
            case 0:
                String it = (String) obj;
                int i10 = WmCustomTextActivity.f15174u;
                kotlin.jvm.internal.l.f(it, "it");
                return Boolean.valueOf(it.length() > 0);
            case 1:
                ((h) obj).c();
                return s.f9920a;
            case 2:
                return TopConfigItemUtil.getUltraPixelXXXItemBuilder$lambda$449$lambda$443((B) obj);
            case 3:
                return TopConfigItemUtil.getLiveShotItemBuilder$lambda$210$lambda$208$lambda$206((c1) obj);
            default:
                B obj2 = (B) obj;
                kotlin.jvm.internal.l.f(obj2, "obj");
                obj2.y8();
                return s.f9920a;
        }
    }
}
