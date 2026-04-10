package Tc;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.BitmapTransformation;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes6.dex */
public final class x extends BitmapTransformation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8619a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8620c;
    public final a d;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f8621a;
        public static final /* synthetic */ a[] b;

        static {
            a aVar = new a("ALL", 0);
            f8621a = aVar;
            b = new a[]{aVar, new a("TOP_LEFT", 1), new a("TOP_RIGHT", 2), new a("BOTTOM_LEFT", 3), new a("BOTTOM_RIGHT", 4), new a("TOP", 5), new a("BOTTOM", 6), new a("LEFT", 7), new a("RIGHT", 8), new a("OTHER_TOP_LEFT", 9), new a("OTHER_TOP_RIGHT", 10), new a("OTHER_BOTTOM_LEFT", 11), new a("OTHER_BOTTOM_RIGHT", 12), new a("DIAGONAL_FROM_TOP_LEFT", 13), new a("DIAGONAL_FROM_TOP_RIGHT", 14)};
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) b.clone();
        }
    }

    public x() {
        a aVar = a.f8621a;
        this.f8619a = 10;
        this.b = 20;
        this.f8620c = 1;
        this.d = aVar;
    }

    @Override // com.bumptech.glide.load.Key
    public final boolean equals(Object obj) {
        if (obj instanceof x) {
            x xVar = (x) obj;
            if (xVar.f8619a == this.f8619a && xVar.b == this.b && xVar.f8620c == this.f8620c && xVar.d == this.d) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.load.Key
    public final int hashCode() {
        return (this.d.ordinal() * 10) + (this.f8620c * 100) + (this.b * 1000) + (this.f8619a * 10000) + 425235636;
    }

    public final String toString() {
        return "RoundedTransformation(radius=" + this.f8619a + ", margin=" + this.f8620c + ", diameter=" + this.b + ", cornerType=" + this.d.name() + ")";
    }

    @Override // com.bumptech.glide.load.resource.bitmap.BitmapTransformation
    public final Bitmap transform(BitmapPool bitmapPool, Bitmap bitmap, int i10, int i11) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap bitmap2 = bitmapPool.get(width, height, Bitmap.Config.ARGB_8888);
        bitmap2.setHasAlpha(true);
        Canvas canvas = new Canvas(bitmap2);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(bitmap, tileMode, tileMode));
        float f10 = width;
        float f11 = height;
        int i12 = this.f8620c;
        float f12 = i12;
        float f13 = f10 - f12;
        float f14 = f11 - f12;
        int iOrdinal = this.d.ordinal();
        int i13 = this.b;
        int i14 = this.f8619a;
        switch (iOrdinal) {
            case 0:
                float f15 = i14;
                canvas.drawRoundRect(new RectF(f12, f12, f13, f14), f15, f15, paint);
                return bitmap2;
            case 1:
                float f16 = i13 + i12;
                RectF rectF = new RectF(f12, f12, f16, f16);
                float f17 = i14;
                canvas.drawRoundRect(rectF, f17, f17, paint);
                float f18 = i12 + i14;
                canvas.drawRect(new RectF(f12, f18, f18, f14), paint);
                canvas.drawRect(new RectF(f18, f12, f13, f14), paint);
                return bitmap2;
            case 2:
                RectF rectF2 = new RectF(f13 - i13, f12, f13, i13 + i12);
                float f19 = i14;
                canvas.drawRoundRect(rectF2, f19, f19, paint);
                float f20 = f13 - f19;
                canvas.drawRect(new RectF(f12, f12, f20, f14), paint);
                canvas.drawRect(new RectF(f20, i12 + i14, f13, f14), paint);
                return bitmap2;
            case 3:
                float f21 = f14 - i13;
                float f22 = i13 + i12;
                RectF rectF3 = new RectF(f12, f21, f22, f14);
                float f23 = i14;
                canvas.drawRoundRect(rectF3, f23, f23, paint);
                canvas.drawRect(new RectF(f12, f12, f22, f14 - f23), paint);
                canvas.drawRect(new RectF(i12 + i14, f12, f13, f14), paint);
                return bitmap2;
            case 4:
                float f24 = i13;
                float f25 = i14;
                canvas.drawRoundRect(new RectF(f13 - f24, f14 - f24, f13, f14), f25, f25, paint);
                float f26 = f13 - f25;
                canvas.drawRect(new RectF(f12, f12, f26, f14), paint);
                canvas.drawRect(new RectF(f26, f12, f13, f14 - f25), paint);
                return bitmap2;
            case 5:
                RectF rectF4 = new RectF(f12, f12, f13, i13 + i12);
                float f27 = i14;
                canvas.drawRoundRect(rectF4, f27, f27, paint);
                canvas.drawRect(new RectF(f12, i12 + i14, f13, f14), paint);
                return bitmap2;
            case 6:
                float f28 = i14;
                canvas.drawRoundRect(new RectF(f12, f14 - i13, f13, f14), f28, f28, paint);
                canvas.drawRect(new RectF(f12, f12, f13, f14 - f28), paint);
                return bitmap2;
            case 7:
                RectF rectF5 = new RectF(f12, f12, i13 + i12, f14);
                float f29 = i14;
                canvas.drawRoundRect(rectF5, f29, f29, paint);
                canvas.drawRect(new RectF(i12 + i14, f12, f13, f14), paint);
                return bitmap2;
            case 8:
                float f30 = i14;
                canvas.drawRoundRect(new RectF(f13 - i13, f12, f13, f14), f30, f30, paint);
                canvas.drawRect(new RectF(f12, f12, f13 - f30, f14), paint);
                return bitmap2;
            case 9:
                float f31 = i13;
                float f32 = i14;
                canvas.drawRoundRect(new RectF(f12, f14 - f31, f13, f14), f32, f32, paint);
                canvas.drawRoundRect(new RectF(f13 - f31, f12, f13, f14), f32, f32, paint);
                canvas.drawRect(new RectF(f12, f12, f13 - f32, f14 - f32), paint);
                return bitmap2;
            case 10:
                float f33 = i14;
                canvas.drawRoundRect(new RectF(f12, f12, i12 + i13, f14), f33, f33, paint);
                canvas.drawRoundRect(new RectF(f12, f14 - i13, f13, f14), f33, f33, paint);
                canvas.drawRect(new RectF(i12 + i14, f12, f13, f14 - f33), paint);
                return bitmap2;
            case 11:
                float f34 = i14;
                canvas.drawRoundRect(new RectF(f12, f12, f13, i12 + i13), f34, f34, paint);
                canvas.drawRoundRect(new RectF(f13 - i13, f12, f13, f14), f34, f34, paint);
                canvas.drawRect(new RectF(f12, i12 + i14, f13 - f34, f14), paint);
                return bitmap2;
            case 12:
                float f35 = i13 + i12;
                float f36 = i14;
                canvas.drawRoundRect(new RectF(f12, f12, f13, f35), f36, f36, paint);
                canvas.drawRoundRect(new RectF(f12, f12, f35, f14), f36, f36, paint);
                float f37 = i12 + i14;
                canvas.drawRect(new RectF(f37, f37, f13, f14), paint);
                return bitmap2;
            case 13:
                float f38 = i12 + i13;
                float f39 = i14;
                canvas.drawRoundRect(new RectF(f12, f12, f38, f38), f39, f39, paint);
                float f40 = i13;
                float f41 = f13 - f40;
                canvas.drawRoundRect(new RectF(f41, f14 - f40, f13, f14), f39, f39, paint);
                canvas.drawRect(new RectF(f12, i12 + i14, f41, f14), paint);
                canvas.drawRect(new RectF(f38, f12, f13, f14 - f39), paint);
                return bitmap2;
            case 14:
                float f42 = i13;
                float f43 = i13 + i12;
                float f44 = i14;
                canvas.drawRoundRect(new RectF(f13 - f42, f12, f13, f43), f44, f44, paint);
                canvas.drawRoundRect(new RectF(f12, f14 - f42, f43, f14), f44, f44, paint);
                canvas.drawRect(new RectF(f12, f12, f13 - f44, f14 - f44), paint);
                float f45 = i12 + i14;
                canvas.drawRect(new RectF(f45, f45, f13, f14), paint);
                return bitmap2;
            default:
                float f46 = i14;
                canvas.drawRoundRect(new RectF(f12, f12, f13, f14), f46, f46, paint);
                return bitmap2;
        }
    }

    @Override // com.bumptech.glide.load.Key
    public final void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
    }
}
