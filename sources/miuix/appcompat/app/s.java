package miuix.appcompat.app;

import android.util.Log;
import th.C3397c;

/* JADX INFO: loaded from: classes6.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Ae.b f24743a;
    public C3397c b;

    public final int a(r rVar, p pVar) {
        if (this.b == null) {
            return -1;
        }
        boolean z4 = rVar.e >= 394;
        int i10 = rVar.f24739a ? pVar.b : z4 ? pVar.f24724a : rVar.b ? rVar.d ? pVar.e : rVar.f24741f : -1;
        if (i10 != -1 && rVar.f24740c) {
            i10 = (int) (i10 * 0.8f);
        }
        if (rVar.f24742g) {
            Log.d("IPanelBehavior", "calcDesignedPanelWidth: panelWidthSpec = " + rVar);
            Log.d("IPanelBehavior", "calcDesignedPanelWidth: shouldLimitPanelLimit = " + z4);
            Log.d("IPanelBehavior", "calcDesignedPanelWidth: panelWidth = " + i10);
        }
        return i10;
    }
}
