package com.android.camera.data.observeable;

import A.P;
import A.W;
import android.annotation.SuppressLint;
import androidx.annotation.MainThread;
import com.xiaomi.microfilm.vlog.vv.v;
import h0.AbstractC2668c;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"WrongConstant"})
public final class d extends AbstractC2668c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RxData<Integer> f12839a = new RxData<>(1);
    public v b;

    public final v a(String str, String str2) {
        if (this.b == null) {
            v vVar = new v();
            vVar.d = new ArrayList();
            vVar.e = new ArrayList();
            vVar.b = str2;
            vVar.f19023a = vVar.b + "_" + System.currentTimeMillis();
            StringBuilder sbG = androidx.constraintlayout.core.a.g(str);
            sbG.append(vVar.f19023a);
            vVar.f19025f = sbG.toString();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(vVar.f19025f);
            String str3 = File.separator;
            vVar.f19026g = W.h(sb2, str3, "thumb");
            vVar.f19027h = P.f(new StringBuilder(), vVar.f19025f, str3, "thumb_new");
            vVar.f19028i = P.f(new StringBuilder(), vVar.f19025f, str3, "t");
            this.b = vVar;
        }
        return this.b;
    }

    @Override // h0.AbstractC2668c
    public final boolean achieveEndOfCycle() {
        RxData<Integer> rxData = this.f12839a;
        return ((Integer) rxData.b).intValue() == 8 || ((Integer) rxData.b).intValue() == 9;
    }

    public final int getCurrentState() {
        return ((Integer) this.f12839a.b).intValue();
    }

    @Override // h0.AbstractC2668c
    public final void rollbackData() {
        this.f12839a.c(1);
    }

    @MainThread
    public final void updateState(int i10) {
        this.f12839a.b(Integer.valueOf(i10));
        judge();
    }
}
