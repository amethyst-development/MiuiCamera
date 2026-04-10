package miuix.appcompat.app.strategy;

import miuix.appcompat.app.ActionBar;
import th.C3395a;
import th.C3396b;
import th.InterfaceC3398d;

/* JADX INFO: loaded from: classes6.dex */
public class CollapseActionBarStrategy implements InterfaceC3398d {
    @Override // th.InterfaceC3398d
    public C3395a config(ActionBar actionBar, C3396b c3396b) {
        if (actionBar == null || c3396b == null) {
            return null;
        }
        C3395a c3395a = new C3395a();
        c3395a.f28583a = 0;
        c3395a.b = false;
        c3395a.f28584c = 3;
        return c3395a;
    }
}
