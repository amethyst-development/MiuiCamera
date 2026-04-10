package com.android.camera.litegallery;

import A.S;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.android.camera.log.Log;
import com.android.camera.log.LogUtil;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"AppCompatCustomView"})
public class GalleryView extends ImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f15512a;

    static {
        String str = b.f15543a;
        f15512a = "LGal_".concat("GalleryView");
    }

    public GalleryView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        try {
            super.onDraw(canvas);
        } catch (RuntimeException e) {
            if (LogUtil.isDebugOsBuild()) {
                throw new RuntimeException("GalleryView: " + this + ", Exception: " + e.getMessage());
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        StringBuilder sb2 = new StringBuilder("setImageBitmap: ");
        sb2.append(this);
        sb2.append(", bm: ");
        sb2.append(bitmap);
        sb2.append(", call: ");
        Log.d(f15512a, S.g(2, sb2), new Object[0]);
    }
}
