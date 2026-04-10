package miuix.popupwidget.internal.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import qi.C3197a;
import qi.e;
import qi.g;
import qi.h;
import ui.C3435c;

/* JADX INFO: loaded from: classes6.dex */
public class GuidePopupView extends FrameLayout implements View.OnTouchListener {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ int f26172q = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f26173a;
    public LinearLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f26174c;
    public int d;
    public C3435c e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f26175f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f26176g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f26177h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f26178i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f26179j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f26180k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f26181l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f26182m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f26183n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Paint f26184o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f26185p;

    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f26186a;

        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            this.f26186a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            if (this.f26186a) {
                return;
            }
            int i10 = GuidePopupView.f26172q;
            GuidePopupView.this.getClass();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            this.f26186a = false;
        }
    }

    public class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f26187a;

        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            this.f26187a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            if (this.f26187a) {
                return;
            }
            int i10 = GuidePopupView.f26172q;
            GuidePopupView guidePopupView = GuidePopupView.this;
            guidePopupView.getClass();
            guidePopupView.e.dismiss();
            guidePopupView.setArrowMode(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            this.f26187a = false;
            int i10 = GuidePopupView.f26172q;
            GuidePopupView.this.getClass();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GuidePopupView(Context context, AttributeSet attributeSet) {
        int i10 = C3197a.guidePopupViewStyle;
        super(context, attributeSet, i10);
        this.f26174c = true;
        Paint paint = new Paint();
        this.f26184o = paint;
        new a();
        new b();
        this.f26185p = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.GuidePopupView, i10, g.Widget_GuidePopupView_DayNight);
        this.f26180k = typedArrayObtainStyledAttributes.getDimension(h.GuidePopupView_startPointRadius, 0.0f);
        float dimension = typedArrayObtainStyledAttributes.getDimension(h.GuidePopupView_lineLength, 0.0f);
        this.f26181l = dimension;
        this.f26182m = typedArrayObtainStyledAttributes.getDimension(h.GuidePopupView_textCircleRadius, 0.0f);
        this.f26183n = typedArrayObtainStyledAttributes.getColor(h.GuidePopupView_android_colorBackground, 0);
        paint.setColor(typedArrayObtainStyledAttributes.getColor(h.GuidePopupView_paintColor, -1));
        typedArrayObtainStyledAttributes.getDimensionPixelSize(h.GuidePopupView_android_textSize, 15);
        typedArrayObtainStyledAttributes.getColorStateList(h.GuidePopupView_android_textColor);
        typedArrayObtainStyledAttributes.recycle();
        this.f26175f = (int) ((this.f26182m * 2.5f) + dimension);
    }

    private int getMirroredMode() {
        int i10 = this.f26185p;
        if (i10 == -1) {
            return -1;
        }
        return i10 % 2 == 0 ? i10 + 1 : i10 - 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f10;
        super.dispatchDraw(canvas);
        canvas.save();
        canvas.translate(this.f26176g, this.f26177h);
        this.f26173a.setDrawingCacheEnabled(true);
        this.f26173a.buildDrawingCache();
        Bitmap drawingCache = this.f26173a.getDrawingCache();
        if (drawingCache != null) {
            canvas.drawBitmap(drawingCache, 0.0f, 0.0f, (Paint) null);
        }
        this.f26173a.setDrawingCacheEnabled(false);
        canvas.restore();
        int i10 = this.f26185p;
        Paint paint = this.f26184o;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        float f11 = (this.f26178i / 2) + this.f26176g;
        float f12 = (this.f26179j / 2) + this.f26177h;
        if (i10 != 0) {
            switch (i10) {
                case 2:
                    f10 = 90.0f;
                    break;
                case 3:
                    f10 = -90.0f;
                    break;
                case 4:
                    f10 = -45.0f;
                    break;
                case 5:
                    f10 = 135.0f;
                    break;
                case 6:
                    f10 = 45.0f;
                    break;
                case 7:
                    f10 = -135.0f;
                    break;
                default:
                    f10 = 0.0f;
                    break;
            }
        } else {
            f10 = 180.0f;
        }
        canvas.save();
        canvas.rotate(f10, f11, f12);
        canvas.translate(0.0f, this.d);
        int iSave = canvas.save();
        float f13 = this.f26180k;
        canvas.clipRect(f11 - 2.0f, f12, f11 + 2.0f, f12 + f13, Region.Op.DIFFERENCE);
        canvas.drawCircle(f11, f12, f13, paint);
        canvas.restoreToCount(iSave);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(4.0f);
        float f14 = f12 + this.f26181l;
        canvas.drawLine(f11, f12, f11, f14, paint);
        float f15 = f14 + this.f26182m;
        paint.setStyle(style);
        paint.setStrokeWidth(4.0f);
        canvas.drawCircle(f11, f15, this.f26182m, paint);
        canvas.restore();
    }

    public int getArrowMode() {
        return this.f26185p;
    }

    public int getColorBackground() {
        return this.f26183n;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.b = (LinearLayout) findViewById(e.text_group);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00bd  */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        int measuredWidth;
        float f10;
        int measuredHeight;
        int i14;
        int measuredHeight2;
        int i15;
        if (this.f26178i == 0 || this.f26179j == 0) {
            setAnchor(this.f26173a);
        }
        this.f26182m = (float) Math.max(Math.sqrt(Math.pow(this.b.getMeasuredHeight(), 2.0d) + Math.pow(this.b.getMeasuredWidth(), 2.0d)) / 2.0d, this.f26182m);
        int i16 = 0;
        if (this.f26185p == -1) {
            int width = getWidth();
            int height = getHeight();
            int i17 = this.f26177h;
            int i18 = this.f26179j;
            int i19 = this.f26176g;
            int i20 = this.f26178i;
            int[] iArr = {i17, (height - i17) - i18, i19, (width - i19) - i20};
            int i21 = (i20 / 2) + i19;
            int i22 = (i18 / 2) + i17;
            int i23 = Integer.MIN_VALUE;
            int i24 = 0;
            while (true) {
                if (i16 >= 4) {
                    i16 = i24;
                    break;
                }
                int i25 = iArr[i16];
                if (i25 >= this.f26175f) {
                    break;
                }
                if (i25 > i23) {
                    i24 = i16;
                    i23 = i25;
                }
                i16++;
            }
            if (i16 == 0) {
                float f11 = i21;
                float f12 = this.f26182m;
                if (f11 >= f12) {
                    if (width - i21 < f12) {
                    }
                }
                i15 = 7;
            } else if (i16 != 1) {
                if (i16 == 2) {
                    float f13 = i22;
                    float f14 = this.f26182m;
                    if (f13 >= f14) {
                        if (height - i22 < f14) {
                            i15 = 5;
                        }
                    }
                } else if (i16 == 3) {
                    float f15 = i22;
                    float f16 = this.f26182m;
                    if (f15 >= f16) {
                        if (height - i22 < f16) {
                            i15 = 7;
                        }
                    }
                    i15 = 4;
                }
            } else {
                float f17 = i21;
                float f18 = this.f26182m;
                if (f17 >= f18) {
                    i15 = ((float) (width - i21)) < f18 ? 6 : i16;
                }
                i15 = 4;
            }
            setArrowMode(i15);
            return;
        }
        if (this.f26174c) {
            int i26 = this.f26178i / 2;
            int i27 = this.f26179j / 2;
            int iSqrt = (int) Math.sqrt(Math.pow(i27, 2.0d) + Math.pow(i26, 2.0d));
            int i28 = this.f26185p;
            if (i28 == 0 || i28 == 1) {
                this.d = i27;
            } else if (i28 == 2 || i28 == 3) {
                this.d = i26;
            } else {
                this.d = iSqrt;
            }
        } else {
            this.d = 0;
        }
        int i29 = this.f26185p;
        LinearLayout linearLayout = this.b;
        float f19 = this.d + this.f26181l + this.f26182m;
        int i30 = (this.f26178i / 2) + this.f26176g;
        int i31 = (this.f26179j / 2) + this.f26177h;
        switch (i29) {
            case 0:
            case 5:
            case 7:
                measuredWidth = i30 - (linearLayout.getMeasuredWidth() / 2);
                f10 = i31 - f19;
                measuredHeight = linearLayout.getMeasuredHeight() / 2;
                i14 = (int) (f10 - measuredHeight);
                break;
            case 1:
            case 4:
            case 6:
                measuredWidth = i30 - (linearLayout.getMeasuredWidth() / 2);
                f10 = i31 + f19;
                measuredHeight = linearLayout.getMeasuredHeight() / 2;
                i14 = (int) (f10 - measuredHeight);
                break;
            case 2:
                measuredWidth = (int) ((i30 - f19) - (linearLayout.getMeasuredWidth() / 2));
                measuredHeight2 = linearLayout.getMeasuredHeight() / 2;
                i14 = i31 - measuredHeight2;
                break;
            case 3:
                measuredWidth = (int) ((i30 + f19) - (linearLayout.getMeasuredWidth() / 2));
                measuredHeight2 = linearLayout.getMeasuredHeight() / 2;
                i14 = i31 - measuredHeight2;
                break;
            default:
                i14 = 0;
                measuredWidth = 0;
                break;
        }
        int iSin = (int) (Math.sin(0.7853981633974483d) * ((double) f19));
        int i32 = (int) (f19 - iSin);
        if (i29 != 4) {
            if (i29 == 5) {
                measuredWidth -= iSin;
            } else {
                if (i29 != 6) {
                    if (i29 == 7) {
                        measuredWidth += iSin;
                    }
                    linearLayout.layout(measuredWidth, i14, linearLayout.getMeasuredWidth() + measuredWidth, linearLayout.getMeasuredHeight() + i14);
                }
                measuredWidth -= iSin;
            }
            i14 += i32;
            linearLayout.layout(measuredWidth, i14, linearLayout.getMeasuredWidth() + measuredWidth, linearLayout.getMeasuredHeight() + i14);
        }
        measuredWidth += iSin;
        i14 -= i32;
        linearLayout.layout(measuredWidth, i14, linearLayout.getMeasuredWidth() + measuredWidth, linearLayout.getMeasuredHeight() + i14);
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int x2 = (int) motionEvent.getX();
        int y10 = (int) motionEvent.getY();
        int i10 = this.f26176g;
        Rect rect = new Rect(i10, this.f26177h, this.f26173a.getWidth() + i10, this.f26173a.getHeight() + this.f26177h);
        if (motionEvent.getAction() == 0 && rect.contains(x2, y10)) {
            this.f26173a.callOnClick();
            return true;
        }
        this.e.a();
        return true;
    }

    public void setAnchor(View view) {
        this.f26173a = view;
        this.f26178i = view.getWidth();
        this.f26179j = this.f26173a.getHeight();
        int[] iArr = new int[2];
        this.f26173a.getLocationInWindow(iArr);
        this.f26176g = iArr[0];
        this.f26177h = iArr[1];
    }

    public void setArrowMode(int i10) {
        this.f26185p = i10;
    }

    public void setGuidePopupWindow(C3435c c3435c) {
        this.e = c3435c;
    }

    public void setTouchInterceptor(View.OnTouchListener onTouchListener) {
    }
}
