package F1;

import A.C0644w3;
import A.b4;
import V3.InterfaceC1065d0;
import V3.InterfaceC1072h;
import V3.Y;
import android.app.Application;
import android.view.View;
import b0.C1297f0;
import com.android.camera.R;
import com.android.camera.data.observeable.RxData;
import com.android.camera.features.mode.street.ui.BaseFragmentEquipStreet;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;
import com.xiaomi.camera.basic.Global;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2646a;
    public final /* synthetic */ Object b;

    public /* synthetic */ y(Object obj, int i10) {
        this.f2646a = i10;
        this.b = obj;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        int iIntValue;
        Object obj2 = this.b;
        switch (this.f2646a) {
            case 0:
                Integer num = (Integer) ((RxData.c) obj).f12835a;
                if (num != null && (iIntValue = num.intValue()) > 16) {
                    int i10 = iIntValue & 65520;
                    Log.d(((A) obj2).f2536a, C0644w3.i("handlePrinterState alert tip: ", i10), new Object[0]);
                    Integer numValueOf = Integer.valueOf(R.string.gro);
                    switch (i10) {
                        case 32:
                            numValueOf = Integer.valueOf(R.string.grj);
                            break;
                        case 48:
                        case 64:
                        case 192:
                            break;
                        case 80:
                        case 160:
                            numValueOf = Integer.valueOf(R.string.grm);
                            break;
                        case 96:
                            numValueOf = Integer.valueOf(R.string.grp);
                            break;
                        case 112:
                            numValueOf = Integer.valueOf(R.string.gri);
                            break;
                        case 128:
                            numValueOf = Integer.valueOf(R.string.grl);
                            break;
                        case 176:
                            numValueOf = Integer.valueOf(R.string.grn);
                            break;
                        case 208:
                            numValueOf = Integer.valueOf(R.string.grr);
                            break;
                        case 224:
                            numValueOf = Integer.valueOf(R.string.grs);
                            break;
                        case PsExtractor.VIDEO_STREAM_MASK /* 240 */:
                            numValueOf = Integer.valueOf(R.string.grq);
                            break;
                        case 256:
                            numValueOf = Integer.valueOf(R.string.grk);
                            break;
                        default:
                            numValueOf = null;
                            break;
                    }
                    if (numValueOf != null) {
                        int iIntValue2 = numValueOf.intValue();
                        String str = s.f2630a;
                        Application application = Global.getApplication();
                        b4.b(application, application.getResources().getDimensionPixelSize(R.dimen.c17), application.getResources().getString(iIntValue2));
                    }
                }
                return We.s.f9920a;
            case 1:
                InterfaceC1065d0 p10 = (InterfaceC1065d0) obj;
                kotlin.jvm.internal.l.f(p10, "p");
                BaseFragmentEquipStreet baseFragmentEquipStreet = (BaseFragmentEquipStreet) obj2;
                if (p10.Wb(8, baseFragmentEquipStreet.getB())) {
                    p10.U3(8, baseFragmentEquipStreet.getB(), 3);
                }
                return We.s.f9920a;
            case 2:
                return TopConfigItemUtil.getVideoQualityItemBuilder$lambda$497$lambda$495((View) obj2, (C1297f0) obj);
            default:
                return BaseFragmentV2.unRegisterBackStack$lambda$4((Y) obj2, (InterfaceC1072h) obj);
        }
    }
}
