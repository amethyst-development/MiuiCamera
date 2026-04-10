package miuix.appcompat.app.strategy;

import miuix.appcompat.app.ActionBar;
import th.C3395a;
import th.C3396b;
import th.InterfaceC3398d;

/* JADX INFO: loaded from: classes6.dex */
public class CommonActionBarStrategy implements InterfaceC3398d {
    @Override // th.InterfaceC3398d
    public C3395a config(ActionBar actionBar, C3396b c3396b) {
        if (actionBar == null || c3396b == null) {
            return null;
        }
        C3395a c3395a = new C3395a();
        int i10 = c3396b.f28588g;
        if (c3396b.f28589h || i10 >= 960) {
            c3395a.f28583a = 0;
            c3395a.b = false;
            c3395a.f28584c = 3;
            return c3395a;
        }
        float f10 = i10;
        int i11 = c3396b.f28586c;
        if (f10 < i11 * 0.8f) {
            if ((c3396b.f28585a != 2 || i11 <= 640) && i10 <= 410) {
                c3395a.b = true;
                c3395a.f28584c = 2;
                return c3395a;
            }
            c3395a.f28583a = 0;
            c3395a.b = false;
            if (i10 < 410) {
                c3395a.f28584c = 2;
                return c3395a;
            }
            c3395a.f28584c = 3;
            return c3395a;
        }
        int i12 = c3396b.f28585a;
        if ((i12 == 2 && i11 > 640) || ((i12 == 1 && i11 > c3396b.e) || (((i12 == 3 || i12 == 4) && Math.min(i11, c3396b.e) <= 550 && c3396b.f28586c > c3396b.e) || (c3396b.f28585a == 4 && Math.min(c3396b.f28586c, c3396b.e) <= 330)))) {
            c3395a.f28583a = 0;
            c3395a.b = false;
        } else if ((c3396b.b & 4096) == 0 || c3396b.f28585a == 2) {
            c3395a.b = true;
        } else if (c3396b.e / c3396b.f28586c < 1.7f) {
            c3395a.f28583a = 0;
            c3395a.b = false;
        }
        c3395a.f28584c = 3;
        return c3395a;
    }
}
