package H1;

import A.C0617r1;
import V3.InterfaceC1065d0;
import com.android.camera.data.data.v;
import com.android.camera.jacoco.JacocoIgnore;

/* JADX INFO: loaded from: classes2.dex */
public final class c {
    @JacocoIgnore(ignore = false, key = "isSupportBokehAdjust", type = 0)
    public static void a() {
        if (v.E()) {
            G4.a.f("intelligent_bokeh", "on", "click", "none");
        }
        G4.a.f("bokeh_adjust_entry", 1, "click", "none");
        InterfaceC1065d0.impl().ifPresent(new C0617r1(17));
    }
}
