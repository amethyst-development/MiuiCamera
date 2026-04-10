package K2;

import A.b4;
import V3.j1;
import We.s;
import android.net.Uri;
import android.os.Handler;
import android.view.View;
import b0.C1297f0;
import b0.C1300h;
import b0.C1327v;
import com.android.camera.R;
import com.android.camera.fragment.watermark.wmSettingV2.imageCrop.WmFragmentSignatureCrop;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.android.camera2.compat.theme.custom.mm.top.editor.FragmentTopEditor;
import com.miui.support.cardview.CardView;
import f0.C2308j;
import java.util.List;
import tc.C3379b;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4218a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4219c;

    public /* synthetic */ f(int i10, Object obj, Object obj2) {
        this.f4218a = i10;
        this.b = obj;
        this.f4219c = obj2;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f4218a) {
            case 0:
                C3379b response = (C3379b) obj;
                kotlin.jvm.internal.l.f(response, "response");
                StringBuilder sb2 = new StringBuilder("auditResponse is:");
                int i10 = response.f28536a;
                sb2.append(i10);
                Log.e("WmFragmentSignatureCrop", sb2.toString(), new Object[0]);
                Uri uri = (Uri) this.f4219c;
                WmFragmentSignatureCrop wmFragmentSignatureCrop = (WmFragmentSignatureCrop) this.b;
                if (i10 == 1) {
                    wmFragmentSignatureCrop.Ma(uri);
                } else if (i10 == -2) {
                    b4.c(wmFragmentSignatureCrop.getActivity(), R.string.gik, false);
                    wmFragmentSignatureCrop.f15189i = 0;
                    CardView cardView = wmFragmentSignatureCrop.f15191k;
                    if (cardView != null) {
                        cardView.setVisibility(8);
                    }
                    View view = wmFragmentSignatureCrop.f15192l;
                    if (view != null) {
                        view.setVisibility(8);
                    }
                    Be.f fVar = wmFragmentSignatureCrop.f15194n;
                    if (fVar != null) {
                        Handler handler = wmFragmentSignatureCrop.f15193m;
                        if (handler != null) {
                            handler.removeCallbacks(fVar);
                        }
                        wmFragmentSignatureCrop.f15194n = null;
                    }
                } else if (i10 == -3 || i10 == -1 || i10 == -4) {
                    wmFragmentSignatureCrop.Ma(uri);
                }
                return s.f9920a;
            case 1:
                return C1327v.l((List) this.b, (C1327v) this.f4219c, (C1297f0) obj);
            case 2:
                return TopConfigItemUtil.getBeautyModeItemBuilder$lambda$105$lambda$103$lambda$101((C1300h) this.b, (View) this.f4219c, (j1) obj);
            case 3:
                return TopConfigItemUtil.getApertureItemBuilder$lambda$83$lambda$81$lambda$79((C2308j) this.b, (View) this.f4219c, (j1) obj);
            default:
                return FragmentTopEditor.provideAnimateElement$lambda$2((List) this.b, (FragmentTopEditor) this.f4219c, (C1327v) obj);
        }
    }
}
