package com.android.camera.fragment.beauty;

import android.text.TextUtils;
import f0.C2304f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.android.camera.fragment.beauty.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1482a implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f13687a;
    public HashMap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f13688c;

    @Override // com.android.camera.fragment.beauty.r
    public final void E() {
    }

    @Override // com.android.camera.fragment.beauty.r
    public final List a() {
        return this.f13688c;
    }

    @Override // com.android.camera.fragment.beauty.r
    public final int b() {
        return 1;
    }

    @Override // com.android.camera.fragment.beauty.r
    public final void c() {
    }

    @Override // com.android.camera.fragment.beauty.r
    public final void d(S5.a aVar, boolean z4, boolean z7) {
        String str = this.f13687a;
        if (str == null || !str.equals(aVar.f8389c)) {
            String str2 = aVar.f8389c;
            this.f13687a = str2;
            ((C2304f) Z.a.i().v(C2304f.class)).setComponentValue(aVar.f8388a, str2);
            F.a(z4);
        }
    }

    @Override // com.android.camera.fragment.beauty.r
    public final String e() {
        return null;
    }

    @Override // com.android.camera.fragment.beauty.r
    public final void i(int i10) {
    }

    @Override // com.android.camera.fragment.beauty.r
    public final int j() {
        return 1;
    }

    @Override // com.android.camera.fragment.beauty.r
    public final void l() {
        Iterator it = this.f13688c.iterator();
        while (it.hasNext()) {
            String str = ((com.android.camera.data.data.w) it.next()).f12825c;
            this.b.put(str, Integer.valueOf(!TextUtils.isEmpty(str) ? com.android.camera.data.data.h.u(str) : 0));
        }
    }
}
