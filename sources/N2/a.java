package N2;

import A.C0644w3;
import V3.B;
import Xb.u;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import b0.C1302i;
import b3.C1349i;
import com.android.camera.description.DescriptionDialogFragment;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.android.camera.fragment.watermark.wmSettingV2.signature.SignatureByHandActivity;
import com.android.camera.guide.Banner;
import com.android.camera.log.Log;
import com.android.camera.ui.lut.FragmentLut;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import com.google.android.material.search.SearchView;
import com.miui.support.cardview.CardView;
import com.xiaomi.camera.hand.signature.SignatureView;
import d3.m;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5593a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f5593a = i10;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.b;
        switch (this.f5593a) {
            case 0:
                SignatureByHandActivity signatureByHandActivity = (SignatureByHandActivity) obj;
                int i10 = signatureByHandActivity.e;
                if (i10 != 0) {
                    Log.d("SignatureByHandActivity", C0644w3.i("Image handler processing ", i10), new Object[0]);
                    return;
                }
                signatureByHandActivity.e = 1;
                CardView cardView = signatureByHandActivity.f15272k;
                if (cardView != null) {
                    cardView.setVisibility(0);
                }
                View view2 = signatureByHandActivity.f15273l;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                FrameLayout frameLayout = signatureByHandActivity.f15270i;
                Bitmap bitmap = null;
                if (frameLayout == null) {
                    l.n("mClearSignatureButton");
                    throw null;
                }
                frameLayout.setEnabled(false);
                SignatureView signatureView = signatureByHandActivity.f15269h;
                if (signatureView == null) {
                    l.n("mSignatureHandView");
                    throw null;
                }
                if (!signatureView.f18459i) {
                    bitmap = signatureView.e;
                    signatureView.destroyDrawingCache();
                }
                l.c(bitmap);
                Bitmap bitmapA = C1349i.a(bitmap, -1, false);
                if (bitmapA != null) {
                    signatureByHandActivity.Ji(bitmapA);
                    return;
                } else {
                    signatureByHandActivity.Ji(bitmap);
                    return;
                }
            case 1:
                ((FragmentTopAlert) obj).lambda$addViewToToastLayout$15(view);
                return;
            case 2:
                TopBarUtils.lambda$getCclockExtraItemBuilder$69((C1302i) obj, view);
                return;
            case 3:
                ((SearchView) obj).lambda$setupWithSearchBar$7(view);
                return;
            case 4:
                ((com.xiaomi.mimoji.common.module.a) obj).getClass();
                B bA = B.a();
                if (bA != null) {
                    bA.x5(2);
                    return;
                }
                return;
            case 5:
                int i11 = Banner.f15393l;
                Banner banner = (Banner) obj;
                if (banner.getHandler().hasCallbacks(banner.d)) {
                    banner.g();
                }
                if (banner.getCurrentItem() < banner.getItemCount() - 1) {
                    banner.b.setCurrentItem(banner.getCurrentItem() + 1, true);
                    return;
                } else {
                    m.impl().ifPresent(new a2.d(22));
                    return;
                }
            case 6:
                ((FragmentLut) obj).Fh();
                return;
            default:
                u.c(((DescriptionDialogFragment) obj).getParentFragmentManager(), "DescriptionDialogFragment");
                return;
        }
    }
}
