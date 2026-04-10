package com.android.camera.data.observeable;

import android.annotation.SuppressLint;
import androidx.annotation.MainThread;
import h0.AbstractC2668c;

/* JADX INFO: loaded from: classes.dex */
public final class a extends AbstractC2668c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RxData<Integer> f12836a = new RxData<>(0);
    public long b;

    @Override // h0.AbstractC2668c
    public final boolean achieveEndOfCycle() {
        return false;
    }

    @SuppressLint({"WrongConstant"})
    public final int getCurrentState() {
        return ((Integer) this.f12836a.b).intValue();
    }

    @Override // h0.AbstractC2668c
    public final void rollbackData() {
        this.f12836a.c(0);
    }

    @MainThread
    public final void updateState(int i10) {
        this.f12836a.b(Integer.valueOf(i10));
        judge();
    }
}
