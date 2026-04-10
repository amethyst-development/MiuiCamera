package miuix.smooth;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes7.dex */
public class SmoothContainerDrawable2 extends Drawable implements Drawable.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ContainerState f26483a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f26484c;
    public float[] d;
    public float e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Paint f26485f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final RectF f26486g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Path f26487h;

    public static final class ContainerState extends Drawable.ConstantState {
        ChildDrawableWrapper mChildDrawableWrapper;
        int mLayerType;
        float[] mRadii;
        float mRadius;
        int mStrokeColor;
        int mStrokeWidth;
        boolean mUseSmooth;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public ContainerState() {
            this.mLayerType = 0;
            this.mChildDrawableWrapper = new ChildDrawableWrapper();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return true;
        }

        public int getAlpha() {
            return this.mChildDrawableWrapper.mDrawable.getAlpha();
        }

        public Rect getBounds() {
            return this.mChildDrawableWrapper.mDrawable.getBounds();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.mChildDrawableWrapper.mDrawable.getChangingConfigurations();
        }

        public Rect getDirtyBounds() {
            return this.mChildDrawableWrapper.mDrawable.getDirtyBounds();
        }

        public int getIntrinsicHeight() {
            return this.mChildDrawableWrapper.mDrawable.getIntrinsicHeight();
        }

        public int getIntrinsicWidth() {
            return this.mChildDrawableWrapper.mDrawable.getIntrinsicWidth();
        }

        public int getOpacity() {
            return this.mChildDrawableWrapper.mDrawable.getOpacity();
        }

        public boolean getPadding(Rect rect) {
            return this.mChildDrawableWrapper.mDrawable.getPadding(rect);
        }

        public final boolean isStateful() {
            return this.mChildDrawableWrapper.mDrawable.isStateful();
        }

        public void jumpToCurrentState() {
            this.mChildDrawableWrapper.mDrawable.jumpToCurrentState();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: java.lang.Object[] */
        /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: java.lang.Object[] */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            return new SmoothContainerDrawable2(null, 0 == true ? 1 : 0, this);
        }

        public void onBoundsChange(Rect rect) {
            this.mChildDrawableWrapper.mDrawable.setBounds(rect);
        }

        public boolean onStateChange(int[] iArr) {
            return isStateful() && this.mChildDrawableWrapper.mDrawable.setState(iArr);
        }

        public void setAlpha(int i10) {
            this.mChildDrawableWrapper.mDrawable.setAlpha(i10);
            this.mChildDrawableWrapper.mDrawable.invalidateSelf();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public void setBounds(Rect rect) {
            this.mChildDrawableWrapper.mDrawable.setBounds(rect);
        }

        public void setChangingConfigurations(int i10) {
            this.mChildDrawableWrapper.mDrawable.setChangingConfigurations(i10);
        }

        public void setColorFilter(ColorFilter colorFilter) {
            this.mChildDrawableWrapper.mDrawable.setColorFilter(colorFilter);
        }

        public void setDither(boolean z4) {
            this.mChildDrawableWrapper.mDrawable.setDither(z4);
        }

        public void setFilterBitmap(boolean z4) {
            this.mChildDrawableWrapper.mDrawable.setFilterBitmap(z4);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: java.lang.Object[] */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable(@Nullable Resources resources) {
            return new SmoothContainerDrawable2(resources, null, this);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public void setBounds(int i10, int i11, int i12, int i13) {
            this.mChildDrawableWrapper.mDrawable.setBounds(i10, i11, i12, i13);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable(@Nullable Resources resources, @Nullable Resources.Theme theme) {
            return new SmoothContainerDrawable2(resources, theme, this);
        }

        public ContainerState(@NonNull ContainerState containerState, @NonNull SmoothContainerDrawable2 smoothContainerDrawable2, @Nullable Resources resources, @Nullable Resources.Theme theme) {
            this.mLayerType = 0;
            this.mChildDrawableWrapper = new ChildDrawableWrapper(containerState.mChildDrawableWrapper, smoothContainerDrawable2, resources, theme);
            this.mRadius = containerState.mRadius;
            this.mRadii = containerState.mRadii;
            this.mStrokeWidth = containerState.mStrokeWidth;
            this.mStrokeColor = containerState.mStrokeColor;
            this.mLayerType = containerState.mLayerType;
            this.mUseSmooth = containerState.mUseSmooth;
        }
    }

    public final Drawable a() {
        ContainerState containerState = this.f26483a;
        if (containerState != null) {
            return containerState.mChildDrawableWrapper.mDrawable;
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final void applyTheme(@NonNull Resources.Theme theme) {
        super.applyTheme(theme);
        this.f26483a.mChildDrawableWrapper.mDrawable.applyTheme(theme);
    }

    public final void b() {
        Paint paint = new Paint(1);
        this.f26485f = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.f26485f.setColor(this.f26484c);
        this.f26485f.setStrokeWidth(this.b);
    }

    public final void c(Drawable drawable) {
        ContainerState containerState = this.f26483a;
        if (containerState != null) {
            ChildDrawableWrapper childDrawableWrapper = new ChildDrawableWrapper();
            childDrawableWrapper.mDrawable = drawable;
            drawable.setCallback(this);
            containerState.mChildDrawableWrapper = childDrawableWrapper;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        ContainerState containerState = this.f26483a;
        return (containerState != null && containerState.canApplyTheme()) || super.canApplyTheme();
    }

    public final void d(float f10) {
        if (Float.isNaN(f10)) {
            return;
        }
        if (f10 < 0.0f) {
            f10 = 0.0f;
        }
        ContainerState containerState = this.f26483a;
        containerState.mRadius = f10;
        containerState.mRadii = null;
        this.e = f10;
        this.d = null;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int iSave = canvas.save();
        Path path = this.f26487h;
        path.reset();
        float f10 = bounds.left;
        RectF rectF = this.f26486g;
        rectF.left = f10;
        rectF.top = bounds.top;
        rectF.right = bounds.right;
        rectF.bottom = bounds.bottom;
        float[] fArr = this.d;
        if (fArr == null) {
            float f11 = this.e;
            path.addRoundRect(rectF, f11, f11, Path.Direction.CW);
        } else {
            path.addRoundRect(rectF, fArr, Path.Direction.CW);
        }
        canvas.clipPath(path);
        int i10 = this.b;
        float f12 = i10 * 0.5f;
        ContainerState containerState = this.f26483a;
        if (i10 != 0) {
            int iSave2 = canvas.save();
            rectF.inset(f12, f12);
            path.reset();
            float[] fArr2 = this.d;
            if (fArr2 == null) {
                float f13 = this.e - f12;
                path.addRoundRect(rectF, f13, f13, Path.Direction.CW);
            } else {
                float[] fArr3 = (float[]) fArr2.clone();
                float[] fArr4 = this.d;
                fArr3[0] = fArr4[0] - f12;
                fArr3[1] = fArr4[1] - f12;
                fArr3[2] = fArr4[2] - f12;
                fArr3[3] = fArr4[3] - f12;
                path.addRoundRect(rectF, fArr3, Path.Direction.CCW);
            }
            canvas.clipPath(path);
            containerState.mChildDrawableWrapper.mDrawable.draw(canvas);
            canvas.restoreToCount(iSave2);
            canvas.drawPath(path, this.f26485f);
        } else {
            containerState.mChildDrawableWrapper.mDrawable.draw(canvas);
        }
        canvas.restoreToCount(iSave);
    }

    public final void e(int i10) {
        if (i10 < 0 || i10 > 2) {
            throw new IllegalArgumentException("Layer type can only be one of: LAYER_TYPE_NONE, LAYER_TYPE_SOFTWARE or LAYER_TYPE_HARDWARE");
        }
        ContainerState containerState = this.f26483a;
        if (containerState.mLayerType != i10) {
            containerState.mLayerType = i10;
            invalidateSelf();
        }
    }

    public final void f(boolean z4) {
        Boolean bool;
        if (c.f26496a && ((bool = c.b) == null || !bool.booleanValue())) {
            try {
                Ci.a.e(Drawable.class, this, "setSmoothCornerEnabled", new Class[]{Boolean.TYPE}, Boolean.valueOf(z4));
            } catch (Exception e) {
                Log.d("SmoothCornerHelper", "setDrawableSmoothCornerEnable fail " + e);
            }
        }
        this.f26483a.mUseSmooth = z4;
    }

    public final void g(int i10) {
        ContainerState containerState = this.f26483a;
        if (containerState.mStrokeColor != i10) {
            containerState.mStrokeColor = i10;
            this.f26484c = i10;
            this.f26485f.setColor(i10);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f26483a.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f26483a;
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public final Rect getDirtyBounds() {
        return this.f26483a.getDirtyBounds();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f26483a.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f26483a.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return this.f26483a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        ContainerState containerState = this.f26483a;
        outline.setRoundRect(containerState.getBounds(), containerState.mRadius);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(@NonNull Rect rect) {
        return this.f26483a.getPadding(rect);
    }

    public final void h(int i10) {
        ContainerState containerState = this.f26483a;
        if (containerState.mStrokeWidth != i10) {
            containerState.mStrokeWidth = i10;
            this.b = i10;
            this.f26485f.setStrokeWidth(i10);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(@NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        super.inflate(resources, xmlPullParser, attributeSet, theme);
        int[] iArr = a.MiuixSmoothContainerDrawable2;
        TypedArray typedArrayObtainAttributes = theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
        d(typedArrayObtainAttributes.getDimensionPixelSize(a.MiuixSmoothContainerDrawable2_android_radius, 0));
        int i10 = a.MiuixSmoothContainerDrawable2_android_topLeftRadius;
        boolean zHasValue = typedArrayObtainAttributes.hasValue(i10);
        ContainerState containerState = this.f26483a;
        if (zHasValue || typedArrayObtainAttributes.hasValue(a.MiuixSmoothContainerDrawable2_android_topRightRadius) || typedArrayObtainAttributes.hasValue(a.MiuixSmoothContainerDrawable2_android_bottomRightRadius) || typedArrayObtainAttributes.hasValue(a.MiuixSmoothContainerDrawable2_android_bottomLeftRadius)) {
            float dimensionPixelSize = typedArrayObtainAttributes.getDimensionPixelSize(i10, 0);
            float dimensionPixelSize2 = typedArrayObtainAttributes.getDimensionPixelSize(a.MiuixSmoothContainerDrawable2_android_topRightRadius, 0);
            float dimensionPixelSize3 = typedArrayObtainAttributes.getDimensionPixelSize(a.MiuixSmoothContainerDrawable2_android_bottomRightRadius, 0);
            float dimensionPixelSize4 = typedArrayObtainAttributes.getDimensionPixelSize(a.MiuixSmoothContainerDrawable2_android_bottomLeftRadius, 0);
            float[] fArr = {dimensionPixelSize, dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize3, dimensionPixelSize3, dimensionPixelSize4, dimensionPixelSize4};
            containerState.mRadii = fArr;
            this.d = fArr;
            invalidateSelf();
        }
        h(typedArrayObtainAttributes.getDimensionPixelSize(a.MiuixSmoothContainerDrawable2_miuix_strokeWidth, 0));
        g(typedArrayObtainAttributes.getColor(a.MiuixSmoothContainerDrawable2_miuix_strokeColor, 0));
        e(typedArrayObtainAttributes.getInt(a.MiuixSmoothContainerDrawable2_android_layerType, 0));
        boolean z4 = typedArrayObtainAttributes.getBoolean(a.MiuixSmoothContainerDrawable2_miuix_useSmooth, true);
        boolean z7 = c.f26496a;
        if (z4) {
            f(true);
        }
        typedArrayObtainAttributes.recycle();
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            int next2 = xmlPullParser.next();
            if (next2 == 1) {
                return;
            }
            int depth2 = xmlPullParser.getDepth();
            if (depth2 < depth && next2 == 3) {
                return;
            }
            if (next2 == 2 && depth2 <= depth && xmlPullParser.getName().equals("child")) {
                do {
                    next = xmlPullParser.next();
                } while (next == 4);
                if (next != 2) {
                    throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <child> tag requires a 'drawable' attribute or child tag defining a drawable");
                }
                ChildDrawableWrapper childDrawableWrapper = new ChildDrawableWrapper();
                Drawable drawableCreateFromXmlInner = Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet, theme);
                childDrawableWrapper.mDrawable = drawableCreateFromXmlInner;
                drawableCreateFromXmlInner.setCallback(this);
                containerState.mChildDrawableWrapper = childDrawableWrapper;
                return;
            }
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(@NonNull Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return this.f26483a.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
        this.f26483a.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.f26483a.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        return this.f26483a.onStateChange(iArr);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j10) {
        scheduleSelf(runnable, j10);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        this.f26483a.setAlpha(i10);
        this.f26485f.setAlpha(i10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setChangingConfigurations(int i10) {
        this.f26483a.setChangingConfigurations(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(@Nullable ColorFilter colorFilter) {
        this.f26483a.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setDither(boolean z4) {
        this.f26483a.setDither(z4);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setFilterBitmap(boolean z4) {
        this.f26483a.setFilterBitmap(z4);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
        unscheduleSelf(runnable);
    }

    public static class ChildDrawableWrapper {
        Drawable mDrawable;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public ChildDrawableWrapper() {
            this.mDrawable = new GradientDrawable();
        }

        public ChildDrawableWrapper(@NonNull ChildDrawableWrapper childDrawableWrapper, @NonNull SmoothContainerDrawable2 smoothContainerDrawable2, @Nullable Resources resources, @Nullable Resources.Theme theme) {
            Drawable drawableNewDrawable;
            Drawable drawable = childDrawableWrapper.mDrawable;
            if (drawable != null) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState == null) {
                    drawableNewDrawable = drawable;
                } else if (resources == null) {
                    drawableNewDrawable = constantState.newDrawable();
                } else if (theme == null) {
                    drawableNewDrawable = constantState.newDrawable(resources);
                } else {
                    drawableNewDrawable = constantState.newDrawable(resources, theme);
                }
                drawableNewDrawable.setLayoutDirection(drawable.getLayoutDirection());
                drawableNewDrawable.setBounds(drawable.getBounds());
                drawableNewDrawable.setLevel(drawable.getLevel());
                drawableNewDrawable.setCallback(smoothContainerDrawable2);
            } else {
                drawableNewDrawable = null;
            }
            this.mDrawable = drawableNewDrawable;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public SmoothContainerDrawable2() {
        this.f26486g = new RectF();
        this.f26487h = new Path();
        this.f26483a = new ContainerState();
        b();
    }

    private SmoothContainerDrawable2(Resources resources, Resources.Theme theme, ContainerState containerState) {
        this.f26486g = new RectF();
        this.f26487h = new Path();
        this.f26483a = new ContainerState(containerState, this, resources, theme);
        this.b = containerState.mStrokeWidth;
        this.f26484c = containerState.mStrokeColor;
        this.d = containerState.mRadii;
        this.e = containerState.mRadius;
        f(containerState.mUseSmooth);
        b();
    }
}
