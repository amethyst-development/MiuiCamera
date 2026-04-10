package com.android.camera.module;

import android.graphics.Rect;
import android.view.Surface;
import androidx.core.internal.view.SupportMenu;
import f6.C2338c;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class A implements Me.C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public O5.d f15544a;
    public C2338c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SimpleDateFormat f15545c = new SimpleDateFormat("yyyy-MM-dd' 'HH:mm:ss.SSS", Locale.getDefault());

    @Override // Me.C
    public final void a(Ge.a aVar, Surface surface, int i10, int i11, boolean z4) {
        if (this.f15544a == null) {
            this.f15544a = new O5.d(1);
        }
        this.f15544a.g(i10, i11);
        C2338c c2338c = this.b;
        if (c2338c != null) {
            c2338c.g();
        }
        C2338c c2338c2 = new C2338c(L0.d0.i(SupportMenu.CATEGORY_MASK, this.f15545c.format(new Date())), 0);
        this.b = c2338c2;
        this.f15544a.b(new Q0.c(c2338c2, new Rect(100, 100, this.b.d() + 100, this.b.a() + 100)));
    }
}
