package A3;

import V3.InterfaceC1098u0;
import android.content.res.Resources;
import com.android.camera.R;
import com.xiaomi.camera.basic.Global;
import java.util.function.Consumer;

/* JADX INFO: renamed from: A3.u0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0731u0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f826a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ C0731u0(boolean z4, int i10) {
        this.f826a = i10;
        this.b = z4;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f826a) {
            case 0:
                V3.c1 c1Var = (V3.c1) obj;
                Resources resources = Global.getApplication().getResources();
                String string = resources.getString(R.string.gt0, resources.getString(R.string.gln));
                String string2 = resources.getString(R.string.gsz, resources.getString(R.string.gln));
                if (this.b) {
                    string = string2;
                }
                c1Var.alertRecommendTipHint(0, string, com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
                break;
            case 1:
                ((V3.L) obj).onCustomWheelScroll(this.b);
                break;
            case 2:
                ((InterfaceC1098u0) obj).Sa(this.b);
                break;
            default:
                ((com.android.camera.data.data.w) obj).f12827g = this.b;
                break;
        }
    }
}
