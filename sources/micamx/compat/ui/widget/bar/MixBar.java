package micamx.compat.ui.widget.bar;

import We.j;
import Xe.G;
import Xe.m;
import Xe.u;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.transition.ChangeBounds;
import android.transition.TransitionManager;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.view.GravityCompat;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.onetrack.b.e;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b3\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b\u0017\u0018\u00002\u00020\u0001:\u0002\f}J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0005¢\u0006\u0004\b\t\u0010\nR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR$\u0010\u0018\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010 \u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010(\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u00100\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R$\u00108\u001a\u0004\u0018\u0001018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u0010<\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010+\u001a\u0004\b:\u0010-\"\u0004\b;\u0010/R\"\u0010@\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010+\u001a\u0004\b>\u0010-\"\u0004\b?\u0010/R\"\u0010D\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010+\u001a\u0004\bB\u0010-\"\u0004\bC\u0010/R\"\u0010H\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010+\u001a\u0004\bF\u0010-\"\u0004\bG\u0010/R\"\u0010L\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010+\u001a\u0004\bJ\u0010-\"\u0004\bK\u0010/R\"\u0010P\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010+\u001a\u0004\bN\u0010-\"\u0004\bO\u0010/R\"\u0010T\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010+\u001a\u0004\bR\u0010-\"\u0004\bS\u0010/R\"\u0010X\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010+\u001a\u0004\bV\u0010-\"\u0004\bW\u0010/R\"\u0010\\\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bY\u0010+\u001a\u0004\bZ\u0010-\"\u0004\b[\u0010/R\"\u0010`\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b]\u0010+\u001a\u0004\b^\u0010-\"\u0004\b_\u0010/R\"\u0010d\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\ba\u0010+\u001a\u0004\bb\u0010-\"\u0004\bc\u0010/R$\u0010l\u001a\u0004\u0018\u00010e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\"\u0010t\u001a\u00020m8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bn\u0010o\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR\"\u0010|\u001a\u00020u8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bv\u0010w\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{¨\u0006~"}, d2 = {"Lmicamx/compat/ui/widget/bar/MixBar;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lmicamx/compat/ui/widget/bar/MixBar$a;", "adapter", "LWe/s;", "setAdapter", "(Lmicamx/compat/ui/widget/bar/MixBar$a;)V", "", "animation", "setConstraints", "(Z)V", "Landroid/util/AttributeSet;", "a", "Landroid/util/AttributeSet;", "getAttrs", "()Landroid/util/AttributeSet;", "attrs", "Landroid/graphics/Typeface;", "e", "Landroid/graphics/Typeface;", "getTextTypeface", "()Landroid/graphics/Typeface;", "setTextTypeface", "(Landroid/graphics/Typeface;)V", "textTypeface", "", "f", "F", "getTextSize", "()F", "setTextSize", "(F)V", "textSize", "", "g", "Ljava/lang/String;", "getTextFontFamily", "()Ljava/lang/String;", "setTextFontFamily", "(Ljava/lang/String;)V", "textFontFamily", "", "h", "I", "getTextFontWeight", "()I", "setTextFontWeight", "(I)V", "textFontWeight", "Landroid/text/TextUtils$TruncateAt;", "i", "Landroid/text/TextUtils$TruncateAt;", "getTextEllipsize", "()Landroid/text/TextUtils$TruncateAt;", "setTextEllipsize", "(Landroid/text/TextUtils$TruncateAt;)V", "textEllipsize", "j", "getTextColor", "setTextColor", "textColor", "k", "getMarginStart", "setMarginStart", "marginStart", e.f19985a, "getMarginEnd", "setMarginEnd", "marginEnd", "m", "getMarginBottom", "setMarginBottom", "marginBottom", "n", "getMarginTop", "setMarginTop", "marginTop", "o", "getItemHeight", "setItemHeight", "itemHeight", TtmlNode.TAG_P, "getItemWidth", "setItemWidth", "itemWidth", "q", "getImagePadding", "setImagePadding", "imagePadding", "r", "getTextPadding", "setTextPadding", "textPadding", "s", "getDisableColor", "setDisableColor", "disableColor", "t", "getTextMaxWidth", "setTextMaxWidth", "textMaxWidth", "Landroid/widget/ImageView$ScaleType;", "u", "Landroid/widget/ImageView$ScaleType;", "getScaleType", "()Landroid/widget/ImageView$ScaleType;", "setScaleType", "(Landroid/widget/ImageView$ScaleType;)V", "scaleType", "LYg/c;", "x", "LYg/c;", "getTextViewAttributes", "()LYg/c;", "setTextViewAttributes", "(LYg/c;)V", "textViewAttributes", "LYg/a;", "y", "LYg/a;", "getImageViewAttributes", "()LYg/a;", "setImageViewAttributes", "(LYg/a;)V", "imageViewAttributes", "b", "uicompat_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SuppressLint({"CustomViewStyleable", "Recycle"})
public class MixBar extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final AttributeSet attrs;
    public SortedMap<String, View> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SortedMap<String, View> f24185c;
    public SortedMap<String, View> d;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Typeface textTypeface;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public float textSize;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public String textFontFamily;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public int textFontWeight;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public TextUtils.TruncateAt textEllipsize;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    public int textColor;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public int marginStart;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    public int marginEnd;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    public int marginBottom;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    public int marginTop;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public int itemHeight;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public int itemWidth;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public int imagePadding;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    public int textPadding;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    public int disableColor;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    public int textMaxWidth;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    public ImageView.ScaleType scaleType;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public a f24202w;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    public Yg.c textViewAttributes;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    public Yg.a imageViewAttributes;

    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public MixBar f24205a;

        public abstract TreeMap a(int i10);
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public View f24206a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MixBar(Context context, AttributeSet attributeSet) {
        ImageView.ScaleType scaleType;
        super(context, attributeSet, 0);
        l.f(context, "context");
        l.f(context, "context");
        this.attrs = attributeSet;
        TreeMap treeMap = new TreeMap();
        G.O(treeMap, new j[0]);
        this.b = treeMap;
        TreeMap treeMap2 = new TreeMap();
        G.O(treeMap2, new j[0]);
        this.f24185c = treeMap2;
        TreeMap treeMap3 = new TreeMap();
        G.O(treeMap3, new j[0]);
        this.d = treeMap3;
        this.textFontFamily = "";
        this.textFontWeight = -1;
        this.disableColor = getResources().getColor(Xg.a.on_surface_disabled);
        Yg.c cVar = new Yg.c(0);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Xg.e.InnerTextView);
            l.e(typedArrayObtainStyledAttributes, "context.obtainStyledAttr….styleable.InnerTextView)");
            cVar.f10390a = typedArrayObtainStyledAttributes.getString(Xg.e.InnerTextView_android_text);
            int i10 = Xg.e.InnerTextView_android_textColor;
            ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(i10);
            if (colorStateList == null || !colorStateList.isStateful()) {
                cVar.b = typedArrayObtainStyledAttributes.getColor(i10, -1);
            } else {
                cVar.f10391c = colorStateList;
            }
            cVar.d = typedArrayObtainStyledAttributes.getDimension(Xg.e.InnerTextView_android_textSize, context.getResources().getDimension(Xg.b.square_button_text_size));
            cVar.f10396j = typedArrayObtainStyledAttributes.getResourceId(Xg.e.InnerTextView_autoSizePresetSizes, cVar.f10396j);
            cVar.e = typedArrayObtainStyledAttributes.getString(Xg.e.InnerTextView_android_fontFamily);
            cVar.f10392f = typedArrayObtainStyledAttributes.getInt(Xg.e.InnerTextView_android_textFontWeight, -1);
            cVar.f10393g = typedArrayObtainStyledAttributes.getInt(Xg.e.InnerTextView_android_maxLines, cVar.f10393g);
            cVar.f10394h = typedArrayObtainStyledAttributes.getDimensionPixelSize(Xg.e.InnerTextView_android_autoSizeMaxTextSize, cVar.f10394h);
            cVar.f10395i = typedArrayObtainStyledAttributes.getDimensionPixelSize(Xg.e.InnerTextView_android_autoSizeMinTextSize, cVar.f10395i);
            int i11 = typedArrayObtainStyledAttributes.getInt(Xg.e.InnerTextView_android_ellipsize, 0);
            cVar.f10397k = i11 != 1 ? i11 != 2 ? i11 != 3 ? null : TextUtils.TruncateAt.END : TextUtils.TruncateAt.MIDDLE : TextUtils.TruncateAt.START;
            typedArrayObtainStyledAttributes.recycle();
        }
        this.textViewAttributes = cVar;
        Yg.a aVar = new Yg.a(0);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, Xg.e.InnerImageView, 0, 0);
            l.e(typedArrayObtainStyledAttributes2, "context.obtainStyledAttr…ble.InnerImageView, 0, 0)");
            aVar.f10387a = typedArrayObtainStyledAttributes2.getDrawable(Xg.e.InnerImageView_android_src);
            switch (typedArrayObtainStyledAttributes2.getInt(Xg.e.InnerImageView_android_scaleType, -1)) {
                case 0:
                    scaleType = ImageView.ScaleType.MATRIX;
                    break;
                case 1:
                    scaleType = ImageView.ScaleType.FIT_XY;
                    break;
                case 2:
                    scaleType = ImageView.ScaleType.FIT_START;
                    break;
                case 3:
                    scaleType = ImageView.ScaleType.FIT_CENTER;
                    break;
                case 4:
                    scaleType = ImageView.ScaleType.FIT_END;
                    break;
                case 5:
                    scaleType = ImageView.ScaleType.CENTER;
                    break;
                case 6:
                    scaleType = ImageView.ScaleType.CENTER_CROP;
                    break;
                case 7:
                    scaleType = ImageView.ScaleType.CENTER_INSIDE;
                    break;
                default:
                    scaleType = ImageView.ScaleType.CENTER_INSIDE;
                    break;
            }
            aVar.b = scaleType;
            typedArrayObtainStyledAttributes2.recycle();
        }
        this.imageViewAttributes = aVar;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes3 = context.getTheme().obtainStyledAttributes(attributeSet, Xg.e.MixBar, 0, 0);
            l.e(typedArrayObtainStyledAttributes3, "context.theme.obtainStyl…ixBar, 0, 0\n            )");
            try {
                int i12 = Xg.e.MixBar_mbMarginStart;
                Resources resources = getResources();
                int i13 = Xg.b.mix_bar_item_margin;
                this.marginStart = (int) typedArrayObtainStyledAttributes3.getDimension(i12, resources.getDimension(i13));
                this.marginEnd = (int) typedArrayObtainStyledAttributes3.getDimension(Xg.e.MixBar_mbMarginEnd, getResources().getDimension(i13));
                this.marginTop = (int) typedArrayObtainStyledAttributes3.getDimension(Xg.e.MixBar_mbMarginTop, getResources().getDimension(i13));
                this.itemHeight = typedArrayObtainStyledAttributes3.getDimensionPixelSize(Xg.e.MixBar_mbItemHeight, this.itemHeight);
                this.itemWidth = typedArrayObtainStyledAttributes3.getDimensionPixelSize(Xg.e.MixBar_mbItemWidth, this.itemWidth);
                this.imagePadding = typedArrayObtainStyledAttributes3.getDimensionPixelSize(Xg.e.MixBar_mbImagePadding, this.imagePadding);
                this.textPadding = typedArrayObtainStyledAttributes3.getDimensionPixelSize(Xg.e.MixBar_mbTextPadding, this.textPadding);
                this.marginBottom = (int) typedArrayObtainStyledAttributes3.getDimension(Xg.e.MixBar_mbMarginBottom, getResources().getDimension(i13));
                this.disableColor = typedArrayObtainStyledAttributes3.getColor(Xg.e.MixBar_mbDisableColor, this.disableColor);
                this.textMaxWidth = typedArrayObtainStyledAttributes3.getDimensionPixelSize(Xg.e.MixBar_textMaxWidth, 0);
            } finally {
                typedArrayObtainStyledAttributes3.recycle();
            }
        }
    }

    public static void k(ConstraintSet constraintSet, MixBar mixBar, List list, boolean z4, boolean z7, boolean z10, int i10) {
        boolean z11 = (i10 & 8) != 0 ? false : z4;
        boolean z12 = (i10 & 16) != 0 ? false : z7;
        boolean z13 = (i10 & 32) != 0 ? false : z10;
        int i11 = 0;
        for (Object obj : list) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                m.E();
                throw null;
            }
            View view = (View) obj;
            if (z13 && list.size() == 1) {
                constraintSet.connect(view.getId(), 6, 0, 6, mixBar.marginStart);
                constraintSet.connect(view.getId(), 7, 0, 7, mixBar.marginEnd);
            } else if (z13 && i11 == 0) {
                constraintSet.connect(view.getId(), 6, 0, 6, mixBar.marginStart);
                int id2 = view.getId();
                View view2 = (View) u.X(i12, list);
                constraintSet.connect(id2, 7, view2 != null ? view2.getId() : 0, 6, mixBar.marginEnd);
            } else if (z13 && i11 == list.size() - 1) {
                constraintSet.connect(view.getId(), 6, ((View) list.get(i11 - 1)).getId(), 7, mixBar.marginStart);
                constraintSet.connect(view.getId(), 7, 0, 7, mixBar.marginEnd);
            } else if (z13) {
                constraintSet.connect(view.getId(), 6, ((View) list.get(i11 - 1)).getId(), 7, mixBar.marginStart);
                constraintSet.connect(view.getId(), 7, ((View) list.get(i12)).getId(), 6, mixBar.marginEnd);
            } else if (z11) {
                if (i11 == 0) {
                    constraintSet.connect(view.getId(), 6, 0, 6, view instanceof TextView ? 0 : mixBar.marginStart);
                } else {
                    int i13 = i11 - 1;
                    constraintSet.connect(view.getId(), 6, ((View) list.get(i13)).getId(), 7, ((list.get(i13) instanceof TextView) || (view instanceof TextView)) ? 0 : mixBar.marginStart);
                }
            } else if (z12) {
                if (i11 == 0) {
                    constraintSet.connect(view.getId(), 7, 0, 7, view instanceof TextView ? 0 : mixBar.marginEnd);
                } else {
                    int i14 = i11 - 1;
                    constraintSet.connect(view.getId(), 7, ((View) list.get(i14)).getId(), 6, ((list.get(i14) instanceof TextView) || (view instanceof TextView)) ? 0 : mixBar.marginEnd);
                }
            }
            constraintSet.connect(view.getId(), 3, 0, 3, 0);
            constraintSet.connect(view.getId(), 4, 0, 4, 0);
            i11 = i12;
        }
    }

    public final void b(Map<String, View> map) {
        Iterator<Map.Entry<String, View>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            addView(it.next().getValue());
        }
    }

    public final AttributeSet getAttrs() {
        return this.attrs;
    }

    public final int getDisableColor() {
        return this.disableColor;
    }

    public final int getImagePadding() {
        return this.imagePadding;
    }

    public final Yg.a getImageViewAttributes() {
        return this.imageViewAttributes;
    }

    public final int getItemHeight() {
        return this.itemHeight;
    }

    public final int getItemWidth() {
        return this.itemWidth;
    }

    public final int getMarginBottom() {
        return this.marginBottom;
    }

    public final int getMarginEnd() {
        return this.marginEnd;
    }

    public final int getMarginStart() {
        return this.marginStart;
    }

    public final int getMarginTop() {
        return this.marginTop;
    }

    public final ImageView.ScaleType getScaleType() {
        return this.scaleType;
    }

    public final int getTextColor() {
        return this.textColor;
    }

    public final TextUtils.TruncateAt getTextEllipsize() {
        return this.textEllipsize;
    }

    public final String getTextFontFamily() {
        return this.textFontFamily;
    }

    public final int getTextFontWeight() {
        return this.textFontWeight;
    }

    public final int getTextMaxWidth() {
        return this.textMaxWidth;
    }

    public final int getTextPadding() {
        return this.textPadding;
    }

    public final float getTextSize() {
        return this.textSize;
    }

    public final Typeface getTextTypeface() {
        return this.textTypeface;
    }

    public final Yg.c getTextViewAttributes() {
        return this.textViewAttributes;
    }

    public final void i() {
        removeAllViews();
        a aVar = this.f24202w;
        if (aVar != null) {
            this.b = aVar.a(GravityCompat.START);
            this.d = aVar.a(17);
            this.f24185c = aVar.a(GravityCompat.END);
            b(this.b);
            b(this.d);
            b(this.f24185c);
        }
        setConstraints(true);
    }

    public final void setAdapter(a adapter) {
        l.f(adapter, "adapter");
        this.f24202w = adapter;
        adapter.f24205a = this;
        i();
    }

    public final void setConstraints(boolean animation) {
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(this);
        if (this.f24202w != null) {
            SortedMap<String, View> sortedMap = this.b;
            l.f(sortedMap, "<this>");
            Collection collectionValues = new TreeMap((Map) sortedMap).values();
            l.e(collectionValues, "leftViews.toSortedMap().values");
            k(constraintSet, this, u.s0(collectionValues), true, false, false, 48);
            Collection<View> collectionValues2 = this.d.values();
            l.e(collectionValues2, "centerViews.values");
            k(constraintSet, this, u.s0(collectionValues2), false, false, true, 24);
            Collection<View> collectionValues3 = this.f24185c.values();
            l.e(collectionValues3, "rightViews.values");
            k(constraintSet, this, u.s0(collectionValues3), false, true, false, 40);
        }
        if (animation) {
            ChangeBounds changeBounds = new ChangeBounds();
            changeBounds.setDuration(300L);
            changeBounds.setInterpolator(new AccelerateDecelerateInterpolator());
            TransitionManager.beginDelayedTransition(this, changeBounds);
        }
        constraintSet.applyTo(this);
    }

    public final void setDisableColor(int i10) {
        this.disableColor = i10;
    }

    public final void setImagePadding(int i10) {
        this.imagePadding = i10;
    }

    public final void setImageViewAttributes(Yg.a aVar) {
        l.f(aVar, "<set-?>");
        this.imageViewAttributes = aVar;
    }

    public final void setItemHeight(int i10) {
        this.itemHeight = i10;
    }

    public final void setItemWidth(int i10) {
        this.itemWidth = i10;
    }

    public final void setMarginBottom(int i10) {
        this.marginBottom = i10;
    }

    public final void setMarginEnd(int i10) {
        this.marginEnd = i10;
    }

    public final void setMarginStart(int i10) {
        this.marginStart = i10;
    }

    public final void setMarginTop(int i10) {
        this.marginTop = i10;
    }

    public final void setScaleType(ImageView.ScaleType scaleType) {
        this.scaleType = scaleType;
    }

    public final void setTextColor(int i10) {
        this.textColor = i10;
    }

    public final void setTextEllipsize(TextUtils.TruncateAt truncateAt) {
        this.textEllipsize = truncateAt;
    }

    public final void setTextFontFamily(String str) {
        this.textFontFamily = str;
    }

    public final void setTextFontWeight(int i10) {
        this.textFontWeight = i10;
    }

    public final void setTextMaxWidth(int i10) {
        this.textMaxWidth = i10;
    }

    public final void setTextPadding(int i10) {
        this.textPadding = i10;
    }

    public final void setTextSize(float f10) {
        this.textSize = f10;
    }

    public final void setTextTypeface(Typeface typeface) {
        this.textTypeface = typeface;
    }

    public final void setTextViewAttributes(Yg.c cVar) {
        l.f(cVar, "<set-?>");
        this.textViewAttributes = cVar;
    }
}
