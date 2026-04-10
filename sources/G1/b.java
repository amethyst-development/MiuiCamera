package G1;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f2977a;
        public static final a b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f2978c;
        public static final /* synthetic */ a[] d;

        static {
            a aVar = new a("YELLOW", 0);
            f2977a = aVar;
            a aVar2 = new a("MAGENTA", 1);
            b = aVar2;
            a aVar3 = new a("CYAN", 2);
            f2978c = aVar3;
            d = new a[]{aVar, aVar2, aVar3};
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) d.clone();
        }
    }

    public static Bitmap a(Bitmap bitmap, a aVar) {
        int iArgb;
        if (aVar == a.f2978c) {
            return b(60, bitmap);
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int[] iArr = new int[width * height];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        for (int i10 = 0; i10 < height; i10++) {
            for (int i11 = 0; i11 < width; i11++) {
                int i12 = (width * i10) + i11;
                int i13 = iArr[i12];
                int iBlue = Color.blue(i13);
                int iGreen = Color.green(i13);
                if (aVar == a.f2977a) {
                    iArgb = Color.argb(97, 224, 224, (int) (iBlue * 0.05f));
                } else {
                    if (aVar != a.b) {
                        throw new IllegalArgumentException("Unknown mask type " + aVar);
                    }
                    iArgb = Color.argb(97, 255, (int) (iGreen * 0.18f), (int) (iBlue * 0.46f));
                }
                iArr[i12] = iArgb;
            }
        }
        bitmapCreateBitmap.setPixels(iArr, 0, width, 0, 0, width, height);
        return bitmapCreateBitmap;
    }

    public static Bitmap b(int i10, Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Paint paint = new Paint();
        paint.setColor(-1);
        paint.setAlpha(i10);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        canvas.drawRect(0.0f, 0.0f, width, height, paint);
        return bitmapCreateBitmap;
    }

    public static Bitmap c(Bitmap bitmap, int i10, int i11) {
        float fMin = Math.min(i10 / bitmap.getWidth(), i11 / bitmap.getHeight());
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Matrix matrix = new Matrix();
        matrix.setScale(fMin, fMin);
        canvas.drawBitmap(bitmap, matrix, new Paint());
        return bitmapCreateBitmap;
    }
}
