package com.xiaomi.mimoji.common.bean;

import A.N;
import android.annotation.SuppressLint;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"ParcelCreator"})
public class MimojiBgItem extends MimojiItem {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f19363a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f19364c;
    public int d;
    public String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f19365f;

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MimojiBgInfo{, mIsSelected=");
        sb2.append(this.f19364c);
        sb2.append(", mBgId=");
        return N.h(sb2, this.d, '}');
    }
}
