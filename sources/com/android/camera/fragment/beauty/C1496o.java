package com.android.camera.fragment.beauty;

import A.C0636v0;
import Eg.V;
import android.text.TextUtils;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.LogU;
import f0.d0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import v4.C3484b;

/* JADX INFO: renamed from: com.android.camera.fragment.beauty.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1496o implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f13705a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HashMap f13706c;
    public String d;
    public ArrayList e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public S5.b f13707f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f13708g;

    @Override // com.android.camera.fragment.beauty.r
    public final void E() {
    }

    @Override // com.android.camera.fragment.beauty.r
    public final List a() {
        return this.e;
    }

    @Override // com.android.camera.fragment.beauty.r
    @JacocoForceIgnore
    public final int b() {
        return this.f13706c.get(this.b) == null ? com.android.camera.data.data.h.q(this.f13705a, this.f13707f) : com.android.camera.data.data.h.v(this.f13705a, this.f13707f);
    }

    @Override // com.android.camera.fragment.beauty.r
    public final void c() {
        if (C0636v0.e(this.d)) {
            this.f13707f = ((d0) Z.a.i().v(d0.class)).f21803h;
        }
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            String str = ((com.android.camera.data.data.w) it.next()).f12825c;
            int iQ = com.android.camera.data.data.h.q(str, this.f13707f);
            this.f13706c.put(C0636v0.g(str, com.android.camera.data.data.h.d1("female")), Integer.valueOf(iQ));
            com.android.camera.data.data.h.n1(iQ, str);
        }
    }

    @Override // com.android.camera.fragment.beauty.r
    public final void d(S5.a aVar, boolean z4, boolean z7) {
        String str = aVar.f8389c;
        this.f13705a = str;
        this.b = C0636v0.g(str, com.android.camera.data.data.h.d1("female"));
    }

    @Override // com.android.camera.fragment.beauty.r
    public final String e() {
        return this.f13705a;
    }

    @Override // com.android.camera.fragment.beauty.r
    public final void f() {
        Integer num = (Integer) this.f13706c.get(this.b);
        if (num != null) {
            Ib.i iVar = new Ib.i();
            iVar.f3746a = "key_beauty_click";
            Ib.g gVar = new Ib.g();
            gVar.f3742a = new LinkedHashMap();
            gVar.b = new LinkedHashMap();
            gVar.e = new LinkedHashMap();
            iVar.b = gVar;
            iVar.c(C3484b.a(this.f13705a), "attr_port");
            iVar.c(V.l(num.intValue()), "attr_value");
            iVar.c("click", "attr_trigger_mode");
            iVar.d();
        }
    }

    @Override // com.android.camera.fragment.beauty.r
    public final boolean g() {
        ArrayList arrayList = this.e;
        if (arrayList == null) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (((com.android.camera.data.data.w) it.next()).f12825c.equals(this.f13705a)) {
                return !r1.f12827g;
            }
        }
        return false;
    }

    @Override // com.android.camera.fragment.beauty.r
    public final boolean h() {
        Iterator it = this.f13706c.entrySet().iterator();
        while (it.hasNext()) {
            if (((Integer) ((Map.Entry) it.next()).getValue()).intValue() != 0) {
                return false;
            }
        }
        return true;
    }

    @Override // com.android.camera.fragment.beauty.r
    public final void i(int i10) {
        HashMap map = this.f13706c;
        int iIntValue = map.get(this.b) == null ? 0 : ((Integer) map.get(this.b)).intValue();
        map.put(this.b, Integer.valueOf(i10));
        String str = this.f13705a;
        if (iIntValue != i10 || i10 == com.android.camera.data.data.h.q(str, this.f13707f)) {
            com.android.camera.data.data.h.n1(i10, str);
            LogU.i("BeautySettingBusiness", "onBeautyParameterChanged: " + str + "=" + i10);
            F.b(false);
        }
    }

    @Override // com.android.camera.fragment.beauty.r
    public final int j() {
        return com.android.camera.data.data.h.q(this.f13705a, this.f13707f);
    }

    @Override // com.android.camera.fragment.beauty.r
    public final void l() {
        if (C0636v0.e(this.d)) {
            this.f13707f = ((d0) Z.a.i().v(d0.class)).f21803h;
        }
        List listAsList = com.android.camera.data.data.h.s0(this.f13708g) ? Arrays.asList(TsBeautyParamsFragment.f13685d0) : null;
        for (com.android.camera.data.data.w wVar : this.e) {
            String str = wVar.f12825c;
            int iV = 0;
            if (listAsList == null || !listAsList.contains(str)) {
                wVar.f12827g = false;
            } else {
                wVar.f12827g = true;
            }
            if (!TextUtils.isEmpty(str)) {
                iV = com.android.camera.data.data.h.v(str, this.f13707f);
            }
            this.f13706c.put(C0636v0.g(str, com.android.camera.data.data.h.d1("female")), Integer.valueOf(iV));
        }
    }

    @Override // com.android.camera.fragment.beauty.r
    public final boolean m() {
        return !Arrays.asList(B.f13531p).contains(((b0.P) Z.a.a().v(b0.P.class)).getComponentValue(this.f13708g));
    }
}
