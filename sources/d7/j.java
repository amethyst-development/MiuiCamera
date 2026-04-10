package d7;

import A.C0542c0;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import android.widget.OverScroller;
import com.github.chrisbanes.photoview.PhotoView;

/* JADX INFO: loaded from: classes2.dex */
public final class j implements View.OnTouchListener, View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final PhotoView f21480h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final GestureDetector f21481i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C2220b f21482j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public View.OnClickListener f21488p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public View.OnLongClickListener f21489q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public d f21490r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final a f21495x;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AccelerateDecelerateInterpolator f21476a = new AccelerateDecelerateInterpolator();
    public int b = 200;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f21477c = 1.0f;
    public float d = 1.75f;
    public float e = 3.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f21478f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f21479g = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Matrix f21483k = new Matrix();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Matrix f21484l = new Matrix();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Matrix f21485m = new Matrix();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final RectF f21486n = new RectF();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float[] f21487o = new float[9];

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f21491s = 2;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f21492t = 2;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f21493u = true;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ImageView.ScaleType f21494w = ImageView.ScaleType.FIT_CENTER;

    public class a {
        public a() {
        }

        public final void a(float f10, float f11, float f12) {
            j jVar = j.this;
            if (jVar.d() < jVar.e || f10 < 1.0f) {
                jVar.getClass();
                jVar.f21485m.postScale(f10, f10, f11, f12);
                jVar.a();
            }
        }
    }

    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f21497a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f21497a = iArr;
            try {
                iArr[ImageView.ScaleType.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21497a[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f21497a[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f21497a[ImageView.ScaleType.FIT_XY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f21498a;
        public final float b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f21499c = System.currentTimeMillis();
        public final float d;
        public final float e;

        public c(float f10, float f11, float f12, float f13) {
            this.f21498a = f12;
            this.b = f13;
            this.d = f10;
            this.e = f11;
        }

        @Override // java.lang.Runnable
        public final void run() {
            j jVar = j.this;
            float interpolation = jVar.f21476a.getInterpolation(Math.min(1.0f, ((System.currentTimeMillis() - this.f21499c) * 1.0f) / jVar.b));
            float f10 = this.e;
            float f11 = this.d;
            jVar.f21495x.a(C0542c0.d(f10, f11, interpolation, f11) / jVar.d(), this.f21498a, this.b);
            if (interpolation < 1.0f) {
                jVar.f21480h.postOnAnimation(this);
            }
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final OverScroller f21501a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f21502c;

        public d(Context context) {
            this.f21501a = new OverScroller(context);
        }

        @Override // java.lang.Runnable
        public final void run() {
            OverScroller overScroller = this.f21501a;
            if (!overScroller.isFinished() && overScroller.computeScrollOffset()) {
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                j jVar = j.this;
                jVar.f21485m.postTranslate(this.b - currX, this.f21502c - currY);
                jVar.a();
                this.b = currX;
                this.f21502c = currY;
                jVar.f21480h.postOnAnimation(this);
            }
        }
    }

    public j(PhotoView photoView) {
        a aVar = new a();
        this.f21495x = aVar;
        this.f21480h = photoView;
        photoView.setOnTouchListener(this);
        photoView.addOnLayoutChangeListener(this);
        if (photoView.isInEditMode()) {
            return;
        }
        this.f21482j = new C2220b(photoView.getContext(), aVar);
        GestureDetector gestureDetector = new GestureDetector(photoView.getContext(), new k(this));
        this.f21481i = gestureDetector;
        gestureDetector.setOnDoubleTapListener(new l(this));
    }

    public final void a() {
        if (b()) {
            this.f21480h.setImageMatrix(c());
        }
    }

    public final boolean b() {
        RectF rectF;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        Matrix matrixC = c();
        float f15 = 0.0f;
        if (this.f21480h.getDrawable() != null) {
            rectF = this.f21486n;
            rectF.set(0.0f, 0.0f, r1.getIntrinsicWidth(), r1.getIntrinsicHeight());
            matrixC.mapRect(rectF);
        } else {
            rectF = null;
        }
        if (rectF == null) {
            return false;
        }
        float fHeight = rectF.height();
        float fWidth = rectF.width();
        PhotoView photoView = this.f21480h;
        float height = (photoView.getHeight() - photoView.getPaddingTop()) - photoView.getPaddingBottom();
        if (fHeight <= height) {
            int i10 = b.f21497a[this.f21494w.ordinal()];
            if (i10 != 2) {
                if (i10 != 3) {
                    f13 = (height - fHeight) / 2.0f;
                    f14 = rectF.top;
                } else {
                    f13 = height - fHeight;
                    f14 = rectF.top;
                }
                f10 = f13 - f14;
            } else {
                f10 = -rectF.top;
            }
            this.f21492t = 2;
        } else {
            float f16 = rectF.top;
            if (f16 > 0.0f) {
                this.f21492t = 0;
                f10 = -f16;
            } else {
                float f17 = rectF.bottom;
                if (f17 < height) {
                    this.f21492t = 1;
                    f10 = height - f17;
                } else {
                    this.f21492t = -1;
                    f10 = 0.0f;
                }
            }
        }
        float width = (photoView.getWidth() - photoView.getPaddingLeft()) - photoView.getPaddingRight();
        if (fWidth <= width) {
            int i11 = b.f21497a[this.f21494w.ordinal()];
            if (i11 != 2) {
                if (i11 != 3) {
                    f11 = (width - fWidth) / 2.0f;
                    f12 = rectF.left;
                } else {
                    f11 = width - fWidth;
                    f12 = rectF.left;
                }
                f15 = f11 - f12;
            } else {
                f15 = -rectF.left;
            }
            this.f21491s = 2;
        } else {
            float f18 = rectF.left;
            if (f18 > 0.0f) {
                this.f21491s = 0;
                f15 = -f18;
            } else {
                float f19 = rectF.right;
                if (f19 < width) {
                    f15 = width - f19;
                    this.f21491s = 1;
                } else {
                    this.f21491s = -1;
                }
            }
        }
        this.f21485m.postTranslate(f15, f10);
        return true;
    }

    public final Matrix c() {
        Matrix matrix = this.f21484l;
        matrix.set(this.f21483k);
        matrix.postConcat(this.f21485m);
        return matrix;
    }

    public final float d() {
        Matrix matrix = this.f21485m;
        float[] fArr = this.f21487o;
        matrix.getValues(fArr);
        float fPow = (float) Math.pow(fArr[0], 2.0d);
        matrix.getValues(fArr);
        return (float) Math.sqrt(fPow + ((float) Math.pow(fArr[3], 2.0d)));
    }

    public final void e(float f10, float f11, float f12, boolean z4) {
        if (f10 < this.f21477c || f10 > this.e) {
            throw new IllegalArgumentException("Scale must be within the range of minScale and maxScale");
        }
        if (z4) {
            this.f21480h.post(new c(d(), f10, f11, f12));
        } else {
            this.f21485m.setScale(f10, f10, f11, f12);
            a();
        }
    }

    public final void f() {
        if (this.f21493u) {
            g(this.f21480h.getDrawable());
            return;
        }
        Matrix matrix = this.f21485m;
        matrix.reset();
        matrix.postRotate(0.0f);
        a();
        this.f21480h.setImageMatrix(c());
        b();
    }

    public final void g(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        PhotoView photoView = this.f21480h;
        float width = (photoView.getWidth() - photoView.getPaddingLeft()) - photoView.getPaddingRight();
        float height = (photoView.getHeight() - photoView.getPaddingTop()) - photoView.getPaddingBottom();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Matrix matrix = this.f21483k;
        matrix.reset();
        float f10 = intrinsicWidth;
        float f11 = width / f10;
        float f12 = intrinsicHeight;
        float f13 = height / f12;
        ImageView.ScaleType scaleType = this.f21494w;
        if (scaleType == ImageView.ScaleType.CENTER) {
            matrix.postTranslate((width - f10) / 2.0f, (height - f12) / 2.0f);
        } else if (scaleType == ImageView.ScaleType.CENTER_CROP) {
            float fMax = Math.max(f11, f13);
            matrix.postScale(fMax, fMax);
            matrix.postTranslate((width - (f10 * fMax)) / 2.0f, (height - (f12 * fMax)) / 2.0f);
        } else if (scaleType == ImageView.ScaleType.CENTER_INSIDE) {
            float fMin = Math.min(1.0f, Math.min(f11, f13));
            matrix.postScale(fMin, fMin);
            matrix.postTranslate((width - (f10 * fMin)) / 2.0f, (height - (f12 * fMin)) / 2.0f);
        } else {
            RectF rectF = new RectF(0.0f, 0.0f, f10, f12);
            RectF rectF2 = new RectF(0.0f, 0.0f, width, height);
            if (((int) 0.0f) % 180 != 0) {
                rectF = new RectF(0.0f, 0.0f, f12, f10);
            }
            int i10 = b.f21497a[this.f21494w.ordinal()];
            if (i10 == 1) {
                matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
            } else if (i10 == 2) {
                matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.START);
            } else if (i10 == 3) {
                matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.END);
            } else if (i10 == 4) {
                matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
            }
        }
        Matrix matrix2 = this.f21485m;
        matrix2.reset();
        matrix2.postRotate(0.0f);
        a();
        this.f21480h.setImageMatrix(c());
        b();
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        if (i10 == i14 && i11 == i15 && i12 == i16 && i13 == i17) {
            return;
        }
        g(this.f21480h.getDrawable());
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ef  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z4;
        C2220b c2220b;
        boolean z7;
        GestureDetector gestureDetector;
        boolean z10 = false;
        if (!this.f21493u || ((ImageView) view).getDrawable() == null) {
            return false;
        }
        int action = motionEvent.getAction();
        RectF rectF = null;
        if (action != 0) {
            if (action == 1 || action == 3) {
                float fD = d();
                float f10 = this.f21477c;
                RectF rectF2 = this.f21486n;
                if (fD < f10) {
                    b();
                    Matrix matrixC = c();
                    if (this.f21480h.getDrawable() != null) {
                        rectF2.set(0.0f, 0.0f, r6.getIntrinsicWidth(), r6.getIntrinsicHeight());
                        matrixC.mapRect(rectF2);
                        rectF = rectF2;
                    }
                    if (rectF != null) {
                        view.post(new c(d(), this.f21477c, rectF.centerX(), rectF.centerY()));
                        z4 = true;
                    }
                } else if (d() > this.e) {
                    b();
                    Matrix matrixC2 = c();
                    if (this.f21480h.getDrawable() != null) {
                        rectF2.set(0.0f, 0.0f, r6.getIntrinsicWidth(), r6.getIntrinsicHeight());
                        matrixC2.mapRect(rectF2);
                        rectF = rectF2;
                    }
                    if (rectF != null) {
                        view.post(new c(d(), this.e, rectF.centerX(), rectF.centerY()));
                        z4 = true;
                    }
                }
            }
            c2220b = this.f21482j;
            if (c2220b == null) {
                ScaleGestureDetector scaleGestureDetector = c2220b.f21470c;
                boolean zIsInProgress = scaleGestureDetector.isInProgress();
                boolean z11 = c2220b.e;
                try {
                    scaleGestureDetector.onTouchEvent(motionEvent);
                    c2220b.a(motionEvent);
                } catch (IllegalArgumentException unused) {
                }
                boolean z12 = (zIsInProgress || scaleGestureDetector.isInProgress()) ? false : true;
                boolean z13 = (z11 || c2220b.e) ? false : true;
                if (z12 && z13) {
                    z10 = true;
                }
                this.f21479g = z10;
                z7 = true;
            } else {
                z7 = z4;
            }
            gestureDetector = this.f21481i;
            if (gestureDetector == null && gestureDetector.onTouchEvent(motionEvent)) {
                return true;
            }
        }
        ViewParent parent = view.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        d dVar = this.f21490r;
        if (dVar != null) {
            dVar.f21501a.forceFinished(true);
            this.f21490r = null;
        }
        z4 = false;
        c2220b = this.f21482j;
        if (c2220b == null) {
        }
        gestureDetector = this.f21481i;
        return gestureDetector == null ? z7 : z7;
    }
}
