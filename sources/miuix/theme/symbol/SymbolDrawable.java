package miuix.theme.symbol;

import Qi.a;
import Qi.b;
import android.R;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.StateSet;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.android.camera.module.LongExposureModule;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes7.dex */
public class SymbolDrawable extends Drawable {
    private static final int[] STATE_DISABLED = {-16842910};
    private static final int[] STATE_PRESSED = {R.attr.state_enabled, R.attr.state_pressed};
    private boolean autoMirroredCompat;
    private b<Paint> backgroundBrush;
    private b<Paint> backgroundContourBrush;
    private int backgroundContourWidthPx;
    private int compatAlpha;
    private b<Paint> contourBrush;
    private int contourWidthPx;
    private float disabledAlpha;
    private boolean drawBackgroundContour;
    private boolean drawContour;
    private int drawIconColor;
    private int effectiveIconColor;
    private int effectiveShadowColor;
    private String fontPath;
    private b<TextPaint> iconBrush;
    private ColorFilter iconColorFilter;
    private int iconHeight;
    private int iconOffsetXPx;
    private int iconOffsetYPx;
    private int iconSize;
    private String iconText;
    private int iconWidth;
    private boolean invalidateShadowEnabled;
    private boolean invalidationEnabled;
    private float normalAlpha;
    private Rect paddingBounds;
    private int paddingPx;
    private float pressedAlpha;
    private Resources res;
    private boolean respectFontBounds;
    private float roundedCornerRxPx;
    private float roundedCornerRyPx;

    @Nullable
    private ColorStateList shadowColor;
    private float shadowDx;
    private float shadowDy;
    private float shadowRadius;
    private int sizeXPx;
    private int sizeYPx;
    private Rect textBound;
    private Point textBoundOffset;
    private Resources.Theme theme;

    @Nullable
    private ColorStateList tint;
    private ColorFilter tintFilter;
    private PorterDuff.Mode tintPorterMode;
    private Typeface typeface;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public SymbolDrawable() {
        this.iconBrush = new b<>(new TextPaint(1));
        this.backgroundContourBrush = new b<>(new Paint(1));
        this.backgroundBrush = new b<>(new Paint(1));
        this.contourBrush = new b<>(new Paint(1));
        this.paddingBounds = new Rect();
        this.textBound = new Rect();
        this.textBoundOffset = new Point();
        this.tintPorterMode = PorterDuff.Mode.SRC_IN;
        this.effectiveIconColor = 0;
        this.drawIconColor = 0;
        this.compatAlpha = 255;
        this.autoMirroredCompat = false;
        this.invalidationEnabled = true;
        this.invalidateShadowEnabled = true;
        this.sizeXPx = -1;
        this.sizeYPx = -1;
        this.respectFontBounds = false;
        this.drawContour = false;
        this.drawBackgroundContour = false;
        this.roundedCornerRxPx = -1.0f;
        this.roundedCornerRyPx = -1.0f;
        this.paddingPx = 0;
        this.contourWidthPx = 0;
        this.backgroundContourWidthPx = 0;
        this.iconOffsetXPx = 0;
        this.iconOffsetYPx = 0;
        this.shadowRadius = 0.0f;
        this.shadowDx = 0.0f;
        this.shadowDy = 0.0f;
        this.normalAlpha = 0.8f;
        this.pressedAlpha = 0.5f;
        this.disabledAlpha = 0.3f;
        this.typeface = null;
    }

    private void init(Resources resources, AttributeSet attributeSet, Resources.Theme theme) {
        float f10;
        float f11;
        int i10;
        this.res = resources;
        this.theme = theme;
        TypedArray typedArrayObtainStyledAttributes = theme != null ? theme.obtainStyledAttributes(attributeSet, Pi.b.SymbolDrawable, 0, 0) : resources.obtainAttributes(attributeSet, Pi.b.SymbolDrawable);
        this.tint = typedArrayObtainStyledAttributes.getColorStateList(Pi.b.SymbolDrawable_symbolTintColor);
        this.fontPath = typedArrayObtainStyledAttributes.getString(Pi.b.SymbolDrawable_android_fontFamily);
        this.shadowColor = typedArrayObtainStyledAttributes.getColorStateList(Pi.b.SymbolDrawable_symbolShadowColor);
        this.shadowDx = typedArrayObtainStyledAttributes.getDimension(Pi.b.SymbolDrawable_symbolShadowDx, 0.0f);
        this.shadowDy = typedArrayObtainStyledAttributes.getDimension(Pi.b.SymbolDrawable_symbolShadowDy, 0.0f);
        this.shadowRadius = typedArrayObtainStyledAttributes.getDimension(Pi.b.SymbolDrawable_symbolShadowRadius, 0.0f);
        this.normalAlpha = typedArrayObtainStyledAttributes.getFloat(Pi.b.SymbolDrawable_symbolNormalAlpha, 1.0f);
        this.pressedAlpha = typedArrayObtainStyledAttributes.getFloat(Pi.b.SymbolDrawable_symbolPressedAlpha, 0.0f);
        this.disabledAlpha = typedArrayObtainStyledAttributes.getFloat(Pi.b.SymbolDrawable_symbolDisabledAlpha, 0.0f);
        this.iconWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(Pi.b.SymbolDrawable_symbolIconWidth, 0);
        this.iconHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(Pi.b.SymbolDrawable_symbolIconHeight, 0);
        this.iconSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(Pi.b.SymbolDrawable_symbolIconSize, 0);
        this.autoMirroredCompat = typedArrayObtainStyledAttributes.getBoolean(Pi.b.SymbolDrawable_symbolAutoMirroredCompat, false);
        int i11 = Pi.b.SymbolDrawable_symbolText;
        if (typedArrayObtainStyledAttributes.hasValue(i11)) {
            this.iconText = typedArrayObtainStyledAttributes.getString(i11);
        }
        StringBuilder sb2 = new StringBuilder("'wght' ");
        int iA = a.a(resources.getConfiguration());
        if (iA < 0) {
            i10 = ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION;
        } else if (iA > 100) {
            i10 = LongExposureModule.NEXT_UPDATE_DELAY;
        } else if (iA == 50) {
            i10 = 330;
        } else {
            if (iA < 50) {
                f10 = ((iA * 1.0f) * 80.0f) / 50.0f;
                f11 = 250.0f;
            } else {
                f10 = (((iA - 50) * 1.0f) * 170.0f) / 50.0f;
                f11 = 330.0f;
            }
            i10 = (int) (f10 + f11);
        }
        sb2.append(i10);
        String string = sb2.toString();
        try {
            AssetManager assets = resources.getAssets();
            String str = this.fontPath;
            if (str == null) {
                str = "fonts/misymbol_vf.ttf";
            }
            this.typeface = new Typeface.Builder(assets, str).setFontVariationSettings(string).build();
        } catch (Exception e) {
            Log.w("MiuixSymbol", "Warning!! fontPath=" + this.fontPath + " build typeface failed: " + e);
            this.typeface = new Typeface.Builder("fonts/misymbol_vf.ttf").setFontVariationSettings(string).build();
        }
        typedArrayObtainStyledAttributes.recycle();
        int i12 = this.iconHeight;
        if (i12 > 0 || this.iconWidth > 0) {
            this.paddingPx = (i12 - this.iconSize) / 2;
        }
        initBrushes(this.typeface);
        if (this.tint != null) {
            updateTintColor();
        }
        setAlphaF(this.normalAlpha);
    }

    private void initBrushes(Typeface typeface) {
        ((TextPaint) this.iconBrush.f8104a).setTypeface(typeface);
        ((TextPaint) this.iconBrush.f8104a).setStyle(Paint.Style.FILL);
        ((TextPaint) this.iconBrush.f8104a).setTextAlign(Paint.Align.LEFT);
        ((TextPaint) this.iconBrush.f8104a).setUnderlineText(false);
        updateShadow();
        T t10 = this.contourBrush.f8104a;
        Paint.Style style = Paint.Style.STROKE;
        t10.setStyle(style);
        this.backgroundContourBrush.f8104a.setStyle(style);
    }

    private boolean needMirroring() {
        return this.autoMirroredCompat && DrawableCompat.getLayoutDirection(this) == 1;
    }

    private void offsetIcon(Rect rect) {
        if (this.respectFontBounds) {
            this.textBoundOffset.set(this.iconOffsetXPx, this.iconOffsetYPx);
            return;
        }
        int iWidth = (rect.width() - this.textBound.width()) / 2;
        int iHeight = (rect.height() - this.textBound.height()) / 2;
        Point point = this.textBoundOffset;
        int i10 = iWidth + this.iconOffsetXPx;
        Rect rect2 = this.textBound;
        point.set(i10 - rect2.left, (iHeight + this.iconOffsetYPx) - rect2.bottom);
    }

    private void setAlphaF(float f10) {
        setAlpha((int) (f10 * 255.0f));
    }

    private boolean toDisabledState() {
        setAlphaF(this.disabledAlpha);
        return true;
    }

    private boolean toNormalState() {
        setAlphaF(this.normalAlpha);
        return true;
    }

    private boolean toPressedState() {
        setAlphaF(this.pressedAlpha);
        return true;
    }

    private int updateColorWithAlpha(int i10, int i11) {
        return ((((i10 >>> 24) * i11) / 255) << 24) | (i10 & ViewCompat.MEASURED_SIZE_MASK);
    }

    private void updatePaddingBounds(Rect rect) {
        int i10 = this.paddingPx;
        if (i10 < 0 || i10 * 2 > rect.width() || this.paddingPx * 2 > rect.height()) {
            return;
        }
        Rect rect2 = this.paddingBounds;
        int i11 = rect.left;
        int i12 = this.paddingPx;
        rect2.set(i11 + i12, rect.top + i12, rect.right - i12, rect.bottom - i12);
    }

    private void updateShadow() {
        ColorStateList colorStateList = this.shadowColor;
        if (colorStateList == null) {
            ((TextPaint) this.iconBrush.f8104a).clearShadowLayer();
            return;
        }
        int colorForState = colorStateList.getColorForState(getState(), this.shadowColor.getDefaultColor());
        this.effectiveShadowColor = colorForState;
        if (colorForState == 0) {
            ((TextPaint) this.iconBrush.f8104a).clearShadowLayer();
        } else {
            ((TextPaint) this.iconBrush.f8104a).setShadowLayer(this.shadowRadius, this.shadowDx, this.shadowDy, colorForState);
        }
    }

    private void updateTextBounds() {
        String str = this.iconText;
        int iHeight = this.iconSize;
        if (iHeight <= 0) {
            iHeight = this.paddingBounds.height();
        }
        ((TextPaint) this.iconBrush.f8104a).setTextSize(iHeight);
        ((TextPaint) this.iconBrush.f8104a).getTextBounds(str, 0, str.length(), this.textBound);
    }

    private void updateTintColor() {
        ColorStateList colorStateList = this.tint;
        if (colorStateList == null) {
            this.tintFilter = null;
        } else {
            this.effectiveIconColor = colorStateList.getColorForState(getState(), 0);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void clearColorFilter() {
        this.iconColorFilter = null;
    }

    public SymbolDrawable copy(SymbolDrawable symbolDrawable, Resources resources, Resources.Theme theme, Typeface typeface, int i10, int i11, int i12, int i13, String str, boolean z4, int i14, int i15, boolean z7, boolean z10, boolean z11, float f10, float f11, int i16, int i17, int i18, int i19, int i20, float f12, float f13, float f14, ColorStateList colorStateList, ColorStateList colorStateList2, PorterDuff.Mode mode, ColorFilter colorFilter) {
        SymbolDrawable symbolDrawable2 = symbolDrawable != null ? symbolDrawable : new SymbolDrawable(resources, theme, str, typeface, i10, i11, i12, colorStateList2);
        symbolDrawable2.compatAlpha = i13 != 0 ? i13 : this.compatAlpha;
        symbolDrawable2.iconText = str != null ? str : this.iconText;
        symbolDrawable2.autoMirroredCompat = z4;
        int i21 = i14;
        if (i21 == -1) {
            i21 = this.sizeXPx;
        }
        symbolDrawable2.sizeXPx = i21;
        int i22 = i15;
        if (i22 == -1) {
            i22 = this.sizeYPx;
        }
        symbolDrawable2.sizeYPx = i22;
        symbolDrawable2.respectFontBounds = z7;
        symbolDrawable2.drawContour = z10;
        symbolDrawable2.drawBackgroundContour = z11;
        symbolDrawable2.roundedCornerRxPx = f10 != -1.0f ? f10 : this.roundedCornerRxPx;
        symbolDrawable2.roundedCornerRyPx = f11 != -1.0f ? f11 : this.roundedCornerRyPx;
        symbolDrawable2.paddingPx = i16 != 0 ? i16 : this.paddingPx;
        symbolDrawable2.contourWidthPx = i17 != 0 ? i17 : this.contourWidthPx;
        symbolDrawable2.backgroundContourWidthPx = i18 != 0 ? i18 : this.backgroundContourWidthPx;
        symbolDrawable2.iconOffsetXPx = i19 != 0 ? i19 : this.iconOffsetXPx;
        symbolDrawable2.iconOffsetYPx = i20 != 0 ? i20 : this.iconOffsetYPx;
        symbolDrawable2.shadowRadius = f12 != 0.0f ? f12 : this.shadowRadius;
        symbolDrawable2.shadowDx = f13 != 0.0f ? f13 : this.shadowDx;
        symbolDrawable2.shadowDy = f14 != 0.0f ? f14 : this.shadowDy;
        symbolDrawable2.shadowColor = colorStateList != null ? colorStateList : this.shadowColor;
        symbolDrawable2.tint = colorStateList2 != null ? colorStateList2 : this.tint;
        symbolDrawable2.tintPorterMode = mode != null ? mode : this.tintPorterMode;
        symbolDrawable2.iconColorFilter = colorFilter != null ? colorFilter : this.iconColorFilter;
        return symbolDrawable2;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.iconText == null) {
            return;
        }
        Rect bounds = getBounds();
        updatePaddingBounds(bounds);
        updateTextBounds();
        offsetIcon(bounds);
        if (needMirroring()) {
            canvas.translate(bounds.right - bounds.left, bounds.top);
            canvas.scale(-1.0f, 1.0f);
        } else {
            canvas.translate(bounds.left, bounds.top);
        }
        if (this.roundedCornerRyPx > -1.0f && this.roundedCornerRxPx > -1.0f) {
            if (this.drawBackgroundContour) {
                float f10 = this.backgroundContourWidthPx / 2.0f;
                RectF rectF = new RectF(f10, f10, bounds.width() - f10, bounds.height() - f10);
                canvas.drawRoundRect(rectF, this.roundedCornerRxPx, this.roundedCornerRyPx, this.backgroundBrush.f8104a);
                canvas.drawRoundRect(rectF, this.roundedCornerRxPx, this.roundedCornerRyPx, this.backgroundContourBrush.f8104a);
            } else {
                canvas.drawRoundRect(new RectF(0.0f, 0.0f, bounds.width(), bounds.height()), this.roundedCornerRxPx, this.roundedCornerRyPx, this.backgroundBrush.f8104a);
            }
        }
        ColorFilter colorFilter = this.iconColorFilter;
        if (colorFilter != null) {
            ((TextPaint) this.iconBrush.f8104a).setColorFilter(colorFilter);
        } else {
            ((TextPaint) this.iconBrush.f8104a).setColorFilter(null);
            int i10 = this.effectiveIconColor;
            if (i10 != 0) {
                ((TextPaint) this.iconBrush.f8104a).setColor(updateColorWithAlpha(i10, this.compatAlpha));
            }
        }
        if (this.respectFontBounds) {
            String str = this.iconText;
            int length = str.length();
            Point point = this.textBoundOffset;
            canvas.drawText(str, 0, length, point.x, (-this.textBound.top) + point.y, this.iconBrush.f8104a);
        } else {
            String str2 = this.iconText;
            canvas.drawText(str2, 0, str2.length(), this.textBoundOffset.x, this.textBound.height() + this.textBoundOffset.y, this.iconBrush.f8104a);
        }
        if (!needMirroring()) {
            canvas.translate(-bounds.left, -bounds.top);
        } else {
            canvas.translate(-(bounds.right - bounds.left), -bounds.top);
            canvas.scale(1.0f, -1.0f);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.compatAlpha;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        int i10 = this.iconHeight;
        return i10 == 0 ? super.getIntrinsicHeight() : i10;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        int i10 = this.iconWidth;
        return i10 == 0 ? super.getIntrinsicWidth() : i10;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        if (this.tintFilter == null && this.iconColorFilter == null) {
            int i10 = this.compatAlpha;
            if (i10 == 255) {
                return -1;
            }
            if (i10 == 0) {
                return -2;
            }
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        init(resources, attributeSet, theme);
        super.inflate(resources, xmlPullParser, attributeSet, theme);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean z4 = true;
        boolean z7 = this.backgroundContourBrush.a(iArr) || (this.backgroundBrush.a(iArr) || (this.contourBrush.a(iArr) || this.iconBrush.a(iArr)));
        if (this.tint != null) {
            updateTintColor();
        } else {
            z4 = z7;
        }
        updateShadow();
        if (StateSet.stateSetMatches(STATE_DISABLED, iArr)) {
            toDisabledState();
            return z4;
        }
        if (StateSet.stateSetMatches(STATE_PRESSED, iArr)) {
            toPressedState();
            return z4;
        }
        toNormalState();
        return z4;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@IntRange(from = 0, to = IjkMediaMeta.AV_CH_LAYOUT_7POINT1_WIDE_BACK) int i10) {
        T t10 = this.iconBrush.f8104a;
        if (t10.getAlpha() != i10) {
            t10.setAlpha(i10);
        }
        T t11 = this.contourBrush.f8104a;
        if (t11.getAlpha() != i10) {
            t11.setAlpha(i10);
        }
        T t12 = this.backgroundBrush.f8104a;
        if (t12.getAlpha() != i10) {
            t12.setAlpha(i10);
        }
        T t13 = this.backgroundContourBrush.f8104a;
        if (t13.getAlpha() != i10) {
            t13.setAlpha(i10);
        }
        this.compatAlpha = i10;
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.iconColorFilter = colorFilter;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setShadow(int i10, float f10, float f11, float f12) {
        this.shadowColor = ColorStateList.valueOf(i10);
        this.shadowDx = f10;
        this.shadowDy = f11;
        this.shadowRadius = f12;
        updateShadow();
        invalidateSelf();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setShadowColor(int i10) {
        this.shadowColor = ColorStateList.valueOf(i10);
        updateShadow();
        invalidateSelf();
    }

    public void setShadowDx(float f10) {
        if (this.shadowDx != f10) {
            this.shadowDx = f10;
            updateShadow();
            invalidateSelf();
        }
    }

    public void setShadowDy(float f10) {
        if (this.shadowDy != f10) {
            this.shadowDy = f10;
            updateShadow();
            invalidateSelf();
        }
    }

    public void setShadowRadius(float f10) {
        if (this.shadowRadius != f10) {
            this.shadowRadius = f10;
            updateShadow();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setState(@Nullable int[] iArr) {
        if (iArr != null) {
            return super.setState(iArr);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(@Nullable ColorStateList colorStateList) {
        if (this.tint != colorStateList) {
            this.tint = colorStateList;
            updateTintColor();
            invalidateSelf();
        }
    }

    public void setShadowColor(@Nullable ColorStateList colorStateList) {
        if (this.shadowColor != colorStateList) {
            this.shadowColor = colorStateList;
            updateShadow();
            invalidateSelf();
        }
    }

    public void setShadow(@Nullable ColorStateList colorStateList, float f10, float f11, float f12) {
        this.shadowColor = colorStateList;
        this.shadowDx = f10;
        this.shadowDy = f11;
        this.shadowRadius = f12;
        updateShadow();
        invalidateSelf();
    }

    public SymbolDrawable(Context context, @NonNull String str, @NonNull Typeface typeface, int i10, int i11, ColorStateList colorStateList) {
        this(context.getResources(), context.getTheme(), str, typeface, i10, i10, i11, colorStateList);
    }

    public SymbolDrawable(Resources resources, Resources.Theme theme, @NonNull String str, @NonNull Typeface typeface, int i10, int i11, int i12, ColorStateList colorStateList) {
        this.iconBrush = new b<>(new TextPaint(1));
        this.backgroundContourBrush = new b<>(new Paint(1));
        this.backgroundBrush = new b<>(new Paint(1));
        this.contourBrush = new b<>(new Paint(1));
        this.paddingBounds = new Rect();
        this.textBound = new Rect();
        this.textBoundOffset = new Point();
        this.tintPorterMode = PorterDuff.Mode.SRC_IN;
        this.effectiveIconColor = 0;
        this.drawIconColor = 0;
        this.compatAlpha = 255;
        this.autoMirroredCompat = false;
        this.invalidationEnabled = true;
        this.invalidateShadowEnabled = true;
        this.sizeXPx = -1;
        this.sizeYPx = -1;
        this.respectFontBounds = false;
        this.drawContour = false;
        this.drawBackgroundContour = false;
        this.roundedCornerRxPx = -1.0f;
        this.roundedCornerRyPx = -1.0f;
        this.paddingPx = 0;
        this.contourWidthPx = 0;
        this.backgroundContourWidthPx = 0;
        this.iconOffsetXPx = 0;
        this.iconOffsetYPx = 0;
        this.shadowRadius = 0.0f;
        this.shadowDx = 0.0f;
        this.shadowDy = 0.0f;
        this.normalAlpha = 0.8f;
        this.pressedAlpha = 0.5f;
        this.disabledAlpha = 0.3f;
        this.res = resources;
        this.theme = theme;
        this.iconText = str;
        this.typeface = typeface;
        if (i10 > 0) {
            this.iconWidth = i10;
        }
        if (i11 > 0) {
            this.iconHeight = i11;
        }
        if (i12 > 0) {
            this.iconSize = i12;
        }
        this.tint = colorStateList;
        initBrushes(typeface);
    }
}
