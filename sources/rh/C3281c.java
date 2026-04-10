package rh;

import Ih.n;
import android.content.res.Configuration;
import android.graphics.Point;
import miuix.appcompat.app.AppCompatActivity;
import oh.C3113a;

/* JADX INFO: renamed from: rh.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3281c extends h {
    @Override // rh.AbstractC3279a
    public final boolean g() {
        AppCompatActivity appCompatActivity = this.f28040a;
        n nVarD = Ih.a.d(appCompatActivity, null);
        Configuration configuration = appCompatActivity.getResources().getConfiguration();
        if (Ih.a.b == null) {
            Ih.a.b = new miuix.view.d(configuration);
        }
        if (((int) (configuration.smallestScreenWidthDp * ((Ih.a.b.d * 1.0f) / configuration.densityDpi))) < 600) {
            return false;
        }
        int i10 = nVarD.f3837g;
        if (i10 == 8195 || (i10 & 8192) == 0) {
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
