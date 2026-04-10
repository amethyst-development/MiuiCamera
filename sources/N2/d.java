package N2;

import A.RunnableC0640w;
import A.b4;
import O9.f;
import V3.j1;
import We.s;
import android.graphics.Bitmap;
import android.os.Handler;
import android.view.View;
import android.widget.FrameLayout;
import b0.C1293d0;
import b0.C1327v;
import b0.C1329w;
import com.android.camera.R;
import com.android.camera.data.data.j;
import com.android.camera.fragment.watermark.wmSettingV2.signature.SignatureByHandActivity;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.miui.support.cardview.CardView;
import java.util.List;
import lf.l;
import tc.C3379b;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5596a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5597c;

    public /* synthetic */ d(int i10, Object obj, Object obj2) {
        this.f5596a = i10;
        this.b = obj;
        this.f5597c = obj2;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f5597c;
        Object obj3 = this.b;
        switch (this.f5596a) {
            case 0:
                C3379b response = (C3379b) obj;
                int i10 = SignatureByHandActivity.f15266p;
                kotlin.jvm.internal.l.f(response, "response");
                StringBuilder sb2 = new StringBuilder("auditResponse is:");
                int i11 = response.f28536a;
                sb2.append(i11);
                Log.e("SignatureByHandActivity", sb2.toString(), new Object[0]);
                Bitmap bitmap = (Bitmap) obj2;
                SignatureByHandActivity signatureByHandActivity = (SignatureByHandActivity) obj3;
                if (i11 == 1) {
                    signatureByHandActivity.Li(bitmap);
                } else if (i11 == -2) {
                    b4.c(signatureByHandActivity, R.string.fed, false);
                    signatureByHandActivity.e = 0;
                    CardView cardView = signatureByHandActivity.f15272k;
                    if (cardView != null) {
                        cardView.setVisibility(4);
                    }
                    View view = signatureByHandActivity.f15273l;
                    if (view != null) {
                        view.setVisibility(4);
                    }
                    FrameLayout frameLayout = signatureByHandActivity.f15270i;
                    if (frameLayout == null) {
                        kotlin.jvm.internal.l.n("mClearSignatureButton");
                        throw null;
                    }
                    frameLayout.setEnabled(true);
                    RunnableC0640w runnableC0640w = signatureByHandActivity.f15275n;
                    if (runnableC0640w != null) {
                        Handler handler = signatureByHandActivity.f15274m;
                        if (handler != null) {
                            handler.removeCallbacks(runnableC0640w);
                        }
                        signatureByHandActivity.f15275n = null;
                    }
                } else if (i11 == -3 || i11 == -1 || i11 == -4) {
                    signatureByHandActivity.Li(bitmap);
                }
                return s.f9920a;
            case 1:
                C1293d0 it = (C1293d0) obj;
                kotlin.jvm.internal.l.f(it, "it");
                int i12 = (j.X() && Z.a.i().B()) ? O9.c.ic_top_bar_picture_pixel_200 : it.o()[0];
                com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
                dVar.d = -1;
                dVar.e = -1;
                dVar.f12794f = -1;
                dVar.f12797i = -1;
                dVar.f12798j = -1;
                dVar.f12814z = 0;
                dVar.f12804p = "254";
                dVar.f12793c = i12;
                dVar.f12799k = f.ultra_pixel_name;
                ((List) obj3).add(dVar);
                Log.d(((C1327v) obj2).TAG, "addUltraPixelXxxItem", new Object[0]);
                return s.f9920a;
            default:
                return TopConfigItemUtil.getCvTypeItemBuilder$lambda$152$lambda$150$lambda$148((C1329w) obj3, (View) obj2, (j1) obj);
        }
    }
}
