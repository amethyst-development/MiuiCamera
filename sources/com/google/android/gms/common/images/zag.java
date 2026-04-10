package com.google.android.gms.common.images;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Asserts;
import com.google.android.gms.internal.base.zam;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zag {
    final zad zaa;
    protected int zab;

    public zag(Uri uri, int i10) {
        this.zab = 0;
        this.zaa = new zad(uri);
        this.zab = i10;
    }

    public abstract void zaa(@Nullable Drawable drawable, boolean z4, boolean z7, boolean z10);

    public final void zab(Context context, zam zamVar, boolean z4) {
        int i10 = this.zab;
        zaa(i10 != 0 ? context.getResources().getDrawable(i10) : null, z4, false, false);
    }

    public final void zac(Context context, Bitmap bitmap, boolean z4) {
        Asserts.checkNotNull(bitmap);
        zaa(new BitmapDrawable(context.getResources(), bitmap), false, false, true);
    }
}
