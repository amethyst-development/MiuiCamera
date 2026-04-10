package com.android.camera.fragment.beauty;

import android.text.TextUtils;
import f0.d0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class x implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f13751a;
    public final HashMap b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f13752c;
    public final S5.b d;
    public int e;

    public x(String str, Pe.a aVar, d0 d0Var) {
        this.d = d0Var.f21803h;
        e0.q qVarF = Z.a.f();
        qVarF.z();
        this.e = qVarF.B(qVarF.f21573r);
        ArrayList arrayListH = aVar.h(this.d, F3.f.T().P(), str);
        this.f13752c = arrayListH;
        if (arrayListH.isEmpty()) {
            return;
        }
        this.f13751a = ((com.android.camera.data.data.w) arrayListH.get(0)).f12825c;
    }

    @Override // com.android.camera.fragment.beauty.r
    public final void E() {
    }

    @Override // com.android.camera.fragment.beauty.r
    public final List a() {
        return this.f13752c;
    }

    @Override // com.android.camera.fragment.beauty.r
    public int b() {
        HashMap map = this.b;
        if (map.get(this.f13751a) == null) {
            return com.android.camera.data.data.h.p(this.f13751a);
        }
        String str = this.f13751a;
        if (str == null) {
            return 1;
        }
        return ((Integer) map.get(str)).intValue();
    }

    @Override // com.android.camera.fragment.beauty.r
    public void c() {
        Iterator it = this.f13752c.iterator();
        while (it.hasNext()) {
            String str = ((com.android.camera.data.data.w) it.next()).f12825c;
            int iP = com.android.camera.data.data.h.p(str);
            this.b.put(str, Integer.valueOf(iP));
            com.android.camera.data.data.h.n1(iP, str);
        }
        com.android.camera.data.data.h.n1(com.android.camera.data.data.h.p("pref_beautify_makeups_none"), "pref_beautify_makeups_level_key");
        F.b(false);
    }

    @Override // com.android.camera.fragment.beauty.r
    public void d(S5.a aVar, boolean z4, boolean z7) {
        String strP = aVar.b ? aVar.f8389c : com.android.camera.data.data.j.p(this.e);
        this.f13751a = strP;
        Integer num = (Integer) this.b.get(strP);
        if (num != null) {
            ((b0.I) Z.a.a().v(b0.I.class)).setComponentValue(160, this.f13751a);
            com.android.camera.data.data.h.n1(num.intValue(), "pref_beautify_makeups_level_key");
            F.b(false);
        }
    }

    @Override // com.android.camera.fragment.beauty.r
    public final String e() {
        return this.f13751a;
    }

    @Override // com.android.camera.fragment.beauty.r
    public void i(int i10) {
        HashMap map = this.b;
        int iIntValue = map.get(this.f13751a) == null ? 0 : ((Integer) map.get(this.f13751a)).intValue();
        map.put(this.f13751a, Integer.valueOf(i10));
        String str = this.f13751a;
        if (iIntValue != i10 || i10 == com.android.camera.data.data.h.p(str)) {
            ((b0.I) Z.a.a().v(b0.I.class)).setComponentValue(160, str);
            com.android.camera.data.data.h.n1(i10, str);
            com.android.camera.data.data.h.n1(i10, "pref_beautify_makeups_level_key");
            F.b(false);
        }
    }

    @Override // com.android.camera.fragment.beauty.r
    public int j() {
        return com.android.camera.data.data.h.p(this.f13751a);
    }

    @Override // com.android.camera.fragment.beauty.r
    public void l() {
        Iterator it = this.f13752c.iterator();
        while (it.hasNext()) {
            String str = ((com.android.camera.data.data.w) it.next()).f12825c;
            this.b.put(str, Integer.valueOf(!TextUtils.isEmpty(str) ? com.android.camera.data.data.h.u(str) : 0));
        }
    }
}
