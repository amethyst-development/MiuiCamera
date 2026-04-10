package rh;

import Ih.n;
import android.graphics.Point;
import miuix.appcompat.app.AppCompatActivity;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends h {
    @Override // rh.AbstractC3279a
    public final boolean g() {
        n nVarD = Ih.a.d(this.f28040a, null);
        int i10 = nVarD.f3837g;
        if (i10 == 0 || i10 == 8195 || i10 == 4099) {
            return true;
        }
        Point point = nVarD.d;
        return point.y >= 747 && point.x > 670;
    }

    @Override // rh.h
    public final void q() {
        if (qh.b.f27775a || this.f28056t) {
            return;
        }
        AppCompatActivity appCompatActivity = this.f28040a;
        if (qh.b.b(appCompatActivity) >= 0) {
            appCompatActivity.overridePendingTransition(C3113a.C0372a.miuix_appcompat_floating_window_exit_anim_normal_rom_enter, C3113a.C0372a.miuix_appcompat_floating_window_exit_anim_normal_rom_exit);
        }
    }
}
