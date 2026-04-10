package com.android.camera;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.android.camera.log.Log;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class a extends Single<Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Camera f12755a;

    public a(Camera camera) {
        this.f12755a = camera;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super Bitmap> singleObserver) {
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(new File(this.f12755a.getFilesDir(), "blur.jpg").getAbsolutePath());
        Log.d("ActivityBase", "showBlurCover: blur bitmap from user blur file, and bitmap is ".concat(bitmapDecodeFile == null ? "null." : "not null."), new Object[0]);
        singleObserver.onSuccess(bitmapDecodeFile);
    }
}
