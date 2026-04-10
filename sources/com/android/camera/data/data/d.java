package com.android.camera.data.data;

import A.N;
import A.W;
import android.text.TextUtils;
import androidx.annotation.DrawableRes;
import androidx.annotation.PluralsRes;
import androidx.annotation.RawRes;
import androidx.annotation.StringRes;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.xiaomi.camera.basic.Global;

/* JADX INFO: loaded from: classes.dex */
@JacocoForceIgnore
public final class d {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f12791A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f12792a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @DrawableRes
    public int f12793c;

    @DrawableRes
    public int d;

    @DrawableRes
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @DrawableRes
    public int f12794f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @DrawableRes
    public int f12795g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @RawRes
    public int f12796h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @DrawableRes
    public int f12797i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @DrawableRes
    public int f12798j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @StringRes
    public int f12799k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @StringRes
    public int f12800l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @StringRes
    public int f12801m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f12802n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @PluralsRes
    public int f12803o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f12804p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f12805q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f12806r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f12807s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f12808t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f12809u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f12810v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public String f12811w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f12812x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f12813y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f12814z;

    public final String toString() {
        String string;
        b bVar = this.f12792a;
        string = "null";
        if (bVar == null) {
            if (!TextUtils.isEmpty(this.f12802n)) {
                string = this.f12802n;
            } else if (this.f12799k != -1) {
                string = Global.getApplication().getString(this.f12799k);
            }
            return W.h(N.i("ComponentDataItem{mDisplayName='", string, "'mValue='"), this.f12804p, "'}");
        }
        StringBuilder sbI = N.i("CloudDataItem{mDisplayName='", TextUtils.isEmpty(bVar.f12785g) ? "null" : bVar.f12785g, "'mValue='");
        sbI.append(this.f12804p);
        sbI.append("'mNewImgUrl='");
        sbI.append(bVar.f12783c);
        sbI.append("'mDownloadState='");
        sbI.append(bVar.f12782a);
        sbI.append("'mStringResUrl='");
        sbI.append(bVar.b);
        sbI.append("'mDisplayNameId='");
        sbI.append(bVar.d);
        sbI.append("'mImgUrl='");
        sbI.append(bVar.e);
        sbI.append("'mResUrl='");
        sbI.append(bVar.f12784f);
        sbI.append("'mFilterType='");
        sbI.append(bVar.f12787i);
        sbI.append("'mInitValue='");
        return W.h(sbI, bVar.f12786h, "'}");
    }
}
