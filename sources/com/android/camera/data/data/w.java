package com.android.camera.data.data;

import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;

/* JADX INFO: loaded from: classes.dex */
public final class w<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @DrawableRes
    public int f12824a;

    @StringRes
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f12825c;
    public boolean d;
    public final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f12826f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f12827g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public w(@DrawableRes int i10, @StringRes int i11, String str) {
        this.f12824a = i10;
        this.b = i11;
        this.f12825c = str;
    }

    public w(String str, @StringRes int i10, int i11) {
        this.b = i10;
        this.e = i11;
        this.f12826f = str;
    }

    public w() {
        this.b = -1;
        this.e = -1;
        this.f12826f = "pref_beautify_empty";
    }
}
