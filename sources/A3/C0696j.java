package A3;

import V3.InterfaceC1065d0;
import android.content.res.Resources;
import com.android.camera.R;
import com.android.camera.fragment.FragmentViewPagerContainer;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase;
import java.util.function.Consumer;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: renamed from: A3.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0696j implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f702a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ C0696j(boolean z4, int i10) {
        this.f702a = i10;
        this.b = z4;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        boolean z4 = this.b;
        switch (this.f702a) {
            case 0:
                V3.c1 c1Var = (V3.c1) obj;
                Resources resources = Global.getApplication().getResources();
                String string = resources.getString(R.string.gt0, resources.getString(R.string.fyr));
                String string2 = resources.getString(R.string.gsz, resources.getString(R.string.fyr));
                if (!z4) {
                    string = string2;
                }
                c1Var.alertRecommendTipHint(0, string, com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
                break;
            case 1:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                boolean z7 = C3593b.f29847h;
                C3593b.C0436b.f29857a.getClass();
                int i10 = C3594c.c() ? 8 : 5;
                boolean zWb = interfaceC1065d0.Wb(i10, 236);
                o3.o oVar = new o3.o();
                if (!z4 && !zWb) {
                    oVar.d(i10, 236, 1);
                } else if (z4 && zWb) {
                    oVar.d(i10, 236, 3);
                }
                oVar.f27103c = h2.h.d((com.android.camera.data.data.c) Z.a.i().v(f0.o0.class));
                interfaceC1065d0.Bd(oVar);
                break;
            case 2:
                V3.e1 e1Var = (V3.e1) obj;
                if (!z4) {
                    e1Var.setTipsState("track_focus_desc", true);
                } else {
                    e1Var.setTipsState("audio_track_desc", true);
                }
                break;
            case 3:
                FragmentViewPagerContainer.lambda$onExclusionCallback$2(z4, (V3.Y0) obj);
                break;
            default:
                DualVideoModuleBase.lambda$showOrHideBottom$30(z4, (InterfaceC1065d0) obj);
                break;
        }
    }
}
