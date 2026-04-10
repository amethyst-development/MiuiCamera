package com.android.camera.module.video;

import A3.C0693i0;
import V3.c1;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int[] f15762a;

    public g(int[] iArr) {
        this.f15762a = iArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.t1()) {
            c1.impl().ifPresent(new C0693i0(this.f15762a, 12));
        }
    }
}
