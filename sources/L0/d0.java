package L0;

import A.C0630u;
import A.C0644w3;
import M0.f;
import P5.C0998h;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.VectorDrawable;
import android.opengl.Matrix;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.Size;
import com.android.camera.log.Log;
import f6.AbstractC2337b;
import f6.C2341f;
import java.util.function.Function;
import java.util.function.Predicate;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f4576a = C3294f.b(2.18f);
    public static final Size b = new Size(1280, 720);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Size f4577c = new Size(1920, 1080);
    public static final Size d = new Size(1080, 1920);
    public static final Size e = new Size(720, 1280);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Size f4578f = new Size(90, 160);

    public static void a(float[] fArr, final A a10) {
        final float fFloatValue = ((Float) M0.f.f().f5072a.stream().filter(new W(1)).findFirst().map(new C0630u(9)).orElse(Float.valueOf(0.6f))).floatValue();
        float fFloatValue2 = ((Float) M0.f.f().f5072a.stream().filter(new Predicate() { // from class: L0.a0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((f.a) obj).f5073a == a10;
            }
        }).findFirst().map(new Function() { // from class: L0.b0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((f.a) obj).a() == EnumC0933z.b ? Float.valueOf(1.0f / fFloatValue) : Float.valueOf(1.0f);
            }
        }).orElse(Float.valueOf(1.0f))).floatValue();
        if (fFloatValue2 > 1.01f) {
            float f10 = 1.0f / fFloatValue2;
            float f11 = (1.0f - f10) / 2.0f;
            Matrix.translateM(fArr, 0, f11, f11, 0.0f);
            Matrix.scaleM(fArr, 0, f10, f10, 1.0f);
        }
    }

    public static int b(InterfaceC0915g interfaceC0915g, InterfaceC0915g interfaceC0915g2) {
        return Integer.compare((interfaceC0915g2.k().b * 4) + (interfaceC0915g2.q().b * 6), (interfaceC0915g.k().b * 4) + (interfaceC0915g.q().b * 6));
    }

    public static float[] c(EnumC0933z enumC0933z, A a10, C2341f c2341f, Rect rect) {
        float[] fArr = new float[16];
        Matrix.setIdentityM(fArr, 0);
        j(enumC0933z, fArr);
        a(fArr, a10);
        float fE = e(c2341f, rect);
        Matrix.translateM(fArr, 0, 0.0f, (1.0f - fE) / 2.0f, 0.0f);
        Matrix.scaleM(fArr, 0, 1.0f, fE, 1.0f);
        return fArr;
    }

    public static Bitmap d(Resources resources, int i10) {
        Drawable drawable = resources.getDrawable(i10, null);
        if (drawable instanceof BitmapDrawable) {
            return BitmapFactory.decodeResource(resources, i10);
        }
        if (drawable instanceof VectorDrawable) {
            VectorDrawable vectorDrawable = (VectorDrawable) drawable;
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(vectorDrawable.getIntrinsicWidth(), vectorDrawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            vectorDrawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            vectorDrawable.draw(canvas);
            bitmapCreateBitmap.setPremultiplied(true);
            return bitmapCreateBitmap;
        }
        if (!(drawable instanceof LayerDrawable)) {
            throw new IllegalArgumentException("unsupported drawable type");
        }
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
        drawable.setBounds(0, 0, canvas2.getWidth(), canvas2.getHeight());
        drawable.draw(canvas2);
        return bitmapCreateBitmap2;
    }

    public static float e(AbstractC2337b abstractC2337b, Rect rect) {
        float fA;
        int iD;
        if (abstractC2337b == null || rect.isEmpty()) {
            return 1.0f;
        }
        float fHeight = rect.height() / rect.width();
        if (abstractC2337b.d() > abstractC2337b.a()) {
            fA = abstractC2337b.d();
            iD = abstractC2337b.a();
        } else {
            fA = abstractC2337b.a();
            iD = abstractC2337b.d();
        }
        float f10 = fA / iD;
        if (fHeight > f10 - 0.01f) {
            return 1.0f;
        }
        return fHeight / f10;
    }

    public static Rect f(int i10) {
        Rect rect;
        boolean z4 = C3593b.f29847h;
        boolean zO0 = C3593b.C0436b.f29857a.o0();
        Ec.a.m();
        Rect rectH = C3294f.h(1);
        int i11 = C3294f.f28101g;
        int i12 = C3294f.f28100f;
        if (zO0) {
            rect = rectH.width() > rectH.height() ? new Rect(0, 0, rectH.height(), rectH.width()) : new Rect(0, 0, rectH.width(), rectH.height());
        } else if (i10 == 90) {
            rect = new Rect(i12 - rectH.bottom, rectH.left, i12 - rectH.top, rectH.right);
        } else if (i10 == 180) {
            rect = new Rect(i11 - rectH.right, i12 - rectH.bottom, i11 - rectH.left, i12 - rectH.top);
        } else {
            if (i10 != 270) {
                return rectH;
            }
            rect = new Rect(rectH.top, i11 - rectH.right, rectH.bottom, i11 - rectH.left);
        }
        return rect;
    }

    public static Bitmap g(boolean z4) {
        Ec.a.m();
        Rect rectP = C3290b.p(1);
        int iWidth = z4 ? rectP.width() : rectP.width() / 2;
        int iHeight = rectP.height() / 3;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iWidth, iHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setColor(-1);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        int i10 = f4576a;
        paint.setStrokeWidth(i10);
        float f10 = i10 / 2;
        float f11 = iHeight / 60;
        canvas.drawRoundRect(f10, f10, iWidth - r0, iHeight - r0, f11, f11, paint);
        return bitmapCreateBitmap;
    }

    public static RectF h(Rect rect, float f10, float f11) {
        return new RectF(rect.left / f10, rect.top / f11, rect.right / f10, rect.bottom / f11);
    }

    public static Bitmap i(int i10, String str) {
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(C3294f.b(13.09f));
        textPaint.setAntiAlias(true);
        textPaint.setColor(i10);
        textPaint.setTypeface(Typeface.create("mipro-regular", 0));
        textPaint.setShadowLayer(1.0f, 0.0f, 0.0f, Integer.MIN_VALUE);
        textPaint.setStrokeWidth(1.0f);
        textPaint.setStyle(Paint.Style.FILL_AND_STROKE);
        textPaint.setAntiAlias(true);
        StaticLayout staticLayout = new StaticLayout(str, textPaint, (int) textPaint.measureText(str), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) textPaint.measureText(str), C3294f.b(17.45f), Bitmap.Config.ARGB_8888);
        staticLayout.draw(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }

    public static void j(EnumC0933z enumC0933z, float[] fArr) {
        int iOrdinal = enumC0933z.ordinal();
        if (iOrdinal == 0) {
            Matrix.translateM(fArr, 0, 0.5f, 0.5f, 0.0f);
            F3.f fVarT = F3.f.T();
            int iU = C0998h.U(fVarT.O(fVarT.m()));
            Log.d("RenderUtil", C0644w3.i("orientation:", iU), new Object[0]);
            Matrix.rotateM(fArr, 0, iU, 0.0f, 0.0f, 1.0f);
            Matrix.translateM(fArr, 0, -0.5f, -0.5f, 0.0f);
            return;
        }
        if (iOrdinal == 1) {
            Matrix.translateM(fArr, 0, 0.5f, 0.5f, 0.0f);
            Matrix.rotateM(fArr, 0, 90.0f, 0.0f, 0.0f, 1.0f);
            Matrix.scaleM(fArr, 0, -1.0f, 1.0f, 1.0f);
            Matrix.translateM(fArr, 0, -0.5f, -0.5f, 0.0f);
            return;
        }
        if (iOrdinal != 2) {
            return;
        }
        Matrix.translateM(fArr, 0, 0.5f, 0.5f, 0.0f);
        Matrix.scaleM(fArr, 0, 1.0f, -1.0f, 1.0f);
        Matrix.translateM(fArr, 0, -0.5f, -0.5f, 0.0f);
    }
}
