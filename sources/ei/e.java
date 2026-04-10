package ei;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.shapes.OvalShape;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import miuix.animation.Folme;
import miuix.animation.FolmeEase;
import miuix.animation.FolmeObject;
import miuix.animation.base.AnimConfig;
import miuix.animation.property.ColorProperty;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends Drawable implements FolmeObject {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final a f21695q = new a("ovalBgColor");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final boolean f21696r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Paint f21697a;
    public final RectF b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f21698c;
    public int d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public OvalShape f21699f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f21701h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f21702i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f21704k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ColorStateList f21705l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public PorterDuffColorFilter f21706m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ColorStateList f21707n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public Folme.ObjectFolmeImpl f21709p;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f21700g = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Paint f21703j = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public PorterDuff.Mode f21708o = PorterDuff.Mode.SRC_IN;

    public class a extends ColorProperty<e> {
        @Override // miuix.animation.property.ColorProperty, miuix.animation.property.IIntValueProperty
        public final int getIntValue(Object obj) {
            return ((e) obj).f21704k;
        }

        @Override // miuix.animation.property.ColorProperty, miuix.animation.property.IIntValueProperty
        public final void setIntValue(Object obj, int i10) {
            e eVar = (e) obj;
            if (eVar.f21704k != i10) {
                eVar.f21704k = i10;
                eVar.f21697a.setColor(e.b(i10, eVar.d));
                eVar.invalidateSelf();
            }
        }
    }

    static {
        f21696r = (Lh.a.k() || Lh.a.i() || Lh.a.l()) ? false : true;
        Math.cos(Math.toRadians(45.0d));
    }

    public e(ColorStateList colorStateList) {
        this.d = 255;
        Paint paint = new Paint(5);
        this.f21697a = paint;
        if (f21696r) {
            this.f21709p = Folme.use((FolmeObject) this);
        }
        this.d = 255;
        colorStateList = colorStateList == null ? ColorStateList.valueOf(0) : colorStateList;
        this.f21705l = colorStateList;
        int colorForState = colorStateList.getColorForState(getState(), this.f21705l.getDefaultColor());
        paint.setColor(b(colorForState, this.d));
        Folme.ObjectFolmeImpl objectFolmeImpl = this.f21709p;
        if (objectFolmeImpl != null) {
            objectFolmeImpl.setTo(f21695q, Integer.valueOf(colorForState));
        } else if (this.f21704k != colorForState) {
            this.f21704k = colorForState;
            paint.setColor(b(colorForState, this.d));
            invalidateSelf();
        }
        this.b = new RectF();
        this.f21698c = new Rect();
        this.f21701h = 0;
        this.f21702i = 0;
    }

    public static int b(int i10, int i11) {
        return (i10 & ViewCompat.MEASURED_SIZE_MASK) | ((((i10 >>> 24) * i11) / 255) << 24);
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z4;
        Paint paint = this.f21697a;
        Paint paint2 = this.f21703j;
        if (this.f21706m == null || paint.getColorFilter() != null) {
            z4 = false;
        } else {
            paint.setColorFilter(this.f21706m);
            z4 = true;
        }
        canvas.drawOval(this.b, paint);
        if (paint2 != null && this.f21700g) {
            if (this.e) {
                this.e = false;
                this.f21699f = new OvalShape();
                Rect bounds = getBounds();
                this.f21699f.resize(bounds.width(), bounds.height());
            }
            paint2.setColor(this.f21702i);
            OvalShape ovalShape = this.f21699f;
            if (ovalShape != null) {
                ovalShape.draw(canvas, this.f21703j);
            }
        }
        if (z4) {
            paint.setColorFilter(null);
        }
    }

    @Override // miuix.animation.FolmeObject
    public final Folme.ObjectFolmeImpl folme() {
        return this.f21709p;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        outline.setOval(this.f21698c);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f21707n;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.f21705l) != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Rect bounds = rect == null ? getBounds() : rect;
        this.b.set(bounds.left, bounds.top, bounds.right, bounds.bottom);
        this.f21698c.set(bounds);
        OvalShape ovalShape = this.f21699f;
        if (ovalShape != null) {
            ovalShape.resize(rect.width(), rect.height());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f21705l;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        Paint paint = this.f21697a;
        boolean z4 = colorForState != paint.getColor();
        if (z4) {
            Folme.ObjectFolmeImpl objectFolmeImpl = this.f21709p;
            if (objectFolmeImpl != null) {
                objectFolmeImpl.to(f21695q, Integer.valueOf(colorForState), new AnimConfig().setEase(FolmeEase.spring(1.0f, 0.2f)));
            } else {
                paint.setColor(colorForState);
            }
        }
        ColorStateList colorStateList2 = this.f21707n;
        if (colorStateList2 == null || (mode = this.f21708o) == null) {
            return z4;
        }
        this.f21706m = a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        int iMax = Math.max(0, Math.min(i10, 255));
        if (this.d != iMax) {
            this.d = iMax;
            this.f21697a.setColor(b(this.f21704k, iMax));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f21697a.setColorFilter(colorFilter);
    }

    @Override // miuix.animation.FolmeObject
    public final void setFolmeImpl(Folme.ObjectFolmeImpl objectFolmeImpl) {
        this.f21709p = objectFolmeImpl;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        this.f21707n = colorStateList;
        this.f21706m = a(colorStateList, this.f21708o);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        this.f21708o = mode;
        this.f21706m = a(this.f21707n, mode);
        invalidateSelf();
    }
}
