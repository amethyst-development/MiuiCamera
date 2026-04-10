package ve;

import We.s;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import androidx.annotation.ColorInt;

/* JADX INFO: renamed from: ve.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public class C3508a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29376a;
    public final Paint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f29377c;
    public final C0419a d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f29378f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f29379g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f29380h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public b f29381i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f29382j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Matrix f29383k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final RectF f29384l;

    /* JADX INFO: renamed from: ve.a$a, reason: collision with other inner class name */
    public static final class C0419a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f29385a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f29386c;
        public int d;
        public int e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C3508a() {
        this(0);
    }

    public static Bitmap j(C3508a c3508a, Bitmap bitmap, ColorSpace colorSpace, int i10, int i11, int i12) {
        if ((i12 & 1) != 0) {
            bitmap = null;
        }
        if ((i12 & 2) != 0) {
            colorSpace = null;
        }
        if ((i12 & 4) != 0) {
            i10 = 0;
        }
        if ((i12 & 8) != 0) {
            i11 = 0;
        }
        c3508a.getClass();
        c3508a.i(i10, i11);
        c3508a.g(c3508a.f29379g, c3508a.f29380h);
        if (bitmap == null) {
            int i13 = c3508a.f29379g;
            int i14 = c3508a.f29380h;
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            if (colorSpace == null) {
                colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
                kotlin.jvm.internal.l.e(colorSpace, "get(ColorSpace.Named.SRGB)");
            }
            bitmap = Bitmap.createBitmap(i13, i14, config, true, colorSpace);
            kotlin.jvm.internal.l.e(bitmap, "createBitmap(width, heig…t(ColorSpace.Named.SRGB))");
        }
        Pe.a aVar = new Pe.a();
        aVar.f7934a = new Canvas(bitmap);
        c3508a.b(aVar, "");
        c3508a.a(aVar, "");
        return bitmap;
    }

    public static /* synthetic */ C3508a l(C3508a c3508a, int i10, int i11, int i12, int i13, int i14, int i15) {
        if ((i15 & 1) != 0) {
            i10 = -999;
        }
        if ((i15 & 2) != 0) {
            i11 = -999;
        }
        if ((i15 & 4) != 0) {
            i12 = -999;
        }
        if ((i15 & 8) != 0) {
            i13 = -999;
        }
        if ((i15 & 16) != 0) {
            i14 = -999;
        }
        return c3508a.k(i10, i11, i12, i13, i14);
    }

    public static void n(e eVar, int i10, Bitmap bitmap) {
        b bVar = new b();
        bVar.f29387a = i10;
        bVar.b = bitmap;
        bVar.f29388c = null;
        eVar.f29381i = bVar;
    }

    public void a(Pe.a aVar, String requestLayerGroup) {
        kotlin.jvm.internal.l.f(requestLayerGroup, "requestLayerGroup");
        h(requestLayerGroup);
    }

    public final void b(Pe.a aVar, String layerGroup) {
        s sVar;
        kotlin.jvm.internal.l.f(layerGroup, "layerGroup");
        if (h(layerGroup)) {
            int i10 = this.f29381i.f29387a;
            int i11 = (-16777216) & i10;
            Canvas canvas = (Canvas) aVar.f7934a;
            if (i11 != 0) {
                canvas.drawColor(i10);
            }
            Bitmap bitmap = this.f29381i.b;
            if (bitmap != null) {
                RectF rectF = this.f29384l;
                rectF.set(0.0f, 0.0f, this.f29379g, this.f29380h);
                BitmapShader bitmapShader = this.f29381i.f29388c;
                Paint paint = this.b;
                if (bitmapShader != null) {
                    float fMin = Math.min(this.f29379g, this.f29380h) / 1080.0f;
                    Matrix matrix = this.f29383k;
                    matrix.setScale(fMin, fMin);
                    bitmapShader.setLocalMatrix(matrix);
                    paint.setShader(bitmapShader);
                    paint.setFilterBitmap(false);
                    paint.setAntiAlias(false);
                    canvas.drawRect(rectF.left, rectF.top, this.f29379g, this.f29380h, paint);
                    sVar = s.f9920a;
                } else {
                    sVar = null;
                }
                if (sVar == null) {
                    aVar.e(bitmap, null, rectF, paint);
                }
            }
        }
    }

    public C3508a c(String str) {
        if (kotlin.jvm.internal.l.a(this.f29376a, str)) {
            return this;
        }
        return null;
    }

    public final int d() {
        return this.f29378f + this.f29380h;
    }

    public final Rect e() {
        e eVar = this.f29377c;
        if (eVar == null) {
            int i10 = this.e;
            return new Rect(i10, this.f29378f, this.f29379g + i10, d());
        }
        Rect rectE = eVar.e();
        int i11 = this.e;
        int i12 = rectE.left;
        return new Rect(i11 + i12, this.f29378f + rectE.top, i11 + this.f29379g + i12, d() + rectE.top);
    }

    public Size f() {
        return new Size(0, 0);
    }

    public void g(int i10, int i11) {
    }

    public final boolean h(String str) {
        if (str == null || str.length() == 0) {
            return true;
        }
        String str2 = this.f29382j;
        if (str2.length() == 0) {
            return true;
        }
        return kotlin.jvm.internal.l.a(str2, str);
    }

    public final void i(int i10, int i11) {
        Size sizeF = f();
        C0419a c0419a = this.d;
        int i12 = c0419a.f29385a;
        int i13 = c0419a.b;
        if (i12 != -2) {
            i10 = i12 < 0 ? sizeF.getWidth() : i12;
        }
        if (i13 != -2) {
            i11 = i13 < 0 ? sizeF.getHeight() : i13;
        }
        if (c0419a.f29385a == -3 && sizeF.getHeight() > 0) {
            i10 = (sizeF.getWidth() * i11) / sizeF.getHeight();
        }
        if (c0419a.b == -3 && sizeF.getWidth() > 0) {
            i11 = (sizeF.getHeight() * i10) / sizeF.getWidth();
        }
        this.f29379g = i10;
        this.f29380h = i11;
    }

    public C3508a k(int i10, int i11, int i12, int i13, int i14) {
        C0419a c0419a = this.d;
        if (i10 != -999) {
            c0419a.f29385a = i10;
        }
        if (i11 != -999) {
            c0419a.b = i11;
        }
        if (i12 != -999) {
            c0419a.f29386c = i12;
        }
        if (i13 != -999) {
            c0419a.d = i13;
        }
        if (i14 != -999) {
            c0419a.e = i14;
        }
        return this;
    }

    public C3508a m(@ColorInt int i10) {
        b bVar = new b();
        bVar.f29387a = i10;
        this.f29381i = bVar;
        return this;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0002: CONSTRUCTOR ("") A[MD:(java.lang.String):void (m)] (LINE:2) call: ve.a.<init>(java.lang.String):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ C3508a(int i10) {
        this("");
    }

    public C3508a(String id2) {
        kotlin.jvm.internal.l.f(id2, "id");
        this.f29376a = id2;
        Paint paint = new Paint();
        paint.setFilterBitmap(true);
        paint.setAntiAlias(true);
        this.b = paint;
        C0419a c0419a = new C0419a();
        c0419a.f29385a = -1;
        c0419a.b = -1;
        c0419a.f29386c = 5;
        c0419a.d = 0;
        c0419a.e = 0;
        this.d = c0419a;
        this.f29381i = new b();
        this.f29382j = "";
        this.f29383k = new Matrix();
        this.f29384l = new RectF();
    }
}
