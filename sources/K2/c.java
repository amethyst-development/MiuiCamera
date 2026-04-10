package K2;

import A.b4;
import We.s;
import android.graphics.Bitmap;
import android.os.Handler;
import android.view.View;
import b0.C1327v;
import com.android.camera.R;
import com.android.camera.fragment.watermark.wmSettingV2.imageCrop.WmFragmentIconCrop;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera2.compat.theme.custom.mm.top.X0;
import com.miui.support.cardview.CardView;
import f0.d0;
import java.util.List;
import tc.C3379b;
import za.C3770d;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4213a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4214c;

    public /* synthetic */ c(int i10, Object obj, Object obj2) {
        this.f4213a = i10;
        this.b = obj;
        this.f4214c = obj2;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f4213a) {
            case 0:
                C3379b response = (C3379b) obj;
                kotlin.jvm.internal.l.f(response, "response");
                StringBuilder sb2 = new StringBuilder("auditResponse is:");
                int i10 = response.f28536a;
                sb2.append(i10);
                Log.e("WmFragmentIconCrop", sb2.toString(), new Object[0]);
                Bitmap bitmap = (Bitmap) this.f4214c;
                WmFragmentIconCrop wmFragmentIconCrop = (WmFragmentIconCrop) this.b;
                if (i10 == 1) {
                    wmFragmentIconCrop.Ma(bitmap);
                } else if (i10 == -2) {
                    b4.c(wmFragmentIconCrop.getActivity(), R.string.gik, false);
                    wmFragmentIconCrop.f15179h = 0;
                    CardView cardView = wmFragmentIconCrop.f15181j;
                    if (cardView != null) {
                        cardView.setVisibility(8);
                    }
                    View view = wmFragmentIconCrop.f15182k;
                    if (view != null) {
                        view.setVisibility(8);
                    }
                    Be.d dVar = wmFragmentIconCrop.f15184m;
                    if (dVar != null) {
                        Handler handler = wmFragmentIconCrop.f15183l;
                        if (handler != null) {
                            handler.removeCallbacks(dVar);
                        }
                        wmFragmentIconCrop.f15184m = null;
                    }
                } else if (i10 == -3 || i10 == -1 || i10 == -4) {
                    wmFragmentIconCrop.Ma(bitmap);
                }
                return s.f9920a;
            case 1:
                return C1327v.v((List) this.b, (C1327v) this.f4214c, (d0) obj);
            default:
                Boolean bool = (Boolean) obj;
                LogU.i("MiScannerHelper", "installScanner: success=" + bool);
                kotlin.jvm.internal.l.c(bool);
                ((X0) this.b).invoke(bool);
                ((C3770d) this.f4214c).f30673c = null;
                return s.f9920a;
        }
    }
}
