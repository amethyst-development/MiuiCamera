package A3;

import V3.InterfaceC1086o;
import V3.InterfaceC1087o0;
import android.content.res.Resources;
import com.xiaomi.camera.basic.Global;
import fb.C2587b;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class M0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f548a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ M0(boolean z4, int i10) {
        this.f548a = i10;
        this.b = z4;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f548a) {
            case 0:
                ((V3.j1) obj).ze(this.b ? 1.0f : 0.5f);
                break;
            case 1:
                InterfaceC1086o interfaceC1086o = (InterfaceC1086o) obj;
                if (!interfaceC1086o.j1() && !this.b) {
                    interfaceC1086o.af(true);
                    break;
                }
                break;
            case 2:
                ((InterfaceC1087o0) obj).changeViewAccessibility(this.b);
                break;
            case 3:
                ((V3.B) obj).A8(this.b);
                break;
            case 4:
                V3.c1 c1Var = (V3.c1) obj;
                Resources resources = Global.getApplication().getResources();
                int i10 = C2587b.top_operational_tip_on;
                int i11 = C2587b.pref_super_night_se_title;
                String string = resources.getString(i10, resources.getString(i11));
                String string2 = resources.getString(C2587b.top_operational_tip_off, resources.getString(i11));
                if (this.b) {
                    string = string2;
                }
                c1Var.alertRecommendTipHint(0, string, com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
                break;
            default:
                ((InterfaceC1087o0) obj).y4(-1, false, false, this.b, false);
                break;
        }
    }
}
