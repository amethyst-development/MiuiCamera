package com.android.camera.fragment.beauty;

import Eg.V;
import android.text.TextUtils;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import v4.C3484b;

/* JADX INFO: loaded from: classes2.dex */
public final class w extends x {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f13747f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public HashMap f13748g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f13749h;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f13750a;
        public int b;
    }

    @Override // com.android.camera.fragment.beauty.x, com.android.camera.fragment.beauty.r
    public final int b() {
        HashMap map = this.f13748g;
        if (map.get(this.f13751a) == null) {
            return com.android.camera.data.data.h.p(this.f13751a);
        }
        a aVar = (a) map.get(this.f13751a);
        int i10 = 0;
        if (aVar != null) {
            String str = this.f13747f;
            str.getClass();
            if (str.equals("sub_filter")) {
                i10 = aVar.b;
            } else if (str.equals("sub_makeup")) {
                i10 = aVar.f13750a;
            }
        }
        if (this.f13751a == null) {
            return 1;
        }
        return i10;
    }

    @Override // com.android.camera.fragment.beauty.x, com.android.camera.fragment.beauty.r
    public final void c() {
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    @Override // com.android.camera.fragment.beauty.x, com.android.camera.fragment.beauty.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(S5.a aVar, boolean z4, boolean z7) {
        int i10;
        int i11 = this.e;
        this.f13747f = aVar.d;
        String strO = z4 ? aVar.f8389c : com.android.camera.data.data.j.o(i11);
        this.f13751a = strO;
        this.f13749h = aVar.f8389c;
        a aVar2 = (a) this.f13748g.get(strO);
        if (aVar2 == null) {
            i10 = 0;
        } else {
            String str = this.f13747f;
            str.getClass();
            if (str.equals("sub_filter")) {
                i10 = aVar2.b;
            } else if (str.equals("sub_makeup")) {
                i10 = aVar2.f13750a;
            }
        }
        com.android.camera.data.data.j.m0(i11, this.f13751a);
        com.android.camera.data.data.h.l1(i11, i10, this.f13747f, this.f13749h);
        F.b(false);
    }

    @Override // com.android.camera.fragment.beauty.r
    public final void f() {
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_beauty_click";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.c(C3484b.a(this.f13751a), "attr_port");
        iVar.c(V.l(b()), "attr_value");
        iVar.c("click", "attr_trigger_mode");
        iVar.d();
    }

    @Override // com.android.camera.fragment.beauty.r
    public final boolean g() {
        return TextUtils.equals(SessionDescription.SUPPORTED_SDP_VERSION, ((b0.P) Z.a.a().v(b0.P.class)).getComponentValue(163));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0046  */
    @Override // com.android.camera.fragment.beauty.x, com.android.camera.fragment.beauty.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(int i10) {
        int i11;
        String str;
        String str2;
        int i12 = this.e;
        HashMap map = this.f13748g;
        a aVar = (a) map.get(this.f13751a);
        if (aVar != null) {
            String str3 = this.f13747f;
            str3.getClass();
            if (str3.equals("sub_filter")) {
                i11 = aVar.b;
            } else if (str3.equals("sub_makeup")) {
                i11 = aVar.f13750a;
            }
            str = this.f13747f;
            str.getClass();
            if (!str.equals("sub_filter")) {
                aVar.b = i10;
            } else if (str.equals("sub_makeup")) {
                aVar.f13750a = i10;
            }
            map.put(this.f13751a, aVar);
            str2 = this.f13751a;
            if (i11 == i10 || i10 == com.android.camera.data.data.h.p(str2)) {
                com.android.camera.data.data.j.m0(i12, str2);
                com.android.camera.data.data.h.l1(i12, i10, this.f13747f, this.f13749h);
                F.b(false);
            }
            return;
        }
        aVar = new a();
        i11 = 0;
        str = this.f13747f;
        str.getClass();
        if (!str.equals("sub_filter")) {
        }
        map.put(this.f13751a, aVar);
        str2 = this.f13751a;
        if (i11 == i10) {
        }
        com.android.camera.data.data.j.m0(i12, str2);
        com.android.camera.data.data.h.l1(i12, i10, this.f13747f, this.f13749h);
        F.b(false);
    }

    @Override // com.android.camera.fragment.beauty.x, com.android.camera.fragment.beauty.r
    public final int j() {
        return com.android.camera.data.data.h.q(this.f13751a, this.d);
    }

    @Override // com.android.camera.fragment.beauty.x, com.android.camera.fragment.beauty.r
    public final void l() {
        int iJ;
        int iJ2;
        Iterator it = this.f13752c.iterator();
        while (it.hasNext()) {
            String str = ((com.android.camera.data.data.w) it.next()).f12825c;
            if (TextUtils.isEmpty(str)) {
                iJ = 0;
                iJ2 = 0;
            } else {
                int i10 = this.e;
                S5.b bVar = this.d;
                iJ = com.android.camera.data.data.h.j(i10, "sub_makeup", str, bVar);
                iJ2 = com.android.camera.data.data.h.j(this.e, "sub_filter", str, bVar);
            }
            HashMap map = this.f13748g;
            a aVar = (a) map.get(str);
            if (aVar == null) {
                aVar = new a();
            }
            aVar.f13750a = iJ;
            aVar.b = iJ2;
            map.put(str, aVar);
        }
    }
}
