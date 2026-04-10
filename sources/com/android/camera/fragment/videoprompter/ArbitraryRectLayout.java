package com.android.camera.fragment.videoprompter;

import A.B2;
import A.X;
import Ui.g;
import Xb.I;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Size;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorListenerAdapter;
import cc.C1439d;
import com.android.camera.R;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import java.util.Collection;
import miuix.animation.Folme;
import miuix.animation.base.AnimConfig;
import miuix.animation.controller.AnimState;
import miuix.animation.listener.TransitionListener;
import miuix.animation.listener.UpdateInfo;
import miuix.animation.property.ViewProperty;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class ArbitraryRectLayout extends ConstraintLayout {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final /* synthetic */ int f14956a0 = 0;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final b f14957V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final c f14958W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AnimConfig f14959a;
    public final AnimState b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f f14960c;
    public int d;
    public ViewGroup.MarginLayoutParams e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f14961f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f14962g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f14963h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f14964i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final PointF f14965j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Size f14966k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f14967l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f14968m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f14969n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Rect f14970o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f14971p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f14972q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f14973r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f14974s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f14975t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f14976u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f14977w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f14978x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final a f14979y;

    public class a extends ViewProperty {
        public a() {
            super("startMargin");
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // miuix.animation.property.FloatProperty
        public final float getValue(View view) {
            return ArbitraryRectLayout.this.e.getMarginStart();
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, float] */
        @Override // miuix.animation.property.FloatProperty
        public final void setValue(View view, float f10) {
            ArbitraryRectLayout arbitraryRectLayout = ArbitraryRectLayout.this;
            arbitraryRectLayout.e.setMarginStart(Math.round(f10));
            arbitraryRectLayout.setLayoutParams(arbitraryRectLayout.e);
        }
    }

    public class b extends ViewProperty {
        public b() {
            super("topMargin");
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // miuix.animation.property.FloatProperty
        public final float getValue(View view) {
            return ArbitraryRectLayout.this.e.topMargin;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, float] */
        @Override // miuix.animation.property.FloatProperty
        public final void setValue(View view, float f10) {
            ArbitraryRectLayout arbitraryRectLayout = ArbitraryRectLayout.this;
            arbitraryRectLayout.e.topMargin = Math.round(f10);
            arbitraryRectLayout.setLayoutParams(arbitraryRectLayout.e);
        }
    }

    public class c extends TransitionListener {
        public c() {
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onBegin(Object obj) {
            super.onBegin(obj);
            ArbitraryRectLayout.this.f14973r = true;
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onCancel(Object obj) {
            onComplete(obj);
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onComplete(Object obj) {
            super.onComplete(obj);
            ArbitraryRectLayout.this.f14973r = false;
        }
    }

    public class d extends ViewPropertyAnimatorListenerAdapter {
        public d() {
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
        public final void onAnimationCancel(View view) {
            onAnimationEnd(view);
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
        public final void onAnimationEnd(View view) {
            super.onAnimationEnd(view);
            ArbitraryRectLayout arbitraryRectLayout = ArbitraryRectLayout.this;
            arbitraryRectLayout.f14973r = false;
            arbitraryRectLayout.f14974s = false;
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
        public final void onAnimationStart(View view) {
            super.onAnimationStart(view);
            ArbitraryRectLayout arbitraryRectLayout = ArbitraryRectLayout.this;
            arbitraryRectLayout.setVisibility(0);
            arbitraryRectLayout.f14973r = true;
            arbitraryRectLayout.f14974s = true;
        }
    }

    public class e extends TransitionListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f14984a;
        public final /* synthetic */ String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f14985c;
        public final /* synthetic */ RectF d;
        public final /* synthetic */ boolean e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ RectF f14986f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ boolean f14987g;

        public e(String str, String str2, boolean z4, RectF rectF, boolean z7, RectF rectF2, boolean z10) {
            this.f14984a = str;
            this.b = str2;
            this.f14985c = z4;
            this.d = rectF;
            this.e = z7;
            this.f14986f = rectF2;
            this.f14987g = z10;
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onUpdate(Object obj, Collection<UpdateInfo> collection) {
            UpdateInfo updateInfoFindByName;
            UpdateInfo updateInfoFindByName2;
            super.onUpdate(obj, collection);
            if (collection == null || (updateInfoFindByName = UpdateInfo.findByName(collection, this.f14984a)) == null || (updateInfoFindByName2 = UpdateInfo.findByName(collection, this.b)) == null) {
                return;
            }
            float floatValue = updateInfoFindByName.getFloatValue();
            float floatValue2 = updateInfoFindByName2.getFloatValue();
            RectF rectF = this.d;
            if (this.f14985c) {
                rectF.left = rectF.right - floatValue2;
            } else {
                rectF.right = rectF.left + floatValue2;
            }
            if (this.e) {
                rectF.top = rectF.bottom - floatValue;
            } else {
                rectF.bottom = rectF.top + floatValue;
            }
            RectF rectF2 = this.f14986f;
            rectF2.set(rectF);
            boolean z4 = this.f14987g;
            ArbitraryRectLayout arbitraryRectLayout = ArbitraryRectLayout.this;
            if (z4) {
                int i10 = ArbitraryRectLayout.f14956a0;
                arbitraryRectLayout.getClass();
                ArbitraryRectLayout.l(rectF2);
            }
            arbitraryRectLayout.e.setMarginStart(arbitraryRectLayout.i(Math.round(rectF2.left), Math.round(rectF2.right)));
            arbitraryRectLayout.e.topMargin = Math.round(rectF2.top);
            arbitraryRectLayout.setLayoutParams(arbitraryRectLayout.e);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f14989a;
        public static final f b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final f f14990c;
        public static final /* synthetic */ f[] d;

        static {
            f fVar = new f("STATE_IDLE", 0);
            f14989a = fVar;
            f fVar2 = new f("STATE_DRAGGING", 1);
            b = fVar2;
            f fVar3 = new f("STATE_ZOOMING", 2);
            f14990c = fVar3;
            d = new f[]{fVar, fVar2, fVar3};
        }

        public f() {
            throw null;
        }

        public static f valueOf(String str) {
            return (f) Enum.valueOf(f.class, str);
        }

        public static f[] values() {
            return (f[]) d.clone();
        }
    }

    public ArbitraryRectLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f14960c = f.f14989a;
        this.d = 0;
        this.f14972q = 0;
        this.f14979y = new a();
        this.f14957V = new b();
        this.f14958W = new c();
        this.f14965j = new PointF();
        this.f14966k = new Size(context.getResources().getDimensionPixelSize(R.dimen.ds8), context.getResources().getDimensionPixelSize(R.dimen.ds7));
        this.f14967l = getContext().getResources().getDimensionPixelSize(R.dimen.ds3) + (context.getResources().getDimensionPixelSize(R.dimen.drw) * 2);
        this.f14959a = new AnimConfig().setEase(-2, 0.9f, 0.3f);
        this.b = new AnimState("moveUpDown");
        this.f14976u = I.b(context);
    }

    private Rect getGlobalVisibleRect() {
        Rect rect = new Rect();
        ViewGroup.MarginLayoutParams marginLayoutParams = this.e;
        if (marginLayoutParams != null) {
            int marginStart = marginLayoutParams.getMarginStart();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = this.e;
            int i10 = marginLayoutParams2.topMargin;
            int marginStart2 = marginLayoutParams2.getMarginStart();
            ViewGroup.MarginLayoutParams marginLayoutParams3 = this.e;
            rect.set(marginStart, i10, marginStart2 + marginLayoutParams3.width, marginLayoutParams3.topMargin + marginLayoutParams3.height);
        }
        if (rect.isEmpty()) {
            rect.set(getLeft(), getTop(), getRight(), getBottom());
        }
        if (rect.isEmpty()) {
            rect.set(getInitialLocation());
        }
        if (n()) {
            k(rect);
        }
        return rect;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Rect getInitialLocation() {
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.ds4);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.ds2);
        Rect rectP = C3290b.p(1);
        Rect rect = new Rect();
        int i10 = this.f14972q;
        if (i10 == 0) {
            rect.top = 0;
            rect.left = dimensionPixelSize;
            rect.right = rectP.width() - dimensionPixelSize;
            rect.bottom = getResources().getDimensionPixelSize(R.dimen.ds1) + rect.top;
        } else if (i10 == 90) {
            int iH = C3290b.H() + C3290b.E() + dimensionPixelSize;
            rect.top = iH;
            int i11 = C3294f.f28101g;
            int i12 = (i11 - dimensionPixelSize) - dimensionPixelSize2;
            rect.left = i12;
            rect.right = i12 + dimensionPixelSize2;
            rect.bottom = (iH + i11) - dimensionPixelSize;
            k(rect);
        } else if (i10 != 180) {
            if (i10 == 270) {
                int iH2 = C3290b.H() + C3290b.E() + dimensionPixelSize;
                rect.top = iH2;
                rect.left = dimensionPixelSize;
                rect.right = dimensionPixelSize2 + dimensionPixelSize;
                rect.bottom = (iH2 + C3294f.f28101g) - dimensionPixelSize;
                k(rect);
            }
        }
        return rect;
    }

    private int getPreviewWidth() {
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.o0() ? C3290b.g(5).width() : C3294f.f28101g;
    }

    private TransitionListener getZoomInTransitionListener() {
        String str;
        String str2;
        int i10 = this.d;
        boolean z4 = (i10 & 2) != 0;
        boolean z7 = (i10 & 1) != 0;
        boolean zN = n();
        if (zN) {
            str2 = "width";
            str = "height";
        } else {
            str = "width";
            str2 = "height";
        }
        return new e(str2, str, z4, new RectF(getGlobalVisibleRect()), z7, new RectF(), zN);
    }

    public static void k(Rect rect) {
        int iWidth = rect.width();
        int iHeight = rect.height();
        int iB = androidx.appcompat.widget.a.b(iWidth, iHeight, 2, rect.left);
        rect.left = iB;
        int iB2 = androidx.appcompat.widget.a.b(iHeight, iWidth, 2, rect.top);
        rect.top = iB2;
        rect.right = iB + iHeight;
        rect.bottom = iB2 + iWidth;
    }

    @JacocoIgnore(ignore = false, key = "jacocoForceIgnore", type = 0)
    public static void l(RectF rectF) {
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        float fE = X.e(fWidth, fHeight, 2.0f, rectF.left);
        rectF.left = fE;
        float fE2 = X.e(fHeight, fWidth, 2.0f, rectF.top);
        rectF.top = fE2;
        rectF.right = fE + fHeight;
        rectF.bottom = fE2 + fWidth;
    }

    public final void A(float f10, float f11) {
        float fMax;
        float fMax2;
        this.f14977w = true;
        float fAbs = Math.abs(this.f14965j.x - f10) < Math.abs(this.f14965j.x - this.f14961f) ? this.f14963h - Math.abs(f10 - this.f14961f) : this.f14963h + Math.abs(f10 - this.f14961f);
        float fAbs2 = Math.abs(this.f14965j.y - f11) < Math.abs(this.f14965j.y - this.f14962g) ? this.f14964i - Math.abs(f11 - this.f14962g) : this.f14964i + Math.abs(f11 - this.f14962g);
        if (n()) {
            fMax = Math.max(fAbs, this.f14966k.getHeight());
            fMax2 = Math.max(fAbs2, this.f14966k.getWidth());
        } else {
            fMax = Math.max(fAbs, this.f14966k.getWidth());
            fMax2 = Math.max(fAbs2, this.f14966k.getHeight());
        }
        Rect rect = new Rect();
        if ((this.d & 2) != 0) {
            rect.left = Math.round(this.f14965j.x - fMax);
            rect.right = Math.round(this.f14965j.x);
        } else {
            rect.left = Math.round(this.f14965j.x);
            rect.right = Math.round(this.f14965j.x + fMax);
        }
        if ((this.d & 1) != 0) {
            rect.top = Math.round(this.f14965j.y - fMax2);
            rect.bottom = Math.round(this.f14965j.y);
        } else {
            rect.top = Math.round(this.f14965j.y);
            rect.bottom = Math.round(this.f14965j.y + fMax2);
        }
        if (this.f14971p) {
            rect.offset(-C3290b.g(5).left, -C3290b.g(5).top);
        }
        rect.intersect(this.f14970o);
        if (n()) {
            k(rect);
        }
        this.e.width = rect.width();
        this.e.height = rect.height();
        this.e.setMarginStart(i(rect.left, rect.right));
        ViewGroup.MarginLayoutParams marginLayoutParams = this.e;
        marginLayoutParams.topMargin = rect.top;
        setLayoutParams(marginLayoutParams);
    }

    public final void B() {
        q(0L);
        Log.d("ArbitraryRectLayout", "zoomInLayout: ", new Object[0]);
        this.f14968m = getWidth();
        this.f14969n = getHeight();
        AnimState animState = new AnimState("zoomInFrom");
        ViewProperty viewProperty = ViewProperty.WIDTH;
        AnimState animStateAdd = animState.add(viewProperty, this.f14968m);
        ViewProperty viewProperty2 = ViewProperty.HEIGHT;
        AnimState animStateAdd2 = animStateAdd.add(viewProperty2, this.f14969n);
        AnimState animState2 = new AnimState("zoomInTo");
        int i10 = this.f14967l;
        Folme.useAt(this).state().fromTo(animStateAdd2, animState2.add(viewProperty, i10).add(viewProperty2, i10), this.f14959a.addListeners(getZoomInTransitionListener(), this.f14958W));
    }

    public final void C(MotionEvent motionEvent) {
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        int action = motionEvent.getAction();
        f fVar = f.f14989a;
        if (action != 0) {
            f fVar2 = f.f14990c;
            if (action == 1) {
                if (this.f14960c == fVar2) {
                    if (m(rawX, rawY)) {
                        return;
                    } else {
                        A(rawX, rawY);
                    }
                }
                this.f14975t = false;
                this.f14960c = fVar;
                r();
                return;
            }
            if (action == 2 || action == 7) {
                this.f14960c = fVar2;
                if (m(rawX, rawY)) {
                    return;
                }
                A(rawX, rawY);
                int width = getWidth();
                int height = getHeight();
                if (n()) {
                    if ((height != this.f14970o.width() || width != this.f14970o.height()) && (height != this.f14966k.getHeight() || width != this.f14966k.getWidth())) {
                        return;
                    }
                } else if ((height != this.f14970o.height() || width != this.f14970o.width()) && (height != this.f14966k.getHeight() || width != this.f14966k.getWidth())) {
                    return;
                }
                if (this.f14975t) {
                    return;
                }
                this.f14975t = true;
                C1439d.f().a();
                return;
            }
            return;
        }
        this.f14971p = !C3290b.V();
        this.f14961f = rawX;
        this.f14962g = rawY;
        if (n()) {
            this.f14963h = getHeight();
            this.f14964i = getWidth();
        } else {
            this.f14963h = getWidth();
            this.f14964i = getHeight();
        }
        Rect rect = new Rect();
        getGlobalVisibleRect(rect);
        this.d = 0;
        if (this.f14961f < rect.centerX()) {
            this.f14965j.x = rect.right;
            this.d |= 2;
        } else {
            this.f14965j.x = rect.left;
            this.d |= 8;
        }
        if (this.f14962g < rect.centerY()) {
            this.f14965j.y = rect.bottom;
            this.d |= 1;
        } else {
            this.f14965j.y = rect.top;
            this.d |= 4;
        }
        Log.d("ArbitraryRectLayout", "setAnchorPointWhenZooming: displayedRect = " + rect + ", mStartRawX = " + this.f14961f + ", mStartRawY = " + this.f14962g + ", mAnchorPoint = " + this.f14965j, new Object[0]);
        u();
        this.f14960c = fVar;
    }

    public final void b(Rect rect, boolean z4) {
        if (this.e == null) {
            this.e = (ViewGroup.MarginLayoutParams) getLayoutParams();
        }
        if (rect == null || (z4 && (rect.width() < this.f14966k.getWidth() / 2 || rect.height() < this.f14966k.getHeight() / 2))) {
            rect = getInitialLocation();
        }
        Log.d("ArbitraryRectLayout", "getInitialLocation: int = " + rect + ", currentOrientation: " + this.f14972q, new Object[0]);
        if (n()) {
            k(rect);
        }
        Rect rectP = C3290b.p(1);
        Rect rectG = C3290b.g(5);
        int iG = C3290b.V() ? C3290b.G() : C3290b.D(getContext());
        int i10 = rectP.left - rectG.left;
        if (iG <= rectP.top - rectG.top || C3290b.P()) {
            iG = rectP.top - rectG.top;
        }
        rect.offset(i10, iG);
        y(rect, null);
        Log.d("ArbitraryRectLayout", "getInitialLocation: final =" + rect + ", currentOrientation: " + this.f14972q, new Object[0]);
        this.e.width = rect.width();
        this.e.height = rect.height();
        this.e.setMarginStart(i(rect.left, rect.right));
        ViewGroup.MarginLayoutParams marginLayoutParams = this.e;
        marginLayoutParams.topMargin = rect.top;
        setLayoutParams(marginLayoutParams);
    }

    public Rect getCurrentLocationByDisplay() {
        Rect rectP = C3290b.p(1);
        Rect rectG = C3290b.g(5);
        int left = getLeft() - (rectP.left - rectG.left);
        int iG = C3290b.V() ? C3290b.G() : C3290b.D(getContext());
        int top = getTop();
        if (iG <= rectP.top - rectG.top || C3290b.P()) {
            iG = rectP.top - rectG.top;
        }
        int i10 = top - iG;
        return new Rect(left, i10, getWidth() + left, getHeight() + i10);
    }

    public int getLeftLR() {
        if (this.f14976u && !this.f14978x) {
            return getPreviewWidth() - getRight();
        }
        return getLeft();
    }

    public final int i(int i10, int i11) {
        return (!this.f14976u || this.f14978x) ? i10 : getPreviewWidth() - i11;
    }

    public final boolean m(float f10, float f11) {
        return Math.abs(f10 - this.f14961f) < 1.0f || Math.abs(f11 - this.f14962g) < 1.0f;
    }

    public final boolean n() {
        int i10 = this.f14972q;
        return i10 == 90 || i10 == 270;
    }

    public final boolean o(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        f fVar = f.f14989a;
        if (action == 0) {
            this.f14961f = motionEvent.getRawX();
            this.f14962g = motionEvent.getRawY();
            this.f14965j.set(getLeft(), getTop());
            this.f14960c = fVar;
        } else if (action == 1) {
            z(motionEvent.getRawX() - this.f14961f, motionEvent.getRawY() - this.f14962g);
            if (this.f14960c != f.b) {
                return false;
            }
            this.f14960c = fVar;
            Log.d("ArbitraryRectLayout", "moveLayout: getLeft = " + getLeft() + ", getTop = " + getTop() + ", getRight = " + getRight() + ", getBottom = " + getBottom(), new Object[0]);
            this.e.topMargin = getTop();
            this.e.setMarginStart(getLeftLR());
            setLayoutParams(this.e);
            r();
        } else if (action == 2 || action == 7) {
            z(motionEvent.getRawX() - this.f14961f, motionEvent.getRawY() - this.f14962g);
        }
        return true;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        super.onLayout(z4, i10, i11, i12, i13);
        if (this.e == null) {
            this.e = (ViewGroup.MarginLayoutParams) getLayoutParams();
        }
        if (z4) {
            this.f14975t = false;
        }
    }

    public final void p() {
        AnimState animState = this.b;
        Folme.clean(this);
        float rotation = getRotation();
        float f10 = this.f14972q;
        if (rotation != f10) {
            setRotation(f10);
        }
        animState.clear();
        q(0L);
        Rect globalVisibleRect = getGlobalVisibleRect();
        y(globalVisibleRect, animState);
        if (globalVisibleRect.isEmpty() || getVisibility() != 0) {
            Folme.useAt(this).state().setTo(animState);
        } else {
            Folme.useAt(this).state().to(animState, this.f14959a);
        }
    }

    public final void q(long j10) {
        this.f14959a.listeners.clear();
        this.f14959a.setDelay(j10);
    }

    public final void r() {
        Rect currentLocationByDisplay = getCurrentLocationByDisplay();
        Log.d("ArbitraryRectLayout", B2.f(currentLocationByDisplay, "restorePrompterSize: "), new Object[0]);
        if (currentLocationByDisplay != null) {
            Z.a.f().q("pref_video_prompter_location_key", currentLocationByDisplay.flattenToString());
        }
    }

    public final void s(int i10, int i11) {
        this.f14972q = i11;
        AnimState animState = new AnimState(TypedValues.TransitionType.S_FROM);
        AnimState animState2 = new AnimState(TypedValues.TransitionType.S_TO);
        if (i10 == 0 && i11 == 270) {
            i11 = -90;
        } else if (i10 == 270 && i11 == 0) {
            i11 = CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
        }
        u();
        ViewProperty viewProperty = ViewProperty.ROTATION;
        animState.add(viewProperty, i10);
        animState2.add(viewProperty, i11);
        y(getGlobalVisibleRect(), animState2);
        q(0L);
        Folme.useAt(this).state().fromTo(animState, animState2, this.f14959a.addListeners(this.f14958W));
    }

    @JacocoIgnore(ignore = false, key = "jacocoForceIgnore", type = 0)
    public void setAlphaAnimating(boolean z4) {
        this.f14974s = z4;
    }

    public void setAnimating(boolean z4) {
        this.f14973r = z4;
    }

    public void setCurrentOrientation(int i10) {
        this.f14972q = i10;
    }

    public void setNeedReversal(boolean z4) {
        this.f14978x = z4;
    }

    public final void t() {
        int i10 = this.f14976u ? 12 : 6;
        int i11 = this.f14972q / 90;
        this.d = (i10 >> i11) | ((i10 << (4 - i11)) & 15);
        Rect globalVisibleRect = getGlobalVisibleRect();
        PointF pointF = this.f14965j;
        int i12 = this.d;
        pointF.x = (i12 & 8) != 0 ? globalVisibleRect.left : globalVisibleRect.right;
        pointF.y = (i12 & 4) != 0 ? globalVisibleRect.top : globalVisibleRect.bottom;
    }

    public final void u() {
        if (this.e == null) {
            this.e = (ViewGroup.MarginLayoutParams) getLayoutParams();
        }
        this.e.setMarginStart(getLeftLR());
        this.e.topMargin = getTop();
        setLayoutParams(this.e);
    }

    public final void v(AnimState animState, int i10, int i11) {
        Rect rect = new Rect();
        if ((this.d & 2) != 0) {
            int iMax = Math.max(Math.round(this.f14965j.x) - i10, this.f14970o.left);
            rect.left = iMax;
            rect.right = iMax + i10;
        } else {
            int iMin = Math.min(Math.round(this.f14965j.x) + i10, this.f14970o.right);
            rect.right = iMin;
            rect.left = iMin - i10;
        }
        if ((this.d & 1) != 0) {
            int iMax2 = Math.max(Math.round(this.f14965j.y) - i11, this.f14970o.top);
            rect.top = iMax2;
            rect.bottom = iMax2 + i11;
        } else {
            int iMin2 = Math.min(Math.round(this.f14965j.y) + i11, this.f14970o.bottom);
            rect.bottom = iMin2;
            rect.top = iMin2 - i11;
        }
        if (n()) {
            k(rect);
        }
        animState.add(this.f14979y, i(rect.left, rect.right));
        animState.add(this.f14957V, rect.top);
    }

    public final void w() {
        setAlpha(0.0f);
        ViewCompat.animate(this).setDuration(200L).alpha(1.0f).rotation(this.f14972q).setInterpolator(new g()).setListener(new d()).start();
    }

    public final void x(int i10, Rect rect, boolean z4) {
        setCurrentOrientation(i10);
        this.f14977w = false;
        if (!z4) {
            ViewCompat.setAlpha(this, 1.0f);
            ViewCompat.animate(this).setDuration(200L).alpha(0.0f).setInterpolator(new g()).setListener(new com.android.camera.fragment.videoprompter.a(this)).start();
        } else {
            setRotation(i10);
            b(rect, true);
            w();
        }
    }

    public final void y(Rect rect, AnimState animState) {
        if (this.f14970o.contains(rect)) {
            if (n()) {
                k(rect);
                return;
            }
            return;
        }
        int iHeight = rect.height() - this.f14970o.height();
        int iWidth = rect.width() - this.f14970o.width();
        if (iHeight > 0) {
            if (animState != null) {
                animState.add(n() ? ViewProperty.WIDTH : ViewProperty.HEIGHT, this.f14970o.height());
            }
            rect.bottom -= iHeight;
        }
        if (iWidth > 0) {
            if (animState != null) {
                animState.add(n() ? ViewProperty.HEIGHT : ViewProperty.WIDTH, this.f14970o.width());
            }
            rect.left += iWidth;
        }
        int i10 = rect.top;
        Rect rect2 = this.f14970o;
        int i11 = rect2.top;
        if (i10 < i11) {
            rect.offset(0, i11 - i10);
        } else {
            int i12 = rect.bottom;
            int i13 = rect2.bottom;
            if (i12 > i13) {
                rect.offset(0, i13 - i12);
            }
        }
        int i14 = rect.left;
        Rect rect3 = this.f14970o;
        int i15 = rect3.left;
        if (i14 < i15) {
            rect.offset(i15 - i14, 0);
        } else {
            int i16 = rect.right;
            int i17 = rect3.right;
            if (i16 > i17) {
                rect.offset(i17 - i16, 0);
            }
        }
        if (n()) {
            k(rect);
        }
        if (animState != null) {
            animState.add(this.f14957V, rect.top);
            animState.add(this.f14979y, i(rect.left, rect.right));
        }
    }

    public final void z(float f10, float f11) {
        if (Math.abs(f10) < 5.0f || Math.abs(f11) < 5.0f || Math.abs(f10) > this.f14970o.width() || Math.abs(f11) > this.f14970o.height()) {
            return;
        }
        this.f14960c = f.b;
        this.f14977w = true;
        PointF pointF = this.f14965j;
        float f12 = pointF.x + f10;
        RectF rectF = new RectF(f12, pointF.y + f11, getWidth() + f12, this.f14965j.y + f11 + getHeight());
        if (n()) {
            l(rectF);
        }
        float f13 = rectF.left;
        float f14 = this.f14970o.left;
        if (f13 < f14) {
            rectF.offsetTo(f14, rectF.top);
        }
        float f15 = rectF.top;
        float f16 = this.f14970o.top;
        if (f15 < f16) {
            rectF.offsetTo(rectF.left, f16);
        }
        float f17 = rectF.right;
        float f18 = this.f14970o.right;
        if (f17 > f18) {
            rectF.offset(f18 - f17, 0.0f);
        }
        float f19 = rectF.bottom;
        float f20 = this.f14970o.bottom;
        if (f19 > f20) {
            rectF.offset(0.0f, f20 - f19);
        }
        if (n()) {
            l(rectF);
        }
        layout(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
    }
}
