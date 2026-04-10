package com.miui.extravideo.watermark.gles;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;

/* JADX INFO: loaded from: classes4.dex */
public class CanvasTexture {
    private float mBitmapScale;
    private Bitmap mBitmapToDraw;
    protected Canvas mCanvas;
    private final Bitmap.Config mConfig = Bitmap.Config.ARGB_8888;
    private int mHeight;
    private int mPaddingX;
    private int mPaddingY;
    private String mStrToDraw;
    private int mWidth;

    public CanvasTexture(int i10, int i11) {
        this.mWidth = i10;
        this.mHeight = i11;
    }

    public Bitmap getBitmap() {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.mWidth, this.mHeight, this.mConfig);
        this.mCanvas = new Canvas(bitmapCreateBitmap);
        if (this.mStrToDraw != null) {
            Paint paint = new Paint();
            paint.setARGB(255, 255, 255, 0);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setAntiAlias(true);
            paint.setTextSize(50.0f);
            this.mCanvas.drawText(this.mStrToDraw, this.mWidth / 2, this.mHeight / 2, paint);
        }
        if (this.mBitmapToDraw != null) {
            new Paint();
            Matrix matrix = new Matrix();
            float f10 = this.mBitmapScale;
            matrix.postScale(f10, f10);
            matrix.postTranslate(this.mPaddingX, (this.mHeight - ((int) (this.mBitmapToDraw.getHeight() * this.mBitmapScale))) - this.mPaddingY);
            this.mCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
            this.mCanvas.drawBitmap(this.mBitmapToDraw, matrix, new Paint(2));
        }
        return bitmapCreateBitmap;
    }

    public void setBitmap(Bitmap bitmap, int i10, int i11, float f10) {
        this.mBitmapToDraw = bitmap;
        this.mPaddingX = i10;
        this.mPaddingY = i11;
        this.mBitmapScale = f10;
    }

    public void setText(String str) {
        this.mStrToDraw = str;
    }
}
