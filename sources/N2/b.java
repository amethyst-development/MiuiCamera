package N2;

import A.C0644w3;
import L0.C0920l;
import L9.f;
import V1.m;
import V3.InterfaceC1065d0;
import V3.j1;
import android.view.View;
import b0.K;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.android.camera.fragment.watermark.wmSettingV2.signature.SignatureByHandActivity;
import com.android.camera.log.Log;
import com.xiaomi.camera.hand.signature.SignatureView;
import java.util.Locale;
import java.util.Optional;
import kotlin.jvm.internal.l;
import miuix.appcompat.app.AlertController;
import r2.g;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5594a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i10) {
        this.f5594a = i10;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f5594a) {
            case 0:
                SignatureView signatureView = ((SignatureByHandActivity) this.b).f15269h;
                if (signatureView == null) {
                    l.n("mSignatureHandView");
                    throw null;
                }
                signatureView.f18458h = true;
                signatureView.invalidate();
                return;
            case 1:
                m mVar = (m) this.b;
                mVar.getClass();
                Integer num = (Integer) view.getTag();
                int iIntValue = num.intValue();
                if (view.getVisibility() != 0) {
                    Locale locale = Locale.ENGLISH;
                    Log.d("CinemasterExtraConfigContainer", "config click index " + num + " skip ,view is invisible.", new Object[0]);
                    return;
                }
                if (Z3.a.b()) {
                    return;
                }
                Log.d("CinemasterExtraConfigContainer", C0644w3.i("config click index ", iIntValue), new Object[0]);
                g gVar = (g) mVar.b.get(iIntValue);
                Optional.of(gVar.f27824i).ifPresent(new f(1, mVar, gVar, view));
                return;
            case 2:
                ((FragmentTopAlert) this.b).lambda$getProVideoRecordingSimpleView$1(view);
                return;
            case 3:
                ((com.xiaomi.microfilm.milive.mode.a) this.b).getClass();
                T4.a.b("mi_live_click_kaleidoscope");
                InterfaceC1065d0.impl().ifPresent(new a2.e(26));
                return;
            case 4:
                AlertController alertController = (AlertController) this.b;
                if (alertController.f24527m0 && alertController.f24529n0) {
                    alertController.o();
                    alertController.d.cancel();
                    return;
                }
                return;
            default:
                j1.impl().ifPresent(new C0920l(6, (K) this.b, view));
                return;
        }
    }
}
