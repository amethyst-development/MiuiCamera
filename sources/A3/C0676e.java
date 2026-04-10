package A3;

import A.C0589l2;
import V3.InterfaceC1065d0;
import android.content.res.Resources;
import com.android.camera.R;
import com.android.camera.fragment.videoprompter.FragmentVideoPrompter;
import com.xiaomi.camera.basic.Global;
import java.util.function.Consumer;
import java.util.function.IntSupplier;
import z2.C3737d;

/* JADX INFO: renamed from: A3.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0676e implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f676a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ C0676e(boolean z4, int i10) {
        this.f676a = i10;
        this.b = z4;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        boolean z4 = this.b;
        switch (this.f676a) {
            case 0:
                V3.c1 c1Var = (V3.c1) obj;
                Resources resources = Global.getApplication().getResources();
                String string = resources.getString(R.string.gt0, resources.getString(R.string.gdn));
                String string2 = resources.getString(R.string.gsz, resources.getString(R.string.gdn));
                if (!z4) {
                    string = string2;
                }
                c1Var.alertRecommendTipHint(0, string, com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
                break;
            case 1:
                ((V3.j1) obj).ze(z4 ? 1.0f : 0.5f);
                break;
            case 2:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                o3.o oVarD = C0589l2.d(22, 0, 3);
                int i10 = 1;
                while (true) {
                    int[] iArr = FragmentVideoPrompter.f14991k0;
                    if (i10 >= iArr.length) {
                        oVarD.f27103c = new o3.x();
                        interfaceC1065d0.Bd(oVarD);
                    } else {
                        if (!z4 || iArr[i10] != 6) {
                            oVarD.c(iArr[i10], 1, 20);
                        }
                        i10++;
                    }
                    break;
                }
                break;
            case 3:
                ((V3.A0) obj).changeViewAccessibility(z4);
                break;
            case 4:
                ((com.android.camera.module.K) obj).Zc(z4);
                break;
            case 5:
                ((V3.c1) obj).alertFlashFrontAdjustSwitchLayout(z4, false);
                break;
            default:
                V3.G0 g02 = (V3.G0) obj;
                if (!z4) {
                    g02.bb(false, new IntSupplier[0]);
                } else {
                    g02.bb(true, new C3737d());
                }
                break;
        }
    }
}
