package f6;

import A.B2;
import A.W;
import A3.H2;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Size;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.C;

/* JADX INFO: renamed from: f6.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2340e extends AbstractC2339d {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f22012n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f22013o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Drawable f22014p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Size f22015q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Size f22016r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final String f22017s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final TextPaint f22018t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final String f22019u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final TextPaint f22020v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final float f22021w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final boolean f22009x = H2.l(Wb.f.b("ro.miui.ui.font.mi_font_path", "system/fonts/MiLanProVF.ttf"));

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final Size f22010y = new Size(169, 40);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final Size f22011z = new Size(128, 44);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final Size f22008A = new Size(107, 44);

    public C2340e(int i10, int i11, boolean z4, boolean z7, float f10, Drawable drawable, Size size, Size size2, String str, TextPaint textPaint, String str2, TextPaint textPaint2) {
        super(i10, i11);
        this.f22012n = z4;
        this.f22013o = z7;
        this.f22021w = f10;
        this.f22014p = drawable;
        this.f22015q = size;
        this.f22016r = size2;
        this.f22017s = str;
        this.f22018t = textPaint;
        this.f22019u = str2;
        this.f22020v = textPaint2;
    }

    public static TextPaint p(Typeface typeface, float f10, float f11) {
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(f10);
        textPaint.setColor(-1);
        textPaint.setTypeface(typeface);
        textPaint.setShadowLayer(1.0f, 0.0f, 0.0f, Integer.MIN_VALUE);
        textPaint.setStyle(Paint.Style.FILL);
        textPaint.setLetterSpacing(f11);
        return textPaint;
    }

    public static Typeface q() {
        String str = Ae.c.f920a;
        return Ae.c.a(0, Ae.c.f920a, "'wght' 305", C.SANS_SERIF_NAME);
    }

    public static C2340e r(Drawable drawable, String str, float f10, boolean z4, String str2, String str3) {
        Typeface typefaceA;
        float width;
        int height;
        String str4;
        C2340e c2340e;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i10 = Ae.a.f918a;
        if ("Redmi".equalsIgnoreCase(str2)) {
            String str5 = Ae.c.f920a;
            typefaceA = Ae.c.a(0, Ae.c.f920a, "'wght' 420", "sans-serif-medium");
        } else if ("POCO".equalsIgnoreCase(str2)) {
            String str6 = Ae.c.f920a;
            typefaceA = Ae.c.a(1, Ae.c.f920a, "'wght' 600", "sans-serif-medium");
        } else {
            String str7 = Ae.c.f920a;
            typefaceA = Ae.c.a(1, Ae.c.f920a, "'wght' 520", "sans-serif-medium");
        }
        TextPaint textPaintP = p(typefaceA, 76.0f * f10, 0.0f);
        Paint.FontMetricsInt fontMetricsInt = textPaintP.getFontMetricsInt();
        int iCeil = (int) Math.ceil(textPaintP.measureText(str3));
        int i11 = fontMetricsInt.descent - fontMetricsInt.ascent;
        Size size = new Size(iCeil, i11);
        Log.i("DeviceWaterMarkTexture", B2.e(iCeil, i11, "newInstance: productSize = ", "x"), new Object[0]);
        float f11 = ("Redmi".equalsIgnoreCase(str2) ? 88.0f : 86.0f) * f10;
        float f12 = i11;
        if (f11 > f12) {
            f11 = f12;
        }
        if ("Redmi".equalsIgnoreCase(str2)) {
            width = r0.getWidth() * f11;
            height = f22011z.getHeight();
        } else if ("POCO".equalsIgnoreCase(str2)) {
            width = r0.getWidth() * f11;
            height = f22008A.getHeight();
        } else {
            width = r0.getWidth() * f11;
            height = f22010y.getHeight();
        }
        Size size2 = new Size((int) (width / height), (int) f11);
        int width2 = size2.getWidth();
        int height2 = size2.getHeight();
        Log.i("DeviceWaterMarkTexture", B2.e(width2, height2, "newInstance: logoSize = ", "x"), new Object[0]);
        int i12 = width2 + iCeil;
        int iMax = Math.max(height2, i11);
        Log.i("DeviceWaterMarkTexture", B2.e(i12, iMax, "newInstance: the size of the watermark on a row of devices = ", "x"), new Object[0]);
        if (TextUtils.isEmpty(str)) {
            str4 = "DeviceWaterMarkTexture";
            c2340e = new C2340e(i12, iMax, true, z4, f10, drawable, size2, size, str3, textPaintP, str, textPaintP);
        } else {
            TextPaint textPaintP2 = p(q(), 74.0f * f10, 0.09f);
            Paint.FontMetricsInt fontMetricsInt2 = textPaintP2.getFontMetricsInt();
            int iCeil2 = (int) Math.ceil(textPaintP2.measureText(str));
            int i13 = fontMetricsInt2.descent - fontMetricsInt2.ascent;
            str4 = "DeviceWaterMarkTexture";
            Log.i(str4, B2.e(iCeil2, i13, "newInstance: customSize = ", "x"), new Object[0]);
            int iMax2 = Math.max(i12, iCeil2);
            int i14 = iMax + ((int) ((f22009x ? 12 : 28) * f10)) + i13;
            Log.i(str4, B2.e(iMax2, i14, "newInstance: the size of the watermark on the two rows of devices = ", "x"), new Object[0]);
            c2340e = new C2340e(iMax2, i14, false, z4, f10, drawable, size2, size, str3, textPaintP, str, textPaintP2);
        }
        Log.d(str4, W.a(jCurrentTimeMillis, "ms", new StringBuilder("newInstance: cost = ")), new Object[0]);
        return c2340e;
    }

    @Override // f6.AbstractC2339d
    public final void n(Canvas canvas, Bitmap bitmap) {
        Log.d("DeviceWaterMarkTexture", "onDraw: bitmap size = " + bitmap.getWidth() + "x" + bitmap.getHeight(), new Object[0]);
        boolean z4 = this.f22012n;
        boolean z7 = this.f22013o;
        if (z4) {
            o(canvas, bitmap, z7);
            return;
        }
        o(canvas, bitmap, z7);
        float height = ((f22009x ? 12 : 28) * this.f22021w) + this.f22016r.getHeight();
        TextPaint textPaint = this.f22020v;
        float f10 = height - textPaint.getFontMetricsInt().ascent;
        String str = this.f22019u;
        canvas.drawText(str, !z7 ? bitmap.getWidth() - textPaint.measureText(str) : 0.0f, f10, textPaint);
    }

    public final void o(Canvas canvas, Bitmap bitmap, boolean z4) {
        float width;
        Size size = this.f22016r;
        Size size2 = this.f22015q;
        if (z4) {
            width = 0.0f;
        } else {
            width = bitmap.getWidth() - (size.getWidth() + size2.getWidth());
        }
        TextPaint textPaint = this.f22018t;
        float f10 = -textPaint.getFontMetricsInt().ascent;
        int i10 = (int) width;
        int height = (size.getHeight() - size2.getHeight()) / 2;
        int width2 = size2.getWidth() + i10;
        int height2 = size2.getHeight() + height;
        Drawable drawable = this.f22014p;
        drawable.setBounds(i10, height, width2, height2);
        drawable.draw(canvas);
        canvas.drawText(this.f22017s, width + size2.getWidth(), f10, textPaint);
    }
}
