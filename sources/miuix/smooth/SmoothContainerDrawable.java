package miuix.smooth;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes7.dex */
public class SmoothContainerDrawable extends Drawable implements Drawable.Callback {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final PorterDuffXfermode f26481c = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ContainerState f26482a;
    public final Ki.a b;

    public static class ChildDrawable {
        Drawable mDrawable;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public ChildDrawable() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public ChildDrawable(@NonNull ChildDrawable childDrawable, @NonNull SmoothContainerDrawable smoothContainerDrawable, @Nullable Resources resources, @Nullable Resources.Theme theme) {
            Drawable drawableNewDrawable;
            Drawable drawable = childDrawable.mDrawable;
            if (drawable != null) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                drawableNewDrawable = constantState == null ? drawable : resources == null ? constantState.newDrawable() : theme == null ? constantState.newDrawable(resources) : constantState.newDrawable(resources, theme);
                drawableNewDrawable.setLayoutDirection(drawable.getLayoutDirection());
                drawableNewDrawable.setBounds(drawable.getBounds());
                drawableNewDrawable.setLevel(drawable.getLevel());
                drawableNewDrawable.setCallback(smoothContainerDrawable);
            } else {
                drawableNewDrawable = null;
            }
            this.mDrawable = drawableNewDrawable;
        }
    }

    public static final class ContainerState extends Drawable.ConstantState {
        ChildDrawable mChildDrawable;
        int mLayerType;
        float[] mRadii;
        float mRadius;
        int mStrokeColor;
        int mStrokeWidth;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public ContainerState() {
            this.mLayerType = 0;
            this.mChildDrawable = new ChildDrawable();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return true;
        }

        public int getAlpha() {
            return this.mChildDrawable.mDrawable.getAlpha();
        }

        public Rect getBounds() {
            return this.mChildDrawable.mDrawable.getBounds();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.mChildDrawable.mDrawable.getChangingConfigurations();
        }

        public Rect getDirtyBounds() {
            return this.mChildDrawable.mDrawable.getDirtyBounds();
        }

        public int getIntrinsicHeight() {
            return this.mChildDrawable.mDrawable.getIntrinsicHeight();
        }

        public int getIntrinsicWidth() {
            return this.mChildDrawable.mDrawable.getIntrinsicWidth();
        }

        public int getOpacity() {
            return this.mChildDrawable.mDrawable.getOpacity();
        }

        public boolean getPadding(Rect rect) {
            return this.mChildDrawable.mDrawable.getPadding(rect);
        }

        public final boolean isStateful() {
            return this.mChildDrawable.mDrawable.isStateful();
        }

        public void jumpToCurrentState() {
            this.mChildDrawable.mDrawable.jumpToCurrentState();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: java.lang.Object[] */
        /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: java.lang.Object[] */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            return new SmoothContainerDrawable(null, 0 == true ? 1 : 0, this);
        }

        public void onBoundsChange(Rect rect) {
            this.mChildDrawable.mDrawable.setBounds(rect);
        }

        public boolean onStateChange(int[] iArr) {
            return isStateful() && this.mChildDrawable.mDrawable.setState(iArr);
        }

        public void setAlpha(int i10) {
            this.mChildDrawable.mDrawable.setAlpha(i10);
            this.mChildDrawable.mDrawable.invalidateSelf();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public void setBounds(Rect rect) {
            this.mChildDrawable.mDrawable.setBounds(rect);
        }

        public void setChangingConfigurations(int i10) {
            this.mChildDrawable.mDrawable.setChangingConfigurations(i10);
        }

        public void setColorFilter(ColorFilter colorFilter) {
            this.mChildDrawable.mDrawable.setColorFilter(colorFilter);
        }

        public void setDither(boolean z4) {
            this.mChildDrawable.mDrawable.setDither(z4);
        }

        public void setFilterBitmap(boolean z4) {
            this.mChildDrawable.mDrawable.setFilterBitmap(z4);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: java.lang.Object[] */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable(@Nullable Resources resources) {
            return new SmoothContainerDrawable(resources, null, this);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public void setBounds(int i10, int i11, int i12, int i13) {
            this.mChildDrawable.mDrawable.setBounds(i10, i11, i12, i13);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable(@Nullable Resources resources, @Nullable Resources.Theme theme) {
            return new SmoothContainerDrawable(resources, theme, this);
        }

        public ContainerState(@NonNull ContainerState containerState, @NonNull SmoothContainerDrawable smoothContainerDrawable, @Nullable Resources resources, @Nullable Resources.Theme theme) {
            this.mLayerType = 0;
            this.mChildDrawable = new ChildDrawable(containerState.mChildDrawable, smoothContainerDrawable, resources, theme);
            this.mRadius = containerState.mRadius;
            this.mRadii = containerState.mRadii;
            this.mStrokeWidth = containerState.mStrokeWidth;
            this.mStrokeColor = containerState.mStrokeColor;
            this.mLayerType = containerState.mLayerType;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void applyTheme(@NonNull Resources.Theme theme) {
        super.applyTheme(theme);
        this.f26482a.mChildDrawable.mDrawable.applyTheme(theme);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        ContainerState containerState = this.f26482a;
        return (containerState != null && containerState.canApplyTheme()) || super.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        ContainerState containerState = this.f26482a;
        int iSaveLayer = containerState.mLayerType != 2 ? canvas.saveLayer(containerState.getBounds().left, containerState.getBounds().top, containerState.getBounds().right, containerState.getBounds().bottom, null, 31) : -1;
        containerState.mChildDrawable.mDrawable.draw(canvas);
        PorterDuffXfermode porterDuffXfermode = f26481c;
        Ki.a aVar = this.b;
        Paint paint = aVar.f4484g;
        paint.setXfermode(porterDuffXfermode);
        canvas.drawPath(aVar.f4486i, paint);
        paint.setXfermode(null);
        if (containerState.mLayerType != 2) {
            canvas.restoreToCount(iSaveLayer);
        }
        if (aVar.f4481a != 0) {
            Paint paint2 = aVar.f4483f;
            if (paint2.getAlpha() == 0 || Color.alpha(aVar.b) == 0) {
                return;
            }
            canvas.save();
            paint2.setStrokeWidth(aVar.f4481a);
            paint2.setColor(aVar.b);
            canvas.drawPath(aVar.f4485h, paint2);
            canvas.restore();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f26482a.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f26482a;
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public final Rect getDirtyBounds() {
        return this.f26482a.getDirtyBounds();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f26482a.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f26482a.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return this.f26482a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        int i10 = Build.VERSION.SDK_INT;
        ContainerState containerState = this.f26482a;
        if (i10 < 30) {
            outline.setRoundRect(containerState.getBounds(), containerState.mRadius);
            return;
        }
        Rect bounds = containerState.getBounds();
        Ki.a aVar = this.b;
        float f10 = (aVar.f4481a == 0 || aVar.f4483f.getAlpha() == 0 || Color.alpha(aVar.b) == 0) ? 0.5f : (aVar.f4481a / 2.0f) + 0.5f;
        outline.setPath(aVar.a(new Path(), new RectF(bounds), aVar.f4482c, aVar.d, f10, f10));
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(@NonNull Rect rect) {
        return this.f26482a.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(@NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        super.inflate(resources, xmlPullParser, attributeSet, theme);
        int[] iArr = a.MiuixSmoothContainerDrawable;
        TypedArray typedArrayObtainAttributes = theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
        float dimensionPixelSize = typedArrayObtainAttributes.getDimensionPixelSize(a.MiuixSmoothContainerDrawable_android_radius, 0);
        boolean zIsNaN = Float.isNaN(dimensionPixelSize);
        Ki.a aVar = this.b;
        ContainerState containerState = this.f26482a;
        if (!zIsNaN) {
            if (dimensionPixelSize < 0.0f) {
                dimensionPixelSize = 0.0f;
            }
            containerState.mRadius = dimensionPixelSize;
            containerState.mRadii = null;
            aVar.d = dimensionPixelSize;
            aVar.f4482c = null;
            invalidateSelf();
        }
        int i10 = a.MiuixSmoothContainerDrawable_android_topLeftRadius;
        if (typedArrayObtainAttributes.hasValue(i10) || typedArrayObtainAttributes.hasValue(a.MiuixSmoothContainerDrawable_android_topRightRadius) || typedArrayObtainAttributes.hasValue(a.MiuixSmoothContainerDrawable_android_bottomRightRadius) || typedArrayObtainAttributes.hasValue(a.MiuixSmoothContainerDrawable_android_bottomLeftRadius)) {
            float dimensionPixelSize2 = typedArrayObtainAttributes.getDimensionPixelSize(i10, 0);
            float dimensionPixelSize3 = typedArrayObtainAttributes.getDimensionPixelSize(a.MiuixSmoothContainerDrawable_android_topRightRadius, 0);
            float dimensionPixelSize4 = typedArrayObtainAttributes.getDimensionPixelSize(a.MiuixSmoothContainerDrawable_android_bottomRightRadius, 0);
            float dimensionPixelSize5 = typedArrayObtainAttributes.getDimensionPixelSize(a.MiuixSmoothContainerDrawable_android_bottomLeftRadius, 0);
            float[] fArr = {dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize3, dimensionPixelSize3, dimensionPixelSize4, dimensionPixelSize4, dimensionPixelSize5, dimensionPixelSize5};
            containerState.mRadii = fArr;
            aVar.f4482c = fArr;
            invalidateSelf();
        }
        int dimensionPixelSize6 = typedArrayObtainAttributes.getDimensionPixelSize(a.MiuixSmoothContainerDrawable_miuix_strokeWidth, 0);
        if (containerState.mStrokeWidth != dimensionPixelSize6) {
            containerState.mStrokeWidth = dimensionPixelSize6;
            aVar.f4481a = dimensionPixelSize6;
            invalidateSelf();
        }
        int color = typedArrayObtainAttributes.getColor(a.MiuixSmoothContainerDrawable_miuix_strokeColor, 0);
        if (containerState.mStrokeColor != color) {
            containerState.mStrokeColor = color;
            aVar.b = color;
            invalidateSelf();
        }
        int i11 = typedArrayObtainAttributes.getInt(a.MiuixSmoothContainerDrawable_android_layerType, 0);
        if (i11 < 0 || i11 > 2) {
            throw new IllegalArgumentException("Layer type can only be one of: LAYER_TYPE_NONE, LAYER_TYPE_SOFTWARE or LAYER_TYPE_HARDWARE");
        }
        if (containerState.mLayerType != i11) {
            containerState.mLayerType = i11;
            invalidateSelf();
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
                ChildDrawable childDrawable = new ChildDrawable();
                Drawable drawableCreateFromXmlInner = Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet, theme);
                childDrawable.mDrawable = drawableCreateFromXmlInner;
                drawableCreateFromXmlInner.setCallback(this);
                containerState.mChildDrawable = childDrawable;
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
        return this.f26482a.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
        this.f26482a.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.f26482a.onBoundsChange(rect);
        Ki.a aVar = this.b;
        RectF rectF = aVar.e;
        rectF.set(rect.left - 0.5f, rect.top - 0.5f, rect.right + 0.5f, rect.bottom + 0.5f);
        float f10 = (aVar.f4481a == 0 || aVar.f4483f.getAlpha() == 0 || Color.alpha(aVar.b) == 0) ? 0.5f : (aVar.f4481a / 2.0f) + 0.5f;
        aVar.f4485h = aVar.a(aVar.f4485h, rectF, aVar.f4482c, aVar.d, f10, f10);
        Path path = aVar.f4486i;
        if (path != null) {
            path.reset();
        } else {
            aVar.f4486i = new Path();
        }
        aVar.f4486i.addRect(rectF, Path.Direction.CW);
        aVar.f4486i.op(aVar.f4485h, Path.Op.DIFFERENCE);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        return this.f26482a.onStateChange(iArr);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j10) {
        scheduleSelf(runnable, j10);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        this.f26482a.setAlpha(i10);
        this.b.f4483f.setAlpha(i10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setChangingConfigurations(int i10) {
        this.f26482a.setChangingConfigurations(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(@Nullable ColorFilter colorFilter) {
        this.f26482a.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setDither(boolean z4) {
        this.f26482a.setDither(z4);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setFilterBitmap(boolean z4) {
        this.f26482a.setFilterBitmap(z4);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
        unscheduleSelf(runnable);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public SmoothContainerDrawable() {
        this.b = new Ki.a();
        this.f26482a = new ContainerState();
    }

    private SmoothContainerDrawable(Resources resources, Resources.Theme theme, ContainerState containerState) {
        Ki.a aVar = new Ki.a();
        this.b = aVar;
        this.f26482a = new ContainerState(containerState, this, resources, theme);
        aVar.f4481a = containerState.mStrokeWidth;
        aVar.b = containerState.mStrokeColor;
        aVar.f4482c = containerState.mRadii;
        aVar.d = containerState.mRadius;
    }
}
