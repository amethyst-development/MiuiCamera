package com.android.camera.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.android.camera.R;

/* JADX INFO: loaded from: classes2.dex */
public class EquipStreetBgView extends View implements H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f16089a;
    public final Paint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f16090c;
    public final Paint d;
    public final Paint e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f16091f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f16092g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f16093h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f16094i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f16095j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f16096k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f16097l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f16098m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Rect f16099n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Rect f16100o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Path f16101p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final float[] f16102q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int[] f16103r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int[] f16104s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int[] f16105t;

    @SuppressLint({"WrongConstant"})
    public EquipStreetBgView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16102q = new float[]{0.0f, 0.01f, 0.05f, 0.07f, 0.13f, 0.87f, 0.93f, 0.95f, 0.99f, 1.0f};
        setLayerType(1, null);
        this.f16099n = new Rect(0, 0, 0, 0);
        this.f16100o = new Rect(this.f16099n);
        Path path = new Path();
        this.f16101p = path;
        path.setFillType(Path.FillType.EVEN_ODD);
        this.f16094i = getResources().getDimensionPixelSize(R.dimen.bsb);
        this.f16095j = getResources().getDimensionPixelSize(R.dimen.brq);
        float dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.brz);
        this.f16096k = dimensionPixelSize;
        this.f16097l = getResources().getDimensionPixelSize(R.dimen.bs2);
        this.f16098m = getResources().getDimensionPixelSize(R.dimen.bs4);
        Paint paint = new Paint(1);
        this.f16089a = paint;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        Paint paint2 = new Paint(1);
        this.b = paint2;
        paint2.setStyle(style);
        Paint paint3 = new Paint(1);
        this.f16090c = paint3;
        Paint.Style style2 = Paint.Style.STROKE;
        paint3.setStyle(style2);
        paint3.setStrokeWidth(dimensionPixelSize);
        Paint paint4 = new Paint(1);
        this.d = paint4;
        paint4.setStyle(style2);
        paint4.setColor(getResources().getColor(R.color.equip_street_bg_bottom_line_color, null));
        paint4.setStrokeWidth(dimensionPixelSize);
        Paint paint5 = new Paint(1);
        this.e = paint5;
        paint5.setStyle(style2);
        paint5.setColor(getResources().getColor(R.color.black, null));
        paint5.setStrokeWidth(dimensionPixelSize);
        Paint paint6 = new Paint(1);
        this.f16091f = paint6;
        paint6.setStyle(style);
        Paint paint7 = new Paint(1);
        this.f16092g = paint7;
        paint7.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Paint paint8 = new Paint(1);
        this.f16093h = paint8;
        paint8.setStyle(Paint.Style.FILL_AND_STROKE);
        paint8.setColor(getResources().getColor(R.color.top_menu_laptop_background, null));
        this.f16104s = new int[]{-16448251, -15790321, -15066598, -14935012, -15066598, -15066598, -15066598, -15263977, -15790321, -16448251};
        this.f16103r = new int[]{-16448251, -15790321, -15066598, -14935012, -15066598, -15066598, -15066598, -15263977, -15790321, -16448251};
        this.f16105t = new int[]{-16448251, -15790321, -15066598, -14935012, -15066598, -15066598, -15066598, -15263977, -15790321, -16448251};
    }

    @Override // com.android.camera.ui.H
    public final void a(int i10, Rect rect) {
        if (!this.f16099n.equals(rect)) {
            this.f16099n = rect;
            float f10 = this.f16099n.left;
            float f11 = this.f16098m;
            this.f16100o = new Rect((int) (f10 - f11), (int) (r0.top - f11), (int) (r0.right + f11), (int) (r0.bottom + this.f16097l));
            Path path = this.f16101p;
            path.reset();
            RectF rectF = new RectF(this.f16100o);
            float f12 = this.f16096k * 3.0f;
            Path.Direction direction = Path.Direction.CW;
            path.addRoundRect(rectF, f12, f12, direction);
            path.close();
            path.addRoundRect(new RectF(this.f16099n), f12, f12, direction);
            path.close();
        }
        Paint paint = this.b;
        float f13 = i10;
        int[] iArr = this.f16105t;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f13, iArr, this.f16102q, tileMode));
        this.f16089a.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f13, this.f16103r, this.f16102q, tileMode));
        this.f16091f.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f13, this.f16104s, this.f16102q, tileMode));
        this.f16090c.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f13, new int[]{-1727461111, -1722987187, -1722987187, -1727592697}, new float[]{0.0f, 0.1f, 0.9f, 1.0f}, tileMode));
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float width = getWidth();
        float f10 = this.f16094i;
        canvas.drawRect(width - f10, 0.0f, getWidth(), getHeight(), this.f16089a);
        canvas.drawRect(0.0f, 0.0f, this.f16095j, getHeight(), this.b);
        canvas.save();
        canvas.drawRect(this.f16095j, 0.0f, getWidth() - f10, getHeight(), this.f16091f);
        float f11 = this.f16096k;
        float height = getHeight();
        Paint paint = this.e;
        canvas.drawLine((getWidth() - f10) - (f11 / 2.0f), 0.0f, (getWidth() - f10) - (f11 / 2.0f), height, paint);
        canvas.drawLine(((getWidth() - f10) - f11) - (f11 / 2.0f), 0.0f, ((getWidth() - f10) - f11) - (f11 / 2.0f), getHeight(), this.f16090c);
        float f12 = this.f16095j;
        canvas.drawLine((f11 / 2.0f) + f12, 0.0f, (f11 / 2.0f) + f12, getHeight(), this.d);
        Rect rect = this.f16100o;
        canvas.drawRoundRect(rect.left, rect.top, rect.right, rect.bottom, f11 * 3.0f, f11 * 3.0f, this.f16092g);
        canvas.restore();
        canvas.drawPath(this.f16101p, this.f16093h);
        Rect rect2 = this.f16100o;
        canvas.drawRoundRect((f11 / 2.0f) + rect2.left, (f11 / 2.0f) + rect2.top, rect2.right - (f11 / 2.0f), rect2.bottom - (f11 / 2.0f), f11 * 3.0f, f11 * 3.0f, paint);
        Rect rect3 = this.f16099n;
        canvas.drawRoundRect((f11 / 2.0f) + rect3.left, (f11 / 2.0f) + rect3.top, rect3.right - (f11 / 2.0f), rect3.bottom - (f11 / 2.0f), f11 * 3.0f, f11 * 3.0f, paint);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0068  */
    @Override // com.android.camera.ui.H
    @SuppressLint({"WrongConstant"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setTheme(String str) {
        byte b;
        int iHashCode = str.hashCode();
        if (iHashCode != 1585) {
            if (iHashCode != 1637) {
                if (iHashCode != 689375978) {
                    switch (iHashCode) {
                        case 689375986:
                            b = !str.equals("XM-O1G-010121000A") ? (byte) -1 : (byte) 4;
                            break;
                        case 689375987:
                            if (str.equals("XM-O1G-010121000B")) {
                                b = 3;
                                break;
                            }
                            break;
                        case 689375988:
                            if (str.equals("XM-O1G-010121000C")) {
                                b = 2;
                                break;
                            }
                            break;
                        case 689375989:
                            if (str.equals("XM-O1G-010121000D")) {
                                b = 1;
                                break;
                            }
                            break;
                        case 689375990:
                            if (str.equals("XM-O1G-010121000E")) {
                                b = 5;
                                break;
                            }
                            break;
                    }
                } else if (str.equals("XM-O1G-0101210009")) {
                    b = 6;
                }
            } else if (str.equals("2W")) {
                b = 0;
            }
        } else if (str.equals("1B")) {
            b = 8;
        }
        switch (b) {
            case 0:
                this.f16103r = new int[]{-15066598, -13092808, -10395295, -9737365, -9408400, -9408400, -9737365, -10395295, -13092808, -15066598};
                this.f16105t = new int[]{-15066598, -14079703, -9671572, -11053225, -11053225, -11053225, -11053225, -9671572, -14079703, -15066598};
                break;
            case 1:
                this.f16103r = new int[]{-15592934, -14671570, -13289908, -12566180, -11842453, -11842453, -12566180, -13289908, -14671570, -15592934};
                this.f16105t = new int[]{-15592934, -14671570, -13289908, -12566180, -11842453, -11842453, -12566180, -13289908, -14671570, -15592934};
                break;
            case 2:
                this.f16103r = new int[]{-15656424, -14800601, -13745602, -13480633, -12689832, -12689832, -13480633, -13745602, -14800601, -15656424};
                this.f16105t = new int[]{-15656424, -14800601, -13745602, -13480633, -12689832, -12689832, -13480633, -13745602, -14800601, -15656424};
                break;
            case 3:
                this.f16103r = new int[]{-13813707, -12496307, -10059656, -9269370, -7623261, -7623261, -9269370, -10059656, -12496307, -13813707};
                this.f16105t = new int[]{-13813707, -12496307, -10059656, -9269370, -7623261, -7623261, -9269370, -10059656, -12496307, -13813707};
                break;
            case 4:
                this.f16103r = new int[]{-15069430, -13755374, -11719137, -11062237, -9749209, -9749209, -11062237, -11719137, -13755374, -15069430};
                this.f16105t = new int[]{-15069430, -13755374, -11719137, -11062237, -9749209, -9749209, -11062237, -11719137, -13755374, -15069430};
                break;
            case 5:
                this.f16103r = new int[]{-13424341, -12438217, -8362390, -7047557, -5403760, -5403760, -7047557, -8362390, -12438217, -13424341};
                this.f16105t = new int[]{-13424341, -12438217, -8362390, -7047557, -5403760, -5403760, -7047557, -8362390, -12438217, -13424341};
                break;
            case 6:
                this.f16103r = new int[]{-16316665, -15527148, -14869217, -14671839, -14540253, -14540253, -14671839, -14869217, -15527148, -16316665};
                this.f16105t = new int[]{-16316665, -15527148, -14869217, -14671839, -14540253, -14540253, -14671839, -14869217, -15527148, -16316665};
                break;
            default:
                this.f16103r = new int[]{-16448251, -15790321, -15066598, -14935012, -15066598, -15066598, -15066598, -15263977, -15790321, -16448251};
                this.f16105t = new int[]{-16448251, -16119286, -15066598, -15461356, -15461356, -15461356, -15461356, -15066598, -16119286, -16448251};
                break;
        }
    }
}
