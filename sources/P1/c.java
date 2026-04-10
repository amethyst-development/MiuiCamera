package P1;

import A3.C0717p0;
import Ib.g;
import Ib.i;
import V3.B;
import V3.InterfaceC1065d0;
import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import f0.d0;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6496a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.fragment.bottom.FragmentBottomPopupTips.ib(int, boolean, boolean, java.lang.Object[]):void, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getMenuIndicatorItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getParameterDescriptionTip():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getParameterResetTip():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getSwitchGalleryPreviewItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getVideoQualityBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getViewfinderBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getAiAudioZoomItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getMultiCamReselectItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getRawItemBuilder():r2.g$a] */
    public /* synthetic */ c(int i10) {
        this.f6496a = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f6496a) {
            case 0:
                ((d0) Z.a.i().v(d0.class)).L(6, ExifInterface.GPS_MEASUREMENT_2D);
                InterfaceC1065d0.impl().ifPresent(new C0717p0(251, 2));
                break;
            case 1:
                B bA = B.a();
                if (bA != null) {
                    bA.i7(166);
                }
                i iVar = new i();
                iVar.f3746a = "key_common_tips";
                g gVar = new g();
                gVar.f3742a = new LinkedHashMap();
                gVar.b = new LinkedHashMap();
                gVar.e = new LinkedHashMap();
                iVar.b = gVar;
                iVar.a(new Lb.a("attr_asd_detect_tip", "ai_goto_id_card"));
                iVar.d();
                break;
            case 2:
                TopBarUtils.lambda$getMenuIndicatorItemBuilder$60(view);
                break;
            case 3:
                TopBarUtils.lambda$getParameterResetTip$140(view);
                break;
            case 4:
                TopBarUtils.lambda$getViewfinderBuilder$35(view);
                break;
            case 5:
                TopBarUtils.lambda$getSwitchGalleryPreviewItemBuilder$6(view);
                break;
            case 6:
                TopBarUtils.lambda$getParameterDescriptionTip$138(view);
                break;
            case 7:
                TopBarUtils.lambda$getVideoQualityBuilder$72(view);
                break;
            case 8:
                TopConfigItemUtil.getMultiCamReselectItemBuilder$lambda$289(view);
                break;
            case 9:
                TopConfigItemUtil.getAiAudioZoomItemBuilder$lambda$55(view);
                break;
            default:
                TopConfigItemUtil.getRawItemBuilder$lambda$332(view);
                break;
        }
    }
}
