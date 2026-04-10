package com.android.camera.ui.color;

import A.C0542c0;
import A.C0589l2;
import A.C0628t2;
import A.E3;
import A.S;
import A.X;
import K2.j;
import We.s;
import Xe.m;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import cc.C1439d;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.ui.color.ColorPickerView;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import f5.InterfaceC2335a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import miuix.animation.Folme;
import miuix.animation.IStateStyle;
import miuix.animation.base.AnimConfig;
import miuix.animation.listener.TransitionListener;
import miuix.animation.listener.UpdateInfo;
import miuix.animation.utils.EaseManager;
import rf.C3247e;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0018\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \u008e\u00012\u00020\u0001:\u0004\u008e\u0001\u008f\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010Q\u001a\u00020R2\b\u0010S\u001a\u0004\u0018\u00010TH\u0016J0\u0010U\u001a\u00020R2\u0006\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020\u00072\u0006\u0010Y\u001a\u00020\u00072\u0006\u0010Z\u001a\u00020\u00072\u0006\u0010[\u001a\u00020\u0007H\u0014J(\u0010\\\u001a\u00020R2\u0006\u0010]\u001a\u00020\u00072\u0006\u0010^\u001a\u00020\u00072\u0006\u0010_\u001a\u00020\u00072\u0006\u0010`\u001a\u00020\u0007H\u0014J\u0012\u0010a\u001a\u00020W2\b\u0010b\u001a\u0004\u0018\u00010cH\u0017J\u0010\u0010d\u001a\u00020R2\u0006\u0010e\u001a\u00020\u0010H\u0014J\u0010\u0010f\u001a\u00020R2\u0006\u0010g\u001a\u00020)H\u0002J\b\u0010h\u001a\u00020RH\u0002J\u0018\u0010i\u001a\u00020R2\u0006\u0010j\u001a\u00020)2\u0006\u0010k\u001a\u00020)H\u0002J\u0018\u0010l\u001a\u00020R2\u0006\u0010j\u001a\u00020)2\u0006\u0010k\u001a\u00020)H\u0002J\u0010\u0010m\u001a\u00020R2\u0006\u0010j\u001a\u00020)H\u0002J\b\u0010n\u001a\u00020RH\u0002J\u0010\u0010o\u001a\u00020R2\u0006\u0010p\u001a\u00020\u0007H\u0002J\u0010\u0010q\u001a\u00020R2\u0006\u0010e\u001a\u00020\u0010H\u0002J\u0010\u0010r\u001a\u00020R2\u0006\u0010e\u001a\u00020\u0010H\u0002J\u0010\u0010s\u001a\u00020R2\u0006\u0010e\u001a\u00020\u0010H\u0002J\u0010\u0010t\u001a\u00020R2\u0006\u0010e\u001a\u00020\u0010H\u0002J\u001c\u0010u\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070v2\u0006\u0010w\u001a\u00020\u0007H\u0002J\u0018\u0010x\u001a\u00020\u00072\u0006\u0010j\u001a\u00020)2\u0006\u0010k\u001a\u00020)H\u0002J\u0010\u0010y\u001a\u00020)2\u0006\u0010g\u001a\u00020)H\u0002J\u0012\u0010z\u001a\u0004\u0018\u00010\u001e2\u0006\u0010{\u001a\u00020\u0007H\u0002J\u0010\u0010|\u001a\u00020R2\u0006\u00107\u001a\u00020)H\u0002J\u0010\u0010}\u001a\u00020R2\u0006\u0010j\u001a\u00020)H\u0002J\b\u0010~\u001a\u00020RH\u0002J$\u0010\u007f\u001a\u00020R2\b\u0010\u0080\u0001\u001a\u00030\u0081\u00012\u0007\u0010\u0082\u0001\u001a\u00020W2\u0007\u0010\u0083\u0001\u001a\u00020\u0007H\u0002J\u0011\u0010\u0084\u0001\u001a\u00020R2\u0006\u0010{\u001a\u00020\u0007H\u0002J\"\u0010\u0085\u0001\u001a\u00020R2\u0006\u0010{\u001a\u00020\u00072\u0007\u0010\u0086\u0001\u001a\u00020\u00072\u0006\u0010w\u001a\u00020\u0007H\u0002J\u0018\u0010\u0087\u0001\u001a\u00020R2\u0007\u0010\u0088\u0001\u001a\u00020W2\u0006\u0010j\u001a\u00020)J\u0010\u0010\u0089\u0001\u001a\u00020R2\u0007\u0010\u008a\u0001\u001a\u00020PJ%\u0010\u008b\u0001\u001a\u00020R2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0%2\u0006\u0010A\u001a\u00020\u00072\u0006\u0010/\u001a\u00020\u0007J\u001d\u0010\u008c\u0001\u001a\u00030\u008d\u00012\u0006\u0010{\u001a\u00020\u00072\t\b\u0002\u0010\u0086\u0001\u001a\u00020\u0007H\u0002R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u001e0\u001dj\b\u0012\u0004\u0012\u00020\u001e`\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010 \u001a\u0012\u0012\u0004\u0012\u00020!0\u001dj\b\u0012\u0004\u0012\u00020!`\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020#0%X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00070BX\u0082\u000e¢\u0006\u0004\n\u0002\u0010CR\u000e\u0010D\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010H\u001a\n J*\u0004\u0018\u00010I0IX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010K\u001a\n J*\u0004\u0018\u00010I0IX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010L\u001a\n J*\u0004\u0018\u00010M0MX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010O\u001a\u0004\u0018\u00010PX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0090\u0001"}, d2 = {"Lcom/android/camera/ui/color/ColorPickerView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "bgBmp", "Landroid/graphics/Bitmap;", "colorBarBlurBmp", "colorBarBmp", "bgBmpCanvas", "Landroid/graphics/Canvas;", "bgPaint", "Landroid/graphics/Paint;", "bmpPaint", "selectorPaint", "bgPath", "Landroid/graphics/Path;", "selectorPath", "bgMaskFilter", "Landroid/graphics/BlurMaskFilter;", "bgXfermode", "Landroid/graphics/PorterDuffXfermode;", "rectList", "Ljava/util/ArrayList;", "Landroid/graphics/Rect;", "Lkotlin/collections/ArrayList;", "pathPointList", "Landroid/graphics/PointF;", "colorBarData", "", "colorResData", "", "bgColor", "bgShadowColor", "bgShadowDx", "", "bgShadowDy", "bgShadowRadius", "viewWidth", "viewHeight", "paletteRadius", "defaultDepthIndex", "selectorBlurAlpha", "selectorBorder", "selectorInnerRadius", "selectorOuterRadius", "selectorWidth", "selectorHeight", "selectorTop", "selectorX", "lastSelectorX", "barBorderColor", "barBorderWidth", "barHeight", "barRadius", "barOffsetY", "colorItemWidth", "selectedGroupIndex", "selectedDepthIndex", "selectedColor", "", "[Ljava/lang/Integer;", "downX", "downY", "lastUpX", "lastUpY", "transXMoveAnimConfig", "Lmiuix/animation/base/AnimConfig;", "kotlin.jvm.PlatformType", "transXClickAnimConfig", "transXAnim", "Lmiuix/animation/IStateStyle;", "scaledTouchSlop", "colorPickListener", "Lcom/android/camera/ui/color/ColorPickListener;", "onInitializeAccessibilityNodeInfo", "", "info", "Landroid/view/accessibility/AccessibilityNodeInfo;", "onLayout", "changed", "", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "onSizeChanged", "w", "h", "oldw", "oldh", "onTouchEvent", "event", "Landroid/view/MotionEvent;", "dispatchDraw", "canvas", "buildPath", "distanceX", "checkSelectedGroupAfterMove", "checkSelectedGroupOnClick", "x", "y", "checkSelectedGroupOnMove", "clickToPosition", "createColorBarBmp", "createPaletteItem", "itemCount", "drawColorBarBmp", "drawPanelShadowBg", "drawSelectorBlurBmp", "drawSelectorColorRect", "getGroupAndDepthByColor", "Lkotlin/Pair;", "color", "getGroupIndexByTouchPos", "getPositionAfterTrans", "getRectByGroupIndex", "groupIndex", "moveSliderToPosition", "smoothToPosition", "updateDrawParams", "updatePaletteItemDrawable", "drawable", "Landroid/graphics/drawable/Drawable;", "selected", "tintColor", "updatePaletteItems", "updateSelectedColor", "depthIndex", "touchOrMoveSlider", "isClick", "setColorPickListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setData", "getContentDescriptionStr", "", "Companion", "TransitionListenerImpl", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ColorPickerView extends FrameLayout {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final int f16852V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final int f16853W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Bitmap f16854a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final float f16855a0;
    public Bitmap b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final float f16856b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bitmap f16857c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f16858c0;
    public final Canvas d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final int f16859d0;
    public final Paint e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f16860e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f16861f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public float f16862f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f16863g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public float f16864g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Path f16865h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final int f16866h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Path f16867i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final float f16868i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final BlurMaskFilter f16869j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final int f16870j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final PorterDuffXfermode f16871k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final int f16872k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList<Rect> f16873l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final int f16874l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList<PointF> f16875m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f16876m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int[] f16877n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f16878n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Object f16879o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public int f16880o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f16881p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final Integer[] f16882p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f16883q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public float f16884q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final float f16885r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public float f16886r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final float f16887s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public float f16888s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final float f16889t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public float f16890t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f16891u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final AnimConfig f16892u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final AnimConfig f16893v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f16894w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final IStateStyle f16895w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final float f16896x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public final int f16897x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f16898y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public InterfaceC2335a f16899y0;

    public static final class a extends TransitionListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f16900a;
        public final WeakReference<ColorPickerView> b;

        public a(ColorPickerView colorPickerView, boolean z4) {
            l.f(colorPickerView, "colorPickerView");
            this.f16900a = z4;
            this.b = new WeakReference<>(colorPickerView);
        }

        public final void a(Collection<UpdateInfo> collection) {
            UpdateInfo updateInfoFindByName = UpdateInfo.findByName(collection, "transX");
            Float fValueOf = updateInfoFindByName != null ? Float.valueOf(updateInfoFindByName.getFloatValue()) : null;
            ColorPickerView colorPickerView = this.b.get();
            if (colorPickerView != null) {
                if (fValueOf != null) {
                    float fFloatValue = fValueOf.floatValue();
                    if (this.f16900a) {
                        colorPickerView.a(fFloatValue);
                    } else {
                        Log.d("ColorPickerView", S.e(fFloatValue, "selectorX = "), new Object[0]);
                        colorPickerView.a(fFloatValue);
                        colorPickerView.invalidate();
                        colorPickerView.b((colorPickerView.f16858c0 / 2.0f) + colorPickerView.f16862f0, (colorPickerView.f16859d0 / 2.0f) + colorPickerView.f16860e0);
                    }
                    Log.d("ColorPickerView", "value = " + fValueOf, new Object[0]);
                }
                colorPickerView.invalidate();
            }
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onBegin(Object obj, Collection<UpdateInfo> collection) {
            super.onBegin(obj, collection);
            a(collection);
            Log.d("ColorPickerView", "onBegin", new Object[0]);
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onUpdate(Object obj, Collection<UpdateInfo> collection) {
            super.onUpdate(obj, collection);
            a(collection);
            Log.d("ColorPickerView", "onUpdate", new Object[0]);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ColorPickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 0);
        l.f(context, "context");
        this.d = new Canvas();
        Paint paint = new Paint();
        this.e = paint;
        this.f16861f = new Paint();
        Paint paint2 = new Paint();
        this.f16863g = paint2;
        this.f16871k = new PorterDuffXfermode(PorterDuff.Mode.DST_ATOP);
        this.f16873l = new ArrayList<>();
        this.f16875m = new ArrayList<>(32);
        this.f16881p = -1;
        this.f16883q = -1;
        this.f16882p0 = new Integer[]{0, 0, 0};
        this.f16892u0 = new AnimConfig().addListeners(new a(this, false)).setEase(new EaseManager.EaseStyle(-2, 0.95d, 0.4d));
        this.f16893v0 = new AnimConfig().addListeners(new a(this, true)).setEase(new EaseManager.EaseStyle(-2, 0.95d, 0.4d));
        this.f16895w0 = Folme.useValue(this);
        this.f16897x0 = ViewConfiguration.get(context).getScaledTouchSlop();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, E3.ColorPickerView, 0, 0);
        l.e(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.f16881p = typedArrayObtainStyledAttributes.getColor(4, -1);
        this.f16883q = typedArrayObtainStyledAttributes.getColor(5, ViewCompat.MEASURED_STATE_MASK);
        this.f16885r = typedArrayObtainStyledAttributes.getDimension(6, 0.0f);
        this.f16887s = typedArrayObtainStyledAttributes.getDimension(7, 0.0f);
        this.f16889t = typedArrayObtainStyledAttributes.getDimension(8, 0.0f);
        this.f16896x = typedArrayObtainStyledAttributes.getDimension(9, 0.0f);
        this.f16853W = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, 0);
        this.f16852V = typedArrayObtainStyledAttributes.getInteger(10, 0);
        this.f16859d0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, 0);
        this.f16855a0 = typedArrayObtainStyledAttributes.getDimension(13, 0.0f);
        this.f16856b0 = typedArrayObtainStyledAttributes.getDimension(14, 0.0f);
        this.f16862f0 = this.f16864g0;
        this.f16866h0 = typedArrayObtainStyledAttributes.getColor(0, -1);
        this.f16868i0 = typedArrayObtainStyledAttributes.getDimension(1, 0.0f);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        this.f16870j0 = dimensionPixelSize;
        float f10 = dimensionPixelSize / 2.0f;
        this.f16872k0 = Math.round(0.5f + f10);
        this.f16874l0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0);
        paint.setAntiAlias(true);
        paint2.setAntiAlias(true);
        this.f16869j = new BlurMaskFilter(f10, BlurMaskFilter.Blur.NORMAL);
        for (int i10 = 0; i10 < 32; i10++) {
            this.f16875m.add(new PointF());
        }
        setFocusable(true);
        setFocusableInTouchMode(true);
        setImportantForAccessibility(1);
    }

    public static final void c(ColorPickerView colorPickerView, Canvas canvas, Rect rect, RectF rectF) {
        colorPickerView.e.setAlpha(255);
        Paint paint = colorPickerView.e;
        paint.setMaskFilter(null);
        canvas.drawRect(rect, paint);
        if (rectF != null) {
            float f10 = colorPickerView.f16872k0;
            canvas.drawRoundRect(rectF, f10, f10, paint);
        }
    }

    public static final void d(ColorPickerView colorPickerView, Canvas canvas, Rect rect, RectF rectF) {
        colorPickerView.e.setAlpha(colorPickerView.f16852V);
        Paint paint = colorPickerView.e;
        paint.setMaskFilter(colorPickerView.f16869j);
        canvas.drawRect(rect, paint);
        if (rectF != null) {
            float f10 = colorPickerView.f16872k0;
            canvas.drawRoundRect(rectF, f10, f10, paint);
        }
    }

    public final void a(float f10) {
        PointF pointF;
        PointF pointF2;
        float f11;
        PointF pointF3;
        PointF pointF4;
        Path path;
        Path path2;
        float fQ = C3247e.q(0.0f, this.f16864g0 + f10);
        this.f16862f0 = fQ;
        float width = getWidth() - this.f16858c0;
        if (fQ > width) {
            fQ = width;
        }
        this.f16862f0 = fQ;
        Path path3 = this.f16867i;
        if (path3 != null) {
            path3.reset();
            s sVar = s.f9920a;
        }
        Path path4 = this.f16865h;
        if (path4 != null) {
            path4.reset();
            s sVar2 = s.f9920a;
        }
        ArrayList<PointF> arrayList = this.f16875m;
        PointF pointF5 = arrayList.get(0);
        l.e(pointF5, "get(...)");
        PointF pointF6 = pointF5;
        float f12 = this.f16896x;
        pointF6.x = f12;
        pointF6.y = 0.0f;
        PointF pointF7 = arrayList.get(1);
        l.e(pointF7, "get(...)");
        PointF pointF8 = pointF7;
        pointF8.x = getWidth() - f12;
        pointF8.y = 0.0f;
        PointF pointF9 = arrayList.get(2);
        l.e(pointF9, "get(...)");
        PointF pointF10 = pointF9;
        float f13 = f12 * 0.5f;
        pointF10.x = pointF8.x + f13;
        pointF10.y = 0.0f;
        PointF pointF11 = arrayList.get(3);
        l.e(pointF11, "get(...)");
        PointF pointF12 = pointF11;
        pointF12.x = getWidth();
        pointF12.y = f13;
        PointF pointF13 = arrayList.get(4);
        l.e(pointF13, "get(...)");
        PointF pointF14 = pointF13;
        pointF14.x = getWidth();
        pointF14.y = f12;
        Path path5 = this.f16865h;
        if (path5 != null) {
            path5.moveTo(pointF6.x, pointF6.y);
            s sVar3 = s.f9920a;
        }
        Path path6 = this.f16865h;
        if (path6 != null) {
            path6.lineTo(pointF8.x, pointF8.y);
            s sVar4 = s.f9920a;
        }
        Path path7 = this.f16865h;
        if (path7 != null) {
            path7.cubicTo(pointF10.x, pointF10.y, pointF12.x, pointF12.y, pointF14.x, pointF14.y);
            s sVar5 = s.f9920a;
        }
        PointF pointF15 = arrayList.get(5);
        l.e(pointF15, "get(...)");
        PointF pointF16 = pointF15;
        pointF16.x = getWidth();
        pointF16.y = this.f16860e0 - f12;
        PointF pointF17 = arrayList.get(6);
        l.e(pointF17, "get(...)");
        PointF pointF18 = pointF17;
        pointF18.x = getWidth();
        pointF18.y = pointF16.y + f13;
        PointF pointF19 = arrayList.get(7);
        l.e(pointF19, "get(...)");
        PointF pointF20 = pointF19;
        pointF20.x = (getWidth() - f12) + f13;
        pointF20.y = this.f16860e0;
        PointF pointF21 = arrayList.get(8);
        l.e(pointF21, "get(...)");
        PointF pointF22 = pointF21;
        pointF22.x = getWidth() - f12;
        pointF22.y = this.f16860e0;
        Path path8 = this.f16865h;
        if (path8 != null) {
            path8.lineTo(pointF16.x, pointF16.y);
            s sVar6 = s.f9920a;
        }
        float width2 = getWidth();
        float f14 = this.f16862f0 + this.f16858c0;
        float f15 = this.f16856b0;
        float f16 = f14 + f15;
        if (width2 > f16) {
            width2 = f16;
        }
        if (width2 > getWidth() - f12 || (path2 = this.f16865h) == null) {
            pointF = pointF6;
            pointF2 = pointF18;
        } else {
            pointF = pointF6;
            pointF2 = pointF18;
            path2.cubicTo(pointF18.x, pointF18.y, pointF20.x, pointF20.y, pointF22.x, pointF22.y);
            s sVar7 = s.f9920a;
        }
        PointF pointF23 = arrayList.get(9);
        l.e(pointF23, "get(...)");
        PointF pointF24 = pointF23;
        pointF24.x = width2;
        pointF24.y = this.f16860e0;
        PointF pointF25 = arrayList.get(10);
        l.e(pointF25, "get(...)");
        PointF pointF26 = pointF25;
        float f17 = f15 * 0.5f;
        pointF26.x = width2 - f17;
        pointF26.y = this.f16860e0;
        PointF pointF27 = arrayList.get(11);
        l.e(pointF27, "get(...)");
        PointF pointF28 = pointF27;
        pointF28.x = this.f16862f0 + this.f16858c0;
        pointF28.y = (this.f16860e0 + f15) - f17;
        PointF pointF29 = arrayList.get(12);
        l.e(pointF29, "get(...)");
        PointF pointF30 = pointF29;
        pointF30.x = this.f16862f0 + this.f16858c0;
        pointF30.y = this.f16860e0 + f15;
        if (width2 <= getWidth() - f12) {
            Path path9 = this.f16865h;
            if (path9 != null) {
                path9.lineTo(pointF24.x, pointF24.y);
                s sVar8 = s.f9920a;
            }
            Path path10 = this.f16865h;
            if (path10 != null) {
                path10.cubicTo(pointF26.x, pointF26.y, pointF28.x, pointF28.y, pointF30.x, pointF30.y);
                s sVar9 = s.f9920a;
            }
            f11 = f15;
        } else {
            f11 = f15;
            pointF22.x = getWidth() - (((getWidth() - this.f16862f0) - this.f16858c0) * (f12 / (f12 + f15)));
            float width3 = getWidth();
            float f18 = pointF22.x;
            if (width3 > f18) {
                width3 = f18;
            }
            pointF22.x = width3;
            float width4 = (getWidth() - width2) / f12;
            pointF20.x = (f13 * width4) + pointF22.x;
            pointF26.x = pointF22.x - (width4 * f17);
            Path path11 = this.f16865h;
            if (path11 != null) {
                PointF pointF31 = pointF2;
                path11.cubicTo(pointF31.x, pointF31.y, pointF20.x, pointF20.y, pointF22.x, pointF22.y);
                s sVar10 = s.f9920a;
            }
            Path path12 = this.f16865h;
            if (path12 != null) {
                path12.cubicTo(pointF26.x, pointF26.y, pointF28.x, pointF28.y, pointF30.x, pointF30.y);
                s sVar11 = s.f9920a;
            }
        }
        PointF pointF32 = arrayList.get(13);
        l.e(pointF32, "get(...)");
        PointF pointF33 = pointF32;
        pointF33.x = this.f16862f0 + this.f16858c0;
        pointF33.y = getHeight() - f11;
        PointF pointF34 = arrayList.get(14);
        l.e(pointF34, "get(...)");
        PointF pointF35 = pointF34;
        pointF35.x = this.f16862f0 + this.f16858c0;
        pointF35.y = (getHeight() - f11) + f17;
        PointF pointF36 = arrayList.get(15);
        l.e(pointF36, "get(...)");
        PointF pointF37 = pointF36;
        pointF37.x = ((this.f16862f0 + this.f16858c0) - f11) + f17;
        pointF37.y = getHeight();
        PointF pointF38 = arrayList.get(16);
        l.e(pointF38, "get(...)");
        PointF pointF39 = pointF38;
        pointF39.x = (this.f16862f0 + this.f16858c0) - f11;
        pointF39.y = getHeight();
        Path path13 = this.f16865h;
        if (path13 != null) {
            path13.lineTo(pointF33.x, pointF33.y);
            s sVar12 = s.f9920a;
        }
        Path path14 = this.f16865h;
        if (path14 != null) {
            path14.cubicTo(pointF35.x, pointF35.y, pointF37.x, pointF37.y, pointF39.x, pointF39.y);
            s sVar13 = s.f9920a;
        }
        PointF pointF40 = arrayList.get(17);
        l.e(pointF40, "get(...)");
        PointF pointF41 = pointF40;
        pointF41.x = this.f16862f0 + f11;
        pointF41.y = getHeight();
        PointF pointF42 = arrayList.get(18);
        l.e(pointF42, "get(...)");
        PointF pointF43 = pointF42;
        pointF43.x = (this.f16862f0 + f11) - f17;
        pointF43.y = getHeight();
        PointF pointF44 = arrayList.get(19);
        l.e(pointF44, "get(...)");
        PointF pointF45 = pointF44;
        pointF45.x = this.f16862f0;
        pointF45.y = (getHeight() - f11) + f17;
        PointF pointF46 = arrayList.get(20);
        l.e(pointF46, "get(...)");
        PointF pointF47 = pointF46;
        pointF47.x = this.f16862f0;
        pointF47.y = getHeight() - f11;
        Path path15 = this.f16865h;
        if (path15 != null) {
            path15.lineTo(pointF41.x, pointF41.y);
            s sVar14 = s.f9920a;
        }
        Path path16 = this.f16865h;
        if (path16 != null) {
            path16.cubicTo(pointF43.x, pointF43.y, pointF45.x, pointF45.y, pointF47.x, pointF47.y);
            s sVar15 = s.f9920a;
        }
        PointF pointF48 = arrayList.get(21);
        l.e(pointF48, "get(...)");
        PointF pointF49 = pointF48;
        pointF49.x = this.f16862f0;
        pointF49.y = this.f16860e0 + f11;
        PointF pointF50 = arrayList.get(22);
        l.e(pointF50, "get(...)");
        PointF pointF51 = pointF50;
        float f19 = this.f16862f0;
        pointF51.x = f19;
        pointF51.y = (this.f16860e0 + f11) - f17;
        float fQ2 = C3247e.q(0.0f, f19 - f11);
        PointF pointF52 = arrayList.get(23);
        l.e(pointF52, "get(...)");
        PointF pointF53 = pointF52;
        pointF53.x = f17 + fQ2;
        pointF53.y = this.f16860e0;
        PointF pointF54 = arrayList.get(24);
        l.e(pointF54, "get(...)");
        PointF pointF55 = pointF54;
        pointF55.x = fQ2;
        pointF55.y = this.f16860e0;
        Path path17 = this.f16865h;
        if (path17 != null) {
            path17.lineTo(pointF49.x, pointF49.y);
            s sVar16 = s.f9920a;
        }
        if (fQ2 < f12 || (path = this.f16865h) == null) {
            pointF3 = pointF51;
            pointF4 = pointF53;
        } else {
            pointF3 = pointF51;
            pointF4 = pointF53;
            path.cubicTo(pointF51.x, pointF51.y, pointF53.x, pointF53.y, pointF55.x, pointF55.y);
            s sVar17 = s.f9920a;
        }
        PointF pointF56 = arrayList.get(25);
        l.e(pointF56, "get(...)");
        PointF pointF57 = pointF56;
        pointF57.x = f12;
        pointF57.y = this.f16860e0;
        PointF pointF58 = arrayList.get(26);
        l.e(pointF58, "get(...)");
        PointF pointF59 = pointF58;
        pointF59.x = f13;
        pointF59.y = this.f16860e0;
        PointF pointF60 = arrayList.get(27);
        l.e(pointF60, "get(...)");
        PointF pointF61 = pointF60;
        pointF61.x = 0.0f;
        pointF61.y = (this.f16860e0 - f12) + f13;
        PointF pointF62 = arrayList.get(28);
        l.e(pointF62, "get(...)");
        PointF pointF63 = pointF62;
        pointF63.x = 0.0f;
        pointF63.y = this.f16860e0 - f12;
        if (fQ2 >= f12) {
            Path path18 = this.f16865h;
            if (path18 != null) {
                path18.lineTo(pointF57.x, pointF57.y);
                s sVar18 = s.f9920a;
            }
            Path path19 = this.f16865h;
            if (path19 != null) {
                path19.cubicTo(pointF59.x, pointF59.y, pointF61.x, pointF61.y, pointF63.x, pointF63.y);
                s sVar19 = s.f9920a;
            }
        } else {
            float f20 = (this.f16862f0 * f12) / (f12 + f11);
            pointF55.x = f20;
            float fQ3 = C3247e.q(0.0f, f20);
            pointF55.x = fQ3;
            float f21 = fQ2 / f12;
            float f22 = (f17 * f21) + fQ3;
            PointF pointF64 = pointF4;
            pointF64.x = f22;
            pointF59.x = pointF55.x - (f21 * f13);
            Path path20 = this.f16865h;
            if (path20 != null) {
                PointF pointF65 = pointF3;
                path20.cubicTo(pointF65.x, pointF65.y, pointF64.x, pointF64.y, pointF55.x, pointF55.y);
                s sVar20 = s.f9920a;
            }
            Path path21 = this.f16865h;
            if (path21 != null) {
                path21.cubicTo(pointF59.x, pointF59.y, pointF61.x, pointF61.y, pointF63.x, pointF63.y);
                s sVar21 = s.f9920a;
            }
        }
        PointF pointF66 = arrayList.get(29);
        l.e(pointF66, "get(...)");
        PointF pointF67 = pointF66;
        pointF67.x = 0.0f;
        pointF67.y = f12;
        PointF pointF68 = arrayList.get(30);
        l.e(pointF68, "get(...)");
        PointF pointF69 = pointF68;
        pointF69.x = 0.0f;
        pointF69.y = f13;
        PointF pointF70 = arrayList.get(31);
        l.e(pointF70, "get(...)");
        PointF pointF71 = pointF70;
        pointF71.x = f13;
        pointF71.y = 0.0f;
        Path path22 = this.f16865h;
        if (path22 != null) {
            path22.lineTo(pointF67.x, pointF67.y);
            s sVar22 = s.f9920a;
        }
        Path path23 = this.f16865h;
        if (path23 != null) {
            PointF pointF72 = pointF;
            path23.cubicTo(pointF69.x, pointF69.y, pointF71.x, pointF71.y, pointF72.x, pointF72.y);
            s sVar23 = s.f9920a;
        }
        float f23 = this.f16862f0;
        float f24 = this.f16853W;
        float f25 = f23 + f24;
        float f26 = this.f16860e0 + this.f16874l0;
        float f27 = this.f16868i0;
        float f28 = f26 + f27;
        float f29 = (f23 + this.f16858c0) - f24;
        float f30 = (this.f16870j0 + f28) - (f27 * 2.0f);
        Path path24 = this.f16867i;
        if (path24 != null) {
            Path.Direction direction = Path.Direction.CW;
            float f31 = this.f16855a0;
            path24.addRoundRect(f25, f28, f29, f30, f31, f31, direction);
            s sVar24 = s.f9920a;
        }
    }

    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object, java.util.List] */
    public final void b(float f10, float f11) {
        int iF = f(f10, f11);
        if (iF < 0 || this.f16878n0 == iF) {
            return;
        }
        C1439d.f().i();
        InterfaceC2335a interfaceC2335a = this.f16899y0;
        if (interfaceC2335a != null) {
            interfaceC2335a.b(iF);
        }
        this.f16878n0 = iF;
        this.f16880o0 = this.f16898y;
        Context context = getContext();
        ?? r32 = this.f16879o;
        if (r32 == 0) {
            l.n("colorResData");
            throw null;
        }
        k(this.f16878n0, this.f16880o0, context.getColor(((int[]) r32.get(this.f16878n0))[this.f16880o0]));
        j(this.f16878n0);
        setContentDescription(getContext().getString(R.string.gqe, e(this.f16878n0, -1)));
        C0628t2 c0628t2 = C0628t2.f402f;
        if (c0628t2.d) {
            c0628t2.f404c.interrupt();
            sendAccessibilityEvent(128);
        }
        X.k(this.f16878n0, "move to group ", "ColorPickerView");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Bitmap bitmap;
        int i10;
        l.f(canvas, "canvas");
        Path path = this.f16865h;
        int i11 = this.f16872k0;
        Paint paint = this.e;
        if (path == null || ((i10 = this.f16891u) != 0 && i10 != getWidth())) {
            this.f16865h = new Path();
            this.f16867i = new Path();
            h();
            if (g(this.f16878n0) != null) {
                float f10 = r1.left - this.f16853W;
                this.f16862f0 = f10;
                this.f16864g0 = f10;
            }
            a(0.0f);
            if ((this.f16857c == null || this.b == null) && this.f16877n != null && this.f16891u > 0 && this.f16894w > 0) {
                Canvas canvas2 = new Canvas();
                Canvas canvas3 = new Canvas();
                int i12 = this.f16891u;
                int i13 = this.f16894w;
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                this.f16857c = Bitmap.createBitmap(i12, i13, config);
                this.b = Bitmap.createBitmap(this.f16891u, this.f16894w, config);
                Bitmap bitmap2 = this.f16857c;
                if (bitmap2 != null) {
                    bitmap2.eraseColor(0);
                }
                Bitmap bitmap3 = this.b;
                if (bitmap3 != null) {
                    bitmap3.eraseColor(0);
                }
                canvas2.setBitmap(this.f16857c);
                canvas3.setBitmap(this.b);
                paint.setXfermode(null);
                paint.setStyle(Paint.Style.FILL);
                paint.setColor(0);
                paint.setMaskFilter(this.f16869j);
                ArrayList<Rect> arrayList = this.f16873l;
                int size = arrayList.size();
                int[] iArr = this.f16877n;
                if (iArr == null) {
                    l.n("colorBarData");
                    throw null;
                }
                if (iArr.length == size) {
                    Context context = getContext();
                    int[] iArr2 = this.f16877n;
                    if (iArr2 == null) {
                        l.n("colorBarData");
                        throw null;
                    }
                    paint.setColor(context.getColor(iArr2[0]));
                    Rect rect = new Rect(arrayList.get(0));
                    rect.left += i11;
                    RectF rectF = new RectF(arrayList.get(0));
                    c(this, canvas2, rect, rectF);
                    d(this, canvas3, rect, rectF);
                    int[] iArr3 = this.f16877n;
                    if (iArr3 == null) {
                        l.n("colorBarData");
                        throw null;
                    }
                    int length = iArr3.length - 1;
                    for (int i14 = 1; i14 < length; i14++) {
                        Context context2 = getContext();
                        int[] iArr4 = this.f16877n;
                        if (iArr4 == null) {
                            l.n("colorBarData");
                            throw null;
                        }
                        paint.setColor(context2.getColor(iArr4[i14]));
                        Rect rect2 = arrayList.get(i14);
                        l.e(rect2, "get(...)");
                        Rect rect3 = rect2;
                        c(this, canvas2, rect3, null);
                        d(this, canvas3, rect3, null);
                    }
                    int[] iArr5 = this.f16877n;
                    if (iArr5 == null) {
                        l.n("colorBarData");
                        throw null;
                    }
                    Rect rect4 = new Rect(arrayList.get(iArr5.length - 1));
                    rect4.right -= i11;
                    int[] iArr6 = this.f16877n;
                    if (iArr6 == null) {
                        l.n("colorBarData");
                        throw null;
                    }
                    RectF rectF2 = new RectF(arrayList.get(iArr6.length - 1));
                    Context context3 = getContext();
                    int[] iArr7 = this.f16877n;
                    if (iArr7 == null) {
                        l.n("colorBarData");
                        throw null;
                    }
                    paint.setColor(context3.getColor(iArr7[iArr7.length - 1]));
                    c(this, canvas2, rect4, rectF2);
                    d(this, canvas3, rect4, rectF2);
                }
            }
        }
        Bitmap bitmap4 = this.f16857c;
        if (bitmap4 != null && !bitmap4.isRecycled() && (bitmap = this.f16857c) != null) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
            int color = paint.getColor();
            Paint.Style style = paint.getStyle();
            paint.setColor(this.f16866h0);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(this.f16868i0);
            float f11 = this.f16874l0 + (this.f16894w - this.f16859d0);
            float f12 = i11;
            canvas.drawRoundRect(0.0f, f11, this.f16891u, f11 + this.f16870j0, f12, f12, paint);
            paint.setColor(color);
            paint.setStyle(style);
        }
        paint.setXfermode(null);
        Paint.Style style2 = Paint.Style.FILL;
        paint.setStyle(style2);
        int i15 = this.f16881p;
        paint.setColor(i15);
        paint.setMaskFilter(null);
        paint.setShadowLayer(this.f16889t, this.f16885r, this.f16887s, this.f16883q);
        Path path2 = this.f16865h;
        if (path2 != null) {
            canvas.drawPath(path2, paint);
        }
        paint.clearShadowLayer();
        Bitmap bitmap5 = this.b;
        if (bitmap5 != null && !bitmap5.isRecycled()) {
            int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, this.f16891u, this.f16894w, paint);
            paint.setXfermode(null);
            Bitmap bitmap6 = this.b;
            if (bitmap6 != null) {
                canvas.drawBitmap(bitmap6, 0.0f, 0.0f, paint);
            }
            paint.setXfermode(this.f16871k);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.f16891u, this.f16894w, Bitmap.Config.ARGB_8888);
            this.f16854a = bitmapCreateBitmap;
            Canvas canvas4 = this.d;
            canvas4.setBitmap(bitmapCreateBitmap);
            Paint paint2 = this.f16861f;
            paint2.setStyle(style2);
            paint2.setColor(i15);
            Path path3 = this.f16865h;
            if (path3 != null) {
                canvas4.drawPath(path3, paint2);
            }
            Bitmap bitmap7 = this.f16854a;
            if (bitmap7 != null) {
                canvas.drawBitmap(bitmap7, 0.0f, 0.0f, paint);
            }
            paint.setXfermode(null);
            canvas.restoreToCount(iSaveLayer);
        }
        if (this.f16877n != null) {
            Paint paint3 = this.f16863g;
            paint3.setStyle(style2);
            Context context4 = getContext();
            int[] iArr8 = this.f16877n;
            if (iArr8 == null) {
                l.n("colorBarData");
                throw null;
            }
            paint3.setColor(context4.getColor(iArr8[this.f16878n0]));
            Path path4 = this.f16867i;
            if (path4 != null) {
                canvas.drawPath(path4, paint3);
            }
        }
        super.dispatchDraw(canvas);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    public final String e(int i10, int i11) {
        Context context = getContext();
        ?? r12 = this.f16879o;
        if (r12 == 0) {
            l.n("colorResData");
            throw null;
        }
        String string = context.getString(((int[]) r12.get(i10))[4]);
        l.e(string, "getString(...)");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(string);
        Integer[] numArr = this.f16882p0;
        if (numArr[0].intValue() == i10 || i11 != -1) {
            int iIntValue = numArr[1].intValue();
            if (i11 == -1) {
                i11 = iIntValue;
            }
            String string2 = getContext().getString(R.string.gq6, Integer.valueOf(4 - i11));
            l.e(string2, "getString(...)");
            sb2.append(", ".concat(string2));
        }
        String string3 = sb2.toString();
        l.e(string3, "toString(...)");
        return string3;
    }

    public final int f(float f10, float f11) {
        int i10 = 0;
        for (Object obj : this.f16873l) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                m.E();
                throw null;
            }
            if (((Rect) obj).contains((int) f10, (int) f11)) {
                return i10;
            }
            i10 = i11;
        }
        return -1;
    }

    public final Rect g(int i10) {
        if (i10 >= 0) {
            ArrayList<Rect> arrayList = this.f16873l;
            if (i10 < arrayList.size()) {
                return arrayList.get(i10);
            }
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Object, java.util.List] */
    public final void h() {
        InterfaceC2335a interfaceC2335a;
        if (this.f16891u == getWidth() && this.f16894w == getHeight()) {
            return;
        }
        this.f16891u = getWidth();
        int height = getHeight();
        this.f16894w = height;
        int[] iArr = this.f16877n;
        if (iArr == null) {
            l.n("colorBarData");
            throw null;
        }
        int length = iArr.length;
        int i10 = this.f16891u;
        int i11 = i10 / length;
        this.f16876m0 = i11;
        this.f16858c0 = (this.f16853W * 2) + i11;
        int i12 = height - this.f16859d0;
        this.f16860e0 = i12;
        int i13 = i10 % length;
        int i14 = i13 / 2;
        int i15 = i13 - i14;
        int i16 = i11 + i14;
        int i17 = i12 + this.f16874l0;
        int i18 = this.f16870j0 + i17;
        ArrayList<Rect> arrayList = this.f16873l;
        arrayList.clear();
        Rect rect = new Rect();
        rect.set(0, i17, i16, i18);
        arrayList.add(rect);
        int i19 = length - 1;
        for (int i20 = 1; i20 < i19; i20++) {
            Rect rect2 = new Rect();
            int i21 = this.f16876m0;
            int i22 = ((i20 - 1) * i21) + i16;
            rect2.set(i22, i17, i21 + i22, i18);
            arrayList.add(rect2);
        }
        int i23 = this.f16876m0;
        int iE = C0542c0.e(length, 2, i23, i16);
        int i24 = i23 + iE + i15;
        Rect rect3 = new Rect();
        rect3.set(iE, i17, i24, i18);
        arrayList.add(rect3);
        if (this.f16879o == null) {
            return;
        }
        removeAllViews();
        final int i25 = 0;
        while (i25 < 4) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.efo, (ViewGroup) this, false);
            CardView cardView = (CardView) viewInflate.findViewById(R.id.tint_color_palette_bg);
            ImageView imageView = (ImageView) viewInflate.findViewById(R.id.tint_color_palette);
            boolean z4 = i25 == this.f16880o0;
            imageView.setSelected(z4);
            imageView.setContentDescription(e(this.f16878n0, i25));
            imageView.setOnClickListener(new View.OnClickListener() { // from class: f5.b
                /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ColorPickerView colorPickerView = this.f21994a;
                    int i26 = i25;
                    colorPickerView.f16880o0 = i26;
                    Context context = colorPickerView.getContext();
                    ?? r12 = colorPickerView.f16879o;
                    if (r12 == 0) {
                        l.n("colorResData");
                        throw null;
                    }
                    colorPickerView.k(colorPickerView.f16878n0, i26, context.getColor(((int[]) r12.get(colorPickerView.f16878n0))[colorPickerView.f16880o0]));
                    colorPickerView.j(colorPickerView.f16878n0);
                    InterfaceC2335a interfaceC2335a2 = colorPickerView.f16899y0;
                    if (interfaceC2335a2 != null) {
                        interfaceC2335a2.a(colorPickerView.f16878n0, i26);
                    }
                    LinkedHashMap<String, int[]> linkedHashMap = P3.a.f6499a;
                    String strA = P3.a.a(colorPickerView.f16878n0);
                    int i27 = 4 - colorPickerView.f16880o0;
                    G4.a.b(Integer.valueOf(i27), strA);
                    StringBuilder sbB = C0589l2.b(colorPickerView.f16878n0, i26, "group ", " item ", " clicked, name: ");
                    sbB.append(strA);
                    sbB.append(", depthNum: ");
                    sbB.append(i27);
                    LogU.i("ColorPickerView", sbB.toString());
                }
            });
            cardView.setVisibility(z4 ? 0 : 8);
            Context context = getContext();
            ?? r62 = this.f16879o;
            if (r62 == 0) {
                l.n("colorResData");
                throw null;
            }
            int color = context.getColor(((int[]) r62.get(this.f16878n0))[i25]);
            Drawable drawable = imageView.getDrawable();
            l.e(drawable, "getDrawable(...)");
            i(drawable, z4, color);
            if (z4 && (interfaceC2335a = this.f16899y0) != null) {
                interfaceC2335a.a(this.f16878n0, this.f16880o0);
            }
            addView(viewInflate);
            i25++;
        }
        requestLayout();
    }

    public final void i(Drawable drawable, boolean z4, int i10) {
        int i11;
        int i12;
        if (drawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id.tint_color_indicator_inner);
            Drawable drawableFindDrawableByLayerId2 = layerDrawable.findDrawableByLayerId(R.id.tint_color_indicator_outer);
            if (z4) {
                i11 = R.color.preference_tint_color_selector_indicator_inner_color;
                i12 = R.color.preference_tint_color_selector_indicator_outer_color;
            } else {
                i11 = R.color.transparent;
                i12 = R.color.transparent;
            }
            drawableFindDrawableByLayerId.setTint(ContextCompat.getColor(getContext(), i11));
            drawableFindDrawableByLayerId2.setTint(ContextCompat.getColor(getContext(), i12));
            layerDrawable.findDrawableByLayerId(R.id.tint_color_palette).setTint(i10);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0032  */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object, java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(int i10) {
        boolean z4;
        int childCount = getChildCount();
        int i11 = 0;
        while (i11 < childCount) {
            View childAt = getChildAt(i11);
            CardView cardView = (CardView) childAt.findViewById(R.id.tint_color_palette_bg);
            ImageView imageView = (ImageView) childAt.findViewById(R.id.tint_color_palette);
            Integer[] numArr = this.f16882p0;
            if (i10 == numArr[0].intValue()) {
                z4 = i11 == numArr[1].intValue();
            }
            cardView.setVisibility(z4 ? 0 : 8);
            imageView.setSelected(z4);
            imageView.setContentDescription(e(i10, i11));
            Drawable drawable = imageView.getDrawable();
            l.e(drawable, "getDrawable(...)");
            Context context = getContext();
            ?? r52 = this.f16879o;
            if (r52 == 0) {
                l.n("colorResData");
                throw null;
            }
            i(drawable, z4, context.getColor(((int[]) r52.get(i10))[i11]));
            i11++;
        }
    }

    public final void k(int i10, int i11, int i12) {
        Integer numValueOf = Integer.valueOf(i10);
        Integer[] numArr = this.f16882p0;
        numArr[0] = numValueOf;
        numArr[1] = Integer.valueOf(i11);
        numArr[2] = Integer.valueOf(i12);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo info) {
        super.onInitializeAccessibilityNodeInfo(info);
        if (info != null) {
            info.setFocusable(true);
            info.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK);
            info.setContentDescription(getContext().getString(R.string.gqe, e(this.f16878n0, -1)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean changed, int left, int top, int right, int bottom) {
        int paddingStart = (this.f16891u - getPaddingStart()) - getPaddingEnd();
        int i10 = paddingStart / 4;
        int i11 = (paddingStart % 4) / 2;
        int paddingTop = ((this.f16894w - getPaddingTop()) - getPaddingBottom()) - this.f16859d0;
        int childCount = getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                int measuredWidth = ((i10 - childAt.getMeasuredWidth()) / 2) + (i10 * i12) + getPaddingStart() + i11;
                int measuredHeight = ((paddingTop - childAt.getMeasuredHeight()) / 2) + getPaddingTop();
                int measuredWidth2 = childAt.getMeasuredWidth() + measuredWidth;
                int measuredHeight2 = childAt.getMeasuredHeight() + measuredHeight;
                childAt.layout(measuredWidth, measuredHeight, measuredWidth2, measuredHeight2);
                StringBuilder sbB = C0589l2.b(i12, measuredWidth, "onLayout child ", " l = ", " r = ");
                androidx.concurrent.futures.a.h(sbB, measuredWidth2, " r = ", measuredWidth2, " b = ");
                sbB.append(measuredHeight2);
                Log.d("ColorPickerView", sbB.toString(), new Object[0]);
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int w5, int h10, int oldw, int oldh) {
        super.onSizeChanged(w5, h10, oldw, oldh);
        this.f16857c = null;
        this.b = null;
        invalidate();
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public final boolean onTouchEvent(MotionEvent event) {
        float fWidth;
        if (event != null) {
            int action = event.getAction();
            IStateStyle iStateStyle = this.f16895w0;
            if (action != 0) {
                int i10 = this.f16859d0;
                int i11 = this.f16853W;
                AnimConfig animConfig = this.f16892u0;
                int i12 = this.f16897x0;
                if (action != 1) {
                    if (action == 2) {
                        float x2 = event.getX() - this.f16884q0;
                        if (Math.abs(x2) < i12) {
                            return true;
                        }
                        float fR = C3247e.r(this.f16864g0 + i11 + x2, 0.0f, this.f16891u);
                        int iF = f(fR, getHeight() - (i10 / 2.0f));
                        if (iF == -1) {
                            iF = this.f16878n0;
                        }
                        Rect rectG = g(iF);
                        Log.d("ColorPickerView", "newX = " + fR + " groupIndex = " + iF + " rect = " + rectG, new Object[0]);
                        if (rectG != null) {
                            float fCenterX = (fR - rectG.centerX()) / (rectG.width() / 2.0f);
                            Log.d("ColorPickerView", S.e(fCenterX, "result = "), new Object[0]);
                            float fR2 = C3247e.r(fCenterX, -1.0f, 1.0f);
                            float f10 = fR2 * 0.5f;
                            float f11 = ((iF != 0 || f10 >= 0.0f) && iF == this.f16873l.size() - 1 && f10 > 0.0f) ? 0.1f : 0.5f;
                            int iWidth = rectG.width();
                            StringBuilder sbJ = j.j("result = ", fR2, " ratio = ", f11, " direction = ");
                            sbJ.append(f10);
                            sbJ.append(" width = ");
                            sbJ.append(iWidth);
                            Log.d("ColorPickerView", sbJ.toString(), new Object[0]);
                            fWidth = (((f10 * f11) * rectG.width()) + rectG.centerX()) - ((this.f16858c0 / 2.0f) + this.f16864g0);
                        } else {
                            fWidth = x2;
                        }
                        Log.d("ColorPickerView", "distanceX = " + x2 + " result = " + fWidth, new Object[0]);
                        if (iStateStyle != null) {
                            iStateStyle.setTo("transX", Float.valueOf(fWidth), animConfig);
                        }
                        return true;
                    }
                    if (action != 3) {
                        return super.onTouchEvent(event);
                    }
                }
                getParent().requestDisallowInterceptTouchEvent(false);
                this.f16888s0 = event.getX();
                this.f16890t0 = event.getY();
                float fAbs = Math.abs(event.getX() - this.f16884q0);
                float fAbs2 = Math.abs(this.f16890t0 - this.f16886r0);
                float f12 = i12;
                if (fAbs >= f12 || fAbs2 >= f12) {
                    if (g(this.f16878n0) != null) {
                        float f13 = (r1.left - this.f16864g0) - i11;
                        if (iStateStyle != null) {
                            iStateStyle.setTo("transX", Float.valueOf(f13), animConfig);
                        }
                    }
                } else {
                    b(this.f16888s0, (i10 / 2.0f) + this.f16860e0);
                    if (g(this.f16878n0) != null) {
                        float f14 = (r1.left - this.f16864g0) - i11;
                        if (iStateStyle != null) {
                            iStateStyle.to("transX", Float.valueOf(f14), this.f16893v0);
                        }
                    }
                }
                LinkedHashMap<String, int[]> linkedHashMap = P3.a.f6499a;
                G4.a.b(P3.a.a(this.f16878n0), "attr_color");
            } else {
                getParent().requestDisallowInterceptTouchEvent(true);
                int i13 = this.f16860e0;
                int height = getHeight();
                int y10 = (int) event.getY();
                if (i13 > y10 || y10 > height) {
                    return false;
                }
                this.f16864g0 = this.f16862f0;
                if (iStateStyle != null) {
                    iStateStyle.setTo("transX", Float.valueOf(0.0f));
                }
                this.f16884q0 = event.getX();
                this.f16886r0 = event.getY();
            }
        }
        return super.onTouchEvent(event);
    }

    public final void setColorPickListener(InterfaceC2335a listener) {
        l.f(listener, "listener");
        this.f16899y0 = listener;
    }
}
