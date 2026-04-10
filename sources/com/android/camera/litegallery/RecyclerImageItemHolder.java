package com.android.camera.litegallery;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.android.camera.log.Log;
import m3.k;

/* JADX INFO: loaded from: classes2.dex */
public class RecyclerImageItemHolder extends RecyclerBaseItemHolder {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ImageView f15520f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ImageView f15521g;

    @Override // com.android.camera.litegallery.RecyclerBaseItemHolder, com.android.camera.litegallery.a.InterfaceC0215a
    public final void b() {
        super.b();
        this.f15520f.setImageBitmap(null);
    }

    @Override // com.android.camera.litegallery.RecyclerBaseItemHolder
    public final void c(a aVar) {
        super.c(aVar);
        b.g(aVar, this.f15520f);
        ImageView imageView = this.f15521g;
        int i10 = aVar.b;
        Drawable drawable = null;
        if (i10 == 0) {
            String str = k.f24036a;
        } else {
            drawable = k.b.get(i10, null);
        }
        imageView.setImageDrawable(drawable);
        imageView.setVisibility(drawable == null ? 4 : 0);
    }

    @Override // com.android.camera.litegallery.RecyclerBaseItemHolder
    public final void e() {
        StringBuilder sb2 = new StringBuilder("onViewRecycled mImageView: ");
        ImageView imageView = this.f15520f;
        sb2.append(imageView);
        Log.d(RecyclerBaseItemHolder.d, sb2.toString(), new Object[0]);
        imageView.setImageBitmap(null);
        super.e();
    }
}
