package com.android.camera.data.observeable;

import A.W;
import android.annotation.SuppressLint;
import androidx.annotation.MainThread;
import h0.AbstractC2668c;
import java.io.File;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class e extends AbstractC2668c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RxData<Integer> f12840a = new RxData<>(1);
    public com.xiaomi.microfilm.vlogpro.vp.a b;

    public final com.xiaomi.microfilm.vlogpro.vp.a a(String str, String str2) {
        if (this.b == null) {
            com.xiaomi.microfilm.vlogpro.vp.a aVar = new com.xiaomi.microfilm.vlogpro.vp.a();
            aVar.f19178f = 0;
            aVar.f19179g = new TreeMap<>();
            aVar.f19181i = -1;
            aVar.b = str2;
            aVar.f19176a = aVar.b + "_" + System.currentTimeMillis();
            StringBuilder sbG = androidx.constraintlayout.core.a.g(str);
            sbG.append(aVar.f19176a);
            aVar.f19177c = sbG.toString();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(aVar.f19177c);
            aVar.d = W.h(sb2, File.separator, "t");
            this.b = aVar;
        }
        return this.b;
    }

    @Override // h0.AbstractC2668c
    public final boolean achieveEndOfCycle() {
        RxData<Integer> rxData = this.f12840a;
        return ((Integer) rxData.b).intValue() == 11 || ((Integer) rxData.b).intValue() == 12;
    }

    @SuppressLint({"WrongConstant"})
    public final int getCurrentState() {
        return ((Integer) this.f12840a.b).intValue();
    }

    @Override // h0.AbstractC2668c
    public final void rollbackData() {
        this.f12840a.c(1);
    }

    @MainThread
    public final void updateState(int i10) {
        this.f12840a.b(Integer.valueOf(i10));
        judge();
    }
}
