package com.android.camera.imagecrop;

import A.X;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.android.camera.log.Log;
import com.faceunity.toolbox.media.FUMediaConstants;
import com.github.chrisbanes.photoview.PhotoView;
import f3.C2330c;
import f3.GestureDetectorOnDoubleTapListenerC2328a;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public class CropView extends PhotoView {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f15431c;
    public final RectF d;
    public final Paint e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f15432f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f15433g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final PorterDuffXfermode f15434h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f15435i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f15436j;

    public CropView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f15435i = false;
        this.f15436j = true;
        this.d = new RectF();
        this.f15431c = getResources().getDimensionPixelSize(C2330c.circle_image_crop_radius);
        Paint paint = new Paint();
        this.f15432f = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.f15432f.setStrokeWidth(3.0f);
        this.f15432f.setAntiAlias(true);
        this.f15432f.setColor(-1);
        Paint paint2 = new Paint();
        this.e = paint2;
        paint2.setAntiAlias(true);
        Paint paint3 = new Paint();
        this.f15433g = paint3;
        paint3.setColor(-1728053248);
        this.f15434h = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
    }

    public static Bitmap a(Bitmap bitmap) {
        try {
            int width = bitmap.getWidth();
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, width, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            canvas.drawCircle(width / 2, width / 2, width / 2, paint);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
            return bitmapCreateBitmap;
        } catch (Exception unused) {
            return bitmap;
        }
    }

    public final int b(Uri uri) {
        int iMax = 1;
        try {
            InputStream inputStreamOpenInputStream = getContext().getContentResolver().openInputStream(uri);
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
                int i10 = options.outHeight;
                iMax = Math.max(options.outWidth / C3294f.f28104j, i10 / C3294f.f28105k);
                if (inputStreamOpenInputStream != null) {
                    inputStreamOpenInputStream.close();
                }
            } finally {
            }
        } catch (IOException e) {
            Log.e("CropView", X.h(e, new StringBuilder("getInSampleSize exception: ")), new Object[0]);
        }
        return iMax;
    }

    public Uri getCropImageUri() {
        Bitmap cropRectImage = getCropRectImage();
        OutputStream outputStreamOpenOutputStream = null;
        if (cropRectImage == null) {
            return null;
        }
        Uri uriFromFile = Uri.fromFile(new File(getContext().getCacheDir(), "crop" + System.currentTimeMillis() + FUMediaConstants.IMAGE_FORMAT_PNG));
        if (uriFromFile == null) {
            return null;
        }
        try {
            try {
                outputStreamOpenOutputStream = getContext().getContentResolver().openOutputStream(uriFromFile);
                if (outputStreamOpenOutputStream != null) {
                    a(cropRectImage).compress(Bitmap.CompressFormat.PNG, 100, outputStreamOpenOutputStream);
                }
                if (outputStreamOpenOutputStream != null) {
                    try {
                        outputStreamOpenOutputStream.close();
                    } catch (IOException e) {
                        Log.d("CropView", X.h(e, new StringBuilder("getCropImageUri: ")), new Object[0]);
                    }
                }
            } catch (IOException e2) {
                Log.e("CropView", "Open Image fail: " + uriFromFile, e2);
                if (outputStreamOpenOutputStream != null) {
                    try {
                        outputStreamOpenOutputStream.close();
                    } catch (IOException e4) {
                        Log.d("CropView", X.h(e4, new StringBuilder("getCropImageUri: ")), new Object[0]);
                    }
                }
            }
            return uriFromFile;
        } catch (Throwable th2) {
            if (outputStreamOpenOutputStream != null) {
                try {
                    outputStreamOpenOutputStream.close();
                } catch (IOException e7) {
                    Log.d("CropView", X.h(e7, new StringBuilder("getCropImageUri: ")), new Object[0]);
                }
            }
            throw th2;
        }
    }

    public Bitmap getCropRectImage() {
        this.f15435i = true;
        destroyDrawingCache();
        setDrawingCacheEnabled(true);
        buildDrawingCache();
        Bitmap drawingCache = getDrawingCache();
        this.f15435i = false;
        if (drawingCache == null) {
            return null;
        }
        RectF rectF = this.d;
        return Bitmap.createBitmap(drawingCache, (int) rectF.left, (int) rectF.top, (int) rectF.width(), (int) this.d.height());
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f15436j) {
            float f10 = this.f15431c * 2.0f;
            this.d.left = (getWidth() - f10) / 2.0f;
            this.d.top = (getHeight() - f10) / 2.0f;
            RectF rectF = this.d;
            rectF.right = rectF.left + f10;
            rectF.bottom = rectF.top + f10;
            int width = (int) ((getWidth() / 2.0f) - this.f15431c);
            int height = (int) ((getHeight() / 2.0f) - this.f15431c);
            setPadding(width, height, width, height);
            setScaleType(ImageView.ScaleType.CENTER_CROP);
            setOnDoubleTapListener(new GestureDetectorOnDoubleTapListenerC2328a());
            this.f15436j = false;
        }
        if (this.f15435i) {
            return;
        }
        canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.f15433g);
        this.e.setXfermode(this.f15434h);
        canvas.drawCircle(this.d.centerX(), this.d.centerY(), this.f15431c, this.e);
        canvas.drawCircle(this.d.centerX(), this.d.centerY(), this.f15431c, this.f15432f);
    }
}
