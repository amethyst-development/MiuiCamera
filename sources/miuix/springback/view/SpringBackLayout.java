package miuix.springback.view;

import Kh.c;
import Kh.d;
import Kh.e;
import Ni.b;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.GridView;
import android.widget.ListView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.NestedScrollingChild3;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent3;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.widget.ListViewCompat;
import androidx.core.widget.NestedScrollView;
import ii.C2780a;
import java.util.ArrayList;
import java.util.Iterator;
import ki.C2852a;
import miuix.nestedheader.widget.NestedScrollingLayout;

/* JADX INFO: loaded from: classes7.dex */
public class SpringBackLayout extends ViewGroup implements NestedScrollingParent3, NestedScrollingChild3, c, d {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f26509V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final Ni.c f26510W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f26511a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final Ni.a f26512a0;
    public final int b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f26513b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f26514c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f26515c0;
    public float d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public float f26516d0;
    public float e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public float f26517e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f26518f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f26519f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f26520g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f26521g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f26522h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f26523h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f26524i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f26525i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f26526j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final ArrayList f26527j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final NestedScrollingParentHelper f26528k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f26529k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final NestedScrollingChildHelper f26530l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int[] f26531m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int[] f26532n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int[] f26533o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f26534p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f26535q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f26536r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f26537s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f26538t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f26539u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f26540w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f26541x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f26542y;

    public interface a {
    }

    public SpringBackLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f26524i = -1;
        this.f26526j = 0;
        this.f26531m = new int[2];
        this.f26532n = new int[2];
        this.f26533o = new int[2];
        this.f26527j0 = new ArrayList();
        this.f26529k0 = 0;
        this.f26528k = new NestedScrollingParentHelper(this);
        this.f26530l = new NestedScrollingChildHelper(this);
        this.f26514c = ViewConfiguration.get(context).getScaledTouchSlop();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Mi.a.SpringBackLayout);
        this.b = typedArrayObtainStyledAttributes.getResourceId(Mi.a.SpringBackLayout_scrollableView, -1);
        this.f26542y = typedArrayObtainStyledAttributes.getInt(Mi.a.SpringBackLayout_scrollOrientation, 2);
        this.f26509V = typedArrayObtainStyledAttributes.getInt(Mi.a.SpringBackLayout_springBackMode, 3);
        typedArrayObtainStyledAttributes.recycle();
        Ni.c cVar = new Ni.c();
        cVar.f5909o = true;
        this.f26510W = cVar;
        Ni.a aVar = new Ni.a();
        aVar.d = -1;
        aVar.f5896f = this;
        aVar.f5894a = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.f26512a0 = aVar;
        setNestedScrollingEnabled(true);
        Point pointB = Ih.a.b(context);
        this.f26513b0 = pointB.x;
        this.f26515c0 = pointB.y;
        boolean z4 = C2780a.f22798a;
        this.f26534p = z4;
        if (z4) {
            this.f26521g0 = false;
        } else {
            this.f26521g0 = true;
        }
    }

    private int getFakeScrollX() {
        return this.f26523h0;
    }

    private int getFakeScrollY() {
        return this.f26525i0;
    }

    public static void l(int i10, int i11, @NonNull int[] iArr) {
        if (i11 == 2) {
            iArr[1] = i10;
        } else {
            iArr[0] = i10;
        }
    }

    public final void A() {
        ViewParent parent = getParent();
        parent.requestDisallowInterceptTouchEvent(true);
        while (parent != null) {
            if (parent instanceof SpringBackLayout) {
                super.requestDisallowInterceptTouchEvent(true);
            }
            parent = parent.getParent();
        }
    }

    public final void B(float f10, int i10, boolean z4) {
        Ni.c cVar = this.f26510W;
        cVar.f5909o = true;
        cVar.f5911q = 0;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        cVar.f5909o = false;
        cVar.f5910p = false;
        double d = scrollX;
        cVar.f5901g = d;
        cVar.f5902h = d;
        double d10 = 0.0f;
        cVar.f5900f = d10;
        double d11 = scrollY;
        cVar.f5904j = d11;
        cVar.f5905k = d11;
        cVar.d = (int) d11;
        cVar.f5903i = d10;
        double d12 = f10;
        cVar.f5906l = d12;
        cVar.f5907m = d12;
        if (Math.abs(d12) > 5000.0d) {
            cVar.e = new b(0.55f);
        } else {
            cVar.e = new b(0.4f);
        }
        cVar.f5908n = i10;
        cVar.f5898a = Ui.a.a();
        if (scrollX == 0 && scrollY == 0 && f10 == 0.0f) {
            m(0);
        } else {
            m(2);
        }
        if (z4) {
            C2852a.a(this);
        }
    }

    public final void C(int i10) {
        B(0.0f, i10, true);
    }

    public final void D(int i10) {
        this.f26535q = false;
        if (!this.f26519f0) {
            C(i10);
            return;
        }
        if (this.f26510W.f5909o) {
            B(i10 == 2 ? this.f26517e0 : this.f26516d0, i10, false);
        }
        C2852a.a(this);
    }

    @Override // Kh.d
    public final void b(NestedScrollingLayout.a aVar) {
        this.f26527j0.add(aVar);
    }

    @Override // android.view.View
    public final void computeScroll() {
        super.computeScroll();
        Ni.c cVar = this.f26510W;
        if (cVar.a()) {
            scrollTo((int) cVar.f5899c, (int) cVar.d);
            if (!cVar.f5909o) {
                C2852a.a(this);
                return;
            }
            if (getSpringScrollX() != 0 || getSpringScrollY() != 0) {
                if (this.f26529k0 != 2) {
                    Log.d("SpringBackLayout", "Scroll stop but state is not correct.");
                    C(this.f26540w != 2 ? 1 : 2);
                    return;
                }
            }
            m(0);
        }
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedFling(float f10, float f11, boolean z4) {
        return this.f26530l.dispatchNestedFling(f10, f11, z4);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedPreFling(float f10, float f11) {
        return this.f26530l.dispatchNestedPreFling(f10, f11);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean dispatchNestedPreScroll(int i10, int i11, @Nullable int[] iArr, @Nullable int[] iArr2, int i12) {
        return this.f26530l.dispatchNestedPreScroll(i10, i11, iArr, iArr2, i12);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.core.view.NestedScrollingChild3
    public final void dispatchNestedScroll(int i10, int i11, int i12, int i13, @Nullable int[] iArr, int i14, @NonNull int[] iArr2) {
        this.f26530l.dispatchNestedScroll(i10, i11, i12, i13, iArr, i14, iArr2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean zContains;
        if (motionEvent.getActionMasked() == 0 && this.f26529k0 == 2) {
            Ni.a aVar = this.f26512a0;
            aVar.getClass();
            int iFindPointerIndex = motionEvent.findPointerIndex(motionEvent.getPointerId(0));
            if (iFindPointerIndex >= 0) {
                float y10 = motionEvent.getY(iFindPointerIndex);
                float x2 = motionEvent.getX(iFindPointerIndex);
                int[] iArr = {0, 0};
                SpringBackLayout springBackLayout = aVar.f5896f;
                springBackLayout.getLocationInWindow(iArr);
                int i10 = iArr[0];
                int i11 = iArr[1];
                zContains = new Rect(i10, i11, springBackLayout.getWidth() + i10, springBackLayout.getHeight() + i11).contains((int) x2, (int) y10);
            } else {
                zContains = false;
            }
            if (zContains) {
                m(1);
            }
        }
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (motionEvent.getActionMasked() == 1 && this.f26529k0 != 2) {
            m(0);
        }
        return zDispatchTouchEvent;
    }

    public int getSpringBackMode() {
        return this.f26509V;
    }

    public int getSpringScrollX() {
        return this.f26521g0 ? getScrollX() : getFakeScrollX();
    }

    public int getSpringScrollY() {
        return this.f26521g0 ? getScrollY() : getFakeScrollY();
    }

    public View getTarget() {
        return this.f26511a;
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean hasNestedScrollingParent(int i10) {
        return this.f26530l.hasNestedScrollingParent(i10);
    }

    @Override // Kh.c
    public final void i(float f10, float f11) {
        this.f26516d0 = f10;
        this.f26517e0 = f11;
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean isNestedScrollingEnabled() {
        return this.f26530l.isNestedScrollingEnabled();
    }

    public final void k(int i10) {
        if (i10 == 2) {
            if (getScrollY() == 0) {
                this.f26522h = false;
                return;
            }
            this.f26522h = true;
            float fT = t(Math.abs(getScrollY()), Math.abs(r(i10)), 2);
            if (getScrollY() < 0) {
                this.d -= fT;
            } else {
                this.d += fT;
            }
            this.e = this.d;
            return;
        }
        if (getScrollX() == 0) {
            this.f26522h = false;
            return;
        }
        this.f26522h = true;
        float fT2 = t(Math.abs(getScrollX()), Math.abs(r(i10)), 2);
        if (getScrollX() < 0) {
            this.f26518f -= fT2;
        } else {
            this.f26518f += fT2;
        }
        this.f26520g = this.f26518f;
    }

    public final void m(int i10) {
        if (this.f26529k0 != i10) {
            this.f26529k0 = i10;
            for (e eVar : this.f26527j0) {
                boolean z4 = this.f26510W.f5909o;
                eVar.getClass();
            }
        }
    }

    public final boolean n(int i10) {
        return this.f26541x == i10;
    }

    public final boolean o(int i10) {
        if (i10 != 2) {
            return !this.f26511a.canScrollHorizontally(1);
        }
        return this.f26511a instanceof ListView ? !ListViewCompat.canScrollList((ListView) r2, 1) : !r2.canScrollVertically(1);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Point pointB = Ih.a.b(getContext());
        this.f26513b0 = pointB.x;
        this.f26515c0 = pointB.y;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        getPaddingTop();
    }

    /* JADX WARN: Removed duplicated region for block: B:155:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00d6  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        int i10;
        int iFindPointerIndex;
        boolean z4 = false;
        if (!this.f26521g0 || !isEnabled() || this.f26535q || this.f26536r || this.f26511a.isNestedScrollingEnabled()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        Ni.c cVar = this.f26510W;
        if (!cVar.f5909o && actionMasked == 0) {
            cVar.f5909o = true;
            cVar.f5911q = 0;
        }
        int i11 = this.f26509V;
        if ((i11 & 1) == 0 && (i11 & 2) == 0) {
            return false;
        }
        int i12 = this.f26542y;
        if ((i12 & 4) != 0) {
            Ni.a aVar = this.f26512a0;
            aVar.getClass();
            int actionMasked2 = motionEvent.getActionMasked();
            if (actionMasked2 == 0) {
                int pointerId = motionEvent.getPointerId(0);
                aVar.d = pointerId;
                int iFindPointerIndex2 = motionEvent.findPointerIndex(pointerId);
                if (iFindPointerIndex2 >= 0) {
                    aVar.b = motionEvent.getY(iFindPointerIndex2);
                    aVar.f5895c = motionEvent.getX(iFindPointerIndex2);
                    aVar.e = 0;
                }
            } else if (actionMasked2 == 1) {
                aVar.e = 0;
                aVar.f5896f.requestDisallowInterceptTouchEvent(false);
            } else if (actionMasked2 == 2) {
                int i13 = aVar.d;
                if (i13 != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i13)) >= 0) {
                    float y10 = motionEvent.getY(iFindPointerIndex);
                    float x2 = motionEvent.getX(iFindPointerIndex);
                    float f10 = y10 - aVar.b;
                    float f11 = x2 - aVar.f5895c;
                    float fAbs = Math.abs(f11);
                    float f12 = aVar.f5894a;
                    if (fAbs > f12 || Math.abs(f10) > f12) {
                        aVar.e = Math.abs(f11) > Math.abs(f10) ? 1 : 2;
                    }
                }
            } else if (actionMasked2 == 3) {
            }
            int actionMasked3 = motionEvent.getActionMasked();
            if (actionMasked3 == 0) {
                this.d = aVar.b;
                this.f26518f = aVar.f5895c;
                this.f26524i = aVar.d;
                if (getScrollY() != 0) {
                    this.f26541x = 2;
                    A();
                } else if (getScrollX() != 0) {
                    this.f26541x = 1;
                    A();
                } else {
                    this.f26541x = 0;
                }
                if ((this.f26542y & 2) != 0) {
                    k(2);
                } else {
                    k(1);
                }
            } else if (actionMasked3 == 1) {
                ViewParent parent2 = getParent();
                if (parent2 != null) {
                    parent2.requestDisallowInterceptTouchEvent(false);
                }
                if ((this.f26542y & 2) != 0) {
                    C(2);
                } else {
                    C(1);
                }
            } else if (actionMasked3 != 2) {
                if (actionMasked3 != 3) {
                    if (actionMasked3 == 6) {
                        z(motionEvent);
                    }
                }
            } else if (this.f26541x == 0 && (i10 = aVar.e) != 0) {
                this.f26541x = i10;
            }
            if (n(2) && (this.f26542y & 1) != 0 && getScrollX() == 0.0f) {
                return false;
            }
            if (n(1) && (this.f26542y & 2) != 0 && getScrollY() == 0.0f) {
                return false;
            }
            if ((n(2) || n(1)) && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        } else {
            this.f26541x = i12;
        }
        boolean zN = n(2);
        int i14 = this.f26514c;
        if (zN) {
            if (!p(2) && !o(2)) {
                return false;
            }
            if (p(2) && (this.f26509V & 1) == 0) {
                return false;
            }
            if (o(2) && (this.f26509V & 2) == 0) {
                return false;
            }
            int actionMasked4 = motionEvent.getActionMasked();
            if (actionMasked4 == 0) {
                int pointerId2 = motionEvent.getPointerId(0);
                this.f26524i = pointerId2;
                int iFindPointerIndex3 = motionEvent.findPointerIndex(pointerId2);
                if (iFindPointerIndex3 < 0) {
                    return false;
                }
                this.d = motionEvent.getY(iFindPointerIndex3);
                if (getScrollY() != 0) {
                    this.f26522h = true;
                    this.e = this.d;
                } else {
                    this.f26522h = false;
                }
            } else if (actionMasked4 == 1) {
                this.f26522h = false;
                this.f26524i = -1;
            } else if (actionMasked4 == 2) {
                int i15 = this.f26524i;
                if (i15 == -1) {
                    Log.e("SpringBackLayout", "Got ACTION_MOVE event but don't have an active pointer id.");
                    return false;
                }
                int iFindPointerIndex4 = motionEvent.findPointerIndex(i15);
                if (iFindPointerIndex4 < 0) {
                    Log.e("SpringBackLayout", "Got ACTION_MOVE event but have an invalid active pointer id.");
                    return false;
                }
                float y11 = motionEvent.getY(iFindPointerIndex4);
                if (o(2) && p(2)) {
                    z4 = true;
                }
                if ((z4 || !p(2)) && (!z4 || y11 <= this.d)) {
                    if (this.d - y11 > i14 && !this.f26522h) {
                        this.f26522h = true;
                        m(1);
                        this.e = y11;
                    }
                } else if (y11 - this.d > i14 && !this.f26522h) {
                    this.f26522h = true;
                    m(1);
                    this.e = y11;
                }
            } else if (actionMasked4 != 3) {
                if (actionMasked4 == 6) {
                    z(motionEvent);
                }
            }
            return this.f26522h;
        }
        if (!n(1)) {
            return false;
        }
        if (!p(1) && !o(1)) {
            return false;
        }
        if (p(1) && (this.f26509V & 1) == 0) {
            return false;
        }
        if (o(1) && (this.f26509V & 2) == 0) {
            return false;
        }
        int actionMasked5 = motionEvent.getActionMasked();
        if (actionMasked5 == 0) {
            int pointerId3 = motionEvent.getPointerId(0);
            this.f26524i = pointerId3;
            int iFindPointerIndex5 = motionEvent.findPointerIndex(pointerId3);
            if (iFindPointerIndex5 < 0) {
                return false;
            }
            this.f26518f = motionEvent.getX(iFindPointerIndex5);
            if (getScrollX() != 0) {
                this.f26522h = true;
                this.f26520g = this.f26518f;
            } else {
                this.f26522h = false;
            }
        } else if (actionMasked5 == 1) {
            this.f26522h = false;
            this.f26524i = -1;
        } else if (actionMasked5 == 2) {
            int i16 = this.f26524i;
            if (i16 == -1) {
                Log.e("SpringBackLayout", "Got ACTION_MOVE event but don't have an active pointer id.");
                return false;
            }
            int iFindPointerIndex6 = motionEvent.findPointerIndex(i16);
            if (iFindPointerIndex6 < 0) {
                Log.e("SpringBackLayout", "Got ACTION_MOVE event but have an invalid active pointer id.");
                return false;
            }
            float x6 = motionEvent.getX(iFindPointerIndex6);
            if (o(1) && p(1)) {
                z4 = true;
            }
            if ((z4 || !p(1)) && (!z4 || x6 <= this.f26518f)) {
                if (this.f26518f - x6 > i14 && !this.f26522h) {
                    this.f26522h = true;
                    m(1);
                    this.f26520g = x6;
                }
            } else if (x6 - this.f26518f > i14 && !this.f26522h) {
                this.f26522h = true;
                m(1);
                this.f26520g = x6;
            }
        } else if (actionMasked5 != 3) {
            if (actionMasked5 == 6) {
                z(motionEvent);
            }
        }
        return this.f26522h;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        if (this.f26511a.getVisibility() != 8) {
            int measuredWidth = this.f26511a.getMeasuredWidth();
            int measuredHeight = this.f26511a.getMeasuredHeight();
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            this.f26511a.layout(paddingLeft, paddingTop, measuredWidth + paddingLeft, measuredHeight + paddingTop);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        int iMin;
        int iMin2;
        if (this.f26511a == null) {
            int i12 = this.b;
            if (i12 == -1) {
                throw new IllegalArgumentException("invalid target Id");
            }
            this.f26511a = findViewById(i12);
        }
        if (this.f26511a == null) {
            throw new IllegalArgumentException("fail to get target");
        }
        if (isEnabled()) {
            View view = this.f26511a;
            if ((view instanceof NestedScrollingChild3) && !view.isNestedScrollingEnabled()) {
                this.f26511a.setNestedScrollingEnabled(true);
            }
        }
        if (this.f26511a.getOverScrollMode() != 2 && this.f26521g0) {
            this.f26511a.setOverScrollMode(2);
        }
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        measureChild(this.f26511a, i10, i11);
        if (mode == 0) {
            iMin = getPaddingRight() + getPaddingLeft() + this.f26511a.getMeasuredWidth();
        } else if (mode == 1073741824) {
            iMin = View.MeasureSpec.getSize(i10);
        } else {
            iMin = Math.min(View.MeasureSpec.getSize(i10), getPaddingRight() + getPaddingLeft() + this.f26511a.getMeasuredWidth());
        }
        if (mode2 == 0) {
            iMin2 = getPaddingBottom() + getPaddingTop() + this.f26511a.getMeasuredHeight();
        } else if (mode2 == 1073741824) {
            iMin2 = View.MeasureSpec.getSize(i11);
        } else {
            iMin2 = Math.min(View.MeasureSpec.getSize(i11), getPaddingBottom() + getPaddingTop() + this.f26511a.getMeasuredHeight());
        }
        setMeasuredDimension(iMin, iMin2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onNestedFling(View view, float f10, float f11, boolean z4) {
        return this.f26530l.dispatchNestedFling(f10, f11, z4);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onNestedPreFling(View view, float f10, float f11) {
        return this.f26530l.dispatchNestedPreFling(f10, f11);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedPreScroll(@NonNull View view, int i10, int i11, @NonNull int[] iArr, int i12) {
        if (this.f26521g0) {
            if (this.f26540w == 2) {
                u(i11, i12, iArr);
            } else {
                u(i10, i12, iArr);
            }
        }
        int i13 = i10 - iArr[0];
        int i14 = i11 - iArr[1];
        NestedScrollingChildHelper nestedScrollingChildHelper = this.f26530l;
        int[] iArr2 = this.f26531m;
        if (nestedScrollingChildHelper.dispatchNestedPreScroll(i13, i14, iArr2, null, i12)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.core.view.NestedScrollingParent3
    public final void onNestedScroll(@NonNull View view, int i10, int i11, int i12, int i13, int i14, @NonNull int[] iArr) {
        boolean z4 = this.f26540w == 2;
        int i15 = z4 ? i11 : i10;
        int i16 = z4 ? iArr[1] : iArr[0];
        dispatchNestedScroll(i10, i11, i12, i13, this.f26532n, i14, iArr);
        if (this.f26521g0) {
            int i17 = (z4 ? iArr[1] : iArr[0]) - i16;
            int i18 = z4 ? i13 - i17 : i12 - i17;
            int i19 = i18 != 0 ? i18 : 0;
            int i20 = z4 ? 2 : 1;
            Ni.c cVar = this.f26510W;
            if (i19 < 0 && p(i20) && (this.f26509V & 1) != 0) {
                if (i14 == 0) {
                    if (cVar.f5909o) {
                        this.f26538t += Math.abs(i19);
                        m(1);
                        q(s(this.f26538t, i20), i20);
                        iArr[1] = iArr[1] + i18;
                        return;
                    }
                    return;
                }
                float fR = r(i20);
                if (this.f26517e0 != 0.0f || this.f26516d0 != 0.0f) {
                    this.f26519f0 = true;
                    if (i15 != 0 && (-i19) <= fR) {
                        cVar.f5911q = i19;
                    }
                    m(2);
                    return;
                }
                if (this.f26538t != 0.0f) {
                    return;
                }
                float f10 = fR - this.f26537s;
                if (this.f26526j < 4) {
                    if (f10 <= Math.abs(i19)) {
                        this.f26537s += f10;
                        iArr[1] = (int) (iArr[1] + f10);
                    } else {
                        this.f26537s += Math.abs(i19);
                        iArr[1] = iArr[1] + i18;
                    }
                    m(2);
                    q(s(this.f26537s, i20), i20);
                    this.f26526j++;
                    return;
                }
                return;
            }
            if (i19 <= 0 || !o(i20) || (this.f26509V & 2) == 0) {
                return;
            }
            if (i14 == 0) {
                if (cVar.f5909o) {
                    this.f26539u += Math.abs(i19);
                    m(1);
                    q(-s(this.f26539u, i20), i20);
                    iArr[1] = iArr[1] + i18;
                    return;
                }
                return;
            }
            float fR2 = r(i20);
            if (this.f26517e0 != 0.0f || this.f26516d0 != 0.0f) {
                this.f26519f0 = true;
                if (i15 != 0 && i19 <= fR2) {
                    cVar.f5911q = i19;
                }
                m(2);
                return;
            }
            if (this.f26539u != 0.0f) {
                return;
            }
            float f11 = fR2 - this.f26537s;
            if (this.f26526j < 4) {
                if (f11 <= Math.abs(i19)) {
                    this.f26537s += f11;
                    iArr[1] = (int) (iArr[1] + f11);
                } else {
                    this.f26537s += Math.abs(i19);
                    iArr[1] = iArr[1] + i18;
                }
                m(2);
                q(-s(this.f26537s, i20), i20);
                this.f26526j++;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScrollAccepted(@NonNull View view, @NonNull View view2, int i10, int i11) {
        if (this.f26521g0) {
            boolean z4 = this.f26540w == 2;
            int i12 = z4 ? 2 : 1;
            float scrollY = z4 ? getScrollY() : getScrollX();
            if (i11 != 0) {
                if (scrollY == 0.0f) {
                    this.f26537s = 0.0f;
                } else {
                    this.f26537s = t(Math.abs(scrollY), Math.abs(r(i12)), i12);
                }
                this.f26535q = true;
                this.f26526j = 0;
            } else {
                if (scrollY == 0.0f) {
                    this.f26538t = 0.0f;
                    this.f26539u = 0.0f;
                } else if (scrollY < 0.0f) {
                    this.f26538t = t(Math.abs(scrollY), Math.abs(r(i12)), i12);
                    this.f26539u = 0.0f;
                } else {
                    this.f26538t = 0.0f;
                    this.f26539u = t(Math.abs(scrollY), Math.abs(r(i12)), i12);
                }
                this.f26536r = true;
            }
            this.f26517e0 = 0.0f;
            this.f26516d0 = 0.0f;
            this.f26519f0 = false;
            Ni.c cVar = this.f26510W;
            cVar.f5909o = true;
            cVar.f5911q = 0;
        }
        onNestedScrollAccepted(view, view2, i10);
    }

    @Override // android.view.View
    public final void onScrollChanged(int i10, int i11, int i12, int i13) {
        super.onScrollChanged(i10, i11, i12, i13);
        Iterator it = this.f26527j0.iterator();
        while (it.hasNext()) {
            ((e) it.next()).a(i11, i13);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.core.view.NestedScrollingParent2
    public final boolean onStartNestedScroll(@NonNull View view, @NonNull View view2, int i10, int i11) {
        this.f26540w = i10;
        boolean z4 = i10 == 2;
        if (((z4 ? 2 : 1) & this.f26542y) == 0) {
            return false;
        }
        if (this.f26521g0) {
            if (!isEnabled()) {
                return false;
            }
            float scrollY = z4 ? getScrollY() : getScrollX();
            if (i11 != 0 && scrollY != 0.0f && (this.f26511a instanceof NestedScrollView)) {
                return false;
            }
        }
        this.f26530l.startNestedScroll(i10, i11);
        return true;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onStopNestedScroll(@NonNull View view, int i10) {
        this.f26528k.onStopNestedScroll(view, i10);
        stopNestedScroll(i10);
        if (this.f26521g0) {
            boolean z4 = this.f26540w == 2;
            int i11 = z4 ? 2 : 1;
            if (!this.f26536r) {
                if (this.f26535q) {
                    D(i11);
                    return;
                }
                return;
            }
            this.f26536r = false;
            float scrollY = z4 ? getScrollY() : getScrollX();
            if (!this.f26535q && scrollY != 0.0f) {
                C(i11);
            } else if (scrollY != 0.0f) {
                D(i11);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (!isEnabled() || this.f26535q || this.f26536r || this.f26511a.isNestedScrollingEnabled()) {
            return false;
        }
        Ni.c cVar = this.f26510W;
        if (!cVar.f5909o && actionMasked == 0) {
            cVar.f5909o = true;
            cVar.f5911q = 0;
        }
        if (n(2)) {
            int actionMasked2 = motionEvent.getActionMasked();
            return ((this.f26511a instanceof GridView) && o(2) && p(2)) ? v(motionEvent, actionMasked2, 2) : (p(2) || o(2)) ? o(2) ? y(motionEvent, actionMasked2, 2) : w(motionEvent, actionMasked2, 2) : x(motionEvent, actionMasked2, 2);
        }
        if (n(1)) {
            int actionMasked3 = motionEvent.getActionMasked();
            return ((this.f26511a instanceof GridView) && o(1) && p(1)) ? v(motionEvent, actionMasked3, 1) : (p(1) || o(1)) ? o(1) ? y(motionEvent, actionMasked3, 1) : w(motionEvent, actionMasked3, 1) : x(motionEvent, actionMasked3, 1);
        }
        return false;
    }

    public final boolean p(int i10) {
        if (i10 != 2) {
            return !this.f26511a.canScrollHorizontally(-1);
        }
        return this.f26511a instanceof ListView ? !ListViewCompat.canScrollList((ListView) r2, -1) : !r2.canScrollVertically(-1);
    }

    public final void q(float f10, int i10) {
        if (i10 == 2) {
            scrollTo(0, (int) (-f10));
        } else {
            scrollTo((int) (-f10), 0);
        }
    }

    public final float r(int i10) {
        int i11 = i10 == 2 ? this.f26515c0 : this.f26513b0;
        double dMin = Math.min(1.0f, 1.0f);
        return ((float) (((Math.pow(dMin, 3.0d) / 3.0d) - Math.pow(dMin, 2.0d)) + dMin)) * i11;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z4) {
        if (isEnabled() && this.f26521g0) {
            return;
        }
        super.requestDisallowInterceptTouchEvent(z4);
    }

    public final float s(float f10, int i10) {
        float f11 = i10 == 2 ? this.f26515c0 : this.f26513b0;
        double dMin = Math.min(Math.min(Math.abs(f10) / f11, 1.0f), 1.0f);
        return ((float) (((Math.pow(dMin, 3.0d) / 3.0d) - Math.pow(dMin, 2.0d)) + dMin)) * f11;
    }

    @Override // android.view.View
    public final void scrollTo(int i10, int i11) {
        if (this.f26521g0) {
            super.scrollTo(i10, i11);
            return;
        }
        int i12 = this.f26523h0;
        if (i12 == i10 && this.f26525i0 == i11) {
            return;
        }
        int i13 = this.f26525i0;
        this.f26523h0 = i10;
        this.f26525i0 = i11;
        onScrollChanged(i10, i11, i12, i13);
        if (!awakenScrollBars()) {
            postInvalidateOnAnimation();
        }
        requestLayout();
    }

    @Override // android.view.View
    public void setEnabled(boolean z4) {
        super.setEnabled(z4);
        View view = this.f26511a;
        if (view == null || !(view instanceof NestedScrollingChild3) || z4 == view.isNestedScrollingEnabled()) {
            return;
        }
        this.f26511a.setNestedScrollingEnabled(z4);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void setNestedScrollingEnabled(boolean z4) {
        this.f26530l.setNestedScrollingEnabled(z4);
    }

    public void setOnSpringListener(a aVar) {
    }

    public void setScrollOrientation(int i10) {
        this.f26542y = i10;
        this.f26512a0.getClass();
    }

    public void setSpringBackEnable(boolean z4) {
        if (this.f26534p) {
            return;
        }
        this.f26521g0 = z4;
    }

    public void setSpringBackEnableOnTriggerAttached(boolean z4) {
        this.f26521g0 = z4;
    }

    public void setSpringBackMode(int i10) {
        this.f26509V = i10;
    }

    public void setTarget(@NonNull View view) {
        this.f26511a = view;
        if ((view instanceof NestedScrollingChild3) && !view.isNestedScrollingEnabled()) {
            this.f26511a.setNestedScrollingEnabled(true);
        }
        if (this.f26511a.getOverScrollMode() == 2 || !this.f26521g0) {
            return;
        }
        this.f26511a.setOverScrollMode(2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean startNestedScroll(int i10, int i11) {
        return this.f26530l.startNestedScroll(i10, i11);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final void stopNestedScroll() {
        this.f26530l.stopNestedScroll();
    }

    public final float t(float f10, float f11, int i10) {
        int i11 = i10 == 2 ? this.f26515c0 : this.f26513b0;
        if (Math.abs(f10) >= Math.abs(f11)) {
            f10 = f11;
        }
        double d = i11;
        return (float) (d - (Math.pow(i11 - (f10 * 3.0f), 0.3333333333333333d) * Math.pow(d, 0.6666666666666666d)));
    }

    public final void u(int i10, int i11, @NonNull int[] iArr) {
        boolean z4 = this.f26540w == 2;
        int i12 = z4 ? 2 : 1;
        int iAbs = Math.abs(z4 ? getScrollY() : getScrollX());
        float f10 = 0.0f;
        if (i11 == 0) {
            if (i10 > 0) {
                float f11 = this.f26538t;
                if (f11 > 0.0f) {
                    float f12 = i10;
                    if (f12 > f11) {
                        l((int) f11, i12, iArr);
                        this.f26538t = 0.0f;
                    } else {
                        this.f26538t = f11 - f12;
                        l(i10, i12, iArr);
                    }
                    m(1);
                    q(s(this.f26538t, i12), i12);
                    return;
                }
            }
            if (i10 < 0) {
                float f13 = this.f26539u;
                float f14 = -f13;
                if (f14 < 0.0f) {
                    float f15 = i10;
                    if (f15 < f14) {
                        l((int) f13, i12, iArr);
                        this.f26539u = 0.0f;
                    } else {
                        this.f26539u = f13 + f15;
                        l(i10, i12, iArr);
                    }
                    m(1);
                    q(-s(this.f26539u, i12), i12);
                    return;
                }
                return;
            }
            return;
        }
        float f16 = i12 == 2 ? this.f26517e0 : this.f26516d0;
        Ni.c cVar = this.f26510W;
        if (i10 > 0) {
            float f17 = this.f26538t;
            if (f17 > 0.0f) {
                if (f16 <= 2000.0f) {
                    if (!this.f26519f0) {
                        this.f26519f0 = true;
                        B(f16, i12, false);
                    }
                    if (cVar.a()) {
                        scrollTo((int) cVar.f5899c, (int) cVar.d);
                        this.f26538t = t(iAbs, Math.abs(r(i12)), i12);
                    } else {
                        this.f26538t = 0.0f;
                    }
                    l(i10, i12, iArr);
                    return;
                }
                float fS = s(f17, i12);
                float f18 = i10;
                if (f18 > fS) {
                    l((int) fS, i12, iArr);
                    this.f26538t = 0.0f;
                } else {
                    l(i10, i12, iArr);
                    f10 = fS - f18;
                    this.f26538t = t(f10, Math.abs(r(i12)) * Math.signum(f10), i12);
                }
                q(f10, i12);
                m(1);
                return;
            }
        }
        if (i10 < 0) {
            float f19 = this.f26539u;
            if ((-f19) < 0.0f) {
                if (f16 >= -2000.0f) {
                    if (!this.f26519f0) {
                        this.f26519f0 = true;
                        B(f16, i12, false);
                    }
                    if (cVar.a()) {
                        scrollTo((int) cVar.f5899c, (int) cVar.d);
                        this.f26539u = t(iAbs, Math.abs(r(i12)), i12);
                    } else {
                        this.f26539u = 0.0f;
                    }
                    l(i10, i12, iArr);
                    return;
                }
                float fS2 = s(f19, i12);
                float f20 = i10;
                if (f20 < (-fS2)) {
                    l((int) fS2, i12, iArr);
                    this.f26539u = 0.0f;
                } else {
                    l(i10, i12, iArr);
                    f10 = fS2 + f20;
                    this.f26539u = t(f10, Math.abs(r(i12)) * Math.signum(f10), i12);
                }
                m(1);
                q(-f10, i12);
                return;
            }
        }
        if (i10 != 0) {
            if ((this.f26539u == 0.0f || this.f26538t == 0.0f) && this.f26519f0 && getScrollY() == 0) {
                l(i10, i12, iArr);
            }
        }
    }

    public final boolean v(MotionEvent motionEvent, int i10, int i11) {
        float fSignum;
        float fS;
        int actionIndex;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.f26524i);
                    if (iFindPointerIndex < 0) {
                        Log.e("SpringBackLayout", "Got ACTION_MOVE event but have an invalid active pointer id.");
                        return false;
                    }
                    if (this.f26522h) {
                        if (i11 == 2) {
                            float y10 = motionEvent.getY(iFindPointerIndex);
                            fSignum = Math.signum(y10 - this.e);
                            fS = s(y10 - this.e, i11);
                        } else {
                            float x2 = motionEvent.getX(iFindPointerIndex);
                            fSignum = Math.signum(x2 - this.f26520g);
                            fS = s(x2 - this.f26520g, i11);
                        }
                        float f10 = fS * fSignum;
                        if (Math.abs(f10) <= 0.0f) {
                            q(0.0f, i11);
                            return false;
                        }
                        A();
                        q(f10, i11);
                    }
                } else if (i10 != 3) {
                    if (i10 == 5) {
                        int iFindPointerIndex2 = motionEvent.findPointerIndex(this.f26524i);
                        if (iFindPointerIndex2 < 0) {
                            Log.e("SpringBackLayout", "Got ACTION_POINTER_DOWN event but have an invalid active pointer id.");
                            return false;
                        }
                        if (i11 == 2) {
                            float y11 = motionEvent.getY(iFindPointerIndex2) - this.d;
                            actionIndex = motionEvent.getActionIndex();
                            if (actionIndex < 0) {
                                Log.e("SpringBackLayout", "Got ACTION_POINTER_DOWN event but have an invalid action index.");
                                return false;
                            }
                            float y12 = motionEvent.getY(actionIndex) - y11;
                            this.d = y12;
                            this.e = y12;
                        } else {
                            float x6 = motionEvent.getX(iFindPointerIndex2) - this.f26518f;
                            actionIndex = motionEvent.getActionIndex();
                            if (actionIndex < 0) {
                                Log.e("SpringBackLayout", "Got ACTION_POINTER_DOWN event but have an invalid action index.");
                                return false;
                            }
                            float x10 = motionEvent.getX(actionIndex) - x6;
                            this.f26518f = x10;
                            this.f26520g = x10;
                        }
                        this.f26524i = motionEvent.getPointerId(actionIndex);
                    } else if (i10 == 6) {
                        z(motionEvent);
                    }
                }
            }
            if (motionEvent.findPointerIndex(this.f26524i) < 0) {
                Log.e("SpringBackLayout", "Got ACTION_UP event but don't have an active pointer id.");
                return false;
            }
            if (this.f26522h) {
                this.f26522h = false;
                C(i11);
            }
            this.f26524i = -1;
            return false;
        }
        this.f26524i = motionEvent.getPointerId(0);
        k(i11);
        return true;
    }

    public final boolean w(MotionEvent motionEvent, int i10, int i11) {
        float fSignum;
        float fS;
        int actionIndex;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.f26524i);
                    if (iFindPointerIndex < 0) {
                        Log.e("SpringBackLayout", "Got ACTION_MOVE event but have an invalid active pointer id.");
                        return false;
                    }
                    if (this.f26522h) {
                        if (i11 == 2) {
                            float y10 = motionEvent.getY(iFindPointerIndex);
                            fSignum = Math.signum(y10 - this.e);
                            fS = s(y10 - this.e, i11);
                        } else {
                            float x2 = motionEvent.getX(iFindPointerIndex);
                            fSignum = Math.signum(x2 - this.f26520g);
                            fS = s(x2 - this.f26520g, i11);
                        }
                        float f10 = fS * fSignum;
                        if (f10 <= 0.0f) {
                            q(0.0f, i11);
                            return false;
                        }
                        A();
                        q(f10, i11);
                    }
                } else if (i10 != 3) {
                    if (i10 == 5) {
                        int iFindPointerIndex2 = motionEvent.findPointerIndex(this.f26524i);
                        if (iFindPointerIndex2 < 0) {
                            Log.e("SpringBackLayout", "Got ACTION_POINTER_DOWN event but have an invalid active pointer id.");
                            return false;
                        }
                        if (i11 == 2) {
                            float y11 = motionEvent.getY(iFindPointerIndex2) - this.d;
                            actionIndex = motionEvent.getActionIndex();
                            if (actionIndex < 0) {
                                Log.e("SpringBackLayout", "Got ACTION_POINTER_DOWN event but have an invalid action index.");
                                return false;
                            }
                            float y12 = motionEvent.getY(actionIndex) - y11;
                            this.d = y12;
                            this.e = y12;
                        } else {
                            float x6 = motionEvent.getX(iFindPointerIndex2) - this.f26518f;
                            actionIndex = motionEvent.getActionIndex();
                            if (actionIndex < 0) {
                                Log.e("SpringBackLayout", "Got ACTION_POINTER_DOWN event but have an invalid action index.");
                                return false;
                            }
                            float x10 = motionEvent.getX(actionIndex) - x6;
                            this.f26518f = x10;
                            this.f26520g = x10;
                        }
                        this.f26524i = motionEvent.getPointerId(actionIndex);
                    } else if (i10 == 6) {
                        z(motionEvent);
                    }
                }
            }
            if (motionEvent.findPointerIndex(this.f26524i) < 0) {
                Log.e("SpringBackLayout", "Got ACTION_UP event but don't have an active pointer id.");
                return false;
            }
            if (this.f26522h) {
                this.f26522h = false;
                C(i11);
            }
            this.f26524i = -1;
            return false;
        }
        this.f26524i = motionEvent.getPointerId(0);
        k(i11);
        return true;
    }

    public final boolean x(MotionEvent motionEvent, int i10, int i11) {
        float fSignum;
        float fS;
        int actionIndex;
        if (i10 == 0) {
            this.f26524i = motionEvent.getPointerId(0);
            k(i11);
        } else {
            if (i10 == 1) {
                if (motionEvent.findPointerIndex(this.f26524i) < 0) {
                    Log.e("SpringBackLayout", "Got ACTION_UP event but don't have an active pointer id.");
                    return false;
                }
                if (this.f26522h) {
                    this.f26522h = false;
                    C(i11);
                }
                this.f26524i = -1;
                return false;
            }
            if (i10 == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f26524i);
                if (iFindPointerIndex < 0) {
                    Log.e("SpringBackLayout", "Got ACTION_MOVE event but have an invalid active pointer id.");
                    return false;
                }
                if (this.f26522h) {
                    if (i11 == 2) {
                        float y10 = motionEvent.getY(iFindPointerIndex);
                        fSignum = Math.signum(y10 - this.e);
                        fS = s(y10 - this.e, i11);
                    } else {
                        float x2 = motionEvent.getX(iFindPointerIndex);
                        fSignum = Math.signum(x2 - this.f26520g);
                        fS = s(x2 - this.f26520g, i11);
                    }
                    float f10 = fS * fSignum;
                    A();
                    q(f10, i11);
                }
            } else {
                if (i10 == 3) {
                    return false;
                }
                if (i10 == 5) {
                    int iFindPointerIndex2 = motionEvent.findPointerIndex(this.f26524i);
                    if (iFindPointerIndex2 < 0) {
                        Log.e("SpringBackLayout", "Got ACTION_POINTER_DOWN event but have an invalid active pointer id.");
                        return false;
                    }
                    if (i11 == 2) {
                        float y11 = motionEvent.getY(iFindPointerIndex2) - this.d;
                        actionIndex = motionEvent.getActionIndex();
                        if (actionIndex < 0) {
                            Log.e("SpringBackLayout", "Got ACTION_POINTER_DOWN event but have an invalid action index.");
                            return false;
                        }
                        float y12 = motionEvent.getY(actionIndex) - y11;
                        this.d = y12;
                        this.e = y12;
                    } else {
                        float x6 = motionEvent.getX(iFindPointerIndex2) - this.f26518f;
                        actionIndex = motionEvent.getActionIndex();
                        if (actionIndex < 0) {
                            Log.e("SpringBackLayout", "Got ACTION_POINTER_DOWN event but have an invalid action index.");
                            return false;
                        }
                        float x10 = motionEvent.getX(actionIndex) - x6;
                        this.f26518f = x10;
                        this.f26520g = x10;
                    }
                    this.f26524i = motionEvent.getPointerId(actionIndex);
                } else if (i10 == 6) {
                    z(motionEvent);
                }
            }
        }
        return true;
    }

    public final boolean y(MotionEvent motionEvent, int i10, int i11) {
        float fSignum;
        float fS;
        int actionIndex;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.f26524i);
                    if (iFindPointerIndex < 0) {
                        Log.e("SpringBackLayout", "Got ACTION_MOVE event but have an invalid active pointer id.");
                        return false;
                    }
                    if (this.f26522h) {
                        if (i11 == 2) {
                            float y10 = motionEvent.getY(iFindPointerIndex);
                            fSignum = Math.signum(this.e - y10);
                            fS = s(this.e - y10, i11);
                        } else {
                            float x2 = motionEvent.getX(iFindPointerIndex);
                            fSignum = Math.signum(this.f26520g - x2);
                            fS = s(this.f26520g - x2, i11);
                        }
                        float f10 = fS * fSignum;
                        if (f10 <= 0.0f) {
                            q(0.0f, i11);
                            return false;
                        }
                        A();
                        q(-f10, i11);
                    }
                } else if (i10 != 3) {
                    if (i10 == 5) {
                        int iFindPointerIndex2 = motionEvent.findPointerIndex(this.f26524i);
                        if (iFindPointerIndex2 < 0) {
                            Log.e("SpringBackLayout", "Got ACTION_POINTER_DOWN event but have an invalid active pointer id.");
                            return false;
                        }
                        if (i11 == 2) {
                            float y11 = motionEvent.getY(iFindPointerIndex2) - this.d;
                            actionIndex = motionEvent.getActionIndex();
                            if (actionIndex < 0) {
                                Log.e("SpringBackLayout", "Got ACTION_POINTER_DOWN event but have an invalid action index.");
                                return false;
                            }
                            float y12 = motionEvent.getY(actionIndex) - y11;
                            this.d = y12;
                            this.e = y12;
                        } else {
                            float x6 = motionEvent.getX(iFindPointerIndex2) - this.f26518f;
                            actionIndex = motionEvent.getActionIndex();
                            if (actionIndex < 0) {
                                Log.e("SpringBackLayout", "Got ACTION_POINTER_DOWN event but have an invalid action index.");
                                return false;
                            }
                            float x10 = motionEvent.getX(actionIndex) - x6;
                            this.f26518f = x10;
                            this.f26520g = x10;
                        }
                        this.f26524i = motionEvent.getPointerId(actionIndex);
                    } else if (i10 == 6) {
                        z(motionEvent);
                    }
                }
            }
            if (motionEvent.findPointerIndex(this.f26524i) < 0) {
                Log.e("SpringBackLayout", "Got ACTION_UP event but don't have an active pointer id.");
                return false;
            }
            if (this.f26522h) {
                this.f26522h = false;
                C(i11);
            }
            this.f26524i = -1;
            return false;
        }
        this.f26524i = motionEvent.getPointerId(0);
        k(i11);
        return true;
    }

    public final void z(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f26524i) {
            this.f26524i = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2) {
        return this.f26530l.dispatchNestedPreScroll(i10, i11, iArr, iArr2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, @Nullable int[] iArr, int i14) {
        return this.f26530l.dispatchNestedScroll(i10, i11, i12, i13, iArr, i14);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean startNestedScroll(int i10) {
        return this.f26530l.startNestedScroll(i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.core.view.NestedScrollingChild2
    public final void stopNestedScroll(int i10) {
        this.f26530l.stopNestedScroll(i10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onStartNestedScroll(View view, View view2, int i10) {
        return isEnabled();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedScrollAccepted(View view, View view2, int i10) {
        this.f26528k.onNestedScrollAccepted(view, view2, i10);
        startNestedScroll(i10 & 2);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScroll(@NonNull View view, int i10, int i11, int i12, int i13, int i14) {
        onNestedScroll(view, i10, i11, i12, i13, i14, this.f26533o);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        onNestedScroll(view, i10, i11, i12, i13, 0, this.f26533o);
    }
}
